package com.sheldera.nexusnpc.nms.v1_21_R7.util;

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
import com.sheldera.nexusnpc.core.trait.versioned.TextDisplayTrait;
import com.sheldera.nexusnpc.core.trait.versioned.TropicalFishTrait;
import com.sheldera.nexusnpc.core.trait.versioned.VexTrait;
import com.sheldera.nexusnpc.core.trait.versioned.VillagerTrait;
import com.sheldera.nexusnpc.core.trait.versioned.WardenTrait;
import com.sheldera.nexusnpc.nms.v1_21_R7.entity.EntityHumanNPC;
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
import com.sheldera.practicebot.x.lI;
import com.sheldera.practicebot.x.lJ;
import com.sheldera.practicebot.x.lQ;
import com.sheldera.practicebot.x.lU;
import com.sheldera.practicebot.x.lV;
import com.sheldera.practicebot.x.lW;
import com.sheldera.practicebot.x.lX;
import com.sheldera.practicebot.x.lY;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ld;
import com.sheldera.practicebot.x.le;
import com.sheldera.practicebot.x.lf;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.lx;
import com.sheldera.practicebot.x.ma;
import com.sheldera.practicebot.x.md;
import com.sheldera.practicebot.x.mf;
import com.sheldera.practicebot.x.mh;
import java.lang.invoke.MethodHandle;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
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
import net.minecraft.EnumChatFormat;
import net.minecraft.core.BlockPosition;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryMaterials;
import net.minecraft.core.Holder.c;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTNumber;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLongArray;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.chat.IChatMutableComponent;
import net.minecraft.network.chat.contents.LiteralContents.a;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.PacketPlayOutCamera;
import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import net.minecraft.network.protocol.game.PacketPlayOutEntityHeadRotation;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.game.PacketPlayOutMount;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindow;
import net.minecraft.network.protocol.game.PacketPlayOutScoreboardTeam;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.network.protocol.game.VecDeltaCodec;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.b;
import net.minecraft.network.protocol.game.PacketPlayOutEntity.PacketPlayOutEntityLook;
import net.minecraft.network.protocol.game.PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherObject;
import net.minecraft.network.syncher.DataWatcherRegistry;
import net.minecraft.network.syncher.DataWatcher.Item;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.server.dedicated.DedicatedPlayerList;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.server.level.BossBattleServer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.server.level.PlayerChunkMap;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.level.PlayerChunkMap.EntityTracker;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.server.players.NameAndId;
import net.minecraft.server.players.OpList;
import net.minecraft.server.players.OpListEntry;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.sounds.SoundEffects;
import net.minecraft.tags.TagsFluid;
import net.minecraft.util.MathHelper;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.world.entity.EntitySize;
import net.minecraft.world.entity.EntityTameableAnimal;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.entity.Interaction;
import net.minecraft.world.entity.Display.BillboardConstraints;
import net.minecraft.world.entity.Display.TextDisplay;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.ai.BehaviorController;
import net.minecraft.world.entity.ai.attributes.AttributeBase;
import net.minecraft.world.entity.ai.attributes.AttributeMapBase;
import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import net.minecraft.world.entity.ai.attributes.AttributeProvider;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.ai.control.ControllerLook;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.ai.control.ControllerMoveFlying;
import net.minecraft.world.entity.ai.goal.PathfinderGoalSelector;
import net.minecraft.world.entity.ai.navigation.Navigation;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.entity.ai.navigation.NavigationSpider;
import net.minecraft.world.entity.animal.EntityBird;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.dolphin.EntityDolphin;
import net.minecraft.world.entity.animal.feline.EntityCat;
import net.minecraft.world.entity.animal.fish.EntityFish;
import net.minecraft.world.entity.animal.fish.EntityFishSchool;
import net.minecraft.world.entity.animal.fish.EntityPufferFish;
import net.minecraft.world.entity.animal.fox.EntityFox;
import net.minecraft.world.entity.animal.panda.EntityPanda;
import net.minecraft.world.entity.animal.polarbear.EntityPolarBear;
import net.minecraft.world.entity.animal.rabbit.EntityRabbit;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.animal.sniffer.Sniffer.State;
import net.minecraft.world.entity.animal.turtle.EntityTurtle;
import net.minecraft.world.entity.boss.enderdragon.EntityEnderDragon;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.entity.decoration.Mannequin;
import net.minecraft.world.entity.item.EntityFallingBlock;
import net.minecraft.world.entity.monster.EntityEnderman;
import net.minecraft.world.entity.monster.EntityShulker;
import net.minecraft.world.entity.monster.piglin.EntityPiglin;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.projectile.EntityFishingHook;
import net.minecraft.world.entity.vehicle.minecart.EntityMinecartAbstract;
import net.minecraft.world.inventory.ContainerAccess;
import net.minecraft.world.inventory.Containers;
import net.minecraft.world.item.enchantment.EnchantmentManager;
import net.minecraft.world.level.BlockAccessAir;
import net.minecraft.world.level.World;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.dimension.end.EnderDragonBattle;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.Pathfinder;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.VoxelShapeCollision;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.ScoreboardTeam;
import net.minecraft.world.scores.ScoreboardTeamBase.EnumNameTagVisibility;
import net.minecraft.world.scores.ScoreboardTeamBase.EnumTeamPush;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.craftbukkit.v1_21_R7.CraftServer;
import org.bukkit.craftbukkit.v1_21_R7.CraftSound;
import org.bukkit.craftbukkit.v1_21_R7.CraftWorld;
import org.bukkit.craftbukkit.v1_21_R7.block.CraftBlock;
import org.bukkit.craftbukkit.v1_21_R7.block.data.CraftBlockData;
import org.bukkit.craftbukkit.v1_21_R7.boss.CraftBossBar;
import org.bukkit.craftbukkit.v1_21_R7.command.CraftBlockCommandSender;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_21_R7.util.CraftChatMessage;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Player;
import org.bukkit.entity.Pose;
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
   private static final MethodHandle bPj = lc.d(Armadillo.class, NMSImpl.bQD);
   private static final MethodHandle bPk = lc.d(AttributeProvider.class, Map.class);
   private static final MethodHandle bPl = lc.c(AttributeProvider.class, Map.class);
   private static final MethodHandle bPm = lc.d(AttributeMapBase.class, AttributeProvider.class);
   private static final MethodHandle bPn = lc.c(BehaviorController.class, NMSImpl.bQE);
   private static final Set<EntityType> bPo = EnumSet.of(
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
   private static final MethodHandle bPp = lc.e(EntityLiving.class, BehaviorController.class);
   private static final MethodHandle bPq = lc.d(Entity.class, NMSImpl.bQF);
   private static final MethodHandle bPr = lc.a(PlayerChunkMap.class, NMSImpl.bQG, true, EntityPlayer.class, boolean.class);
   public static final MethodHandle CONNECTION_DISCONNECT_LISTENER = lc.d(NetworkManager.class, NMSImpl.bQH);
   public static final MethodHandle CONNECTION_PACKET_LISTENER = lc.d(NetworkManager.class, NMSImpl.bQI);
   private static final MethodHandle bPs = lc.e(CraftBossBar.class, BossBattleServer.class);
   private static final DataWatcherObject<EntityPose> bPt = lc.e(Entity.class, NMSImpl.bQJ);
   private static final float bPu = 1.0F;
   public static final MethodHandle ENDERDRAGON_CHECK_WALLS = lc.a(EntityEnderDragon.class, true, boolean.class, AxisAlignedBB.class);
   public static final MethodHandle ENDERDRAGON_HURT = lc.a(EntityEnderDragon.class, NMSImpl.bQK, true, WorldServer.class, List.class);
   public static final MethodHandle ENDERDRAGON_KNOCKBACK = lc.a(EntityEnderDragon.class, NMSImpl.bQG, true, WorldServer.class, List.class);
   private static final DataWatcherObject<Boolean> bPv = lc.e(EntityEnderman.class, NMSImpl.bQL);
   private static final MethodHandle bPw = lc.d(Entity.class, NMSImpl.bQM);
   private static final MethodHandle bPx = lc.e(EntityFishSchool.class, int.class);
   private static final MethodHandle bPy = lc.e(EntityInsentient.class, NavigationAbstract.class);
   private static CustomEntityRegistry bPz;
   private static MethodHandle bPA;
   private static final MethodHandle bPB = lc.c(Entity.class, NMSImpl.bQN, false);
   private static final MethodHandle bPC = lc.d(Entity.class, NMSImpl.bQN, false);
   private static final MethodHandle bPD = lc.e(EntityFallingBlock.class, IBlockData.class);
   private static final MethodHandle bPE = lc.d(EntityFishingHook.class, NMSImpl.bQO);
   private static final MethodHandle bPF = lc.d(ControllerMoveFlying.class, boolean.class);
   private static final MethodHandle bPG = lc.e(ControllerMoveFlying.class, boolean.class);
   public static final MethodHandle FOX_SET_FACEPLANTED = lc.a(EntityFox.class, NMSImpl.bQP, true, boolean.class);
   private static final Location bPH = new Location(null, 0.0, 0.0, 0.0);
   private static final Map<UUID, TextDisplay> bPI = new ConcurrentHashMap<>();
   private static final Map<UUID, TextDisplay> bPJ = new ConcurrentHashMap<>();
   private static final DataWatcherObject<Float> bPK = lc.e(Interaction.class, NMSImpl.bQK);
   private static final DataWatcherObject<Float> bPL = lc.e(Interaction.class, NMSImpl.bQG);
   private static final MethodHandle bPM = lc.c(EntityLiving.class, NMSImpl.bQQ);
   private static final MethodHandle bPN = lc.e(EntityInsentient.class, ControllerLook.class);
   private static MethodHandle bPO;
   private static final MethodHandle bPP = lc.d(YggdrasilMinecraftSessionService.class, MinecraftClient.class);
   public static final MethodHandle MOONRISE_IS_REAL_PLAYER = lc.d(EntityPlayer.class, NMSImpl.bQR, false);
   private static final MethodHandle bPQ = lc.d(ControllerMove.class, NMSImpl.bQS);
   private static final MethodHandle bPR = lc.a(NavigationAbstract.class, true, Pathfinder.class, int.class);
   private static final MethodHandle bPS = lc.d(NavigationAbstract.class, PathEntity.class);
   private static final MethodHandle bPT = lc.c(NavigationAbstract.class, Pathfinder.class);
   private static final MethodHandle bPU = lc.e(NavigationAbstract.class, World.class);
   public static final MethodHandle PAPER_LIVING_ENTITY_DETECT_EQUIPMENT_UPDATES = lc.a(EntityLiving.class, NMSImpl.bQT, false);
   public static final MethodHandle PAPER_PLAYER_MOB_COUNTS = lc.c(EntityPlayer.class, NMSImpl.bQU, false);
   private static final MethodHandle bPV = lc.c(ClientboundPlayerInfoUpdatePacket.class, List.class);
   private static final MethodHandle bPW = lc.c(EntityHuman.class, GameProfile.class);
   private static final MethodHandle bPX = bPV;
   private static final MethodHandle bPY = lc.d(EntityTrackerEntry.class, VecDeltaCodec.class);
   private static final MethodHandle bPZ = lc.d(EntityPufferFish.class, NMSImpl.bQV);
   private static final MethodHandle bQa = lc.d(EntityPufferFish.class, NMSImpl.bQE);
   public static final DataWatcherObject<Integer> RABBIT_TYPE_DATAWATCHER = lc.g(EntityRabbit.class, DataWatcherObject.class);
   private static final Random bQb = lp.sW();
   private static final MethodHandle bQc = lc.d(EntityTracker.class, EntityTrackerEntry.class);
   public static final MethodHandle SERVER_ENTITY_TRACK_DELTA = lc.c(EntityTrackerEntry.class, NMSImpl.bQO);
   public static final MethodHandle SERVER_ENTITY_UPDATE_INTERVAL = lc.c(EntityTrackerEntry.class, NMSImpl.bQW);
   private static MethodHandle bQd;
   public static final MethodHandle bQe = lc.d(Entity.class, EntitySize.class);
   public static final MethodHandle bQf = lc.e(Entity.class, EntitySize.class);
   private static MethodHandle bQg;
   private static MethodHandle bQh;
   private static final Collection<MethodHandle> bQi = lc.h(Entity.class, EntityTracker.class);
   public static final MethodHandle WAITING_FOR_RESPAWN = lc.d(PlayerConnection.class, NMSImpl.bQX);

   public NMSImpl() {
      this.tj();
   }

   @Override
   public void activate(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      Long var3 = lc.sF();
      var2.activatedTick = var3 != null ? var3 : ((WorldServer)var2.ao()).s().am();
   }

   @Override
   public void addEntityToWorld(org.bukkit.entity.Entity var1, SpawnReason var2, Consumer<Boolean> var3) {
      Runnable var4 = () -> {
         Entity var3x = getHandle(var1);
         WorldServer var4x = (WorldServer)var3x.ao();
         int var5x = -1;
         PlayerChunkMap var6 = null;
         if (var1 instanceof Player) {
            var6 = var4x.p().a;
            var5x = var6.M;
            var6.M = -1;
         }

         boolean var7 = var4x.addFreshEntity(var3x, var2);
         if (var6 != null) {
            var6.M = var5x;
         }

         var3.accept(var7);
      };
      if (SpigotUtil.oF()) {
         Location var5 = var1.getLocation();
         NexusCoreAPI.in().a(var5.getWorld(), var5.getBlockX() >> 4, var5.getBlockZ() >> 4, var4);
      } else {
         var4.run();
      }
   }

   @Override
   public void addOrRemoveFromPlayerList(org.bukkit.entity.Entity var1, boolean var2) {
      if (var1 != null) {
         EntityPlayer var3 = (EntityPlayer)getHandle(var1);
         if (var3.A() != null) {
            List var4 = var3.A().E();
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
                  bPr.invokeExact((PlayerChunkMap)var3.A().p().a, (EntityPlayer)var3, (boolean)(!var2));
               } catch (Throwable var7) {
                  var7.printStackTrace();
               }
            }
         }
      }
   }

   @Override
   public void attack(LivingEntity var1, LivingEntity var2) {
      EntityLiving var3 = a(var1);
      EntityLiving var4 = a(var2);
      if (var3 instanceof EntityHuman) {
         ((EntityHuman)var3).e(var4);
         lh.ARM_SWING.play((Player)var3.getBukkitEntity());
      } else {
         boolean var5 = var3.fw().b(GenericAttributes.d);
         if (var3 instanceof EntityInsentient && var5) {
            ((EntityInsentient)var3).c((WorldServer)var3.ao(), var4);
         } else {
            float var6 = (float)(var5 ? var3.i(GenericAttributes.d) : 1.0);
            DamageSource var7 = var4.en().b(var3);
            var6 = EnchantmentManager.a((WorldServer)var3.ao(), var3.eq(), var4, var7, var6);
            boolean var8 = var4.a((WorldServer)var3.ao(), var4.en().b(var3), var6);
            if (var8) {
               float var9 = EnchantmentManager.d((WorldServer)var3.ao(), var3.eq(), var4, var7, (float)var3.i(GenericAttributes.e));
               if (var9 > 0.0F) {
                  var4.knockback(
                     var9 * 0.5F,
                     MathHelper.a(var3.ec() * (float) (Math.PI / 180.0)),
                     -MathHelper.b(var3.ec() * (float) (Math.PI / 180.0)),
                     var3,
                     KnockbackCause.ENTITY_ATTACK
                  );
                  var3.k(var3.dN().d(0.6, 1.0, 0.6));
               }

               var3.C(var4);
               EnchantmentManager.a((WorldServer)var3.ao(), var4, var7);
            }
         }
      }
   }

   @Override
   public void cancelMoveDestination(org.bukkit.entity.Entity var1) {
      lQ var2 = lQ.from(getHandle(var1));
      if (var2 != null) {
         ControllerMove var3 = var2.getMoveControl();
         if (var3 instanceof lI) {
            ((lI)var3).moving = false;
         } else {
            try {
               bPQ.invoke((ControllerMove)var3, (Void)null);
            } catch (Throwable var5) {
               var5.printStackTrace();
            }
         }
      }
   }

   @Override
   public boolean canNavigateTo(org.bukkit.entity.Entity var1, Location var2, NavigatorParameters var3) {
      NavigationAbstract var4 = getNavigation(var1);
      return var4.a(BlockPosition.a(var2.getX(), var2.getY(), var2.getZ()), 1) != null;
   }

   @Override
   public Iterable<Object> createBundlePacket(List var1) {
      return var1.isEmpty() ? ImmutableList.of() : ImmutableList.of(new ClientboundBundlePacket(var1));
   }

   @Override
   public kV createPacketTracker(org.bukkit.entity.Entity var1, kW var2) {
      Entity var3 = getHandle(var1);
      Set var4 = Sets.newIdentityHashSet();
      EntityTrackerEntry var5 = new EntityTrackerEntry((WorldServer)var3.ao(), var3, var3.ay().p(), var3.ay().q(), new lV(this, var2), var4);
      EnumMap var6 = Maps.newEnumMap(EnumItemSlot.class);
      return new lW(this, var3, var5, var4, var2, var6);
   }

   @Override
   public GameProfile fillProfileProperties(GameProfile var1, boolean var2) {
      if (Bukkit.isPrimaryThread()) {
         throw new IllegalStateException(bQj);
      } else {
         MinecraftSessionService var3 = ((CraftServer)Bukkit.getServer()).getServer().ar().c();
         if (!(var3 instanceof YggdrasilMinecraftSessionService)) {
            return var3.fetchProfile(var1.id(), var2).profile();
         } else {
            URL var4 = HttpAuthenticationService.constantURL(this.getAuthServerBaseUrl() + UndashedUuid.toString(var1.id()));
            var4 = HttpAuthenticationService.concatenateURL(var4, bQk + !var2);
            MinecraftClient var5 = (MinecraftClient)bPP.invoke((MinecraftSessionService)var3);
            MinecraftProfilePropertiesResponse var6 = (MinecraftProfilePropertiesResponse)var5.get(var4, MinecraftProfilePropertiesResponse.class);
            return var6.profile();
         }
      }
   }

   public String getAuthServerBaseUrl() {
      return gw.AUTH_SERVER_URL.asString();
   }

   @Override
   public BlockBreaker getBlockBreaker(org.bukkit.entity.Entity var1, Block var2, BlockBreaker$BlockBreakerConfiguration var3) {
      return new mf(var1, var2, var3);
   }

   public BossBar getBossBar(org.bukkit.entity.Entity var1) {
      BossBattleServer var2 = null;

      try {
         if (var1.getType() == EntityType.WITHER) {
            var2 = ((EntityWither)getHandle(var1)).cD;
         } else if (var1.getType() == EntityType.ENDER_DRAGON) {
            EnderDragonBattle var3 = ((EntityEnderDragon)getHandle(var1)).gO();
            if (var3 != null) {
               var2 = var3.k;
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
            bPs.invoke((BossBar)var7, (BossBattleServer)var2);
         } catch (Throwable var5) {
            var5.printStackTrace();
         }

         return var7;
      }
   }

   @Override
   public BoundingBox getBoundingBox(org.bukkit.entity.Entity var1) {
      return lU.wrap(getHandle(var1).dj());
   }

   @Override
   public BoundingBox getCollisionBox(Object var1) {
      return lU.wrap(((CraftBlockData)var1).getState().b(BlockAccessAir.a, BlockPosition.c, VoxelShapeCollision.a()).a());
   }

   @Override
   public BoundingBox getCollisionBox(Block var1) {
      WorldServer var2 = ((CraftWorld)var1.getWorld()).getHandle();
      VoxelShape var3 = ((CraftBlock)var1).getNMS().g(var2, ((CraftBlock)var1).getPosition());
      return var3.c() ? BoundingBox.aIu : lU.wrap(var3.a());
   }

   @Override
   public Map<String, Object> getComponentMap(ItemStack var1) {
      if (bPO == null) {
         Class var2 = var1.getItemMeta().getClass();

         while (!var2.getName().contains(bQl)) {
            var2 = var2.getSuperclass();
         }

         bPO = lc.c(var2, bQm);
      }

      HashMap var6 = Maps.newHashMap(lf.super.getComponentMap(var1));

      NBTTagCompound var3;
      try {
         var3 = (NBTTagCompound)bPO.invoke((ItemMeta)var1.getItemMeta());
      } catch (Throwable var5) {
         var5.printStackTrace();
         return var6;
      }

      if (var3 == null) {
         return var6;
      } else {
         var6.put(bQn, a(var3));
         return var6;
      }
   }

   @Override
   public Location getDestination(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      lQ var3 = lQ.from(var2);
      if (var3 == null) {
         return null;
      } else {
         ControllerMove var4 = var3.getMoveControl();
         if (var4.b()) {
            return new Location(var1.getWorld(), var4.d(), var4.e(), var4.f());
         } else if (var3.getNavigation().l()) {
            return null;
         } else {
            Vec3D var5 = var3.getNavigation().j().a(var2);
            return new Location(var1.getWorld(), var5.a(), var5.b(), var5.c());
         }
      }
   }

   @Override
   public float getForwardBackwardMovement(org.bukkit.entity.Entity var1) {
      if (!var1.getType().isAlive()) {
         return Float.NaN;
      } else {
         EntityLiving var2 = a((LivingEntity)var1);
         return var2.bP;
      }
   }

   @Override
   public GameProfileRepository getGameProfileRepository() {
      return ((CraftServer)Bukkit.getServer()).getServer().ar().e();
   }

   @Override
   public float getHeadYaw(org.bukkit.entity.Entity var1) {
      return !(var1 instanceof LivingEntity) ? var1.getLocation().getYaw() : a((LivingEntity)var1).cS();
   }

   @Override
   public List<kU> getMetadata(org.bukkit.entity.Entity var1) {
      DataWatcher var2 = getHandle(var1).aD();
      return var2.c().stream().map(var0 -> new kU(var0.a(), DataWatcherRegistry.b(var0.b()), var0.c())).collect(Collectors.toList());
   }

   @Override
   public float getMovementSpeed(org.bukkit.entity.Entity var1) {
      if (var1 != null && var1 instanceof LivingEntity) {
         EntityLiving var2 = a((LivingEntity)var1);
         return var2 == null ? 1.0F : (float)var2.j(GenericAttributes.x);
      } else {
         return 1.0F;
      }
   }

   @Override
   public kV getPacketTracker(org.bukkit.entity.Entity var1) {
      WorldServer var2 = (WorldServer)getHandle(var1).ao();
      EntityTracker var3 = (EntityTracker)var2.p().a.G.get(var1.getEntityId());
      return var3 == null ? null : new lX(this, var3);
   }

   @Override
   public List<org.bukkit.entity.Entity> getPassengers(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      return (List<org.bukkit.entity.Entity>)(var2 != null && var2.aS != null ? Lists.transform(var2.aS, Entity::getBukkitEntity) : new ArrayList<>());
   }

   @Override
   public GameProfile getProfile(Player var1) {
      return ((EntityHuman)a(var1)).gI();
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
      return (float)(var3.n(getHandle(var2)).h - var3.dI().h);
   }

   @Override
   public String getSoundPath(Sound var1) {
      try {
         SoundEffect var2 = CraftSound.bukkitToMinecraft(var1);
         if (var2 == null) {
            throw new CommandException(bQo);
         } else {
            return var2.a().a();
         }
      } catch (Throwable var3) {
         throw new CommandException(bQo);
      }
   }

   @Override
   public org.bukkit.entity.Entity getSource(BlockCommandSender var1) {
      Entity var2 = ((CraftBlockCommandSender)var1).getWrapper().g();
      return var2 != null ? var2.getBukkitEntity() : null;
   }

   @Override
   public float getStepHeight(org.bukkit.entity.Entity var1) {
      return getHandle(var1).eg();
   }

   @Override
   public ht getTargetNavigator(org.bukkit.entity.Entity var1, Iterable<Vector> var2, NavigatorParameters var3) {
      ArrayList var4 = Lists.newArrayList(Iterables.transform(var2, var0 -> new PathPoint(var0.getBlockX(), var0.getBlockY(), var0.getBlockZ())));
      PathPoint var5 = var4.size() > 0 ? (PathPoint)var4.get(var4.size() - 1) : null;
      PathEntity var6 = new PathEntity(var4, var5 != null ? new BlockPosition(var5.a, var5.b, var5.c) : null, true);
      return this.a(var1, var3, var2x -> var2x.a(var6, var3.jh()));
   }

   @Override
   public ht getTargetNavigator(org.bukkit.entity.Entity var1, Location var2, NavigatorParameters var3) {
      return this.a(var1, var3, var2x -> var2x.a(var2.getX(), var2.getY(), var2.getZ(), var3.jh()));
   }

   private ht a(org.bukkit.entity.Entity var1, NavigatorParameters var2, Function<NavigationAbstract, Boolean> var3) {
      Entity var4 = getHandle(var1);
      var4.e(true);
      NavigationAbstract var5 = getNavigation(var1);
      float var6 = var4 instanceof lQ ? ((lQ)var4).getPathfindingMalus(PathType.j) : ((EntityInsentient)var4).a(PathType.j);
      if (var2.iP() && var6 >= 0.0F) {
         if (var4 instanceof lQ) {
            ((lQ)var4).setPathfindingMalus(PathType.j, var6 + 1.0F);
         } else {
            ((EntityInsentient)var4).a(PathType.j, var6 + 1.0F);
         }
      }

      var5.o().b(var2.c(DoorExaminer.class));
      return new lY(this, var5, var2, var1, var6, var4, var3);
   }

   @Override
   public hx getTargetNavigator(org.bukkit.entity.Entity var1, org.bukkit.entity.Entity var2, NavigatorParameters var3) {
      NavigationAbstract var4 = getNavigation(var1);
      return var4 == null ? null : new ma(var1, var4, var2, var3);
   }

   @Override
   public org.bukkit.entity.Entity getVehicle(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      if (var2 == null) {
         return null;
      } else {
         Entity var3 = var2.dz();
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
         EntityLiving var2 = a((LivingEntity)var1);
         return var2.bN;
      }
   }

   @Override
   public float getYaw(org.bukkit.entity.Entity var1) {
      return getHandle(var1).ec();
   }

   @Override
   public boolean isOnGround(org.bukkit.entity.Entity var1) {
      return getHandle(var1).aV();
   }

   @Override
   public boolean isSneaking(org.bukkit.entity.Entity var1) {
      return var1 instanceof Player ? ((Player)var1).isSneaking() : getHandle(var1).aF() == EntityPose.f;
   }

   @Override
   public boolean isSolid(Block var1) {
      IBlockData var2 = ((CraftBlock)var1).getNMS();
      return var2.j(((CraftWorld)var1.getWorld()).getHandle(), new BlockPosition(var1.getX(), var1.getY(), var1.getZ()));
   }

   @Override
   public boolean isValid(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      return var2.valid && var2.cb();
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
      this.a(var1, VexTrait.class);
      this.a(var1, SnowmanTrait.class);
      this.a(var1, TextDisplayTrait.class);
      this.a(var1, TropicalFishTrait.class);
      this.a(var1, VillagerTrait.class);
      this.a(var1, WardenTrait.class);
   }

   private void tj() {
      hc.a(EntityType.PLAYER, lx.class);
   }

   @Override
   public void look(org.bukkit.entity.Entity var1, float var2, float var3) {
      Entity var4 = getHandle(var1);
      if (var4 != null) {
         var2 = lp.o(var2);
         var4.v(var2);
         this.setHeadYaw(var1, var2);
         var4.w(var3);
      }
   }

   @Override
   public void look(org.bukkit.entity.Entity var1, Location var2, boolean var3, boolean var4) {
      Entity var5 = getHandle(var1);
      if (!var4 && !var3 && !bPo.contains(var5.getBukkitEntity().getType()) && (var5 instanceof EntityInsentient || var5 instanceof lQ)) {
         if (var5 instanceof EntityInsentient) {
            ((EntityInsentient)var5).J().a(var2.getX(), var2.getY(), var2.getZ(), ((EntityInsentient)var5).ai(), ((EntityInsentient)var5).ac());

            while (((EntityLiving)var5).bE >= 180.0F) {
               ((EntityLiving)var5).bE -= 360.0F;
            }

            while (((EntityLiving)var5).bE < -180.0F) {
               ((EntityLiving)var5).bE += 360.0F;
            }
         } else if (var5 instanceof hz) {
            ((hz)var5).getNPC().l(RotationTrait.class).getPhysicalSession().n(var2);
         }
      } else {
         Location var6 = var1.getLocation(bPH);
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
      if (!bPo.contains(var3.getBukkitEntity().getType()) && (var3 instanceof EntityInsentient || var3 instanceof lQ)) {
         if (var3 instanceof EntityInsentient) {
            ((EntityInsentient)var3).J().a(var4, ((EntityInsentient)var3).ai(), ((EntityInsentient)var3).ac());

            while (((EntityLiving)var3).bE >= 180.0F) {
               ((EntityLiving)var3).bE -= 360.0F;
            }

            while (((EntityLiving)var3).bE < -180.0F) {
               ((EntityLiving)var3).bE += 360.0F;
            }
         } else if (var3 instanceof hz) {
            ((hz)var3).getNPC().l(RotationTrait.class).getPhysicalSession().l(var2);
         }
      } else if (var2 instanceof LivingEntity) {
         this.look(var1, ((LivingEntity)var2).getEyeLocation(), false, true);
      } else {
         this.look(var1, var2.getLocation(), false, true);
      }
   }

   @Override
   public void markPoseDirty(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      var2.aD().markDirty(bPt);
   }

   @Override
   public void mount(org.bukkit.entity.Entity var1, org.bukkit.entity.Entity var2) {
      Entity var3 = getHandle(var2);
      if (var3 != null) {
         var3.a(getHandle(var1), true, true);
      }
   }

   @Override
   public InventoryView openAnvilInventory(Player var1, Inventory var2, String var3) {
      EntityPlayer var4 = (EntityPlayer)a(var1);
      md var5 = new md(this, var4.nextContainerCounter(), var4.gK(), ContainerAccess.a(var4.A(), new BlockPosition(0, 0, 0)), var2);
      var5.setTitle(IChatMutableComponent.a(new a(var3 == null ? "" : var3)));
      var5.getBukkitView().setItem(0, var2.getItem(0));
      var5.getBukkitView().setItem(1, var2.getItem(1));
      var5.checkReachable = false;
      var4.g.b(new PacketPlayOutOpenWindow(var5.l, var5.a(), var5.getTitle()));
      var4.cn = var5;
      var4.a(var5);
      return var5.getBukkitView();
   }

   @Override
   public void playAnimation(lh var1, Player var2, Iterable<Player> var3) {
      mh.play(var1, var2, var3);
   }

   @Override
   public Runnable playerTicker(NPC var1, Player var2) {
      EntityPlayer var3 = (EntityPlayer)a(var2);
      return () -> {
         if (var2.isValid()) {
            var3.h();
         }
      };
   }

   @Override
   public void positionInteractionText(Player var1, org.bukkit.entity.Entity var2, org.bukkit.entity.Entity var3, double var4) {
      var4 += this.getRidingHeightOffset(var2, var3);
      sendPacket(
         var1,
         new ClientboundBundlePacket(
            List.of(new PacketPlayOutEntityMetadata(var2.getEntityId(), List.of(new Item(bPL, 0.05F).e(), new Item(bPK, (float)var4).e())))
         )
      );
   }

   @Override
   public void registerEntityClass(Class<?> var1, Object var2) {
      if (bPz != null) {
         EntityTypes var3 = (EntityTypes)var2;
         Class var4 = var1;

         while ((var4 = var4.getSuperclass()) != null && Entity.class.isAssignableFrom(var4)) {
            MinecraftKey var5 = bPz.getKey(var3);
            if (var5 != null && var3 != null) {
               int var6 = bPz.getId(var3);
               bPz.put(var6, var5, var3);
               return;
            }
         }

         throw new IllegalArgumentException(bQp + var1.toString());
      }
   }

   private void a(CommandManager var1, Class<? extends Trait> var2) {
      NexusCoreAPI.iq().b(TraitInfo.x(var2));
      var1.d(var2);
   }

   @Override
   public void remove(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      if (!var2.eh()) {
         var2.a(RemovalReason.b);
      }
   }

   @Override
   public void removeFromServerPlayerList(Player var1) {
      EntityPlayer var2 = (EntityPlayer)a(var1);
      ((CraftServer)Bukkit.getServer()).getHandle().k.remove(var2);
   }

   @Override
   public void removeFromWorld(org.bukkit.entity.Entity var1) {
      Preconditions.checkNotNull(var1);
      Entity var2 = getHandle(var1);
      ((WorldServer)var2.ao()).p().a(var2);
   }

   @Override
   public void removeHookIfNecessary(FishHook var1) {
      EntityFishingHook var2 = (EntityFishingHook)getHandle(var1);
      Entity var3 = var2.k();
      if (var3 != null) {
         NPC var4 = NexusCoreAPI.il().e(var3.getBukkitEntity());
         if (var4 != null && var4.nt()) {
            var2.o = null;
            var2.getBukkitEntity().remove();
         }
      }
   }

   @Override
   public void replaceTrackerEntry(org.bukkit.entity.Entity var1) {
      Entity var2 = getHandle(var1);
      PlayerChunkMap var3 = ((WorldServer)var2.ao()).p().a;
      if (SpigotUtil.oF()) {
         try {
            WorldServer var13 = (WorldServer)getHandle(var1).ao();
            EntityTracker var12 = b(var2);
            if (var12 == null) {
               return;
            }

            NexusEntityTracker var14 = new NexusEntityTracker(var13.p().a, var12);
            NexusEntityTracker.a(var12, var14);

            try {
               bPC.invoke((Entity)var2, (NexusEntityTracker)var14);
            } catch (Throwable var9) {
               var9.printStackTrace();
            }
         } catch (Exception var10) {
            var10.printStackTrace();
         }
      } else {
         EntityTracker var4 = (EntityTracker)var3.G.get(var1.getEntityId());
         if (var4 != null) {
            var4.a();
            NexusEntityTracker var5 = new NexusEntityTracker(var3, var4);

            for (MethodHandle var7 : bQi) {
               try {
                  var7.invoke((Entity)var2, (NexusEntityTracker)var5);
               } catch (Throwable var11) {
                  var11.printStackTrace();
               }
            }

            var3.G.put(var1.getEntityId(), var5);
         }
      }
   }

   @Override
   public void sendCameraPacket(Player var1, org.bukkit.entity.Entity var2) {
      sendPacket(var1, new PacketPlayOutCamera(getHandle(var2)));
   }

   @Override
   public void sendComponent(Player var1, Object var2) {
      ((EntityPlayer)a(var1)).a((IChatBaseComponent)var2);
   }

   @Override
   public void sendPositionUpdate(org.bukkit.entity.Entity var1, Iterable<Player> var2, boolean var3, Float var4, Float var5, Float var6) {
      List var7 = getPositionUpdate(var1, var3, var4, var5, var6);

      for (Player var9 : var2) {
         sendPackets(var9, var7);
      }
   }

   @Override
   public boolean sendTabListAdd(Player var1, Player var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      EntityPlayer var3 = ((CraftPlayer)var2).getHandle();
      ClientboundPlayerInfoUpdatePacket var4 = ClientboundPlayerInfoUpdatePacket.a(Arrays.asList(var3));
      boolean var5 = var3 instanceof hz ? !((hz)var3).getNPC().nx() : true;
      b var6 = new b(
         var3.cY(),
         var3.gI(),
         var5,
         var3.g.k(),
         var3.h.b(),
         (IChatBaseComponent)(var5 ? var3.Q() : IChatBaseComponent.i()),
         false,
         var3.listOrder,
         var3.ac() == null ? null : var3.ac().a()
      );

      try {
         bPX.invoke((ClientboundPlayerInfoUpdatePacket)var4, (ArrayList)Lists.newArrayList(new b[]{var6}));
      } catch (Throwable var8) {
         var8.printStackTrace();
      }

      sendPacket(var1, var4);
      return true;
   }

   @Override
   public void sendTabListRemove(Player var1, Collection<Player> var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      sendPacket(var1, new ClientboundPlayerInfoRemovePacket(var2.stream().map(OfflinePlayer::getUniqueId).collect(Collectors.toList())));
   }

   @Override
   public void sendTeamPacket(Player var1, Team var2, int var3) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      if (bQh == null) {
         bQh = lc.c(var2.getClass(), bQq);
      }

      try {
         ScoreboardTeam var4 = (ScoreboardTeam)bQh.invoke((Team)var2);
         if (var3 == 1) {
            sendPacket(var1, PacketPlayOutScoreboardTeam.a(var4));
         } else {
            sendPacket(var1, PacketPlayOutScoreboardTeam.a(var4, var3 == 0));
         }
      } catch (Throwable var5) {
         var5.printStackTrace();
      }
   }

   @Override
   public void setAggressive(org.bukkit.entity.Entity var1, boolean var2) {
      Entity var3 = getHandle(var1);
      if (var3 instanceof EntityInsentient) {
         ((EntityInsentient)var3).w(var2);
      }
   }

   @Override
   public void setAllayDancing(org.bukkit.entity.Entity var1, boolean var2) {
      Allay var3 = (Allay)getHandle(var1);
      var3.x(var2);
   }

   @Override
   public void setArmadilloState(org.bukkit.entity.Entity var1, jZ var2) {
      net.minecraft.world.entity.animal.armadillo.Armadillo.a var3 = net.minecraft.world.entity.animal.armadillo.Armadillo.a.a;
      switch (var2) {
         case IDLE:
            var3 = net.minecraft.world.entity.animal.armadillo.Armadillo.a.a;
            break;
         case ROLLING_UP:
            var3 = net.minecraft.world.entity.animal.armadillo.Armadillo.a.b;
            break;
         case ROLLING_OUT:
            var3 = net.minecraft.world.entity.animal.armadillo.Armadillo.a.d;
            break;
         case SCARED:
            var3 = net.minecraft.world.entity.animal.armadillo.Armadillo.a.c;
      }

      ((Armadillo)getHandle(var1)).a(var3);
   }

   @Override
   public void setBodyYaw(org.bukkit.entity.Entity var1, float var2) {
      Entity var3 = getHandle(var1);
      if (var3 instanceof EntityLiving) {
         ((EntityLiving)var3).bD = var2;
      }

      var3.s(var2);
      var3.v(var2);
   }

   @Override
   public void setBoundingBox(org.bukkit.entity.Entity var1, BoundingBox var2) {
      getHandle(var1).a(lU.convert(var2));
   }

   @Override
   public void setCamelPose(org.bukkit.entity.Entity var1, kb var2) {
      if (var1.getType() != EntityType.CAMEL) {
         throw new IllegalStateException();
      } else {
         Camel var3 = (Camel)getHandle(var1);
         switch (var2) {
            case STANDING:
               if (!var3.hr()) {
                  var3.hh();
               }

               return;
            case SITTING:
               if (!var3.hd()) {
                  var3.hg();
               }

               return;
            case PANIC:
               if (!var3.gM()) {
                  var3.hk();
               }

               return;
         }
      }
   }

   @Override
   public void setCustomName(org.bukkit.entity.Entity var1, Object var2, String var3) {
      getHandle(var1).b((IChatBaseComponent)var2);
   }

   @Override
   public void setDestination(org.bukkit.entity.Entity var1, double var2, double var4, double var6, float var8) {
      Entity var9 = getHandle(var1);
      if (var9 != null) {
         lQ var10 = lQ.from(var9);
         if (var10 != null) {
            var10.getMoveControl().a(var2, var4, var6, var8);
         }
      }
   }

   @Override
   public void setDimensions(org.bukkit.entity.Entity var1, EntityDim var2) {
      setSize(getHandle(var1), EntitySize.c(var2.width, var2.height));
   }

   @Override
   public void setEndermanAngry(Enderman var1, boolean var2) {
      if (bPv != null) {
         a(var1).aD().a(bPv, var2);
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
      if (var1 instanceof LivingEntity) {
         ((EntityLiving)getHandle(var1)).r(lp.o(var2));
      }
   }

   @Override
   public void setLocationDirectly(org.bukkit.entity.Entity var1, Location var2) {
      if (!SpigotUtil.oF() || var2.getWorld() == var1.getWorld() && NexusCoreAPI.in().k(var2) && NexusCoreAPI.in().i(var1)) {
         getHandle(var1).b(var2.getX(), var2.getY(), var2.getZ(), var2.getYaw(), var2.getPitch());
      } else {
         SpigotUtil.a(var1, var2);
      }
   }

   @Override
   public void setLyingDown(org.bukkit.entity.Entity var1, boolean var2) {
      ((EntityCat)getHandle(var1)).A(var2);
   }

   @Override
   public void setMannequinDescription(org.bukkit.entity.Entity var1, Object var2) {
      ((Mannequin)getHandle(var1)).a((IChatBaseComponent)var2);
   }

   @Override
   public void setNavigationTarget(org.bukkit.entity.Entity var1, org.bukkit.entity.Entity var2, float var3) {
      getNavigation(var1).a(getHandle(var2), var3);
   }

   @Override
   public void setNavigationType(org.bukkit.entity.Entity var1, ld var2) {
      if (getHandle(var1) instanceof EntityInsentient var4) {
         switch (var2) {
            case GROUND:
               try {
                  bPy.invoke((EntityInsentient)var4, (Navigation)(new Navigation(var4, var4.ao())));
               } catch (Throwable var7) {
                  var7.printStackTrace();
               }
               break;
            case WALL_CLIMB:
               try {
                  bPy.invoke((EntityInsentient)var4, (NavigationSpider)(new NavigationSpider(var4, var4.ao())));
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
      var3.g(var2);
      if (var3 instanceof EntityInsentient && var1 instanceof hz) {
         EntityInsentient var4 = (EntityInsentient)var3;
         NPC var5 = ((hz)var1).getNPC();
         if (var4.K() instanceof ControllerMoveFlying && !var5.mU().has(bQr)) {
            try {
               if (var2) {
                  boolean var6 = (boolean)bPF.invoke((ControllerMove)var4.K());
                  bPG.invoke((ControllerMove)var4.K(), (boolean)true);
                  var5.mU().a(bQr, var6);
               } else if (var5.mU().has(bQr)) {
                  bPG.invoke((ControllerMove)var4.K(), (Object)var5.mU().l1(bQr));
                  var5.mU().n0(bQr);
               }
            } catch (Throwable var7) {
               var7.printStackTrace();
            }
         }
      }
   }

   @Override
   public void setOpWithoutSaving(Player var1, boolean var2) {
      if (var1.isOp() != var2) {
         EntityPlayer var3 = ((CraftPlayer)var1).getHandle();
         NameAndId var4 = new NameAndId(((CraftPlayer)var1).getProfile());
         DedicatedPlayerList var5 = ((CraftServer)var1.getServer()).getHandle();
         DedicatedServer var6 = var5.b();
         OpList var7 = var5.k();
         if (var2) {
            var7.a(new OpListEntry(var4, var6.b(var4), var7.b(var4)));
         } else {
            var7.a(var4);
         }

         var5.d(var3);
      }
   }

   @Override
   public void setPandaSitting(org.bukkit.entity.Entity var1, boolean var2) {
      ((EntityPanda)getHandle(var1)).x(var2);
   }

   @Override
   public void setPeekShulker(org.bukkit.entity.Entity var1, int var2) {
      ((EntityShulker)getHandle(var1)).a(var2);
   }

   @Override
   public void setPiglinDancing(org.bukkit.entity.Entity var1, boolean var2) {
      if (getHandle(var1) instanceof EntityPiglin) {
         ((EntityPiglin)getHandle(var1)).y(var2);
      }
   }

   @Override
   public void setPitch(org.bukkit.entity.Entity var1, float var2) {
      getHandle(var1).w(var2);
   }

   @Override
   public void setPolarBearRearing(org.bukkit.entity.Entity var1, boolean var2) {
      ((EntityPolarBear)getHandle(var1)).x(var2);
   }

   @Override
   public void setPose(org.bukkit.entity.Entity var1, iD var2) {
      Entity var3 = getHandle(var1);
      EntityPose var4 = EntityPose.valueOf(var2.name());
      if (var3 instanceof EntityPlayer var5) {
         boolean var6 = var4 == EntityPose.b;
         if (var6 != var5.gj()) {
            if (var6) {
               var5.gS();
            } else {
               var5.fK();
            }
         }

         boolean var7 = var4 == EntityPose.e;
         if (var7 != var5.fW()) {
            var5.c(4, var7);
         }
      }

      if (var3.aF() != var4) {
         var3.c(var4);
         var3.aD().markDirty(bPt);
      }
   }

   @Override
   public void sendTeamPacket(Player var1, String var2, Collection<String> var3, ChatColor var4, boolean var5, boolean var6, int var7) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Scoreboard var8 = new Scoreboard();
      ScoreboardTeam var9 = new ScoreboardTeam(var8, var2);
      var9.h().addAll(var3);
      if (var4 != null) {
         var9.a(EnumChatFormat.valueOf(var4.name()));
      }

      var9.a(var5 ? EnumNameTagVisibility.a : EnumNameTagVisibility.b);
      var9.a(var6 ? EnumTeamPush.a : EnumTeamPush.b);
      sendPacket(var1, var7 == 1 ? PacketPlayOutScoreboardTeam.a(var9) : PacketPlayOutScoreboardTeam.a(var9, var7 == 0));
   }

   @Override
   public void sendEntityPose(org.bukkit.entity.Entity var1, iD var2, Player var3) {
      Entity var4 = getHandle(var1);
      EntityPose var5 = EntityPose.valueOf(var2.name());
      List var6 = var4.aD().c();
      ArrayList var8 = var6 == null ? new ArrayList() : new ArrayList(var6);
      var8.removeIf(var0 -> var0.a() == bPt.a());
      var8.add(new Item(bPt, var5).e());
      if (var4 instanceof EntityLiving) {
         var8.removeIf(var0 -> var0.a() == EntityLiving.cd.a());
         float var7 = var5 == EntityPose.h ? 0.0F : Math.max(1.0F, ((EntityLiving)var4).eZ());
         var8.add(new Item(EntityLiving.cd, var7).e());
      }

      sendPacket(var3, new PacketPlayOutEntityMetadata(var4.aA(), var8));
   }

   @Override
   public void sendSittingPacket(org.bukkit.entity.Entity var1, Location var2, Player var3, boolean var4) {
      TextDisplay var5 = bPI.get(var1.getUniqueId());
      if (!var4) {
         if (var5 != null) {
            sendPacket(var3, new PacketPlayOutEntityDestroy(new int[]{var5.aA()}));
         }
      } else {
         WorldServer var6 = ((CraftWorld)var2.getWorld()).getHandle();
         if (var5 == null || var5.ao() != var6) {
            var5 = new TextDisplay(EntityTypes.bD, var6);
            bPI.put(var1.getUniqueId(), var5);
         }

         var5.a_(var2.getX(), var2.getY(), var2.getZ());
         var5.aS = ImmutableList.of(getHandle(var1));
         sendPacket(var3, new PacketPlayOutSpawnEntity(var5.aA(), var5.cY(), var2.getX(), var2.getY(), var2.getZ(), 0.0F, 0.0F, var5.ay(), 0, Vec3D.c, 0.0));
         sendPacket(var3, new PacketPlayOutMount(var5));
      }
   }

   @Override
   public void destroySittingVehicle(org.bukkit.entity.Entity var1) {
      bPI.remove(var1.getUniqueId());
   }

   @Override
   public void sendVirtualTextDisplay(org.bukkit.entity.Entity var1, Player var2, UUID var3, le var4) {
      WorldServer var5 = ((CraftWorld)var1.getWorld()).getHandle();
      TextDisplay var6 = bPJ.get(var3);
      if (var6 == null || var6.ao() != var5) {
         var6 = new TextDisplay(EntityTypes.bD, var5);
         bPJ.put(var3, var6);
      }

      Location var7 = var1.getLocation();
      var6.a_(var7.getX(), var7.getY(), var7.getZ());
      a(var6, var4);
      sendPacket(var2, new PacketPlayOutSpawnEntity(var6.aA(), var3, var7.getX(), var7.getY(), var7.getZ(), 0.0F, 0.0F, var6.ay(), 0, Vec3D.c, 0.0));
      a(var2, var6);
      Entity var8 = getHandle(var1);
      TextDisplay var9 = new TextDisplay(EntityTypes.bD, var5);
      var9.e(var8.aA());
      var9.aS = ImmutableList.builder().addAll(var8.dn()).add(var6).build();
      sendPacket(var2, new PacketPlayOutMount(var9));
   }

   @Override
   public void updateVirtualTextDisplay(Player var1, UUID var2, le var3) {
      TextDisplay var4 = bPJ.get(var2);
      if (var4 != null) {
         a(var4, var3);
         a(var1, var4);
      }
   }

   @Override
   public void destroyVirtualTextDisplay(org.bukkit.entity.Entity var1, Player var2, UUID var3) {
      TextDisplay var4 = bPJ.get(var3);
      if (var4 != null) {
         sendPacket(var2, new PacketPlayOutEntityDestroy(new int[]{var4.aA()}));
      }

      if (var1 != null && var1.isValid()) {
         sendPacket(var2, new PacketPlayOutMount(getHandle(var1)));
      }
   }

   @Override
   public void forgetVirtualTextDisplay(UUID var1) {
      bPJ.remove(var1);
   }

   private static void a(TextDisplay var0, le var1) {
      var0.a(CraftChatMessage.fromStringOrEmpty(var1.sH()));
      var0.a(BillboardConstraints.valueOf(var1.sI()));
      var0.b(var1.sL());
      var0.c(var1.sN());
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

      var0.d(var2);
      var0.aD().a(TextDisplay.aX, var1.sM());
      var0.aD().a(TextDisplay.aY, var1.sO());
      var0.a(new Transformation(new Vector3f(0.0F, var1.sR(), 0.0F), new Quaternionf(), new Vector3f(var1.sQ(), var1.sQ(), var1.sQ()), new Quaternionf()));
   }

   private static void a(Player var0, TextDisplay var1) {
      List var2 = var1.aD().c();
      sendPacket(var0, new PacketPlayOutEntityMetadata(var1.aA(), var2 == null ? List.of() : var2));
   }

   @Override
   public void refreshEntityForPlayer(org.bukkit.entity.Entity var1, Player var2) {
      Entity var3 = getHandle(var1);
      EntityTracker var4 = SpigotUtil.oF() ? b(var3) : (EntityTracker)((WorldServer)var3.ao()).p().a.G.get(var3.aA());
      if (var4 != null) {
         try {
            EntityPlayer var5 = (EntityPlayer)a(var2);
            var4.a(var5);
            NexusCoreAPI.in().a(var1, () -> {
               if (var1.isValid() && var2.isOnline()) {
                  Entity var2x = getHandle(var1);
                  EntityTracker var3x = SpigotUtil.oF() ? b(var2x) : (EntityTracker)((WorldServer)var2x.ao()).p().a.G.get(var2x.aA());
                  if (var3x != null) {
                     var3x.b((EntityPlayer)a(var2));
                  }
               }
            }, 1L);
         } catch (Throwable var6) {
            var6.printStackTrace();
         }
      }
   }

   @Override
   public void setProfile(SkullMeta var1, GameProfile var2) {
      if (bQd == null) {
         bQd = lc.a(var1.getClass(), bQs, true, GameProfile.class);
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
         lQ var3 = lQ.from(var2);
         if (var3 != null) {
            var3.getJumpControl().a();
         }

         if (var2 instanceof EntityLiving) {
            ((EntityLiving)var2).t(true);
         }
      }
   }

   @Override
   public void setSitting(Ocelot var1, boolean var2) {
      this.setSneaking(var1, var2);
   }

   @Override
   public void setSitting(Tameable var1, boolean var2) {
      ((EntityTameableAnimal)a(var1)).y(var2);
   }

   @Override
   public void setSneaking(org.bukkit.entity.Entity var1, boolean var2) {
      if (var1 instanceof Player) {
         ((Player)var1).setSneaking(var2);
      }

      EntityPose var3 = var2 ? EntityPose.f : EntityPose.a;
      getHandle(var1).c(var3);
   }

   @Override
   public void setSnifferState(org.bukkit.entity.Entity var1, kd var2) {
      Sniffer var3 = (Sniffer)getHandle(var1);
      var3.a(State.valueOf(var2.name()));
   }

   @Override
   public void setStepHeight(org.bukkit.entity.Entity var1, float var2) {
      Entity var3 = getHandle(var1);
      if (var3 instanceof EntityLiving) {
         ((EntityLiving)var3).h(GenericAttributes.D).a(var2);
      }
   }

   @Override
   public void setTextDisplayComponent(org.bukkit.entity.Entity var1, Object var2) {
      TextDisplay var3 = (TextDisplay)getHandle(var1);
      var3.a((IChatBaseComponent)var2);
   }

   @Override
   public void setVerticalMovement(org.bukkit.entity.Entity var1, double var2) {
      if (var1.getType().isAlive()) {
         EntityLiving var4 = a((LivingEntity)var1);
         var4.bN = (float)var2;
      }
   }

   @Override
   public void setWardenPose(org.bukkit.entity.Entity var1, Object var2) {
      Warden var3 = (Warden)getHandle(var1);
      if (var2 == Pose.DIGGING) {
         if (var3.d(EntityPose.o)) {
            return;
         }

         var3.c(EntityPose.o);
         var3.a(SoundEffects.Fd, 5.0F, 1.0F);
      } else if (var2 == Pose.EMERGING) {
         if (var3.d(EntityPose.n)) {
            return;
         }

         var3.c(EntityPose.n);
         var3.a(SoundEffects.Fe, 5.0F, 1.0F);
         NexusCoreAPI.in().a(var1, () -> {
            if (var3.d(EntityPose.n)) {
               var3.c(EntityPose.a);
            }
         }, 134L);
      } else if (var2 == Pose.ROARING) {
         if (var3.d(EntityPose.l)) {
            return;
         }

         var3.c(EntityPose.l);
         var3.a(SoundEffects.Fm, 3.0F, 1.0F);
         NexusCoreAPI.in().a(var1, () -> {
            if (var3.d(EntityPose.l)) {
               var3.c(EntityPose.a);
            }
         }, 84L);
      } else {
         var3.c(EntityPose.a);
      }
   }

   @Override
   public boolean shouldJump(org.bukkit.entity.Entity var1) {
      if (bPM != null && var1 instanceof LivingEntity) {
         try {
            return (boolean)bPM.invoke((Entity)getHandle(var1));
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
      if (bPz != null) {
         try {
            bPA.invoke((Void)null, (RegistryMaterials)bPz.get());
         } catch (Throwable var2) {
         }
      }
   }

   @Override
   public void sleep(Player var1, boolean var2) {
      a(var1).c(var2 ? EntityPose.c : EntityPose.a);
   }

   @Override
   public void trySwim(org.bukkit.entity.Entity var1) {
      this.trySwim(var1, 0.04F);
   }

   @Override
   public void trySwim(org.bukkit.entity.Entity var1, float var2) {
      Entity var3 = getHandle(var1);
      if (var3 != null) {
         if (bQb.nextFloat() <= 0.85F && var3.by()) {
            var3.m(var3.dN().g, var3.dN().h + var2, var3.dN().i);
         }
      }
   }

   @Override
   public void updateInventoryTitle(Player var1, SpigotUtil$InventoryViewAPI var2, String var3) {
      EntityPlayer var4 = (EntityPlayer)a(var1);
      Containers var5 = null;
      switch (var2.oH().getType()) {
         case ANVIL:
            var5 = Containers.i;
            break;
         case BARREL:
            var5 = Containers.c;
            break;
         case BEACON:
            var5 = Containers.j;
            break;
         case BLAST_FURNACE:
            var5 = Containers.k;
            break;
         case BREWING:
            var5 = Containers.l;
            break;
         case CARTOGRAPHY:
            var5 = Containers.x;
            break;
         case CHEST:
            int var6 = var2.oH().getSize();
            if (var6 > 45) {
               var5 = Containers.f;
            } else if (var6 > 36) {
               var5 = Containers.e;
            } else if (var6 > 27) {
               var5 = Containers.d;
            } else if (var6 > 18) {
               var5 = Containers.c;
            } else if (var6 > 9) {
               var5 = Containers.b;
            } else {
               var5 = Containers.a;
            }
            break;
         case PLAYER:
         case CRAFTING:
         case CREATIVE:
            return;
         case DISPENSER:
         case DROPPER:
            var5 = Containers.g;
            break;
         case ENCHANTING:
            var5 = Containers.n;
            break;
         case ENDER_CHEST:
            var5 = Containers.c;
            break;
         case FURNACE:
            var5 = Containers.o;
            break;
         case GRINDSTONE:
            var5 = Containers.p;
            break;
         case HOPPER:
            var5 = Containers.q;
            break;
         case LECTERN:
            var5 = Containers.r;
            break;
         case LOOM:
            var5 = Containers.s;
            break;
         case MERCHANT:
            var5 = Containers.t;
            break;
         case SHULKER_BOX:
            var5 = Containers.u;
            break;
         case SMITHING:
            var5 = Containers.v;
            break;
         case SMITHING_NEW:
            var5 = Containers.v;
            break;
         case SMOKER:
            var5 = Containers.w;
            break;
         case STONECUTTER:
            var5 = Containers.y;
            break;
         case WORKBENCH:
            var5 = Containers.m;
            break;
         case CHISELED_BOOKSHELF:
         case CRAFTER:
         case JUKEBOX:
         case COMPOSTER:
            throw new IllegalStateException(bQt);
      }

      var4.g.b(new PacketPlayOutOpenWindow(var4.cn.l, var5, IChatMutableComponent.a(new a(var3))));
      var1.updateInventory();
   }

   @Override
   public void updateNavigationWorld(org.bukkit.entity.Entity var1, org.bukkit.World var2) {
      if (bPU != null) {
         Entity var3 = getHandle(var1);
         if (var3 != null && var3 instanceof EntityInsentient var4) {
            WorldServer var5 = ((CraftWorld)var2).getHandle();

            try {
               bPU.invoke((NavigationAbstract)var4.N(), (WorldServer)var5);
            } catch (Exception var7) {
               Messaging.a(bQu, var7.getMessage());
            } catch (Throwable var8) {
               var8.printStackTrace();
            }
         }
      }
   }

   @Override
   public void updatePathfindingRange(NPC var1, float var2) {
      if (var1.nv() && var1.jw().getType().isAlive()) {
         EntityLiving var3 = a((LivingEntity)var1.jw());
         if (var3 instanceof lQ) {
            ((lQ)var3).updatePathfindingRange(var2);
         } else if (bPT != null) {
            NavigationAbstract var4 = ((EntityInsentient)var3).N();
            AttributeModifiable var5 = var3.h(GenericAttributes.o);
            var5.a(var2);
            int var6 = MathHelper.c(var3.j(GenericAttributes.o) * 16.0);

            try {
               bPT.invoke((NavigationAbstract)var4, (Object)(Object)bPR.invoke((NavigationAbstract)var4, (int)var6));
            } catch (Throwable var8) {
               var8.printStackTrace();
            }
         }
      }
   }

   public static void callNPCMoveEvent(NPC var0, Entity var1) {
      if (NPCMoveEvent.getHandlerList().getRegisteredListeners().length != 0) {
         if (var1.Y != var1.dP() || var1.Z != var1.dR() || var1.aa != var1.dV() || var1.ab != var1.ec() || var1.ac != var1.ee()) {
            Location var2 = new Location(var1.ao().getWorld(), var1.Y, var1.Z, var1.aa, var1.ab, var1.ac);
            Location var3 = new Location(var1.ao().getWorld(), var1.dP(), var1.dR(), var1.dV(), var1.ec(), var1.ee());
            NPCMoveEvent var4 = new NPCMoveEvent(var0, var2, var3.clone());
            Bukkit.getPluginManager().callEvent(var4);
            if (var4.isCancelled()) {
               Location var5 = var4.lt();
               var1.a(var5.getX(), var5.getY(), var5.getZ(), var5.getYaw(), var5.getPitch());
            } else if (!var3.equals(var4.lu())) {
               var1.a(var4.lu().getX(), var4.lu().getY(), var4.lu().getZ(), var4.lu().getYaw(), var4.lu().getPitch());
            }
         }
      }
   }

   public static void checkAndUpdateHeight(EntityLiving var0, DataWatcherObject<?> var1, Consumer<DataWatcherObject<?>> var2) {
      EntitySize var3;
      try {
         var3 = (EntitySize)bQe.invoke((EntityLiving)var0);
      } catch (Throwable var6) {
         var6.printStackTrace();
         return;
      }

      float var4 = var3.a();
      float var5 = var3.b();
      var2.accept(var1);
      if (var4 != var3.a() || var3.b() != var5) {
         var0.a_(var0.dP() - 0.01, var0.dR(), var0.dV() - 0.01);
         var0.a_(var0.dP() + 0.01, var0.dR(), var0.dV() + 0.01);
      }
   }

   public static void clearGoals(NPC var0, PathfinderGoalSelector... var1) {
      if (var1 != null) {
         int var2 = 0;

         for (PathfinderGoalSelector var6 : var1) {
            try {
               Set var7 = var6.b();
               if (var7.isEmpty()) {
                  continue;
               }

               var0.mU().a(bQv + var2, Lists.newArrayList(var7));
               var7.clear();
            } catch (Exception var8) {
               Messaging.a(bQw, var8.getLocalizedMessage());
            } catch (Throwable var9) {
               Messaging.a(bQw, var9.getLocalizedMessage());
            }

            var2++;
         }
      }
   }

   private static Object a(NBTBase var0) {
      switch (var0.b()) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
            return ((NBTNumber)var0).m();
         case 7:
            return ((NBTTagByteArray)var0).e();
         case 8:
            return ((NBTTagString)var0).p_().get();
         case 9:
            NBTTagList var6 = (NBTTagList)var0;
            ArrayList var7 = Lists.newArrayList(new Object[]{var6.size()});

            for (int var5 = 0; var5 < var6.size(); var5++) {
               var7.add(a(var6.c(var5)));
            }

            return var7;
         case 10:
            NBTTagCompound var1 = (NBTTagCompound)var0;
            HashMap var2 = Maps.newHashMapWithExpectedSize(var1.i());

            for (String var4 : var1.e()) {
               var2.put(var4, a(var1.a(var4)));
            }

            return var2;
         case 11:
            return ((NBTTagIntArray)var0).g();
         case 12:
            return ((NBTTagLongArray)var0).g();
         default:
            throw new IllegalArgumentException();
      }
   }

   public static Map<?, ?> getBehaviorMap(EntityLiving var0) {
      try {
         return (Map)bPn.invoke((BehaviorController)var0.ev());
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static Entity getHandle(org.bukkit.entity.Entity var0) {
      return !(var0 instanceof CraftEntity) ? null : ((CraftEntity)var0).getHandle();
   }

   public static EntityLiving a(LivingEntity var0) {
      return (EntityLiving)getHandle(var0);
   }

   private static EntityLiving a(Tameable var0) {
      return (EntityLiving)getHandle(var0);
   }

   public static NavigationAbstract getNavigation(org.bukkit.entity.Entity var0) {
      Entity var1 = getHandle(var0);
      return var1 instanceof EntityInsentient ? ((EntityInsentient)var1).N() : (var1 instanceof lQ ? ((lQ)var1).getNavigation() : null);
   }

   public static PathEntity a(NavigationAbstract var0) {
      try {
         return var0 instanceof lJ ? ((lJ)var0).getPathEntity() : (PathEntity)bPS.invoke((NavigationAbstract)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static List<Packet<?>> getPositionUpdate(org.bukkit.entity.Entity var0, boolean var1, Float var2, Float var3, Float var4) {
      Entity var5 = getHandle(var0);
      if (var2 == null) {
         var2 = var5.ec();
      }

      if (var3 == null) {
         var3 = var5.ee();
      }

      ArrayList var6 = new ArrayList();
      if (var1) {
         Object var7 = null;
         if (SpigotUtil.oF()) {
            var7 = b(var5);
         } else {
            var7 = (EntityTracker)((WorldServer)var5.ao()).p().a.G.get(var5.aA());
         }

         if (var7 == null) {
            Messaging.d(bQx, var0);
            return Collections.emptyList();
         }

         Object var8 = null;

         try {
            EntityTrackerEntry var9 = (EntityTrackerEntry)bQc.invoke((EntityTracker)var7);
            if (var9 == null) {
               Messaging.d(bQy, var0);
               return Collections.emptyList();
            }

            var8 = (VecDeltaCodec)bPY.invoke((EntityTrackerEntry)var9);
         } catch (Throwable var10) {
            var10.printStackTrace();
            return Collections.emptyList();
         }

         Vec3D var13 = var5.dJ();
         var6.add(
            new PacketPlayOutRelEntityMoveLook(
               var5.aA(),
               (short)var8.a(var13),
               (short)var8.b(var13),
               (short)var8.c(var13),
               (byte)(var2 * 256.0F / 360.0F),
               (byte)(var3 * 256.0F / 360.0F),
               var5.bc
            )
         );
      } else {
         var6.add(new PacketPlayOutEntityLook(var5.aA(), (byte)(var2 * 256.0F / 360.0F), (byte)(var3 * 256.0F / 360.0F), var5.bc));
      }

      if (var4 != null) {
         var6.add(new PacketPlayOutEntityHeadRotation(var5, (byte)(var4 * 256.0F / 360.0F)));
      }

      return var6;
   }

   public static EntitySize getSize(Entity var0) {
      try {
         return (EntitySize)bQe.invoke((Entity)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static SoundEffect getSoundEffect(NPC var0, SoundEffect var1, NPC$Metadata var2) {
      if (var0 == null) {
         return var1;
      } else {
         String var3 = var0.mU().a(var2);
         if (var3 == null) {
            return var1;
         } else {
            MinecraftKey var4 = MinecraftKey.c(var3);
            if (var4 == null) {
               return var1;
            } else {
               c var5 = (c)BuiltInRegistries.b.c(var4).orElse(null);
               if (var5 != null) {
                  return (SoundEffect)var5.a();
               } else {
                  return var3.contains(bQz) ? SoundEffect.a(var4) : var1;
               }
            }
         }
      }
   }

   private static EntityTracker b(Entity var0) {
      try {
         return (EntityTracker)bPB.invoke((Entity)var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static boolean isLeashed(NPC var0, Supplier<Boolean> var1, EntityInsentient var2) {
      return lc.a(var0, var1, () -> var2.o());
   }

   public static void markClientLoaded(PlayerConnection var0) {
      try {
         WAITING_FOR_RESPAWN.invoke((PlayerConnection)var0, (boolean)false);

         for (int var1 = 0; var1 <= 60; var1++) {
            var0.r();
         }
      } catch (Throwable var2) {
         var2.printStackTrace();
      }
   }

   public static void minecartItemLogic(EntityMinecartAbstract var0) {
      NPC var1 = ((hz)var0).getNPC();
      if (var1 != null) {
         int var2 = var1.mU().a(NPC$Metadata.MINECART_OFFSET, 0);
         if (var1.mU().b(NPC$Metadata.ITEM_ID)) {
            Material var3 = var1.mZ().get().getType();
            var0.a(Optional.of(((net.minecraft.world.level.block.Block)BuiltInRegistries.e.a(MinecraftKey.a(var3.getKey().toString()))).m()));
         } else {
            var0.a(Optional.empty());
         }

         var0.m(var2);
      }
   }

   public static boolean moveFish(NPC var0, EntityInsentient var1, Vec3D var2) {
      if (var0 == null || var0.ny()) {
         return false;
      } else if (var1.by() && !var0.jn().isNavigating()) {
         var1.a(!(var1 instanceof EntityDolphin) && !(var1 instanceof Axolotl) ? (var1 instanceof EntityTurtle ? 0.1F : 0.01F) : var1.fM(), var2);
         var1.a(EnumMoveType.a, var1.dN());
         var1.k(var1.dN().c(0.9));
         return true;
      } else {
         return false;
      }
   }

   public static void moveLogic(EntityLiving var0, Vec3D var1) {
      if (var0.dy() || var0.dx()) {
         double var2 = 0.08;
         boolean var4 = var0.dN().h <= 0.0;
         if (var4 && var0.d(MobEffects.B)) {
            var2 = 0.01;
            var0.an = 0.0;
         }

         Fluid var5 = var0.ao().b_(var0.dK());
         if ((var0.by() || var0.bN()) && !var0.a(var5)) {
            double var26 = var0.dR();
            if (var0.by()) {
               float var36 = var0.cA() ? 0.9F : 0.8F;
               float var38 = 0.02F;
               float var39 = (float)var0.i(GenericAttributes.H);
               if (!var0.aV()) {
                  var39 *= 0.5F;
               }

               if (var39 > 0.0F) {
                  var36 += (0.54600006F - var36) * var39;
                  var38 += (var0.fM() - var38) * var39;
               }

               if (var0.d(MobEffects.D)) {
                  var36 = 0.96F;
               }

               var0.a(var38, var1);
               var0.a(EnumMoveType.a, var0.dN());
               Vec3D var40 = var0.dN();
               if (var0.ad && var0.fl()) {
                  var40 = new Vec3D(var40.g, 0.2, var40.i);
               }

               var40 = var40.d(var36, 0.8F, var36);
               var0.k(var0.a(var2, var4, var40));
            } else {
               var0.a(0.02F, var1);
               var0.a(EnumMoveType.a, var0.dN());
               if (var0.b(TagsFluid.b) <= var0.dE()) {
                  var0.k(var0.dN().d(0.5, 0.8F, 0.5));
                  Vec3D var34 = var0.a(var2, var4, var0.dN());
                  var0.k(var34);
               } else {
                  var0.k(var0.dN().c(0.5));
               }

               if (var2 != 0.0) {
                  var0.k(var0.dN().b(0.0, -var2 / 4.0, 0.0));
               }
            }

            Vec3D var35 = var0.dN();
            if (var0.ad && var0.f(var35.g, var35.h + 0.6F - var0.dR() + var26, var35.i)) {
               var0.m(var35.g, 0.3F, var35.i);
            }
         } else if (var0.gj()) {
            Vec3D var6 = var0.dN();
            Vec3D var7 = var0.cj();
            float var8 = var0.ee() * (float) (Math.PI / 180.0);
            double var9 = Math.sqrt(var7.g * var7.g + var7.i * var7.i);
            double var11 = var6.i();
            double var15 = MathHelper.n(Math.cos(var8));
            var6 = var6.b(0.0, var2 * (-1.0 + var15 * 0.75), 0.0);
            if (var6.h < 0.0 && var9 > 0.0) {
               double var17 = var6.h * -0.1 * var15;
               var6 = var6.b(var7.g * var17 / var9, var17, var7.i * var17 / var9);
            }

            if (var8 < 0.0F && var9 > 0.0) {
               double var42 = var11 * -MathHelper.a(var8) * 0.04;
               var6 = var6.b(-var7.g * var42 / var9, var42 * 3.2, -var7.i * var42 / var9);
            }

            if (var9 > 0.0) {
               var6 = var6.b((var7.g / var9 * var11 - var6.g) * 0.1, 0.0, (var7.i / var9 * var11 - var6.i) * 0.1);
            }

            double var19 = var6.i();
            var0.k(var6.d(0.99, 0.98, 0.99));
            var0.a(EnumMoveType.a, var0.dN());
            if (var0.ad) {
               double var21 = var19 - var0.dN().i();
               float var23 = (float)(var21 * 10.0 - 3.0);
               if (var23 > 0.0F) {
                  var0.a((int)var8 > 4 ? var0.fj().b() : var0.fj().a(), 1.0F, 1.0F);
                  var0.a(var0.en().n(), var8);
               }
            }
         } else {
            BlockPosition var25 = var0.bf();
            float var27 = var0.aV() ? var0.ao().a_(var25).b().g() : 1.0F;
            float var28 = var27 * 0.91F;
            var0.a(var0.aV() ? var0.fM() * (0.21600002F / (var27 * var27 * var27)) : (var0.dl() instanceof Player ? var0.fM() * 0.1F : 0.02F), var1);
            if (var0.fl()) {
               Vec3D var29 = var0.dN();
               var0.l();
               double var10 = MathHelper.a(var29.g, -0.15, 0.15);
               double var12 = MathHelper.a(var29.i, -0.15, 0.15);
               double var14 = Math.max(var29.h, -0.15);
               if (var14 < 0.0 && !var0.dL().a(Blocks.oP) && var0.gi() && var0 instanceof Player) {
                  var14 = 0.0;
               }

               var29 = new Vec3D(var10, var14, var12);
               var0.k(var29);
            }

            var0.a(EnumMoveType.a, var0.dN());
            Vec3D var31 = var0.dN();
            if ((var0.ad || lc.shouldJump(var0.getBukkitEntity())) && (var0.fl() || var0.dL().a(Blocks.rP) && PowderSnowBlock.a(var0))) {
               var31 = new Vec3D(var31.g, 0.2, var31.i);
            }

            double var32 = var31.h;
            MobEffect var37 = var0.e(MobEffects.y);
            if (var37 != null) {
               var32 += (0.05 * (var37.e() + 1) - var31.h) * 0.2;
            } else if (!var0.ao().B_() || var0.ao().H(var25)) {
               var32 -= var2;
            } else if (var0.dR() > var0.ao().K_()) {
               var32 = -0.1;
            } else {
               var32 = 0.0;
            }

            if (var0.eQ()) {
               var0.m(var31.g, var32, var31.i);
            } else {
               float var13 = var0 instanceof EntityBird ? var28 : 0.98F;
               var0.m(var31.g * var28, var32 * var13, var31.i * var28);
            }
         }
      }
   }

   public static void resetPuffTicks(EntityPufferFish var0) {
      try {
         bQa.invoke((EntityPufferFish)var0, (int)0);
         bPZ.invoke((EntityPufferFish)var0, (int)0);
      } catch (Throwable var2) {
         var2.printStackTrace();
      }
   }

   public static void restoreGoals(NPC var0, PathfinderGoalSelector... var1) {
      if (var1 != null) {
         int var2 = 0;

         for (PathfinderGoalSelector var6 : var1) {
            try {
               Set var7 = var6.b();
               var7.clear();
               Collection var8 = var0.mU().l1(bQv + var2);
               if (var8 != null) {
                  var7.addAll(var8);
               }
            } catch (Exception var9) {
               Messaging.a(bQA, var9.getLocalizedMessage());
            } catch (Throwable var10) {
               Messaging.a(bQA, var10.getLocalizedMessage());
            }

            var2++;
         }
      }
   }

   public static void sendPacket(Player var0, Packet<?> var1) {
      if (var1 != null) {
         ((EntityPlayer)a(var0)).g.b(var1);
      }
   }

   public static void sendPackets(Player var0, Iterable<Packet<?>> var1) {
      if (var1 != null) {
         for (Packet var3 : var1) {
            ((EntityPlayer)a(var0)).g.b(var3);
         }
      }
   }

   public static void setAttribute(EntityLiving var0, Holder<AttributeBase> var1, double var2) {
      AttributeModifiable var4 = var0.h(var1);
      if (var4 == null) {
         try {
            AttributeProvider var5 = (AttributeProvider)bPm.invoke((AttributeMapBase)var0.fw());
            HashMap var6 = Maps.newHashMap((Map)bPk.invoke((AttributeProvider)var5));
            var6.put(var1, new AttributeModifiable(var1, var0x -> {
               throw new UnsupportedOperationException(bQC);
            }));
            bPl.invoke((AttributeProvider)var5, (ImmutableMap)ImmutableMap.copyOf(var6));
         } catch (Throwable var7) {
            var7.printStackTrace();
         }

         var4 = var0.h(var1);
      }

      var4.a(var2);
   }

   public static void setBukkitEntity(Entity var0, CraftEntity var1) {
      try {
         bPq.invoke((Entity)var0, (CraftEntity)var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   public static void setFallingBlockState(EntityFallingBlock var0, IBlockData var1) {
      try {
         bPD.invoke((EntityFallingBlock)var0, (IBlockData)var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   public static void setLife(EntityFishingHook var0, int var1) {
      try {
         bPE.invoke((EntityFishingHook)var0, (int)var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   public static void setLookControl(EntityInsentient var0, ControllerLook var1) {
      try {
         bPN.invoke((EntityInsentient)var0, (ControllerLook)var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   public static void setNotInSchool(EntityFish var0) {
      try {
         if (bPx != null) {
            bPx.invoke((EntityFish)var0, (int)2);
         }
      } catch (Throwable var2) {
         var2.printStackTrace();
      }
   }

   public static void setProfile(EntityHumanNPC var0, Object var1) {
      if (bPW != null) {
         try {
            bPW.invoke((EntityHumanNPC)var0, (Object)var1);
         } catch (Throwable var3) {
            var3.printStackTrace();
         }
      }
   }

   public static void setScuteTime(Entity var0, int var1) {
      if (bPj != null) {
         try {
            bPj.invoke((Entity)var0, (int)var1);
         } catch (Throwable var3) {
            var3.printStackTrace();
         }
      }
   }

   public static void setSize(Entity var0, boolean var1) {
      try {
         if (var0 instanceof EntityLiving) {
            AttributeMapBase var2 = ((EntityLiving)var0).fw();
            if (var2.b(GenericAttributes.A) && Math.abs(var2.c(GenericAttributes.A) - 1.0) > 0.01) {
               return;
            }
         }

         EntitySize var8 = (EntitySize)bQe.invoke((Entity)var0);
         EntityPose var3 = var0.aF();
         EntitySize var4 = var0.a(var3);
         bQf.invoke((Entity)var0, (EntitySize)var4);
         bPw.invoke((Entity)var0, (float)var0.ay().n().c());
         if (var4.a() < var8.a()) {
         }

         AxisAlignedBB var5 = var0.dj();
         var0.a(new AxisAlignedBB(var5.a, var5.b, var5.c, var5.a + var4.a(), var5.b + var4.b(), var5.c + var4.a()));
         if (var4.a() > var8.a() && !var1 && !var0.ao().B_()) {
            float var6 = var8.a() - var4.a();
            var0.a(EnumMoveType.a, new Vec3D(var6, 0.0, var6));
         }
      } catch (Throwable var7) {
         var7.printStackTrace();
      }
   }

   public static void setSize(Entity var0, EntitySize var1) {
      try {
         bQf.invoke((Entity)var0, (EntitySize)var1);
         bPw.invoke((Entity)var0, (float)var0.ay().n().c());
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   public static Entity teleportAcrossWorld(Entity var0, TeleportTransition var1) {
      if (var0.eh()) {
         return null;
      } else {
         NPC var2 = ((hz)var0).getNPC();
         if (var2 == null) {
            return null;
         } else {
            var2.a(DespawnReason.PENDING_RESPAWN);
            var2.i(new Location(var1.b().getWorld(), var1.c().g, var1.c().h, var1.c().i, var1.e(), var1.f()));
            Entity var3 = ((CraftEntity)var2.jw()).getHandle();
            var3.k(var1.d());
            var3.bt = var0.bt;
            return var3;
         }
      }
   }

   public static void updateMinecraftAIState(NPC var0, EntityInsentient var1) {
      if (var0 != null) {
         if (var0.ny()) {
            restoreGoals(var0, var1.cs, var1.ct);
            if (var0.mU().has(bQB)) {
               try {
                  bPp.invoke((EntityInsentient)var1, (Object)var0.mU().l1(bQB));
               } catch (Throwable var5) {
                  var5.printStackTrace();
               }

               var0.mU().n0(bQB);
            }
         } else {
            clearGoals(var0, var1.cs, var1.ct);
            Map var2 = getBehaviorMap(var1);
            if (!var0.mU().has(bQB) || var2.size() > 0) {
               var0.mU().a(bQB, var1.ev());

               try {
                  bPp.invoke((EntityInsentient)var1, (BehaviorController)var1.ev().h());
               } catch (Throwable var4) {
                  var4.printStackTrace();
               }
            }
         }
      }
   }

   static {
      try {
         bPz = new CustomEntityRegistry(BuiltInRegistries.g);
         bPA = lc.b(BuiltInRegistries.class, bQY);
         bPA.invoke((CustomEntityRegistry)bPz);
      } catch (Throwable var1) {
         var1.printStackTrace();
         Messaging.a(bQZ, var1.getMessage());
      }
   }
}
