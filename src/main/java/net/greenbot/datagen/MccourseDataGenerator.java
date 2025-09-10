package net.greenbot.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.greenbot.datagen.provider.ModRecipeProvider;
import net.greenbot.datagen.provider.tagprovider.MccourseBlockTagProvider;
import net.greenbot.datagen.provider.tagprovider.MccourseItemTagProvider;
import net.greenbot.datagen.provider.MccourseEnglishLangProvider;

public class MccourseDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(MccourseModelProvider::new);
		pack.addProvider(MccourseEnglishLangProvider::new);

		pack.addProvider(MccourseBlockTagProvider::new);
		pack.addProvider(MccourseItemTagProvider::new);
		pack.addProvider(EnchantmentGenerator::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
