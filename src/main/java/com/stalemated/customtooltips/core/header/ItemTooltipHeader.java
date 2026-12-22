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

public record ItemTooltipHeader(List<ClientTooltipComponent> title, ItemModelBox model, Below below) implements TooltipHeader {
    private static final int SEPARATOR_MARGIN = 1;
    private static final int LINE_GAP = 2;

    enum Below {
        SEPARATOR(4), LINES(0), NOTHING(LINE_GAP);

        private final int space;

        Below(int space) {
            this.space = space;
        }
    }

    public ItemTooltipHeader {
        title = List.copyOf(title);
    }

    @Override
    public TooltipHeader withTitle(List<ClientTooltipComponent> newTitle) {
        return new ItemTooltipHeader(newTitle, this.model, this.below);
    }

    @Override
    public int modelWidth() {
        return this.model == null ? 0 : ItemModelBox.WIDTH;
    }

    @Override
    public int getHeight() {
        return contentHeight() + this.below.space;
    }

    @Override
    public int getWidth(Font font) {
        return modelWidth() + this.title.stream().mapToInt(line -> line.getWidth(font)).max().orElse(0);
    }

    @Override
    public void renderText(Font font, int x, int y, Matrix4f matrix, MultiBufferSource.BufferSource buffer) {
        int lineY = y + titleTop();
        for (ClientTooltipComponent line : this.title) {
            line.renderText(font, x + modelWidth(), lineY, matrix, buffer);
            lineY += line.getHeight();
        }
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics graphics) {
        int lineY = y + titleTop();
        for (ClientTooltipComponent line : this.title) {
            line.renderImage(font, x + modelWidth(), lineY, graphics);
            lineY += line.getHeight();
        }

        TitleSeparator separator = CurrentTooltip.separator();
        if (this.model != null) this.model.draw(graphics, x, y, separator == null ? 0 : separator.color());
        if (this.below == Below.SEPARATOR && separator != null) separator.draw(graphics, y + contentHeight() + SEPARATOR_MARGIN);
    }

    private int contentHeight() {
        return this.model == null ? titleHeight() : Math.max(titleHeight(), ItemModelBox.HEIGHT);
    }

    private int titleTop() {
        return this.model == null ? 0 : (contentHeight() + LINE_GAP - titleHeight()) / 2;
    }

    private int titleHeight() {
        return this.title.stream().mapToInt(ClientTooltipComponent::getHeight).sum();
    }
}
//?}
