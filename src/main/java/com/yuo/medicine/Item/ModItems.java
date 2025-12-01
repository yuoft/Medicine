package com.yuo.medicine.Item;

import com.yuo.medicine.Medicine;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

//物品注册管理器
public class ModItems {
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Medicine.MOD_ID);

	public static RegistryObject<Item> letter = ITEMS.register("letter", ModTemplate::new);
	public static RegistryObject<Item> drugBottle = ITEMS.register("drug_bottle", DrugBottle::new);
	public static RegistryObject<Item> drugBottleMax = ITEMS.register("drug_bottle_max", DrugBottle::new);
	public static RegistryObject<Item> drugBottleMin = ITEMS.register("drug_bottle_min", DrugBottle::new);
	public static RegistryObject<Item> drugMax = ITEMS.register("drug_max",() -> new Drug(9));
	public static RegistryObject<Item> drug = ITEMS.register("drug",() -> new Drug(6));
	public static RegistryObject<Item> drugMin = ITEMS.register("drug_min",() -> new Drug(3));


//	public static RegistryObject<BlockItem> customSapling = ITEMS.register("custom_sapling",
//			() -> new CustomSapling(OreCropBlocks.customSapling.get(), GROUP));

}
