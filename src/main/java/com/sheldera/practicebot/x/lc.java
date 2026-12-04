package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.ProfileLookupCallback;
import com.mojang.authlib.minecraft.client.MinecraftClient;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.command.CommandManager;
import com.sheldera.nexusnpc.api.event.NPCKnockbackEvent;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.EntityDim;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.attribute.Attributable;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Player;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Wither;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.scoreboard.Team;
import org.bukkit.util.Vector;
import org.slf4j.helpers.NOPLogger;

public class lc {
   private static lf bKx;
   private static MethodHandle bKy;
   private static boolean bKz;
   private static MethodHandle bKA;
   private static final Lookup bKB = MethodHandles.lookup();
   private static Field bKC;
   private static boolean bKD = true;
   private static MethodHandle bKE;
   private static boolean bKF = true;
   private static boolean bKG = true;
   private static MethodHandle bKH;
   private static MethodHandle bKI;
   private static MethodHandle bKJ;
   private static MethodHandle bKK;
   private static MethodHandle bKL;
   private static MethodHandle bKM;
   private static MethodHandle bKN;
   private static MethodHandle bKO;

   private lc() {
   }

   public static void activate(Entity var0) {
      bKx.activate(var0);
   }

   public static Long sF() {
      if (bKE == null) {
         return null;
      } else {
         try {
            return (Long)bKE.invoke();
         } catch (Throwable var1) {
            throw new IllegalStateException(bKP, var1);
         }
      }
   }

   public static void addEntityToWorld(Entity var0, SpawnReason var1, Consumer<Boolean> var2) {
      bKx.addEntityToWorld(var0, var1, var2);
   }

   public static void addOrRemoveFromPlayerList(Entity var0, boolean var1) {
      NexusCoreAPI.in().a(var0.getLocation(), () -> bKx.addOrRemoveFromPlayerList(var0, var1));
   }

   public static void attack(LivingEntity var0, LivingEntity var1) {
      bKx.attack(var0, var1);
   }

   public static float[][] a(float var0, double[][] var1) {
      float[][] var2 = new float[8][];
      float var3 = (float)(var1[1][1] - var1[2][1]) * 10.0F * (float) (Math.PI / 180.0);
      float var4 = (float)Math.cos(var3);
      float var5 = (float)Math.sin(var3);
      float var6 = var0 * (float) (Math.PI / 180.0);
      float var7 = (float)Math.sin(var6);
      float var8 = (float)Math.cos(var6);
      var2[2] = new float[]{var7 * 0.5F, 0.0F, -var8 * 0.5F};
      var2[6] = new float[]{var8 * 4.5F, 2.0F, var7 * 4.5F};
      var2[7] = new float[]{var8 * -4.5F, 2.0F, var7 * -4.5F};
      float var9 = (float)(var1[1][1] - var1[0][1]);
      var2[0] = new float[]{var7 * 6.5F * var4, var9 + var5 * 6.5F, -var8 * 6.5F * var4};
      var2[1] = new float[]{var7 * 5.5F * var4, var9 + var5 * 5.5F, -var8 * 5.5F * var4};

      for (int var10 = 3; var10 < 6; var10++) {
         float var11 = var6 + lp.o((float)(var1[var10][0] - var1[1][0])) * (float) (Math.PI / 180.0);
         float var12 = (float)Math.sin(var11);
         float var13 = (float)Math.cos(var11);
         float var14 = (var10 - 2) * 2.0F;
         var2[var10] = new float[]{
            -(var7 * 1.5F + var12 * var14) * var4, (float)(var1[var10][1] - var1[1][1] - (var14 + 1.5F) * var5 + 1.5), (var8 * 1.5F + var13 * var14) * var4
         };
      }

      return var2;
   }

   public static void a(NPC var0, float var1, double var2, double var4, Consumer<NPCKnockbackEvent> var6) {
      if (var0.jw() != null) {
         if (bKF && var0.jw() instanceof Attributable) {
            AttributeInstance var7 = ((Attributable)var0.jw()).getAttribute(SpigotUtil.a(Registry.ATTRIBUTE, bKQ, bKR));
            if (var7 != null) {
               var1 = (float)(var1 * (1.0 - var7.getValue()));
            }
         }

         Vector var11 = var0.jw().getVelocity();
         Vector var8 = new Vector(var2, 0.0, var4).normalize().multiply(var1);
         Vector var9 = new Vector(
            var11.getX() / 2.0 - var8.getX() - var11.getX(),
            -var11.getY() + (var0.jw().isOnGround() ? Math.min(0.4, var11.getY() / 2.0 + var1) : var11.getY()),
            var11.getZ() / 2.0 - var8.getZ() - var11.getZ()
         );
         NPCKnockbackEvent var10 = new NPCKnockbackEvent(var0, var1, var9, null);
         Bukkit.getPluginManager().callEvent(var10);
         if (!bKD) {
            var10.lp().multiply(new Vector(-1, 0, -1));
         }

         if (!var10.isCancelled()) {
            var6.accept(var10);
         }
      }
   }

