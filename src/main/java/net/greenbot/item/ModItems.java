package net.greenbot.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.greenbot.Mccourse;
import net.greenbot.block.ModBlocks;
import net.minecraft.client.data.Model;
import net.minecraft.client.data.Models;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.function.Function;

public class ModItems {
    public static ArrayList<Item> items = new ArrayList<>();
    public static final RegistryKey<ItemGroup> MOD_ITEM_GROUP_KEY = RegistryKey.of(Registries.ITEM_GROUP.getKey(), Identifier.of(Mccourse.MOD_ID, "item_group"));
    public static final ItemGroup MOD_ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.SUSPICIOUS_SUBSTANCE))
            .displayName(Text.translatable("itemGroup.mod_item_group"))
            .entries((displayContext, entries) -> {
                for (Item item : items) {
                    entries.add(new ItemStack(item));
                }
            }).build();

    public static final Item SUSPICIOUS_SUBSTANCE = register("suspicious_substance", SuspiciousSubstanceItem::new, new Item.Settings().useRemainder(Items.ACACIA_LOG));
    public static final Item WOODEN_HAMMER = register("wooden_hammer",       HammerItem::new, new Item.Settings().pickaxe(ToolMaterial.WOOD,      1.0F, -3F));
    public static final Item STONE_HAMMER = register("stone_hammer",         HammerItem::new, new Item.Settings().pickaxe(ToolMaterial.STONE,     1.0F, -3F));
    public static final Item IRON_HAMMER = register("iron_hammer",           HammerItem::new, new Item.Settings().pickaxe(ToolMaterial.IRON,      1.0F, -3F));
    public static final Item GOLDEN_HAMMER = register("golden_hammer",       HammerItem::new, new Item.Settings().pickaxe(ToolMaterial.GOLD,      1.0F, -3F));
    public static final Item DIAMOND_HAMMER = register("diamond_hammer",     HammerItem::new, new Item.Settings().pickaxe(ToolMaterial.DIAMOND,   1.0F, -3F));
    public static final Item NETHERITE_HAMMER = register("netherite_hammer", HammerItem::new, new Item.Settings().pickaxe(ToolMaterial.NETHERITE, 1.0F, -3F));

        public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
            RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Mccourse.MOD_ID, name));
            Item item = itemFactory.apply(settings.registryKey(itemKey));
            Registry.register(Registries.ITEM, itemKey, item);
            items.add(item);
            return item;
        }
        public static void init() {
            Mccourse.LOGGER.info("Registering ModItems");
            Registry.register(Registries.ITEM_GROUP, MOD_ITEM_GROUP_KEY, MOD_ITEM_GROUP);
        }

    }
