package com.serilum.stickyenchantinglapis.mixin;

import com.serilum.stickyenchantinglapis.util.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = BlockEntity.class, priority = 1001)
public class BlockEntityMixin {
	@Inject(method = "preRemoveSideEffects(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V", at = @At(value = "HEAD"))
	public void preRemoveSideEffects(BlockPos blockPos, BlockState blockState, CallbackInfo ci) {
		if ((Object)this instanceof EnchantingTableBlockEntity enchantingTableBlockEntity) {
			Util.dropLapis(enchantingTableBlockEntity.getLevel(), enchantingTableBlockEntity);
		}
	}
}