   public static void cancelMoveDestination(Entity var0) {
      bKx.cancelMoveDestination(var0);
   }

   public static boolean canNavigateTo(Entity var0, Location var1, NavigatorParameters var2) {
      return bKx.canNavigateTo(var0, var1, var2);
   }

   public static void a(ItemMeta var0) {
      if (!bKz) {
         if (bKy == null) {
            Class var1 = var0.getClass();

            while (!var1.getName().contains(bKS)) {
               var1 = var1.getSuperclass();
            }

            bKy = d(var1, bKT);
            if (bKy == null) {
               bKz = true;
               return;
            }
         }

         try {
            bKy.invoke((ItemMeta)var0, (Void)null);
         } catch (Throwable var2) {
            var2.printStackTrace();
         }
      }
   }

   public static Iterable<Object> createBundlePacket(List<Object> var0) {
      return bKx.createBundlePacket(var0);
   }

   public static kV o(Entity var0) {
      return createPacketTracker(var0, new kW());
   }

   public static kV createPacketTracker(Entity var0, kW var1) {
      return bKx.createPacketTracker(var0, var1);
   }

   public static GameProfile fillProfileProperties(GameProfile var0, boolean var1) {
      return bKx.fillProfileProperties(var0, var1);
   }

   public static void a(String[] var0, ProfileLookupCallback var1) {
      if (bKG) {
         bKx.getGameProfileRepository().findProfilesByNames(var0, var1);
      } else {
         if (bKA == null) {
            try {
               Class var2 = Class.forName(bKU);
               Object var3 = var2.getField(bKV).get(null);
               MethodHandle var4 = a(bKx.getGameProfileRepository().getClass(), bKW, false, String[].class, var2, ProfileLookupCallback.class);
               bKA = MethodHandles.insertArguments(var4, 2, var3);
            } catch (Exception var6) {
               bKA = a(bKx.getGameProfileRepository().getClass(), bKW, false, String[].class, ProfileLookupCallback.class);
            }
         }

         try {
            bKA.invoke((GameProfileRepository)bKx.getGameProfileRepository(), (String[])var0, (ProfileLookupCallback)var1);
         } catch (Throwable var5) {
            var5.printStackTrace();
         }
      }
   }

   public static BlockBreaker getBlockBreaker(Entity var0, Block var1, BlockBreaker$BlockBreakerConfiguration var2) {
      return bKx.getBlockBreaker(var0, var1, var2);
   }

   public static Object getBossBar(Entity var0) {
      return bKx.getBossBar(var0);
   }

   public static BoundingBox getBoundingBox(Entity var0) {
      return bKx.getBoundingBox(var0);
   }

   public static double p(Entity var0) {
      return bKx.p(var0);
   }

   public static BoundingBox getCollisionBox(Block var0) {
      return var0.getType() == Material.AIR ? BoundingBox.aIu : bKx.getCollisionBox(var0).y(var0.getX(), var0.getY(), var0.getZ());
   }

   public static BoundingBox b(BlockData var0) {
      return bKx.getCollisionBox(var0);
   }

   public static Map<String, Object> getComponentMap(ItemStack var0) {
      return bKx.getComponentMap(var0);
   }

   public static Location getDestination(Entity var0) {
      return bKx.getDestination(var0);
   }

   public static int c(NPC var0, int var1) {
      return var0 != null && var0.jn().iK().ja() != -1 ? var0.jn().iK().ja() : var1;
   }

   public static Field a(Class<?> var0, String var1) {
      return a(var0, var1, true);
   }

   public static Field a(Class<?> var0, String var1, boolean var2) {
      if (var0 == null) {
         return null;
      } else {
         Field var3 = null;

         try {
            var3 = var0.getDeclaredField(var1);
            var3.setAccessible(true);
            return var3;
         } catch (Exception var5) {
            if (var2) {
               Messaging.b(bKX, var1, var5.getLocalizedMessage());
               if (Messaging.ow()) {
                  var5.printStackTrace();
               }
            }

            return null;
         }
      }
   }

