package ruleta;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record GestoPayload(String gesto) implements CustomPayload {
    public static final CustomPayload.Id<GestoPayload> ID = new CustomPayload.Id<>(Identifier.of("ruleta", "gesto"));
    public static final PacketCodec<RegistryByteBuf, GestoPayload> CODEC = PacketCodec.tuple(PacketCodecs.STRING, GestoPayload::gesto, GestoPayload::new);

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
}
