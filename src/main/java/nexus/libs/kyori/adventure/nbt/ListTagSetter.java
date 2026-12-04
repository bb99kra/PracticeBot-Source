package nexus.libs.kyori.adventure.nbt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ListTagSetter<R, T extends BinaryTag> {
   @NotNull
   R add(T var1);

   @NotNull
   R add(Iterable<? extends T> var1);
}
