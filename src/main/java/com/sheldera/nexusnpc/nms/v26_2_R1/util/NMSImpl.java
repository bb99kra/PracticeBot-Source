package com.sheldera.nexusnpc.nms.v26_2_R1.util;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.HttpAuthenticationService;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.minecraft.client.MinecraftClient;
import com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService;
import com.mojang.authlib.yggdrasil.response.MinecraftProfilePropertiesResponse;
import com.mojang.math.Transformation;
import com.mojang.util.UndashedUuid;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.astar.pathfinder.DoorExaminer;
import com.sheldera.nexusnpc.api.command.CommandManager;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCMoveEvent;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitInfo;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.EntityDim;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.nexusnpc.core.trait.versioned.AllayTrait;
import com.sheldera.nexusnpc.core.trait.versioned.AreaEffectCloudTrait;
import com.sheldera.nexusnpc.core.trait.versioned.ArmadilloTrait;
import com.sheldera.nexusnpc.core.trait.versioned.AxolotlTrait;
import com.sheldera.nexusnpc.core.trait.versioned.BeeTrait;
import com.sheldera.nexusnpc.core.trait.versioned.BoatTrait;
import com.sheldera.nexusnpc.core.trait.versioned.BossBarTrait;
import com.sheldera.nexusnpc.core.trait.versioned.CamelTrait;
import com.sheldera.nexusnpc.core.trait.versioned.CatTrait;
import com.sheldera.nexusnpc.core.trait.versioned.ChickenTrait;
import com.sheldera.nexusnpc.core.trait.versioned.CopperGolemTrait;
import com.sheldera.nexusnpc.core.trait.versioned.CowTrait;
import com.sheldera.nexusnpc.core.trait.versioned.DisplayTrait;
import com.sheldera.nexusnpc.core.trait.versioned.EnderDragonTrait;
import com.sheldera.nexusnpc.core.trait.versioned.FoxTrait;
import com.sheldera.nexusnpc.core.trait.versioned.FrogTrait;
import com.sheldera.nexusnpc.core.trait.versioned.GoatTrait;
import com.sheldera.nexusnpc.core.trait.versioned.ItemDisplayTrait;
import com.sheldera.nexusnpc.core.trait.versioned.LlamaTrait;
import com.sheldera.nexusnpc.core.trait.versioned.MannequinTrait;
import com.sheldera.nexusnpc.core.trait.versioned.MushroomCowTrait;
import com.sheldera.nexusnpc.core.trait.versioned.PandaTrait;
import com.sheldera.nexusnpc.core.trait.versioned.ParrotTrait;
import com.sheldera.nexusnpc.core.trait.versioned.PhantomTrait;
import com.sheldera.nexusnpc.core.trait.versioned.PigTrait;
import com.sheldera.nexusnpc.core.trait.versioned.PiglinTrait;
import com.sheldera.nexusnpc.core.trait.versioned.PolarBearTrait;
import com.sheldera.nexusnpc.core.trait.versioned.PotionEffectsTrait;
import com.sheldera.nexusnpc.core.trait.versioned.PufferFishTrait;
import com.sheldera.nexusnpc.core.trait.versioned.ShulkerTrait;
import com.sheldera.nexusnpc.core.trait.versioned.SnowmanTrait;
import com.sheldera.nexusnpc.core.trait.versioned.SpellcasterTrait;
import com.sheldera.nexusnpc.core.trait.versioned.SulfurCubeTrait;
import com.sheldera.nexusnpc.core.trait.versioned.TextDisplayTrait;
import com.sheldera.nexusnpc.core.trait.versioned.TropicalFishTrait;
import com.sheldera.nexusnpc.core.trait.versioned.VexTrait;
import com.sheldera.nexusnpc.core.trait.versioned.VillagerTrait;
import com.sheldera.nexusnpc.core.trait.versioned.WardenTrait;
import com.sheldera.nexusnpc.nms.v26_2_R1.entity.EntityHumanNPC;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hc;
import com.sheldera.practicebot.x.ht;
import com.sheldera.practicebot.x.hx;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.iD;
import com.sheldera.practicebot.x.jZ;
import com.sheldera.practicebot.x.kU;
import com.sheldera.practicebot.x.kV;
import com.sheldera.practicebot.x.kW;
import com.sheldera.practicebot.x.kb;
import com.sheldera.practicebot.x.kd;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ld;
import com.sheldera.practicebot.x.le;
import com.sheldera.practicebot.x.lf;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.mY;
import com.sheldera.practicebot.x.nA;
import com.sheldera.practicebot.x.nC;
import com.sheldera.practicebot.x.nF;
import com.sheldera.practicebot.x.nH;
import com.sheldera.practicebot.x.nJ;
import com.sheldera.practicebot.x.nj;
import com.sheldera.practicebot.x.nk;
import com.sheldera.practicebot.x.nr;
import com.sheldera.practicebot.x.nv;
import com.sheldera.practicebot.x.nw;
import com.sheldera.practicebot.x.nx;
import com.sheldera.practicebot.x.ny;
import com.sheldera.practicebot.x.nz;
import java.lang.invoke.MethodHandle;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.ByteArrayTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.LongArrayTag;
import net.minecraft.nbt.NumericTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.PlainTextContents.LiteralContents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.network.protocol.game.ClientboundRotateHeadPacket;
import net.minecraft.network.protocol.game.ClientboundSetCameraPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundSetPassengersPacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket;
import net.minecraft.network.protocol.game.VecDeltaCodec;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket.PosRot;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket.Rot;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Entry;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.DataItem;
import net.minecraft.resources.Identifier;
import net.minecraft.server.dedicated.DedicatedPlayerList;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ChunkMap.TrackedEntity;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.server.players.NameAndId;
import net.minecraft.server.players.ServerOpList;
import net.minecraft.server.players.ServerOpListEntry;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityFluidInteraction;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Interaction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.Display.BillboardConstraints;
import net.minecraft.world.entity.Display.TextDisplay;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WallClimberNavigation;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.animal.armadillo.Armadillo.ArmadilloState;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.dolphin.Dolphin;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.animal.fish.AbstractSchoolingFish;
import net.minecraft.world.entity.animal.fish.Pufferfish;
import net.minecraft.world.entity.animal.fox.Fox;
import net.minecraft.world.entity.animal.panda.Panda;
import net.minecraft.world.entity.animal.polarbear.PolarBear;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.animal.sniffer.Sniffer.State;
import net.minecraft.world.entity.animal.turtle.Turtle;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.decoration.Mannequin;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.end.EnderDragonFight;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.TeamColor;
import net.minecraft.world.scores.Team.CollisionRule;
import net.minecraft.world.scores.Team.Visibility;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.craftbukkit.CraftSound;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.craftbukkit.block.CraftBlock;
import org.bukkit.craftbukkit.block.data.CraftBlockData;
import org.bukkit.craftbukkit.boss.CraftBossBar;
import org.bukkit.craftbukkit.command.CraftBlockCommandSender;
import org.bukkit.craftbukkit.entity.CraftEntity;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.craftbukkit.util.CraftChatMessage;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Tameable;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.event.entity.EntityKnockbackEvent.KnockbackCause;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.scoreboard.Team;
import org.bukkit.util.Vector;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class NMSImpl implements lf {
   private static final MethodHandle bXh = lc.d(Armadillo.class, NMSImpl.bYO);
   private static final MethodHandle bXi = lc.d(AttributeSupplier.class, Map.class);
   private static final MethodHandle bXj = lc.c(AttributeSupplier.class, Map.class);
   private static final MethodHandle bXk = lc.d(AttributeMap.class, AttributeSupplier.class);
   private static final MethodHandle bXl = lc.c(Brain.class, NMSImpl.bYP);
   private static final Set<EntityType> bXm = EnumSet.of(
      EntityType.POLAR_BEAR,
      EntityType.BEE,
      EntityType.SILVERFISH,
      EntityType.SHULKER,
      EntityType.ENDERMITE,
      EntityType.ENDER_DRAGON,
      EntityType.BAT,
      EntityType.SLIME,
      EntityType.DOLPHIN,
      EntityType.MAGMA_CUBE,
      EntityType.HORSE,
      EntityType.GHAST,
      EntityType.HAPPY_GHAST,
      EntityType.SHULKER,
      EntityType.PHANTOM
   );
   private static final MethodHandle bXn = lc.c(Brain.class, NMSImpl.bYQ);
   private static final MethodHandle bXo = lc.e(LivingEntity.class, Brain.class);
   private static final MethodHandle bXp = lc.d(Entity.class, NMSImpl.bYR);
   private static final MethodHandle bXq = NMSImpl.bYn.equals(Bukkit.getName())
      ? lc.c(ServerGamePacketListenerImpl.class.getSuperclass(), NMSImpl.bYS, false)
      : null;
   private static final MethodHandle bXr = NMSImpl.bYn.equals(Bukkit.getName()) ? lc.a(Level.class, NMSImpl.bYT, false) : null;
   private static final MethodHandle bXs = to();
   private static final MethodHandle bXt = lc.a(ChunkMap.class, NMSImpl.bYU, true, ServerPlayer.class, boolean.class);
   private static final MethodHandle bXu = lc.d(ServerGamePacketListenerImpl.class, NMSImpl.bYV);
   public static final MethodHandle CONNECTION_DISCONNECT_LISTENER = lc.d(Connection.class, NMSImpl.bYW);
   public static final MethodHandle CONNECTION_PACKET_LISTENER = lc.d(Connection.class, NMSImpl.bYX);
   private static final MethodHandle bXv = lc.e(CraftBossBar.class, ServerBossEvent.class);
   private static final EntityDataAccessor<Pose> bXw = lc.e(Entity.class, NMSImpl.bYY);
   private static final float bXx = 1.0F;
   public static final MethodHandle ENDERDRAGON_CHECK_WALLS = lc.a(EnderDragon.class, true, boolean.class, AABB.class);
   public static final MethodHandle ENDERDRAGON_HURT = lc.a(EnderDragon.class, NMSImpl.bYZ, true, ServerLevel.class, List.class);
   public static final MethodHandle ENDERDRAGON_KNOCKBACK = lc.a(EnderDragon.class, NMSImpl.bZa, true, ServerLevel.class, List.class);
   private static final EntityDataAccessor<Boolean> bXy = lc.e(EnderMan.class, NMSImpl.bZb);
   private static final MethodHandle bXz = lc.d(Entity.class, NMSImpl.bZc);
   private static final MethodHandle bXA = lc.e(AbstractSchoolingFish.class, int.class);
   private static final MethodHandle bXB = lc.d(Entity.class, EntityFluidInteraction.class);
   private static final MethodHandle bXC = lc.d(EntityFluidInteraction.class, Map.class);
   private static final MethodHandle bXD = lc.e(Mob.class, PathNavigation.class);
   private static CustomEntityRegistry bXE;
   private static MethodHandle bPA;
   private static final MethodHandle bXF = lc.c(Entity.class, NMSImpl.bZd, false);
   private static final MethodHandle bXG = lc.d(Entity.class, NMSImpl.bZd, false);
   private static final MethodHandle bXH = lc.e(FallingBlockEntity.class, BlockState.class);
   private static final MethodHandle bXI = lc.d(FishingHook.class, NMSImpl.bZe);
   private static final MethodHandle bXJ = lc.d(FlyingMoveControl.class, boolean.class);
   private static final MethodHandle bXK = lc.e(FlyingMoveControl.class, boolean.class);
   public static final MethodHandle FOX_SET_FACEPLANTED = lc.a(Fox.class, NMSImpl.bZf, true, boolean.class);
   private static final Location bXL = new Location(null, 0.0, 0.0, 0.0);
   private static final Map<UUID, TextDisplay> bXM = new ConcurrentHashMap<>();
   private static final Map<UUID, TextDisplay> bXN = new ConcurrentHashMap<>();
   private static final MethodHandle bXO;
   private static final MethodHandle bXP = lc.c(Mob.class, NMSImpl.bZg);
   private static final EntityDataAccessor<Float> bXQ = lc.e(Interaction.class, NMSImpl.bZh);
   private static final EntityDataAccessor<Float> bXR = lc.e(Interaction.class, NMSImpl.bZi);
   private static final MethodHandle bXS = lc.c(LivingEntity.class, NMSImpl.bZj);
   private static final MethodHandle bXT = lc.e(Mob.class, LookControl.class);
   private static MethodHandle bPO;
   private static final MethodHandle bXU = lc.d(YggdrasilMinecraftSessionService.class, MinecraftClient.class);
   public static final MethodHandle MOONRISE_IS_REAL_PLAYER = lc.d(ServerPlayer.class, NMSImpl.bZk, false);
   private static final MethodHandle bXV = lc.d(MoveControl.class, NMSImpl.bZl);
   private static final MethodHandle bXW = lc.a(PathNavigation.class, true, PathFinder.class, int.class);
   private static final MethodHandle bXX = lc.d(PathNavigation.class, Path.class);
   private static final MethodHandle bXY = lc.c(PathNavigation.class, PathFinder.class);
   private static final MethodHandle bXZ = lc.e(PathNavigation.class, Level.class);
   private static final MethodHandle bYa = lc.a(Entity.class, NMSImpl.bZm, true);
   public static final MethodHandle PAPER_LIVING_ENTITY_DETECT_EQUIPMENT_UPDATES = lc.a(LivingEntity.class, NMSImpl.bZn, false);
   public static final MethodHandle PAPER_PLAYER_MOB_COUNTS = lc.c(ServerPlayer.class, NMSImpl.bZo, false);
   private static final MethodHandle bYb = lc.c(ClientboundPlayerInfoUpdatePacket.class, List.class);
   private static final MethodHandle bYc = lc.c(Player.class, GameProfile.class);
   private static final MethodHandle bYd = bYb;
   private static final MethodHandle bYe = lc.d(ServerEntity.class, VecDeltaCodec.class);
   private static final MethodHandle bYf = lc.d(Pufferfish.class, NMSImpl.bZp);
   private static final MethodHandle bYg = lc.d(Pufferfish.class, NMSImpl.bZq);
   public static final EntityDataAccessor<Integer> RABBIT_TYPE_DATAWATCHER = lc.g(Rabbit.class, EntityDataAccessor.class);
   private static final Random bYh = lp.sW();
   private static final MethodHandle bYi = lc.d(TrackedEntity.class, ServerEntity.class);
   public static final MethodHandle SERVER_ENTITY_TRACK_DELTA = lc.c(ServerEntity.class, NMSImpl.bZr);
   public static final MethodHandle SERVER_ENTITY_UPDATE_INTERVAL = lc.c(ServerEntity.class, NMSImpl.bZs);
   private static MethodHandle bQd;
   public static final MethodHandle bYj = lc.d(Entity.class, EntityDimensions.class);
   public static final MethodHandle bYk = lc.e(Entity.class, EntityDimensions.class);
   private static MethodHandle bQg;
   private static final MethodHandle bYl = lc.c(Mob.class, NMSImpl.bZg);
   private static MethodHandle bQh;
   private static final Collection<MethodHandle> bYm = lc.h(Entity.class, TrackedEntity.class);
   public static final MethodHandle WAITING_FOR_RESPAWN = lc.d(ServerGamePacketListenerImpl.class, NMSImpl.bZt);

   public NMSImpl() {
      this.tj();
   }

   @Override
   public void activate(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      Long var3 = lc.sF();
      var2.activatedTick = var3 != null ? var3 : ((ServerLevel)var2.level()).getServer().getTickCount();
   }

   @Override
   public void addEntityToWorld(org.bukkit.entity.Entity var1, SpawnReason var2, Consumer<Boolean> var3) {
      boolean var4 = bYn.equals(Bukkit.getName()) && var1 instanceof org.bukkit.entity.Player;
      Runnable var5 = () -> {
         Entity var4x = getHandle(var1);
         ServerLevel var5x = (ServerLevel)var4x.level();
         ServerPlayer var6x = var4 ? (ServerPlayer)var4x : null;
         Object var7 = var6x == null ? null : a(var5x);
         Connection var8 = var6x == null ? null : b(var6x);
         if (var7 != null && var8 != null && !a(var7, bYo, var8)) {
            a(var7, bYp, var8);
         }

         int var9 = -1;
         ChunkMap var10 = null;
         if (var1 instanceof org.bukkit.entity.Player) {
            var10 = var5x.getChunkSource().chunkMap;
            var9 = var10.serverViewDistance;
            var10.serverViewDistance = -1;
         }

         boolean var11;
         try {
            var11 = var5x.addFreshEntity(var4x, var2);
         } finally {
            if (var4) {
               removeCanvasNpcConnection(var6x);
            }

            if (var10 != null) {
               var10.serverViewDistance = var9;
            }
         }

         var3.accept(var11);
      };
      if (SpigotUtil.oF()) {
         Location var6 = var1.getLocation();
         NexusCoreAPI.in().a(var6.getWorld(), var6.getBlockX() >> 4, var6.getBlockZ() >> 4, var5);
      } else {
         var5.run();
      }
   }

   private static Connection b(ServerPlayer var0) {
      if (bXq == null) {
         return null;
      } else {
         try {
            return (Connection)bXq.invoke((ServerGamePacketListenerImpl)var0.connection);
         } catch (Throwable var2) {
            var2.printStackTrace();
            return null;
         }
      }
   }

   private static boolean a(Object var0, String var1, Connection var2) {
      if (var0 instanceof Collection var3) {
         return switch (var1) {
            case bYo -> var3.contains(var2);
            case bYp -> var3.add(var2);
            case bYq -> var3.remove(var2);
            default -> false;
         };
      } else {
         try {
            return (Boolean)var0.getClass().getMethod(var1, Object.class).invoke(var0, var2);
         } catch (Throwable var7) {
            var7.printStackTrace();
            return false;
         }
      }
   }

   private static Object a(ServerLevel var0) {
      if (bXr != null && bXs != null) {
         try {
            return (Object)bXs.invoke((Object)(Object)bXr.invoke((ServerLevel)var0));
         } catch (Throwable var2) {
            var2.printStackTrace();
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean removeCanvasNpcConnection(ServerPlayer var0) {
      if (bYn.equals(Bukkit.getName()) && var0 != null && var0.level() != null) {
         Object var1 = a(var0.level());
         Connection var2 = b(var0);
         return var1 != null && var2 != null && a(var1, bYq, var2);
      } else {
         return false;
      }
   }

   @Override
   public void addOrRemoveFromPlayerList(org.bukkit.entity.Entity var1, boolean var2) {
      if (var1 != null) {
         ServerPlayer var3 = (ServerPlayer)getHandle(var1);
         if (var3.level() != null) {
            List var4 = var3.level().players();
            boolean var5 = false;
            if (var2 && var4.contains(var3)) {
               var4.remove(var3);
               var5 = true;
            } else if (!var2 && !var4.contains(var3)) {
               var4.add(var3);
               var5 = true;
            }

            if (var5) {
               try {
                  bXt.invokeExact((ChunkMap)var3.level().getChunkSource().chunkMap, (ServerPlayer)var3, (boolean)(!var2));
               } catch (Throwable var7) {
                  var7.printStackTrace();
               }
            }
         }
      }
   }

   @Override
   public void attack(org.bukkit.entity.LivingEntity var1, org.bukkit.entity.LivingEntity var2) {
      LivingEntity var3 = b(var1);
      LivingEntity var4 = b(var2);
      if (var3 instanceof Player) {
         ((Player)var3).attack(var4);
         lh.ARM_SWING.play((org.bukkit.entity.Player)var3.getBukkitEntity());
      } else {
         boolean var5 = var3.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE);
         if (var3 instanceof Mob && var5) {
            ((Mob)var3).doHurtTarget((ServerLevel)var3.level(), var4);
         } else {
            float var6 = (float)(var5 ? var3.getAttributeValue(Attributes.ATTACK_DAMAGE) : 1.0);
            DamageSource var7 = var4.damageSources().mobAttack(var3);
            var6 = EnchantmentHelper.modifyDamage((ServerLevel)var3.level(), var3.getWeaponItem(), var4, var7, var6);
            boolean var8 = var4.hurtServer((ServerLevel)var3.level(), var4.damageSources().mobAttack(var3), var6);
            if (var8) {
               float var9 = EnchantmentHelper.modifyKnockback(
                  (ServerLevel)var3.level(), var3.getWeaponItem(), var4, var7, (float)var3.getAttributeValue(Attributes.ATTACK_KNOCKBACK)
               );
               if (var9 > 0.0F) {
                  var4.knockback(
                     var9 * 0.5F,
                     Mth.sin(var3.getYRot() * (float) (Math.PI / 180.0)),
                     -Mth.cos(var3.getYRot() * (float) (Math.PI / 180.0)),
                     var7,
                     var6,
                     false,
                     KnockbackCause.ENTITY_ATTACK
                  );
                  var3.setDeltaMovement(var3.getDeltaMovement().multiply(0.6, 1.0, 0.6));
               }

               var3.setLastHurtMob(var4);
               EnchantmentHelper.doPostAttackEffects((ServerLevel)var3.level(), var4, var7);
            }
         }
      }
   }

   @Override
   public void cancelMoveDestination(org.bukkit.entity.Entity var1) {
      nr var2 = nr.from(getHandle(var1));
      if (var2 != null) {
         MoveControl var3 = var2.getMoveControl();
         if (var3 instanceof nj) {
            ((nj)var3).moving = false;
         } else {
            try {
               bXV.invoke((MoveControl)var3, (Void)null);
            } catch (Throwable var5) {
               var5.printStackTrace();
            }
         }
      }
   }

   @Override
   public boolean canNavigateTo(org.bukkit.entity.Entity var1, Location var2, NavigatorParameters var3) {
      PathNavigation var4 = getNavigation(var1);
      return var4.createPath(BlockPos.containing(var2.getX(), var2.getY(), var2.getZ()), 1) != null;
   }

   @Override
   public Iterable<Object> createBundlePacket(List var1) {
      return var1.isEmpty() ? ImmutableList.of() : ImmutableList.of(new ClientboundBundlePacket(var1));
   }

   @Override
   public kV createPacketTracker(org.bukkit.entity.Entity var1, kW var2) {
      Entity var3 = getHandle(var1);
      Set var4 = Sets.newIdentityHashSet();
      ServerEntity var5 = new ServerEntity(
         (ServerLevel)var3.level(), var3, var3.getType().updateInterval(), var3.getType().trackDeltas(), new nw(this, var2), var4
      );
      EnumMap var6 = Maps.newEnumMap(EquipmentSlot.class);
      return new nx(this, var3, var5, var4, var2, var6);
   }

   @Override
   public GameProfile fillProfileProperties(GameProfile var1, boolean var2) {
      if (Bukkit.isPrimaryThread()) {
         throw new IllegalStateException(bYr);
      } else {
         MinecraftSessionService var3 = ((CraftServer)Bukkit.getServer()).getServer().services().sessionService();
         if (!(var3 instanceof YggdrasilMinecraftSessionService)) {
            return var3.fetchProfile(var1.id(), var2).profile();
         } else {
            URL var4 = HttpAuthenticationService.constantURL(gw.AUTH_SERVER_URL.asString() + UndashedUuid.toString(var1.id()));
            var4 = HttpAuthenticationService.concatenateURL(var4, bYs + !var2);
            MinecraftClient var5 = (MinecraftClient)bXU.invoke((MinecraftSessionService)var3);
            MinecraftProfilePropertiesResponse var6 = (MinecraftProfilePropertiesResponse)var5.get(var4, MinecraftProfilePropertiesResponse.class);
            return var6.profile();
         }
      }
   }

   @Override
   public BlockBreaker getBlockBreaker(org.bukkit.entity.Entity var1, Block var2, BlockBreaker$BlockBreakerConfiguration var3) {
      return new nH(var1, var2, var3);
   }

   public BossBar getBossBar(org.bukkit.entity.Entity var1) {
      ServerBossEvent var2 = null;

      try {
         if (var1.getType() == EntityType.WITHER) {
            var2 = ((WitherBoss)getHandle(var1)).bossEvent;
         } else if (var1.getType() == EntityType.ENDER_DRAGON) {
            EnderDragonFight var3 = ((EnderDragon)getHandle(var1)).getDragonFight();
            if (var3 != null) {
               var2 = var3.dragonEvent;
            }
         }
      } catch (Throwable var6) {
         var6.printStackTrace();
      }

      if (var2 == null) {
         return null;
      } else {
         BossBar var7 = Bukkit.createBossBar("", BarColor.BLUE, BarStyle.SEGMENTED_10);

         try {
            bXv.invoke((BossBar)var7, (ServerBossEvent)var2);
         } catch (Throwable var5) {
            var5.printStackTrace();
         }

         return var7;
      }
   }

   @Override
   public BoundingBox getBoundingBox(org.bukkit.entity.Entity var1) {
      return nv.wrap(getHandle(var1).getBoundingBox());
   }

   @Override
   public BoundingBox getCollisionBox(Object var1) {
      return nv.wrap(((CraftBlockData)var1).getState().getCollisionShape(EmptyBlockGetter.INSTANCE, BlockPos.ZERO, CollisionContext.empty()).bounds());
   }

   @Override
   public BoundingBox getCollisionBox(Block var1) {
      ServerLevel var2 = ((CraftWorld)var1.getWorld()).getHandle();
      VoxelShape var3 = h(var1).getCollisionShape(var2, ((CraftBlock)var1).getPosition());
      return var3.isEmpty() ? BoundingBox.aIu : nv.wrap(var3.bounds());
   }

   @Override
   public Map<String, Object> getComponentMap(ItemStack var1) {
      if (bPO == null) {
         Class var2 = var1.getItemMeta().getClass();

         while (!var2.getName().contains(bYt)) {
            var2 = var2.getSuperclass();
         }

         bPO = lc.c(var2, bYu);
      }

      HashMap var6 = Maps.newHashMap(lf.super.getComponentMap(var1));

      CompoundTag var3;
      try {
         var3 = (CompoundTag)bPO.invoke((ItemMeta)var1.getItemMeta());
      } catch (Throwable var5) {
         var5.printStackTrace();
         return var6;
      }

      if (var3 == null) {
         return var6;
      } else {
         var6.put(bYv, a(var3));
         return var6;
      }
   }

   @Override
   public Location getDestination(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      nr var3 = nr.from(var2);
      if (var3 == null) {
         return null;
      } else {
         MoveControl var4 = var3.getMoveControl();
         if (var4.hasWanted()) {
            return new Location(var1.getWorld(), var4.getWantedX(), var4.getWantedY(), var4.getWantedZ());
         } else if (var3.getNavigation().isDone()) {
            return null;
         } else {
            Vec3 var5 = var3.getNavigation().getPath().getNextEntityPos(var2);
            return new Location(var1.getWorld(), var5.x(), var5.y(), var5.z());
         }
      }
   }

   @Override
   public float getForwardBackwardMovement(org.bukkit.entity.Entity var1) {
      if (!var1.getType().isAlive()) {
         return Float.NaN;
      } else {
         LivingEntity var2 = b((org.bukkit.entity.LivingEntity)var1);
         return var2.zza;
      }
   }

   @Override
   public GameProfileRepository getGameProfileRepository() {
      return ((CraftServer)Bukkit.getServer()).getServer().services().profileRepository();
   }

   @Override
   public float getHeadYaw(org.bukkit.entity.Entity var1) {
      return !(var1 instanceof org.bukkit.entity.LivingEntity) ? var1.getLocation().getYaw() : b((org.bukkit.entity.LivingEntity)var1).getYHeadRot();
   }

   @Override
   public List<kU> getMetadata(org.bukkit.entity.Entity var1) {
      SynchedEntityData var2 = getHandle(var1).getEntityData();
      return var2.getNonDefaultValues()
         .stream()
         .map(var0 -> new kU(var0.id(), EntityDataSerializers.getSerializedId(var0.serializer()), var0.value()))
         .collect(Collectors.toList());
   }

   @Override
   public float getMovementSpeed(org.bukkit.entity.Entity var1) {
      if (var1 != null && var1 instanceof org.bukkit.entity.LivingEntity) {
         LivingEntity var2 = b((org.bukkit.entity.LivingEntity)var1);
         return var2 == null ? 1.0F : (float)var2.getAttributeBaseValue(Attributes.MOVEMENT_SPEED);
      } else {
         return 1.0F;
      }
   }

   @Override
   public kV getPacketTracker(org.bukkit.entity.Entity var1) {
      ServerLevel var2 = (ServerLevel)getHandle(var1).level();
      TrackedEntity var3 = (TrackedEntity)var2.getChunkSource().chunkMap.entityMap.get(var1.getEntityId());
      return var3 == null ? null : new ny(this, var3);
   }

   @Override
   public List<org.bukkit.entity.Entity> getPassengers(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      return (List<org.bukkit.entity.Entity>)(var2 != null && var2.passengers != null
         ? Lists.transform(var2.passengers, Entity::getBukkitEntity)
         : new ArrayList<>());
   }

   @Override
   public GameProfile getProfile(org.bukkit.entity.Player var1) {
      return ((Player)b(var1)).getGameProfile();
   }

   @Override
   public GameProfile getProfile(SkullMeta var1) {
      if (bQg == null) {
         bQg = lc.d(var1.getClass(), GameProfile.class);
         if (bQg == null) {
            return null;
         }
      }

      try {
         return (GameProfile)bQg.invoke((SkullMeta)var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
         return null;
      }
   }

   @Override
   public float getRidingHeightOffset(org.bukkit.entity.Entity var1, org.bukkit.entity.Entity var2) {
      Entity var3 = getHandle(var1);
      return (float)(var3.getPassengerRidingPosition(getHandle(var2)).y - var3.position().y);
   }

   @Override
   public String getSoundPath(Sound var1) {
      try {
         SoundEvent var2 = CraftSound.bukkitToMinecraft(var1);
         if (var2 == null) {
            throw new CommandException(bYw);
         } else {
            return var2.location().getPath();
         }
      } catch (Throwable var3) {
         throw new CommandException(bYw);
      }
   }

   @Override
   public org.bukkit.entity.Entity getSource(BlockCommandSender var1) {
      Entity var2 = ((CraftBlockCommandSender)var1).getWrapper().getEntity();
      return var2 != null ? var2.getBukkitEntity() : null;
   }

   @Override
   public float getStepHeight(org.bukkit.entity.Entity var1) {
      return getHandle(var1).maxUpStep();
   }

   @Override
   public ht getTargetNavigator(org.bukkit.entity.Entity var1, Iterable<Vector> var2, NavigatorParameters var3) {
      ArrayList var4 = Lists.newArrayList(Iterables.transform(var2, var0 -> new Node(var0.getBlockX(), var0.getBlockY(), var0.getBlockZ())));
      Node var5 = var4.size() > 0 ? (Node)var4.get(var4.size() - 1) : null;
      Path var6 = new Path(var4, var5 != null ? new BlockPos(var5.x, var5.y, var5.z) : null, true);
      return this.a(var1, var3, var2x -> var2x.moveTo(var6, var3.jh()));
   }

   @Override
   public ht getTargetNavigator(org.bukkit.entity.Entity var1, Location var2, NavigatorParameters var3) {
      return this.a(var1, var3, var2x -> var2x.moveTo(var2.getX(), var2.getY(), var2.getZ(), var3.jh()));
   }

   private ht a(org.bukkit.entity.Entity var1, NavigatorParameters var2, Function<PathNavigation, Boolean> var3) {
      Entity var4 = getHandle(var1);
      var4.setOnGround(true);
      PathNavigation var5 = getNavigation(var1);
      float var6 = var4 instanceof nr ? ((nr)var4).getPathfindingMalus(PathType.WATER) : ((Mob)var4).getPathfindingMalus(PathType.WATER);
      if (var2.iP() && var6 >= 0.0F) {
         if (var4 instanceof nr) {
            ((nr)var4).setPathfindingMalus(PathType.WATER, var6 + 1.0F);
         } else {
            ((Mob)var4).setPathfindingMalus(PathType.WATER, var6 + 1.0F);
         }
      }

      var5.getNodeEvaluator().setCanOpenDoors(var2.c(DoorExaminer.class));
      return new nz(this, var5, var2, var1, var6, var4, var3);
   }

   @Override
   public hx getTargetNavigator(org.bukkit.entity.Entity var1, org.bukkit.entity.Entity var2, NavigatorParameters var3) {
      PathNavigation var4 = getNavigation(var1);
      return var4 == null ? null : new nC(var1, var4, var2, var3);
   }

   @Override
   public org.bukkit.entity.Entity getVehicle(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      if (var2 == null) {
         return null;
      } else {
         Entity var3 = var2.getVehicle();
         return var3 != var2 && var3 != null ? var3.getBukkitEntity() : null;
      }
   }

   @Override
   public double getWidth(org.bukkit.entity.Entity var1) {
      return var1.getWidth();
   }

   @Override
   public float getXZMovement(org.bukkit.entity.Entity var1) {
      if (!var1.getType().isAlive()) {
         return Float.NaN;
      } else {
         LivingEntity var2 = b((org.bukkit.entity.LivingEntity)var1);
         return var2.xxa;
      }
   }

   @Override
   public float getYaw(org.bukkit.entity.Entity var1) {
      return getHandle(var1).getYRot();
   }

   @Override
   public boolean isOnGround(org.bukkit.entity.Entity var1) {
      return getHandle(var1).onGround();
   }

   @Override
   public boolean isSneaking(org.bukkit.entity.Entity var1) {
      return var1 instanceof org.bukkit.entity.Player ? ((org.bukkit.entity.Player)var1).isSneaking() : getHandle(var1).getPose() == Pose.CROUCHING;
   }

   @Override
   public boolean isSolid(Block var1) {
      BlockState var2 = h(var1);
      return var2.isSuffocating(((CraftWorld)var1.getWorld()).getHandle(), new BlockPos(var1.getX(), var1.getY(), var1.getZ()));
   }

   @Override
   public boolean isValid(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      return var2.valid && var2.isAlive();
   }

   @Override
   public void load(CommandManager var1) {
      this.a(var1, AreaEffectCloudTrait.class);
      this.a(var1, AllayTrait.class);
      this.a(var1, AxolotlTrait.class);
      this.a(var1, ArmadilloTrait.class);
      this.a(var1, BeeTrait.class);
      this.a(var1, BoatTrait.class);
      this.a(var1, BossBarTrait.class);
      this.a(var1, CamelTrait.class);
      this.a(var1, CatTrait.class);
      this.a(var1, ChickenTrait.class);
      this.a(var1, CopperGolemTrait.class);
      this.a(var1, CowTrait.class);
      this.a(var1, DisplayTrait.class);
      this.a(var1, EnderDragonTrait.class);
      this.a(var1, FoxTrait.class);
      this.a(var1, FrogTrait.class);
      this.a(var1, GoatTrait.class);
      this.a(var1, ItemDisplayTrait.class);
      this.a(var1, LlamaTrait.class);
      this.a(var1, MannequinTrait.class);
      this.a(var1, MushroomCowTrait.class);
      this.a(var1, ParrotTrait.class);
      this.a(var1, PandaTrait.class);
      this.a(var1, PhantomTrait.class);
      this.a(var1, PigTrait.class);
      this.a(var1, PiglinTrait.class);
      this.a(var1, PotionEffectsTrait.class);
      this.a(var1, PolarBearTrait.class);
      this.a(var1, PufferFishTrait.class);
      this.a(var1, SpellcasterTrait.class);
      this.a(var1, ShulkerTrait.class);
      this.a(var1, SulfurCubeTrait.class);
      this.a(var1, VexTrait.class);
      this.a(var1, SnowmanTrait.class);
      this.a(var1, TextDisplayTrait.class);
      this.a(var1, TropicalFishTrait.class);
      this.a(var1, VillagerTrait.class);
      this.a(var1, WardenTrait.class);
   }

   private void tj() {
      hc.a(EntityType.PLAYER, mY.class);
   }

   @Override
   public void look(org.bukkit.entity.Entity var1, float var2, float var3) {
      Entity var4 = getHandle(var1);
      if (var4 != null) {
         var2 = lp.o(var2);
         var4.setYRot(var2);
         this.setHeadYaw(var1, var2);
         var4.setXRot(var3);
      }
   }

   @Override
   public void look(org.bukkit.entity.Entity var1, Location var2, boolean var3, boolean var4) {
      Entity var5 = getHandle(var1);
      if (!var4 && !var3 && !bXm.contains(var5.getBukkitEntity().getType()) && (var5 instanceof Mob || var5 instanceof nr)) {
         if (var5 instanceof Mob) {
            ((Mob)var5).getLookControl().setLookAt(var2.getX(), var2.getY(), var2.getZ(), ((Mob)var5).getHeadRotSpeed(), ((Mob)var5).getMaxHeadXRot());

            while (((LivingEntity)var5).yHeadRot >= 180.0F) {
               ((LivingEntity)var5).yHeadRot -= 360.0F;
            }

            while (((LivingEntity)var5).yHeadRot < -180.0F) {
               ((LivingEntity)var5).yHeadRot += 360.0F;
            }
         } else if (var5 instanceof hz) {
            ((hz)var5).getNPC().l(RotationTrait.class).getPhysicalSession().n(var2);
         }
      } else {
         Location var6 = var1.getLocation(bXL);
         double var7 = var2.getX() - var6.getX();
         double var9 = var2.getY() - var6.getY();
         double var11 = var2.getZ() - var6.getZ();
         double var13 = Math.sqrt(var7 * var7 + var11 * var11);
         double var15 = Math.sqrt(var13 * var13 + var9 * var9);
         double var17 = var13 == 0.0 ? 0.0 : Math.toDegrees(Math.acos(var7 / var13));
         double var19 = var15 == 0.0 ? 0.0 : Math.toDegrees(Math.acos(var9 / var15)) - (var5.getBukkitEntity().getType() == EntityType.PHANTOM ? 45 : 90);
         if (var11 < 0.0) {
            var17 += Math.abs(180.0 - var17) * 2.0;
         }

         if (var5.getBukkitEntity().getType() == EntityType.ENDER_DRAGON) {
            var17 = lp.a(var5.getBukkitEntity(), var7, var11);
         } else {
            var17 -= 90.0;
         }

         if (var3) {
            this.setHeadYaw(var1, (float)var17);
         } else {
            this.look(var1, (float)var17, (float)var19);
         }
      }
   }

   @Override
   public void look(org.bukkit.entity.Entity var1, org.bukkit.entity.Entity var2) {
      Entity var3 = getHandle(var1);
      Entity var4 = getHandle(var2);
      if (!bXm.contains(var3.getBukkitEntity().getType()) && (var3 instanceof Mob || var3 instanceof nr)) {
         if (var3 instanceof Mob) {
            ((Mob)var3).getLookControl().setLookAt(var4, ((Mob)var3).getHeadRotSpeed(), ((Mob)var3).getMaxHeadXRot());

            while (((LivingEntity)var3).yHeadRot >= 180.0F) {
               ((LivingEntity)var3).yHeadRot -= 360.0F;
            }

            while (((LivingEntity)var3).yHeadRot < -180.0F) {
               ((LivingEntity)var3).yHeadRot += 360.0F;
            }
         } else if (var3 instanceof hz) {
            ((hz)var3).getNPC().l(RotationTrait.class).getPhysicalSession().l(var2);
         }
      } else if (var2 instanceof org.bukkit.entity.LivingEntity) {
         this.look(var1, ((org.bukkit.entity.LivingEntity)var2).getEyeLocation(), false, true);
      } else {
         this.look(var1, var2.getLocation(), false, true);
      }
   }

   @Override
   public void markPoseDirty(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      var2.getEntityData().markDirty(bXw);
   }

   @Override
   public void mount(org.bukkit.entity.Entity var1, org.bukkit.entity.Entity var2) {
      Entity var3 = getHandle(var2);
      if (var3 != null) {
         var3.startRiding(getHandle(var1), true, true);
      }
   }

   @Override
   public InventoryView openAnvilInventory(org.bukkit.entity.Player var1, Inventory var2, String var3) {
      ServerPlayer var4 = (ServerPlayer)b(var1);
      nF var5 = new nF(this, var4.nextContainerCounter(), var4.getInventory(), ContainerLevelAccess.create(var4.level(), new BlockPos(0, 0, 0)), var2);
      var5.setTitle(MutableComponent.create(new LiteralContents(var3 == null ? "" : var3)));
      var5.getBukkitView().setItem(0, var2.getItem(0));
      var5.getBukkitView().setItem(1, var2.getItem(1));
      var5.checkReachable = false;
      var4.connection.send(new ClientboundOpenScreenPacket(var5.containerId, var5.getType(), var5.getTitle()));
      var4.containerMenu = var5;
      var4.initMenu(var5);
      return var5.getBukkitView();
   }

   @Override
   public void playAnimation(lh var1, org.bukkit.entity.Player var2, Iterable<org.bukkit.entity.Player> var3) {
      nJ.play(var1, var2, var3);
   }

   @Override
   public Runnable playerTicker(NPC var1, org.bukkit.entity.Player var2) {
      ServerPlayer var3 = (ServerPlayer)b(var2);
      return () -> {
         if (var2.isValid()) {
            var3.doTick();
         }
      };
   }

   @Override
   public void positionInteractionText(org.bukkit.entity.Player var1, org.bukkit.entity.Entity var2, org.bukkit.entity.Entity var3, double var4) {
      var4 += this.getRidingHeightOffset(var2, var3);
      sendPacket(
         var1,
         new ClientboundBundlePacket(
            List.of(new ClientboundSetEntityDataPacket(var2.getEntityId(), List.of(new DataItem(bXR, 0.05F).value(), new DataItem(bXQ, (float)var4).value())))
         )
      );
   }

   @Override
   public void registerEntityClass(Class<?> var1, Object var2) {
      if (bXE != null) {
         net.minecraft.world.entity.EntityType var3 = (net.minecraft.world.entity.EntityType)var2;
         Class var4 = var1;

         while ((var4 = var4.getSuperclass()) != null && Entity.class.isAssignableFrom(var4)) {
            Identifier var5 = bXE.getKey(var3);
            if (var5 != null && var3 != null) {
               int var6 = bXE.getId(var3);
               bXE.put(var6, var5, var3);
               return;
            }
         }

         throw new IllegalArgumentException(bYx + var1.toString());
      }
   }

   private void a(CommandManager var1, Class<? extends Trait> var2) {
      NexusCoreAPI.iq().b(TraitInfo.x(var2));
      var1.d(var2);
   }

   @Override
   public void remove(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      if (!var2.isRemoved()) {
         var2.remove(RemovalReason.DISCARDED);
      }
   }

   @Override
   public void removeFromServerPlayerList(org.bukkit.entity.Player var1) {
      ServerPlayer var2 = (ServerPlayer)b(var1);
      ((CraftServer)Bukkit.getServer()).getHandle().players.remove(var2);
   }

   @Override
   public void removeFromWorld(org.bukkit.entity.Entity var1) {
      Preconditions.checkNotNull(var1);
      Entity var2 = getHandle(var1);
      ((ServerLevel)var2.level()).getChunkSource().removeEntity(var2);
   }

   @Override
   public void removeHookIfNecessary(FishHook var1) {
      FishingHook var2 = (FishingHook)getHandle(var1);
      Entity var3 = var2.getHookedIn();
      if (var3 != null) {
         NPC var4 = NexusCoreAPI.il().e(var3.getBukkitEntity());
         if (var4 != null && var4.nt()) {
            var2.hookedIn = null;
            var2.getBukkitEntity().remove();
         }
      }
   }

   @Override
   public void replaceTrackerEntry(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      ChunkMap var3 = ((ServerLevel)var2.level()).getChunkSource().chunkMap;
      if (SpigotUtil.oF()) {
         try {
            ServerLevel var13 = (ServerLevel)getHandle(var1).level();
            TrackedEntity var12 = c(var2);
            if (var12 == null) {
               return;
            }

            NexusEntityTracker var14 = new NexusEntityTracker(var13.getChunkSource().chunkMap, var12);
            NexusEntityTracker.a(var12, var14);

            try {
               bXG.invoke((Entity)var2, (NexusEntityTracker)var14);
            } catch (Throwable var9) {
               var9.printStackTrace();
            }
         } catch (Exception var10) {
            var10.printStackTrace();
         }
      } else {
         TrackedEntity var4 = (TrackedEntity)var3.entityMap.get(var1.getEntityId());
         if (var4 != null) {
            var4.broadcastRemoved();
            NexusEntityTracker var5 = new NexusEntityTracker(var3, var4);

            for (MethodHandle var7 : bYm) {
               try {
                  var7.invoke((Entity)var2, (NexusEntityTracker)var5);
               } catch (Throwable var11) {
                  var11.printStackTrace();
               }
            }

            var3.entityMap.put(var1.getEntityId(), var5);
         }
      }
   }

   @Override
   public void sendCameraPacket(org.bukkit.entity.Player var1, org.bukkit.entity.Entity var2) {
      sendPacket(var1, new ClientboundSetCameraPacket(getHandle(var2)));
   }

   @Override
   public void sendComponent(org.bukkit.entity.Player var1, Object var2) {
      ((ServerPlayer)b(var1)).sendSystemMessage((Component)var2);
   }

   @Override
   public void sendPositionUpdate(org.bukkit.entity.Entity var1, Iterable<org.bukkit.entity.Player> var2, boolean var3, Float var4, Float var5, Float var6) {
      List var7 = getPositionUpdate(var1, var3, var4, var5, var6);

      for (org.bukkit.entity.Player var9 : var2) {
         sendPackets(var9, var7);
      }
   }

   @Override
   public boolean sendTabListAdd(org.bukkit.entity.Player var1, org.bukkit.entity.Player var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      ServerPlayer var3 = ((CraftPlayer)var2).getHandle();
      ClientboundPlayerInfoUpdatePacket var4 = ClientboundPlayerInfoUpdatePacket.createPlayerInitializing(Arrays.asList(var3));
      boolean var5 = var3 instanceof hz ? !((hz)var3).getNPC().nx() : true;
      Entry var6 = new Entry(
         var3.getUUID(),
         var3.getGameProfile(),
         var5,
         var3.connection.latency(),
         var3.gameMode.getGameModeForPlayer(),
         (Component)(var5 ? var3.getTabListDisplayName() : Component.empty()),
         false,
         var3.listOrder,
         var3.getChatSession() == null ? null : var3.getChatSession().asData()
      );

      try {
         bYd.invoke((ClientboundPlayerInfoUpdatePacket)var4, (ArrayList)Lists.newArrayList(new Entry[]{var6}));
      } catch (Throwable var8) {
         var8.printStackTrace();
      }

      sendPacket(var1, var4);
      return true;
   }

   @Override
   public void sendTabListRemove(org.bukkit.entity.Player var1, Collection<org.bukkit.entity.Player> var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      sendPacket(var1, new ClientboundPlayerInfoRemovePacket(var2.stream().map(OfflinePlayer::getUniqueId).collect(Collectors.toList())));
   }

   @Override
   public void sendTeamPacket(org.bukkit.entity.Player var1, Team var2, int var3) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      if (bQh == null) {
         bQh = lc.c(var2.getClass(), bYy);
      }

      try {
         PlayerTeam var4 = (PlayerTeam)bQh.invoke((Team)var2);
         if (var3 == 1) {
            sendPacket(var1, ClientboundSetPlayerTeamPacket.createRemovePacket(var4));
         } else {
            sendPacket(var1, ClientboundSetPlayerTeamPacket.createAddOrModifyPacket(var4, var3 == 0));
         }
      } catch (Throwable var5) {
         var5.printStackTrace();
      }
   }

   @Override
   public void setAggressive(org.bukkit.entity.Entity var1, boolean var2) {
      Entity var3 = getHandle(var1);
      if (var3 instanceof Mob) {
         ((Mob)var3).setAggressive(var2);
      }
   }

   @Override
   public void setAllayDancing(org.bukkit.entity.Entity var1, boolean var2) {
      Allay var3 = (Allay)getHandle(var1);
      var3.setDancing(var2);
   }

   @Override
   public void setArmadilloState(org.bukkit.entity.Entity var1, jZ var2) {
      ArmadilloState var3 = ArmadilloState.IDLE;
      switch (var2) {
         case IDLE:
            var3 = ArmadilloState.IDLE;
            break;
         case ROLLING_UP:
            var3 = ArmadilloState.ROLLING;
            break;
         case ROLLING_OUT:
            var3 = ArmadilloState.UNROLLING;
            break;
         case SCARED:
            var3 = ArmadilloState.SCARED;
      }

      ((Armadillo)getHandle(var1)).switchToState(var3);
   }

   @Override
   public void setBodyYaw(org.bukkit.entity.Entity var1, float var2) {
      Entity var3 = getHandle(var1);
      if (var3 instanceof LivingEntity) {
         ((LivingEntity)var3).yBodyRotO = var2;
      }

      var3.setYBodyRot(var2);
      var3.setYRot(var2);
   }

   @Override
   public void setBoundingBox(org.bukkit.entity.Entity var1, BoundingBox var2) {
      getHandle(var1).setBoundingBox(nv.convert(var2));
   }

   @Override
   public void setCamelPose(org.bukkit.entity.Entity var1, kb var2) {
      if (var1.getType() != EntityType.CAMEL) {
         throw new IllegalStateException();
      } else {
         Camel var3 = (Camel)getHandle(var1);
         switch (var2) {
            case STANDING:
               if (!var3.isStanding()) {
                  var3.standUp();
               }

               return;
            case SITTING:
               if (!var3.isCamelSitting()) {
                  var3.sitDown();
               }

               return;
            case PANIC:
               if (!var3.isPanicking()) {
                  var3.standUpInstantly();
               }

               return;
         }
      }
   }

   @Override
   public void setCustomName(org.bukkit.entity.Entity var1, Object var2, String var3) {
      getHandle(var1).setCustomName((Component)var2);
   }

   @Override
   public void setDestination(org.bukkit.entity.Entity var1, double var2, double var4, double var6, float var8) {
      Entity var9 = getHandle(var1);
      if (var9 != null) {
         nr var10 = nr.from(var9);
         if (var10 != null) {
            var10.getMoveControl().setWantedPosition(var2, var4, var6, var8);
         }
      }
   }

   @Override
   public void setDimensions(org.bukkit.entity.Entity var1, EntityDim var2) {
      setSize(getHandle(var1), EntityDimensions.fixed(var2.width, var2.height));
   }

   @Override
   public void setEndermanAngry(Enderman var1, boolean var2) {
      if (bXy != null) {
         b(var1).getEntityData().set(bXy, var2);
      }
   }

   @Override
   public void setHeadAndBodyYaw(org.bukkit.entity.Entity var1, float var2) {
      var2 = lp.o(var2);
      this.setBodyYaw(var1, var2);
      this.setHeadYaw(var1, var2);
   }

   @Override
   public void setHeadYaw(org.bukkit.entity.Entity var1, float var2) {
      if (var1 instanceof org.bukkit.entity.LivingEntity) {
         ((LivingEntity)getHandle(var1)).setYHeadRot(lp.o(var2));
      }
   }

   @Override
   public void setLocationDirectly(org.bukkit.entity.Entity var1, Location var2) {
      if (!SpigotUtil.oF() || var2.getWorld() == var1.getWorld() && NexusCoreAPI.in().k(var2) && NexusCoreAPI.in().i(var1)) {
         getHandle(var1).snapTo(var2.getX(), var2.getY(), var2.getZ(), var2.getYaw(), var2.getPitch());
      } else {
         SpigotUtil.a(var1, var2);
      }
   }

   @Override
   public void setLyingDown(org.bukkit.entity.Entity var1, boolean var2) {
      ((Cat)getHandle(var1)).setLying(var2);
   }

   @Override
   public void setMannequinDescription(org.bukkit.entity.Entity var1, Object var2) {
      ((Mannequin)getHandle(var1)).setDescription((Component)var2);
   }

   @Override
   public void setNavigationTarget(org.bukkit.entity.Entity var1, org.bukkit.entity.Entity var2, float var3) {
      getNavigation(var1).moveTo(getHandle(var2), var3);
   }

   @Override
   public void setNavigationType(org.bukkit.entity.Entity var1, ld var2) {
      if (getHandle(var1) instanceof Mob var4) {
         switch (var2) {
            case GROUND:
               try {
                  bXD.invoke((Mob)var4, (GroundPathNavigation)(new GroundPathNavigation(var4, var4.level())));
               } catch (Throwable var7) {
                  var7.printStackTrace();
               }
               break;
            case WALL_CLIMB:
               try {
                  bXD.invoke((Mob)var4, (WallClimberNavigation)(new WallClimberNavigation(var4, var4.level())));
               } catch (Throwable var6) {
                  var6.printStackTrace();
               }
               break;
            default:
               throw new UnsupportedOperationException();
         }
      }
   }

   @Override
   public void setNoGravity(org.bukkit.entity.Entity var1, boolean var2) {
      Entity var3 = getHandle(var1);
      var3.setNoGravity(var2);
      if (var3 instanceof Mob && var1 instanceof hz) {
         Mob var4 = (Mob)var3;
         NPC var5 = ((hz)var1).getNPC();
         if (var4.getMoveControl() instanceof FlyingMoveControl && !var5.mU().has(bYz)) {
            try {
               if (var2) {
                  boolean var6 = (boolean)bXJ.invoke((MoveControl)var4.getMoveControl());
                  bXK.invoke((MoveControl)var4.getMoveControl(), (boolean)true);
                  var5.mU().a(bYz, var6);
               } else if (var5.mU().has(bYz)) {
                  bXK.invoke((MoveControl)var4.getMoveControl(), (Object)var5.mU().l1(bYz));
                  var5.mU().n0(bYz);
               }
            } catch (Throwable var7) {
               var7.printStackTrace();
            }
         }
      }
   }

   @Override
   public void setOpWithoutSaving(org.bukkit.entity.Player var1, boolean var2) {
      if (var1.isOp() != var2) {
         ServerPlayer var3 = ((CraftPlayer)var1).getHandle();
         NameAndId var4 = new NameAndId(((CraftPlayer)var1).getProfile());
         DedicatedPlayerList var5 = ((CraftServer)var1.getServer()).getHandle();
         DedicatedServer var6 = var5.getServer();
         ServerOpList var7 = var5.getOps();
         if (var2) {
            var7.add(new ServerOpListEntry(var4, var6.getProfilePermissions(var4), var7.canBypassPlayerLimit(var4)));
         } else {
            var7.remove(var4);
         }

         var5.sendPlayerPermissionLevel(var3);
      }
   }

   @Override
   public void setPandaSitting(org.bukkit.entity.Entity var1, boolean var2) {
      ((Panda)getHandle(var1)).sit(var2);
   }

   @Override
   public void setPeekShulker(org.bukkit.entity.Entity var1, int var2) {
      ((Shulker)getHandle(var1)).setRawPeekAmount(var2);
   }

   @Override
   public void setPiglinDancing(org.bukkit.entity.Entity var1, boolean var2) {
      if (getHandle(var1) instanceof Piglin) {
         ((Piglin)getHandle(var1)).setDancing(var2);
      }
   }

   @Override
   public void setPitch(org.bukkit.entity.Entity var1, float var2) {
      getHandle(var1).setXRot(var2);
   }

   @Override
   public void setPolarBearRearing(org.bukkit.entity.Entity var1, boolean var2) {
      ((PolarBear)getHandle(var1)).setStanding(var2);
   }

   @Override
   public void setPose(org.bukkit.entity.Entity var1, iD var2) {
      Entity var3 = getHandle(var1);
      Pose var4 = Pose.valueOf(var2.name());
      if (var3 instanceof ServerPlayer var5) {
         boolean var6 = var4 == Pose.FALL_FLYING;
         if (var6 != var5.isFallFlying()) {
            if (var6) {
               var5.startFallFlying();
            } else {
               var5.stopFallFlying();
            }
         }

         boolean var7 = var4 == Pose.SPIN_ATTACK;
         if (var7 != var5.isAutoSpinAttack()) {
            var5.setLivingEntityFlag(4, var7);
         }
      }

      if (var3.getPose() != var4) {
         var3.setPose(var4);
         var3.getEntityData().markDirty(bXw);
      }
   }

   @Override
   public void sendTeamPacket(org.bukkit.entity.Player var1, String var2, Collection<String> var3, ChatColor var4, boolean var5, boolean var6, int var7) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Scoreboard var8 = new Scoreboard();
      PlayerTeam var9 = new PlayerTeam(var8, var2);
      var9.getPlayers().addAll(var3);
      var9.setColor(var4 == null ? Optional.empty() : Optional.of(TeamColor.valueOf(var4.name())));
      var9.setNameTagVisibility(var5 ? Visibility.ALWAYS : Visibility.NEVER);
      var9.setCollisionRule(var6 ? CollisionRule.ALWAYS : CollisionRule.NEVER);
      sendPacket(
         var1, var7 == 1 ? ClientboundSetPlayerTeamPacket.createRemovePacket(var9) : ClientboundSetPlayerTeamPacket.createAddOrModifyPacket(var9, var7 == 0)
      );
   }

   @Override
   public void sendEntityPose(org.bukkit.entity.Entity var1, iD var2, org.bukkit.entity.Player var3) {
      Entity var4 = getHandle(var1);
      Pose var5 = Pose.valueOf(var2.name());
      List var6 = var4.getEntityData().getNonDefaultValues();
      ArrayList var8 = var6 == null ? new ArrayList() : new ArrayList(var6);
      var8.removeIf(var0 -> var0.id() == bXw.id());
      var8.add(new DataItem(bXw, var5).value());
      if (var4 instanceof LivingEntity) {
         var8.removeIf(var0 -> var0.id() == LivingEntity.DATA_HEALTH_ID.id());
         float var7 = var5 == Pose.DYING ? 0.0F : Math.max(1.0F, ((LivingEntity)var4).getHealth());
         var8.add(new DataItem(LivingEntity.DATA_HEALTH_ID, var7).value());
      }

      sendPacket(var3, new ClientboundSetEntityDataPacket(var4.getId(), var8));
   }

   @Override
   public void sendSittingPacket(org.bukkit.entity.Entity var1, Location var2, org.bukkit.entity.Player var3, boolean var4) {
      TextDisplay var5 = bXM.get(var1.getUniqueId());
      if (!var4) {
         if (var5 != null) {
            sendPacket(var3, new ClientboundRemoveEntitiesPacket(new int[]{var5.getId()}));
         }
      } else {
         ServerLevel var6 = ((CraftWorld)var2.getWorld()).getHandle();
         if (var5 == null || var5.level() != var6) {
            var5 = new TextDisplay(EntityTypes.TEXT_DISPLAY, var6);
            bXM.put(var1.getUniqueId(), var5);
         }

         var5.setPos(var2.getX(), var2.getY(), var2.getZ());
         var5.passengers = ImmutableList.of(getHandle(var1));
         sendPacket(
            var3,
            new ClientboundAddEntityPacket(var5.getId(), var5.getUUID(), var2.getX(), var2.getY(), var2.getZ(), 0.0F, 0.0F, var5.getType(), 0, Vec3.ZERO, 0.0)
         );
         sendPacket(var3, new ClientboundSetPassengersPacket(var5));
      }
   }

   @Override
   public void destroySittingVehicle(org.bukkit.entity.Entity var1) {
      bXM.remove(var1.getUniqueId());
   }

   @Override
   public void sendVirtualTextDisplay(org.bukkit.entity.Entity var1, org.bukkit.entity.Player var2, UUID var3, le var4) {
      ServerLevel var5 = ((CraftWorld)var1.getWorld()).getHandle();
      TextDisplay var6 = bXN.get(var3);
      if (var6 == null || var6.level() != var5) {
         var6 = new TextDisplay(EntityTypes.TEXT_DISPLAY, var5);
         bXN.put(var3, var6);
      }

      Location var7 = var1.getLocation();
      var6.setPos(var7.getX(), var7.getY(), var7.getZ());
      a(var6, var4);
      sendPacket(var2, new ClientboundAddEntityPacket(var6.getId(), var3, var7.getX(), var7.getY(), var7.getZ(), 0.0F, 0.0F, var6.getType(), 0, Vec3.ZERO, 0.0));
      a(var2, var6);
      Entity var8 = getHandle(var1);
      TextDisplay var9 = new TextDisplay(EntityTypes.TEXT_DISPLAY, var5);
      var9.setId(var8.getId());
      var9.passengers = ImmutableList.builder().addAll(var8.getPassengers()).add(var6).build();
      sendPacket(var2, new ClientboundSetPassengersPacket(var9));
   }

   @Override
   public void updateVirtualTextDisplay(org.bukkit.entity.Player var1, UUID var2, le var3) {
      TextDisplay var4 = bXN.get(var2);
      if (var4 != null) {
         a(var4, var3);
         a(var1, var4);
      }
   }

   @Override
   public void destroyVirtualTextDisplay(org.bukkit.entity.Entity var1, org.bukkit.entity.Player var2, UUID var3) {
      TextDisplay var4 = bXN.get(var3);
      if (var4 != null) {
         sendPacket(var2, new ClientboundRemoveEntitiesPacket(new int[]{var4.getId()}));
      }

      if (var1 != null && var1.isValid()) {
         sendPacket(var2, new ClientboundSetPassengersPacket(getHandle(var1)));
      }
   }

   @Override
   public void forgetVirtualTextDisplay(UUID var1) {
      bXN.remove(var1);
   }

   private static void a(TextDisplay var0, le var1) {
      var0.setText(CraftChatMessage.fromStringOrEmpty(var1.sH()));
      var0.setBillboardConstraints(BillboardConstraints.valueOf(var1.sI()));
      var0.setViewRange(var1.sL());
      var0.setTextOpacity(var1.sN());
      byte var2 = 0;
      if (var1.sJ()) {
         var2 = (byte)(var2 | 1);
      }

      if (var1.sK()) {
         var2 = (byte)(var2 | 2);
      }

      if (var1.sP()) {
         var2 = (byte)(var2 | 4);
      }

      var0.setFlags(var2);
      var0.getEntityData().set(TextDisplay.DATA_LINE_WIDTH_ID, var1.sM());
      var0.getEntityData().set(TextDisplay.DATA_BACKGROUND_COLOR_ID, var1.sO());
      var0.setTransformation(
         new Transformation(new Vector3f(0.0F, var1.sR(), 0.0F), new Quaternionf(), new Vector3f(var1.sQ(), var1.sQ(), var1.sQ()), new Quaternionf())
      );
   }

   private static void a(org.bukkit.entity.Player var0, TextDisplay var1) {
      List var2 = var1.getEntityData().getNonDefaultValues();
      sendPacket(var0, new ClientboundSetEntityDataPacket(var1.getId(), var2 == null ? List.of() : var2));
   }

   @Override
   public void refreshEntityForPlayer(org.bukkit.entity.Entity var1, org.bukkit.entity.Player var2) {
      Entity var3 = getHandle(var1);
      TrackedEntity var4 = SpigotUtil.oF() ? c(var3) : (TrackedEntity)((ServerLevel)var3.level()).getChunkSource().chunkMap.entityMap.get(var3.getId());
      if (var4 != null) {
         try {
            ServerPlayer var5 = (ServerPlayer)b(var2);
            var4.removePlayer(var5);
            NexusCoreAPI.in()
               .a(
                  var1,
                  () -> {
                     if (var1.isValid() && var2.isOnline()) {
                        Entity var2x = getHandle(var1);
                        TrackedEntity var3x = SpigotUtil.oF()
                           ? c(var2x)
                           : (TrackedEntity)((ServerLevel)var2x.level()).getChunkSource().chunkMap.entityMap.get(var2x.getId());
                        if (var3x != null) {
                           var3x.updatePlayer((ServerPlayer)b(var2));
                        }
                     }
                  },
                  1L
               );
         } catch (Throwable var6) {
            var6.printStackTrace();
         }
      }
   }

   @Override
   public void setProfile(SkullMeta var1, GameProfile var2) {
      if (bQd == null) {
         bQd = lc.a(var1.getClass(), bYA, true, GameProfile.class);
         if (bQd == null) {
            return;
         }
      }

      try {
         bQd.invokeExact((SkullMeta)var1, (GameProfile)var2);
      } catch (Throwable var4) {
         var4.printStackTrace();
      }
   }

   @Override
   public void setShouldJump(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      if (var2 != null) {
         nr var3 = nr.from(var2);
         if (var3 != null) {
            var3.getJumpControl().jump();
         }

         if (var2 instanceof LivingEntity) {
            ((LivingEntity)var2).setJumping(true);
         }
      }
   }

   @Override
   public void setSitting(Ocelot var1, boolean var2) {
      this.setSneaking(var1, var2);
   }

   @Override
   public void setSitting(Tameable var1, boolean var2) {
      ((TamableAnimal)b(var1)).setInSittingPose(var2);
   }

   @Override
   public void setSneaking(org.bukkit.entity.Entity var1, boolean var2) {
      if (var1 instanceof org.bukkit.entity.Player) {
         ((org.bukkit.entity.Player)var1).setSneaking(var2);
      }

      Pose var3 = var2 ? Pose.CROUCHING : Pose.STANDING;
      getHandle(var1).setPose(var3);
   }

   @Override
   public void setSnifferState(org.bukkit.entity.Entity var1, kd var2) {
      Sniffer var3 = (Sniffer)getHandle(var1);
      var3.transitionTo(State.valueOf(var2.name()));
   }

   @Override
   public void setStepHeight(org.bukkit.entity.Entity var1, float var2) {
      Entity var3 = getHandle(var1);
      if (var3 instanceof LivingEntity) {
         ((LivingEntity)var3).getAttribute(Attributes.STEP_HEIGHT).setBaseValue(var2);
      }
   }

   @Override
   public void setTextDisplayComponent(org.bukkit.entity.Entity var1, Object var2) {
      TextDisplay var3 = (TextDisplay)getHandle(var1);
      var3.setText((Component)var2);
   }

   @Override
   public void setVerticalMovement(org.bukkit.entity.Entity var1, double var2) {
      if (var1.getType().isAlive()) {
         LivingEntity var4 = b((org.bukkit.entity.LivingEntity)var1);
         var4.xxa = (float)var2;
      }
   }

   @Override
   public void setWardenPose(org.bukkit.entity.Entity var1, Object var2) {
      Warden var3 = (Warden)getHandle(var1);
      if (var2 == org.bukkit.entity.Pose.DIGGING) {
         if (var3.hasPose(Pose.DIGGING)) {
            return;
         }

         var3.setPose(Pose.DIGGING);
         var3.playSound(SoundEvents.WARDEN_DIG, 5.0F, 1.0F);
      } else if (var2 == org.bukkit.entity.Pose.EMERGING) {
         if (var3.hasPose(Pose.EMERGING)) {
            return;
         }

         var3.setPose(Pose.EMERGING);
         var3.playSound(SoundEvents.WARDEN_EMERGE, 5.0F, 1.0F);
         NexusCoreAPI.in().a(var1, () -> {
            if (var3.hasPose(Pose.EMERGING)) {
               var3.setPose(Pose.STANDING);
            }
         }, 134L);
      } else if (var2 == org.bukkit.entity.Pose.ROARING) {
         if (var3.hasPose(Pose.ROARING)) {
            return;
         }

         var3.setPose(Pose.ROARING);
         var3.playSound(SoundEvents.WARDEN_ROAR, 3.0F, 1.0F);
         NexusCoreAPI.in().a(var1, () -> {
            if (var3.hasPose(Pose.ROARING)) {
               var3.setPose(Pose.STANDING);
            }
         }, 84L);
      } else {
         var3.setPose(Pose.STANDING);
      }
   }

   @Override
   public boolean shouldJump(org.bukkit.entity.Entity var1) {
      if (bXS != null && var1 instanceof org.bukkit.entity.LivingEntity) {
         try {
            return (boolean)bXS.invoke((Entity)getHandle(var1));
         } catch (Throwable var3) {
            var3.printStackTrace();
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public void shutdown() {
      if (bXE != null) {
         try {
            bPA.invoke((Void)null, (MappedRegistry)bXE.get());
         } catch (Throwable var2) {
         }
      }
   }

   @Override
   public void sleep(org.bukkit.entity.Player var1, boolean var2) {
      b(var1).setPose(var2 ? Pose.SLEEPING : Pose.STANDING);
   }

   @Override
   public void trySwim(org.bukkit.entity.Entity var1) {
      this.trySwim(var1, 0.04F);
   }

   @Override
   public void trySwim(org.bukkit.entity.Entity var1, float var2) {
      Entity var3 = getHandle(var1);
      if (var3 != null) {
         if (bYh.nextFloat() <= 0.85F && var3.isInWater()) {
            var3.setDeltaMovement(var3.getDeltaMovement().x, var3.getDeltaMovement().y + var2, var3.getDeltaMovement().z);
         }
      }
   }

   @Override
   public void updateInventoryTitle(org.bukkit.entity.Player var1, SpigotUtil$InventoryViewAPI var2, String var3) {
      ServerPlayer var4 = (ServerPlayer)b(var1);
      MenuType var5 = null;
      switch (var2.oH().getType()) {
         case ANVIL:
            var5 = MenuType.ANVIL;
            break;
         case BARREL:
            var5 = MenuType.GENERIC_9x3;
            break;
         case BEACON:
            var5 = MenuType.BEACON;
            break;
         case BLAST_FURNACE:
            var5 = MenuType.BLAST_FURNACE;
            break;
         case BREWING:
            var5 = MenuType.BREWING_STAND;
            break;
         case CARTOGRAPHY:
            var5 = MenuType.CARTOGRAPHY_TABLE;
            break;
         case CHEST:
            int var6 = var2.oH().getSize();
            if (var6 > 45) {
               var5 = MenuType.GENERIC_9x6;
            } else if (var6 > 36) {
               var5 = MenuType.GENERIC_9x5;
            } else if (var6 > 27) {
               var5 = MenuType.GENERIC_9x4;
            } else if (var6 > 18) {
               var5 = MenuType.GENERIC_9x3;
            } else if (var6 > 9) {
               var5 = MenuType.GENERIC_9x2;
            } else {
               var5 = MenuType.GENERIC_9x1;
            }
            break;
         case PLAYER:
         case CRAFTING:
         case CREATIVE:
            return;
         case DISPENSER:
         case DROPPER:
            var5 = MenuType.GENERIC_3x3;
            break;
         case ENCHANTING:
            var5 = MenuType.ENCHANTMENT;
            break;
         case ENDER_CHEST:
            var5 = MenuType.GENERIC_9x3;
            break;
         case FURNACE:
            var5 = MenuType.FURNACE;
            break;
         case GRINDSTONE:
            var5 = MenuType.GRINDSTONE;
            break;
         case HOPPER:
            var5 = MenuType.HOPPER;
            break;
         case LECTERN:
            var5 = MenuType.LECTERN;
            break;
         case LOOM:
            var5 = MenuType.LOOM;
            break;
         case MERCHANT:
            var5 = MenuType.MERCHANT;
            break;
         case SHULKER_BOX:
            var5 = MenuType.SHULKER_BOX;
            break;
         case SMITHING:
            var5 = MenuType.SMITHING;
            break;
         case SMITHING_NEW:
            var5 = MenuType.SMITHING;
            break;
         case SMOKER:
            var5 = MenuType.SMOKER;
            break;
         case STONECUTTER:
            var5 = MenuType.STONECUTTER;
            break;
         case WORKBENCH:
            var5 = MenuType.CRAFTING;
            break;
         case CHISELED_BOOKSHELF:
         case CRAFTER:
         case JUKEBOX:
         case COMPOSTER:
            throw new IllegalStateException(bYB);
      }

      var4.connection.send(new ClientboundOpenScreenPacket(var4.containerMenu.containerId, var5, MutableComponent.create(new LiteralContents(var3))));
      var1.updateInventory();
   }

   @Override
   public void updateNavigationWorld(org.bukkit.entity.Entity var1, World var2) {
      if (bXZ != null) {
         Entity var3 = getHandle(var1);
         if (var3 != null && var3 instanceof Mob var4) {
            ServerLevel var5 = ((CraftWorld)var2).getHandle();

            try {
               bXZ.invoke((PathNavigation)var4.getNavigation(), (ServerLevel)var5);
            } catch (Exception var7) {
               Messaging.a(bYC, var7.getMessage());
            } catch (Throwable var8) {
               var8.printStackTrace();
            }
         }
      }
   }

   @Override
   public void updatePathfindingRange(NPC var1, float var2) {
      if (var1.nv() && var1.jw().getType().isAlive()) {
         LivingEntity var3 = b((org.bukkit.entity.LivingEntity)var1.jw());
         if (var3 instanceof nr) {
            ((nr)var3).updatePathfindingRange(var2);
         } else if (bXY != null) {
            PathNavigation var4 = ((Mob)var3).getNavigation();
            AttributeInstance var5 = var3.getAttribute(Attributes.FOLLOW_RANGE);
            var5.setBaseValue(var2);
            int var6 = Mth.floor(var3.getAttributeBaseValue(Attributes.FOLLOW_RANGE) * 16.0);

            try {
               bXY.invoke((PathNavigation)var4, (Object)(Object)bXW.invoke((PathNavigation)var4, (int)var6));
            } catch (Throwable var8) {
               var8.printStackTrace();
            }
         }
      }
   }

   public static void callNPCMoveEvent(NPC var0, Entity var1) {
      if (NPCMoveEvent.getHandlerList().getRegisteredListeners().length != 0) {
         if (var1.xo != var1.getX() || var1.yo != var1.getY() || var1.zo != var1.getZ() || var1.yRotO != var1.getYRot() || var1.xRotO != var1.getXRot()) {
            Location var2 = new Location(var1.level().getWorld(), var1.xo, var1.yo, var1.zo, var1.yRotO, var1.xRotO);
            Location var3 = new Location(var1.level().getWorld(), var1.getX(), var1.getY(), var1.getZ(), var1.getYRot(), var1.getXRot());
            NPCMoveEvent var4 = new NPCMoveEvent(var0, var2, var3.clone());
            Bukkit.getPluginManager().callEvent(var4);
            if (var4.isCancelled()) {
               Location var5 = var4.lt();
               var1.absSnapTo(var5.getX(), var5.getY(), var5.getZ(), var5.getYaw(), var5.getPitch());
            } else if (!var3.equals(var4.lu())) {
               var1.absSnapTo(var4.lu().getX(), var4.lu().getY(), var4.lu().getZ(), var4.lu().getYaw(), var4.lu().getPitch());
            }
         }
      }
   }

   public static void checkAndUpdateHeight(LivingEntity var0, EntityDataAccessor<?> var1, Consumer<EntityDataAccessor<?>> var2) {
      EntityDimensions var3;
      try {
         var3 = (EntityDimensions)bYj.invoke((LivingEntity)var0);
      } catch (Throwable var6) {
         var6.printStackTrace();
         return;
      }

      float var4 = var3.width();
      float var5 = var3.height();
      var2.accept(var1);
      if (var4 != var3.width() || var3.height() != var5) {
         var0.setPos(var0.getX() - 0.01, var0.getY(), var0.getZ() - 0.01);
         var0.setPos(var0.getX() + 0.01, var0.getY(), var0.getZ() + 0.01);
      }
   }

   public static void clearFluidTracker(NPC var0, Entity var1) {
      Map var2;
      try {
         var2 = (Map)bXC.invoke((Object)(Object)bXB.invoke((Entity)var1));
      } catch (Throwable var4) {
         var4.printStackTrace();
         return;
      }

      var0.mU().a(bYD, ImmutableMap.copyOf(var2));
      var2.clear();
   }

   public static void clearGoals(NPC var0, Mob var1) {
      GoalSelector[] var2;
      try {
         var2 = new GoalSelector[]{(GoalSelector)bXP.invoke((Mob)var1), (GoalSelector)bYl.invoke((Mob)var1)};
      } catch (Throwable var9) {
         var9.printStackTrace();
         return;
      }

      int var3 = 0;

      for (GoalSelector var7 : var2) {
         try {
            Set var8 = var7.getAvailableGoals();
            if (var8.isEmpty()) {
               continue;
            }

            var0.mU().a(bYE + var3, Lists.newArrayList(var8));
            var8.clear();
         } catch (Exception var10) {
            Messaging.a(bYF, var10.getLocalizedMessage());
         } catch (Throwable var11) {
            Messaging.a(bYF, var11.getLocalizedMessage());
         }

         var3++;
      }
   }

   private static Object a(Tag var0) {
      switch (var0.getId()) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
            return ((NumericTag)var0).box();
         case 7:
            return ((ByteArrayTag)var0).getAsByteArray();
         case 8:
            return ((StringTag)var0).asString().get();
         case 9:
            ListTag var6 = (ListTag)var0;
            ArrayList var7 = Lists.newArrayList(new Object[]{var6.size()});

            for (int var5 = 0; var5 < var6.size(); var5++) {
               var7.add(a(var6.get(var5)));
            }

            return var7;
         case 10:
            CompoundTag var1 = (CompoundTag)var0;
            HashMap var2 = Maps.newHashMapWithExpectedSize(var1.size());

            for (String var4 : var1.keySet()) {
               var2.put(var4, a(var1.get(var4)));
            }

            return var2;
         case 11:
            return ((IntArrayTag)var0).getAsIntArray();
         case 12:
            return ((LongArrayTag)var0).getAsLongArray();
         default:
            throw new IllegalArgumentException();
      }
   }

   public static Map<?, ?> getBehaviorMap(LivingEntity var0) {
      try {
         return (Map)bXl.invoke((Brain)var0.getBrain());
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   private static BlockState h(Block var0) {
      try {
         return (BlockState)bXO.invoke((Block)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static Entity getHandle(org.bukkit.entity.Entity var0) {
      return !(var0 instanceof CraftEntity) ? null : ((CraftEntity)var0).getHandle();
   }

   public static LivingEntity b(org.bukkit.entity.LivingEntity var0) {
      return (LivingEntity)getHandle(var0);
   }

   private static LivingEntity b(Tameable var0) {
      return (LivingEntity)getHandle(var0);
   }

   public static PathNavigation getNavigation(org.bukkit.entity.Entity var0) {
      Entity var1 = getHandle(var0);
      return var1 instanceof Mob ? ((Mob)var1).getNavigation() : (var1 instanceof nr ? ((nr)var1).getNavigation() : null);
   }

   public static Path a(PathNavigation var0) {
      try {
         return var0 instanceof nk ? ((nk)var0).getPathEntity() : (Path)bXX.invoke((PathNavigation)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static List<Packet<?>> getPositionUpdate(org.bukkit.entity.Entity var0, boolean var1, Float var2, Float var3, Float var4) {
      Entity var5 = getHandle(var0);
      if (var2 == null) {
         var2 = var5.getYRot();
      }

      if (var3 == null) {
         var3 = var5.getXRot();
      }

      ArrayList var6 = new ArrayList();
      if (var1) {
         Object var7 = null;
         if (SpigotUtil.oF()) {
            var7 = c(var5);
         } else {
            var7 = (TrackedEntity)((ServerLevel)var5.level()).getChunkSource().chunkMap.entityMap.get(var5.getId());
         }

         if (var7 == null) {
            Messaging.d(bYG, var0);
            return Collections.emptyList();
         }

         Object var8 = null;

         try {
            ServerEntity var9 = (ServerEntity)bYi.invoke((TrackedEntity)var7);
            if (var9 == null) {
               Messaging.d(bYH, var0);
               return Collections.emptyList();
            }

            var8 = (VecDeltaCodec)bYe.invoke((ServerEntity)var9);
         } catch (Throwable var10) {
            var10.printStackTrace();
            return Collections.emptyList();
         }

         Vec3 var13 = var5.trackingPosition();
         var6.add(
            new PosRot(
               var5.getId(),
               (short)var8.encodeX(var13),
               (short)var8.encodeY(var13),
               (short)var8.encodeZ(var13),
               (byte)(var2 * 256.0F / 360.0F),
               (byte)(var3 * 256.0F / 360.0F),
               var5.onGround
            )
         );
      } else {
         var6.add(new Rot(var5.getId(), (byte)(var2 * 256.0F / 360.0F), (byte)(var3 * 256.0F / 360.0F), var5.onGround));
      }

      if (var4 != null) {
         var6.add(new ClientboundRotateHeadPacket(var5, (byte)(var4 * 256.0F / 360.0F)));
      }

      return var6;
   }

   public static EntityDimensions getSize(Entity var0) {
      try {
         return (EntityDimensions)bYj.invoke((Entity)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static SoundEvent getSoundEffect(NPC var0, SoundEvent var1, NPC$Metadata var2) {
      if (var0 == null) {
         return var1;
      } else {
         String var3 = var0.mU().a(var2);
         if (var3 == null) {
            return var1;
         } else {
            Identifier var4 = Identifier.tryParse(var3);
            if (var4 == null) {
               return var1;
            } else {
               Reference var5 = (Reference)BuiltInRegistries.SOUND_EVENT.get(var4).orElse(null);
               if (var5 != null) {
                  return (SoundEvent)var5.value();
               } else {
                  return var3.contains(bYI) ? SoundEvent.createVariableRangeEvent(var4) : var1;
               }
            }
         }
      }
   }

   private static TrackedEntity c(Entity var0) {
      try {
         return (TrackedEntity)bXF.invoke((Entity)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static boolean isLeashed(NPC var0, Supplier<Boolean> var1, Mob var2) {
      return lc.a(var0, var1, () -> var2.dropLeash());
   }

   public static void markClientLoaded(ServerGamePacketListenerImpl var0) {
      try {
         WAITING_FOR_RESPAWN.invoke((ServerGamePacketListenerImpl)var0, (boolean)false);
         bXu.invoke((ServerGamePacketListenerImpl)var0, (int)0);
      } catch (Throwable var2) {
         var2.printStackTrace();
      }
   }

   public static void minecartItemLogic(AbstractMinecart var0) {
      NPC var1 = ((hz)var0).getNPC();
      if (var1 != null) {
         int var2 = var1.mU().a(NPC$Metadata.MINECART_OFFSET, 0);
         if (var1.mU().b(NPC$Metadata.ITEM_ID)) {
            Material var3 = var1.mZ().get().getType();
            var0.setCustomDisplayBlockState(
               Optional.of(
                  ((net.minecraft.world.level.block.Block)BuiltInRegistries.BLOCK.getValue(Identifier.parse(var3.getKey().toString()))).defaultBlockState()
               )
            );
         } else {
            var0.setCustomDisplayBlockState(Optional.empty());
         }

         var0.setDisplayOffset(var2);
      }
   }

   public static boolean moveFish(NPC var0, Mob var1, Vec3 var2) {
      if (var0 == null || var0.ny()) {
         return false;
      } else if (var1.isInWater() && !var0.jn().isNavigating()) {
         var1.moveRelative(!(var1 instanceof Dolphin) && !(var1 instanceof Axolotl) ? (var1 instanceof Turtle ? 0.1F : 0.01F) : var1.getSpeed(), var2);
         var1.move(MoverType.SELF, var1.getDeltaMovement());
         var1.setDeltaMovement(var1.getDeltaMovement().scale(0.9));
         return true;
      } else {
         return false;
      }
   }

   public static void moveLogic(LivingEntity var0, Vec3 var1) {
      if (var0.isEffectiveAi() || var0.canSimulateMovement()) {
         double var2 = 0.08;
         boolean var4 = var0.getDeltaMovement().y <= 0.0;
         double var5 = var0.getY();
         if (var4 && var0.hasEffect(MobEffects.SLOW_FALLING)) {
            var2 = 0.01;
            var0.fallDistance = 0.0;
         }

         FluidState var7 = var0.level().getFluidState(var0.blockPosition());
         if (!var0.canStandOnFluid(var7)) {
            if (var0.isInWater()) {
               float var8 = var0.isSprinting() ? 0.9F : 0.8F;
               float var9 = 0.02F;
               float var10 = (float)var0.getAttributeValue(Attributes.WATER_MOVEMENT_EFFICIENCY);
               if (!var0.onGround()) {
                  var10 *= 0.5F;
               }

               if (var10 > 0.0F) {
                  var8 += (0.546F - var8) * var10;
                  var9 += (var0.getSpeed() - var9) * var10;
               }

               if (var0.hasEffect(MobEffects.DOLPHINS_GRACE)) {
                  var8 = 0.96F;
               }

               var0.moveRelative(var9, var1);
               var0.move(MoverType.SELF, var0.getDeltaMovement());
               Vec3 var11 = var0.getDeltaMovement();
               if (var0.horizontalCollision && var0.onClimbable()) {
                  var11 = new Vec3(var11.x, 0.2, var11.z);
               }

               var11 = var11.multiply(var8, 0.8, var8);
               var0.setDeltaMovement(var0.getFluidFallingAdjustedMovement(var2, var4, var11));
               Vec3 var12 = var0.getDeltaMovement();
               if (var0.horizontalCollision && var0.isFree(var12.x, var12.y + 0.6 - var0.getY() + var5, var12.z)) {
                  var0.setDeltaMovement(var12.x, 0.3, var12.z);
               }

               boolean var13 = var0.is(EntityTypeTags.CAN_FLOAT_WHILE_RIDDEN);
               if (var13 && var0.isVehicle() && var0.getFluidHeight(FluidTags.WATER) > var0.getFluidJumpThreshold()) {
                  var0.setDeltaMovement(var0.getDeltaMovement().add(0.0, 0.04, 0.0));
               }
            } else {
               var0.moveRelative(0.02F, var1);
               var0.move(MoverType.SELF, var0.getDeltaMovement());
               if (var0.getFluidHeight(FluidTags.LAVA) <= var0.getFluidJumpThreshold()) {
                  var0.setDeltaMovement(var0.getDeltaMovement().multiply(0.5, 0.8, 0.5));
                  Vec3 var28 = var0.getFluidFallingAdjustedMovement(var2, var4, var0.getDeltaMovement());
                  var0.setDeltaMovement(var28);
               } else {
                  var0.setDeltaMovement(var0.getDeltaMovement().scale(0.5));
               }

               if (var2 != 0.0) {
                  var0.setDeltaMovement(var0.getDeltaMovement().add(0.0, -var2 / 4.0, 0.0));
               }

               boolean var29 = var0.is(EntityTypeTags.CAN_FLOAT_WHILE_RIDDEN);
               if (var29 && var0.isVehicle() && var0.getFluidHeight(FluidTags.WATER) > var0.getFluidJumpThreshold()) {
                  var0.setDeltaMovement(var0.getDeltaMovement().add(0.0, 0.04, 0.0));
               }
            }
         } else if (var0.isFallFlying()) {
            if (var0.onClimbable()) {
               BlockPos var30 = var0.getBlockPosBelowThatAffectsMyMovement();
               float var34 = var0.onGround() ? var0.level().getBlockState(var30).getBlock().getFriction() : 1.0F;
               var0.moveRelative(
                  var0.onGround()
                     ? var0.getSpeed() * (0.216F / (var34 * var34 * var34))
                     : (var0.getControllingPassenger() instanceof org.bukkit.entity.Player ? var0.getSpeed() * 0.1F : 0.02F),
                  var1
               );
               Vec3 var37 = var0.getDeltaMovement();
               var0.resetFallDistance();
               float var43 = 0.15F;
               double var48 = Mth.clamp(var37.x, -var43, var43);
               double var14 = Mth.clamp(var37.z, -var43, var43);
               double var16 = Math.max(var37.y, (double)(-var43));
               if (var16 < 0.0
                  && !var0.getInBlockState().is(Blocks.SCAFFOLDING)
                  && var0.isSuppressingSlidingDownLadder()
                  && var0 instanceof org.bukkit.entity.Player) {
                  var16 = 0.0;
               }

               var37 = new Vec3(var48, var16, var14);
               var0.setDeltaMovement(var37);
               var0.move(MoverType.SELF, var0.getDeltaMovement());
               var37 = var0.getDeltaMovement();
               if ((var0.horizontalCollision || lc.shouldJump(var0.getBukkitEntity()))
                  && (var0.onClimbable() || var0.wasInPowderSnow && PowderSnowBlock.canEntityWalkOnPowderSnow(var0))) {
                  var37 = new Vec3(var37.x, 0.2, var37.z);
               }

               double var18 = var37.y;
               MobEffectInstance var20 = var0.getEffect(MobEffects.LEVITATION);
               if (var20 != null) {
                  var18 += (0.05 * (var20.getAmplifier() + 1) - var37.y) * 0.2;
               } else if (!var0.level().isClientSide() || var0.level().hasChunkAt(var30)) {
                  var18 -= var2;
               } else if (var0.getY() > var0.level().getMinY()) {
                  var18 = -0.1;
               } else {
                  var18 = 0.0;
               }

               if (var0.shouldDiscardFriction()) {
                  var0.setDeltaMovement(var37.x, var18, var37.z);
               } else {
                  float var21 = var34 * 0.91F;
                  float var22 = 0.98F;

                  try {
                     var22 = (boolean)bYa.invoke((LivingEntity)var0) ? var21 : 0.98F;
                  } catch (Throwable var27) {
                     var27.printStackTrace();
                  }

                  var0.setDeltaMovement(var37.x * var21, var18 * var22, var37.z * var21);
               }

               var0.stopFallFlying();
            } else {
               Vec3 var31 = var0.getDeltaMovement();
               double var35 = var31.horizontalDistance();
               Vec3 var44 = var0.getLookAngle();
               float var49 = var0.getXRot() * (float) (Math.PI / 180.0);
               double var51 = Math.sqrt(var44.x * var44.x + var44.z * var44.z);
               double var15 = var31.horizontalDistance();
               double var17 = Mth.square(Math.cos(var49));
               var31 = var31.add(0.0, var2 * (-1.0 + var17 * 0.75), 0.0);
               if (var31.y < 0.0 && var51 > 0.0) {
                  double var19 = var31.y * -0.1 * var17;
                  var31 = var31.add(var44.x * var19 / var51, var19, var44.z * var19 / var51);
               }

               if (var49 < 0.0F && var51 > 0.0) {
                  double var58 = var15 * -Mth.sin(var49) * 0.04;
                  var31 = var31.add(-var44.x * var58 / var51, var58 * 3.2, -var44.z * var58 / var51);
               }

               if (var51 > 0.0) {
                  var31 = var31.add((var44.x / var51 * var15 - var31.x) * 0.1, 0.0, (var44.z / var51 * var15 - var31.z) * 0.1);
               }

               var0.setDeltaMovement(var31);
               var0.move(MoverType.SELF, var0.getDeltaMovement());
               double var59 = var0.getDeltaMovement().horizontalDistance();
               if (var0.horizontalCollision) {
                  double var23 = var35 - var59;
                  float var25 = (float)(var23 * 10.0 - 3.0);
                  if (var25 > 0.0F) {
                     var0.playSound((int)var25 > 4 ? var0.getFallSounds().big() : var0.getFallSounds().small(), 1.0F, 1.0F);
                     var0.hurt(var0.damageSources().flyIntoWall(), var25);
                  }
               }
            }
         } else {
            BlockPos var33 = var0.getBlockPosBelowThatAffectsMyMovement();
            float var36 = var0.onGround() ? var0.level().getBlockState(var33).getBlock().getFriction() : 1.0F;
            var0.moveRelative(
               var0.onGround()
                  ? var0.getSpeed() * (0.216F / (var36 * var36 * var36))
                  : (var0.getControllingPassenger() instanceof org.bukkit.entity.Player ? var0.getSpeed() * 0.1F : 0.02F),
               var1
            );
            Vec3 var40 = var0.getDeltaMovement();
            if (var0.onClimbable()) {
               var0.resetFallDistance();
               float var45 = 0.15F;
               double var50 = Mth.clamp(var40.x, -var45, var45);
               double var53 = Mth.clamp(var40.z, -var45, var45);
               double var56 = Math.max(var40.y, (double)(-var45));
               if (var56 < 0.0
                  && !var0.getInBlockState().is(Blocks.SCAFFOLDING)
                  && var0.isSuppressingSlidingDownLadder()
                  && var0 instanceof org.bukkit.entity.Player) {
                  var56 = 0.0;
               }

               var40 = new Vec3(var50, var56, var53);
            }

            var0.setDeltaMovement(var40);
            var0.move(MoverType.SELF, var0.getDeltaMovement());
            var40 = var0.getDeltaMovement();
            if ((var0.horizontalCollision || lc.shouldJump(var0.getBukkitEntity()))
               && (var0.onClimbable() || var0.wasInPowderSnow && PowderSnowBlock.canEntityWalkOnPowderSnow(var0))) {
               var40 = new Vec3(var40.x, 0.2, var40.z);
            }

            double var46 = var40.y;
            MobEffectInstance var52 = var0.getEffect(MobEffects.LEVITATION);
            if (var52 != null) {
               var46 += (0.05 * (var52.getAmplifier() + 1) - var40.y) * 0.2;
            } else if (!var0.level().isClientSide() || var0.level().hasChunkAt(var33)) {
               var46 -= var2;
            } else if (var0.getY() > var0.level().getMinY()) {
               var46 = -0.1;
            } else {
               var46 = 0.0;
            }

            if (var0.shouldDiscardFriction()) {
               var0.setDeltaMovement(var40.x, var46, var40.z);
            } else {
               float var54 = var36 * 0.91F;
               float var55 = 0.98F;

               try {
                  var55 = (boolean)bYa.invoke((LivingEntity)var0) ? var54 : 0.98F;
               } catch (Throwable var26) {
                  var26.printStackTrace();
               }

               var0.setDeltaMovement(var40.x * var54, var46 * var55, var40.z * var54);
            }
         }
      }
   }

   public static void resetPuffTicks(Pufferfish var0) {
      try {
         bYg.invoke((Pufferfish)var0, (int)0);
         bYf.invoke((Pufferfish)var0, (int)0);
      } catch (Throwable var2) {
         var2.printStackTrace();
      }
   }

   public static void restoreFluidTracker(NPC var0) {
      Entity var1 = getHandle(var0.jw());

      Map var2;
      try {
         var2 = (Map)bXC.invoke((Object)(Object)bXB.invoke((Entity)var1));
      } catch (Throwable var4) {
         var4.printStackTrace();
         return;
      }

      var2.putAll(var0.mU().l1(bYD));
   }

   public static void restoreGoals(NPC var0, Mob var1) {
      GoalSelector[] var2;
      try {
         var2 = new GoalSelector[]{(GoalSelector)bXP.invoke((Mob)var1), (GoalSelector)bYl.invoke((Mob)var1)};
      } catch (Throwable var12) {
         var12.printStackTrace();
         return;
      }

      int var3 = 0;

      for (GoalSelector var7 : var2) {
         try {
            Set var8 = var7.getAvailableGoals();
            var8.clear();
            Collection var9 = var0.mU().l1(bYE + var3);
            if (var9 != null) {
               var8.addAll(var9);
            }
         } catch (Exception var10) {
            Messaging.a(bYJ, var10.getLocalizedMessage());
         } catch (Throwable var11) {
            Messaging.a(bYJ, var11.getLocalizedMessage());
         }

         var3++;
      }
   }

   public static void sendPacket(org.bukkit.entity.Player var0, Packet<?> var1) {
      if (var1 != null) {
         ((ServerPlayer)b(var0)).connection.send(var1);
      }
   }

   public static void sendPackets(org.bukkit.entity.Player var0, Iterable<Packet<?>> var1) {
      if (var1 != null) {
         for (Packet var3 : var1) {
            ((ServerPlayer)b(var0)).connection.send(var3);
         }
      }
   }

   public static void setAttribute(LivingEntity var0, Holder<Attribute> var1, double var2) {
      AttributeInstance var4 = var0.getAttribute(var1);
      if (var4 == null) {
         try {
            AttributeSupplier var5 = (AttributeSupplier)bXk.invoke((AttributeMap)var0.getAttributes());
            HashMap var6 = Maps.newHashMap((Map)bXi.invoke((AttributeSupplier)var5));
            var6.put(var1, new AttributeInstance(var1, var0x -> {
               throw new UnsupportedOperationException(bYN);
            }));
            bXj.invoke((AttributeSupplier)var5, (ImmutableMap)ImmutableMap.copyOf(var6));
         } catch (Throwable var7) {
            var7.printStackTrace();
         }

         var4 = var0.getAttribute(var1);
      }

      var4.setBaseValue(var2);
   }

   public static void setBukkitEntity(Entity var0, CraftEntity var1) {
      try {
         bXp.invoke((Entity)var0, (CraftEntity)var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   public static void setFallingBlockState(FallingBlockEntity var0, BlockState var1) {
      try {
         bXH.invoke((FallingBlockEntity)var0, (BlockState)var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   public static void setLife(FishingHook var0, int var1) {
      try {
         bXI.invoke((FishingHook)var0, (int)var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   public static void setLookControl(Mob var0, LookControl var1) {
      try {
         bXT.invoke((Mob)var0, (LookControl)var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   public static void setNotInSchool(AbstractFish var0) {
      try {
         if (bXA != null) {
            bXA.invoke((AbstractFish)var0, (int)2);
         }
      } catch (Throwable var2) {
         var2.printStackTrace();
      }
   }

   public static void setProfile(EntityHumanNPC var0, Object var1) {
      if (bYc != null) {
         try {
            bYc.invoke((EntityHumanNPC)var0, (Object)var1);
         } catch (Throwable var3) {
            var3.printStackTrace();
         }
      }
   }

   public static void setScuteTime(Entity var0, int var1) {
      if (bXh != null) {
         try {
            bXh.invoke((Entity)var0, (int)var1);
         } catch (Throwable var3) {
            var3.printStackTrace();
         }
      }
   }

   public static void setSize(Entity var0, boolean var1) {
      try {
         if (var0 instanceof LivingEntity) {
            AttributeMap var2 = ((LivingEntity)var0).getAttributes();
            if (var2.hasAttribute(Attributes.SCALE) && Math.abs(var2.getValue(Attributes.SCALE) - 1.0) > 0.01) {
               return;
            }
         }

         EntityDimensions var8 = (EntityDimensions)bYj.invoke((Entity)var0);
         Pose var3 = var0.getPose();
         EntityDimensions var4 = var0.getDimensions(var3);
         bYk.invoke((Entity)var0, (EntityDimensions)var4);
         bXz.invoke((Entity)var0, (float)var0.getType().getDimensions().eyeHeight());
         if (var4.width() < var8.width()) {
         }

         AABB var5 = var0.getBoundingBox();
         var0.setBoundingBox(new AABB(var5.minX, var5.minY, var5.minZ, var5.minX + var4.width(), var5.minY + var4.height(), var5.minZ + var4.width()));
         if (var4.width() > var8.width() && !var1 && !var0.level().isClientSide()) {
            float var6 = var8.width() - var4.width();
            var0.move(MoverType.SELF, new Vec3(var6, 0.0, var6));
         }
      } catch (Throwable var7) {
         var7.printStackTrace();
      }
   }

   public static void setSize(Entity var0, EntityDimensions var1) {
      try {
         bYk.invoke((Entity)var0, (EntityDimensions)var1);
         bXz.invoke((Entity)var0, (float)var0.getType().getDimensions().eyeHeight());
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   public static Entity teleportAcrossWorld(Entity var0, TeleportTransition var1) {
      if (var0.isRemoved()) {
         return null;
      } else {
         NPC var2 = ((hz)var0).getNPC();
         if (var2 == null) {
            return null;
         } else {
            var2.a(DespawnReason.PENDING_RESPAWN);
            var2.i(new Location(var1.newLevel().getWorld(), var1.position().x, var1.position().y, var1.position().z, var1.yRot(), var1.xRot()));
            Entity var3 = ((CraftEntity)var2.jw()).getHandle();
            var3.setDeltaMovement(var1.deltaMovement());
            var3.portalCooldown = var0.portalCooldown;
            return var3;
         }
      }
   }

   public static void updateMinecraftAIState(NPC var0, Mob var1) {
      if (var0 != null) {
         if (var0.ny()) {
            restoreGoals(var0, var1);
            if (var0.mU().has(bYK)) {
               try {
                  bXo.invoke((Mob)var1, (Object)var0.mU().l1(bYK));
               } catch (Throwable var7) {
                  var7.printStackTrace();
               }

               var0.mU().n0(bYK);
            }
         } else {
            clearGoals(var0, var1);
            Map var2 = getBehaviorMap(var1);
            if (!var0.mU().has(bYK) || var2.size() > 0) {
               var0.mU().a(bYK, var1.getBrain());

               try {
                  HashSet var3 = Sets.newHashSet();
                  nA var4 = new nA(var3);
                  var1.getBrain().forEach(var4);
                  Map var5 = (Map)bXn.invoke((Brain)var1.getBrain());
                  bXo.invoke((Mob)var1, (Brain)Brain.provider(var3, var5.keySet(), var0x -> Collections.EMPTY_LIST).makeBrain(var1, var1.getBrain().pack()));
               } catch (Throwable var6) {
                  var6.printStackTrace();
               }
            }
         }
      }
   }

   private static MethodHandle to() {
      if (!bYn.equals(Bukkit.getName())) {
         return null;
      } else {
         try {
            return lc.c(Class.forName(bYL), bYM, false);
         } catch (ClassNotFoundException var1) {
            return null;
         }
      }
   }

   static {
      if (lc.a(CraftBlock.class, bZu, false) != null) {
         bXO = lc.a(CraftBlock.class, bZu, false);
      } else {
         bXO = lc.a(CraftBlock.class, bZv, false);
      }

      try {
         bXE = new CustomEntityRegistry(BuiltInRegistries.ENTITY_TYPE);
         bPA = lc.b(BuiltInRegistries.class, bZw);
         bPA.invoke((CustomEntityRegistry)bXE);
      } catch (Throwable var1) {
         var1.printStackTrace();
         Messaging.a(bZx, var1.getMessage());
      }
   }
}
