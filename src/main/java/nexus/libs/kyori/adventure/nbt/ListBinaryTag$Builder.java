package nexus.libs.kyori.adventure.nbt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ListBinaryTag$Builder<T extends BinaryTag> extends ListTagSetter<ListBinaryTag$Builder<T>, T> {
   @NotNull
   ListBinaryTag build();
}
