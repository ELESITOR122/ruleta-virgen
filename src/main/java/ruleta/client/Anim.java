package ruleta.client;

import java.util.HashMap;
import java.util.Map;

/** Animaciones activas por entidad y efectos de camara del jugador local. */
public final class Anim {
    public record Estado(String tipo, long inicio, float duracion) {
        public float t() { return (System.currentTimeMillis() - inicio) / 50f; }
        public float suave() {
            float x = Math.min(1f, Math.min(t() / 6f, (duracion - t()) / 6f));
            x = Math.max(0f, x);
            return x * x * (3 - 2 * x);
        }
    }
    private static final Map<Integer, Estado> ACTIVAS = new HashMap<>();
    private static long sacudida, zoom, ancho;

    public static void recibir(int id, String tipo, boolean soyYo) {
        long ahora = System.currentTimeMillis();
        switch (tipo) {
            case "shake" -> { if (soyYo) sacudida = ahora; }
            case "zoom" -> { if (soyYo) zoom = ahora; }
            case "wide" -> { if (soyYo) ancho = ahora; }
            default -> ACTIVAS.put(id, new Estado(tipo, ahora, tipo.startsWith("aim") ? 30f : tipo.startsWith("use_") ? 28f : 44f));
        }
    }

    public static Estado de(int id) {
        Estado e = ACTIVAS.get(id);
        if (e != null && e.t() >= e.duracion()) { ACTIVAS.remove(id); return null; }
        return e;
    }

    private static float resto(long desde, float ms) {
        return Math.max(0f, 1f - (System.currentTimeMillis() - desde) / ms);
    }

    public static float sacudidaYaw() {
        float f = resto(sacudida, 700f);
        return (float) Math.sin(System.currentTimeMillis() / 23.0) * 5f * f * f;
    }

    public static float sacudidaPitch() {
        float f = resto(sacudida, 700f);
        return (float) Math.cos(System.currentTimeMillis() / 31.0) * 4f * f * f - 6f * f * f * f;
    }

    public static double fov() {
        float z = (float) Math.sin(Math.PI * resto(zoom, 1500f));
        float a = (float) Math.sin(Math.PI * resto(ancho, 900f));
        return 1.0 - 0.28 * z + 0.14 * a;
    }
}
