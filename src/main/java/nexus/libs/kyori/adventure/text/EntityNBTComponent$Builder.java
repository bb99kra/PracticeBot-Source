package nexus.libs.kyori.adventure.text;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface EntityNBTComponent$Builder extends NBTComponentBuilder<EntityNBTComponent, EntityNBTComponent$Builder> {
   @Contract("_ -> this")
   @NotNull
   EntityNBTComponent$Builder selector(@NotNull String var1);
}
