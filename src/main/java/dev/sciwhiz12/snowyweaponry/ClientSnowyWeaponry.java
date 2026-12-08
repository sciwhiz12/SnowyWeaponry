package dev.sciwhiz12.snowyweaponry;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(value = SnowyWeaponry.MODID, dist = Dist.CLIENT)
public class ClientSnowyWeaponry {
    public ClientSnowyWeaponry(IEventBus modBus) {
        ClientReference.EntityRenderers.REGISTER.register(modBus);
    }
}
