package net.greenbot.mixin.client;


import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;

@Environment(EnvType.CLIENT)
@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {

//
//    @Inject(method = "onBlockBreakingProgress(Lnet/minecraft/network/packet/s2c/play/BlockBreakingProgressS2CPacket;)V", at = @At("TAIL"))
//    public void onBlockBreakingProgressMixin(BlockBreakingProgressS2CPacket packet, CallbackInfo ci) {
////        NetworkThreadUtils.forceMainThread(packet, MinecraftClient.getInstance().getNetworkHandler(), MinecraftClient.getInstance());
////         MinecraftClient.getInstance().world.setBlockBreakingInfo(packet.getEntityId(), packet.getPos(), packet.getProgress());
//        MinecraftClient.getInstance().world.setBlockBreakingInfo(packet.getEntityId(), packet.getPos().add(1,0,0), packet.getProgress());
//        int stage = packet.getProgress();
//        BlockPos pos = packet.getPos();
//        int entityId = packet.getEntityId();
//        Mccourse.LOGGER.info("a");
//
//        if (stage >= 0 && stage < 10) {
//            BlockBreakingInfo blockBreakingInfo = ((WorldRendererMixin) MinecraftClient.getInstance().worldRenderer).getBlockBreakingInfos().get(entityId);
//            if (blockBreakingInfo != null) {
//                this.removeBlockBreakingInfo(blockBreakingInfo);
//            }
//
//            if (blockBreakingInfo == null
//                    || blockBreakingInfo.getPos().getX() != pos.getX()
//                    || blockBreakingInfo.getPos().getY() != pos.getY()
//                    || blockBreakingInfo.getPos().getZ() != pos.getZ()) {
//                blockBreakingInfo = new BlockBreakingInfo(entityId, pos);
//                this.blockBreakingInfos.put(entityId, blockBreakingInfo);
//            }
//
//            blockBreakingInfo.setStage(stage);
//            blockBreakingInfo.setLastUpdateTick(this.ticks);
//            this.blockBreakingProgressions
//                    .computeIfAbsent(
//                            blockBreakingInfo.getPos().asLong(), (Long2ObjectFunction<? extends SortedSet<BlockBreakingInfo>>)(l -> Sets.<BlockBreakingInfo>newTreeSet())
//                    )
//                    .add(blockBreakingInfo);
//        } else {
//            BlockBreakingInfo blockBreakingInfox = this.blockBreakingInfos.remove(entityId);
//            if (blockBreakingInfox != null) {
//                this.removeBlockBreakingInfo(blockBreakingInfox);
//            }
//        }
//    }

}
