package com.yuo.medicine;

import com.yuo.medicine.Item.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber(modid = Medicine.MOD_ID)
public class EventHandler {

    @SubscribeEvent
    public static void onDrop(LivingDropsEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity instanceof Witch witch){
            int lootingLevel = event.getLootingLevel();
            if (witch.level().random.nextDouble() < 0.15 + 0.1 * lootingLevel){
                event.getDrops().add(new ItemEntity(witch.level(), witch.getOnPos().getX(), witch.getOnPos().getY(), witch.getOnPos().getZ(),
                new ItemStack(ModItems.letter.get())));
            }
        }
    }
}
