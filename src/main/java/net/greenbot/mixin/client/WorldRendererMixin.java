package net.greenbot.mixin.client;

import net.greenbot.datagen.provider.tagprovider.MccourseItemTagProvider;
import net.greenbot.item.HammerItem;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.*;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;


@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
    @Redirect(
            method = "renderBlockDamage",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/block/BlockRenderManager;renderDamage(Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;)V"
            )
    )
    private void redirectRenderDamage(
            BlockRenderManager blockRenderManager,
            BlockState state,
            BlockPos pos,
            BlockRenderView world,
            MatrixStack matrices,
            VertexConsumer vertexConsumer
    ) {



        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        blockRenderManager.renderDamage(state, pos, world, matrices, vertexConsumer);
        if (player.getStackInHand(Hand.MAIN_HAND).isIn(MccourseItemTagProvider.HAMMERS) && player.raycast(20, 0, false) instanceof BlockHitResult hitResult) {
            BlockPos[][] drawingPositions = HammerItem.getRelevantBlocks(hitResult.getSide(), HammerItem.getRadius(player.getStackInHand(Hand.MAIN_HAND), player), pos);
            for (BlockPos[] current : drawingPositions) {
                for (BlockPos toDraw : current) {
                    BlockState targetBlockState = MinecraftClient.getInstance().world.getBlockState(toDraw);
                    if (!(pos.equals(toDraw)) && player.getStackInHand(Hand.MAIN_HAND).isSuitableFor(targetBlockState)) {
                        matrices.push();
                        matrices.translate(toDraw.getX() - pos.getX(),toDraw.getY() - pos.getY(),toDraw.getZ() - pos.getZ());
                        blockRenderManager.renderDamage(world.getBlockState(toDraw), toDraw, world, matrices, vertexConsumer);
                        matrices.pop();
                    }
                }
            }
        }
    }
}

