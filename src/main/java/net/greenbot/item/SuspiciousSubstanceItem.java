package net.greenbot.item;

import net.greenbot.Mccourse;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class SuspiciousSubstanceItem extends Item {
    public SuspiciousSubstanceItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {

        if (world.isClient) {
            return ActionResult.PASS;
        }
        user.getStackInHand(Hand.MAIN_HAND).decrement(1);
        Position pos = user.raycast(20, 0, false).getPos();

        LightningEntity lightningBolt = new LightningEntity(EntityType.LIGHTNING_BOLT, world);
        lightningBolt.setPosition(new Vec3d(pos.getX(), pos.getY(), pos.getZ()));
        world.spawnEntity(lightningBolt);


        return ActionResult.SUCCESS;
    }

}
