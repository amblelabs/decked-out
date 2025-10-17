package amble.deckedout.registry;

import net.minecraft.util.Identifier;
import org.joml.Vector2f;

public record Card(Identifier textureSheet, String name, Vector2f position) {
}
