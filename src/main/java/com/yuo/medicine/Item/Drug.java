package com.yuo.medicine.Item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;

import java.util.List;

public class Drug extends Item {

    public Drug(int durability) {
        super(new Properties().stacksTo(1).defaultDurability(durability));
    }

    //获取默认实例
    @Override
    public ItemStack getDefaultInstance() {
        return PotionUtils.setPotion(super.getDefaultInstance(), Potions.WATER);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity living) {
        if (living instanceof Player player) {

            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.CONSUME_ITEM.trigger(serverPlayer, stack);
            }

            if (!level.isClientSide) {
                for(MobEffectInstance instance : PotionUtils.getAllEffects(stack.getOrCreateTag())) {
                    if (instance.getEffect().isInstantenous()) {
                        instance.getEffect().applyInstantenousEffect(player, player, player, instance.getAmplifier(), 1.0D);
                    } else {
                        player.addEffect(new MobEffectInstance(instance));
                    }
                }
            }

            player.awardStat(Stats.ITEM_USED.get(this));
            if (!player.isCreative()) {
                if (stack.getDamageValue() == stack.getMaxDamage() - 1)
                    stack.shrink(1); //耐久高于1 消耗耐久
                else stack.hurtAndBreak(1, player, e -> e.broadcastBreakEvent(player.getUsedItemHand()));

                if (stack.isEmpty()) {
                    return new ItemStack(ModItems.drugBottle.get());
                }

                if (stack.getDamageValue() == stack.getMaxDamage()) { //给予空药剂瓶
                    player.getInventory().add(new ItemStack(ModItems.drugBottle.get()));
                }
            }


            return stack;
        }
        return super.finishUsingItem(stack, level, living);
    }

    //使用时间
    @Override
    public int getUseDuration(ItemStack stack) {
        return 32;
    }

    //使用动作

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable(this.getDescriptionId(), Component.translatable(PotionUtils.getPotion(stack).getName("drug.medicine.")));
    }

    //添加药水描述和染色

    @Override
    public void appendHoverText(ItemStack stack, @org.jetbrains.annotations.Nullable Level level, List<Component> components, TooltipFlag flag) {
        PotionUtils.addPotionTooltip(stack, components, 1.0F);
    }

    @Override
    public boolean isEnchantable(ItemStack stack) {
        return super.isEnchantable(stack) || !PotionUtils.getPotion(stack).getEffects().isEmpty();
    }
}
