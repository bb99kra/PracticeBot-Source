package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.chat.TranslationRegistry;
import nexus.libs.kyori.adventure.platform.facet.FacetBase;
import nexus.libs.kyori.adventure.platform.facet.FacetComponentFlattener$Translator;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;

class SpigotFacet$Translator extends FacetBase<Server> implements FacetComponentFlattener$Translator<Server> {
   private static final boolean SUPPORTED = MinecraftReflection.hasClass("net.md_5.bungee.chat.TranslationRegistry");

   SpigotFacet$Translator() {
      super(Server.class);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && SUPPORTED;
   }

   @NotNull
   public String valueOrDefault(@NotNull Server var1, @NotNull String var2) {
      return TranslationRegistry.INSTANCE.translate(var2);
   }
}
