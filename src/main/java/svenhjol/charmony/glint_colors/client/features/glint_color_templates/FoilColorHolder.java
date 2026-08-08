package svenhjol.charmony.glint_colors.client.features.glint_color_templates;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.Nullable;

public interface FoilColorHolder {
    void setFoilColorFromItemStack(ItemStack stack);

    @Nullable DyeColor getFoilColor();
}
