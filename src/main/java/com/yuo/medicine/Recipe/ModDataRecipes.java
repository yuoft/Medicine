package com.yuo.medicine.Recipe;

import com.yuo.medicine.Item.ModItems;
import com.yuo.medicine.RlUtil;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;

import java.util.function.Consumer;

public class ModDataRecipes extends RecipeProvider {
    public ModDataRecipes(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        ItemStack drugBottleMin = new ItemStack(ModItems.drugBottleMin.get());
        ItemStack drugBottle = new ItemStack(ModItems.drugBottle.get());
        ItemStack drugBottleMax = new ItemStack(ModItems.drugBottleMax.get());

        for (Potion potion : BuiltInRegistries.POTION) {
            if (potion != Potions.EMPTY){
                ItemStack drugMin = PotionUtils.setPotion(new ItemStack(ModItems.drugMin.get()), potion);
                ItemStack drug = PotionUtils.setPotion(new ItemStack(ModItems.drug.get()), potion);
                ItemStack drugMax = PotionUtils.setPotion(new ItemStack(ModItems.drugMax.get()), potion);
                ItemStack potionItem = PotionUtils.setPotion(new ItemStack(Items.POTION), potion);
                ItemStack potionItemSplash = PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), potion);
                ItemStack potionItemLingering = PotionUtils.setPotion(new ItemStack(Items.LINGERING_POTION), potion);

                smithing(consumer, potionItem, drugBottleMin, drugMin, "");
                smithing(consumer, potionItemSplash, drugBottleMin, drugMin, "splash");
                smithing(consumer, potionItemLingering, drugBottleMin, drugMin, "lingering");
                smithing(consumer, potionItem, drugBottle, drug, "");
                smithing(consumer, potionItemSplash, drugBottle, drug, "splash");
                smithing(consumer, potionItemLingering, drugBottle, drug, "lingering");
                smithing(consumer, potionItem, drugBottleMax, drugMax, "");
                smithing(consumer, potionItemSplash, drugBottleMax, drugMax, "splash");
                smithing(consumer, potionItemLingering, drugBottleMax, drugMax, "lingering");
            }
        }

    }

    private static void smithing(Consumer<FinishedRecipe> consumer, ItemStack base, ItemStack addon, ItemStack result, String potionType){
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(new ItemStack(ModItems.letter.get())), Ingredient.of(base), Ingredient.of(addon), RecipeCategory.BREWING, result.getItem()).unlocks("item", has(result.getItem())).save(consumer, getRes(result, potionType));
    }

    /**
     * 获取药剂合成配方id
     * @param stack 合成的药剂
     * @param s 不同类型药水区分id
     */
    private static ResourceLocation getRes(ItemStack stack, String s){
        String string = stack.getItem().getDescriptionId().split("\\.")[2];
        Potion potion = PotionUtils.getPotion(stack.getOrCreateTag());
        String str = "_";
        StringBuilder res = new StringBuilder();
        res.append(string);
        res.append(str);
        res.append(getPotionInfo(potion));
        if (!"".equals(s)){
            res.append(str);
            res.append(s);
        }
        return RlUtil.fa(res.toString());
    }

    /**
     * 获取药水信息
     */
    private static String getPotionInfo(Potion potion){
        StringBuilder s = new StringBuilder();
        s.append(potion.getName(""));
        for (MobEffectInstance effect : potion.getEffects()) {
            s.append(effect.getAmplifier());
            s.append(effect.getDuration());
        }

        return s.toString();
    }
}
