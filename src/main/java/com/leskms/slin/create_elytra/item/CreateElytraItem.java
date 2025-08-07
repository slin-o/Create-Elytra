package com.leskms.slin.create_elytra.item;

import com.simibubi.create.Create;
import com.simibubi.create.content.equipment.armor.AllArmorMaterials;
import com.simibubi.create.content.equipment.armor.BacktankItem;
import com.simibubi.create.content.equipment.armor.BacktankUtil;
import net.minecraft.world.item.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.List;
import java.util.function.Supplier;

public class CreateElytraItem extends BacktankItem {

    private static final int AIR_PER_SECOND = 1; // maximum air = 900 + 300 x capacity level

    public CreateElytraItem(Supplier<BacktankBlockItem> blockSupplier) {
        super(AllArmorMaterials.COPPER, new Item.Properties()
                        .stacksTo(1)
                        .rarity(Rarity.UNCOMMON),
                Create.asResource("copper_diving"),
                blockSupplier
        );
        DispenserBlock.registerBehavior(this, ArmorItem.DISPENSE_ITEM_BEHAVIOR);
    }

    @Override
    public boolean canElytraFly(ItemStack stack, LivingEntity entity) {
        return BacktankUtil.hasAirRemaining(stack);
    }

    public boolean elytraFlightTick(ItemStack stack, LivingEntity entity, int flightTicks) {
        if (!entity.level().isClientSide) {
            int nextFlightTick = flightTicks + 1;
            if (nextFlightTick % 10 == 0) {
                if (nextFlightTick % 20 == 0) {
                    BacktankUtil.consumeAir(entity, stack, AIR_PER_SECOND);
                }

                entity.gameEvent(GameEvent.ELYTRA_GLIDE);
            }
        } else {
            entity.getPersistentData().remove("VisualBacktankAir");
            List<ItemStack> backtanks = BacktankUtil.getAllWithAir(entity);
            float visualBacktankAir = 0f;
            for (ItemStack backtankStack : backtanks)
                visualBacktankAir += BacktankUtil.getAir(backtankStack);
            entity.getPersistentData()
                    .putInt("VisualBacktankAir", Math.round(visualBacktankAir));
        }

        return true;
    }
}
