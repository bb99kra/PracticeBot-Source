package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface StorageNBTComponent$Builder extends NBTComponentBuilder<StorageNBTComponent, StorageNBTComponent$Builder> {
   @Contract("_ -> this")
   @NotNull
   StorageNBTComponent$Builder storage(@NotNull Key var1);
}
