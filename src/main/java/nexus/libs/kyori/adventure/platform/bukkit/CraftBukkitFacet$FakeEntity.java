/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Damageable
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Wither
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerMoveEvent
 *  org.bukkit.plugin.Plugin
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitAudience;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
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

class CraftBukkitFacet$FakeEntity<E extends Entity>
extends CraftBukkitFacet$PacketFacet<Player>
implements Facet$FakeEntity<Player, Location>,
Listener {
    private static final Class<? extends World> CLASS_CRAFT_WORLD = MinecraftReflection.findCraftClass("CraftWorld", World.class);
    private static final Class<?> CLASS_NMS_LIVING_ENTITY = MinecraftReflection.findNmsClass("EntityLiving");
    private static final Class<?> CLASS_DATA_WATCHER = MinecraftReflection.findNmsClass("DataWatcher");
    private static final MethodHandle CRAFT_WORLD_CREATE_ENTITY = MinecraftReflection.findMethod(CLASS_CRAFT_WORLD, "createEntity", CraftBukkitFacet.access$1100(), Location.class, Class.class);
    private static final MethodHandle NMS_ENTITY_GET_BUKKIT_ENTITY = MinecraftReflection.findMethod(CraftBukkitFacet.access$1100(), "getBukkitEntity", CraftBukkitFacet.access$900(), new Class[0]);
    private static final MethodHandle NMS_ENTITY_GET_DATA_WATCHER = MinecraftReflection.findMethod(CraftBukkitFacet.access$1100(), "getDataWatcher", CLASS_DATA_WATCHER, new Class[0]);
    private static final MethodHandle NMS_ENTITY_SET_LOCATION = MinecraftReflection.findMethod(CraftBukkitFacet.access$1100(), "setLocation", Void.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE);
    private static final MethodHandle NMS_ENTITY_SET_INVISIBLE = MinecraftReflection.findMethod(CraftBukkitFacet.access$1100(), "setInvisible", Void.TYPE, Boolean.TYPE);
    private static final MethodHandle DATA_WATCHER_WATCH = MinecraftReflection.findMethod(CLASS_DATA_WATCHER, "watch", Void.TYPE, Integer.TYPE, Object.class);
    private static final Class<?> CLASS_SPAWN_LIVING_PACKET = MinecraftReflection.findNmsClass("PacketPlayOutSpawnEntityLiving");
    private static final MethodHandle NEW_SPAWN_LIVING_PACKET = MinecraftReflection.findConstructor(CLASS_SPAWN_LIVING_PACKET, CLASS_NMS_LIVING_ENTITY);
    private static final Class<?> CLASS_ENTITY_DESTROY_PACKET = MinecraftReflection.findNmsClass("PacketPlayOutEntityDestroy");
    private static final MethodHandle NEW_ENTITY_DESTROY_PACKET = MinecraftReflection.findConstructor(CLASS_ENTITY_DESTROY_PACKET, int[].class);
    private static final Class<?> CLASS_ENTITY_METADATA_PACKET = MinecraftReflection.findNmsClass("PacketPlayOutEntityMetadata");
    private static final MethodHandle NEW_ENTITY_METADATA_PACKET = MinecraftReflection.findConstructor(CLASS_ENTITY_METADATA_PACKET, Integer.TYPE, CLASS_DATA_WATCHER, Boolean.TYPE);
    private static final Class<?> CLASS_ENTITY_TELEPORT_PACKET = MinecraftReflection.findNmsClass("PacketPlayOutEntityTeleport");
    private static final MethodHandle NEW_ENTITY_TELEPORT_PACKET = MinecraftReflection.findConstructor(CLASS_ENTITY_TELEPORT_PACKET, CraftBukkitFacet.access$1100());
    private static final Class<?> CLASS_ENTITY_WITHER = MinecraftReflection.findNmsClass("EntityWither");
    private static final Class<?> CLASS_WORLD = MinecraftReflection.findNmsClass("World");
    private static final Class<?> CLASS_WORLD_SERVER = MinecraftReflection.findNmsClass("WorldServer");
    private static final MethodHandle CRAFT_WORLD_GET_HANDLE = MinecraftReflection.findMethod(CLASS_CRAFT_WORLD, "getHandle", CLASS_WORLD_SERVER, new Class[0]);
    private static final MethodHandle NEW_ENTITY_WITHER = MinecraftReflection.findConstructor(CLASS_ENTITY_WITHER, CLASS_WORLD);
    private static final boolean SUPPORTED = (CRAFT_WORLD_CREATE_ENTITY != null || NEW_ENTITY_WITHER != null && CRAFT_WORLD_GET_HANDLE != null) && CraftBukkitFacet.access$1000() != null && NMS_ENTITY_GET_BUKKIT_ENTITY != null && NMS_ENTITY_GET_DATA_WATCHER != null;
    private final E entity;
    private final Object entityHandle;
    protected final Set<Player> viewers;

    protected CraftBukkitFacet$FakeEntity(@NotNull Class<E> clazz, @NotNull Location location) {
        this(BukkitAudience.PLUGIN.get(), clazz, location);
    }

    protected CraftBukkitFacet$FakeEntity(@NotNull Plugin plugin, @NotNull Class<E> clazz, @NotNull Location location) {
        Entity entity = null;
        Object object = null;
        if (SUPPORTED) {
            try {
                if (CRAFT_WORLD_CREATE_ENTITY != null) {
                    Object object2 = CRAFT_WORLD_CREATE_ENTITY.invoke(location.getWorld(), location, clazz);
                    entity = NMS_ENTITY_GET_BUKKIT_ENTITY.invoke(object2);
                } else if (Wither.class.isAssignableFrom(clazz) && NEW_ENTITY_WITHER != null) {
                    Object object3 = NEW_ENTITY_WITHER.invoke(CRAFT_WORLD_GET_HANDLE.invoke(location.getWorld()));
                    entity = NMS_ENTITY_GET_BUKKIT_ENTITY.invoke(object3);
                }
                if (CraftBukkitFacet.access$900().isInstance(entity)) {
                    object = CraftBukkitFacet.access$1000().invoke(entity);
                }
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed to create fake entity: %s", clazz.getSimpleName());
            }
        }
        this.entity = entity;
        this.entityHandle = object;
        this.viewers = new HashSet<Player>();
        if (this.isSupported()) {
            plugin.getServer().getPluginManager().registerEvents((Listener)this, plugin);
        }
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && this.entity != null && this.entityHandle != null;
    }

    @EventHandler(ignoreCancelled=false, priority=EventPriority.MONITOR)
    public void onPlayerMove(PlayerMoveEvent playerMoveEvent) {
        Player player = playerMoveEvent.getPlayer();
        if (this.viewers.contains(player)) {
            this.teleport(player, this.createPosition(player));
        }
    }

    @Nullable
    public Object createSpawnPacket() {
        if (this.entity instanceof LivingEntity) {
            try {
                return NEW_SPAWN_LIVING_PACKET.invoke(this.entityHandle);
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed to create spawn packet: %s", this.entity);
            }
        }
        return null;
    }

    @Nullable
    public Object createDespawnPacket() {
        try {
            return NEW_ENTITY_DESTROY_PACKET.invoke(this.entity.getEntityId());
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to create despawn packet: %s", this.entity);
            return null;
        }
    }

    @Nullable
    public Object createMetadataPacket() {
        try {
            Object object = NMS_ENTITY_GET_DATA_WATCHER.invoke(this.entityHandle);
            return NEW_ENTITY_METADATA_PACKET.invoke(this.entity.getEntityId(), object, false);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to create update metadata packet: %s", this.entity);
            return null;
        }
    }

    @Nullable
    public Object createLocationPacket() {
        try {
            return NEW_ENTITY_TELEPORT_PACKET.invoke(this.entityHandle);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to create teleport packet: %s", this.entity);
            return null;
        }
    }

    public void broadcastPacket(@Nullable Object object) {
        for (Player player : this.viewers) {
            this.sendPacket(player, object);
        }
    }

    @Override
    @NotNull
    public Location createPosition(@NotNull Player player) {
        return player.getLocation();
    }

    @Override
    @NotNull
    public Location createPosition(double d2, double d3, double d4) {
        return new Location(null, d2, d3, d4);
    }

    @Override
    public void teleport(@NotNull Player player, @Nullable Location location) {
        if (location == null) {
            this.viewers.remove(player);
            this.sendPacket(player, this.createDespawnPacket());
            return;
        }
        if (!this.viewers.contains(player)) {
            this.sendPacket(player, this.createSpawnPacket());
            this.viewers.add(player);
        }
        try {
            NMS_ENTITY_SET_LOCATION.invoke(this.entityHandle, location.getX(), location.getY(), location.getZ(), location.getPitch(), location.getYaw());
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to set entity location: %s %s", this.entity, location);
        }
        this.sendPacket(player, this.createLocationPacket());
    }

    @Override
    public void metadata(int n2, @NotNull Object object) {
        if (DATA_WATCHER_WATCH != null) {
            try {
                Object object2 = NMS_ENTITY_GET_DATA_WATCHER.invoke(this.entityHandle);
                DATA_WATCHER_WATCH.invoke(object2, n2, object);
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed to set entity metadata: %s %s=%s", this.entity, n2, object);
            }
            this.broadcastPacket(this.createMetadataPacket());
        }
    }

    @Override
    public void invisible(boolean bl2) {
        if (NMS_ENTITY_SET_INVISIBLE != null) {
            try {
                NMS_ENTITY_SET_INVISIBLE.invoke(this.entityHandle, bl2);
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed to change entity visibility: %s", this.entity);
            }
        }
    }

    @Override
    @Deprecated
    public void health(float f2) {
        if (this.entity instanceof Damageable) {
            Damageable damageable = (Damageable)this.entity;
            damageable.setHealth((double)f2 * (damageable.getMaxHealth() - (double)0.1f) + (double)0.1f);
            this.broadcastPacket(this.createMetadataPacket());
        }
    }

    @Override
    public void name(@NotNull Component component) {
        this.entity.setCustomName(BukkitComponentSerializer.legacy().serialize(component));
        this.broadcastPacket(this.createMetadataPacket());
    }

    @Override
    public void close() {
        HandlerList.unregisterAll((Listener)this);
        for (Player player : new LinkedList<Player>(this.viewers)) {
            this.teleport(player, null);
        }
    }
}

