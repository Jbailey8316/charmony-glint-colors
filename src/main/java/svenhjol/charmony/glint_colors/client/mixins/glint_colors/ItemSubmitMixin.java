package svenhjol.charmony.glint_colors.client.mixins.glint_colors;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemDisplayContext;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import svenhjol.charmony.glint_colors.client.features.glint_color_templates.FoilColorHolder;
import svenhjol.charmony.glint_colors.client.features.glint_colors.GlintColors;

import java.util.List;

@Mixin(SubmitNodeStorage.ItemSubmit.class)
public class ItemSubmitMixin implements FoilColorHolder {
    @Unique
    private @Nullable DyeColor dyeColor;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void hookInit(PoseStack.Pose pose, ItemDisplayContext displayContext, int lightCoords, int overlayCoords,
                          int outlineColor, int[] tintLayers, List<BakedQuad> quads, RenderType renderType,
                          ItemStackRenderState.FoilType foilType, CallbackInfo ci) {
        dyeColor = GlintColors.feature().handlers.getTargetColor();
    }

    @Override
    public void setFoilColorFromItemStack(net.minecraft.world.item.ItemStack stack) {
        dyeColor = GlintColors.feature().common.get().handlers.get(stack);
    }

    @Override
    public @Nullable DyeColor getFoilColor() {
        return dyeColor;
    }
}
