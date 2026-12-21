package com.serilum.stickyenchantinglapis.mixin;

import com.serilum.stickyenchantinglapis.config.ConfigHandler;
import com.serilum.stickyenchantinglapis.util.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Block.class, priority = 1001)
public class BlockMixin {
	@Inject(method = "playerWillDestroy(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/world/level/block/state/BlockState;", at = @At(value = "HEAD"))
	public void playerWillDestroy(Level level, BlockPos blockPos, BlockState blockState, Player player, CallbackInfoReturnable<BlockState> cir) {
		if (level.isClientSide() || ConfigHandler.dropLapisWhenBrokenInCreative || !player.isCreative()) {
			return;
		}

		BlockEntity blockEntity = level.getBlockEntity(blockPos);
		if (blockEntity instanceof EnchantingTableBlockEntity enchantingTableBlockEntity) {
			Util.saveLapisCount(level, enchantingTableBlockEntity, 0);
		}
	}
}
