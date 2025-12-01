package com.yuo.medicine.Block;

import com.yuo.medicine.Medicine;
import net.minecraft.world.level.block.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

//方块注册
public class ModBlocks {
	//同物品
	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Medicine.MOD_ID);

//    public static RegistryObject<Block> coalCrop = BLOCKS.register("coal_crop", () -> new Block());

}
