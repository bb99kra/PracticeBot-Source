package com.sheldera.nexusnpc.api.util;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Keyed;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.World;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.ItemStack;

public class SpigotUtil {
   private static boolean aMm;
   private static int[] aMn = null;
   private static final Pattern aMo = Pattern.compile(SpigotUtil.aMR);
   private static boolean aMp;
   private static final Map<Class<?>, Boolean> aMq = new WeakHashMap<>();
   private static final Pattern aMr = Pattern.compile(SpigotUtil.aMS);
   private static boolean aMs = true;
   private static boolean awQ;
   private static Boolean aMt;

   public static boolean a(double var0, World var2) {
      if (aMs && var2 != null) {
         try {
            return var0 >= var2.getMinHeight() && var0 <= var2.getMaxHeight();
         } catch (Throwable var4) {
            aMs = false;
            return var0 >= 0.0 && var0 <= 255.0;
         }
      } else {
         return var0 >= 0.0 && var0 <= 255.0;
      }
   }

   public static <T extends Keyed> T a(Class<T> var0, String... var1) {
      if (z(var0)) {
         return a(Bukkit.getRegistry(var0), var1);
      } else {
         for (String var5 : var1) {
            try {
               return Enum.valueOf(var0, var5);
            } catch (IllegalArgumentException var7) {
            }
         }

         return null;
      }
   }

   public static NamespacedKey U(String var0) {
      return q(var0, aMu);
   }

   public static NamespacedKey q(String var0, String var1) {
      int var2 = var0.indexOf(58);
      if (var2 == -1) {
         var0 = var1 + aMv + var0.toLowerCase(Locale.ROOT);
      } else {
         var0 = var0.substring(0, var2) + var0.substring(var2).toLowerCase(Locale.ROOT);
      }

      return NamespacedKey.fromString(var0);
   }

   public static int d(EntityType var0) {
      return oG() ? 256 : 64;
   }

   public static <T extends Keyed> T a(Registry<T> var0, String... var1) {
      for (String var5 : var1) {
         NamespacedKey var6 = U(var5);
         Keyed var7 = var0.get(var6);
         if (var7 != null) {
            return (T)var7;
         }
      }

      return null;
   }

   public static int[] oE() {
      if (aMn != null) {
         return aMn;
      } else {
         String var0 = Bukkit.getBukkitVersion();
         if (var0 != null && !var0.isEmpty()) {
            String[] var1 = var0.split(aMw);
            if (var1[1].contains(aMx)) {
               var1[1] = var1[1].split(aMx)[0];
            }

            if (var1[2].contains(aMx)) {
               var1[2] = var1[2].split(aMx)[0];
            }

            if (var1[2].contains(aMy) || var1[2].contains(aMz)) {
               var1[2] = aMA;
            }

            return var1.length >= 3
               ? (aMn = new int[]{Integer.parseInt(var1[0]), Integer.parseInt(var1[1]), Integer.parseInt(var1[2])})
               : (aMn = new int[]{Integer.parseInt(var1[0]), Integer.parseInt(var1[1])});
         } else {
            return aMn = new int[]{1, 8, 8};
         }
      }
   }

   public static boolean oF() {
      return aMp;
   }

   public static boolean z(Class<?> var0) {
      if (aMq.containsKey(var0)) {
         return false;
      } else {
         try {
            return awQ && Keyed.class.isAssignableFrom(var0) && Bukkit.getRegistry(var0) != null;
         } catch (Exception var2) {
            aMq.put(var0, true);
            return false;
         }
      }
   }

   public static boolean oG() {
      if (aMt == null) {
         try {
            Enchantment.getByKey(Enchantment.getByName(aMB).getKey());
            aMt = true;
         } catch (Exception var1) {
            aMt = false;
         } catch (NoSuchMethodError var2) {
            aMt = false;
         }
      }

      return aMt;
   }

   public static Color V(String var0) {
      if (!var0.contains(aMC)) {
         return Color.fromRGB(Integer.decode(var0));
      } else {
         List var1 = Splitter.on(',').splitToStream(var0).map(Integer::parseInt).collect(Collectors.toList());
         if (var1.size() == 3) {
            return Color.fromRGB((Integer)var1.get(0), (Integer)var1.get(1), (Integer)var1.get(2));
         } else if (var1.size() == 4) {
            return Color.fromARGB((Integer)var1.get(3), (Integer)var1.get(0), (Integer)var1.get(1), (Integer)var1.get(2));
         } else {
            throw new NumberFormatException();
         }
      }
   }

