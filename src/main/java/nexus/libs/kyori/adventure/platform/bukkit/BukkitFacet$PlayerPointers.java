package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.util.Locale;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.platform.facet.Facet$Pointers;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers$Type;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import nexus.libs.kyori.adventure.translation.Translator;
import org.bukkit.entity.Player;

final class BukkitFacet$PlayerPointers extends BukkitFacet<Player> implements Facet$Pointers<Player> {
   private static final MethodHandle LOCALE_SUPPORTED;

   BukkitFacet$PlayerPointers() {
      super(Player.class);
   }

   public void contributePointers(Player var1, Pointers$Builder var2) {
      var2.withDynamic(Identity.UUID, var1::getUniqueId);
      var2.withDynamic(Identity.DISPLAY_NAME, () -> BukkitComponentSerializer.legacy().deserializeOrNull(var1.getDisplayName()));
      var2.withDynamic(Identity.LOCALE, () -> {
         if (LOCALE_SUPPORTED != null) {
            try {
               Object var1x = (Object)LOCALE_SUPPORTED.invoke((Player)var1);
               return var1x instanceof Locale ? (Locale)var1x : Translator.parseLocale((String)var1x);
            } catch (Throwable var2x) {
               Knob.logError(var2x, "Failed to call getLocale() for %s", var1);
            }
         }

         return Locale.getDefault();
      });
      var2.withStatic(FacetPointers.TYPE, FacetPointers$Type.PLAYER);
      var2.withDynamic(FacetPointers.WORLD, () -> Key.key(var1.getWorld().getName()));
   }

   static {
      MethodHandle var0 = MinecraftReflection.findMethod(Player.class, "getLocale", Locale.class);
      MethodHandle var1 = MinecraftReflection.findMethod(Player.class, "getLocale", String.class);
      LOCALE_SUPPORTED = var0 != null ? var0 : var1;
   }
}
