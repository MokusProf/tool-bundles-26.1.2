package net.mokus.toolbundles.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.mokus.toolbundles.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModLanguageProvider extends FabricLanguageProvider {
    public ModLanguageProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModItems.COPPER_TOOL_BUNDLE,"Copper Tool Bundle");
        translationBuilder.add(ModItems.GOLD_TOOL_BUNDLE,"Gold Tool Bundle");
        translationBuilder.add(ModItems.IRON_TOOL_BUNDLE,"Iron Tool Bundle");
        translationBuilder.add(ModItems.DIAMOND_TOOL_BUNDLE,"Diamond Tool Bundle");
        translationBuilder.add(ModItems.NETHERITE_TOOL_BUNDLE,"Nether Tool Bundle");
    }
}
