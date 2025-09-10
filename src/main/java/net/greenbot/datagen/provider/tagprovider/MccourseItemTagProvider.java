package net.greenbot.datagen.provider.tagprovider;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.greenbot.Mccourse;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

public class MccourseItemTagProvider extends FabricTagProvider.ItemTagProvider {

    public static final TagKey<Item> HAMMERS = TagKey.of(RegistryKeys.ITEM, Identifier.of(Mccourse.MOD_ID, "hammers"));
    public MccourseItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getTagBuilder(ItemTags.PICKAXES)
                .add(Identifier.of(Mccourse.MOD_ID, "wooden_hammer"))
                .add(Identifier.of(Mccourse.MOD_ID, "stone_hammer"))
                .add(Identifier.of(Mccourse.MOD_ID, "iron_hammer"))
                .add(Identifier.of(Mccourse.MOD_ID, "golden_hammer"))
                .add(Identifier.of(Mccourse.MOD_ID, "diamond_hammer"))
                .add(Identifier.of(Mccourse.MOD_ID, "netherite_hammer"));

        getTagBuilder(HAMMERS)
                .add(Identifier.of(Mccourse.MOD_ID, "wooden_hammer"))
                .add(Identifier.of(Mccourse.MOD_ID, "stone_hammer"))
                .add(Identifier.of(Mccourse.MOD_ID, "iron_hammer"))
                .add(Identifier.of(Mccourse.MOD_ID, "golden_hammer"))
                .add(Identifier.of(Mccourse.MOD_ID, "diamond_hammer"))
                .add(Identifier.of(Mccourse.MOD_ID, "netherite_hammer"));
    }
}