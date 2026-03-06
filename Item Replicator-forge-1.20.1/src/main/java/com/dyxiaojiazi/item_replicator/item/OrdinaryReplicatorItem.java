package com.dyxiaojiazi.item_replicator.item;

import com.dyxiaojiazi.item_replicator.ItemReplicatorMod;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class OrdinaryReplicatorItem extends ReplicatorItemBase {
    public OrdinaryReplicatorItem(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean canCopy(ItemStack targetStack, Player player) {
        // 不能复制高级复制器
        if (targetStack.getItem() == ItemReplicatorMod.ADVANCED_REPLICATOR.get()) {
            return false;
        }

        // 禁止复制附魔物品
        if (targetStack.isEnchanted()) {
            return false;
        }

        // 禁止复制下界合金类物品（包括远古残骸）
        String registryName = ForgeRegistries.ITEMS.getKey(targetStack.getItem()).toString();
        if (registryName.contains("netherite") || registryName.contains("ancient_debris")) {
            return false;
        }

        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.item_replicator.ordinary_replicator")
                .withStyle(ChatFormatting.GRAY));
    }
}