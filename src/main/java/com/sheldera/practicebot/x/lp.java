package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCCollisionEvent;
import com.sheldera.nexusnpc.api.event.NPCPistonPushEvent;
import com.sheldera.nexusnpc.api.event.NPCPushEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Keyed;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.Vector;

public class lp {
   private static String bMS = lp.bNJ;
   private static final Random bMT = ThreadLocalRandom.current();
   private static boolean bMU = true;
   private static boolean bMV = false;
   private static final DecimalFormat bMW = new DecimalFormat();

   private lp() {
   }

   public static void d(NPC var0, Entity var1) {
      if (NPCCollisionEvent.getHandlerList().getRegisteredListeners().length > 0) {
         Bukkit.getPluginManager().callEvent(new NPCCollisionEvent(var0, var1));
      }
   }

   public static boolean c0(NPC var0) {
      if (var0 == null) {
         return false;
      } else {
         NPCPistonPushEvent var1 = new NPCPistonPushEvent(var0);
         if (var0.nt()) {
            var1.setCancelled(true);
         }

         Bukkit.getPluginManager().callEvent(var1);
         return var1.isCancelled();
      }
   }

   public static Vector a(NPC var0, double var1, double var3, double var5) {
      boolean var7 = var0 == null || !var0.nt() || var0.mU().b(NPC$Metadata.COLLIDABLE) && var0.mU().<Boolean>a(NPC$Metadata.COLLIDABLE);
      if (NPCPushEvent.getHandlerList().getRegisteredListeners().length == 0) {
         return var7 ? new Vector(var1, var3, var5) : null;
      } else {
         Vector var8 = new Vector(var1, var3, var5);
         NPCPushEvent var9 = new NPCPushEvent(var0, var8, null);
         var9.setCancelled(!var7);
         Bukkit.getPluginManager().callEvent(var9);
         return !var9.isCancelled() ? var9.lx() : null;
      }
   }

   public static float o(float var0) {
      float var1 = (float)(var0 % 360.0);
      if (var1 >= 180.0) {
         var1 = (float)(var1 - 360.0);
      }

      if (var1 < -180.0) {
         var1 = (float)(var1 + 360.0);
      }

      return var1;
   }

   public static float a(float var0, float var1, float var2, float var3) {
      while (var0 < var1) {
         var0 += var3;
      }

      while (var0 >= var2) {
         var0 -= var3;
      }

      return var0;
   }

   public static int a(TimeUnit var0, Duration var1) {
      return (int)(var0.convert(var1.getSeconds(), TimeUnit.SECONDS) + var0.convert(var1.getNano(), TimeUnit.NANOSECONDS));
   }

   public static ItemStack a(Material var0, String var1) {
      return c(var0, var1, null);
   }

   public static ItemStack c(Material var0, String var1, String var2) {
      ItemStack var3 = new ItemStack(var0, 1);
      ItemMeta var4 = var3.getItemMeta();
      var4.setDisplayName(ChatColor.RESET + Messaging.H(var1));
      if (var2 != null) {
         var4.setLore(Arrays.asList(Messaging.H(var2).split(bMX)));
      }

      var4.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
      var3.setItemMeta(var4);
      return var3;
   }

   public static void a(Entity var0, float var1, float var2) {
      double var3 = Math.cos(Math.toRadians(var2));
      Vector var5 = new Vector(Math.sin(Math.toRadians(var1)) * -var3, -Math.sin(Math.toRadians(var2)), Math.cos(Math.toRadians(var1)) * var3).normalize();
      d(var0, var0.getLocation().clone().add(var5));
   }

   public static void b(Entity var0, Entity var1) {
      if (var1 != null && var0 != null && var0.getWorld() == var1.getWorld()) {
         if (var1 instanceof LivingEntity) {
            lc.look(var0, var1);
         } else {
            d(var0, var1.getLocation());
         }
      }
   }

   public static void d(Entity var0, Location var1) {
      a(var0, var1, false);
   }

   public static void a(Entity var0, Location var1, boolean var2) {
      a(var0, var1, var2, true);
   }

   public static void a(Entity var0, Location var1, boolean var2, boolean var3) {
      if (var1 != null && var0.getWorld() == var1.getWorld()) {
         lc.look(var0, var1, var2, var3);
      }
   }

   public static Location g(Block var0) {
      Location var1 = var0.getLocation();
      Location var2 = new Location(var1.getWorld(), var1.getBlockX() + 0.5, var1.getBlockY(), var1.getBlockZ() + 0.5);
      BoundingBox var3 = lc.getCollisionBox(var0);
      if (var3 != null && var3.aIp - var3.aIs < 0.6) {
         var2.setY(var2.getY() + (var3.aIp - var3.aIs));
      }

      return var2;
   }

