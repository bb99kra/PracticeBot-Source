package com.sheldera.nexusnpc.api.util;

import com.google.common.base.Joiner;
import com.google.common.io.BaseEncoding;
import com.sheldera.nexusnpc.api.event.NexusDeserialiseMetaEvent;
import com.sheldera.nexusnpc.api.event.NexusSerialiseMetaEvent;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;

public class ItemStorage {
   private static boolean aID = true;

   private static void a(DataKey var0, ItemStack var1, List<String> var2, String var3) {
      if (var0.A(aIE)) {
         var0 = var0.z1(aIE);
      }

      byte[] var4 = BaseEncoding.base64().decode(var0.getString(""));

      try {
         BukkitObjectInputStream var5 = new BukkitObjectInputStream(new ByteArrayInputStream(var4));
         ItemMeta var6 = (ItemMeta)var5.readObject();
         if (var2 != null) {
            var6.setLore(var2);
         }

         if (var3 != null) {
            var6.setDisplayName(var3);
         }

         var1.setItemMeta(var6);
         Bukkit.getPluginManager().callEvent(new NexusDeserialiseMetaEvent(var0, var1));
      } catch (IOException | ClassNotFoundException var7) {
         var7.printStackTrace();
      }
   }

   public static ItemStack u(DataKey var0) {
      Object var1 = null;
      if (var0.A(aIF) && SpigotUtil.oG()) {
         NamespacedKey var6 = new NamespacedKey(var0.getString(aIG, aIH), var0.getString(aIF).toLowerCase(Locale.ROOT));
         var1 = Material.getMaterial(var6.getKey().toUpperCase(Locale.ROOT), false);
      } else {
         String var2 = var0.getString(aII, var0.getString(aIJ));
         if (var2 == null || var2.length() == 0) {
            return null;
         }

         if (aID) {
            var1 = Registry.MATERIAL.get(SpigotUtil.U(var2));
         } else {
            var1 = SpigotUtil.oG() ? Material.getMaterial(var2, false) : Material.matchMaterial(var2);
         }
      }

      if (var1 != null && var1 != Material.AIR) {
         ItemStack var7 = new ItemStack((Material)var1, var0.getInt(aIK), (short)var0.getInt(aIL, var0.getInt(aIM, 0)));
         if (var0.A(aIN) && var7.getData() != null) {
            var7.getData().setData((byte)var0.getInt(aIN));
         }

         if (var0.A(aIO)) {
            List var3 = null;
            String var4 = null;
            if (var0.A(aIP) && var0.getBoolean(aIQ, false)) {
               var3 = Messaging.I(var0.getString(aIR));
               var4 = var0.getString(aIS);
               var0.setBoolean(aIQ, false);
            }

            a(var0.z1(aIO), var7, var3, var4);
         }

         return var7;
      } else {
         return null;
      }
   }

   public static void a(DataKey var0, ItemStack var1) {
      if (var1 == null) {
         var1 = new ItemStack(Material.AIR);
      }

      if (SpigotUtil.oG()) {
         var0.setString(aII, var1.getType().getKey().getNamespace().equals(aIH) ? var1.getType().getKey().getKey() : var1.getType().getKey().toString());
      } else {
         var0.setString(aII, var1.getType().name());
      }

      var0.setInt(aIK, var1.getAmount());
      if (var1.getDurability() != 0) {
         var0.setInt(aIL, var1.getDurability());
      } else {
         var0.B(aIL);
      }

      if (!SpigotUtil.oG() && var1.getData() != null) {
         var0.setInt(aIN, var1.getData().getData());
      } else {
         var0.B(aIN);
      }

      if (var1.hasItemMeta()) {
         ItemMeta var2 = var1.getItemMeta();
         var0.B(aIT);
         var0.B(aIU);
         if (var2.hasDisplayName()) {
            var0.setString(aIS, var2.getDisplayName());
            var0.setBoolean(aIQ, false);
         } else {
            var0.B(aIS);
         }

         if (var2.hasLore()) {
            var0.setString(aIR, Joiner.on(aIV).join(var2.getLore()));
            var0.setBoolean(aIQ, false);
         } else {
            var0.B(aIR);
         }

         a(var0.z1(aIO), var1.getType(), var2);
      } else {
         var0.B(aIO);
      }

      var0.B(aIW);
   }

   private static void a(DataKey var0, Material var1, ItemMeta var2) {
      var0.B("");
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();

      try {
         BukkitObjectOutputStream var5 = new BukkitObjectOutputStream(var4);
         var5.writeObject(var2);
         var5 = new BukkitObjectOutputStream(var3);
         var5.writeObject(Bukkit.getItemFactory().getItemMeta(var1));
      } catch (IOException var7) {
         var7.printStackTrace();
      } catch (NullPointerException var8) {
         Messaging.f(aIX);
         var8.printStackTrace();
         return;
      }

      String var10 = BaseEncoding.base64().encode(var3.toByteArray());
      String var6 = BaseEncoding.base64().encode(var4.toByteArray());
      if (!var10.equals(var6)) {
         var0.setString("", var6);
         Bukkit.getPluginManager().callEvent(new NexusSerialiseMetaEvent(var0, var2));
      }
   }

   static {
      try {
         Class.forName(aIY).getField(aIZ);
      } catch (Throwable var1) {
         aID = false;
      }
   }
}
