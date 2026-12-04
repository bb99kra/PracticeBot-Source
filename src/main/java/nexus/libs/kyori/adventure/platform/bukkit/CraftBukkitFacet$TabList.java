/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.bukkit.PaperFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$TabList;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$TabList
extends CraftBukkitFacet$PacketFacet<Player>
implements Facet$TabList<Player, Object> {
    private static final Class<?> CLIENTBOUND_TAB_LIST_PACKET = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("PacketPlayOutPlayerListHeaderFooter"), MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutPlayerListHeaderFooter"), MinecraftReflection.findMcClassName("network.protocol.game.ClientboundTabListPacket"));
    @Nullable
    private static final MethodHandle CLIENTBOUND_TAB_LIST_PACKET_CTOR_PRE_1_17 = MinecraftReflection.findConstructor(CLIENTBOUND_TAB_LIST_PACKET, new Class[0]);
    @Nullable
    protected static final MethodHandle CLIENTBOUND_TAB_LIST_PACKET_CTOR = MinecraftReflection.findConstructor(CLIENTBOUND_TAB_LIST_PACKET, CraftBukkitFacet.access$500(), CraftBukkitFacet.access$500());
    @Nullable
    private static final Field CRAFT_PLAYER_TAB_LIST_HEADER = MinecraftReflection.findField(CLASS_CRAFT_PLAYER, "playerListHeader");
    @Nullable
    private static final Field CRAFT_PLAYER_TAB_LIST_FOOTER = MinecraftReflection.findField(CLASS_CRAFT_PLAYER, "playerListFooter");
    @Nullable
    protected static final MethodHandle CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER = CraftBukkitFacet$TabList.first(MinecraftReflection.findSetterOf(MinecraftReflection.findField(CLIENTBOUND_TAB_LIST_PACKET, PaperFacet.NATIVE_COMPONENT_CLASS, "adventure$header")), MinecraftReflection.findSetterOf(MinecraftReflection.findField(CLIENTBOUND_TAB_LIST_PACKET, CraftBukkitFacet.access$500(), "header", "a")));
    @Nullable
    protected static final MethodHandle CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER = CraftBukkitFacet$TabList.first(MinecraftReflection.findSetterOf(MinecraftReflection.findField(CLIENTBOUND_TAB_LIST_PACKET, PaperFacet.NATIVE_COMPONENT_CLASS, "adventure$footer")), MinecraftReflection.findSetterOf(MinecraftReflection.findField(CLIENTBOUND_TAB_LIST_PACKET, CraftBukkitFacet.access$500(), "footer", "b")));

    CraftBukkitFacet$TabList() {
    }

    private static MethodHandle first(MethodHandle ... methodHandleArray) {
        for (int i2 = 0; i2 < methodHandleArray.length; ++i2) {
            MethodHandle methodHandle = methodHandleArray[i2];
            if (methodHandle == null) continue;
            return methodHandle;
        }
        return null;
    }

    @Override
    public boolean isSupported() {
        return (CLIENTBOUND_TAB_LIST_PACKET_CTOR != null || CLIENTBOUND_TAB_LIST_PACKET_CTOR_PRE_1_17 != null && CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER != null && CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER != null) && super.isSupported();
    }

    protected Object create117Packet(Player player, @Nullable Object object, @Nullable Object object2) {
        return CLIENTBOUND_TAB_LIST_PACKET_CTOR.invoke(object == null ? this.createMessage(player, (Component)Component.empty()) : object, object2 == null ? this.createMessage(player, (Component)Component.empty()) : object2);
    }

    @Override
    public void send(Player player, @Nullable Object object, @Nullable Object object2) {
        try {
            Object object3;
            if (CRAFT_PLAYER_TAB_LIST_HEADER != null && CRAFT_PLAYER_TAB_LIST_FOOTER != null) {
                if (object == null) {
                    object = CRAFT_PLAYER_TAB_LIST_HEADER.get(player);
                } else {
                    CRAFT_PLAYER_TAB_LIST_HEADER.set(player, object);
                }
                if (object2 == null) {
                    object2 = CRAFT_PLAYER_TAB_LIST_FOOTER.get(player);
                } else {
                    CRAFT_PLAYER_TAB_LIST_FOOTER.set(player, object2);
                }
            }
            if (CLIENTBOUND_TAB_LIST_PACKET_CTOR != null) {
                object3 = this.create117Packet(player, object, object2);
            } else {
                object3 = CLIENTBOUND_TAB_LIST_PACKET_CTOR_PRE_1_17.invoke();
                CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER.invoke(object3, object == null ? this.createMessage(player, (Component)Component.empty()) : object);
                CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER.invoke(object3, object2 == null ? this.createMessage(player, (Component)Component.empty()) : object2);
            }
            this.sendPacket(player, object3);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to send tab list header and footer to %s", player);
        }
    }
}

