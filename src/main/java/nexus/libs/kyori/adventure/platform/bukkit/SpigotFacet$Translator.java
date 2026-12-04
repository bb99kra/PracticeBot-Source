/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.chat.TranslationRegistry
 *  org.bukkit.Server
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.chat.TranslationRegistry;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.FacetBase;
import nexus.libs.kyori.adventure.platform.facet.FacetComponentFlattener$Translator;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;

class SpigotFacet$Translator
extends FacetBase<Server>
implements FacetComponentFlattener$Translator<Server> {
    private static final boolean SUPPORTED = MinecraftReflection.hasClass("net.md_5.bungee.chat.TranslationRegistry");

    SpigotFacet$Translator() {
        super(Server.class);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && SUPPORTED;
    }

    @Override
    @NotNull
    public String valueOrDefault(@NotNull Server server, @NotNull String string) {
        return TranslationRegistry.INSTANCE.translate(string);
    }
}

