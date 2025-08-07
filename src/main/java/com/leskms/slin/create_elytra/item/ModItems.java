package com.leskms.slin.create_elytra.item;

import com.leskms.slin.create_elytra.block.ModBlocks;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.equipment.armor.BacktankItem;
import com.simibubi.create.foundation.data.AssetLookup;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.tags.ItemTags;

import static com.leskms.slin.create_elytra.Create_elytra.REGISTRATE;

public class ModItems {

    public static final ItemEntry<BacktankItem.BacktankBlockItem> CREATE_ELYTRA_PLACEABLE = REGISTRATE
            .item("create_elytra_placeable",
                    p -> new BacktankItem.BacktankBlockItem(ModBlocks.CREATE_ELYTRA.get(), ModItems.CREATE_ELYTRA::get, p))
            .model((c, p) -> p.withExistingParent(c.getName(), p.mcLoc("item/barrier")))
            .register();

    public static final ItemEntry<? extends BacktankItem> CREATE_ELYTRA = REGISTRATE
            .item("create_elytra",
                    p -> new CreateElytraItem(CREATE_ELYTRA_PLACEABLE))
            .model(AssetLookup.customGenericItemModel("_", "item"))
            .tag(AllTags.AllItemTags.PRESSURIZED_AIR_SOURCES.tag)
            .tag(ItemTags.CHEST_ARMOR)
            .register();

    public static void register() {
    }


}
