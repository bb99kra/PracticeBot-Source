package nexus.libs.kyori.adventure.text.minimessage;

import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface Context {
   @Nullable
   Pointered target();

   @NotNull
   Pointered targetOrThrow();

   @NotNull
   <T extends Pointered> T targetAsType(@NotNull Class<T> var1);

   @NotNull
   Component deserialize(@NotNull String var1);

   @NotNull
   Component deserialize(@NotNull String var1, @NotNull TagResolver var2);

   @NotNull
   Component deserialize(@NotNull String var1, @NotNull TagResolver... var2);

   @NotNull
   ParsingException newException(@NotNull String var1, @NotNull ArgumentQueue var2);

   @NotNull
   ParsingException newException(@NotNull String var1);

   @NotNull
   ParsingException newException(@NotNull String var1, @Nullable Throwable var2, @NotNull ArgumentQueue var3);

   boolean emitVirtuals();
}
