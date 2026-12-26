package com.stalemated.customtooltips.gui;

//? if <1.21.2 {
import net.minecraft.resources.ResourceLocation;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OptionExampleTest {
    @ParameterizedTest
    @ValueSource(strings = {"item_model", "item_model_worn_armor", "title_separator", "tooltip_shadow", "rarity_border"})
    void everyExampleHasTheSizeItIsDrawnWith(String option) throws Exception {
        ResourceLocation texture = OptionExample.of(option).texture();
        BufferedImage image = ImageIO.read(OptionExampleTest.class.getResource("/assets/" + texture.getNamespace() + "/" + texture.getPath()));

        assertEquals(OptionExample.WIDTH, image.getWidth());
        assertEquals(OptionExample.HEIGHT, image.getHeight());
    }
}
//?}
