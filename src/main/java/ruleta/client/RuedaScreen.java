package ruleta.client;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import ruleta.GestoPayload;
import ruleta.Ruleta;

public class RuedaScreen extends Screen {
    private static final String[] NOMBRES = {"Arriba", "Abajo", "Dedo medio", "Paz", "Saludar", "Señalar", "Puño", "Ok", "Rock", "Aplaudir"};
    private int elegido = -1;

    public RuedaScreen() {
        super(Text.literal("Gestos"));
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int cx = width / 2, cy = height / 2;
        double dx = mouseX - cx, dy = mouseY - cy;
        int n = NOMBRES.length;
        elegido = -1;
        if (dx * dx + dy * dy > 400) {
            double a = (Math.atan2(dy, dx) + Math.PI / 2 + 2 * Math.PI) % (2 * Math.PI);
            elegido = (int) Math.round(a / (2 * Math.PI / n)) % n;
        }
        for (int i = 0; i < n; i++) {
            double a = -Math.PI / 2 + i * 2 * Math.PI / n;
            int x = cx + (int) (Math.cos(a) * 95), y = cy + (int) (Math.sin(a) * 75);
            boolean si = i == elegido;
            ctx.fill(x - 32, y - 10, x + 32, y + 10, si ? 0xE0902020 : 0xA0101014);
            ctx.drawCenteredTextWithShadow(textRenderer, NOMBRES[i], x, y - 4, si ? 0xFFFFE080 : 0xFFDDDDDD);
        }
        ctx.drawCenteredTextWithShadow(textRenderer, "Gestos", cx, cy - 4, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (elegido >= 0) ClientPlayNetworking.send(new GestoPayload(Ruleta.GESTOS.get(elegido)));
        close();
        return true;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
