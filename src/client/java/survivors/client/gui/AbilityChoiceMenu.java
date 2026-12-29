package survivors.client.gui;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import survivors.Ability;

public class AbilityChoiceMenu extends Screen {

    private final Ability ability1;
    private final Ability ability2;

    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int BUTTON_GAP = 4;

    public AbilityChoiceMenu(
            Component title,
            Ability ability1,
            Ability ability2
    ) {
        super(title);

        this.ability1 = ability1;
        this.ability2 = ability2;
    }

    @Override
    protected void init() {
        int centreX = this.width / 2;
        int centreY = this.height / 2;

        int totalHeight = BUTTON_HEIGHT * 2 + BUTTON_GAP;

        int startY = centreY - totalHeight / 2;

        addAbilityButton(
                ability1,
                centreX - BUTTON_WIDTH / 2,
                startY
        );

        addAbilityButton(
                ability2,
                centreX - BUTTON_WIDTH / 2,
                startY + BUTTON_HEIGHT + BUTTON_GAP
        );
    }

    private void addAbilityButton(Ability ability, int x, int y) {

        Button button = Button.builder(
                        Component.translatable(ability.name.toString()),
                        btn -> {
                            ClientPlayNetworking.send(
                                    new survivors.networking.ConfirmAbilityPacket(ability)
                            );

                            this.onClose();
                        }
                )
                .bounds(x, y, BUTTON_WIDTH, BUTTON_HEIGHT)
                .tooltip(Tooltip.create(ability.description))
                .build();

        this.addRenderableWidget(button);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {

        graphics.fill(
                0, 0,
                this.width, this.height,
                0x99000000
        );

        int centreX = this.width / 2;
        int centreY = this.height / 2;

        Component heading = Component.literal("Choose an ability");

        graphics.text(
                this.font,
                heading,
                centreX - this.font.width(heading) / 2,
                centreY - 75,
                0xFFFFFFFF,
                true
        );

        Component subtitle = Component.literal(
                "Select an ability to unlock"
        );

        graphics.text(
                this.font,
                subtitle,
                centreX - this.font.width(subtitle) / 2,
                centreY - 59,
                0xFFAAAAAA,
                false
        );

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}