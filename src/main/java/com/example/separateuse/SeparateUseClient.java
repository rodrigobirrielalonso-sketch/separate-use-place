package com.example.separateuse;

import com.example.separateuse.mixin.MinecraftInvoker;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class SeparateUseClient implements ClientModInitializer {

    /** Es true solo mientras nuestra tecla "Colocar bloque" está colocando. */
    public static boolean allowPlacing = false;

    public static KeyMapping PLACE_KEY;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("separateuse", "main")
        );

        PLACE_KEY = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.separateuse.place",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (mc.player == null || mc.screen != null) return;

            while (PLACE_KEY.consumeClick()) {
                allowPlacing = true;
                try {
                    ((MinecraftInvoker) mc).separateuse$startUseItem();
                } finally {
                    allowPlacing = false;
                }
            }
        });
    }
}
