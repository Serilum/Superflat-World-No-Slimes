package com.serilum.superflatworldnoslimes.events;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Mob;

public class SlimeEvent {
	public static boolean onMobCheckSpawn(Mob mob, ServerLevel serverLevel, BlockPos spawnerPos, EntitySpawnReason spawnReason) {
		if (!spawnReason.equals(EntitySpawnReason.NATURAL)) {
			return true;
		}

		if (!mob.getType().equals(EntityTypes.SLIME)) {
			return true;
		}

		return !serverLevel.getServer().getWorldData().isFlatWorld();
	}
}
