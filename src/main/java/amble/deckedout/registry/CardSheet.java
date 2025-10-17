package amble.deckedout.registry;

import amble.deckedout.DeckedOut;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.amble.lib.api.Identifiable;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.atomic.AtomicReference;

public record CardSheet(Identifier id, Identifier textureSheet) implements Identifiable {
    public static final Codec<CardSheet> CODEC = Codecs.exceptionCatching(RecordCodecBuilder.create(instance -> instance.group(
                    Identifier.CODEC.fieldOf("id").forGetter(CardSheet::id),
                    Identifier.CODEC.fieldOf("textureSheet").forGetter(CardSheet::textureSheet))
            .apply(instance, CardSheet::new)));
    @Override
    public Identifier id() {
        return this.id;
    }

    public static CardSheet fromInputStream(InputStream stream) {
        return fromJson(JsonParser.parseReader(new InputStreamReader(stream)).getAsJsonObject());
    }

    public static CardSheet fromJson(JsonObject json) {
        AtomicReference<CardSheet> created = new AtomicReference<>();

        CODEC.decode(JsonOps.INSTANCE, json).get().ifLeft(var -> created.set(var.getFirst())).ifRight(err -> {
            created.set(null);
            DeckedOut.LOGGER.error("Error decoding datapack card sheet: {}", err);
        });

        return created.get();
    }
}