   private static List<Field> a(Class<?> var0, Class<?> var1, boolean var2) {
      ArrayList var3 = new ArrayList();

      for (Field var7 : var0.getDeclaredFields()) {
         if (!(var2 ^ Modifier.isStatic(var7.getModifiers())) && var7.getType() == var1) {
            var3.add(var7);
            var7.setAccessible(true);
         }
      }

      return var3;
   }

   public static List<MethodHandle> b(Class<?> var0, Class<?> var1) {
      List var2 = a(var0, var1, false);
      return var2.isEmpty() ? Collections.emptyList() : var2.stream().map(var0x -> {
         try {
            return bKB.unreflectGetter(var0x);
         } catch (Throwable var2x) {
            var2x.printStackTrace();
            return null;
         }
      }).filter(var0x -> var0x != null).collect(Collectors.toList());
   }

   public static MethodHandle b(Class<?> var0, String var1) {
      return b(var0, var1, true);
   }

   public static MethodHandle b(Class<?> var0, String var1, boolean var2) {
      return a(a(var0, var1, var2), var2);
   }

   public static MethodHandle a(Field var0, boolean var1) {
      if (var0 == null) {
         return null;
      } else if (bKC != null) {
         try {
            bKC.setInt(var0, var0.getModifiers() & -17);
         } catch (Exception var7) {
            if (var1) {
               Messaging.b(bKX, var0.getName(), var7.getLocalizedMessage());
               if (Messaging.ow()) {
                  var7.printStackTrace();
               }
            }

            return null;
         }

         try {
            return bKB.unreflectSetter(var0);
         } catch (Exception var6) {
            if (var1) {
               Messaging.b(bKX, var0.getName(), var6.getLocalizedMessage());
               if (Messaging.ow()) {
                  var6.printStackTrace();
               }
            }

            return null;
         }
      } else {
         if (bKO == null) {
            Object var2;
            try {
               var2 = a(Class.forName(bKY), bKZ).get(null);
            } catch (Exception var9) {
               if (var1) {
                  Messaging.b(bKX, var0.getName(), var9.getLocalizedMessage());
                  if (Messaging.ow()) {
                     var9.printStackTrace();
                  }
               }

               return null;
            }

            bKO = a(var2.getClass(), bLa, true, Field.class).bindTo(var2);
            bKH = a(var2.getClass(), bLb, true, Field.class).bindTo(var2);
            bKN = a(var2.getClass(), bLc, true, Object.class, long.class, Object.class).bindTo(var2);
            bKL = a(var2.getClass(), bLd, true, Object.class, long.class, int.class).bindTo(var2);
            bKK = a(var2.getClass(), bLe, true, Object.class, long.class, float.class).bindTo(var2);
            bKJ = a(var2.getClass(), bLf, true, Object.class, long.class, double.class).bindTo(var2);
            bKI = a(var2.getClass(), bLg, true, Object.class, long.class, boolean.class).bindTo(var2);
            bKM = a(var2.getClass(), bLh, true, Object.class, long.class, long.class).bindTo(var2);
         }

         try {
            boolean var10 = Modifier.isStatic(var0.getModifiers());
            long var3 = (Long)(var10 ? (Object)bKO.invoke((Field)var0) : (Object)bKH.invoke((Field)var0));
            MethodHandle var5 = var0.getType() == int.class
               ? bKL
               : (
                  var0.getType() == boolean.class
                     ? bKI
                     : (var0.getType() == double.class ? bKJ : (var0.getType() == float.class ? bKK : (var0.getType() == long.class ? bKM : bKN)))
               );
            return var10 ? MethodHandles.insertArguments(var5, 0, var0.getDeclaringClass(), var3) : MethodHandles.insertArguments(var5, 1, var3);
         } catch (Throwable var8) {
            if (var1) {
               Messaging.b(bKX, var0.getName(), var8.getLocalizedMessage());
               if (Messaging.ow()) {
                  var8.printStackTrace();
               }
            }

            return null;
         }
      }
   }

   public static MethodHandle c(Class<?> var0, Class<?> var1) {
      try {
         List var2 = a(var0, var1, false);
         return var2.isEmpty() ? null : a((Field)var2.get(0), true);
      } catch (Exception var3) {
         Messaging.b(bKX, var1, var3.getLocalizedMessage());
         if (Messaging.ow()) {
            var3.printStackTrace();
         }

         return null;
      }
   }

