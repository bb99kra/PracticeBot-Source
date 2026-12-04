package nexus.libs.megavex.scoreboardlibrary.implementation.commons;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Locale;
import java.util.function.Function;
import nexus.libs.kyori.adventure.translation.Translator;
import org.bukkit.entity.Player;
import org.bukkit.entity.Player.Spigot;
import org.jetbrains.annotations.NotNull;

public final class LocaleProvider {
   private static final Locale DEFAULT_LOCALE = Locale.US;
   private static final Function<Player, Locale> PROVIDER = get();

   private LocaleProvider() {
   }

   @NotNull
   public static Locale locale(Player var0) {
      return PROVIDER.apply(var0);
   }

   @NotNull
   private static Function<Player, Locale> get() {
      Lookup var0 = MethodHandles.publicLookup();

      try {
         MethodHandle var6 = var0.findVirtual(Player.class, "locale", MethodType.methodType(Locale.class));
         return var1x -> {
            try {
               return (Locale)var6.invokeExact((Player)var1x);
            } catch (Throwable var3x) {
               throw new RuntimeException(var3x);
            }
         };
      } catch (NoSuchMethodException | IllegalAccessException var5) {
         MethodType var1 = MethodType.methodType(String.class);

         try {
            MethodHandle var7 = var0.findVirtual(Spigot.class, "getLocale", var1);
            return var1x -> {
               try {
                  Locale var2x = Translator.parseLocale((String)var7.invokeExact((Spigot)var1x.spigot()));
                  return var2x == null ? DEFAULT_LOCALE : var2x;
               } catch (Throwable var3x) {
                  throw new RuntimeException(var3x);
               }
            };
         } catch (NoSuchMethodException | IllegalAccessException var4) {
            try {
               MethodHandle var2 = var0.findVirtual(Player.class, "getLocale", var1);
               return var1x -> {
                  try {
                     Locale var2x = Translator.parseLocale((String)var2.invokeExact((Player)var1x));
                     return var2x == null ? DEFAULT_LOCALE : var2x;
                  } catch (Throwable var3x) {
                     throw new RuntimeException(var3x);
                  }
               };
            } catch (NoSuchMethodException | IllegalAccessException var3) {
               throw new RuntimeException("No way to get players locale found");
            }
         }
      }
   }
}
