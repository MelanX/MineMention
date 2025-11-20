package io.github.noeppi_noeppi.mods.minemention;

import io.github.noeppi_noeppi.mods.minemention.api.SpecialMentions;
import io.github.noeppi_noeppi.mods.minemention.mentions.EveryoneMention;
import io.github.noeppi_noeppi.mods.minemention.mentions.HereMention;
import io.github.noeppi_noeppi.mods.minemention.mentions.NearMention;
import io.github.noeppi_noeppi.mods.minemention.mentions.NoneMention;
import io.github.noeppi_noeppi.mods.minemention.network.MineMentionNetwork;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.moddingx.libx.mod.ModX;

@Mod("minemention")
public final class MineMention extends ModX {
    
    public static final Logger logger = LogManager.getLogger();
    
    private static MineMention instance;
    private static MineMentionNetwork network;
    
    public MineMention() {
        instance = this;
        network = new MineMentionNetwork(this);
        
        NeoForge.EVENT_BUS.register(new EventListener());
    }

    @Override
    protected void setup(FMLCommonSetupEvent fmlCommonSetupEvent) {
        SpecialMentions.registerMention(ResourceLocation.fromNamespaceAndPath(this.modid, "none"), null, NoneMention.INSTANCE);
        SpecialMentions.registerMention(ResourceLocation.fromNamespaceAndPath(this.modid, "everyone"), "everyone", EveryoneMention.INSTANCE);
        SpecialMentions.registerMention(ResourceLocation.fromNamespaceAndPath(this.modid, "here"), "here", HereMention.INSTANCE);
        SpecialMentions.registerMention(ResourceLocation.fromNamespaceAndPath(this.modid, "near"), "near", NearMention.INSTANCE);
    }

    @Override
    protected void clientSetup(FMLClientSetupEvent fmlClientSetupEvent) {

    }
    
    public static MineMention getInstance() {
        return instance;
    }

    public static MineMentionNetwork getNetwork() {
        return network;
    }
}