   public static MethodHandle d(Class<?> var0, Class<?> var1) {
      try {
         List var2 = a(var0, var1, false);
         return var2.isEmpty() ? null : bKB.unreflectGetter((Field)var2.get(0));
      } catch (Exception var3) {
         Messaging.b(bKX, var1, var3.getLocalizedMessage());
         if (Messaging.ow()) {
            var3.printStackTrace();
         }

         return null;
      }
   }

   public static MethodHandle a(Class<?> var0, boolean var1, Class<?>... var2) {
      return a(var0, var1, null, var2);
   }

   public static MethodHandle a(Class<?> var0, boolean var1, Class<?> var2, Class<?>... var3) {
      if (var0 == null) {
         return null;
      } else {
         try {
            Method var4 = null;

            for (Method var8 : var0.getDeclaredMethods()) {
               if (var2 == null || var2.equals(var8.getReturnType())) {
                  Class[] var9 = var8.getParameterTypes();
                  if (var9.length == var3.length) {
                     var4 = var8;

                     for (int var10 = 0; var10 < var9.length; var10++) {
                        if (var9[var10] != var3[var10]) {
                           var4 = null;
                           break;
                        }
                     }

                     if (var4 != null) {
                        break;
                     }
                  }
               }
            }

            if (var4 == null) {
               return null;
            } else {
               var4.setAccessible(true);
               return bKB.unreflect(var4);
            }
         } catch (Exception var11) {
            if (var1) {
               Messaging.b(bLi, var11.getLocalizedMessage());
               if (Messaging.ow()) {
                  var11.printStackTrace();
               }
            }

            return null;
         }
      }
   }

   public static MethodHandle e(Class<?> var0, Class<?> var1) {
      try {
         List var2 = a(var0, var1, false);
         return var2.isEmpty() ? null : bKB.unreflectSetter((Field)var2.get(0));
      } catch (Exception var3) {
         Messaging.b(bKX, var1, var3.getLocalizedMessage());
         return null;
      }
   }

   public static MethodHandle f(Class<?> var0, Class<?> var1) {
      try {
         List var2 = a(var0, var1, true);
         return var2.isEmpty() ? null : bKB.unreflectGetter((Field)var2.get(0));
      } catch (Exception var3) {
         Messaging.b(bKX, var1, var3.getLocalizedMessage());
         return null;
      }
   }

   public static <T> T g(Class<?> var0, Class<?> var1) {
      try {
         return (T)(Object)f(var0, var1).invoke();
      } catch (Throwable var3) {
         var3.printStackTrace();
         return null;
      }
   }

   public static float getForwardBackwardMovement(Entity var0) {
      return bKx.getForwardBackwardMovement(var0);
   }

   public static MethodHandle c(Class<?> var0, String var1) {
      return c(var0, var1, true);
   }

   public static MethodHandle c(Class<?> var0, String var1, boolean var2) {
      try {
         return bKB.unreflectGetter(a(var0, var1, var2));
      } catch (Exception var4) {
         if (var2) {
            Messaging.b(bKX, var1, var4.getLocalizedMessage());
            if (Messaging.ow()) {
               var4.printStackTrace();
            }
         }

         return null;
      }
   }

   public static float getHeadYaw(Entity var0) {
      return bKx.getHeadYaw(var0);
   }

   public static float a(NPC var0, float var1) {
      if (var0 == null) {
         return var1;
      } else {
         return var0.mU().b(NPC$Metadata.JUMP_POWER_SUPPLIER)
            ? (Float)((Function)var0.mU().<Function<NPC, R>>a(NPC$Metadata.JUMP_POWER_SUPPLIER)).apply(var0)
            : var1;
      }
   }

   public static List<kU> getMetadata(Entity var0) {
      return bKx.getMetadata(var0);
   }

   public static MethodHandle a(Class<?> var0, String var1, boolean var2, Class<?>... var3) {
      if (var0 == null) {
         return null;
      } else {
         try {
            Method var4 = var0.getDeclaredMethod(var1, var3);
            var4.setAccessible(true);
            return bKB.unreflect(var4);
         } catch (Exception var5) {
            if (var2) {
               Messaging.b(bLi, var1, var5.getLocalizedMessage());
               if (Messaging.ow()) {
                  var5.printStackTrace();
               }
            }

            return null;
         }
      }
   }

