package nexus.libs.kyori.adventure.util;

import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@Deprecated
public interface Buildable$Builder<R> extends AbstractBuilder<R> {
   @Contract(
      value = "-> new",
      pure = true
   )
   @NotNull
   @Override
   R build();
}
