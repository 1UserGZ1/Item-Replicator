package com.dyxiaojiazi.item_replicator.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public abstract class ReplicatorItemBase extends Item {
    public ReplicatorItemBase(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack replicatorStack = player.getItemInHand(hand);
        // 获取另一只手上的物品
        InteractionHand otherHand = hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        ItemStack targetStack = player.getItemInHand(otherHand);

        if (targetStack.isEmpty()) {
            // 另一只手没有物品
            if (level.isClientSide) {
                player.displayClientMessage(Component.translatable("message.item_replicator.no_target"), true);
            }
            return InteractionResultHolder.fail(replicatorStack);
        }

        // 检查是否允许复制（子类实现具体规则）
        if (!canCopy(targetStack, player)) {
            if (level.isClientSide) {
                player.displayClientMessage(Component.translatable("message.item_replicator.cannot_copy"), true);
            }
            return InteractionResultHolder.fail(replicatorStack);
        }

        // 执行复制
        if (!level.isClientSide) {
            // 创建目标物品的一个副本，数量为1
            ItemStack result = targetStack.copy();
            result.setCount(1);

            // 创造模式不消耗复制器，但生成物品
            if (player.isCreative()) {
                // 尝试给玩家结果物品，背包满则掉落
                if (!player.getInventory().add(result)) {
                    player.drop(result, false);
                }
            } else {
                // 生存模式：消耗一个复制器
                replicatorStack.shrink(1);
                if (replicatorStack.isEmpty()) {
                    // 如果复制器用完了，直接将该槽位设为结果物品
                    player.setItemInHand(hand, result);
                } else {
                    // 否则将结果物品加入背包或掉落
                    if (!player.getInventory().add(result)) {
                        player.drop(result, false);
                    }
                }
            }
        }

        return InteractionResultHolder.sidedSuccess(replicatorStack, level.isClientSide());
    }

    /**
     * 子类实现具体的复制限制
     */
    protected abstract boolean canCopy(ItemStack targetStack, Player player);
}