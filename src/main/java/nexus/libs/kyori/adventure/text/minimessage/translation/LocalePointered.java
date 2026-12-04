package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.util.Locale;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.pointer.Pointers;
import org.jetbrains.annotations.NotNull;

final class LocalePointered implements Pointered {
   private final Pointers pointers;

   LocalePointered(@NotNull Locale var1) {
      this.pointers = Pointers.builder().withStatic(Identity.LOCALE, var1).build();
   }

   @NotNull
   @Override
   public Pointers pointers() {
      return this.pointers;
   }
}
