package org.moddedmite.modslinker.api;

public interface ILinkerRevive {

	boolean isRevivePending();

	void queueReviveChoice();

	void resolveRevive(boolean waitInPlace);
}
