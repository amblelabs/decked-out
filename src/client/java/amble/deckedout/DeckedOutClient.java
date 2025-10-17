package amble.deckedout;

import amble.deckedout.overlays.DeckedOutOverlay;
import amble.deckedout.registry.CardSheetRegistry;
import dev.amble.lib.register.AmbleRegistries;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class DeckedOutClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
        AmbleRegistries.getInstance().registerAll(
                CardSheetRegistry.getInstance()
        );
        HudRenderCallback.EVENT.register(new DeckedOutOverlay());
	}
}