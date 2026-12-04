package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import nexus.libs.kyori.adventure.platform.facet.Facet$FakeEntity;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Damageable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$FakeEntity<E extends Entity> extends CraftBukkitFacet$PacketFacet<Player> implements Facet$FakeEntity<Player, Location>, Listener {
   private static final Class<? extends World> CLASS_CRAFT_WORLD = MinecraftReflection.findCraftClass("CraftWorld", World.class);
   private static final Class<?> CLASS_NMS_LIVING_ENTITY = MinecraftReflection.findNmsClass("EntityLiving");
   private static final Class<?> CLASS_DATA_WATCHER = MinecraftReflection.findNmsClass("DataWatcher");
   private static final MethodHandle CRAFT_WORLD_CREATE_ENTITY = MinecraftReflection.findMethod(
      CLASS_CRAFT_WORLD, "createEntity", CraftBukkitFacet.access$1100(), Location.class, Class.class
   );
   private static final MethodHandle NMS_ENTITY_GET_BUKKIT_ENTITY = MinecraftReflection.findMethod(
      CraftBukkitFacet.access$1100(), "getBukkitEntity", CraftBukkitFacet.access$900()
   );
   private static final MethodHandle NMS_ENTITY_GET_DATA_WATCHER = MinecraftReflection.findMethod(
      CraftBukkitFacet.access$1100(), "getDataWatcher", CLASS_DATA_WATCHER
   );
   private static final MethodHandle NMS_ENTITY_SET_LOCATION = MinecraftReflection.findMethod(
      CraftBukkitFacet.access$1100(), "setLocation", void.class, double.class, double.class, double.class, float.class, float.class
   );
   private static final MethodHandle NMS_ENTITY_SET_INVISIBLE = MinecraftReflection.findMethod(
      CraftBukkitFacet.access$1100(), "setInvisible", void.class, boolean.class
   );
   private static final MethodHandle DATA_WATCHER_WATCH = MinecraftReflection.findMethod(CLASS_DATA_WATCHER, "watch", void.class, int.class, Object.class);
   private static final Class<?> CLASS_SPAWN_LIVING_PACKET = MinecraftReflection.findNmsClass("PacketPlayOutSpawnEntityLiving");
   private static final MethodHandle NEW_SPAWN_LIVING_PACKET = MinecraftReflection.findConstructor(CLASS_SPAWN_LIVING_PACKET, CLASS_NMS_LIVING_ENTITY);
   private static final Class<?> CLASS_ENTITY_DESTROY_PACKET = MinecraftReflection.findNmsClass("PacketPlayOutEntityDestroy");
   private static final MethodHandle NEW_ENTITY_DESTROY_PACKET = MinecraftReflection.findConstructor(CLASS_ENTITY_DESTROY_PACKET, int[].class);
   private static final Class<?> CLASS_ENTITY_METADATA_PACKET = MinecraftReflection.findNmsClass("PacketPlayOutEntityMetadata");
   private static final MethodHandle NEW_ENTITY_METADATA_PACKET = MinecraftReflection.findConstructor(
      CLASS_ENTITY_METADATA_PACKET, int.class, CLASS_DATA_WATCHER, boolean.class
   );
   private static final Class<?> CLASS_ENTITY_TELEPORT_PACKET = MinecraftReflection.findNmsClass("PacketPlayOutEntityTeleport");
   private static final MethodHandle NEW_ENTITY_TELEPORT_PACKET = MinecraftReflection.findConstructor(
      CLASS_ENTITY_TELEPORT_PACKET, CraftBukkitFacet.access$1100()
   );
   private static final Class<?> CLASS_ENTITY_WITHER = MinecraftReflection.findNmsClass("EntityWither");
   private static final Class<?> CLASS_WORLD = MinecraftReflection.findNmsClass("World");
   private static final Class<?> CLASS_WORLD_SERVER = MinecraftReflection.findNmsClass("WorldServer");
   private static final MethodHandle CRAFT_WORLD_GET_HANDLE = MinecraftReflection.findMethod(CLASS_CRAFT_WORLD, "getHandle", CLASS_WORLD_SERVER);
   private static final MethodHandle NEW_ENTITY_WITHER = MinecraftReflection.findConstructor(CLASS_ENTITY_WITHER, CLASS_WORLD);
   private static final boolean SUPPORTED = (CRAFT_WORLD_CREATE_ENTITY != null || NEW_ENTITY_WITHER != null && CRAFT_WORLD_GET_HANDLE != null)
      && CraftBukkitFacet.access$1000() != null
      && NMS_ENTITY_GET_BUKKIT_ENTITY != null
      && NMS_ENTITY_GET_DATA_WATCHER != null;
   private final E entity;
   private final Object entityHandle;
   protected final Set<Player> viewers;

   protected CraftBukkitFacet$FakeEntity(@NotNull Class<E> var1, @NotNull Location var2) {
      this(BukkitAudience.PLUGIN.get(), var1, var2);
   }

   protected CraftBukkitFacet$FakeEntity(@NotNull Plugin var1, @NotNull Class<E> var2, @NotNull Location var3) {
      Entity var4 = null;
      Object var5 = null;
      if (SUPPORTED) {
         try {
            if (CRAFT_WORLD_CREATE_ENTITY != null) {
               Object var6 = (Object)CRAFT_WORLD_CREATE_ENTITY.invoke((World)var3.getWorld(), (Location)var3, (Class)var2);
               var4 = (Entity)NMS_ENTITY_GET_BUKKIT_ENTITY.invoke((Object)var6);
            } else if (Wither.class.isAssignableFrom(var2) && NEW_ENTITY_WITHER != null) {
               Object var8 = (Object)NEW_ENTITY_WITHER.invoke((Object)(Object)CRAFT_WORLD_GET_HANDLE.invoke((World)var3.getWorld()));
               var4 = (Entity)NMS_ENTITY_GET_BUKKIT_ENTITY.invoke((Object)var8);
            }

            if (CraftBukkitFacet.access$900().isInstance(var4)) {
               var5 = (Object)CraftBukkitFacet.access$1000().invoke((Entity)var4);
            }
         } catch (Throwable var7) {
            Knob.logError(var7, "Failed to create fake entity: %s", var2.getSimpleName());
         }
      }

      this.entity = (E)var4;
      this.entityHandle = var5;
      this.viewers = new HashSet<>();
      if (this.isSupported()) {
         var1.getServer().getPluginManager().registerEvents(this, var1);
      }
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && this.entity != null && this.entityHandle != null;
   }

   @EventHandler(
      ignoreCancelled = false,
      priority = EventPriority.MONITOR
   )
   public void onPlayerMove(PlayerMoveEvent var1) {
      Player var2 = var1.getPlayer();
      if (this.viewers.contains(var2)) {
         this.teleport(var2, this.createPosition(var2));
      }
   }

   @Nullable
   public Object createSpawnPacket() {
      if (this.entity instanceof LivingEntity) {
         try {
            return (Object)NEW_SPAWN_LIVING_PACKET.invoke((Object)this.entityHandle);
         } catch (Throwable var2) {
            Knob.logError(var2, "Failed to create spawn packet: %s", this.entity);
         }
      }

      return null;
   }

   @Nullable
   public Object createDespawnPacket() {
      try {
         return (Object)NEW_ENTITY_DESTROY_PACKET.invoke((int)this.entity.getEntityId());
      } catch (Throwable var2) {
         Knob.logError(var2, "Failed to create despawn packet: %s", this.entity);
         return null;
      }
   }

   @Nullable
   public Object createMetadataPacket() {
      try {
         Object var1 = (Object)NMS_ENTITY_GET_DATA_WATCHER.invoke((Object)this.entityHandle);
         return (Object)NEW_ENTITY_METADATA_PACKET.invoke((int)this.entity.getEntityId(), (Object)var1, (boolean)false);
      } catch (Throwable var2) {
         Knob.logError(var2, "Failed to create update metadata packet: %s", this.entity);
         return null;
      }
   }

   @Nullable
   public Object createLocationPacket() {
      try {
         return (Object)NEW_ENTITY_TELEPORT_PACKET.invoke((Object)this.entityHandle);
      } catch (Throwable var2) {
         Knob.logError(var2, "Failed to create teleport packet: %s", this.entity);
         return null;
      }
   }

   public void broadcastPacket(@Nullable Object var1) {
      for (Player var3 : this.viewers) {
         this.sendPacket(var3, var1);
      }
   }

   @NotNull
   public Location createPosition(@NotNull Player var1) {
      return var1.getLocation();
   }

   @NotNull
   public Location createPosition(double var1, double var3, double var5) {
      return new Location(null, var1, var3, var5);
   }

   public void teleport(@NotNull Player var1, @Nullable Location var2) {
      if (var2 == null) {
         this.viewers.remove(var1);
         this.sendPacket(var1, this.createDespawnPacket());
      } else {
         if (!this.viewers.contains(var1)) {
            this.sendPacket(var1, this.createSpawnPacket());
            this.viewers.add(var1);
         }

         try {
            NMS_ENTITY_SET_LOCATION.invoke(
               (Object)this.entityHandle, (double)var2.getX(), (double)var2.getY(), (double)var2.getZ(), (float)var2.getPitch(), (float)var2.getYaw()
            );
         } catch (Throwable var4) {
            Knob.logError(var4, "Failed to set entity location: %s %s", this.entity, var2);
         }

         this.sendPacket(var1, this.createLocationPacket());
      }
   }

   @Override
   public void metadata(int var1, @NotNull Object var2) {
      if (DATA_WATCHER_WATCH != null) {
         try {
            Object var3 = (Object)NMS_ENTITY_GET_DATA_WATCHER.invoke((Object)this.entityHandle);
            DATA_WATCHER_WATCH.invoke((Object)var3, (int)var1, (Object)var2);
         } catch (Throwable var4) {
            Knob.logError(var4, "Failed to set entity metadata: %s %s=%s", this.entity, var1, var2);
         }

         this.broadcastPacket(this.createMetadataPacket());
      }
   }

   @Override
   public void invisible(boolean var1) {
      if (NMS_ENTITY_SET_INVISIBLE != null) {
         try {
            NMS_ENTITY_SET_INVISIBLE.invoke((Object)this.entityHandle, (boolean)var1);
         } catch (Throwable var3) {
            Knob.logError(var3, "Failed to change entity visibility: %s", this.entity);
         }
      }
   }

   @Deprecated
   @Override
   public void health(float var1) {
      if (this.entity instanceof Damageable) {
         Damageable var2 = (Damageable)this.entity;
         var2.setHealth(var1 * (var2.getMaxHealth() - 0.1F) + 0.1F);
         this.broadcastPacket(this.createMetadataPacket());
      }
   }

   @Override
   public void name(@NotNull Component var1) {
      this.entity.setCustomName(BukkitComponentSerializer.legacy().serialize(var1));
      this.broadcastPacket(this.createMetadataPacket());
   }

   @Override
   public void close() {
      HandlerList.unregisterAll(this);

      for (Player var2 : new LinkedList<>(this.viewers)) {
         this.teleport(var2, null);
      }
   }
}
