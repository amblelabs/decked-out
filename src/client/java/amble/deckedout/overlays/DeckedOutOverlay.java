package amble.deckedout.overlays;

import amble.deckedout.registry.Card;
import amble.deckedout.registry.CardSheet;
import amble.deckedout.registry.CardSheetRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.joml.Vector2f;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


public class DeckedOutOverlay implements HudRenderCallback {
    private MinecraftClient mc = MinecraftClient.getInstance();
    private boolean cardsInitialized = false;
    private String[] cardRanks = new String[]{
            "A", "2", "3",
            "4", "5", "6", "7",
            "8", "9", "10",
            "J", "Q", "K", "O"};
    private Map<String, Card> cards = new ConcurrentHashMap<>();

    private void ensureCardsInitialized() {
        if (cardsInitialized) return;
        CardSheet sheet = CardSheetRegistry.TRADITIONAL;
        if (sheet == null) return;
        Identifier textureSheet = sheet.textureSheet();
        int columns = 13;
        for (int i = 0; i < cardRanks.length; i++) {
            int col = i % columns + 1;
            //int row = i / columns + 1;
            Vector2f sheetPos = new Vector2f(col * 12, 0);//row * 16);
            cards.put(cardRanks[i], new Card(textureSheet, cardRanks[i], sheetPos));
        }
        cardsInitialized = true;
    }


    @Override
    public void onHudRender(DrawContext drawContext, float v) {
        ensureCardsInitialized();
        TextRenderer textRenderer = mc.textRenderer;
        MatrixStack stack = drawContext.getMatrices();
        int width = drawContext.getScaledWindowWidth();
        int height = drawContext.getScaledWindowHeight();
        int j = width / 2;
        int h = height / 2;

        stack.push();
        String string = "^";
        Text text = Text.literal(string);
        stack.translate(j - ((textRenderer.getWidth(text) / 2) + 5), h + 120, 0);
        stack.scale(3f, 3f, 1f);

        drawContext.drawText(textRenderer, text, 0, 0, 0xffffff, false);

        stack.pop();

        stack.push();
        stack.translate((j - 100) - 6 * 3, h + 80, 0);
        stack.scale(3f, 3f, 1f);
        drawCard(drawContext, "4", 0, 0, 0, 1, 22.5f, 0);
        stack.pop();

        stack.push();
        stack.translate((j - 50) - 6 * 3, h + 80, 0);
        stack.scale(3f, 3f, 1f);
        drawCard(drawContext, "7", 1, 0, 0, 1, 10, 0);
        stack.pop();

        stack.push();
        stack.translate(j - 6 * 3, h + 65, 0);
        stack.scale(3f, 3f, 1f);
        drawCard(drawContext, "K", 0, 0, 0, 1, 0, 0);
        stack.pop();

        stack.push();
        stack.translate(50 + j - 6 * 3, h + 80, 0);
        stack.scale(3f, 3f, 1f);
        drawCard(drawContext, "3", 2, 0, 0, 1, 0, 0);
        stack.pop();

        stack.push();
        stack.translate(100 + j - 6 * 3, h + 80, 0);
        stack.scale(3f, 3f, 1f);
        drawCard(drawContext, "6", 1, 0, 0, 1, 0, 0);
        stack.pop();
    }

    private void drawCard(DrawContext context, String cardRank, int row, int x, int y, float scale, float roll, float yaw) {
        MatrixStack stack = context.getMatrices();
        Card card = getCard(cardRank);
        Identifier texture = card.textureSheet();
        Vector2f position = card.position();
        stack.translate(0, 0, 0);
        stack.multiply(RotationAxis.NEGATIVE_Z.rotationDegrees(roll));
        stack.multiply(RotationAxis.NEGATIVE_Y.rotationDegrees(yaw));
        context.drawTexture(texture, x, y, (int) position.x,
                (int) position.y + (row * 16), 12, 16, 168, 64);
    }

    private Card getCard(String cardRank) {
        return cards.get(cardRank);
    }
}
