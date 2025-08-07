package com.leskms.slin.create_elytra.block;

import com.leskms.slin.create_elytra.item.render.CreateElytraRenderer;
import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

import static com.leskms.slin.create_elytra.Create_elytra.REGISTRATE;

public class ModBlockEntityTypes {
    public static final BlockEntityEntry<CreateElytraBlockEntity> CREATE_ELYTRA = REGISTRATE
            .blockEntity("create_elytra", CreateElytraBlockEntity::new)
            .visual(() -> SingleAxisRotatingVisual::backtank)
            .validBlocks(ModBlocks.CREATE_ELYTRA)
            .renderer(() -> CreateElytraRenderer::new)
            .register();

    public static void register() {
    }
}
