/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.GameProfileRepository
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.World
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.block.Block
 *  org.bukkit.command.BlockCommandSender
 *  org.bukkit.entity.Enderman
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.FishHook
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Ocelot
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Tameable
 *  org.bukkit.entity.Wither
 *  org.bukkit.event.entity.CreatureSpawnEvent$SpawnReason
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryView
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.SkullMeta
 *  org.bukkit.scoreboard.Team
 *  org.bukkit.scoreboard.Team$Option
 *  org.bukkit.scoreboard.Team$OptionStatus
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.command.CommandManager;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.EntityDim;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import com.sheldera.practicebot.x.ht;
import com.sheldera.practicebot.x.hx;
import com.sheldera.practicebot.x.iD;
import com.sheldera.practicebot.x.jZ;
import com.sheldera.practicebot.x.kU;
import com.sheldera.practicebot.x.kV;
import com.sheldera.practicebot.x.kW;
import com.sheldera.practicebot.x.kb;
import com.sheldera.practicebot.x.kd;
import com.sheldera.practicebot.x.ld;
import com.sheldera.practicebot.x.le;
import com.sheldera.practicebot.x.lh;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Player;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Wither;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.scoreboard.Team;
import org.bukkit.util.Vector;

public interface lf {
    default public void activate(Entity entity) {
    }

    public void addEntityToWorld(Entity var1, CreatureSpawnEvent.SpawnReason var2, Consumer<Boolean> var3);

    public void addOrRemoveFromPlayerList(Entity var1, boolean var2);

    public void attack(LivingEntity var1, LivingEntity var2);

    public void cancelMoveDestination(Entity var1);

    public boolean canNavigateTo(Entity var1, Location var2, NavigatorParameters var3);

    default public Iterable<Object> createBundlePacket(List<Object> list) {
        return list;
    }

    public kV createPacketTracker(Entity var1, kW var2);

    public GameProfile fillProfileProperties(GameProfile var1, boolean var2);

    public BlockBreaker getBlockBreaker(Entity var1, Block var2, BlockBreaker$BlockBreakerConfiguration var3);

    default public Object getBossBar(Entity entity) {
        throw new UnsupportedOperationException();
    }

    public BoundingBox getBoundingBox(Entity var1);

    default public double p(Entity entity) {
        return entity.getHeight();
    }

    public BoundingBox getCollisionBox(Block var1);

    default public BoundingBox getCollisionBox(Object object) {
        return BoundingBox.aIv;
    }

    default public Map<String, Object> getComponentMap(ItemStack itemStack) {
        return itemStack.getItemMeta().serialize();
    }

    public Location getDestination(Entity var1);

    public float getForwardBackwardMovement(Entity var1);

    public GameProfileRepository getGameProfileRepository();

    public float getHeadYaw(Entity var1);

    public List<kU> getMetadata(Entity var1);

    public float getMovementSpeed(Entity var1);

    public kV getPacketTracker(Entity var1);

    public List<Entity> getPassengers(Entity var1);

    public GameProfile getProfile(Player var1);

    public GameProfile getProfile(SkullMeta var1);

    default public float getRidingHeightOffset(Entity entity, Entity entity2) {
        return 0.0f;
    }

    public String getSoundPath(Sound var1);

    public Entity getSource(BlockCommandSender var1);

    public float getStepHeight(Entity var1);

    public hx getTargetNavigator(Entity var1, Entity var2, NavigatorParameters var3);

    public ht getTargetNavigator(Entity var1, Iterable<Vector> var2, NavigatorParameters var3);

    public ht getTargetNavigator(Entity var1, Location var2, NavigatorParameters var3);

    public Entity getVehicle(Entity var1);

    default public Collection<Player> r(Entity entity) {
        return entity.getTrackedBy();
    }

    public double getWidth(Entity var1);

    public float getXZMovement(Entity var1);

    public float getYaw(Entity var1);

    public boolean isOnGround(Entity var1);

    default public boolean isSneaking(Entity entity) {
        if (entity instanceof Player) {
            return ((Player)entity).isSneaking();
        }
        return false;
    }

    public boolean isSolid(Block var1);

    default public boolean v(Entity entity) {
        return entity instanceof Player ? ((Player)entity).isSprinting() : false;
    }

    public boolean isValid(Entity var1);

    public void load(CommandManager var1);

    public void look(Entity var1, Entity var2);

    public void look(Entity var1, float var2, float var3);

    public void look(Entity var1, Location var2, boolean var3, boolean var4);

    default public void markPoseDirty(Entity entity) {
    }

    public void mount(Entity var1, Entity var2);

    public InventoryView openAnvilInventory(Player var1, Inventory var2, String var3);

    public void playAnimation(lh var1, Player var2, Iterable<Player> var3);

    public Runnable playerTicker(NPC var1, Player var2);

    default public void positionInteractionText(Player player, Entity entity, Entity entity2, double d2) {
    }

    public void registerEntityClass(Class<?> var1, Object var2);

    public void remove(Entity var1);

    public void removeFromServerPlayerList(Player var1);

    public void removeFromWorld(Entity var1);

