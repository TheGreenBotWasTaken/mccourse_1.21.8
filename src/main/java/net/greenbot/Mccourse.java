package net.greenbot;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.greenbot.block.ModBlocks;
import net.greenbot.datagen.provider.tagprovider.MccourseItemTagProvider;
import net.greenbot.item.HammerItem;
import net.greenbot.item.ModComponents;
import net.greenbot.item.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ToolComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.stat.Stats;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.GameMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.greenbot.item.HammerItem.getRelevantBlocks;

public class Mccourse implements ModInitializer {
	public static final String MOD_ID = "mccourse";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.initialize();
		ModItems.init();
		ModComponents.initialize();
		PlayerBlockBreakEvents.BEFORE.register((world, player, blockPos, blockState, blockEntity) -> {
			if (!player.getWorld().isClient() && player instanceof ServerPlayerEntity serverPlayer && serverPlayer.getStackInHand(Hand.MAIN_HAND).isIn(MccourseItemTagProvider.HAMMERS) && serverPlayer.raycast(20, 0, false) instanceof BlockHitResult hitResult) {
				ItemStack stack = serverPlayer.getStackInHand(Hand.MAIN_HAND);
				ToolComponent toolComponent = stack.get(DataComponentTypes.TOOL);
				BlockPos[][] miningPositions = getRelevantBlocks(hitResult.getSide(), HammerItem.getRadius(player.getStackInHand(Hand.MAIN_HAND), player), blockPos);
				for (BlockPos[] current : miningPositions) {
					for (BlockPos toMine : current) {
						BlockState target = world.getBlockState(toMine);
						if (stack.isSuitableFor(target) && !(blockPos.equals(toMine))) { //alternatively use canMine() to also mine things that arent typically mined with pickaxes (dirt gravel etc.)
							serverPlayer.incrementStat(Stats.MINED.getOrCreateStat(target.getBlock()));
							serverPlayer.addExhaustion(0.003F);
							serverPlayer.getWorld().breakBlock(toMine, !(serverPlayer.getGameMode() == GameMode.CREATIVE), serverPlayer);
							stack.damage(toolComponent.damagePerBlock(), serverPlayer, EquipmentSlot.MAINHAND);

						}
					}
				}
			}
			return true;







		});


	}

}