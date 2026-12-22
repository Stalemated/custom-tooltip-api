package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.stalemated.customtooltips.api.TooltipHeader;
import com.stalemated.customtooltips.core.CurrentTooltip;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.MultiBufferSource;
import org.joml.Matrix4f;

public record ItemTooltipHeader(List<ClientTooltipComponent> title) implements TooltipHeader {
    private static final int SEPARATOR_MARGIN = 1;
    private static final int SEPARATOR_SPACE = 4;

    public ItemTooltipHeader {
        title = List.copyOf(title);
    }

    @Override
    public TooltipHeader withTitle(List<ClientTooltipComponent> newTitle) {
        return new ItemTooltipHeader(newTitle);
    }

    @Override
    public int getHeight() {
        return titleHeight() + SEPARATOR_SPACE;
    }

    @Override
    public int getWidth(Font font) {
        return this.title.stream().mapToInt(line -> line.getWidth(font)).max().orElse(0);
    }

    @Override
    public void renderText(Font font, int x, int y, Matrix4f matrix, MultiBufferSource.BufferSource buffer) {
        int lineY = y;
        for (ClientTooltipComponent line : this.title) {
            line.renderText(font, x, lineY, matrix, buffer);
            lineY += line.getHeight();
        }
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics graphics) {
        int lineY = y;
        for (ClientTooltipComponent line : this.title) {
            line.renderImage(font, x, lineY, graphics);
            lineY += line.getHeight();
        }

        TitleSeparator separator = CurrentTooltip.separator();
        if (separator != null) separator.draw(graphics, lineY + SEPARATOR_MARGIN);
    }

    private int titleHeight() {
        return this.title.stream().mapToInt(ClientTooltipComponent::getHeight).sum();
    }
}
//?}
