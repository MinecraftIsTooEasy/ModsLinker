package org.moddedmite.modslinker;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fi.dy.masa.malilib.config.ConfigTab;
import fi.dy.masa.malilib.config.ConfigUtils;
import fi.dy.masa.malilib.config.SimpleConfigs;
import fi.dy.masa.malilib.config.options.ConfigBase;
import fi.dy.masa.malilib.config.options.ConfigBoolean;
import fi.dy.masa.malilib.config.options.ConfigDouble;
import fi.dy.masa.malilib.config.options.ConfigHotkey;
import fi.dy.masa.malilib.config.options.ConfigInteger;
import fi.dy.masa.malilib.util.JsonUtils;
import net.oilcake.mitelros.feat.Difficulty;

import java.util.ArrayList;
import java.util.List;

public class LinkerConfigs extends SimpleConfigs {
	public static final ConfigDouble RateMultiplier = new ConfigDouble("ITFR中怪物成长比率", 1, 0.1, 2.0);
	public static final ConfigDouble LichHealth = new ConfigDouble("巫妖生命值", 75.0D, 1.0D, 10000.0D, false, "");

	public static final ConfigDouble WitherHealth = new ConfigDouble("凋灵生命值", 300.0D, 1.0D, 10000.0D, false, "");
	public static final ConfigDouble WitherDamage = new ConfigDouble("凋灵伤害", 8.0D, 1.0D, 10000.0D, false, "");
	
	public static final ConfigInteger ZombieBossHealth = new ConfigInteger("僵尸boss生命值", 20, 1, Short.MAX_VALUE, false, "");
	public static final ConfigInteger ZombieBossDropsCount = new ConfigInteger("僵尸boss钻石数量限制", 10, 1, Short.MAX_VALUE, false, "");

	public static final ConfigInteger EndermanSpawn = new ConfigInteger("末影人刷新率", 10, 1, 100);
	public static final ConfigInteger AncientBoneLordSpawn = new ConfigInteger("古代亡骸领主刷新率", 5, 1, 100);
	public static final ConfigInteger InfernalCreeperSpawn = new ConfigInteger("地狱苦力怕刷新率", 10, 1, 100);
	public static final ConfigInteger GhastSpawn = new ConfigInteger("恶魂刷新率", 50, 1, 100);
	
	public static final ConfigInteger ZombieLordSpawn = new ConfigInteger("僵尸领主刷新率", 1, 1, 100);
	public static final ConfigInteger ZombiePigmanLordSpawn = new ConfigInteger("僵尸猪人领主刷新率", 1, 1, 100);
	public static final ConfigInteger WanderingWitchSpawn = new ConfigInteger("流浪巫女刷新率", 1, 1, 100);
	public static final ConfigInteger AnnihilationSkeletonSpawn = new ConfigInteger("湮灭骷髅刷新刷新率", 1, 1, 100);

	public static final ConfigInteger ExchangerSpawn = new ConfigInteger("转移骷髅刷新率", 2, 1, 100);
	public static final ConfigInteger ZombieDoorSpawn = new ConfigInteger("僵尸盗贼刷新率", 2, 1, 100);
	public static final ConfigInteger MirrorSkeletonSpawn = new ConfigInteger("镜像骷髅刷新率", 5, 1, 100);

	public static final ConfigInteger ZombieDoorDeepSpawn = new ConfigInteger("深层僵尸盗贼刷新率", 1, 1, 100);
	public static final ConfigInteger SpiderQueenSpawn = new ConfigInteger("蛛后刷新率", 6, 1, 100);
	public static final ConfigInteger ZombieMinerSpawn = new ConfigInteger("僵尸矿工刷新率", 6, 1, 100);
	public static final ConfigInteger BedrockElementalSpawn = new ConfigInteger("基岩元素刷新率", 1, 1, 100);
	public static final ConfigInteger ZombieDoorLordSpawn = new ConfigInteger("僵尸盗贼领主刷新率", 1, 1, 100);

	public static final ConfigInteger SpiderKingSpawn = new ConfigInteger("国王蜘蛛刷新率", 2, 1, 100);
	public static final ConfigInteger RetinueZombieSpawn = new ConfigInteger("僵尸扈从刷新率", 10, 1, 100);
	public static final ConfigInteger WitherBoneLordSpawn = new ConfigInteger("凋零骷髅领主刷新率", 1, 1, 100);
	public static final ConfigInteger PigmanLordSpawn = new ConfigInteger("猪人领主刷新率", 1, 1, 100);
	public static final ConfigInteger SpiritSpawn = new ConfigInteger("阴魂刷新率", 5, 1, 100);

