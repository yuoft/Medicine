package com.yuo.medicine;

import com.yuo.medicine.Item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

//创造模式物品栏 实例化
public class ModTabs {
	public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Medicine.MOD_ID);
	public static final RegistryObject<CreativeModeTab> Medicine_TAB = TABS.register(Medicine.MOD_ID + "_tab", () -> CreativeModeTab.builder()
			.title(Component.translatable("itemGroup.tab.medicine"))
			.icon(() -> ModItems.drugBottle.get().getDefaultInstance())
			.displayItems((parameters, output) -> {
				for (RegistryObject<Item> entry : ModItems.ITEMS.getEntries()) {
					Item item = entry.get();
					if (item == ModItems.drugMax.get()){
						for (Potion potion : BuiltInRegistries.POTION) {
							if (potion != Potions.EMPTY) {
								output.accept(PotionUtils.setPotion(new ItemStack(ModItems.drugMax.get()), potion));
							}
						}
					}else if (item == ModItems.drug.get()){
						for (Potion potion : BuiltInRegistries.POTION) {
							if (potion != Potions.EMPTY) {
								output.accept(PotionUtils.setPotion(new ItemStack(ModItems.drug.get()), potion));
							}
						}
					}else if (item == ModItems.drugMin.get()){
						for (Potion potion : BuiltInRegistries.POTION) {
							if (potion != Potions.EMPTY) {
								output.accept(PotionUtils.setPotion(new ItemStack(ModItems.drugMin.get()), potion));
							}
						}
					}else output.accept(new ItemStack(item));
				}

			}).build());
}
