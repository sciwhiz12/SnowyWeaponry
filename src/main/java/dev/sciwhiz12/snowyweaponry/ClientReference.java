package dev.sciwhiz12.snowyweaponry;

import dev.sciwhiz12.snowyweaponry.Reference.EntityTypes;
import dev.sciwhiz12.snowyweaponry.entity.CoredSnowball;
import dev.sciwhiz12.snowyweaponry.entity.ExplosiveSnowball;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Registers and holds references to <em>client-only</em> constants and objects created and registered by this mod.
 *
 * @author SciWhiz12
 */
public final class ClientReference {
    private ClientReference() {
    } // Prevent instantiation

    @SuppressWarnings("unused")
    public static final class EntityRenderers {
        private EntityRenderers() {
        } // Prevent instantiation

        static final DependentDeferredRegister.EntityRenderers REGISTER = DependentDeferredRegister.createEntityRenderers(SnowyWeaponry.MODID);

        public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<CoredSnowball>> CORED_SNOWBALL =
                REGISTER.registerRenderer(EntityTypes.CORED_SNOWBALL, ThrownItemRenderer::new);
        public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<ExplosiveSnowball>> EXPLOSIVE_SNOWBALL =
                REGISTER.registerRenderer(EntityTypes.EXPLOSIVE_SNOWBALL, ThrownItemRenderer::new);
    }
}
