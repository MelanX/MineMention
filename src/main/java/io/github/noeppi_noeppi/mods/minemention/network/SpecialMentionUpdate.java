package io.github.noeppi_noeppi.mods.minemention.network;

import com.google.common.collect.ImmutableMap;
import io.github.noeppi_noeppi.mods.minemention.MineMention;
import io.github.noeppi_noeppi.mods.minemention.client.ClientMentions;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.HandlerThread;
import org.moddingx.libx.network.PacketHandler;

import javax.annotation.Nonnull;
import java.util.Map;

public class SpecialMentionUpdate extends PacketHandler<SpecialMentionUpdate.Message> {

    public static final CustomPacketPayload.Type<Message> TYPE = new CustomPacketPayload.Type<>(MineMention.getInstance().resource("special_mention_update"));

    protected SpecialMentionUpdate() {
        super(TYPE, PacketFlow.CLIENTBOUND, Message.CODEC, HandlerThread.MAIN);
    }

    @Override
    public void handle(Message msg, IPayloadContext ctx) {
        ClientMentions.update(msg.specialMentions);
        ClientMentions.updateDefault(msg.defaultMentions);
    }

    public record Message(Map<String, Component> specialMentions, Component defaultMentions) implements CustomPacketPayload {

        public static final StreamCodec<RegistryFriendlyByteBuf, Message> CODEC = StreamCodec.of(
                (buffer, msg) -> {
                    buffer.writeVarInt(msg.specialMentions.size());
                    for (Map.Entry<String, Component> entry : msg.specialMentions.entrySet()) {
                        buffer.writeUtf(entry.getKey());
                        ComponentSerialization.TRUSTED_STREAM_CODEC.encode(buffer, entry.getValue());
                    }
                    ComponentSerialization.TRUSTED_STREAM_CODEC.encode(buffer, msg.defaultMentions);
                }, buffer -> {
                    ImmutableMap.Builder<String, Component> builder = ImmutableMap.builder();
                    int size = buffer.readVarInt();
                    for (int i = 0; i < size; i++) {
                        builder.put(buffer.readUtf(), ComponentSerialization.TRUSTED_STREAM_CODEC.decode(buffer));
                    }
                    return new Message(builder.build(), ComponentSerialization.TRUSTED_STREAM_CODEC.decode(buffer));
                }
        );

        @Nonnull
        @Override
        public Type<? extends CustomPacketPayload> type() {
            return SpecialMentionUpdate.TYPE;
        }
    }
}