	public static final ConfigInteger SkeletonRideSpiderChance = new ConfigInteger("地下世界骷髅骑乘蜘蛛概率(%)", 25, 0, 100);
	public static final ConfigInteger SpiderRideSpiderChance = new ConfigInteger("地下世界蜘蛛骑乘蜘蛛概率(%)", 15, 0, 20);

	public static final ConfigInteger DoorLordDay = new ConfigInteger("僵尸盗贼领主刷新天数限制", 64, 1, Short.MAX_VALUE);
	public static final ConfigInteger BedrockElementalDay = new ConfigInteger("基岩元素刷新天数限制", 64, 1, Short.MAX_VALUE);
	
	public static final ConfigInteger OverworldNickelFrequency = new ConfigInteger("主世界镍矿刷新率", 15, 0, 100);
	public static final ConfigInteger UnderworldNickelFrequency = new ConfigInteger("地下世界镍矿刷新率", 25, 0, 100);
	public static final ConfigInteger UnderworldTungstenFrequency = new ConfigInteger("地下世界钨矿刷新率", 5, 0, 100);

	public static final ConfigInteger FishVoucherFrequency = new ConfigInteger("钓鱼凭证权重", 2, 1, 100);
//	public static final ConfigInteger VillagerVoucherFrequency = new ConfigInteger("挖掘绿宝石掉落交易凭证概率", 50, 1, 100);

	public static final ConfigDouble mobSpawningOffset = new ConfigDouble("怪物生成速率加成", 0.0, 0.0, 3.0);

	public static final ConfigDouble MobArmorPiercingChance = new ConfigDouble("低攻怪物无视护甲真伤概率", 0.1D, 0.0D, 1.0D);

	public static final ConfigBoolean CustomNuggetRecipes = new ConfigBoolean("更难的金属锭合成配方", false);

	public static final ConfigBoolean MobEquipmentBuff = new ConfigBoolean("怪物装备强化", true);
	public static final ConfigDouble MobHeldWeaponChance = new ConfigDouble("怪物手持武器额外概率", 0.5D, 0.0D, 1.0D, false, "");

	public static final List<ConfigBase<?>> general;
	public static final List<ConfigBase<?>> values;

	public LinkerConfigs(String name, List<ConfigHotkey> hotkeys, List<?> values) {
		super(name, hotkeys, values);
	}
	
	public static final List<ConfigTab> configTabs = new ArrayList<>();
	public static final LinkerConfigs Instance;
	
	static {
		general = List.of(RateMultiplier, LichHealth, WitherHealth, WitherDamage, ZombieBossHealth, ZombieBossDropsCount,
				EndermanSpawn, AncientBoneLordSpawn, InfernalCreeperSpawn, GhastSpawn,
				ZombieLordSpawn, ZombiePigmanLordSpawn, WanderingWitchSpawn, AnnihilationSkeletonSpawn,
				ExchangerSpawn, ZombieDoorSpawn, MirrorSkeletonSpawn,
				ZombieDoorDeepSpawn, SpiderQueenSpawn, ZombieMinerSpawn, BedrockElementalSpawn, ZombieDoorLordSpawn,
				SpiderKingSpawn, RetinueZombieSpawn, WitherBoneLordSpawn, PigmanLordSpawn, SpiritSpawn,
				SkeletonRideSpiderChance, SpiderRideSpiderChance,
				DoorLordDay, BedrockElementalDay,
				OverworldNickelFrequency, UnderworldNickelFrequency, UnderworldTungstenFrequency,
				FishVoucherFrequency, mobSpawningOffset, MobArmorPiercingChance,
				CustomNuggetRecipes, MobEquipmentBuff, MobHeldWeaponChance);

		values = new ArrayList<>();
		values.addAll(general);

		Instance = new LinkerConfigs(ModsLinker.MOD_ID, null, values);
		
		configTabs.add(new ConfigTab("general", general));
	}
	
	public static LinkerConfigs getInstance() {
		return Instance;
	}
	
	@Override
	public List<ConfigTab> getConfigTabs() {
		return configTabs;
	}
	
	@Override
	public void save() {
		JsonObject root = new JsonObject();
		ConfigUtils.writeConfigBase(root, "general", general);
		JsonUtils.writeJsonToFile(root, this.optionsFile);
	}
	
	@Override
	public void load() {
		if (!this.optionsFile.exists()) {
			this.save();
		} else {
			JsonElement jsonElement = JsonUtils.parseJsonFile(this.optionsFile);
			if (jsonElement != null && jsonElement.isJsonObject()) {
				JsonObject root = jsonElement.getAsJsonObject();
				ConfigUtils.readConfigBase(root, "general", general);
			}
		}
	}
}
