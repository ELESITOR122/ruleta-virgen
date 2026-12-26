package ruleta;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public record CinePayload(String plano, int entidad, int otro, BlockPos centro, String texto) implements CustomPayload {
    public static final CustomPayload.Id<CinePayload> ID = new CustomPayload.Id<>(Identifier.of("ruleta", "cine"));
    public static final PacketCodec<RegistryByteBuf, CinePayload> CODEC = PacketCodec.tuple(
        PacketCodecs.STRING, CinePayload::plano, PacketCodecs.VAR_INT, CinePayload::entidad, PacketCodecs.VAR_INT, CinePayload::otro,
        BlockPos.PACKET_CODEC, CinePayload::centro, PacketCodecs.STRING, CinePayload::texto, CinePayload::new);

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
}
