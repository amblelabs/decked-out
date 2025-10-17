package amble.deckedout;

import amble.deckedout.registry.CardSheetRegistry;
import dev.amble.lib.register.AmbleRegistries;
import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeckedOut implements ModInitializer {
	public static final String MOD_ID = "decked-out";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier of(String s) {
        return new Identifier(MOD_ID, s);
    }

	@Override
	public void onInitialize() {
        AmbleRegistries.getInstance().registerAll(
                CardSheetRegistry.getInstance()
        );;
	}
}