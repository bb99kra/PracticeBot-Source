/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.util.List;
import java.util.Optional;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.inventory.ItemStack;

final class CraftBukkitAccess$Book_1_20_5 {
    static final Class<?> CLASS_CRAFT_ITEMSTACK;
    static final Class<?> CLASS_MC_ITEMSTACK;
    static final Class<?> CLASS_MC_DATA_COMPONENT_TYPE;
    static final Class<?> CLASS_MC_BOOK_CONTENT;
    static final Class<?> CLASS_MC_FILTERABLE;
    static final Class<?> CLASS_CRAFT_REGISTRY;
    static final MethodHandle CREATE_FILTERABLE;
    static final MethodHandle GET_REGISTRY;
    static final MethodHandle CREATE_REGISTRY_KEY;
    static final MethodHandle NEW_BOOK_CONTENT;
    static final MethodHandle REGISTRY_GET_OPTIONAL;
    static final Class<?> CLASS_ENUM_HAND;
    static final Object HAND_MAIN;
    static final MethodHandle MC_ITEMSTACK_SET;
    static final MethodHandle CRAFT_ITEMSTACK_NMS_COPY;
    static final MethodHandle CRAFT_ITEMSTACK_CRAFT_MIRROR;
    static final Object WRITTEN_BOOK_COMPONENT_TYPE;
    static final Class<?> PACKET_OPEN_BOOK;
    static final MethodHandle NEW_PACKET_OPEN_BOOK;

    CraftBukkitAccess$Book_1_20_5() {
    }

    static boolean isSupported() {
        return WRITTEN_BOOK_COMPONENT_TYPE != null && CREATE_FILTERABLE != null && NEW_BOOK_CONTENT != null && CRAFT_ITEMSTACK_NMS_COPY != null && MC_ITEMSTACK_SET != null && CRAFT_ITEMSTACK_CRAFT_MIRROR != null && NEW_PACKET_OPEN_BOOK != null && HAND_MAIN != null;
    }

    static {
        Object var1_1;
        block5: {
            CLASS_CRAFT_ITEMSTACK = MinecraftReflection.findCraftClass("inventory.CraftItemStack");
            CLASS_MC_ITEMSTACK = MinecraftReflection.findMcClass("world.item.ItemStack");
            CLASS_MC_DATA_COMPONENT_TYPE = MinecraftReflection.findMcClass("core.component.DataComponentType");
            CLASS_MC_BOOK_CONTENT = MinecraftReflection.findMcClass("world.item.component.WrittenBookContent");
            CLASS_MC_FILTERABLE = MinecraftReflection.findMcClass("server.network.Filterable");
            CLASS_CRAFT_REGISTRY = MinecraftReflection.findCraftClass("CraftRegistry");
            CREATE_FILTERABLE = MinecraftReflection.searchMethod(CLASS_MC_FILTERABLE, (Integer)9, "passThrough", CLASS_MC_FILTERABLE, Object.class);
            GET_REGISTRY = MinecraftReflection.findStaticMethod(CLASS_CRAFT_REGISTRY, "getMinecraftRegistry", CraftBukkitAccess.CLASS_REGISTRY, CraftBukkitAccess.CLASS_RESOURCE_KEY);
            CREATE_REGISTRY_KEY = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_RESOURCE_KEY, (Integer)9, "createRegistryKey", CraftBukkitAccess.CLASS_RESOURCE_KEY, CraftBukkitAccess.CLASS_RESOURCE_LOCATION);
            NEW_BOOK_CONTENT = MinecraftReflection.findConstructor(CLASS_MC_BOOK_CONTENT, CLASS_MC_FILTERABLE, String.class, Integer.TYPE, List.class, Boolean.TYPE);
            REGISTRY_GET_OPTIONAL = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_REGISTRY, (Integer)1, "getOptional", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_LOCATION);
            CLASS_ENUM_HAND = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("EnumHand"), MinecraftReflection.findMcClassName("world.EnumHand"), MinecraftReflection.findMcClassName("world.InteractionHand"));
            HAND_MAIN = MinecraftReflection.findEnum(CLASS_ENUM_HAND, "MAIN_HAND", 0);
            MC_ITEMSTACK_SET = MinecraftReflection.searchMethod(CLASS_MC_ITEMSTACK, (Integer)1, "set", Object.class, CLASS_MC_DATA_COMPONENT_TYPE, Object.class);
            CRAFT_ITEMSTACK_NMS_COPY = MinecraftReflection.findStaticMethod(CLASS_CRAFT_ITEMSTACK, "asNMSCopy", CLASS_MC_ITEMSTACK, ItemStack.class);
            CRAFT_ITEMSTACK_CRAFT_MIRROR = MinecraftReflection.findStaticMethod(CLASS_CRAFT_ITEMSTACK, "asCraftMirror", CLASS_CRAFT_ITEMSTACK, CLASS_MC_ITEMSTACK);
            PACKET_OPEN_BOOK = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutOpenBook"), MinecraftReflection.findMcClassName("network.protocol.game.ClientboundOpenBookPacket"));
            NEW_PACKET_OPEN_BOOK = MinecraftReflection.findConstructor(PACKET_OPEN_BOOK, CLASS_ENUM_HAND);
            Object object = null;
            var1_1 = null;
            try {
                if (GET_REGISTRY == null || CREATE_REGISTRY_KEY == null || CraftBukkitAccess.NEW_RESOURCE_LOCATION == null || REGISTRY_GET_OPTIONAL == null) break block5;
                Object object2 = CREATE_REGISTRY_KEY.invoke(CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke("minecraft", "data_component_type"));
                try {
                    object = GET_REGISTRY.invoke(object2);
                }
                catch (Exception exception) {
                    // empty catch block
                }
                if (object != null) {
                    var1_1 = REGISTRY_GET_OPTIONAL.invoke(object, CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke("minecraft", "written_book_content")).orElse(null);
                }
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed to initialize Book_1_20_5 CraftBukkit facet", new Object[0]);
            }
        }
        WRITTEN_BOOK_COMPONENT_TYPE = var1_1;
    }
}

