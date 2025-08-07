package com.leskms.slin.create_elytra.block;

import com.simibubi.create.content.equipment.armor.BacktankBlock;
import com.simibubi.create.content.equipment.armor.BacktankBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class CreateElytraBlock extends BacktankBlock {
    public CreateElytraBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntityType<? extends BacktankBlockEntity> getBlockEntityType() {
        return ModBlockEntityTypes.CREATE_ELYTRA.get();
    }
}