   public static float getMovementSpeed(Entity var0) {
      return bKx.getMovementSpeed(var0);
   }

   public static kV getPacketTracker(Entity var0) {
      if (var0 == null) {
         return null;
      } else {
         if (var0 instanceof hz) {
            PacketNPC var1 = ((hz)var0).getNPC().n(PacketNPC.class);
            if (var1 != null) {
               return var1.getPacketTracker();
            }
         }

         return !var0.isValid() ? null : bKx.getPacketTracker(var0);
      }
   }

   public static kV q(Entity var0) {
      return var0 == null ? null : bKx.getPacketTracker(var0);
   }

   public static List<Entity> getPassengers(Entity var0) {
      return bKx.getPassengers(var0);
   }

   public static GameProfile getProfile(Player var0) {
      return bKx.getProfile(var0);
   }

   public static GameProfile getProfile(SkullMeta var0) {
      return bKx.getProfile(var0);
   }

   public static float getRidingHeightOffset(Entity var0, Entity var1) {
      return bKx.getRidingHeightOffset(var0, var1);
   }

   public static MethodHandle d(Class<?> var0, String var1) {
      return d(var0, var1, true);
   }

   public static MethodHandle d(Class<?> var0, String var1, boolean var2) {
      try {
         return bKB.unreflectSetter(a(var0, var1, var2));
      } catch (Exception var4) {
         if (var2) {
            Messaging.b(bKX, var1, var4.getLocalizedMessage());
            if (Messaging.ow()) {
               var4.printStackTrace();
            }
         }

         return null;
      }
   }

   public static Collection<MethodHandle> h(Class<?> var0, Class<?> var1) {
      List var2 = a(var0, var1, false);
      return var2.isEmpty() ? Collections.emptyList() : var2.stream().map(var0x -> {
         try {
            return bKB.unreflectSetter(var0x);
         } catch (Throwable var2x) {
            var2x.printStackTrace();
            return null;
         }
      }).filter(var0x -> var0x != null).collect(Collectors.toList());
   }

   public static String getSoundPath(Sound var0) {
      return bKx.getSoundPath(var0);
   }

   public static Entity getSource(BlockCommandSender var0) {
      return bKx.getSource(var0);
   }

   public static <T> T e(Class<?> var0, String var1) {
      try {
         return (T)(Object)c(var0, var1).invoke();
      } catch (Throwable var3) {
         var3.printStackTrace();
         return null;
      }
   }

   public static float getStepHeight(Entity var0) {
      return bKx.getStepHeight(var0);
   }

   public static hx getTargetNavigator(Entity var0, Entity var1, NavigatorParameters var2) {
      return bKx.getTargetNavigator(var0, var1, var2);
   }

   public static ht getTargetNavigator(Entity var0, Iterable<Vector> var1, NavigatorParameters var2) {
      return bKx.getTargetNavigator(var0, var1, var2);
   }

   public static ht getTargetNavigator(Entity var0, Location var1, NavigatorParameters var2) {
      return bKx.getTargetNavigator(var0, var1, var2);
   }

   public static Entity getVehicle(Entity var0) {
      return bKx.getVehicle(var0);
   }

   public static Collection<Player> r(Entity var0) {
      return bKx.r(var0);
   }

   public static double getWidth(Entity var0) {
      return bKx.getWidth(var0);
   }

   public static float getXZMovement(Entity var0) {
      return bKx.getXZMovement(var0);
   }

   public static float getYaw(Entity var0) {
      return bKx.getYaw(var0);
   }

   public static void i(Class<?> var0, Class<?> var1) {
      try {
         Class var2 = Class.forName(bLj);
         Method var3 = Class.class.getMethod(bLk);
         Method var4 = var2.getMethod(bLl, String.class, var2);
         var4.invoke(var3.invoke(var0), var0.getPackage().getName(), var3.invoke(var1));
      } catch (Exception var5) {
      }
   }

   public static boolean a(NPC var0, Supplier<Boolean> var1, Runnable var2) {
      if (var0 == null) {
         return (Boolean)var1.get();
      } else {
         boolean var3 = var0.nt();
         if (var3 && var0.mU().a(NPC$Metadata.LEASH_PROTECTED, var3)) {
            if ((Boolean)var1.get()) {
               var2.run();
            }

            return false;
         } else {
            return (Boolean)var1.get();
         }
      }
   }

   public static boolean isOnGround(Entity var0) {
      return bKx.isOnGround(var0);
   }

