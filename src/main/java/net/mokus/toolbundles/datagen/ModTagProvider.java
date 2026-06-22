package net.mokus.toolbundles.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.mokus.toolbundles.item.ModItems;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModTagProvider extends FabricTagsProvider.ItemTagsProvider {


    public ModTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(ItemTags.BUNDLES)
                .add(ModItems.COPPER_TOOL_BUNDLE)
                .add(ModItems.GOLD_TOOL_BUNDLE)
                .add(ModItems.DIAMOND_TOOL_BUNDLE)
                .add(ModItems.IRON_TOOL_BUNDLE)
                .add(ModItems.NETHERITE_TOOL_BUNDLE);
    }
}
