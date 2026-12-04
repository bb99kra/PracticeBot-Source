/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$TabList;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.bukkit.PaperFacet;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class PaperFacet$TabList
extends CraftBukkitFacet$TabList {
    private static final boolean SUPPORTED = MinecraftReflection.hasField(CLASS_CRAFT_PLAYER, PaperFacet.NATIVE_COMPONENT_CLASS, "playerListHeader") && MinecraftReflection.hasField(CLASS_CRAFT_PLAYER, PaperFacet.NATIVE_COMPONENT_CLASS, "playerListFooter");
    private static final MethodHandle NATIVE_GSON_COMPONENT_SERIALIZER_DESERIALIZE_METHOD_BOUND = PaperFacet$TabList.createBoundNativeDeserializeMethodHandle();

    PaperFacet$TabList() {
    }

    @Nullable
    private static MethodHandle createBoundNativeDeserializeMethodHandle() {
        if (SUPPORTED) {
            try {
                return PaperFacet.access$100().bindTo(PaperFacet.access$000().invoke());
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed to access native GsonComponentSerializer", new Object[0]);
                return null;
            }
        }
        return null;
    }

    @Override
    public boolean isSupported() {
        return SUPPORTED && super.isSupported() && (CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER != null && CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER != null || PaperFacet.access$200() != null);
    }

    @Override
    protected Object create117Packet(Player player, @Nullable Object object, @Nullable Object object2) {
        if (CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER == null && CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER == null) {
            return CLIENTBOUND_TAB_LIST_PACKET_CTOR.invoke(PaperFacet.access$200().invoke(object == null ? this.createMessage(player, (Component)Component.empty()) : object), PaperFacet.access$200().invoke(object2 == null ? this.createMessage(player, (Component)Component.empty()) : object2));
        }
        Object object3 = CLIENTBOUND_TAB_LIST_PACKET_CTOR.invoke(null, null);
        CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER.invoke(object3, object == null ? this.createMessage(player, (Component)Component.empty()) : object);
        CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER.invoke(object3, object2 == null ? this.createMessage(player, (Component)Component.empty()) : object2);
        return object3;
    }

    @Override
    @Nullable
    public Object createMessage(@NotNull Player player, @NotNull Component component) {
        try {
            return NATIVE_GSON_COMPONENT_SERIALIZER_DESERIALIZE_METHOD_BOUND.invoke((String)GsonComponentSerializer.gson().serialize(component));
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to create native Component message", new Object[0]);
            return null;
        }
    }
}

