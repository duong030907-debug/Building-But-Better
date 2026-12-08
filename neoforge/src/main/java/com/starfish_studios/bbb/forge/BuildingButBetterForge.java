package com.starfish_studios.bbb.forge;

import com.starfish_studios.bbb.BBBModule;
import com.starfish_studios.bbb.BuildingButBetter;
import com.starfish_studios.bbb.BuildingButBetterClient;
import dev.architectury.platform.Platform;
import net.mehvahdjukaar.every_compat.EveryCompat;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(BuildingButBetter.MOD_ID)
public final class BuildingButBetterForge {

    public BuildingButBetterForge(IEventBus modEventBus, ModContainer modContainer) {
        BuildingButBetter.init();
        modEventBus.addListener(BuildingButBetterForge::onCommonSetup);
        if (FMLEnvironment.dist.isClient()) {
            modEventBus.addListener(BBBClientEventForge::registerLayerDefinitions);
            modEventBus.addListener(BuildingButBetterForge::onClientSetup);
        }
    }

    private static void onCommonSetup(FMLCommonSetupEvent event) {
        // Deferred registries have completed by common setup. This ensures
        // Every Compat can resolve the base blocks when it builds its module.
        if (Platform.isModLoaded("everycomp")) {
            EveryCompat.ACTIVE_MODULES.put(
                    BuildingButBetter.MOD_ID,
                    new BBBModule(BuildingButBetter.MOD_ID)
            );
        }
    }

    private static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(BuildingButBetterClient::init);
    }
}
