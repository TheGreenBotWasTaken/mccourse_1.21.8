package net.greenbot.item;

import com.mojang.serialization.Codec;
import net.greenbot.Mccourse;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModComponents {
    public static final ComponentType<Integer> BREAK_RADIUS = Registry.register(
            Registries.DATA_COMPONENT_TYPE,
            Identifier.of(Mccourse.MOD_ID, "break_radius"),
            ComponentType.<Integer>builder().codec(Codec.INT).build()
    );
    public static void initialize() {
        Mccourse.LOGGER.info("Registering  components for ", Mccourse.MOD_ID);
    }

}