    public void removeHookIfNecessary(FishHook var1);

    public void replaceTrackerEntry(Entity var1);

    public void sendCameraPacket(Player var1, Entity var2);

    public void sendComponent(Player var1, Object var2);

    public void sendPositionUpdate(Entity var1, Iterable<Player> var2, boolean var3, Float var4, Float var5, Float var6);

    public boolean sendTabListAdd(Player var1, Player var2);

    public void sendTabListRemove(Player var1, Collection<Player> var2);

    public void sendTeamPacket(Player var1, Team var2, int var3);

    public void sendTeamPacket(Player var1, String var2, Collection<String> var3, ChatColor var4, boolean var5, boolean var6, int var7);

    default public void setAggressive(Entity entity, boolean bl2) {
    }

    default public void setAllayDancing(Entity entity, boolean bl2) {
        throw new UnsupportedOperationException();
    }

    default public void setArmadilloState(Entity entity, jZ jZ2) {
    }

    public void setBodyYaw(Entity var1, float var2);

    public void setBoundingBox(Entity var1, BoundingBox var2);

    default public void setCamelPose(Entity entity, kb kb2) {
        throw new UnsupportedOperationException();
    }

    public void setCustomName(Entity var1, Object var2, String var3);

    public void setDestination(Entity var1, double var2, double var4, double var6, float var8);

    public void setDimensions(Entity var1, EntityDim var2);

    public void setEndermanAngry(Enderman var1, boolean var2);

    public void setHeadAndBodyYaw(Entity var1, float var2);

    public void setHeadYaw(Entity var1, float var2);

    default public void a(LivingEntity livingEntity, double d2) {
        AttributeInstance attributeInstance = livingEntity.getAttribute(Attribute.KNOCKBACK_RESISTANCE);
        if (attributeInstance != null) {
            attributeInstance.setBaseValue(d2);
        }
    }

    public void setLocationDirectly(Entity var1, Location var2);

    default public void setLyingDown(Entity entity, boolean bl2) {
        throw new UnsupportedOperationException();
    }

    default public void setMannequinDescription(Entity entity, Object object) {
    }

    public void setNavigationTarget(Entity var1, Entity var2, float var3);

    public void setNavigationType(Entity var1, ld var2);

    public void setNoGravity(Entity var1, boolean var2);

    public void setOpWithoutSaving(Player var1, boolean var2);

    default public void setPandaSitting(Entity entity, boolean bl2) {
        throw new UnsupportedOperationException();
    }

    default public void setPeekShulker(Entity entity, int n2) {
        throw new UnsupportedOperationException();
    }

    default public void setPiglinDancing(Entity entity, boolean bl2) {
        throw new UnsupportedOperationException();
    }

    public void setPitch(Entity var1, float var2);

    default public void setPolarBearRearing(Entity entity, boolean bl2) {
        throw new UnsupportedOperationException();
    }

    default public void setPose(Entity entity, iD iD2) {
    }

    default public void sendEntityPose(Entity entity, iD iD2, Player player) {
    }

    default public void sendSittingPacket(Entity entity, Location location, Player player, boolean bl2) {
    }

    default public void destroySittingVehicle(Entity entity) {
    }

    default public void sendVirtualTextDisplay(Entity entity, Player player, UUID uUID, le le2) {
    }

    default public void updateVirtualTextDisplay(Player player, UUID uUID, le le2) {
    }

    default public void destroyVirtualTextDisplay(Entity entity, Player player, UUID uUID) {
    }

    default public void forgetVirtualTextDisplay(UUID uUID) {
    }

    default public void refreshEntityForPlayer(Entity entity, Player player) {
    }

    public void setProfile(SkullMeta var1, GameProfile var2);

    public void setShouldJump(Entity var1);

    public void setSitting(Ocelot var1, boolean var2);

    public void setSitting(Tameable var1, boolean var2);

    default public void setSneaking(Entity entity, boolean bl2) {
        if (entity instanceof Player) {
            ((Player)entity).setSneaking(bl2);
        }
    }

    default public void setSnifferState(Entity entity, kd kd2) {
    }

    public void setStepHeight(Entity var1, float var2);

    default public void a(Team team, boolean bl2) {
        team.setOption(Team.Option.NAME_TAG_VISIBILITY, bl2 ? Team.OptionStatus.ALWAYS : Team.OptionStatus.NEVER);
    }

    default public void setTextDisplayComponent(Entity entity, Object object) {
    }

    public void setVerticalMovement(Entity var1, double var2);

    default public void setWardenPose(Entity entity, Object object) {
    }

    default public void a(Wither wither, int n2) {
        wither.setInvulnerabilityTicks(n2);
    }

    public boolean shouldJump(Entity var1);

    public void shutdown();

    public void sleep(Player var1, boolean var2);

    public void trySwim(Entity var1);

    public void trySwim(Entity var1, float var2);

    public void updateInventoryTitle(Player var1, SpigotUtil$InventoryViewAPI var2, String var3);

    public void updateNavigationWorld(Entity var1, World var2);

    public void updatePathfindingRange(NPC var1, float var2);
}

