package com.leskms.slin.create_elytra.block;

import com.simibubi.create.content.equipment.armor.BacktankBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CreateElytraBlockEntity extends BacktankBlockEntity {
    public CreateElytraBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public float calculateStressApplied() {
        return new BacktankBlockEntity(this.getType(), this.getBlockPos(), this.getBlockState()).calculateStressApplied();
    }
}
