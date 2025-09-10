package net.greenbot.item;
import net.greenbot.Mccourse;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;


public class HammerItem extends Item {

    public HammerItem(Item.Settings settings) {
        super(settings);
    }

    public static int getRadius(ItemStack stack, PlayerEntity player) {
        Registry<Enchantment> enchantmentRegistry = player.getRegistryManager()
                .getOrThrow(RegistryKeys.ENCHANTMENT);

        RegistryEntry<Enchantment> enchantmentEntry = enchantmentRegistry.getEntry(Identifier.of(Mccourse.MOD_ID, "drill")).orElseThrow();
        if(stack.contains(ModComponents.BREAK_RADIUS)) {
            if (stack.get(ModComponents.BREAK_RADIUS) < 0) return 0;
            return stack.get(ModComponents.BREAK_RADIUS);
        }
        if(EnchantmentHelper.getEnchantments(stack).getEnchantments().contains(enchantmentEntry)) {
            //Enchantment enchantment = MinecraftClient.getInstance().world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).get(EnchantmentGenerator.DRILL_ENCHANTMENT);
            return EnchantmentHelper.getLevel(enchantmentEntry, stack) + 1;

        }
        return 1;
    }

    public static BlockPos[][] getRelevantBlocks(Direction direction, int radius, BlockPos pos) {
        BlockPos[][] result = new BlockPos[2 * radius + 1][2 * radius + 1];
        switch(direction) {
            case EAST:
            case WEST:
                for (int i = -radius; i <= radius; i++) {
                    for (int j = -radius; j <= radius; j++) {
                        result[radius+i][radius+j] = new BlockPos(pos.getX(), pos.getY() + i, pos.getZ() + j);
                    }
                }
                break;

            case NORTH:
            case SOUTH:
                for (int i = -radius; i <= radius; i++) {
                    for (int j = -radius; j <= radius; j++) {
                        result[radius+i][radius+j] = new BlockPos(pos.getX() + i, pos.getY() + j, pos.getZ());
                    }
                }
                break;

            case UP:
            case DOWN:
                for (int i = -radius; i <= radius; i++) {
                    for (int j = -radius; j <= radius; j++) {
                        result[radius+i][radius+j] = new BlockPos(pos.getX() + i, pos.getY(), pos.getZ() + j);
                    }
                }
                break;
        }

        return result;
    }




}
