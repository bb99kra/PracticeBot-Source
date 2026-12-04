package nexus.libs.kyori.adventure.translation;

import java.util.Locale;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface GlobalTranslator extends Translator, Examinable {
   @NotNull
   static GlobalTranslator translator() {
      return GlobalTranslatorImpl.INSTANCE;
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static GlobalTranslator get() {
      return GlobalTranslatorImpl.INSTANCE;
   }

   @NotNull
   static TranslatableComponentRenderer<Locale> renderer() {
      return GlobalTranslatorImpl.INSTANCE.renderer;
   }

   @NotNull
   static Component render(@NotNull Component var0, @NotNull Locale var1) {
      return renderer().render(var0, var1);
   }

   @NotNull
   Iterable<? extends Translator> sources();

   boolean addSource(@NotNull Translator var1);

   boolean removeSource(@NotNull Translator var1);
}
