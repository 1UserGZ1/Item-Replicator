package com.dyxiaojiazi.item_replicator;

import com.dyxiaojiazi.item_replicator.item.AdvancedReplicatorItem;
import com.dyxiaojiazi.item_replicator.item.OrdinaryReplicatorItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(ItemReplicatorMod.MODID)
public class ItemReplicatorMod {
    public static final String MODID = "item_replicator";

    // 注册物品
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    // 注册创造模式标签页
    private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<Item> ORDINARY_REPLICATOR = ITEMS.register("ordinary_item_replicator",
            () -> new OrdinaryReplicatorItem(new Item.Properties().stacksTo(64)));

    public static final RegistryObject<Item> ADVANCED_REPLICATOR = ITEMS.register("advanced_item_replicator",
            () -> new AdvancedReplicatorItem(new Item.Properties().stacksTo(64)));

    public static final RegistryObject<CreativeModeTab> ITEM_REPLICATOR_TAB = CREATIVE_MODE_TABS.register("item_replicator_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ADVANCED_REPLICATOR.get()))
                    .title(Component.translatable("itemGroup.item_replicator"))
                    .displayItems((parameters, output) -> {
                        output.accept(ORDINARY_REPLICATOR.get());
                        output.accept(ADVANCED_REPLICATOR.get());
                    })
                    .build());

    public ItemReplicatorMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus); // 注册标签页
        MinecraftForge.EVENT_BUS.register(this);
    }
}