   public static Entity r(UUID var0) {
      if (bMU) {
         return Bukkit.getEntity(var0);
      } else {
         for (World var2 : Bukkit.getWorlds()) {
            for (Entity var4 : var2.getEntities()) {
               if (var4.getUniqueId().equals(var0)) {
                  return var4;
               }
            }
         }

         return null;
      }
   }

   public static Location y(Entity var0) {
      return var0 instanceof LivingEntity ? ((LivingEntity)var0).getEyeLocation() : var0.getLocation();
   }

   public static EntityType b(String var0, String... var1) {
      try {
         return EntityType.valueOf(var0);
      } catch (IllegalArgumentException var9) {
         for (String var6 : var1) {
            try {
               return EntityType.valueOf(var6);
            } catch (IllegalArgumentException var8) {
            }
         }

         return null;
      }
   }

   public static Material c(String var0, String... var1) {
      try {
         return Material.valueOf(var0);
      } catch (IllegalArgumentException var9) {
         for (String var6 : var1) {
            try {
               return Material.valueOf(var6);
            } catch (IllegalArgumentException var8) {
            }
         }

         return null;
      }
   }

   public static Random sW() {
      return bMT;
   }

   public static String s(UUID var0) {
      return bMY + var0.toString().replace(bMZ, "").substring(0, 12);
   }

   public static float a(Entity var0, double var1, double var3) {
      Location var5 = var0.getLocation();
      double var6 = var5.getX();
      double var8 = var5.getZ();
      double var10 = var6 + var1;
      double var12 = var8 + var3;
      if (var8 > var12) {
         return (float)(-Math.toDegrees(Math.atan((var6 - var10) / (var8 - var12))));
      } else {
         return var8 < var12 ? (float)(-Math.toDegrees(Math.atan((var6 - var10) / (var8 - var12)))) + 180.0F : var5.getYaw();
      }
   }

   public static boolean z(Entity var0) {
      Location var1 = var0.getLocation();
      if (!w(var1)) {
         return false;
      } else {
         Block var2 = var1.getBlock();
         Block var3 = var2.getRelative(BlockFace.UP);
         return var2.getType().isSolid() && var3.getType().isSolid() && lc.isSolid(var2) && lc.isSolid(var3);
      }
   }

   public static boolean g(EntityType var0) {
      if (!var0.name().equals(bNa)
         && !var0.name().equals(bNb)
         && !var0.name().equals(bNc)
         && !var0.name().contains(bNd)
         && !var0.name().equals(bNe)
         && !var0.name().equals(bNf)
         && !var0.name().equals(bNg)) {
         switch (var0) {
            case BAT:
            case BLAZE:
            case ENDER_DRAGON:
            case WITHER:
               return true;
            default:
               return false;
         }
      } else {
         return true;
      }
   }

   public static boolean bK(String var0) {
      return bMS != null ? var0.startsWith(bMS) : false;
   }

   public static boolean a(ItemStack var0, Equipment$EquipmentSlot var1) {
      return bMV && var0.hasItemMeta() && var0.getItemMeta().hasEquippable() && var0.getItemMeta().getEquippable().getSlot() == var1.toBukkit();
   }

   public static boolean h(EntityType var0) {
      String var1 = var0.name();
      return var0 == EntityType.HORSE || var1.contains(bNh) || var1.equals(bNi) || var1.equals(bNj) || var1.equals(bNk) || var1.equals(bNl) || var1.equals(bNm);
   }

   public static boolean w(Location var0) {
      if (var0.getWorld() == null) {
         return false;
      } else {
         int var1 = var0.getBlockX() >> 4;
         int var2 = var0.getBlockZ() >> 4;
         return var0.getWorld().isChunkLoaded(var1, var2);
      }
   }

   public static boolean a(PlayerInteractEntityEvent var0) {
      try {
         return var0.getHand() == EquipmentSlot.OFF_HAND;
      } catch (NoSuchMethodError var2) {
         return false;
      } catch (NoSuchFieldError var3) {
         return false;
      }
   }

   public static boolean c(PlayerInteractEvent var0) {
      try {
         return var0.getHand() == EquipmentSlot.OFF_HAND;
      } catch (NoSuchMethodError var2) {
         return false;
      } catch (NoSuchFieldError var3) {
         return false;
      }
   }

   public static <T extends Keyed> String af(Class<T> var0) {
      return bNn
         + Joiner.on(bNo)
            .join(Bukkit.<Keyed>getRegistry(var0).stream().map(var0x -> var0x.getKey().getKey()).iterator())
            .replace('_', ' ')
            .toLowerCase(Locale.ROOT);
   }

   public static String h(Object[] var0) {
      return bNn + Joiner.on(bNo).join(var0).replace('_', ' ').toLowerCase(Locale.ROOT);
   }

