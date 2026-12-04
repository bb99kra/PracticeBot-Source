package nexus.libs.kyori.adventure.platform;

import java.util.function.Function;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

public interface AudienceProvider$Builder<P extends AudienceProvider, B extends AudienceProvider$Builder<P, B>> {
   @NotNull
   B componentRenderer(@NotNull ComponentRenderer<Pointered> var1);

   @NotNull
   B partition(@NotNull Function<Pointered, ?> var1);

   @NotNull
   default <T> B componentRenderer(@NotNull Function<Pointered, T> var1, @NotNull ComponentRenderer<T> var2) {
      return this.partition(var1).componentRenderer(var2.mapContext(var1));
   }

   @NotNull
   P build();
}
