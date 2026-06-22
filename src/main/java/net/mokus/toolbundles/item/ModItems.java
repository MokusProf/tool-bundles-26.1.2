package net.mokus.toolbundles.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BundleContents;
import net.mokus.toolbundles.ToolBundles;

import java.util.function.Function;

public class ModItems {


    public static final Item COPPER_TOOL_BUNDLE = registerItem("copper_tool_bundle",
            props -> new ToolBundleItem(props, 2), new Item.Properties().stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));
    public static final Item GOLD_TOOL_BUNDLE = registerItem("gold_tool_bundle",
            props -> new ToolBundleItem(props, 4), new Item.Properties().stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));
    public static final Item IRON_TOOL_BUNDLE = registerItem("iron_tool_bundle",
            props -> new ToolBundleItem(props, 6), new Item.Properties().stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));
    public static final Item DIAMOND_TOOL_BUNDLE = registerItem("diamond_tool_bundle",
            props -> new ToolBundleItem(props, 8), new Item.Properties().stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));
    public static final Item NETHERITE_TOOL_BUNDLE = registerItem("netherite_tool_bundle",
            props -> new ToolBundleItem(props, 10), new Item.Properties().stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));





    public static <T extends Item> T registerItem(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ToolBundles.MOD_ID, name));
        T item = itemFactory.apply(settings.setId(itemKey));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register((creativeTab) -> creativeTab.accept(item));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    public static void init() {
    }

}
