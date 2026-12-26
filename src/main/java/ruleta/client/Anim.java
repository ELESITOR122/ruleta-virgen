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
    private static long sacudida, zoom, ancho, retroceso, latido, mirada;
    private static int miraId = -1;
    private static boolean enJuego;

    public static void recibir(int id, String tipo, boolean soyYo) {
        long ahora = System.currentTimeMillis();
        switch (tipo) {
            case "shake" -> { if (soyYo) sacudida = ahora; }
            case "zoom" -> { if (soyYo) zoom = ahora; }
            case "wide" -> { if (soyYo) ancho = ahora; }
            case "recoil" -> { if (soyYo) retroceso = ahora; }
            case "look" -> { mirada = ahora; miraId = id; }
            case "on" -> enJuego = true;
            case "off" -> enJuego = false;
            case "nada" -> ACTIVAS.remove(id);
            case "destello" -> { if (soyYo) Destello.disparo(); }
            case "cegado" -> { if (soyYo) Destello.golpe(); }
            default -> {
                if (soyYo && tipo.equals("aimself")) latido = ahora;
                float dura = tipo.equals("enojado") ? 2000f : tipo.equals("aimlong") ? 110f : tipo.startsWith("aim") ? 30f : tipo.startsWith("use_") ? 28f : 44f;
                ACTIVAS.put(id, new Estado(tipo, ahora, dura));
            }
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
        float f = resto(sacudida, 1100f);
        float vaiven = enJuego ? (float) Math.sin(System.currentTimeMillis() / 900.0) * 0.5f : 0f;
        return vaiven + (float) Math.sin(System.currentTimeMillis() / 23.0) * 10f * f * f;
    }

    public static float sacudidaPitch() {
        float f = resto(sacudida, 1100f);
        float k = resto(retroceso, 450f);
        float respira = enJuego ? (float) Math.sin(System.currentTimeMillis() / 700.0) * 0.45f : 0f;
        return respira + (float) Math.cos(System.currentTimeMillis() / 31.0) * 8f * f * f - 12f * f * f * f - 9f * k * k;
    }

    public static double fov() {
        float z = (float) Math.sin(Math.PI * resto(zoom, 1500f));
        float a = (float) Math.sin(Math.PI * resto(ancho, 900f));
        float l = resto(latido, 2600f);
        double pulso = Math.pow(Math.abs(Math.sin(System.currentTimeMillis() / 110.0)), 6) * 0.07 * (l > 0 ? 1 : 0);
        return 1.0 - 0.38 * z + 0.22 * a - pulso;
    }

    public static float roll() {
        float f = resto(sacudida, 1400f);
        float base = enJuego ? (float) Math.sin(System.currentTimeMillis() / 1300.0) * 0.8f : 0f;
        return base + (float) Math.sin(System.currentTimeMillis() / 90.0) * 14f * f * f;
    }

    public static int miraId() {
        return miraId;
    }

    public static float miraFuerza() {
        float f = resto(mirada, 1300f);
        return f <= 0f ? 0f : (float) Math.min(1.0, Math.sin(Math.PI * f) * 1.3);
    }
}
