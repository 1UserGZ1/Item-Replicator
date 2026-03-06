package com.dyxiaojiazi.item_replicator.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class AdvancedReplicatorItem extends ReplicatorItemBase {
    public AdvancedReplicatorItem(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean canCopy(ItemStack targetStack, Player player) {
        return true; // 无任何限制
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.item_replicator.advanced_replicator")
                .withStyle(ChatFormatting.GRAY));
    }
}