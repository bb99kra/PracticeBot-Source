package nexus.libs.kyori.adventure.text;

import java.util.function.Function;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface JoinConfiguration$Builder extends AbstractBuilder<JoinConfiguration>, Buildable$Builder<JoinConfiguration> {
   @Contract("_ -> this")
   @NotNull
   JoinConfiguration$Builder prefix(@Nullable ComponentLike var1);

   @Contract("_ -> this")
   @NotNull
   JoinConfiguration$Builder suffix(@Nullable ComponentLike var1);

   @Contract("_ -> this")
   @NotNull
   JoinConfiguration$Builder separator(@Nullable ComponentLike var1);

   @Contract("_ -> this")
   @NotNull
   JoinConfiguration$Builder lastSeparator(@Nullable ComponentLike var1);

   @Contract("_ -> this")
   @NotNull
   JoinConfiguration$Builder lastSeparatorIfSerial(@Nullable ComponentLike var1);

   @Contract("_ -> this")
   @NotNull
   JoinConfiguration$Builder convertor(@NotNull Function<ComponentLike, Component> var1);

   @Contract("_ -> this")
   @NotNull
   JoinConfiguration$Builder predicate(@NotNull Predicate<ComponentLike> var1);

   @Contract("_ -> this")
   @NotNull
   JoinConfiguration$Builder parentStyle(@NotNull Style var1);
}
