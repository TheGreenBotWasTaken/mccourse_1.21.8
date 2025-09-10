package net.greenbot.datagen.provider;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class MccourseEnglishLangProvider extends FabricLanguageProvider {
    public MccourseEnglishLangProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        // Specifying en_us is optional, as it's the default language code
        super(dataOutput, "en_us", registryLookup);
    }
    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup wrapperLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("item.mccourse.suspicious_substance", "Suspicious Substance");
        translationBuilder.add("itemGroup.mod_item_group", "Mod Item Group");
        translationBuilder.add("block.mccourse.steel_block", "Block of Steel");
        translationBuilder.add("item.mccourse.wooden_hammer", "Wooden Hammer");
        translationBuilder.add("item.mccourse.stone_hammer", "Stone Hammer");
        translationBuilder.add("item.mccourse.iron_hammer", "Iron Hammer");
        translationBuilder.add("item.mccourse.golden_hammer", "Golden Hammer");
        translationBuilder.add("item.mccourse.diamond_hammer", "Diamond Hammer");
        translationBuilder.add("item.mccourse.netherite_hammer", "Netherite Hammer");
        translationBuilder.add("item.mccourse.hammer.tooltip", "Mines Blocks in a %1$sx%1$s area");
        translationBuilder.add("enchantment.mccourse.drill", "Drill");


    }
}
