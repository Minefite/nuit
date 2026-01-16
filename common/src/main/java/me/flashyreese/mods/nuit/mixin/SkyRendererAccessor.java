package me.flashyreese.mods.nuit.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(SkyRenderer.class)
public interface SkyRendererAccessor {
    @Accessor("SUN_LOCATION")
    static Identifier getSun() {
        return Identifier.withDefaultNamespace("textures/environment/sun.png");
    }

    @Accessor("MOON_LOCATION")
    static Identifier getMoonPhases() {
        return Identifier.withDefaultNamespace("textures/environment/moon_phases.png");
    }

    @Invoker("renderStars")
    void invokeRenderStars(float tickDelta, PoseStack poseStack);
}
