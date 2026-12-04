package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import nexus.libs.kyori.adventure.platform.facet.FacetBase;
import nexus.libs.kyori.adventure.platform.facet.FacetComponentFlattener$Translator;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;

final class CraftBukkitFacet$Translator extends FacetBase<Server> implements FacetComponentFlattener$Translator<Server> {
   private static final Class<?> CLASS_LANGUAGE = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("LocaleLanguage"),
      MinecraftReflection.findMcClassName("locale.LocaleLanguage"),
      MinecraftReflection.findMcClassName("locale.Language")
   );
   private static final MethodHandle LANGUAGE_GET_INSTANCE;
   private static final MethodHandle LANGUAGE_GET_OR_DEFAULT;

   private static MethodHandle unreflectUnchecked(Method var0) {
      try {
         var0.setAccessible(true);
         return MinecraftReflection.lookup().unreflect(var0);
      } catch (IllegalAccessException var2) {
         return null;
      }
   }

   CraftBukkitFacet$Translator() {
      super(Server.class);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && LANGUAGE_GET_INSTANCE != null && LANGUAGE_GET_OR_DEFAULT != null;
   }

   @NotNull
   public String valueOrDefault(@NotNull Server var1, @NotNull String var2) {
      try {
         return (String)LANGUAGE_GET_OR_DEFAULT.invoke((Object)(Object)LANGUAGE_GET_INSTANCE.invoke(), (String)var2);
      } catch (Throwable var4) {
         Knob.logError(var4, "Failed to transate key '%s'", var2);
         return var2;
      }
   }

   static {
      if (CLASS_LANGUAGE == null) {
         LANGUAGE_GET_INSTANCE = null;
         LANGUAGE_GET_OR_DEFAULT = null;
      } else {
         LANGUAGE_GET_INSTANCE = Arrays.stream(CLASS_LANGUAGE.getDeclaredMethods())
            .filter(
               var0 -> Modifier.isStatic(var0.getModifiers())
                  && !Modifier.isPrivate(var0.getModifiers())
                  && var0.getReturnType().equals(CLASS_LANGUAGE)
                  && var0.getParameterCount() == 0
            )
            .findFirst()
            .map(CraftBukkitFacet$Translator::unreflectUnchecked)
            .orElse(null);
         LANGUAGE_GET_OR_DEFAULT = Arrays.stream(CLASS_LANGUAGE.getDeclaredMethods())
            .filter(
               var0 -> !Modifier.isStatic(var0.getModifiers())
                  && Modifier.isPublic(var0.getModifiers())
                  && var0.getParameterCount() == 1
                  && var0.getParameterTypes()[0] == String.class
                  && var0.getReturnType().equals(String.class)
            )
            .findFirst()
            .map(CraftBukkitFacet$Translator::unreflectUnchecked)
            .orElse(null);
      }
   }
}
