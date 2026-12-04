package com.sheldera.practicebot.x;

import com.google.common.collect.Collections2;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.UUID;
import java.util.stream.Collectors;

public class kY {
   public final String bzt;
   public Multimap<String, ln> bzu;
   public final UUID bzv;
   private static Constructor<GameProfile> bzw;
   private static Constructor<GameProfile> bzx;
   private static MethodHandle bzy = null;
   private static MethodHandle bzz = null;
   private static MethodHandle bzA = null;
   private static Constructor<?> bzB;

   public kY(String var1, UUID var2, Multimap<String, ln> var3) {
      this.bzt = var1;
      this.bzv = var2;
      this.bzu = var3;
   }

   public GameProfile ap(Object var1) {
      try {
         HashMultimap var2 = HashMultimap.create();

         for (String var4 : this.bzu.keySet()) {
            var2.putAll(var4, Collections2.transform(this.bzu.get(var4), var0 -> {
               try {
                  return bzB.newInstance(var0.bMz, var0.bMB, var0.bMA);
               } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | InstantiationException var2x) {
                  var2x.printStackTrace();
                  return null;
               }
            }));
         }

         if (bzx != null) {
            return bzx.newInstance(ar(var1), as(var1), new PropertyMap(var2));
         }

         if (bzw != null) {
            Object var6 = bzw.newInstance(ar(var1), as(var1));
            a(var6, var2);
            return GameProfile.class.cast(var6);
         }
      } catch (Throwable var5) {
         var5.printStackTrace();
      }

      return null;
   }

   public static kY aq(Object var0) {
      return var0 == null ? null : new kY(as(var0), ar(var0), at(var0));
   }

   private static UUID ar(Object var0) {
      try {
         return (UUID)bzy.invoke((Object)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   private static String as(Object var0) {
      try {
         return (String)bzz.invoke((Object)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   private static Multimap<String, ln> at(Object var0) {
      try {
         Multimap var1 = (Multimap)bzA.invoke((Object)var0);
         HashMultimap var2 = HashMultimap.create();

         for (String var4 : var1.keySet()) {
            var2.putAll(var4, var1.get(var4).stream().map(var0x -> ln.av(var0x)).collect(Collectors.toList()));
         }

         return var2;
      } catch (Throwable var5) {
         var5.printStackTrace();
         return null;
      }
   }

   private static void a(Object var0, Multimap var1) {
      try {
         Multimap var2 = (Multimap)bzA.invoke((Object)var0);
         var2.clear();
         var2.putAll(var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   static {
      try {
         bzB = Class.forName(bzC).getConstructor(String.class, String.class, String.class);
         bzB.setAccessible(true);
      } catch (SecurityException | ClassNotFoundException | NoSuchMethodException var4) {
         var4.printStackTrace();
      }

      try {
         bzx = GameProfile.class.getConstructor(UUID.class, String.class, PropertyMap.class);
         bzx.setAccessible(true);
      } catch (SecurityException | NoSuchMethodException var3) {
         try {
            bzw = GameProfile.class.getConstructor(UUID.class, String.class);
            bzw.setAccessible(true);
         } catch (SecurityException | NoSuchMethodException var2) {
            var2.printStackTrace();
         }
      }

      bzA = lc.a(GameProfile.class, bzD, false);
      if (bzA == null) {
         bzA = lc.a(GameProfile.class, bzE, false);
      }

      bzz = lc.a(GameProfile.class, bzF, false);
      if (bzz == null) {
         bzz = lc.a(GameProfile.class, bzG, false);
      }

      bzy = lc.a(GameProfile.class, bzH, false);
      if (bzy == null) {
         bzy = lc.a(GameProfile.class, bzI, false);
      }
   }
}
