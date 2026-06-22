package net.mokus.toolbundles;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.mokus.toolbundles.datagen.ModLanguageProvider;
import net.mokus.toolbundles.datagen.ModModelProvider;
import net.mokus.toolbundles.datagen.ModRecipeProvider;
import net.mokus.toolbundles.datagen.ModTagProvider;

public class ToolBundlesDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModLanguageProvider::new);
		pack.addProvider(ModTagProvider::new);
		pack.addProvider(ModRecipeProvider::new);

	}
}
