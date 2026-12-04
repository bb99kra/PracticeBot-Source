package nexus.libs.kyori.adventure.internal.properties;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@Internal
@NonExtendable
public interface AdventureProperties$Property<T> {
   @Nullable
   T value();

   @NotNull
   default T valueOr(@NotNull T var1) {
      Object var2 = this.value();
      return (T)(var2 == null ? Objects.requireNonNull((T)var1, "defaultValue") : var2);
   }
}
