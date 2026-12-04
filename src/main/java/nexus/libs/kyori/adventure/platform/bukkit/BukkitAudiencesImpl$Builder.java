package nexus.libs.kyori.adventure.platform.bukkit;

import com.google.common.collect.ImmutableList;
import com.google.common.graph.MutableGraph;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import nexus.libs.kyori.adventure.translation.GlobalTranslator;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

final class BukkitAudiencesImpl$Builder implements BukkitAudiences$Builder {
   @NotNull
   private final Plugin plugin;
   private ComponentRenderer<Pointered> componentRenderer;

   BukkitAudiencesImpl$Builder(@NotNull Plugin var1) {
      this.plugin = Objects.requireNonNull(var1, "plugin");
      this.componentRenderer(var0 -> var0.getOrDefault(Identity.LOCALE, BukkitAudiencesImpl.access$100()), GlobalTranslator.renderer());
   }

   @NotNull
   public BukkitAudiencesImpl$Builder componentRenderer(@NotNull ComponentRenderer<Pointered> var1) {
      this.componentRenderer = Objects.requireNonNull(var1, "component renderer");
      return this;
   }

   public BukkitAudiences$Builder partition(@NotNull Function<Pointered, ?> var1) {
      Objects.requireNonNull(var1, "partitionFunction");
      return this;
   }

   @NotNull
   public BukkitAudiences build() {
      return BukkitAudiencesImpl.access$000().computeIfAbsent(this.plugin.getName(), var1 -> {
         this.softDepend("ViaVersion");
         return new BukkitAudiencesImpl(this.plugin, this.componentRenderer);
      });
   }

   private void softDepend(@NotNull String var1) {
      PluginDescriptionFile var2 = this.plugin.getDescription();
      if (!var2.getName().equals(var1)) {
         try {
            Field var3 = MinecraftReflection.needField(var2.getClass(), "softDepend");
            List var4 = (List)var3.get(var2);
            if (!var4.contains(var1)) {
               ImmutableList var5 = ImmutableList.builder().addAll(var4).add(var1).build();
               var3.set(var2, var5);
            }
         } catch (Throwable var7) {
            Knob.logError(var7, "Failed to inject softDepend in plugin.yml: %s %s", this.plugin, var1);
         }

         try {
            PluginManager var8 = this.plugin.getServer().getPluginManager();
            Field var9 = MinecraftReflection.needField(var8.getClass(), "dependencyGraph");
            MutableGraph var10 = (MutableGraph)var9.get(var8);
            var10.putEdge(var2.getName(), var1);
         } catch (Throwable var6) {
         }
      }
   }
}
