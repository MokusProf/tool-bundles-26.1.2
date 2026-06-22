package net.mokus.toolbundles.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.mokus.toolbundles.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);
                
                shaped(RecipeCategory.MISC, ModItems.COPPER_TOOL_BUNDLE)
                        .define('X', Items.COPPER_INGOT)
                        .define('Y', Items.STRING)
                        .pattern(" Y ")
                        .pattern("X X")
                        .pattern("XXX")
                        .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT))
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.GOLD_TOOL_BUNDLE)
                        .define('X', Items.GOLD_INGOT)
                        .define('Y', ModItems.COPPER_TOOL_BUNDLE)
                        .pattern("XXX")
                        .pattern("XYX")
                        .pattern("XXX")
                        .unlockedBy("has_copper_bundle", has(ModItems.COPPER_TOOL_BUNDLE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.IRON_TOOL_BUNDLE)
                        .define('X', Items.IRON_INGOT)
                        .define('Y', ModItems.GOLD_TOOL_BUNDLE)
                        .pattern("XXX")
                        .pattern("XYX")
                        .pattern("XXX")
                        .unlockedBy("has_copper_bundle", has(ModItems.COPPER_TOOL_BUNDLE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.DIAMOND_TOOL_BUNDLE)
                        .define('X', Items.DIAMOND)
                        .define('Y', ModItems.IRON_TOOL_BUNDLE)
                        .pattern("XXX")
                        .pattern("XYX")
                        .pattern("XXX")
                        .unlockedBy("has_copper_bundle", has(ModItems.COPPER_TOOL_BUNDLE))
                        .save(output);
                netheriteSmithing(ModItems.DIAMOND_TOOL_BUNDLE,RecipeCategory.MISC,ModItems.NETHERITE_TOOL_BUNDLE);
            }
        };
    }


    @Override
    public String getName() {
        return "Tool Bundles";
    }
}
