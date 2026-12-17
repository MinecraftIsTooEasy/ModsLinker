package org.moddedmite.modslinker.mixin;

import cn.wensc.mitemod.extreme.api.IEXPlayer;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.Damage;
import net.minecraft.DamageSource;
import net.minecraft.Enchantment;
import net.minecraft.EnchantmentHelper;
import net.minecraft.Entity;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityItem;
import net.minecraft.EntityLiving;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.ServerPlayer;
import net.minecraft.World;
import net.xiaoyu233.fml.util.ReflectHelper;
import net.xiaoyu233.mitemod.miteite.api.ITEDamage;
import net.xiaoyu233.mitemod.miteite.api.ITELivingEntity;
import net.xiaoyu233.mitemod.miteite.util.Configs;
import org.moddedmite.modslinker.api.ILinkerRevive;
import org.moddedmite.modslinker.enchantment.LinkerEnchantments;
import org.moddedmite.modslinker.register.LinkerModifierTypes;
import org.moddedmite.modslinker.util.EquipmentDropHelper;
import org.moddedmite.modslinker.util.PursuitManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityPlayer.class)
public abstract class EntityPlayerMixin extends EntityLivingBase implements ILinkerRevive {
    @Unique private int inRainCounterL;
    @Unique private int linkerRevivePendingTicks;

    public EntityPlayerMixin(World par1World) {
        super(par1World);
    }

    /** 禁用 ITE 自带的玩家缴械逻辑，改由本 mixin 的 linker$tryDisarm 处理（需判定精英/boss 免疫）。 */
    @Unique
    public float getDisarmingChance(ItemStack itemStack) {
        return 0.0F;
    }
    
    @Inject(method = "readEntityFromNBT",at = @At("RETURN"))
    public void injectReadNBT(NBTTagCompound par1NBTTagCompound, CallbackInfo ci) {
        this.inRainCounterL = par1NBTTagCompound.getInteger("inRainCounterL");
    }
    
    @Inject(method = "writeEntityToNBT", at = @At("RETURN"))
    public void injectWriteNBT(NBTTagCompound par1NBTTagCompound,CallbackInfo callback) {
        par1NBTTagCompound.setInteger("inRainCounterL", this.inRainCounterL);
    }

    @Inject(method = "dealDamageToInventory(Lnet/minecraft/DamageSource;FFZ)Z", at = @At("HEAD"), cancellable = true)
    private void antiCorrosion(DamageSource damage_source, float chance_per_item, float amount, boolean include_worn_items, CallbackInfoReturnable<Boolean> cir) {
        if ((damage_source == DamageSource.pepsin || damage_source == DamageSource.acid) && hasAntiCorrosion(this.getHelmet())
                && hasAntiCorrosion(this.getCuirass())
                && hasAntiCorrosion(this.getLeggings())
                && hasAntiCorrosion(this.getBoots())) {
            cir.setReturnValue(false);
        }
    }

    private static boolean hasAntiCorrosion(ItemStack stack) {
        return stack != null && LinkerModifierTypes.ANTI_CORROSION.getModifierLevel(stack.getTagCompound()) > 0;
    }

    @Override
    public boolean isRevivePending() {
        return this.linkerRevivePendingTicks > 0;
    }

    @Override
    public void queueReviveChoice() {
        this.linkerRevivePendingTicks = 1200;
        this.clearRevivePendingAggro();
    }

    @Unique
    private void clearRevivePendingAggro() {
        if (this.worldObj == null || this.worldObj.isRemote) {
            return;
        }
        for (Object obj : this.worldObj.loadedEntityList) {
            if (!(obj instanceof EntityLiving living) || living == (Object) this) {
                continue;
            }
            if (living.getTarget() == this) {
                living.setTarget(null);
            }
        }
    }

    @Override
    public void resolveRevive(boolean waitInPlace) {
        if (this.linkerRevivePendingTicks <= 0) {
            return;
        }
        this.linkerRevivePendingTicks = 0;
        this.applyRevive();
    }

