package ruleta.client;

import net.minecraft.client.model.*;
import java.util.HashMap;
import java.util.Map;

/** Dedos pequenos al final del brazo, pintados con la skin del jugador. */
public final class Dedos {
    private static final Map<String, ModelPart> CACHE = new HashMap<>();

    public static ModelPart de(String gesto) {
        return CACHE.computeIfAbsent(gesto, Dedos::crear);
    }

    private static ModelPart crear(String g) {
        int[] arriba = switch (g) {
            case "medio" -> new int[]{2};
            case "paz" -> new int[]{2, 3};
            case "saludo", "aplauso" -> new int[]{0, 1, 2, 3};
            case "senalar" -> new int[]{3};
            case "ok" -> new int[]{0, 1, 2};
            case "rock" -> new int[]{0, 3};
            default -> new int[]{};
        };
        ModelPartBuilder b = ModelPartBuilder.create().uv(44, 26);
        for (int d : arriba) b.cuboid(-3f + d, 10f, -0.5f, 0.9f, 3.5f, 1f);
        if (g.equals("arriba")) b.cuboid(-0.5f, 8f, -5f, 1.2f, 1.2f, 3f);
        if (g.equals("abajo")) b.cuboid(-0.5f, 8f, 2f, 1.2f, 1.2f, 3f);
        if (g.equals("saludo")) b.cuboid(1f, 7.5f, -0.5f, 2.5f, 1f, 1f);
        if (g.equals("ok")) b.cuboid(0f, 10f, -2f, 1f, 2f, 1.5f);
        ModelData data = new ModelData();
        data.getRoot().addChild("dedos", b, ModelTransform.NONE);
        return TexturedModelData.of(data, 64, 64).createModel().getChild("dedos");
    }
}
