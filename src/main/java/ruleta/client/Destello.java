package ruleta.client;

import net.minecraft.client.gui.DrawContext;

/** Fogonazo en la camara al disparar y al recibir el chorro. */
public final class Destello {
    private static long disparo, golpe;

    public static void disparo() {
        disparo = System.currentTimeMillis();
    }

    public static void golpe() {
        golpe = System.currentTimeMillis();
    }

    private static float resto(long desde, float ms) {
        return Math.max(0f, 1f - (System.currentTimeMillis() - desde) / ms);
    }

    private static int color(float alfa, int rgb) {
        return ((int) (Math.min(1f, Math.max(0f, alfa)) * 255) << 24) | rgb;
    }

    public static void dibujar(DrawContext ctx) {
        int w = ctx.getScaledWindowWidth(), h = ctx.getScaledWindowHeight();
        float d = resto(disparo, 320f);
        if (d > 0f) ctx.fill(0, 0, w, h, color(0.45f * d * d, 0xFFE8B0));
        float g = resto(golpe, 1600f);
        if (g > 0f) {
            float blanco = resto(golpe, 450f);
            ctx.fill(0, 0, w, h, color(0.85f * blanco * blanco, 0xFFFFFF));
            ctx.fill(0, 0, w, h, color(0.22f * g, 0x3AA8FF));
            ctx.fillGradient(0, 0, w, h / 3, color(0.8f * g, 0x1466C8), color(0f, 0x1466C8));
            ctx.fillGradient(0, h - h / 3, w, h, color(0f, 0x1466C8), color(0.8f * g, 0x1466C8));
        }
    }
}
