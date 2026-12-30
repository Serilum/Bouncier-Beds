package com.serilum.bouncierbeds.events;

import com.serilum.bouncierbeds.config.ConfigHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;

public class BouncyBedEvent {
	public static void onLivingJump(Level level, Entity entity) {
		if (!(entity instanceof Player)) {
			return;
		}

		Player player = (Player)entity;
		BlockPos ppos = player.blockPosition();

		Block blockfeet = level.getBlockState(ppos).getBlock();
		Block blockbelowfeet = level.getBlockState(ppos.below()).getBlock();
		if ((!(blockfeet instanceof BedBlock)) && (!(blockbelowfeet instanceof BedBlock))) {
			return;
		}

		player.setDeltaMovement(player.getDeltaMovement().add(0.0f, (float)ConfigHandler.bedBounciness, 0.0f));
		player.syncVelocity = true;
	}

	public static int onFall(Level level, Entity entity, double d, float g) {
		if (!ConfigHandler.bedsPreventFallDamage) {
			return 1;
		}

		if (level.isClientSide()) {
			return 1;
		}

		if (!(entity instanceof Player)) {
			return 1;
		}

		BlockPos ppos = entity.blockPosition();
		Block blockfeet = level.getBlockState(ppos).getBlock();
		Block blockbelowfeet = level.getBlockState(ppos.below()).getBlock();
		if (blockfeet instanceof BedBlock || blockbelowfeet instanceof BedBlock) {
			return 0;
		}

		return 1;
	}

	public static void onWakeUp(Level level, Entity entity) {
		if (!ConfigHandler.bedsPreventFallDamage) {
			return;
		}

		if (level.isClientSide()) {
			return;
		}

		if (!(entity instanceof Player)) {
			return;
		}

		entity.resetFallDistance();
	}
}
