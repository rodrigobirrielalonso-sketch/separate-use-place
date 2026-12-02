package com.example.separateuse.mixin;

import com.example.separateuse.SeparateUseClient;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.BlockItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    // El clic derecho llama a startUseItem(). Si llevas un bloque en la mano
    // y no estás usando la tecla "Colocar bloque", cancelamos la acción.
    @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
    private void separateuse$noPlaceOnRightClick(CallbackInfo ci) {
        if (SeparateUseClient.allowPlacing) return;

        Minecraft mc = (Minecraft) (Object) this;
        if (mc.player == null) return;

        boolean holdingBlock =
                mc.player.getMainHandItem().getItem() instanceof BlockItem
                || mc.player.getOffhandItem().getItem() instanceof BlockItem;

        if (holdingBlock) {
            ci.cancel();
        }
    }
}
