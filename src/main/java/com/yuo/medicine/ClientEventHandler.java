package com.yuo.medicine;

import com.yuo.medicine.Item.ModItems;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Medicine.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientEventHandler {

    //注册物品染色
    @SubscribeEvent
    public static void itemColors(RegisterColorHandlersEvent.Item event) {
        event.getItemColors().register((stack, color) -> color > 0 ? -1 : PotionUtils.getColor(stack), ModItems.drug.get());
        event.getItemColors().register((stack, color) -> color > 0 ? -1 : PotionUtils.getColor(stack), ModItems.drugMax.get());
        event.getItemColors().register((stack, color) -> color > 0 ? -1 : PotionUtils.getColor(stack), ModItems.drugMin.get());
    }

}
