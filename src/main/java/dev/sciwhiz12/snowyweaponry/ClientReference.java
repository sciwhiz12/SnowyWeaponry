package dev.sciwhiz12.snowyweaponry;

import dev.sciwhiz12.snowyweaponry.entity.CoredSnowball;
import dev.sciwhiz12.snowyweaponry.entity.ExplosiveSnowball;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Registers and holds references to <em>client-only</em> constants and objects created and registered by this mod.
 *
 * @author SciWhiz12
 */
public final class ClientReference {
    private ClientReference() {
    } // Prevent instantiation

    public static final class EntityRenderers {
        private EntityRenderers() {
        } // Prevent instantiation

        static final DeferredRegister<EntityRendererProvider<?>> REGISTER = DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, SnowyWeaponry.MODID);

        public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<CoredSnowball>> CORED_SNOWBALL = REGISTER.register("cored_snowball",
                () -> ThrownItemRenderer::new);
        public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<ExplosiveSnowball>> EXPLOSIVE_SNOWBALL = REGISTER.register("explosive_snowball",
                () -> ThrownItemRenderer::new);
    }
}