   public static boolean isSneaking(Entity var0) {
      return bKx.isSneaking(var0);
   }

   public static boolean isSolid(Block var0) {
      return bKx.isSolid(var0);
   }

   public static boolean isValid(Entity var0) {
      return bKx.isValid(var0);
   }

   public static void load(CommandManager var0) {
      bKx.load(var0);
   }

   public static void sG() {
      int[] var0 = SpigotUtil.oE();
      String var1 = null;
      switch (var0[1]) {
         case 8:
            var1 = bLm;
         case 9:
         default:
            break;
         case 10:
            var1 = bLn;
            break;
         case 11:
            var1 = bLo;
            break;
         case 12:
            var1 = bLp;
            break;
         case 13:
            var1 = bLq;
            break;
         case 14:
            var1 = bLr;
            break;
         case 15:
            var1 = bLs;
            break;
         case 16:
            var1 = bLt;
            break;
         case 17:
            var1 = bLu;
            break;
         case 18:
            var1 = bLv;
            break;
         case 19:
            var1 = bLw;
            break;
         case 20:
            var1 = bLx;
            break;
         case 21:
            if (var0[2] < 9) {
               var1 = bLy;
            } else if (var0[2] < 11) {
               var1 = bLz;
            } else {
               var1 = bLA;
            }
      }

      switch (var0[0]) {
         case 26:
         case 27:
            var1 = bLB + var0[1] + bLC;
         default:
            Object var2 = null;

            try {
               var2 = Class.forName(bLD);
            } catch (ClassNotFoundException var4) {
               var2 = Class.forName(bLE + var1 + bLF);
            }

            i((Class<?>)var2, lc.class);
            bKx = (lf)Class.forName(bLG + var1 + bLH).getConstructor().newInstance();
      }
   }

   public static void look(Entity var0, Entity var1) {
      bKx.look(var0, var1);
   }

   public static void look(Entity var0, float var1, float var2) {
      bKx.look(var0, var1, var2);
   }

   public static void look(Entity var0, Location var1, boolean var2, boolean var3) {
      bKx.look(var0, var1, var2, var3);
   }

   public static void markPoseDirty(Entity var0) {
      bKx.markPoseDirty(var0);
   }

   public static void mount(Entity var0, Entity var1) {
      bKx.mount(var0, var1);
   }

   public static InventoryView openAnvilInventory(Player var0, Inventory var1, String var2) {
      return bKx.openAnvilInventory(var0, var1, var2);
   }

   public static void playAnimation(lh var0, Player var1, Iterable<Player> var2) {
      bKx.playAnimation(var0, var1, var2);
   }

   public static Runnable af(Player var0) {
      return bKx.playerTicker(var0 instanceof hz ? ((hz)var0).getNPC() : null, var0);
   }

   public static void positionInteractionText(Player var0, Entity var1, Entity var2, double var3) {
      bKx.positionInteractionText(var0, var1, var2, var3);
   }

   public static void registerEntityClass(Class<?> var0, Object var1) {
      bKx.registerEntityClass(var0, var1);
   }

   public static void remove(Entity var0) {
      NexusCoreAPI.in().a(var0.getLocation(), () -> bKx.remove(var0));
   }

   public static void removeFromServerPlayerList(Player var0) {
      NexusCoreAPI.in().a(var0, () -> bKx.removeFromServerPlayerList(var0));
   }

   public static void removeFromWorld(Entity var0) {
      NexusCoreAPI.in().a(var0, () -> bKx.removeFromWorld(var0));
   }

   public static void removeHookIfNecessary(FishHook var0) {
      NexusCoreAPI.in().a(var0, () -> bKx.removeHookIfNecessary(var0));
   }

   public static void s(Entity var0) {
      bKx.replaceTrackerEntry(var0);
   }

   public static void sendCameraPacket(Player var0, Entity var1) {
      bKx.sendCameraPacket(var0, var1);
   }

   public static void sendComponent(Player var0, Object var1) {
      bKx.sendComponent(var0, var1);
   }

   public static void b(Entity var0, Iterable<Player> var1) {
      a(var0, var1, null, null, null);
   }

   public static void a(Entity var0, Iterable<Player> var1, Float var2, Float var3, Float var4) {
      bKx.sendPositionUpdate(var0, var1, false, var2, var3, var4);
   }

   public static void a(Entity var0, Float var1, Float var2, Float var3) {
      a(var0, var1, var2, var3, var0x -> true);
   }

