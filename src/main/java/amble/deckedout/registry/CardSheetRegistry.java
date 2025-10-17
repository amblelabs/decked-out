package amble.deckedout.registry;

import amble.deckedout.DeckedOut;
import dev.amble.lib.register.datapack.SimpleDatapackRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.resource.ResourceType;

public class CardSheetRegistry extends SimpleDatapackRegistry<CardSheet> {
    private static final CardSheetRegistry instance = new CardSheetRegistry();
    public CardSheetRegistry() {
        super(CardSheet::fromInputStream, CardSheet.CODEC, "cardsheets/types", "cardsheets/types", true,
                DeckedOut.MOD_ID);
    }

    public static CardSheet TRADITIONAL;
    public static CardSheet NONTRADITIONAL;

    @Override
    protected void defaults() {
        TRADITIONAL = register(new CardSheet(DeckedOut.of("cardsheets/traditional"), DeckedOut.of("textures/cards/traditional_condensed.png")));
        NONTRADITIONAL = register(new CardSheet(DeckedOut.of("cardsheets/nontraditional"), DeckedOut.of("textures/cards/nontraditional.png")));
    }

    @Override
    public void onCommonInit() {
        super.onCommonInit();
        this.defaults();
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(this);
    }

    @Override
    public CardSheet fallback() {
        return TRADITIONAL;
    }

    public static CardSheetRegistry getInstance() {
        return instance;
    }
}
