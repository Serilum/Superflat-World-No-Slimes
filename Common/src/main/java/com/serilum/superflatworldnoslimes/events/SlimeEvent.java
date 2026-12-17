package com.serilum.superflatworldnoslimes.events;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;

public class SlimeEvent {
	public static boolean onMobCheckSpawn(Mob mob, ServerLevel serverLevel, BlockPos spawnerPos, MobSpawnType spawnReason) {
		if (!spawnReason.equals(MobSpawnType.NATURAL)) {
			return true;
		}

		if (!mob.getType().equals(EntityType.SLIME)) {
			return true;
		}

		return !serverLevel.getServer().getWorldData().isFlatWorld();
	}
}
