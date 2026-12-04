/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.graph.MutableGraph
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.PluginDescriptionFile
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import com.google.common.collect.ImmutableList;
import com.google.common.graph.MutableGraph;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitAudiences;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitAudiences$Builder;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitAudiencesImpl;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import nexus.libs.kyori.adventure.translation.GlobalTranslator;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.jetbrains.annotations.NotNull;

final class BukkitAudiencesImpl$Builder
implements BukkitAudiences$Builder {
    @NotNull
    private final Plugin plugin;
    private ComponentRenderer<Pointered> componentRenderer;

    BukkitAudiencesImpl$Builder(@NotNull Plugin plugin) {
        this.plugin = Objects.requireNonNull(plugin, "plugin");
        this.componentRenderer(pointered -> pointered.getOrDefault(Identity.LOCALE, BukkitAudiencesImpl.access$100()), GlobalTranslator.renderer());
    }

    @Override
    @NotNull
    public BukkitAudiencesImpl$Builder componentRenderer(@NotNull ComponentRenderer<Pointered> componentRenderer) {
        this.componentRenderer = Objects.requireNonNull(componentRenderer, "component renderer");
        return this;
    }

    @Override
    public BukkitAudiences$Builder partition(@NotNull Function<Pointered, ?> function) {
        Objects.requireNonNull(function, "partitionFunction");
        return this;
    }

    @Override
    @NotNull
    public BukkitAudiences build() {
        return BukkitAudiencesImpl.access$000().computeIfAbsent(this.plugin.getName(), string -> {
            this.softDepend("ViaVersion");
            return new BukkitAudiencesImpl(this.plugin, this.componentRenderer);
        });
    }

    private void softDepend(@NotNull String string) {
        ImmutableList immutableList;
        Object object;
        Field field;
        PluginDescriptionFile pluginDescriptionFile = this.plugin.getDescription();
        if (pluginDescriptionFile.getName().equals(string)) {
            return;
        }
        try {
            field = MinecraftReflection.needField(pluginDescriptionFile.getClass(), "softDepend");
            object = (List)field.get(pluginDescriptionFile);
            if (!object.contains(string)) {
                immutableList = ImmutableList.builder().addAll((Iterable)object).add((Object)string).build();
                field.set(pluginDescriptionFile, immutableList);
            }
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to inject softDepend in plugin.yml: %s %s", this.plugin, string);
        }
        try {
            field = this.plugin.getServer().getPluginManager();
            object = MinecraftReflection.needField(field.getClass(), "dependencyGraph");
            immutableList = (MutableGraph)((Field)object).get(field);
            immutableList.putEdge((Object)pluginDescriptionFile.getName(), (Object)string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

