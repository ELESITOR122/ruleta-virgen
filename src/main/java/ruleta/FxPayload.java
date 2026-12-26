package ruleta;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record FxPayload(int entidad, String tipo) implements CustomPayload {
    public static final CustomPayload.Id<FxPayload> ID = new CustomPayload.Id<>(Identifier.of("ruleta", "fx"));
    public static final PacketCodec<RegistryByteBuf, FxPayload> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, FxPayload::entidad, PacketCodecs.STRING, FxPayload::tipo, FxPayload::new);

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
}
