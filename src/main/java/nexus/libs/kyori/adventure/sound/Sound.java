package nexus.libs.kyori.adventure.sound;

import java.util.Objects;
import java.util.OptionalLong;
import java.util.function.Consumer;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface Sound extends Examinable {
   @NotNull
   static Sound$Builder sound() {
      return new SoundImpl$BuilderImpl();
   }

   @NotNull
   static Sound$Builder sound(@NotNull Sound var0) {
      return new SoundImpl$BuilderImpl(var0);
   }

   @NotNull
   static Sound sound(@NotNull Consumer<Sound$Builder> var0) {
      return AbstractBuilder.configureAndBuild(sound(), var0);
   }

   @NotNull
   static Sound sound(@NotNull Key var0, @NotNull Sound$Source var1, float var2, float var3) {
      return sound().type(var0).source(var1).volume(var2).pitch(var3).build();
   }

   @NotNull
   static Sound sound(@NotNull Sound$Type var0, @NotNull Sound$Source var1, float var2, float var3) {
      Objects.requireNonNull(var0, "type");
      return sound(var0.key(), var1, var2, var3);
   }

   @NotNull
   static Sound sound(@NotNull Supplier<? extends Sound$Type> var0, @NotNull Sound$Source var1, float var2, float var3) {
      return sound().type(var0).source(var1).volume(var2).pitch(var3).build();
   }

   @NotNull
   static Sound sound(@NotNull Key var0, Sound$Source$Provider var1, float var2, float var3) {
      return sound(var0, var1.soundSource(), var2, var3);
   }

   @NotNull
   static Sound sound(@NotNull Sound$Type var0, Sound$Source$Provider var1, float var2, float var3) {
      return sound(var0, var1.soundSource(), var2, var3);
   }

   @NotNull
   static Sound sound(@NotNull Supplier<? extends Sound$Type> var0, Sound$Source$Provider var1, float var2, float var3) {
      return sound(var0, var1.soundSource(), var2, var3);
   }

   @NotNull
   Key name();

   @NotNull
   Sound$Source source();

   float volume();

   float pitch();

   @NotNull
   OptionalLong seed();

   @NotNull
   SoundStop asStop();
}