   public static Duration a(String var0, TimeUnit var1) {
      if (var1 == null) {
         Integer var2 = Ints.tryParse(var0);
         if (var2 != null) {
            return Duration.ofMillis(var2 * 50);
         }
      } else if (aMr.matcher(var0).matches()) {
         return Duration.of(Longs.tryParse(var0), b(var1));
      }

      if (var0.endsWith(aMD)) {
         return Duration.ofMillis(Integer.parseInt(var0.substring(0, var0.length() - 1)) * 50);
      } else {
         var0 = aMo.matcher(var0).replaceFirst(aME).replace(aMF, aMG).replace(aMH, aMI);
         if (var0.charAt(0) != 'P') {
            var0 = aMJ + var0;
         }

         return Duration.parse(var0);
      }
   }

   public static Predicate<Entity> W(String var0) {
      Predicate var1 = var0x -> true;

      for (String var5 : var0.split(aMK)) {
         String[] var6 = var5.split(aML);
         String var7 = var6[0];
         String var8 = var6[1];
         switch (var7) {
            case aMM:
               Set var11 = Splitter.on(',').splitToStream(var8).map(var0x -> a(EntityType.class, var0x)).collect(Collectors.toSet());
               var1 = var1.and(var1x -> var11.contains(var1x.getType()));
               break;
            case aMN:
            case aMO:
               List var12 = Splitter.on(',').splitToList(var0);
               var1 = var1.and(var1x -> var12.stream().allMatch(var1xx -> var1x.hasPermission(var1xx)));
               break;
            case aMP:
               List var13 = Splitter.on(',').splitToList(var0);
               var1 = var1.and(var1x -> var1x instanceof Player && PermissionUtil.a(var13, (Player)var1x));
         }
      }

      return var1;
   }

   public static ItemStack b(ItemStack var0, String var1) {
      if (var0 == null || var0.getType() == Material.AIR) {
         var0 = new ItemStack(Material.STONE, 1);
      }

      if (var1.contains(aMQ)) {
         return Bukkit.getItemFactory().createItemStack(var1);
      } else {
         String[] var2 = (String[])Iterables.toArray(Splitter.on(',').split(var1), String.class);
         if (var2.length == 0) {
            return var0;
         } else {
            Material var3 = Material.matchMaterial(var2[0]);
            if (var3 != null) {
               var0.setType(var3);
            }

            if (var2.length > 1) {
               var0.setAmount(Ints.tryParse(var2[1]));
            }

            if (var2.length > 2) {
               Integer var4 = Ints.tryParse(var2[2]);
               var0.setDurability(var4.shortValue());
            }

            return var0;
         }
      }
   }

   public static int d1(String var0) {
      try {
         Duration var1 = a(var0, null);
         return var1 == null ? -1 : toTicks(var1);
      } catch (Exception var2) {
         return -1;
      }
   }

   public static CompletableFuture<Boolean> a(Entity var0, Location var1) {
      return aMm ? var0.teleportAsync(var1) : CompletableFuture.completedFuture(var0.teleport(var1));
   }

   public static CompletableFuture<Boolean> b(Entity var0, Location var1, TeleportCause var2) {
      return aMm ? var0.teleportAsync(var1, var2) : CompletableFuture.completedFuture(var0.teleport(var1, var2));
   }

   private static ChronoUnit b(TimeUnit var0) {
      switch (var0) {
         case NANOSECONDS:
            return ChronoUnit.NANOS;
         case MICROSECONDS:
            return ChronoUnit.MICROS;
         case MILLISECONDS:
            return ChronoUnit.MILLIS;
         case SECONDS:
            return ChronoUnit.SECONDS;
         case MINUTES:
            return ChronoUnit.MINUTES;
         case HOURS:
            return ChronoUnit.HOURS;
         case DAYS:
            return ChronoUnit.DAYS;
         default:
            throw new AssertionError();
      }
   }

   public static int toTicks(Duration var0) {
      return (int)(TimeUnit.MILLISECONDS.convert(var0.getSeconds(), TimeUnit.SECONDS) + TimeUnit.MILLISECONDS.convert(var0.getNano(), TimeUnit.NANOSECONDS))
         / 50;
   }

   static {
      try {
         awQ = Class.forName(aMT) != null;
      } catch (ClassNotFoundException var3) {
      }

      try {
         aMp = Class.forName(aMU) != null;
      } catch (ClassNotFoundException var2) {
      }

      try {
         aMm = Entity.class.getMethod(aMV, Location.class, TeleportCause.class) != null;
      } catch (NoSuchMethodException var1) {
      }
   }
}