   public static void a(Entity var0, Float var1, Float var2, Float var3, Function<Player, Boolean> var4) {
      a(
         var0,
         Iterables.filter(NexusCoreAPI.ii().b(var0.getLocation(), 64.0), var2x -> (var4 == null || (Boolean)var4.apply(var2x)) && !var2x.equals(var0)),
         var1,
         var2,
         var3
      );
   }

   public static boolean sendTabListAdd(Player var0, Player var1) {
      return bKx.sendTabListAdd(var0, var1);
   }

   public static void a(Player var0, Player var1) {
      bKx.sendTabListRemove(var0, ImmutableList.of(var1));
   }

   public static void sendTeamPacket(Player var0, Team var1, int var2) {
      bKx.sendTeamPacket(var0, var1, var2);
   }

   public static void sendTeamPacket(Player var0, String var1, Collection<String> var2, ChatColor var3, boolean var4, boolean var5, int var6) {
      bKx.sendTeamPacket(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void setAggressive(Entity var0, boolean var1) {
      bKx.setAggressive(var0, var1);
   }

   public static void setAllayDancing(Entity var0, boolean var1) {
      bKx.setAllayDancing(var0, var1);
   }

   public static void setArmadilloState(Entity var0, jZ var1) {
      bKx.setArmadilloState(var0, var1);
   }

   public static void setBodyYaw(Entity var0, float var1) {
      bKx.setBodyYaw(var0, var1);
   }

   public static void setBoundingBox(Entity var0, BoundingBox var1) {
      bKx.setBoundingBox(var0, var1);
   }

   public static void setCamelPose(Entity var0, kb var1) {
      bKx.setCamelPose(var0, var1);
   }

   public static void setCustomName(Entity var0, Object var1, String var2) {
      bKx.setCustomName(var0, var1, var2);
   }

   public static void setDestination(Entity var0, double var1, double var3, double var5, float var7) {
      bKx.setDestination(var0, var1, var3, var5, var7);
   }

   public static void setDimensions(Entity var0, EntityDim var1) {
      bKx.setDimensions(var0, var1);
   }

   public static void setEndermanAngry(Enderman var0, boolean var1) {
      bKx.setEndermanAngry(var0, var1);
   }

   public static void setHeadAndBodyYaw(Entity var0, float var1) {
      bKx.setHeadAndBodyYaw(var0, var1);
   }

   public static void setHeadYaw(Entity var0, float var1) {
      bKx.setHeadYaw(var0, var1);
   }

   public static void a(LivingEntity var0, double var1) {
      bKx.a(var0, var1);
   }

   public static void setLocationDirectly(Entity var0, Location var1) {
      bKx.setLocationDirectly(var0, var1);
   }

   public static void setLyingDown(Entity var0, boolean var1) {
      bKx.setLyingDown(var0, var1);
   }

   public static void setMannequinDescription(Entity var0, Object var1) {
      bKx.setMannequinDescription(var0, var1);
   }

   public static void setNavigationTarget(Entity var0, Entity var1, float var2) {
      bKx.setNavigationTarget(var0, var1, var2);
   }

   public static void setNavigationType(Entity var0, ld var1) {
      bKx.setNavigationType(var0, var1);
   }

   public static void setNoGravity(Entity var0, boolean var1) {
      bKx.setNoGravity(var0, var1);
   }

   public static void setOpWithoutSaving(Player var0, boolean var1) {
      bKx.setOpWithoutSaving(var0, var1);
   }

   public static void setPandaSitting(Entity var0, boolean var1) {
      bKx.setPandaSitting(var0, var1);
   }

   public static void setPeekShulker(Entity var0, int var1) {
      if (!var0.getType().name().equals(bLI)) {
         throw new IllegalArgumentException(bLJ);
      } else {
         bKx.setPeekShulker(var0, var1);
      }
   }

   public static void setPiglinDancing(Entity var0, boolean var1) {
      bKx.setPiglinDancing(var0, var1);
   }

   public static void setPitch(Entity var0, float var1) {
      bKx.setPitch(var0, var1);
   }

   public static void setPolarBearRearing(Entity var0, boolean var1) {
      bKx.setPolarBearRearing(var0, var1);
   }

   public static void setPose(Entity var0, iD var1) {
      bKx.setPose(var0, var1);
   }

   public static void sendEntityPose(Entity var0, iD var1, Player var2) {
      bKx.sendEntityPose(var0, var1, var2);
   }

   public static void sendSittingPacket(Entity var0, Location var1, Player var2, boolean var3) {
      bKx.sendSittingPacket(var0, var1, var2, var3);
   }

   public static void destroySittingVehicle(Entity var0) {
      bKx.destroySittingVehicle(var0);
   }

   public static void sendVirtualTextDisplay(Entity var0, Player var1, UUID var2, le var3) {
      bKx.sendVirtualTextDisplay(var0, var1, var2, var3);
   }

   public static void updateVirtualTextDisplay(Player var0, UUID var1, le var2) {
      bKx.updateVirtualTextDisplay(var0, var1, var2);
   }

   public static void destroyVirtualTextDisplay(Entity var0, Player var1, UUID var2) {
      bKx.destroyVirtualTextDisplay(var0, var1, var2);
   }

   public static void forgetVirtualTextDisplay(UUID var0) {
      bKx.forgetVirtualTextDisplay(var0);
   }

   public static void refreshEntityForPlayer(Entity var0, Player var1) {
      bKx.refreshEntityForPlayer(var0, var1);
   }

   public static void setProfile(SkullMeta var0, GameProfile var1) {
      bKx.setProfile(var0, var1);
   }

   public static void setShouldJump(Entity var0) {
      bKx.setShouldJump(var0);
   }

   public static void setSitting(Ocelot var0, boolean var1) {
      bKx.setSitting(var0, var1);
   }

   public static void setSitting(Tameable var0, boolean var1) {
      bKx.setSitting(var0, var1);
   }

   public static void setSneaking(Entity var0, boolean var1) {
      bKx.setSneaking(var0, var1);
   }

   public static void setSnifferState(Entity var0, kd var1) {
      bKx.setSnifferState(var0, var1);
   }

   public static void setStepHeight(Entity var0, float var1) {
      NexusCoreAPI.in().a(var0, () -> bKx.setStepHeight(var0, var1));
   }

   public static void a(Team var0, boolean var1) {
      bKx.a(var0, var1);
   }

   public static void setTextDisplayComponent(Entity var0, Object var1) {
      bKx.setTextDisplayComponent(var0, var1);
   }

   public static void setVerticalMovement(Entity var0, double var1) {
      bKx.setVerticalMovement(var0, var1);
   }

   public static void setWardenPose(Entity var0, Object var1) {
      bKx.setWardenPose(var0, var1);
   }

   public static void a(Wither var0, int var1) {
      bKx.a(var0, var1);
   }

   public static boolean a(NPC var0, Supplier<Boolean> var1) {
      return var0 != null && var0.mU().b(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS) ? false : (Boolean)var1.get();
   }

   public static boolean shouldJump(Entity var0) {
      return bKx.shouldJump(var0);
   }

   public static void shutdown() {
      if (bKx != null) {
         bKx.shutdown();
         bKx = null;
         bKA = null;
      }
   }

   public static void sleep(Player var0, boolean var1) {
      bKx.sleep(var0, var1);
   }

   public static void trySwim(Entity var0) {
      trySwim(var0, MinecraftBlockExaminer.d(var0) ? 0.02F : 0.04F);
   }

   public static void trySwim(Entity var0, float var1) {
      bKx.trySwim(var0, var1);
   }

   public static void updateInventoryTitle(Player var0, SpigotUtil$InventoryViewAPI var1, String var2) {
      bKx.updateInventoryTitle(var0, var1, var2);
   }

   public static void updateNavigationWorld(Entity var0, World var1) {
      bKx.updateNavigationWorld(var0, var1);
   }

   public static void updatePathfindingRange(NPC var0, float var1) {
      bKx.updatePathfindingRange(var0, var1);
   }

   static {
      try {
         Class.forName(bLK);
      } catch (ClassNotFoundException var5) {
         bKD = false;
      }

      try {
         Class.forName(bLL);
      } catch (ClassNotFoundException var4) {
         bKF = false;
      }

      try {
         bKE = a(Class.forName(bLM), bLN, false);
      } catch (ClassNotFoundException var3) {
      }

      try {
         GameProfileRepository.class.getMethod(bKW, String[].class, ProfileLookupCallback.class);
      } catch (Exception var2) {
         bKG = false;
      }

      i(Field.class, lc.class);
      bKC = a(Field.class, bLO, false);

      try {
         b(MinecraftClient.class, bLP).invoke((NOPLogger)NOPLogger.NOP_LOGGER);
      } catch (Throwable var1) {
         var1.printStackTrace();
      }
   }
}
