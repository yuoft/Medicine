package com.yuo.medicine.Item;

import com.yuo.medicine.Medicine;
import com.yuo.medicine.RlUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ModTemplate extends SmithingTemplateItem {
    private final static Component appliesTo = Component.translatable("medicine.info.template.appliesTo").withStyle(ChatFormatting.BLUE);
    private final static Component ingredients = Component.translatable("medicine.info.template.ingredients").withStyle(ChatFormatting.BLUE);
    private final static Component upgradeDescription = Component.translatable("medicine.info.template.upgradeDescription").withStyle(ChatFormatting.GRAY);
    private final static Component baseSlotDescription = Component.translatable("medicine.info.template.baseSlotDescription");
    private final static Component additionsSlotDescription = Component.translatable("medicine.info.template.additionsSlotDescription");
    private final static List<ResourceLocation> baseSlotEmptyIcons = createMedicineIconList();
    private final static List<ResourceLocation> additionalSlotEmptyIcons = createMedicineIconEmptyList();
    private final static Component INGREDIENTS_TITLE = Component.translatable(Util.makeDescriptionId("item", RlUtil.def("smithing_template.ingredients"))).withStyle(ChatFormatting.GRAY);
    private final static Component APPLIES_TO_TITLE = Component.translatable(Util.makeDescriptionId("item", RlUtil.def("smithing_template.applies_to"))).withStyle(ChatFormatting.GRAY);

    public ModTemplate() {
        super(appliesTo, ingredients, upgradeDescription, baseSlotDescription, additionsSlotDescription, baseSlotEmptyIcons, additionalSlotEmptyIcons);
    }

    private static List<ResourceLocation> createMedicineIconList() {
        return List.of(RlUtil.fa("item/empty_potion0"), RlUtil.fa("item/empty_potion1"), RlUtil.fa("item/empty_potion2"));
    }

    private static List<ResourceLocation> createMedicineIconEmptyList() {
        return List.of(RlUtil.fa("item/empty_drug0"), RlUtil.fa("item/empty_drug1"), RlUtil.fa("item/empty_drug2"));
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> components, TooltipFlag flag) {
        Item item = stack.getItem();
        if (item == ModItems.letter.get()) {
            components.add(upgradeDescription);
            components.add(Component.translatable("medicine.info.letter"));
            components.add(CommonComponents.EMPTY);
            components.add(APPLIES_TO_TITLE);
            components.add(CommonComponents.space().append(appliesTo));
            components.add(INGREDIENTS_TITLE);
            components.add(CommonComponents.space().append(ingredients));
        }
    }
}
