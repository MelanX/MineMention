package io.github.noeppi_noeppi.mods.minemention.network;

import io.github.noeppi_noeppi.mods.minemention.DefaultMentions;
import io.github.noeppi_noeppi.mods.minemention.api.SpecialMentions;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import org.moddingx.libx.mod.ModX;
import org.moddingx.libx.network.NetworkX;

public class MineMentionNetwork extends NetworkX {

    public MineMentionNetwork(ModX mod) {
        super(mod);

        this.register(new SpecialMentionUpdate());
    }

    @Override
    protected String getVersion() {
        return "4";
    }
    
    public void updateSpecialMentions(ServerPlayer player) {
        PacketDistributor.sendToPlayer(player, new SpecialMentionUpdate.Message(SpecialMentions.getSyncPacket(player), DefaultMentions.getDefaultMentionString(player)));
    }
}
