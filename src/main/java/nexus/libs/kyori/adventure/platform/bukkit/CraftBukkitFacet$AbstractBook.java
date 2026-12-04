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
import nexus.libs.kyori.adventure.nbt.ListBinaryTag;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag$Builder;
import nexus.libs.kyori.adventure.nbt.StringBinaryTag;
import nexus.libs.kyori.adventure.platform.facet.Facet$Book;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;

public abstract class CraftBukkitFacet$AbstractBook extends CraftBukkitFacet$PacketFacet<Player> implements Facet$Book<Player, Object, ItemStack> {
   protected static final int HAND_MAIN = 0;
   private static final Material BOOK_TYPE = (Material)MinecraftReflection.findEnum(Material.class, "WRITTEN_BOOK");
   private static final ItemStack BOOK_STACK = BOOK_TYPE == null ? null : new ItemStack(BOOK_TYPE);
   private static final String BOOK_TITLE = "title";
   private static final String BOOK_AUTHOR = "author";
   private static final String BOOK_PAGES = "pages";
   private static final String BOOK_RESOLVED = "resolved";
   private static final Class<?> CLASS_NBT_TAG_COMPOUND = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("NBTTagCompound"),
      MinecraftReflection.findMcClassName("nbt.CompoundTag"),
      MinecraftReflection.findMcClassName("nbt.NBTTagCompound")
   );
   private static final Class<?> CLASS_NBT_IO = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("NBTCompressedStreamTools"),
      MinecraftReflection.findMcClassName("nbt.NbtIo"),
      MinecraftReflection.findMcClassName("nbt.NBTCompressedStreamTools")
   );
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
      return super.isSupported()
         && NBT_IO_DESERIALIZE != null
         && MC_ITEMSTACK_SET_TAG != null
         && CRAFT_ITEMSTACK_CRAFT_MIRROR != null
         && CRAFT_ITEMSTACK_NMS_COPY != null
         && BOOK_STACK != null;
   }

   @NotNull
   public String createMessage(@NotNull Player var1, @NotNull Component var2) {
      return BukkitComponentSerializer.gson().serialize(var2);
   }

   @NotNull
   public ItemStack createBook(@NotNull String var1, @NotNull String var2, @NotNull Iterable<Object> var3) {
      return this.applyTag(BOOK_STACK, tagFor(var1, var2, var3));
   }

   @Deprecated
   public void openBook(@NotNull Player var1, @NotNull ItemStack var2) {
      PlayerInventory var3 = var1.getInventory();
      ItemStack var4 = var3.getItemInHand();

      try {
         var3.setItemInHand(var2);
         this.sendOpenPacket(var1);
      } catch (Throwable var9) {
         Knob.logError(var9, "Failed to send openBook packet: %s", var2);
      } finally {
         var3.setItemInHand(var4);
      }
   }

   private static CompoundBinaryTag tagFor(@NotNull String var0, @NotNull String var1, @NotNull Iterable<Object> var2) {
      ListBinaryTag$Builder var3 = ListBinaryTag.builder(BinaryTagTypes.STRING);

      for (Object var5 : var2) {
         var3.add(StringBinaryTag.of((String)var5));
      }

      return CompoundBinaryTag.builder().putString("title", var0).putString("author", var1).put("pages", var3.build()).putByte("resolved", (byte)1).build();
   }

   @NotNull
   private Object createTag(@NotNull CompoundBinaryTag var1) {
      CraftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream var2 = new CraftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream(null);
      BinaryTagIO.writer().write(var1, var2);

      try {
         DataInputStream var3 = new DataInputStream(var2.toInputStream());

         Object var4;
         try {
            var4 = (Object)NBT_IO_DESERIALIZE.invoke((DataInputStream)var3);
         } catch (Throwable var7) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }

            throw var7;
         }

         var3.close();
         return var4;
      } catch (Throwable var8) {
         throw new IOException(var8);
      }
   }

   private ItemStack applyTag(@NotNull ItemStack var1, CompoundBinaryTag var2) {
      if (CRAFT_ITEMSTACK_NMS_COPY != null && MC_ITEMSTACK_SET_TAG != null && CRAFT_ITEMSTACK_CRAFT_MIRROR != null) {
         try {
            Object var3 = (Object)CRAFT_ITEMSTACK_NMS_COPY.invoke((ItemStack)var1);
            Object var4 = this.createTag(var2);
            MC_ITEMSTACK_SET_TAG.invoke((Object)var3, (Object)var4);
            return (ItemStack)CRAFT_ITEMSTACK_CRAFT_MIRROR.invoke((Object)var3);
         } catch (Throwable var5) {
            Knob.logError(var5, "Failed to apply NBT tag to ItemStack: %s %s", var1, var2);
            return var1;
         }
      } else {
         return var1;
      }
   }

   static {
      MethodHandle var0 = null;
      if (CLASS_NBT_IO != null) {
         for (Method var4 : CLASS_NBT_IO.getDeclaredMethods()) {
            if (Modifier.isStatic(var4.getModifiers()) && var4.getReturnType().equals(CLASS_NBT_TAG_COMPOUND) && var4.getParameterCount() == 1) {
               Class var5 = var4.getParameterTypes()[0];
               if (var5.equals(DataInputStream.class) || var5.equals(DataInput.class)) {
                  try {
                     var0 = MinecraftReflection.lookup().unreflect(var4);
                  } catch (IllegalAccessException var7) {
                  }
                  break;
               }
            }
         }
      }

      NBT_IO_DESERIALIZE = var0;
      CLASS_CRAFT_ITEMSTACK = MinecraftReflection.findCraftClass("inventory.CraftItemStack");
      CLASS_MC_ITEMSTACK = MinecraftReflection.findClass(
         MinecraftReflection.findNmsClassName("ItemStack"), MinecraftReflection.findMcClassName("world.item.ItemStack")
      );
      MC_ITEMSTACK_SET_TAG = MinecraftReflection.searchMethod(CLASS_MC_ITEMSTACK, 1, "setTag", void.class, CLASS_NBT_TAG_COMPOUND);
      CRAFT_ITEMSTACK_NMS_COPY = MinecraftReflection.findStaticMethod(CLASS_CRAFT_ITEMSTACK, "asNMSCopy", CLASS_MC_ITEMSTACK, ItemStack.class);
      CRAFT_ITEMSTACK_CRAFT_MIRROR = MinecraftReflection.findStaticMethod(CLASS_CRAFT_ITEMSTACK, "asCraftMirror", CLASS_CRAFT_ITEMSTACK, CLASS_MC_ITEMSTACK);
   }
}