    @Unique
    private void applyRevive() {
        if (!(this instanceof IEXPlayer ex) || ex.getSpawnStoneWorldId() == -999) {
            return;
        }
        if (this.worldObj == null || this.worldObj.isRemote) {
            return;
        }
        int stoneWorldId = ex.getSpawnStoneWorldId();
        int stoneX = ex.getSpawnStoneX();
        int stoneY = ex.getSpawnStoneY();
        int stoneZ = ex.getSpawnStoneZ();
        ex.setSpawnStoneWorldId(-999);

        // 点击接受死亡或等待到超时：按原复活传送阵的触发方式传送、恢复并消耗传送阵。
        ServerPlayer server = (ServerPlayer) (Object) this;
        server.setHealth(20.0F, true, server.getHealFX());
        server.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1200, 1));
        server.addPotionEffect(new PotionEffect(Potion.resistance.id, 600, 1));
        server.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 1200, 0));
        if (!(server.isPotionActive(Potion.field_76444_x) && server.getActivePotionEffect(Potion.field_76444_x).getAmplifier() > 0)) {
            server.addPotionEffect(new PotionEffect(Potion.heal.id, 2, 0));
            server.removePotionEffect(Potion.field_76444_x.id);
            server.addPotionEffect(new PotionEffect(Potion.field_76444_x.id, 20 * 20, 2));
        }
        if (server.worldObj.getDimensionId() != stoneWorldId) {
            server.travelToDimension(stoneWorldId);
        }
        server.setPositionAndUpdate(stoneX, stoneY, stoneZ);
        server.worldObj.setBlockToAir(stoneX, stoneY, stoneZ);
        server.experience = server.experience / 3;
    }

    @Inject(method = "onLivingUpdate()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityLivingBase;onLivingUpdate()V", shift = At.Shift.AFTER))
    private void reviveTick(CallbackInfo ci) {
        if (this.worldObj.isRemote) {
            return;
        }
        if (this.linkerRevivePendingTicks > 0 && --this.linkerRevivePendingTicks == 0) {
            this.applyRevive();
        }
    }

    @Inject(method = "attackTargetEntityWithCurrentItem",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/Entity;attackEntityFrom(Lnet/minecraft/Damage;)Lnet/minecraft/EntityDamageResult;"))
    private void disarm(Entity target, CallbackInfo ci) {
        this.tryDisarm(target);
    }

    @Inject(method = "attackEntityFrom", at = @At("HEAD"))
    private void counterDisarm(Damage damage, CallbackInfoReturnable<EntityDamageResult> cir) {
        if (this.rand.nextInt(10) > 8) {
            Entity responsible = ((ITEDamage) (Object) damage).getResponsibleEntityP();
            if (responsible != null) {
                this.tryDisarm(responsible);
            }
        }
    }

    @Unique
    private void tryDisarm(Entity target) {
        if (this.worldObj == null || this.worldObj.isRemote) {
            return;
        }
        if (!(target instanceof EntityLivingBase targetLiving) || EquipmentDropHelper.isEliteOrBoss(target)) {
            return;
        }
        ItemStack held = targetLiving.getHeldItemStack();
        if (held == null) {
            return;
        }
        int level = EnchantmentHelper.getEnchantmentLevel(Enchantment.disarming, this.getHeldItemStack());
        if (level <= 0 || this.rand.nextFloat() >= EquipmentDropHelper.dropChance(level)) {
            return;
        }
        if (!(targetLiving instanceof EntityLiving living)) {
            return;
        }
        if (!((ITELivingEntity) living).canBeDisarmed()) {
            return;
        }
        EntityItem dropped = living.dropItemStack(held, living.height / 2.0F);
        if (dropped != null) {
            dropped.delayBeforeCanPickup = 20;
        }
        living.clearMatchingEquipmentSlot(held);
        living.ticks_disarmed = 40;
    }

    @Inject(method = "attackTargetEntityWithCurrentItem",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/EntityDamageResult;entityWasNegativelyAffected()Z"))
    private void pursuit(Entity target, CallbackInfo ci, @Local EntityDamageResult result) {
        if (!(target instanceof EntityLivingBase living) || !this.onServer() || this.worldObj.isRemote) {
            return;
        }
        if (result == null || !result.entityWasNegativelyAffected()) {
            return;
        }
        ItemStack weapon = this.getHeldItemStack();
        if (weapon == null) {
            return;
        }
        int level = EnchantmentHelper.getEnchantmentLevel(LinkerEnchantments.enchantmentPursuit.effectId, weapon);
        if (level <= 0 || this.getRNG().nextFloat() >= level * 0.10F) {
            return;
        }
        float base = weapon.getItem().getMeleeDamageBonus();
        int sharpness = EnchantmentHelper.getEnchantmentLevel(Enchantment.sharpness.effectId, weapon);
        float damage = 0.5F * (base + (float) sharpness);
        if (damage <= 0.0F) {
            return;
        }
        PursuitManager.schedule(ReflectHelper.dyCast(this), living, damage);
    }

    @Inject(method = "onLivingUpdate()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityLivingBase;onLivingUpdate()V", shift = At.Shift.AFTER))
    private void rainHunger(CallbackInfo ci) {
        if (this.isInRain()) {
            if (this.inRainCounterL < (Configs.GameMechanics.IN_RAIN_DEBUFF_TIME.get())) {
                ++this.inRainCounterL;
            } else {
                this.addPotionEffect(new PotionEffect(Potion.hunger.id, 3600, 0));
            }
        } else if (this.inRainCounterL > 0) {
            --this.inRainCounterL;
        }
    }
}
