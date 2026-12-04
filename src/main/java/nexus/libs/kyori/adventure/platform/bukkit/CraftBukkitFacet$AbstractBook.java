/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO;
import nexus.libs.kyori.adventure.nbt.BinaryTagTypes;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag$Builder;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag$Builder;
import nexus.libs.kyori.adventure.nbt.StringBinaryTag;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Facet$Book;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;

public abstract class CraftBukkitFacet$AbstractBook
extends CraftBukkitFacet$PacketFacet<Player>
implements Facet$Book<Player, Object, ItemStack> {
    protected static final int HAND_MAIN = 0;
    private static final Material BOOK_TYPE = (Material)MinecraftReflection.findEnum(Material.class, "WRITTEN_BOOK");
    private static final ItemStack BOOK_STACK = BOOK_TYPE == null ? null : new ItemStack(BOOK_TYPE);
    private static final String BOOK_TITLE = "title";
    private static final String BOOK_AUTHOR = "author";
    private static final String BOOK_PAGES = "pages";
    private static final String BOOK_RESOLVED = "resolved";
    private static final Class<?> CLASS_NBT_TAG_COMPOUND = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("NBTTagCompound"), MinecraftReflection.findMcClassName("nbt.CompoundTag"), MinecraftReflection.findMcClassName("nbt.NBTTagCompound"));
    private static final Class<?> CLASS_NBT_IO = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("NBTCompressedStreamTools"), MinecraftReflection.findMcClassName("nbt.NbtIo"), MinecraftReflection.findMcClassName("nbt.NBTCompressedStreamTools"));
    private static final MethodHandle NBT_IO_DESERIALIZE;
    private static final Class<?> CLASS_CRAFT_ITEMSTACK;
    private static final Class<?> CLASS_MC_ITEMSTACK;
    private static final MethodHandle MC_ITEMSTACK_SET_TAG;
    private static final MethodHandle CRAFT_ITEMSTACK_NMS_COPY;
    private static final MethodHandle CRAFT_ITEMSTACK_CRAFT_MIRROR;

    protected CraftBukkitFacet$AbstractBook() {
    }

    protected abstract void sendOpenPacket(@NotNull Player var1);

    @Override
    public boolean isSupported() {
        return super.isSupported() && NBT_IO_DESERIALIZE != null && MC_ITEMSTACK_SET_TAG != null && CRAFT_ITEMSTACK_CRAFT_MIRROR != null && CRAFT_ITEMSTACK_NMS_COPY != null && BOOK_STACK != null;
    }

    @Override
    @NotNull
    public String createMessage(@NotNull Player player, @NotNull Component component) {
        return (String)BukkitComponentSerializer.gson().serialize(component);
    }

    @Override
    @NotNull
    public ItemStack createBook(@NotNull String string, @NotNull String string2, @NotNull Iterable<Object> iterable) {
        return this.applyTag(BOOK_STACK, CraftBukkitFacet$AbstractBook.tagFor(string, string2, iterable));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @Deprecated
    public void openBook(@NotNull Player player, @NotNull ItemStack itemStack) {
        PlayerInventory playerInventory = player.getInventory();
        ItemStack itemStack2 = playerInventory.getItemInHand();
        try {
            playerInventory.setItemInHand(itemStack);
            this.sendOpenPacket(player);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to send openBook packet: %s", itemStack);
        }
        finally {
            playerInventory.setItemInHand(itemStack2);
        }
    }

    private static CompoundBinaryTag tagFor(@NotNull String string, @NotNull String string2, @NotNull Iterable<Object> iterable) {
        ListBinaryTag$Builder<StringBinaryTag> listBinaryTag$Builder = ListBinaryTag.builder(BinaryTagTypes.STRING);
        for (Object object : iterable) {
            listBinaryTag$Builder.add(StringBinaryTag.of((String)object));
        }
        return ((CompoundBinaryTag$Builder)((CompoundBinaryTag$Builder)((CompoundBinaryTag$Builder)((CompoundBinaryTag$Builder)CompoundBinaryTag.builder().putString(BOOK_TITLE, string)).putString(BOOK_AUTHOR, string2)).put(BOOK_PAGES, listBinaryTag$Builder.build())).putByte(BOOK_RESOLVED, (byte)1)).build();
    }

    @NotNull
    private Object createTag(@NotNull CompoundBinaryTag compoundBinaryTag) {
        Object object;
        CraftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream craftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream = new CraftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream(null);
        BinaryTagIO.writer().write(compoundBinaryTag, craftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream);
        DataInputStream dataInputStream = new DataInputStream(craftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream.toInputStream());
        try {
            object = NBT_IO_DESERIALIZE.invoke(dataInputStream);
        }
        catch (Throwable throwable) {
            try {
                try {
                    dataInputStream.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (Throwable throwable3) {
                throw new IOException(throwable3);
            }
        }
        dataInputStream.close();
        return object;
    }

    private ItemStack applyTag(@NotNull ItemStack itemStack, CompoundBinaryTag compoundBinaryTag) {
        if (CRAFT_ITEMSTACK_NMS_COPY == null || MC_ITEMSTACK_SET_TAG == null || CRAFT_ITEMSTACK_CRAFT_MIRROR == null) {
            return itemStack;
        }
        try {
            Object object = CRAFT_ITEMSTACK_NMS_COPY.invoke(itemStack);
            Object object2 = this.createTag(compoundBinaryTag);
            MC_ITEMSTACK_SET_TAG.invoke(object, object2);
            return CRAFT_ITEMSTACK_CRAFT_MIRROR.invoke(object);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to apply NBT tag to ItemStack: %s %s", itemStack, compoundBinaryTag);
            return itemStack;
        }
    }

    static {
        MethodHandle methodHandle = null;
        if (CLASS_NBT_IO != null) {
            for (Method method : CLASS_NBT_IO.getDeclaredMethods()) {
                Class<?> clazz;
                if (!Modifier.isStatic(method.getModifiers()) || !method.getReturnType().equals(CLASS_NBT_TAG_COMPOUND) || method.getParameterCount() != 1 || !(clazz = method.getParameterTypes()[0]).equals(DataInputStream.class) && !clazz.equals(DataInput.class)) continue;
                try {
                    methodHandle = MinecraftReflection.lookup().unreflect(method);
                }
                catch (IllegalAccessException illegalAccessException) {}
                break;
            }
        }
        NBT_IO_DESERIALIZE = methodHandle;
        CLASS_CRAFT_ITEMSTACK = MinecraftReflection.findCraftClass("inventory.CraftItemStack");
        CLASS_MC_ITEMSTACK = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("ItemStack"), MinecraftReflection.findMcClassName("world.item.ItemStack"));
        MC_ITEMSTACK_SET_TAG = MinecraftReflection.searchMethod(CLASS_MC_ITEMSTACK, (Integer)1, "setTag", Void.TYPE, CLASS_NBT_TAG_COMPOUND);
        CRAFT_ITEMSTACK_NMS_COPY = MinecraftReflection.findStaticMethod(CLASS_CRAFT_ITEMSTACK, "asNMSCopy", CLASS_MC_ITEMSTACK, ItemStack.class);
        CRAFT_ITEMSTACK_CRAFT_MIRROR = MinecraftReflection.findStaticMethod(CLASS_CRAFT_ITEMSTACK, "asCraftMirror", CLASS_CRAFT_ITEMSTACK, CLASS_MC_ITEMSTACK);
    }
}