   public static <T extends Enum<?>> T a(T[] var0, String var1) {
      var1 = var1.replace('-', '_').replace(' ', '_');

      for (Enum var5 : var0) {
         if (var1.equalsIgnoreCase(var5.name()) || var1.equalsIgnoreCase(bNp) && var5.name().equals(bNq)) {
            return (T)var5;
         }
      }

      for (Enum var11 : var0) {
         String var6 = var11.name().toLowerCase(Locale.ROOT);
         if (var6.replace(bNr, "").equals(var1) || var6.startsWith(var1)) {
            return (T)var11;
         }
      }

      return null;
   }

   public static boolean e(Player var0, String var1) {
      if (!var1.contains(bNs) && !var1.isEmpty()) {
         for (String var3 : Splitter.on(',').split(var1)) {
            Material var4 = SpigotUtil.oG() ? Material.matchMaterial(var3, false) : Material.matchMaterial(var3);
            if (var4 == var0.getInventory().getItemInHand().getType()) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public static Set<EntityType> g(String... var0) {
      EnumSet var1 = EnumSet.noneOf(EntityType.class);

      for (String var5 : var0) {
         try {
            var1.add(EntityType.valueOf(var5));
         } catch (IllegalArgumentException var7) {
         }
      }

      return var1;
   }

   public static String bL(String var0) {
      return var0.startsWith(bMS) ? var0 : bMS + var0;
   }

   public static String c(String var0, UUID var1) {
      return var1.getMostSignificantBits() == 0L ? bM(var0) : var0;
   }

   public static String a(Enum<?> var0) {
      return var0.name().toLowerCase(Locale.ROOT).replace('_', ' ');
   }

   public static String x(Location var0) {
      return String.format(
         bNt,
         var0.getWorld().getName(),
         bMW.format(var0.getX()),
         bMW.format(var0.getY()),
         bMW.format(var0.getZ()),
         bMW.format(var0.getYaw()),
         bMW.format(var0.getPitch())
      );
   }

   public static void a(NPC var0, Player var1, String var2, boolean var3, boolean var4) {
      List var5 = Splitter.on(' ').omitEmptyStrings().trimResults().limit(2).splitToList(var2);
      String var6 = var5.size() == 2 && ((String)var5.get(0)).equalsIgnoreCase(bNu) ? (String)var5.get(1) : null;
      String var7 = var2;
      if (var2.startsWith(bNv)) {
         var7 = bNw + var2.replaceFirst(bNv, "").trim() + bNx;
      }

      if ((var7.startsWith(bNy) || var7.startsWith(bNz) || var7.startsWith(bNA)) && !var7.contains(bNB)) {
         var7 = var7 + bNC;
      }

      String var8 = Placeholders.a(var7, var1, var0);
      Messaging.m(() -> bNG + var8 + bNH + (var0 == null ? -1 : var0.mY()) + bNI + var1);
      if (!var4) {
         NexusCoreAPI.in().i(() -> Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), var8));
      } else {
         boolean var9 = var1.isOp();
         if (var3) {
            lc.setOpWithoutSaving(var1, true);
         }

         try {
            if (var6 != null) {
               ByteArrayDataOutput var10 = ByteStreams.newDataOutput();
               var10.writeUTF(bND);
               var10.writeUTF(var6);
               var1.sendPluginMessage(NexusCoreAPI.im(), bNE, var10.toByteArray());
            } else {
               var1.chat(bNF + var8);
            }
         } catch (Throwable var14) {
            var14.printStackTrace();
         } finally {
            if (var3 && !var9) {
               lc.setOpWithoutSaving(var1, false);
            }
         }
      }
   }

   public static void a(List<Block> var0, Material var1) {
      if (!var0.isEmpty()) {
         Location var2 = new Location(null, 0.0, 0.0, 0.0);

         for (Player var4 : ((Block)var0.get(0)).getWorld().getPlayers()) {
            for (Block var6 : var0) {
               if (var1 != null) {
                  var4.sendBlockChange(var6.getLocation(var2), var1, (byte)0);
               } else if (SpigotUtil.oG()) {
                  var4.sendBlockChange(var6.getLocation(var2), var6.getBlockData());
               } else {
                  var4.sendBlockChange(var6.getLocation(var2), var6.getType(), var6.getData());
               }
            }
         }
      }
   }

   public static String bM(String var0) {
      return var0.replaceFirst(Pattern.quote(bMS), "");
   }

   static {
      bMW.setMaximumFractionDigits(2);

      try {
         ItemMeta.class.getMethod(bNK);
         bMV = true;
      } catch (NoSuchMethodException var5) {
         bMV = false;
      }

      try {
         Bukkit.class.getMethod(bNL, UUID.class);
      } catch (Exception var4) {
         bMU = false;
      }

      try {
         Class var0 = Class.forName(bNM);
         Object var1 = var0.getMethod(bNN).invoke(null);
         bMS = (String)var1.getClass().getMethod(bNO).invoke(var1);
      } catch (ClassNotFoundException var2) {
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }
}
