package mcheli.dependent.client;

import mcheli.dependent.client.particle.MuzzleFxParticle;
import mcheli.dependent.registry.MchRegistries;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.gui.screens.MenuScreens;

/**
 * Client-side registration of the renderers, the riding-GUI screen and the particle providers — the port of the
 * NeoForge {@code EntityRenderersEvent}/{@code RegisterMenuScreensEvent}/{@code RegisterParticleProvidersEvent}
 * subscribers. Called from {@link mcheli.MCHeliClient}; lives in the client source set, so a dedicated server never
 * loads it (or the renderers it references).
 */
public final class MchClientEvents {
    private MchClientEvents() {}

    public static void register() {
        EntityRenderers.register(MchRegistries.VEHICLE.get(), MchGroundVehicleRenderer::new);
        EntityRenderers.register(MchRegistries.HELI.get(), MchHelicopterRenderer::new);
        EntityRenderers.register(MchRegistries.PLANE.get(), MchPlaneRenderer::new);
        EntityRenderers.register(MchRegistries.TANK.get(), MchTankRenderer::new);
        EntityRenderers.register(MchRegistries.DEMO_BULLET.get(), MchBulletRenderer::new);
        EntityRenderers.register(MchRegistries.CARTRIDGE.get(), MchCartridgeRenderer::new);
        EntityRenderers.register(MchRegistries.CONTAINER.get(), MchContainerRenderer::new);
        EntityRenderers.register(MchRegistries.FLARE.get(), MchFlareRenderer::new);

        // The riding GUI (fuel slots + reload) — bound to the menu type registered in MchRegistries.
        MenuScreens.register(MchRegistries.VEHICLE_MENU.get(), mcheli.dependent.client.screen.MchVehicleScreen::new);

        ParticleProviderRegistry particles = ParticleProviderRegistry.getInstance();
        particles.register(MchRegistries.WEAPON_FX.get(), MuzzleFxParticle.Provider::new);
        particles.register(MchRegistries.EXPLODE_FX.get(), mcheli.dependent.client.particle.MchExplodeParticle.Provider::new);
        particles.register(MchRegistries.SMOKE_FX.get(), mcheli.dependent.client.particle.MchSmokeParticle.Provider::new);
    }
}
