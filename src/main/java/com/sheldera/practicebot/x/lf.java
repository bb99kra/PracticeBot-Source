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
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.scoreboard.Team;
import org.bukkit.scoreboard.Team.Option;
import org.bukkit.scoreboard.Team.OptionStatus;
import org.bukkit.util.Vector;

public interface lf {
   default void activate(Entity var1) {
   }

   void addEntityToWorld(Entity var1, SpawnReason var2, Consumer<Boolean> var3);

   void addOrRemoveFromPlayerList(Entity var1, boolean var2);

   void attack(LivingEntity var1, LivingEntity var2);

   void cancelMoveDestination(Entity var1);

   boolean canNavigateTo(Entity var1, Location var2, NavigatorParameters var3);

   default Iterable<Object> createBundlePacket(List<Object> var1) {
      return var1;
   }

   kV createPacketTracker(Entity var1, kW var2);

   GameProfile fillProfileProperties(GameProfile var1, boolean var2);

   BlockBreaker getBlockBreaker(Entity var1, Block var2, BlockBreaker$BlockBreakerConfiguration var3);

   default Object getBossBar(Entity var1) {
      throw new UnsupportedOperationException();
   }

   BoundingBox getBoundingBox(Entity var1);

   default double p(Entity var1) {
      return var1.getHeight();
   }

   BoundingBox getCollisionBox(Block var1);

   default BoundingBox getCollisionBox(Object var1) {
      return BoundingBox.aIv;
   }

   default Map<String, Object> getComponentMap(ItemStack var1) {
      return var1.getItemMeta().serialize();
   }

   Location getDestination(Entity var1);

   float getForwardBackwardMovement(Entity var1);

   GameProfileRepository getGameProfileRepository();

   float getHeadYaw(Entity var1);

   List<kU> getMetadata(Entity var1);

   float getMovementSpeed(Entity var1);

   kV getPacketTracker(Entity var1);

   List<Entity> getPassengers(Entity var1);

   GameProfile getProfile(Player var1);

   GameProfile getProfile(SkullMeta var1);

   default float getRidingHeightOffset(Entity var1, Entity var2) {
      return 0.0F;
   }

   String getSoundPath(Sound var1);

   Entity getSource(BlockCommandSender var1);

   float getStepHeight(Entity var1);

   hx getTargetNavigator(Entity var1, Entity var2, NavigatorParameters var3);

   ht getTargetNavigator(Entity var1, Iterable<Vector> var2, NavigatorParameters var3);

   ht getTargetNavigator(Entity var1, Location var2, NavigatorParameters var3);

   Entity getVehicle(Entity var1);

   default Collection<Player> r(Entity var1) {
      return var1.getTrackedBy();
   }

   double getWidth(Entity var1);

   float getXZMovement(Entity var1);

   float getYaw(Entity var1);

   boolean isOnGround(Entity var1);

   default boolean isSneaking(Entity var1) {
      return var1 instanceof Player ? ((Player)var1).isSneaking() : false;
   }

   boolean isSolid(Block var1);

   default boolean v(Entity var1) {
      return var1 instanceof Player ? ((Player)var1).isSprinting() : false;
   }

   boolean isValid(Entity var1);

   void load(CommandManager var1);

   void look(Entity var1, Entity var2);

   void look(Entity var1, float var2, float var3);

   void look(Entity var1, Location var2, boolean var3, boolean var4);

   default void markPoseDirty(Entity var1) {
   }

   void mount(Entity var1, Entity var2);

   InventoryView openAnvilInventory(Player var1, Inventory var2, String var3);

   void playAnimation(lh var1, Player var2, Iterable<Player> var3);

   Runnable playerTicker(NPC var1, Player var2);

   default void positionInteractionText(Player var1, Entity var2, Entity var3, double var4) {
   }

   void registerEntityClass(Class<?> var1, Object var2);

   void remove(Entity var1);

   void removeFromServerPlayerList(Player var1);

   void removeFromWorld(Entity var1);

   void removeHookIfNecessary(FishHook var1);

   void replaceTrackerEntry(Entity var1);

   void sendCameraPacket(Player var1, Entity var2);

   void sendComponent(Player var1, Object var2);

   void sendPositionUpdate(Entity var1, Iterable<Player> var2, boolean var3, Float var4, Float var5, Float var6);

   boolean sendTabListAdd(Player var1, Player var2);

   void sendTabListRemove(Player var1, Collection<Player> var2);

