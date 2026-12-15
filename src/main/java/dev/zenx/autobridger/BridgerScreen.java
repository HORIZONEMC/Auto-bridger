package dev.zenx.autobridger;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class BridgerScreen extends Screen {
    private static final int PURPLE = 0xFF9B5CFF;
    private static final int PANEL = 0xE9161224;
    private final List<Button> modeButtons = new ArrayList<>();

    public BridgerScreen() {
        super(Component.literal("ZENX AUTO BRIDGER"));
    }

    @Override
    protected void init() {
        modeButtons.clear();
        int left = this.width / 2 - 150;
        int top = Math.max(42, this.height / 2 - 105);
        int index = 0;

        for (Map.Entry<String, Boolean> entry : BridgeConfig.getModes().entrySet()) {
            final String mode = entry.getKey();
            int column = index % 2;
            int row = index / 2;
            int x = left + column * 154;
            int y = top + row * 27;
            Button button = Button.builder(modeLabel(mode), pressed -> {
                BridgeConfig.toggle(mode);
                pressed.setMessage(modeLabel(mode));
            }).bounds(x, y, 146, 22).build();
            modeButtons.add(button);
            addRenderableWidget(button);
            index++;
        }

        addRenderableWidget(Button.builder(Component.literal("ENABLE ALL"), button -> {
            BridgeConfig.getModes().keySet().forEach(mode -> BridgeConfig.setEnabled(mode, true));
            refreshModeLabels();
        }).bounds(left, top + 4 * 27 + 8, 146, 22).build());

        addRenderableWidget(Button.builder(Component.literal("DISABLE ALL"), button -> {
            BridgeConfig.getModes().keySet().forEach(mode -> BridgeConfig.setEnabled(mode, false));
            refreshModeLabels();
        }).bounds(left + 154, top + 4 * 27 + 8, 146, 22).build());

        addRenderableWidget(Button.builder(Component.literal("DONE"), button -> onClose())
                .bounds(this.width / 2 - 70, top + 4 * 27 + 39, 140, 22).build());
    }

    private Component modeLabel(String mode) {
        return Component.literal(mode + (BridgeConfig.isEnabled(mode) ? "  [ON]" : "  [OFF]"));
    }

    private void refreshModeLabels() {
        for (Button button : modeButtons) {
            String label = button.getMessage().getString();
            String mode = label.replace("  [ON]", "").replace("  [OFF]", "");
            button.setMessage(modeLabel(mode));
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        // Use a solid background: renderBackground() invokes Minecraft's blur pass,
        // which can crash on 1.21.11 when another screen effect already blurred this frame.
        graphics.fill(0, 0, this.width, this.height, 0xFF090711);

        int panelLeft = this.width / 2 - 160;
        int panelTop = Math.max(24, this.height / 2 - 128);
        graphics.fill(panelLeft, panelTop, panelLeft + 320, panelTop + 250, PANEL);
        graphics.fill(panelLeft, panelTop, panelLeft + 320, panelTop + 3, PURPLE);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, panelTop + 12, 0xFFFFFFFF);
        graphics.drawCenteredString(this.font,
                Component.literal("Toggle each bridging profile independently"),
                this.width / 2, panelTop + 27, 0xFFB8A9D6);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
