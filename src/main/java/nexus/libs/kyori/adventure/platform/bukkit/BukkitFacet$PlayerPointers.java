/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.util.Locale;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Facet$Pointers;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers$Type;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import nexus.libs.kyori.adventure.translation.Translator;
import org.bukkit.entity.Player;

final class BukkitFacet$PlayerPointers
extends BukkitFacet<Player>
implements Facet$Pointers<Player> {
    private static final MethodHandle LOCALE_SUPPORTED;

    BukkitFacet$PlayerPointers() {
        super(Player.class);
    }

    @Override
    public void contributePointers(Player player, Pointers$Builder pointers$Builder) {
        pointers$Builder.withDynamic(Identity.UUID, () -> ((Player)player).getUniqueId());
        pointers$Builder.withDynamic(Identity.DISPLAY_NAME, () -> BukkitComponentSerializer.legacy().deserializeOrNull(player.getDisplayName()));
        pointers$Builder.withDynamic(Identity.LOCALE, () -> {
            if (LOCALE_SUPPORTED != null) {
                try {
                    Object object = LOCALE_SUPPORTED.invoke(player);
                    return object instanceof Locale ? (Locale)object : Translator.parseLocale((String)object);
                }
                catch (Throwable throwable) {
                    Knob.logError(throwable, "Failed to call getLocale() for %s", player);
                }
            }
            return Locale.getDefault();
        });
        pointers$Builder.withStatic(FacetPointers.TYPE, FacetPointers$Type.PLAYER);
        pointers$Builder.withDynamic(FacetPointers.WORLD, () -> Key.key(player.getWorld().getName()));
    }

    static {
        MethodHandle methodHandle = MinecraftReflection.findMethod(Player.class, "getLocale", Locale.class, new Class[0]);
        MethodHandle methodHandle2 = MinecraftReflection.findMethod(Player.class, "getLocale", String.class, new Class[0]);
        LOCALE_SUPPORTED = methodHandle != null ? methodHandle : methodHandle2;
    }
}