   void sendTeamPacket(Player var1, Team var2, int var3);

   void sendTeamPacket(Player var1, String var2, Collection<String> var3, ChatColor var4, boolean var5, boolean var6, int var7);

   default void setAggressive(Entity var1, boolean var2) {
   }

   default void setAllayDancing(Entity var1, boolean var2) {
      throw new UnsupportedOperationException();
   }

   default void setArmadilloState(Entity var1, jZ var2) {
   }

   void setBodyYaw(Entity var1, float var2);

   void setBoundingBox(Entity var1, BoundingBox var2);

   default void setCamelPose(Entity var1, kb var2) {
      throw new UnsupportedOperationException();
   }

   void setCustomName(Entity var1, Object var2, String var3);

   void setDestination(Entity var1, double var2, double var4, double var6, float var8);

   void setDimensions(Entity var1, EntityDim var2);

   void setEndermanAngry(Enderman var1, boolean var2);

   void setHeadAndBodyYaw(Entity var1, float var2);

   void setHeadYaw(Entity var1, float var2);

   default void a(LivingEntity var1, double var2) {
      AttributeInstance var4 = var1.getAttribute(Attribute.KNOCKBACK_RESISTANCE);
      if (var4 != null) {
         var4.setBaseValue(var2);
      }
   }

   void setLocationDirectly(Entity var1, Location var2);

   default void setLyingDown(Entity var1, boolean var2) {
      throw new UnsupportedOperationException();
   }

   default void setMannequinDescription(Entity var1, Object var2) {
   }

   void setNavigationTarget(Entity var1, Entity var2, float var3);

   void setNavigationType(Entity var1, ld var2);

   void setNoGravity(Entity var1, boolean var2);

   void setOpWithoutSaving(Player var1, boolean var2);

   default void setPandaSitting(Entity var1, boolean var2) {
      throw new UnsupportedOperationException();
   }

   default void setPeekShulker(Entity var1, int var2) {
      throw new UnsupportedOperationException();
   }

   default void setPiglinDancing(Entity var1, boolean var2) {
      throw new UnsupportedOperationException();
   }

   void setPitch(Entity var1, float var2);

   default void setPolarBearRearing(Entity var1, boolean var2) {
      throw new UnsupportedOperationException();
   }

   default void setPose(Entity var1, iD var2) {
   }

   default void sendEntityPose(Entity var1, iD var2, Player var3) {
   }

   default void sendSittingPacket(Entity var1, Location var2, Player var3, boolean var4) {
   }

   default void destroySittingVehicle(Entity var1) {
   }

   default void sendVirtualTextDisplay(Entity var1, Player var2, UUID var3, le var4) {
   }

   default void updateVirtualTextDisplay(Player var1, UUID var2, le var3) {
   }

   default void destroyVirtualTextDisplay(Entity var1, Player var2, UUID var3) {
   }

   default void forgetVirtualTextDisplay(UUID var1) {
   }

   default void refreshEntityForPlayer(Entity var1, Player var2) {
   }

   void setProfile(SkullMeta var1, GameProfile var2);

   void setShouldJump(Entity var1);

   void setSitting(Ocelot var1, boolean var2);

   void setSitting(Tameable var1, boolean var2);

   default void setSneaking(Entity var1, boolean var2) {
      if (var1 instanceof Player) {
         ((Player)var1).setSneaking(var2);
      }
   }

   default void setSnifferState(Entity var1, kd var2) {
   }

   void setStepHeight(Entity var1, float var2);

   default void a(Team var1, boolean var2) {
      var1.setOption(Option.NAME_TAG_VISIBILITY, var2 ? OptionStatus.ALWAYS : OptionStatus.NEVER);
   }

   default void setTextDisplayComponent(Entity var1, Object var2) {
   }

   void setVerticalMovement(Entity var1, double var2);

   default void setWardenPose(Entity var1, Object var2) {
   }

   default void a(Wither var1, int var2) {
      var1.setInvulnerabilityTicks(var2);
   }

   boolean shouldJump(Entity var1);

   void shutdown();

   void sleep(Player var1, boolean var2);

   void trySwim(Entity var1);

   void trySwim(Entity var1, float var2);

   void updateInventoryTitle(Player var1, SpigotUtil$InventoryViewAPI var2, String var3);

   void updateNavigationWorld(Entity var1, World var2);

   void updatePathfindingRange(NPC var1, float var2);
}
