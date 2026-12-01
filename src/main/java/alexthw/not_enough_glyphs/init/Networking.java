package alexthw.not_enough_glyphs.init;

import alexthw.not_enough_glyphs.common.network.OpenSpellBinderPacket;
import alexthw.not_enough_glyphs.common.network.PacketSetBinderSlot;
import com.hollingsworth.arsnouveau.common.network.AbstractPacket;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class Networking {

    public static void register(final RegisterPayloadHandlersEvent event) {
        // Sets the current network version
        final PayloadRegistrar reg = event.registrar("1");

        reg.playToServer(PacketSetBinderSlot.TYPE, PacketSetBinderSlot.CODEC, Networking::handle);

        reg.playToServer(OpenSpellBinderPacket.TYPE, OpenSpellBinderPacket.CODEC, Networking::handle);


    }

    private static <T extends AbstractPacket> void handle(T message, IPayloadContext context) {
        if (context.player() instanceof ServerPlayer player) {
            message.onServerReceived(player.level().getServer(), player);
        }
    }
}
