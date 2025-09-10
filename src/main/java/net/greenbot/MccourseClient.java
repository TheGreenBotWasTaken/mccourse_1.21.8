package net.greenbot;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.greenbot.datagen.provider.tagprovider.MccourseItemTagProvider;
import net.greenbot.item.HammerItem;
import net.greenbot.mixin.WorldRendererAccessors;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;

public class MccourseClient implements ClientModInitializer {


    @Override
    public void onInitializeClient() {
        WorldRenderEvents.BLOCK_OUTLINE.register(
                        (worldRenderContext, blockOutlineContext) -> {
                            ClientPlayerEntity player = MinecraftClient.getInstance().player;
                            if (player.getStackInHand(Hand.MAIN_HAND).isIn(MccourseItemTagProvider.HAMMERS)
                                    && player.raycast(20, 0, false) instanceof BlockHitResult hitResult) {

                                Entity cameraEntity = MinecraftClient.getInstance().getCameraEntity();
                                BlockPos targetedPos = blockOutlineContext.blockPos();
                                int color = -16777216;
                                MatrixStack matrixStack = worldRenderContext.matrixStack();
                                Camera camera = worldRenderContext.camera();

                                RenderLayer renderLayer = RenderLayer.getLines();
                                VertexConsumer vertexConsumer = worldRenderContext.consumers().getBuffer(renderLayer);

                                //VertexConsumer vertexConsumer = MinecraftClient.getInstance().getBufferBuilders().getOutlineVertexConsumers().getBuffer(renderLayer); if problems use this, in the docs it says not safely used??

                                    BlockPos[][] drawingPositions = HammerItem.getRelevantBlocks(hitResult.getSide(), HammerItem.getRadius(player.getStackInHand(Hand.MAIN_HAND), player), targetedPos);
                                    for (BlockPos[] current : drawingPositions) {
                                        for (BlockPos toDraw : current) {
                                            BlockState targetBlockState = MinecraftClient.getInstance().world.getBlockState(toDraw);
                                            if (player.getStackInHand(Hand.MAIN_HAND).isSuitableFor(targetBlockState)) {
                                                ((WorldRendererAccessors) worldRenderContext.worldRenderer()).invokeDrawBlockOutline(
                                                        matrixStack,
                                                        vertexConsumer,
                                                        cameraEntity,
                                                        camera.getPos().getX(),
                                                        camera.getPos().getY(),
                                                        camera.getPos().getZ(),
                                                        toDraw,
                                                        targetBlockState,
                                                        color
                                                );
                                            }


                                        }
                                    }


                            }

//                                VertexRendering.drawOutline(
//                                        matrixStack,
//                                        vertexConsumer,
//                                        state.getOutlineShape(worldRenderContext.world(), targetedPos, ShapeContext.of(cameraEntity)),
//                                        targetedPos.getX() - camera.getPos().x,
//                                        targetedPos.getY() - camera.getPos().y,
//                                        targetedPos.getZ() - camera.getPos().z,
//                                        color
//                                );
//                                without mixin


                            return true;

                        }
                        );


        ClientPlayConnectionEvents.JOIN.register((clientPlayNetworkHandler, packetSender, minecraftClient) -> {
            Mccourse.LOGGER.info("Client play network handler joined");
            clientPlayNetworkHandler.sendChatMessage("hi i joined");
        });
    }

}
