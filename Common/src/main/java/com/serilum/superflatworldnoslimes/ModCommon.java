package com.serilum.superflatworldnoslimes;

import com.serilum.collective.globalcallbacks.CollectiveSpawnCallback;
import com.serilum.superflatworldnoslimes.events.SlimeEvent;

public class ModCommon {

	public static void init() {
		load();
	}

	private static void load() {
		CollectiveSpawnCallback.ON_MOB_CHECK_SPAWN.register((mob, level, spawnerPos, spawnReason) -> {
			return SlimeEvent.onMobCheckSpawn(mob, level, spawnerPos, spawnReason);
		});
	}
}
