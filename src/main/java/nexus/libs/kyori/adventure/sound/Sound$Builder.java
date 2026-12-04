package nexus.libs.kyori.adventure.sound;

import java.util.OptionalLong;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface Sound$Builder extends AbstractBuilder<Sound> {
   @NotNull
   Sound$Builder type(@NotNull Key var1);

   @NotNull
   Sound$Builder type(@NotNull Sound$Type var1);

   @NotNull
   Sound$Builder type(@NotNull Supplier<? extends Sound$Type> var1);

   @NotNull
   Sound$Builder source(@NotNull Sound$Source var1);

   @NotNull
   Sound$Builder source(Sound$Source$Provider var1);

   @NotNull
   Sound$Builder volume(float var1);

   @NotNull
   Sound$Builder pitch(float var1);

   @NotNull
   Sound$Builder seed(long var1);

   @NotNull
   Sound$Builder seed(@NotNull OptionalLong var1);
}
