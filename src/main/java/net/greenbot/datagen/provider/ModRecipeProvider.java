package net.greenbot.datagen.provider;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.greenbot.item.ModItems;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.data.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;

import java.util.concurrent.CompletableFuture;

import static net.minecraft.data.recipe.RecipeGenerator.hasItem;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registryLookup, RecipeExporter exporter) {
        return new RecipeGenerator(registryLookup, exporter) {
            @Override
            public void generate() {
                RegistryWrapper.Impl<Item> itemLookup = registries.getOrThrow(RegistryKeys.ITEM);
                offerNetheriteUpgradeRecipe(ModItems.DIAMOND_HAMMER, RecipeCategory.TOOLS, ModItems.NETHERITE_HAMMER);
                createHammerRecipe(ItemTags.PLANKS, ModItems.WOODEN_HAMMER, this, Items.OAK_PLANKS).offerTo(exporter);
                createHammerRecipe(ItemTags.STONE_CRAFTING_MATERIALS, ModItems.STONE_HAMMER, this, Items.COBBLESTONE).offerTo(exporter);
                createHammerRecipe(Items.IRON_INGOT, ModItems.IRON_HAMMER, this).offerTo(exporter);
                createHammerRecipe(Items.GOLD_INGOT, ModItems.GOLDEN_HAMMER, this).offerTo(exporter);
                createHammerRecipe(Items.DIAMOND, ModItems.DIAMOND_HAMMER, this).offerTo(exporter);
            }
        };
    }

    @Override
    public String getName() {
        return "Mccourse Recipe Provider";
    }
    public static ShapedRecipeJsonBuilder createHammerRecipe(ItemConvertible material, Item out, RecipeGenerator generator) {
        return generator.createShaped(RecipeCategory.TOOLS, out, 1)
                .pattern("mmm")
                .pattern("mmm")
                .pattern(" w ")
                .input('w', Items.STICK)
                .input('m', material)
                .group("hammers") // Put it in a group called "multi_bench" - groups are shown in one slot in the recipe book
                .criterion(hasItem(material), generator.conditionsFromItem(Items.CRAFTING_TABLE));
    }
    public static ShapedRecipeJsonBuilder createHammerRecipe(TagKey<Item> material, Item out, RecipeGenerator generator, ItemConvertible criterionTrigger) {
        return generator.createShaped(RecipeCategory.TOOLS, out, 1)
                .pattern("mmm")
                .pattern("mmm")
                .pattern(" w ")
                .input('w', Items.STICK)
                .input('m', material)
                .group("hammers") // Put it in a group called "multi_bench" - groups are shown in one slot in the recipe book
                .criterion(hasItem(criterionTrigger), generator.conditionsFromItem(Items.CRAFTING_TABLE));
    }

}
