/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.GameProfileRepository
 *  com.mojang.authlib.HttpAuthenticationService
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  com.mojang.authlib.minecraft.client.MinecraftClient
 *  com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService
 *  com.mojang.authlib.yggdrasil.response.MinecraftProfilePropertiesResponse
 *  com.mojang.math.Transformation
 *  com.mojang.util.UndashedUuid
 *  net.minecraft.EnumChatFormat
 *  net.minecraft.core.BlockPosition
 *  net.minecraft.core.Holder
 *  net.minecraft.core.Holder$c
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTNumber
 *  net.minecraft.nbt.NBTTagByteArray
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagIntArray
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagLongArray
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.chat.ComponentContents
 *  net.minecraft.network.chat.IChatBaseComponent
 *  net.minecraft.network.chat.IChatMutableComponent
 *  net.minecraft.network.chat.contents.LiteralContents$a
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundBundlePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket$b
 *  net.minecraft.network.protocol.game.PacketPlayOutCamera
 *  net.minecraft.network.protocol.game.PacketPlayOutEntity$PacketPlayOutEntityLook
 *  net.minecraft.network.protocol.game.PacketPlayOutEntity$PacketPlayOutRelEntityMoveLook
 *  net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy
 *  net.minecraft.network.protocol.game.PacketPlayOutEntityHeadRotation
 *  net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata
 *  net.minecraft.network.protocol.game.PacketPlayOutMount
 *  net.minecraft.network.protocol.game.PacketPlayOutOpenWindow
 *  net.minecraft.network.protocol.game.PacketPlayOutScoreboardTeam
 *  net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity
 *  net.minecraft.network.protocol.game.VecDeltaCodec
 *  net.minecraft.network.syncher.DataWatcher
 *  net.minecraft.network.syncher.DataWatcher$Item
 *  net.minecraft.network.syncher.DataWatcher$c
 *  net.minecraft.network.syncher.DataWatcherObject
 *  net.minecraft.network.syncher.DataWatcherRegistry
 *  net.minecraft.network.syncher.DataWatcherSerializer
 *  net.minecraft.resources.MinecraftKey
 *  net.minecraft.server.dedicated.DedicatedPlayerList
 *  net.minecraft.server.dedicated.DedicatedServer
 *  net.minecraft.server.level.BossBattleServer
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.server.level.EntityTrackerEntry
 *  net.minecraft.server.level.EntityTrackerEntry$a
 *  net.minecraft.server.level.PlayerChunkMap
 *  net.minecraft.server.level.PlayerChunkMap$EntityTracker
 *  net.minecraft.server.level.WorldServer
 *  net.minecraft.server.network.PlayerConnection
 *  net.minecraft.server.players.NameAndId
 *  net.minecraft.server.players.OpList
 *  net.minecraft.server.players.OpListEntry
 *  net.minecraft.sounds.SoundEffect
 *  net.minecraft.sounds.SoundEffects
 *  net.minecraft.tags.TagsFluid
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Display$BillboardConstraints
 *  net.minecraft.world.entity.Display$TextDisplay
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.EntityPose
 *  net.minecraft.world.entity.EntitySize
 *  net.minecraft.world.entity.EntityTameableAnimal
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.EnumItemSlot
 *  net.minecraft.world.entity.EnumMoveType
 *  net.minecraft.world.entity.Interaction
 *  net.minecraft.world.entity.ai.BehaviorController
 *  net.minecraft.world.entity.ai.attributes.AttributeBase
 *  net.minecraft.world.entity.ai.attributes.AttributeMapBase
 *  net.minecraft.world.entity.ai.attributes.AttributeModifiable
 *  net.minecraft.world.entity.ai.attributes.AttributeProvider
 *  net.minecraft.world.entity.ai.attributes.GenericAttributes
 *  net.minecraft.world.entity.ai.control.ControllerLook
 *  net.minecraft.world.entity.ai.control.ControllerMove
 *  net.minecraft.world.entity.ai.control.ControllerMoveFlying
 *  net.minecraft.world.entity.ai.goal.PathfinderGoalSelector
 *  net.minecraft.world.entity.ai.navigation.Navigation
 *  net.minecraft.world.entity.ai.navigation.NavigationAbstract
 *  net.minecraft.world.entity.ai.navigation.NavigationSpider
 *  net.minecraft.world.entity.animal.EntityBird
 *  net.minecraft.world.entity.animal.allay.Allay
 *  net.minecraft.world.entity.animal.armadillo.Armadillo
 *  net.minecraft.world.entity.animal.armadillo.Armadillo$a
 *  net.minecraft.world.entity.animal.axolotl.Axolotl
 *  net.minecraft.world.entity.animal.camel.Camel
 *  net.minecraft.world.entity.animal.dolphin.EntityDolphin
 *  net.minecraft.world.entity.animal.feline.EntityCat
 *  net.minecraft.world.entity.animal.fish.EntityFish
 *  net.minecraft.world.entity.animal.fish.EntityFishSchool
 *  net.minecraft.world.entity.animal.fish.EntityPufferFish
 *  net.minecraft.world.entity.animal.fox.EntityFox
 *  net.minecraft.world.entity.animal.panda.EntityPanda
 *  net.minecraft.world.entity.animal.polarbear.EntityPolarBear
 *  net.minecraft.world.entity.animal.rabbit.EntityRabbit
 *  net.minecraft.world.entity.animal.sniffer.Sniffer
 *  net.minecraft.world.entity.animal.sniffer.Sniffer$State
 *  net.minecraft.world.entity.animal.turtle.EntityTurtle
 *  net.minecraft.world.entity.boss.enderdragon.EntityEnderDragon
 *  net.minecraft.world.entity.boss.wither.EntityWither
 *  net.minecraft.world.entity.decoration.Mannequin
 *  net.minecraft.world.entity.item.EntityFallingBlock
 *  net.minecraft.world.entity.monster.EntityEnderman
 *  net.minecraft.world.entity.monster.EntityShulker
 *  net.minecraft.world.entity.monster.piglin.EntityPiglin
 *  net.minecraft.world.entity.monster.warden.Warden
 *  net.minecraft.world.entity.player.EntityHuman
 *  net.minecraft.world.entity.projectile.EntityFishingHook
 *  net.minecraft.world.entity.vehicle.minecart.EntityMinecartAbstract
 *  net.minecraft.world.inventory.Container
 *  net.minecraft.world.inventory.ContainerAccess
 *  net.minecraft.world.inventory.Containers
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.EnchantmentManager
 *  net.minecraft.world.level.BlockAccessAir
 *  net.minecraft.world.level.IBlockAccess
 *  net.minecraft.world.level.World
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.PowderSnowBlock
 *  net.minecraft.world.level.block.state.IBlockData
 *  net.minecraft.world.level.dimension.end.EnderDragonBattle
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.pathfinder.PathEntity
 *  net.minecraft.world.level.pathfinder.PathPoint
 *  net.minecraft.world.level.pathfinder.PathType
 *  net.minecraft.world.level.pathfinder.Pathfinder
 *  net.minecraft.world.level.portal.TeleportTransition
 *  net.minecraft.world.phys.AxisAlignedBB
 *  net.minecraft.world.phys.Vec3D
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  net.minecraft.world.phys.shapes.VoxelShapeCollision
 *  net.minecraft.world.scores.Scoreboard
 *  net.minecraft.world.scores.ScoreboardTeam
 *  net.minecraft.world.scores.ScoreboardTeamBase$EnumNameTagVisibility
 *  net.minecraft.world.scores.ScoreboardTeamBase$EnumTeamPush
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.Sound
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.boss.BarColor
 *  org.bukkit.boss.BarFlag
 *  org.bukkit.boss.BarStyle
 *  org.bukkit.boss.BossBar
 *  org.bukkit.command.BlockCommandSender
 *  org.bukkit.craftbukkit.v1_21_R7.CraftServer
 *  org.bukkit.craftbukkit.v1_21_R7.CraftSound
 *  org.bukkit.craftbukkit.v1_21_R7.CraftWorld
 *  org.bukkit.craftbukkit.v1_21_R7.block.CraftBlock
 *  org.bukkit.craftbukkit.v1_21_R7.block.data.CraftBlockData
 *  org.bukkit.craftbukkit.v1_21_R7.boss.CraftBossBar
 *  org.bukkit.craftbukkit.v1_21_R7.command.CraftBlockCommandSender
 *  org.bukkit.craftbukkit.v1_21_R7.entity.CraftEntity
 *  org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer
 *  org.bukkit.craftbukkit.v1_21_R7.util.CraftChatMessage
 *  org.bukkit.entity.Enderman
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.FishHook
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Ocelot
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Pose
 *  org.bukkit.entity.Tameable
 *  org.bukkit.event.Event
 *  org.bukkit.event.entity.CreatureSpawnEvent$SpawnReason
 *  org.bukkit.event.entity.EntityKnockbackEvent$KnockbackCause
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryView
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.SkullMeta
 *  org.bukkit.scoreboard.Team
 *  org.bukkit.util.Vector
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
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
import com.sheldera.nexusnpc.nms.v1_21_R7.util.CustomEntityRegistry;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NexusEntityTracker;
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
import com.sheldera.practicebot.x.nL;
import java.io.Serializable;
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
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.chat.IChatMutableComponent;
import net.minecraft.network.chat.contents.LiteralContents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.PacketPlayOutCamera;
import net.minecraft.network.protocol.game.PacketPlayOutEntity;
import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import net.minecraft.network.protocol.game.PacketPlayOutEntityHeadRotation;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.game.PacketPlayOutMount;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindow;
import net.minecraft.network.protocol.game.PacketPlayOutScoreboardTeam;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.network.protocol.game.VecDeltaCodec;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherObject;
import net.minecraft.network.syncher.DataWatcherRegistry;
import net.minecraft.network.syncher.DataWatcherSerializer;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.server.dedicated.DedicatedPlayerList;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.server.level.BossBattleServer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.server.level.PlayerChunkMap;
import net.minecraft.server.level.WorldServer;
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
import net.minecraft.world.entity.Display;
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
import net.minecraft.world.inventory.Container;
import net.minecraft.world.inventory.ContainerAccess;
import net.minecraft.world.inventory.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentManager;
import net.minecraft.world.level.BlockAccessAir;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.block.Block;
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
import net.minecraft.world.scores.ScoreboardTeamBase;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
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
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Player;
import org.bukkit.entity.Pose;
import org.bukkit.entity.Tameable;
import org.bukkit.event.Event;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityKnockbackEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.scoreboard.Team;
import org.bukkit.util.Vector;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class NMSImpl
implements lf {
    private static final MethodHandle bPj;
    private static final MethodHandle bPk;
    private static final MethodHandle bPl;
    private static final MethodHandle bPm;
    private static final MethodHandle bPn;
    private static final Set<EntityType> bPo;
    private static final MethodHandle bPp;
    private static final MethodHandle bPq;
    private static final MethodHandle bPr;
    public static final MethodHandle CONNECTION_DISCONNECT_LISTENER;
    public static final MethodHandle CONNECTION_PACKET_LISTENER;
    private static final MethodHandle bPs;
    private static final DataWatcherObject<EntityPose> bPt;
    private static final float bPu = 1.0f;
    public static final MethodHandle ENDERDRAGON_CHECK_WALLS;
    public static final MethodHandle ENDERDRAGON_HURT;
    public static final MethodHandle ENDERDRAGON_KNOCKBACK;
    private static final DataWatcherObject<Boolean> bPv;
    private static final MethodHandle bPw;
    private static final MethodHandle bPx;
    private static final MethodHandle bPy;
    private static CustomEntityRegistry bPz;
    private static MethodHandle bPA;
    private static final MethodHandle bPB;
    private static final MethodHandle bPC;
    private static final MethodHandle bPD;
    private static final MethodHandle bPE;
    private static final MethodHandle bPF;
    private static final MethodHandle bPG;
    public static final MethodHandle FOX_SET_FACEPLANTED;
    private static final Location bPH;
    private static final Map<UUID, Display.TextDisplay> bPI;
    private static final Map<UUID, Display.TextDisplay> bPJ;
    private static final DataWatcherObject<Float> bPK;
    private static final DataWatcherObject<Float> bPL;
    private static final MethodHandle bPM;
    private static final MethodHandle bPN;
    private static MethodHandle bPO;
    private static final MethodHandle bPP;
    public static final MethodHandle MOONRISE_IS_REAL_PLAYER;
    private static final MethodHandle bPQ;
    private static final MethodHandle bPR;
    private static final MethodHandle bPS;
    private static final MethodHandle bPT;
    private static final MethodHandle bPU;
    public static final MethodHandle PAPER_LIVING_ENTITY_DETECT_EQUIPMENT_UPDATES;
    public static final MethodHandle PAPER_PLAYER_MOB_COUNTS;
    private static final MethodHandle bPV;
    private static final MethodHandle bPW;
    private static final MethodHandle bPX;
    private static final MethodHandle bPY;
    private static final MethodHandle bPZ;
    private static final MethodHandle bQa;
    public static final DataWatcherObject<Integer> RABBIT_TYPE_DATAWATCHER;
    private static final Random bQb;
    private static final MethodHandle bQc;
    public static final MethodHandle SERVER_ENTITY_TRACK_DELTA;
    public static final MethodHandle SERVER_ENTITY_UPDATE_INTERVAL;
    private static MethodHandle bQd;
    public static final MethodHandle bQe;
    public static final MethodHandle bQf;
    private static MethodHandle bQg;
    private static MethodHandle bQh;
    private static final Collection<MethodHandle> bQi;
    public static final MethodHandle WAITING_FOR_RESPAWN;
    private static final /* synthetic */ String bQj;
    private static final /* synthetic */ String bQk;
    private static final /* synthetic */ String bQl;
    private static final /* synthetic */ String bQm;
    private static final /* synthetic */ String bQn;
    private static final /* synthetic */ String bQo;
    private static final /* synthetic */ String bQp;
    private static final /* synthetic */ String bQq;
    private static final /* synthetic */ String bQr;
    private static final /* synthetic */ String bQs;
    private static final /* synthetic */ String bQt;
    private static final /* synthetic */ String bQu;
    private static final /* synthetic */ String bQv;
    private static final /* synthetic */ String bQw;
    private static final /* synthetic */ String bQx;
    private static final /* synthetic */ String bQy;
    private static final /* synthetic */ String bQz;
    private static final /* synthetic */ String bQA;
    private static final /* synthetic */ String bQB;
    private static final /* synthetic */ String bQC;
    private static final /* synthetic */ String bQD;
    private static final /* synthetic */ String bQE;
    private static final /* synthetic */ String bQF;
    private static final /* synthetic */ String bQG;
    private static final /* synthetic */ String bQH;
    private static final /* synthetic */ String bQI;
    private static final /* synthetic */ String bQJ;
    private static final /* synthetic */ String bQK;
    private static final /* synthetic */ String bQL;
    private static final /* synthetic */ String bQM;
    private static final /* synthetic */ String bQN;
    private static final /* synthetic */ String bQO;
    private static final /* synthetic */ String bQP;
    private static final /* synthetic */ String bQQ;
    private static final /* synthetic */ String bQR;
    private static final /* synthetic */ String bQS;
    private static final /* synthetic */ String bQT;
    private static final /* synthetic */ String bQU;
    private static final /* synthetic */ String bQV;
    private static final /* synthetic */ String bQW;
    private static final /* synthetic */ String bQX;
    private static final /* synthetic */ String bQY;
    private static final /* synthetic */ String bQZ;

    public NMSImpl() {
        this.tj();
    }

    @Override
    public void activate(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        Long l2 = lc.sF();
        entity2.activatedTick = l2 != null ? l2 : (long)((WorldServer)entity2.ao()).s().am();
    }

    @Override
    public void addEntityToWorld(Entity entity, CreatureSpawnEvent.SpawnReason spawnReason, Consumer<Boolean> consumer) {
        Runnable runnable = () -> {
            net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
            WorldServer worldServer = (WorldServer)entity2.ao();
            int n2 = -1;
            PlayerChunkMap playerChunkMap = null;
            if (entity instanceof Player) {
                playerChunkMap = worldServer.p().a;
                n2 = playerChunkMap.M;
                playerChunkMap.M = -1;
            }
            boolean bl2 = worldServer.addFreshEntity(entity2, spawnReason);
            if (playerChunkMap != null) {
                playerChunkMap.M = n2;
            }
            consumer.accept(bl2);
        };
        if (SpigotUtil.oF()) {
            Location location = entity.getLocation();
            NexusCoreAPI.in().a(location.getWorld(), location.getBlockX() >> 4, location.getBlockZ() >> 4, runnable);
        } else {
            runnable.run();
        }
    }

    @Override
    public void addOrRemoveFromPlayerList(Entity entity, boolean bl2) {
        if (entity == null) {
            return;
        }
        EntityPlayer entityPlayer = (EntityPlayer)NMSImpl.getHandle(entity);
        if (entityPlayer.A() == null) {
            return;
        }
        List list = entityPlayer.A().E();
        boolean bl3 = false;
        if (bl2 && list.contains(entityPlayer)) {
            list.remove(entityPlayer);
            bl3 = true;
        } else if (!bl2 && !list.contains(entityPlayer)) {
            list.add(entityPlayer);
            bl3 = true;
        }
        if (!bl3) {
            return;
        }
        try {
            bPr.invokeExact(entityPlayer.A().p().a, entityPlayer, !bl2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void attack(LivingEntity livingEntity, LivingEntity livingEntity2) {
        EntityLiving entityLiving = NMSImpl.a(livingEntity);
        EntityLiving entityLiving2 = NMSImpl.a(livingEntity2);
        if (entityLiving instanceof EntityHuman) {
            ((EntityHuman)entityLiving).e((net.minecraft.world.entity.Entity)entityLiving2);
            lh.ARM_SWING.play((Player)entityLiving.getBukkitEntity());
            return;
        }
        boolean bl2 = entityLiving.fw().b(GenericAttributes.d);
        if (entityLiving instanceof EntityInsentient && bl2) {
            ((EntityInsentient)entityLiving).c((WorldServer)entityLiving.ao(), (net.minecraft.world.entity.Entity)entityLiving2);
            return;
        }
        float f2 = (float)(bl2 ? entityLiving.i(GenericAttributes.d) : 1.0);
        DamageSource damageSource = entityLiving2.en().b(entityLiving);
        f2 = EnchantmentManager.a((WorldServer)((WorldServer)entityLiving.ao()), (ItemStack)entityLiving.eq(), (net.minecraft.world.entity.Entity)entityLiving2, (DamageSource)damageSource, (float)f2);
        boolean bl3 = entityLiving2.a((WorldServer)entityLiving.ao(), entityLiving2.en().b(entityLiving), f2);
        if (!bl3) {
            return;
        }
        float f3 = EnchantmentManager.d((WorldServer)((WorldServer)entityLiving.ao()), (ItemStack)entityLiving.eq(), (net.minecraft.world.entity.Entity)entityLiving2, (DamageSource)damageSource, (float)((float)entityLiving.i(GenericAttributes.e)));
        if (f3 > 0.0f) {
            entityLiving2.knockback((double)(f3 * 0.5f), (double)MathHelper.a((double)(entityLiving.ec() * ((float)Math.PI / 180))), (double)(-MathHelper.b((double)(entityLiving.ec() * ((float)Math.PI / 180)))), (net.minecraft.world.entity.Entity)entityLiving, EntityKnockbackEvent.KnockbackCause.ENTITY_ATTACK);
            entityLiving.k(entityLiving.dN().d(0.6, 1.0, 0.6));
        }
        entityLiving.C((net.minecraft.world.entity.Entity)entityLiving2);
        EnchantmentManager.a((WorldServer)((WorldServer)entityLiving.ao()), (net.minecraft.world.entity.Entity)entityLiving2, (DamageSource)damageSource);
    }

    @Override
    public void cancelMoveDestination(Entity entity) {
        lQ lQ2 = lQ.from(NMSImpl.getHandle(entity));
        if (lQ2 == null) {
            return;
        }
        ControllerMove controllerMove = lQ2.getMoveControl();
        if (controllerMove instanceof lI) {
            ((lI)controllerMove).moving = false;
        } else {
            try {
                bPQ.invoke(controllerMove, null);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    @Override
    public boolean canNavigateTo(Entity entity, Location location, NavigatorParameters navigatorParameters) {
        NavigationAbstract navigationAbstract = NMSImpl.getNavigation(entity);
        return navigationAbstract.a(BlockPosition.a((double)location.getX(), (double)location.getY(), (double)location.getZ()), 1) != null;
    }

    public Iterable<Object> createBundlePacket(List list) {
        return list.isEmpty() ? ImmutableList.of() : ImmutableList.of((Object)new ClientboundBundlePacket((Iterable)list));
    }

    @Override
    public kV createPacketTracker(Entity entity, kW kW2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        Set set = Sets.newIdentityHashSet();
        EntityTrackerEntry entityTrackerEntry = new EntityTrackerEntry((WorldServer)entity2.ao(), entity2, entity2.ay().p(), entity2.ay().q(), (EntityTrackerEntry.a)new lV(this, kW2), set);
        EnumMap enumMap = Maps.newEnumMap(EnumItemSlot.class);
        return new lW(this, entity2, entityTrackerEntry, set, kW2, enumMap);
    }

    @Override
    public GameProfile fillProfileProperties(GameProfile gameProfile, boolean bl2) {
        if (Bukkit.isPrimaryThread()) {
            throw new IllegalStateException(bQj);
        }
        MinecraftSessionService minecraftSessionService = ((CraftServer)Bukkit.getServer()).getServer().ar().c();
        if (!(minecraftSessionService instanceof YggdrasilMinecraftSessionService)) {
            return minecraftSessionService.fetchProfile(gameProfile.id(), bl2).profile();
        }
        URL uRL = HttpAuthenticationService.constantURL((String)(this.getAuthServerBaseUrl() + UndashedUuid.toString((UUID)gameProfile.id())));
        uRL = HttpAuthenticationService.concatenateURL((URL)uRL, (String)(bQk + !bl2));
        MinecraftClient minecraftClient = bPP.invoke(minecraftSessionService);
        MinecraftProfilePropertiesResponse minecraftProfilePropertiesResponse = (MinecraftProfilePropertiesResponse)minecraftClient.get(uRL, MinecraftProfilePropertiesResponse.class);
        return minecraftProfilePropertiesResponse.profile();
    }

    public String getAuthServerBaseUrl() {
        return gw.AUTH_SERVER_URL.asString();
    }

    @Override
    public BlockBreaker getBlockBreaker(Entity entity, org.bukkit.block.Block block, BlockBreaker$BlockBreakerConfiguration blockBreaker$BlockBreakerConfiguration) {
        return new mf(entity, block, blockBreaker$BlockBreakerConfiguration);
    }

    public BossBar getBossBar(Entity entity) {
        EnderDragonBattle enderDragonBattle;
        BossBattleServer bossBattleServer = null;
        try {
            if (entity.getType() == EntityType.WITHER) {
                bossBattleServer = ((EntityWither)NMSImpl.getHandle((Entity)entity)).cD;
            } else if (entity.getType() == EntityType.ENDER_DRAGON && (enderDragonBattle = ((EntityEnderDragon)NMSImpl.getHandle(entity)).gO()) != null) {
                bossBattleServer = enderDragonBattle.k;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        if (bossBattleServer == null) {
            return null;
        }
        enderDragonBattle = Bukkit.createBossBar((String)"", (BarColor)BarColor.BLUE, (BarStyle)BarStyle.SEGMENTED_10, (BarFlag[])new BarFlag[0]);
        try {
            bPs.invoke((BossBar)enderDragonBattle, bossBattleServer);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return enderDragonBattle;
    }

    @Override
    public BoundingBox getBoundingBox(Entity entity) {
        return lU.wrap(NMSImpl.getHandle(entity).dj());
    }

    @Override
    public BoundingBox getCollisionBox(Object object) {
        return lU.wrap(((CraftBlockData)object).getState().b((IBlockAccess)BlockAccessAir.a, BlockPosition.c, VoxelShapeCollision.a()).a());
    }

    @Override
    public BoundingBox getCollisionBox(org.bukkit.block.Block block) {
        WorldServer worldServer = ((CraftWorld)block.getWorld()).getHandle();
        VoxelShape voxelShape = ((CraftBlock)block).getNMS().g((IBlockAccess)worldServer, ((CraftBlock)block).getPosition());
        return voxelShape.c() ? BoundingBox.aIu : lU.wrap(voxelShape.a());
    }

    @Override
    public Map<String, Object> getComponentMap(org.bukkit.inventory.ItemStack itemStack) {
        NBTTagCompound nBTTagCompound;
        Serializable serializable;
        if (bPO == null) {
            serializable = itemStack.getItemMeta().getClass();
            while (!((Class)serializable).getName().contains(bQl)) {
                serializable = ((Class)serializable).getSuperclass();
            }
            bPO = lc.c(serializable, bQm);
        }
        serializable = Maps.newHashMap(lf.super.getComponentMap(itemStack));
        try {
            nBTTagCompound = bPO.invoke(itemStack.getItemMeta());
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return serializable;
        }
        if (nBTTagCompound == null) {
            return serializable;
        }
        serializable.put(bQn, NMSImpl.a((NBTBase)nBTTagCompound));
        return serializable;
    }

    @Override
    public Location getDestination(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        lQ lQ2 = lQ.from(entity2);
        if (lQ2 == null) {
            return null;
        }
        ControllerMove controllerMove = lQ2.getMoveControl();
        if (controllerMove.b()) {
            return new Location(entity.getWorld(), controllerMove.d(), controllerMove.e(), controllerMove.f());
        }
        if (lQ2.getNavigation().l()) {
            return null;
        }
        Vec3D vec3D = lQ2.getNavigation().j().a(entity2);
        return new Location(entity.getWorld(), vec3D.a(), vec3D.b(), vec3D.c());
    }

    @Override
    public float getForwardBackwardMovement(Entity entity) {
        if (!entity.getType().isAlive()) {
            return Float.NaN;
        }
        EntityLiving entityLiving = NMSImpl.a((LivingEntity)entity);
        return entityLiving.bP;
    }

    @Override
    public GameProfileRepository getGameProfileRepository() {
        return ((CraftServer)Bukkit.getServer()).getServer().ar().e();
    }

    @Override
    public float getHeadYaw(Entity entity) {
        if (!(entity instanceof LivingEntity)) {
            return entity.getLocation().getYaw();
        }
        return NMSImpl.a((LivingEntity)entity).cS();
    }

    @Override
    public List<kU> getMetadata(Entity entity) {
        DataWatcher dataWatcher = NMSImpl.getHandle(entity).aD();
        return dataWatcher.c().stream().map(c2 -> new kU(c2.a(), DataWatcherRegistry.b((DataWatcherSerializer)c2.b()), c2.c())).collect(Collectors.toList());
    }

    @Override
    public float getMovementSpeed(Entity entity) {
        if (entity == null || !(entity instanceof LivingEntity)) {
            return 1.0f;
        }
        EntityLiving entityLiving = NMSImpl.a((LivingEntity)entity);
        if (entityLiving == null) {
            return 1.0f;
        }
        return (float)entityLiving.j(GenericAttributes.x);
    }

    @Override
    public kV getPacketTracker(Entity entity) {
        WorldServer worldServer = (WorldServer)NMSImpl.getHandle(entity).ao();
        PlayerChunkMap.EntityTracker entityTracker = (PlayerChunkMap.EntityTracker)worldServer.p().a.G.get(entity.getEntityId());
        if (entityTracker == null) {
            return null;
        }
        return new lX(this, entityTracker);
    }

    @Override
    public List<Entity> getPassengers(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null || entity2.aS == null) {
            return new ArrayList<Entity>();
        }
        return Lists.transform((List)entity2.aS, net.minecraft.world.entity.Entity::getBukkitEntity);
    }

    @Override
    public GameProfile getProfile(Player player) {
        return ((EntityHuman)NMSImpl.a((LivingEntity)player)).gI();
    }

    @Override
    public GameProfile getProfile(SkullMeta skullMeta) {
        if (bQg == null && (bQg = lc.d(skullMeta.getClass(), GameProfile.class)) == null) {
            return null;
        }
        try {
            return bQg.invoke(skullMeta);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    @Override
    public float getRidingHeightOffset(Entity entity, Entity entity2) {
        net.minecraft.world.entity.Entity entity3 = NMSImpl.getHandle(entity);
        return (float)(entity3.n((net.minecraft.world.entity.Entity)NMSImpl.getHandle((Entity)entity2)).h - entity3.dI().h);
    }

    @Override
    public String getSoundPath(Sound sound) {
        try {
            SoundEffect soundEffect = CraftSound.bukkitToMinecraft((Sound)sound);
            if (soundEffect == null) {
                throw new CommandException(bQo);
            }
            return soundEffect.a().a();
        }
        catch (Throwable throwable) {
            throw new CommandException(bQo);
        }
    }

    @Override
    public Entity getSource(BlockCommandSender blockCommandSender) {
        net.minecraft.world.entity.Entity entity = ((CraftBlockCommandSender)blockCommandSender).getWrapper().g();
        return entity != null ? entity.getBukkitEntity() : null;
    }

    @Override
    public float getStepHeight(Entity entity) {
        return NMSImpl.getHandle(entity).eg();
    }

    @Override
    public ht getTargetNavigator(Entity entity, Iterable<Vector> iterable, NavigatorParameters navigatorParameters) {
        ArrayList arrayList = Lists.newArrayList((Iterable)Iterables.transform(iterable, vector -> new PathPoint(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ())));
        PathPoint pathPoint = arrayList.size() > 0 ? (PathPoint)arrayList.get(arrayList.size() - 1) : null;
        PathEntity pathEntity = new PathEntity((List)arrayList, pathPoint != null ? new BlockPosition(pathPoint.a, pathPoint.b, pathPoint.c) : null, true);
        return this.a(entity, navigatorParameters, navigationAbstract -> navigationAbstract.a(pathEntity, (double)navigatorParameters.jh()));
    }

    @Override
    public ht getTargetNavigator(Entity entity, Location location, NavigatorParameters navigatorParameters) {
        return this.a(entity, navigatorParameters, navigationAbstract -> navigationAbstract.a(location.getX(), location.getY(), location.getZ(), (double)navigatorParameters.jh()));
    }

    private ht a(Entity entity, NavigatorParameters navigatorParameters, Function<NavigationAbstract, Boolean> function) {
        float f2;
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        entity2.e(true);
        NavigationAbstract navigationAbstract = NMSImpl.getNavigation(entity);
        float f3 = f2 = entity2 instanceof lQ ? ((lQ)entity2).getPathfindingMalus(PathType.j) : ((EntityInsentient)entity2).a(PathType.j);
        if (navigatorParameters.iP() && f2 >= 0.0f) {
            if (entity2 instanceof lQ) {
                ((lQ)entity2).setPathfindingMalus(PathType.j, f2 + 1.0f);
            } else {
                ((EntityInsentient)entity2).a(PathType.j, f2 + 1.0f);
            }
        }
        navigationAbstract.o().b(navigatorParameters.c(DoorExaminer.class));
        return new lY(this, navigationAbstract, navigatorParameters, entity, f2, entity2, function);
    }

    @Override
    public hx getTargetNavigator(Entity entity, Entity entity2, NavigatorParameters navigatorParameters) {
        NavigationAbstract navigationAbstract = NMSImpl.getNavigation(entity);
        return navigationAbstract == null ? null : new ma(entity, navigationAbstract, entity2, navigatorParameters);
    }

    @Override
    public Entity getVehicle(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null) {
            return null;
        }
        net.minecraft.world.entity.Entity entity3 = entity2.dz();
        return entity3 == entity2 || entity3 == null ? null : entity3.getBukkitEntity();
    }

    @Override
    public double getWidth(Entity entity) {
        return entity.getWidth();
    }

    @Override
    public float getXZMovement(Entity entity) {
        if (!entity.getType().isAlive()) {
            return Float.NaN;
        }
        EntityLiving entityLiving = NMSImpl.a((LivingEntity)entity);
        return entityLiving.bN;
    }

    @Override
    public float getYaw(Entity entity) {
        return NMSImpl.getHandle(entity).ec();
    }

    @Override
    public boolean isOnGround(Entity entity) {
        return NMSImpl.getHandle(entity).aV();
    }

    @Override
    public boolean isSneaking(Entity entity) {
        if (entity instanceof Player) {
            return ((Player)entity).isSneaking();
        }
        return NMSImpl.getHandle(entity).aF() == EntityPose.f;
    }

    @Override
    public boolean isSolid(org.bukkit.block.Block block) {
        IBlockData iBlockData = ((CraftBlock)block).getNMS();
        return iBlockData.j((IBlockAccess)((CraftWorld)block.getWorld()).getHandle(), new BlockPosition(block.getX(), block.getY(), block.getZ()));
    }

    @Override
    public boolean isValid(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        return entity2.valid && entity2.cb();
    }

    @Override
    public void load(CommandManager commandManager) {
        this.a(commandManager, AreaEffectCloudTrait.class);
        this.a(commandManager, AllayTrait.class);
        this.a(commandManager, AxolotlTrait.class);
        this.a(commandManager, ArmadilloTrait.class);
        this.a(commandManager, BeeTrait.class);
        this.a(commandManager, BoatTrait.class);
        this.a(commandManager, BossBarTrait.class);
        this.a(commandManager, CamelTrait.class);
        this.a(commandManager, CatTrait.class);
        this.a(commandManager, ChickenTrait.class);
        this.a(commandManager, CopperGolemTrait.class);
        this.a(commandManager, CowTrait.class);
        this.a(commandManager, DisplayTrait.class);
        this.a(commandManager, EnderDragonTrait.class);
        this.a(commandManager, FoxTrait.class);
        this.a(commandManager, FrogTrait.class);
        this.a(commandManager, GoatTrait.class);
        this.a(commandManager, ItemDisplayTrait.class);
        this.a(commandManager, LlamaTrait.class);
        this.a(commandManager, MannequinTrait.class);
        this.a(commandManager, MushroomCowTrait.class);
        this.a(commandManager, ParrotTrait.class);
        this.a(commandManager, PandaTrait.class);
        this.a(commandManager, PhantomTrait.class);
        this.a(commandManager, PigTrait.class);
        this.a(commandManager, PiglinTrait.class);
        this.a(commandManager, PotionEffectsTrait.class);
        this.a(commandManager, PolarBearTrait.class);
        this.a(commandManager, PufferFishTrait.class);
        this.a(commandManager, SpellcasterTrait.class);
        this.a(commandManager, ShulkerTrait.class);
        this.a(commandManager, VexTrait.class);
        this.a(commandManager, SnowmanTrait.class);
        this.a(commandManager, TextDisplayTrait.class);
        this.a(commandManager, TropicalFishTrait.class);
        this.a(commandManager, VillagerTrait.class);
        this.a(commandManager, WardenTrait.class);
    }

    private void tj() {
        hc.a(EntityType.PLAYER, lx.class);
    }

    @Override
    public void look(Entity entity, float f2, float f3) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null) {
            return;
        }
        f2 = lp.o(f2);
        entity2.v(f2);
        this.setHeadYaw(entity, f2);
        entity2.w(f3);
    }

    @Override
    public void look(Entity entity, Location location, boolean bl2, boolean bl3) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (bl3 || bl2 || bPo.contains(entity2.getBukkitEntity().getType()) || !(entity2 instanceof EntityInsentient) && !(entity2 instanceof lQ)) {
            double d2;
            double d3;
            Location location2 = entity.getLocation(bPH);
            double d4 = location.getX() - location2.getX();
            double d5 = location.getY() - location2.getY();
            double d6 = location.getZ() - location2.getZ();
            double d7 = Math.sqrt(d4 * d4 + d6 * d6);
            double d8 = Math.sqrt(d7 * d7 + d5 * d5);
            double d9 = d3 = d7 == 0.0 ? 0.0 : Math.toDegrees(Math.acos(d4 / d7));
            double d10 = d8 == 0.0 ? 0.0 : (d2 = Math.toDegrees(Math.acos(d5 / d8)) - (double)(entity2.getBukkitEntity().getType() == EntityType.PHANTOM ? 45 : 90));
            if (d6 < 0.0) {
                d3 += Math.abs(180.0 - d3) * 2.0;
            }
            d3 = entity2.getBukkitEntity().getType() == EntityType.ENDER_DRAGON ? (double)lp.a((Entity)entity2.getBukkitEntity(), d4, d6) : (d3 -= 90.0);
            if (bl2) {
                this.setHeadYaw(entity, (float)d3);
            } else {
                this.look(entity, (float)d3, (float)d2);
            }
            return;
        }
        if (entity2 instanceof EntityInsentient) {
            ((EntityInsentient)entity2).J().a(location.getX(), location.getY(), location.getZ(), (float)((EntityInsentient)entity2).ai(), (float)((EntityInsentient)entity2).ac());
            while (((EntityLiving)entity2).bE >= 180.0f) {
                ((EntityLiving)entity2).bE -= 360.0f;
            }
            while (((EntityLiving)entity2).bE < -180.0f) {
                ((EntityLiving)entity2).bE += 360.0f;
            }
        } else if (entity2 instanceof hz) {
            ((hz)entity2).getNPC().l(RotationTrait.class).getPhysicalSession().n(location);
        }
    }

    @Override
    public void look(Entity entity, Entity entity2) {
        net.minecraft.world.entity.Entity entity3 = NMSImpl.getHandle(entity);
        net.minecraft.world.entity.Entity entity4 = NMSImpl.getHandle(entity2);
        if (bPo.contains(entity3.getBukkitEntity().getType()) || !(entity3 instanceof EntityInsentient) && !(entity3 instanceof lQ)) {
            if (entity2 instanceof LivingEntity) {
                this.look(entity, ((LivingEntity)entity2).getEyeLocation(), false, true);
            } else {
                this.look(entity, entity2.getLocation(), false, true);
            }
        } else if (entity3 instanceof EntityInsentient) {
            ((EntityInsentient)entity3).J().a(entity4, (float)((EntityInsentient)entity3).ai(), (float)((EntityInsentient)entity3).ac());
            while (((EntityLiving)entity3).bE >= 180.0f) {
                ((EntityLiving)entity3).bE -= 360.0f;
            }
            while (((EntityLiving)entity3).bE < -180.0f) {
                ((EntityLiving)entity3).bE += 360.0f;
            }
        } else if (entity3 instanceof hz) {
            ((hz)entity3).getNPC().l(RotationTrait.class).getPhysicalSession().l(entity2);
        }
    }

    @Override
    public void markPoseDirty(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        entity2.aD().markDirty(bPt);
    }

    @Override
    public void mount(Entity entity, Entity entity2) {
        net.minecraft.world.entity.Entity entity3 = NMSImpl.getHandle(entity2);
        if (entity3 == null) {
            return;
        }
        entity3.a(NMSImpl.getHandle(entity), true, true);
    }

    @Override
    public InventoryView openAnvilInventory(Player player, Inventory inventory, String string) {
        EntityPlayer entityPlayer = (EntityPlayer)NMSImpl.a((LivingEntity)player);
        md md2 = new md(this, entityPlayer.nextContainerCounter(), entityPlayer.gK(), ContainerAccess.a((net.minecraft.world.level.World)entityPlayer.A(), (BlockPosition)new BlockPosition(0, 0, 0)), inventory);
        md2.setTitle((IChatBaseComponent)IChatMutableComponent.a((ComponentContents)new LiteralContents.a(string == null ? "" : string)));
        md2.getBukkitView().setItem(0, inventory.getItem(0));
        md2.getBukkitView().setItem(1, inventory.getItem(1));
        md2.checkReachable = false;
        entityPlayer.g.b((Packet)new PacketPlayOutOpenWindow(md2.l, md2.a(), md2.getTitle()));
        entityPlayer.cn = md2;
        entityPlayer.a((Container)md2);
        return md2.getBukkitView();
    }

    @Override
    public void playAnimation(lh lh2, Player player, Iterable<Player> iterable) {
        mh.play(lh2, player, iterable);
    }

    @Override
    public Runnable playerTicker(NPC nPC, Player player) {
        EntityPlayer entityPlayer = (EntityPlayer)NMSImpl.a((LivingEntity)player);
        return () -> {
            if (!player.isValid()) {
                return;
            }
            entityPlayer.h();
        };
    }

    @Override
    public void positionInteractionText(Player player, Entity entity, Entity entity2, double d2) {
        NMSImpl.sendPacket(player, new ClientboundBundlePacket(List.of(new PacketPlayOutEntityMetadata(entity.getEntityId(), List.of(new DataWatcher.Item(bPL, (Object)Float.valueOf(0.05f)).e(), new DataWatcher.Item(bPK, (Object)Float.valueOf((float)(d2 += (double)this.getRidingHeightOffset(entity, entity2)))).e())))));
    }

    @Override
    public void registerEntityClass(Class<?> clazz, Object object) {
        if (bPz == null) {
            return;
        }
        EntityTypes entityTypes = (EntityTypes)object;
        Class<?> clazz2 = clazz;
        while ((clazz2 = clazz2.getSuperclass()) != null && net.minecraft.world.entity.Entity.class.isAssignableFrom(clazz2)) {
            MinecraftKey minecraftKey = bPz.getKey(entityTypes);
            if (minecraftKey == null || entityTypes == null) continue;
            int n2 = bPz.getId(entityTypes);
            bPz.put(n2, minecraftKey, entityTypes);
            return;
        }
        throw new IllegalArgumentException(bQp + clazz.toString());
    }

    private void a(CommandManager commandManager, Class<? extends Trait> clazz) {
        NexusCoreAPI.iq().b(TraitInfo.x(clazz));
        commandManager.d(clazz);
    }

    @Override
    public void remove(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (!entity2.eh()) {
            entity2.a(Entity.RemovalReason.b);
        }
    }

    @Override
    public void removeFromServerPlayerList(Player player) {
        EntityPlayer entityPlayer = (EntityPlayer)NMSImpl.a((LivingEntity)player);
        ((CraftServer)Bukkit.getServer()).getHandle().k.remove(entityPlayer);
    }

    @Override
    public void removeFromWorld(Entity entity) {
        Preconditions.checkNotNull((Object)entity);
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        ((WorldServer)entity2.ao()).p().a(entity2);
    }

    @Override
    public void removeHookIfNecessary(FishHook fishHook) {
        EntityFishingHook entityFishingHook = (EntityFishingHook)NMSImpl.getHandle((Entity)fishHook);
        net.minecraft.world.entity.Entity entity = entityFishingHook.k();
        if (entity == null) {
            return;
        }
        NPC nPC = NexusCoreAPI.il().e((Entity)entity.getBukkitEntity());
        if (nPC != null && nPC.nt()) {
            entityFishingHook.o = null;
            entityFishingHook.getBukkitEntity().remove();
        }
    }

    @Override
    public void replaceTrackerEntry(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        PlayerChunkMap playerChunkMap = ((WorldServer)entity2.ao()).p().a;
        if (SpigotUtil.oF()) {
            try {
                WorldServer worldServer = (WorldServer)NMSImpl.getHandle(entity).ao();
                PlayerChunkMap.EntityTracker entityTracker = NMSImpl.b(entity2);
                if (entityTracker == null) {
                    return;
                }
                NexusEntityTracker nexusEntityTracker = new NexusEntityTracker(worldServer.p().a, entityTracker);
                NexusEntityTracker.a(entityTracker, nexusEntityTracker);
                try {
                    bPC.invoke(entity2, nexusEntityTracker);
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return;
        }
        PlayerChunkMap.EntityTracker entityTracker = (PlayerChunkMap.EntityTracker)playerChunkMap.G.get(entity.getEntityId());
        if (entityTracker == null) {
            return;
        }
        entityTracker.a();
        NexusEntityTracker nexusEntityTracker = new NexusEntityTracker(playerChunkMap, entityTracker);
        for (MethodHandle methodHandle : bQi) {
            try {
                methodHandle.invoke(entity2, nexusEntityTracker);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        playerChunkMap.G.put(entity.getEntityId(), (Object)nexusEntityTracker);
    }

    @Override
    public void sendCameraPacket(Player player, Entity entity) {
        NMSImpl.sendPacket(player, new PacketPlayOutCamera(NMSImpl.getHandle(entity)));
    }

    @Override
    public void sendComponent(Player player, Object object) {
        ((EntityPlayer)NMSImpl.a((LivingEntity)player)).a((IChatBaseComponent)object);
    }

    @Override
    public void sendPositionUpdate(Entity entity, Iterable<Player> iterable, boolean bl2, Float f2, Float f3, Float f4) {
        List<Packet<?>> list = NMSImpl.getPositionUpdate(entity, bl2, f2, f3, f4);
        for (Player player : iterable) {
            NMSImpl.sendPackets(player, list);
        }
    }

    @Override
    public boolean sendTabListAdd(Player player, Player player2) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)player2);
        EntityPlayer entityPlayer = ((CraftPlayer)player2).getHandle();
        ClientboundPlayerInfoUpdatePacket clientboundPlayerInfoUpdatePacket = ClientboundPlayerInfoUpdatePacket.a(Arrays.asList(entityPlayer));
        boolean bl2 = entityPlayer instanceof hz ? !((hz)entityPlayer).getNPC().nx() : true;
        ClientboundPlayerInfoUpdatePacket.b b2 = new ClientboundPlayerInfoUpdatePacket.b(entityPlayer.cY(), entityPlayer.gI(), bl2, entityPlayer.g.k(), entityPlayer.h.b(), (IChatBaseComponent)(bl2 ? entityPlayer.Q() : IChatBaseComponent.i()), false, entityPlayer.listOrder, entityPlayer.ac() == null ? null : entityPlayer.ac().a());
        try {
            bPX.invoke(clientboundPlayerInfoUpdatePacket, Lists.newArrayList((Object[])new ClientboundPlayerInfoUpdatePacket.b[]{b2}));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        NMSImpl.sendPacket(player, clientboundPlayerInfoUpdatePacket);
        return true;
    }

    @Override
    public void sendTabListRemove(Player player, Collection<Player> collection) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull(collection);
        NMSImpl.sendPacket(player, new ClientboundPlayerInfoRemovePacket(collection.stream().map(OfflinePlayer::getUniqueId).collect(Collectors.toList())));
    }

    @Override
    public void sendTeamPacket(Player player, Team team, int n2) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)team);
        if (bQh == null) {
            bQh = lc.c(team.getClass(), bQq);
        }
        try {
            ScoreboardTeam scoreboardTeam = bQh.invoke(team);
            if (n2 == 1) {
                NMSImpl.sendPacket(player, PacketPlayOutScoreboardTeam.a((ScoreboardTeam)scoreboardTeam));
            } else {
                NMSImpl.sendPacket(player, PacketPlayOutScoreboardTeam.a((ScoreboardTeam)scoreboardTeam, (n2 == 0 ? 1 : 0) != 0));
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void setAggressive(Entity entity, boolean bl2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (!(entity2 instanceof EntityInsentient)) {
            return;
        }
        ((EntityInsentient)entity2).w(bl2);
    }

    @Override
    public void setAllayDancing(Entity entity, boolean bl2) {
        Allay allay = (Allay)NMSImpl.getHandle(entity);
        allay.x(bl2);
    }

    @Override
    public void setArmadilloState(Entity entity, jZ jZ2) {
        Armadillo.a a2 = Armadillo.a.a;
        switch (jZ2) {
            case IDLE: {
                a2 = Armadillo.a.a;
                break;
            }
            case ROLLING_UP: {
                a2 = Armadillo.a.b;
                break;
            }
            case ROLLING_OUT: {
                a2 = Armadillo.a.d;
                break;
            }
            case SCARED: {
                a2 = Armadillo.a.c;
            }
        }
        ((Armadillo)NMSImpl.getHandle(entity)).a(a2);
    }

    @Override
    public void setBodyYaw(Entity entity, float f2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 instanceof EntityLiving) {
            ((EntityLiving)entity2).bD = f2;
        }
        entity2.s(f2);
        entity2.v(f2);
    }

    @Override
    public void setBoundingBox(Entity entity, BoundingBox boundingBox) {
        NMSImpl.getHandle(entity).a(lU.convert(boundingBox));
    }

    @Override
    public void setCamelPose(Entity entity, kb kb2) {
        if (entity.getType() != EntityType.CAMEL) {
            throw new IllegalStateException();
        }
        Camel camel = (Camel)NMSImpl.getHandle(entity);
        switch (kb2) {
            case STANDING: {
                if (!camel.hr()) {
                    camel.hh();
                }
                return;
            }
            case SITTING: {
                if (!camel.hd()) {
                    camel.hg();
                }
                return;
            }
            case PANIC: {
                if (!camel.gM()) {
                    camel.hk();
                }
                return;
            }
        }
    }

    @Override
    public void setCustomName(Entity entity, Object object, String string) {
        NMSImpl.getHandle(entity).b((IChatBaseComponent)object);
    }

    @Override
    public void setDestination(Entity entity, double d2, double d3, double d4, float f2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null) {
            return;
        }
        lQ lQ2 = lQ.from(entity2);
        if (lQ2 != null) {
            lQ2.getMoveControl().a(d2, d3, d4, (double)f2);
        }
    }

    @Override
    public void setDimensions(Entity entity, EntityDim entityDim) {
        NMSImpl.setSize(NMSImpl.getHandle(entity), EntitySize.c((float)entityDim.width, (float)entityDim.height));
    }

    @Override
    public void setEndermanAngry(Enderman enderman, boolean bl2) {
        if (bPv == null) {
            return;
        }
        NMSImpl.a((LivingEntity)enderman).aD().a(bPv, (Object)bl2);
    }

    @Override
    public void setHeadAndBodyYaw(Entity entity, float f2) {
        f2 = lp.o(f2);
        this.setBodyYaw(entity, f2);
        this.setHeadYaw(entity, f2);
    }

    @Override
    public void setHeadYaw(Entity entity, float f2) {
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        ((EntityLiving)NMSImpl.getHandle(entity)).r(lp.o(f2));
    }

    @Override
    public void setLocationDirectly(Entity entity, Location location) {
        if (!(!SpigotUtil.oF() || location.getWorld() == entity.getWorld() && NexusCoreAPI.in().k(location) && NexusCoreAPI.in().i(entity))) {
            SpigotUtil.a(entity, location);
            return;
        }
        NMSImpl.getHandle(entity).b(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }

    @Override
    public void setLyingDown(Entity entity, boolean bl2) {
        ((EntityCat)NMSImpl.getHandle(entity)).A(bl2);
    }

    @Override
    public void setMannequinDescription(Entity entity, Object object) {
        ((Mannequin)NMSImpl.getHandle(entity)).a((IChatBaseComponent)object);
    }

    @Override
    public void setNavigationTarget(Entity entity, Entity entity2, float f2) {
        NMSImpl.getNavigation(entity).a(NMSImpl.getHandle(entity2), (double)f2);
    }

    @Override
    public void setNavigationType(Entity entity, ld ld2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (!(entity2 instanceof EntityInsentient)) {
            return;
        }
        EntityInsentient entityInsentient = (EntityInsentient)entity2;
        switch (ld2) {
            case GROUND: {
                try {
                    bPy.invoke(entityInsentient, new Navigation(entityInsentient, entityInsentient.ao()));
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
                break;
            }
            case WALL_CLIMB: {
                try {
                    bPy.invoke(entityInsentient, new NavigationSpider(entityInsentient, entityInsentient.ao()));
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
                break;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }

    @Override
    public void setNoGravity(Entity entity, boolean bl2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        entity2.g(bl2);
        if (!(entity2 instanceof EntityInsentient) || !(entity instanceof hz)) {
            return;
        }
        EntityInsentient entityInsentient = (EntityInsentient)entity2;
        NPC nPC = ((hz)entity).getNPC();
        if (!(entityInsentient.K() instanceof ControllerMoveFlying) || nPC.mU().has(bQr)) {
            return;
        }
        try {
            if (bl2) {
                boolean bl3 = bPF.invoke(entityInsentient.K());
                bPG.invoke(entityInsentient.K(), true);
                nPC.mU().a(bQr, (Object)bl3);
            } else if (nPC.mU().has(bQr)) {
                bPG.invoke(entityInsentient.K(), nPC.mU().l1(bQr));
                nPC.mU().n0(bQr);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void setOpWithoutSaving(Player player, boolean bl2) {
        if (player.isOp() == bl2) {
            return;
        }
        EntityPlayer entityPlayer = ((CraftPlayer)player).getHandle();
        NameAndId nameAndId = new NameAndId(((CraftPlayer)player).getProfile());
        DedicatedPlayerList dedicatedPlayerList = ((CraftServer)player.getServer()).getHandle();
        DedicatedServer dedicatedServer = dedicatedPlayerList.b();
        OpList opList = dedicatedPlayerList.k();
        if (bl2) {
            opList.a(new OpListEntry(nameAndId, dedicatedServer.b(nameAndId), opList.b(nameAndId)));
        } else {
            opList.a(nameAndId);
        }
        dedicatedPlayerList.d(entityPlayer);
    }

    @Override
    public void setPandaSitting(Entity entity, boolean bl2) {
        ((EntityPanda)NMSImpl.getHandle(entity)).x(bl2);
    }

    @Override
    public void setPeekShulker(Entity entity, int n2) {
        ((EntityShulker)NMSImpl.getHandle(entity)).a(n2);
    }

    @Override
    public void setPiglinDancing(Entity entity, boolean bl2) {
        if (!(NMSImpl.getHandle(entity) instanceof EntityPiglin)) {
            return;
        }
        ((EntityPiglin)NMSImpl.getHandle(entity)).y(bl2);
    }

    @Override
    public void setPitch(Entity entity, float f2) {
        NMSImpl.getHandle(entity).w(f2);
    }

    @Override
    public void setPolarBearRearing(Entity entity, boolean bl2) {
        ((EntityPolarBear)NMSImpl.getHandle(entity)).x(bl2);
    }

    @Override
    public void setPose(Entity entity, iD iD2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        EntityPose entityPose = EntityPose.valueOf((String)iD2.name());
        if (entity2 instanceof EntityPlayer) {
            boolean bl2;
            boolean bl3;
            EntityPlayer entityPlayer = (EntityPlayer)entity2;
            boolean bl4 = bl3 = entityPose == EntityPose.b;
            if (bl3 != entityPlayer.gj()) {
                if (bl3) {
                    entityPlayer.gS();
                } else {
                    entityPlayer.fK();
                }
            }
            boolean bl5 = bl2 = entityPose == EntityPose.e;
            if (bl2 != entityPlayer.fW()) {
                entityPlayer.c(4, bl2);
            }
        }
        if (entity2.aF() != entityPose) {
            entity2.c(entityPose);
            entity2.aD().markDirty(bPt);
        }
    }

    @Override
    public void sendTeamPacket(Player player, String string, Collection<String> collection, ChatColor chatColor, boolean bl2, boolean bl3, int n2) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)string);
        Scoreboard scoreboard = new Scoreboard();
        ScoreboardTeam scoreboardTeam = new ScoreboardTeam(scoreboard, string);
        scoreboardTeam.h().addAll(collection);
        if (chatColor != null) {
            scoreboardTeam.a(EnumChatFormat.valueOf((String)chatColor.name()));
        }
        scoreboardTeam.a(bl2 ? ScoreboardTeamBase.EnumNameTagVisibility.a : ScoreboardTeamBase.EnumNameTagVisibility.b);
        scoreboardTeam.a(bl3 ? ScoreboardTeamBase.EnumTeamPush.a : ScoreboardTeamBase.EnumTeamPush.b);
        NMSImpl.sendPacket(player, n2 == 1 ? PacketPlayOutScoreboardTeam.a((ScoreboardTeam)scoreboardTeam) : PacketPlayOutScoreboardTeam.a((ScoreboardTeam)scoreboardTeam, (n2 == 0 ? 1 : 0) != 0));
    }

    @Override
    public void sendEntityPose(Entity entity, iD iD2, Player player) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        EntityPose entityPose = EntityPose.valueOf((String)iD2.name());
        ArrayList<DataWatcher.c> arrayList = entity2.aD().c();
        arrayList = arrayList == null ? new ArrayList<DataWatcher.c>() : new ArrayList(arrayList);
        arrayList.removeIf(c2 -> c2.a() == bPt.a());
        arrayList.add(new DataWatcher.Item(bPt, (Object)entityPose).e());
        if (entity2 instanceof EntityLiving) {
            arrayList.removeIf(c2 -> c2.a() == EntityLiving.cd.a());
            float f2 = entityPose == EntityPose.h ? 0.0f : Math.max(1.0f, ((EntityLiving)entity2).eZ());
            arrayList.add(new DataWatcher.Item(EntityLiving.cd, (Object)Float.valueOf(f2)).e());
        }
        NMSImpl.sendPacket(player, new PacketPlayOutEntityMetadata(entity2.aA(), arrayList));
    }

    @Override
    public void sendSittingPacket(Entity entity, Location location, Player player, boolean bl2) {
        Display.TextDisplay textDisplay = bPI.get(entity.getUniqueId());
        if (!bl2) {
            if (textDisplay != null) {
                NMSImpl.sendPacket(player, new PacketPlayOutEntityDestroy(new int[]{textDisplay.aA()}));
            }
            return;
        }
        WorldServer worldServer = ((CraftWorld)location.getWorld()).getHandle();
        if (textDisplay == null || textDisplay.ao() != worldServer) {
            textDisplay = new Display.TextDisplay(EntityTypes.bD, (net.minecraft.world.level.World)worldServer);
            bPI.put(entity.getUniqueId(), textDisplay);
        }
        textDisplay.a_(location.getX(), location.getY(), location.getZ());
        textDisplay.aS = ImmutableList.of((Object)NMSImpl.getHandle(entity));
        NMSImpl.sendPacket(player, new PacketPlayOutSpawnEntity(textDisplay.aA(), textDisplay.cY(), location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f, textDisplay.ay(), 0, Vec3D.c, 0.0));
        NMSImpl.sendPacket(player, new PacketPlayOutMount((net.minecraft.world.entity.Entity)textDisplay));
    }

    @Override
    public void destroySittingVehicle(Entity entity) {
        bPI.remove(entity.getUniqueId());
    }

    @Override
    public void sendVirtualTextDisplay(Entity entity, Player player, UUID uUID, le le2) {
        WorldServer worldServer = ((CraftWorld)entity.getWorld()).getHandle();
        Display.TextDisplay textDisplay = bPJ.get(uUID);
        if (textDisplay == null || textDisplay.ao() != worldServer) {
            textDisplay = new Display.TextDisplay(EntityTypes.bD, (net.minecraft.world.level.World)worldServer);
            bPJ.put(uUID, textDisplay);
        }
        Location location = entity.getLocation();
        textDisplay.a_(location.getX(), location.getY(), location.getZ());
        NMSImpl.a(textDisplay, le2);
        NMSImpl.sendPacket(player, new PacketPlayOutSpawnEntity(textDisplay.aA(), uUID, location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f, textDisplay.ay(), 0, Vec3D.c, 0.0));
        NMSImpl.a(player, textDisplay);
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        Display.TextDisplay textDisplay2 = new Display.TextDisplay(EntityTypes.bD, (net.minecraft.world.level.World)worldServer);
        textDisplay2.e(entity2.aA());
        textDisplay2.aS = ImmutableList.builder().addAll((Iterable)entity2.dn()).add((Object)textDisplay).build();
        NMSImpl.sendPacket(player, new PacketPlayOutMount((net.minecraft.world.entity.Entity)textDisplay2));
    }

    @Override
    public void updateVirtualTextDisplay(Player player, UUID uUID, le le2) {
        Display.TextDisplay textDisplay = bPJ.get(uUID);
        if (textDisplay == null) {
            return;
        }
        NMSImpl.a(textDisplay, le2);
        NMSImpl.a(player, textDisplay);
    }

    @Override
    public void destroyVirtualTextDisplay(Entity entity, Player player, UUID uUID) {
        Display.TextDisplay textDisplay = bPJ.get(uUID);
        if (textDisplay != null) {
            NMSImpl.sendPacket(player, new PacketPlayOutEntityDestroy(new int[]{textDisplay.aA()}));
        }
        if (entity != null && entity.isValid()) {
            NMSImpl.sendPacket(player, new PacketPlayOutMount(NMSImpl.getHandle(entity)));
        }
    }

    @Override
    public void forgetVirtualTextDisplay(UUID uUID) {
        bPJ.remove(uUID);
    }

    private static void a(Display.TextDisplay textDisplay, le le2) {
        textDisplay.a(CraftChatMessage.fromStringOrEmpty((String)le2.sH()));
        textDisplay.a(Display.BillboardConstraints.valueOf((String)le2.sI()));
        textDisplay.b(le2.sL());
        textDisplay.c(le2.sN());
        byte by2 = 0;
        if (le2.sJ()) {
            by2 = (byte)(by2 | 1);
        }
        if (le2.sK()) {
            by2 = (byte)(by2 | 2);
        }
        if (le2.sP()) {
            by2 = (byte)(by2 | 4);
        }
        textDisplay.d(by2);
        textDisplay.aD().a(Display.TextDisplay.aX, (Object)le2.sM());
        textDisplay.aD().a(Display.TextDisplay.aY, (Object)le2.sO());
        textDisplay.a(new Transformation((Vector3fc)new Vector3f(0.0f, le2.sR(), 0.0f), (Quaternionfc)new Quaternionf(), (Vector3fc)new Vector3f(le2.sQ(), le2.sQ(), le2.sQ()), (Quaternionfc)new Quaternionf()));
    }

    private static void a(Player player, Display.TextDisplay textDisplay) {
        List list = textDisplay.aD().c();
        NMSImpl.sendPacket(player, new PacketPlayOutEntityMetadata(textDisplay.aA(), list == null ? List.of() : list));
    }

    @Override
    public void refreshEntityForPlayer(Entity entity, Player player) {
        PlayerChunkMap.EntityTracker entityTracker;
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        PlayerChunkMap.EntityTracker entityTracker2 = entityTracker = SpigotUtil.oF() ? NMSImpl.b(entity2) : (PlayerChunkMap.EntityTracker)((WorldServer)entity2.ao()).p().a.G.get(entity2.aA());
        if (entityTracker == null) {
            return;
        }
        try {
            EntityPlayer entityPlayer = (EntityPlayer)NMSImpl.a((LivingEntity)player);
            entityTracker.a(entityPlayer);
            NexusCoreAPI.in().a(entity, () -> {
                PlayerChunkMap.EntityTracker entityTracker;
                if (!entity.isValid() || !player.isOnline()) {
                    return;
                }
                net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
                PlayerChunkMap.EntityTracker entityTracker2 = entityTracker = SpigotUtil.oF() ? NMSImpl.b(entity2) : (PlayerChunkMap.EntityTracker)((WorldServer)entity2.ao()).p().a.G.get(entity2.aA());
                if (entityTracker == null) {
                    return;
                }
                entityTracker.b((EntityPlayer)NMSImpl.a((LivingEntity)player));
            }, 1L);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void setProfile(SkullMeta skullMeta, GameProfile gameProfile) {
        if (bQd == null && (bQd = lc.a(skullMeta.getClass(), bQs, true, GameProfile.class)) == null) {
            return;
        }
        try {
            bQd.invokeExact(skullMeta, gameProfile);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void setShouldJump(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null) {
            return;
        }
        lQ lQ2 = lQ.from(entity2);
        if (lQ2 != null) {
            lQ2.getJumpControl().a();
        }
        if (entity2 instanceof EntityLiving) {
            ((EntityLiving)entity2).t(true);
        }
    }

    @Override
    public void setSitting(Ocelot ocelot, boolean bl2) {
        this.setSneaking((Entity)ocelot, bl2);
    }

    @Override
    public void setSitting(Tameable tameable, boolean bl2) {
        ((EntityTameableAnimal)NMSImpl.a(tameable)).y(bl2);
    }

    @Override
    public void setSneaking(Entity entity, boolean bl2) {
        if (entity instanceof Player) {
            ((Player)entity).setSneaking(bl2);
        }
        EntityPose entityPose = bl2 ? EntityPose.f : EntityPose.a;
        NMSImpl.getHandle(entity).c(entityPose);
    }

    @Override
    public void setSnifferState(Entity entity, kd kd2) {
        Sniffer sniffer = (Sniffer)NMSImpl.getHandle(entity);
        sniffer.a(Sniffer.State.valueOf((String)kd2.name()));
    }

    @Override
    public void setStepHeight(Entity entity, float f2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (!(entity2 instanceof EntityLiving)) {
            return;
        }
        ((EntityLiving)entity2).h(GenericAttributes.D).a((double)f2);
    }

    @Override
    public void setTextDisplayComponent(Entity entity, Object object) {
        Display.TextDisplay textDisplay = (Display.TextDisplay)NMSImpl.getHandle(entity);
        textDisplay.a((IChatBaseComponent)object);
    }

    @Override
    public void setVerticalMovement(Entity entity, double d2) {
        if (!entity.getType().isAlive()) {
            return;
        }
        EntityLiving entityLiving = NMSImpl.a((LivingEntity)entity);
        entityLiving.bN = (float)d2;
    }

    @Override
    public void setWardenPose(Entity entity, Object object) {
        Warden warden = (Warden)NMSImpl.getHandle(entity);
        if (object == Pose.DIGGING) {
            if (warden.d(EntityPose.o)) {
                return;
            }
            warden.c(EntityPose.o);
            warden.a(SoundEffects.Fd, 5.0f, 1.0f);
        } else if (object == Pose.EMERGING) {
            if (warden.d(EntityPose.n)) {
                return;
            }
            warden.c(EntityPose.n);
            warden.a(SoundEffects.Fe, 5.0f, 1.0f);
            NexusCoreAPI.in().a(entity, () -> {
                if (warden.d(EntityPose.n)) {
                    warden.c(EntityPose.a);
                }
            }, 134L);
        } else if (object == Pose.ROARING) {
            if (warden.d(EntityPose.l)) {
                return;
            }
            warden.c(EntityPose.l);
            warden.a(SoundEffects.Fm, 3.0f, 1.0f);
            NexusCoreAPI.in().a(entity, () -> {
                if (warden.d(EntityPose.l)) {
                    warden.c(EntityPose.a);
                }
            }, 84L);
        } else {
            warden.c(EntityPose.a);
        }
    }

    @Override
    public boolean shouldJump(Entity entity) {
        if (bPM == null || !(entity instanceof LivingEntity)) {
            return false;
        }
        try {
            return bPM.invoke(NMSImpl.getHandle(entity));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }

    @Override
    public void shutdown() {
        if (bPz == null) {
            return;
        }
        try {
            bPA.invoke(null, bPz.get());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @Override
    public void sleep(Player player, boolean bl2) {
        NMSImpl.a((LivingEntity)player).c(bl2 ? EntityPose.c : EntityPose.a);
    }

    @Override
    public void trySwim(Entity entity) {
        this.trySwim(entity, 0.04f);
    }

    @Override
    public void trySwim(Entity entity, float f2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null) {
            return;
        }
        if (bQb.nextFloat() <= 0.85f && entity2.by()) {
            entity2.m(entity2.dN().g, entity2.dN().h + (double)f2, entity2.dN().i);
        }
    }

    @Override
    public void updateInventoryTitle(Player player, SpigotUtil$InventoryViewAPI spigotUtil$InventoryViewAPI, String string) {
        EntityPlayer entityPlayer = (EntityPlayer)NMSImpl.a((LivingEntity)player);
        Containers containers = null;
        switch (spigotUtil$InventoryViewAPI.oH().getType()) {
            case ANVIL: {
                containers = Containers.i;
                break;
            }
            case BARREL: {
                containers = Containers.c;
                break;
            }
            case BEACON: {
                containers = Containers.j;
                break;
            }
            case BLAST_FURNACE: {
                containers = Containers.k;
                break;
            }
            case BREWING: {
                containers = Containers.l;
                break;
            }
            case CARTOGRAPHY: {
                containers = Containers.x;
                break;
            }
            case CHEST: {
                int n2 = spigotUtil$InventoryViewAPI.oH().getSize();
                if (n2 > 45) {
                    containers = Containers.f;
                    break;
                }
                if (n2 > 36) {
                    containers = Containers.e;
                    break;
                }
                if (n2 > 27) {
                    containers = Containers.d;
                    break;
                }
                if (n2 > 18) {
                    containers = Containers.c;
                    break;
                }
                if (n2 > 9) {
                    containers = Containers.b;
                    break;
                }
                containers = Containers.a;
                break;
            }
            case PLAYER: 
            case CRAFTING: 
            case CREATIVE: {
                return;
            }
            case DISPENSER: 
            case DROPPER: {
                containers = Containers.g;
                break;
            }
            case ENCHANTING: {
                containers = Containers.n;
                break;
            }
            case ENDER_CHEST: {
                containers = Containers.c;
                break;
            }
            case FURNACE: {
                containers = Containers.o;
                break;
            }
            case GRINDSTONE: {
                containers = Containers.p;
                break;
            }
            case HOPPER: {
                containers = Containers.q;
                break;
            }
            case LECTERN: {
                containers = Containers.r;
                break;
            }
            case LOOM: {
                containers = Containers.s;
                break;
            }
            case MERCHANT: {
                containers = Containers.t;
                break;
            }
            case SHULKER_BOX: {
                containers = Containers.u;
                break;
            }
            case SMITHING: {
                containers = Containers.v;
                break;
            }
            case SMITHING_NEW: {
                containers = Containers.v;
                break;
            }
            case SMOKER: {
                containers = Containers.w;
                break;
            }
            case STONECUTTER: {
                containers = Containers.y;
                break;
            }
            case WORKBENCH: {
                containers = Containers.m;
                break;
            }
            case CHISELED_BOOKSHELF: 
            case CRAFTER: 
            case JUKEBOX: 
            case COMPOSTER: {
                throw new IllegalStateException(bQt);
            }
        }
        entityPlayer.g.b((Packet)new PacketPlayOutOpenWindow(entityPlayer.cn.l, containers, (IChatBaseComponent)IChatMutableComponent.a((ComponentContents)new LiteralContents.a(string))));
        player.updateInventory();
    }

    @Override
    public void updateNavigationWorld(Entity entity, World world) {
        if (bPU == null) {
            return;
        }
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null || !(entity2 instanceof EntityInsentient)) {
            return;
        }
        EntityInsentient entityInsentient = (EntityInsentient)entity2;
        WorldServer worldServer = ((CraftWorld)world).getHandle();
        try {
            bPU.invoke(entityInsentient.N(), worldServer);
        }
        catch (Exception exception) {
            Messaging.a(bQu, exception.getMessage());
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void updatePathfindingRange(NPC nPC, float f2) {
        if (!nPC.nv() || !nPC.jw().getType().isAlive()) {
            return;
        }
        EntityLiving entityLiving = NMSImpl.a((LivingEntity)nPC.jw());
        if (entityLiving instanceof lQ) {
            ((lQ)entityLiving).updatePathfindingRange(f2);
            return;
        }
        if (bPT == null) {
            return;
        }
        NavigationAbstract navigationAbstract = ((EntityInsentient)entityLiving).N();
        AttributeModifiable attributeModifiable = entityLiving.h(GenericAttributes.o);
        attributeModifiable.a((double)f2);
        int n2 = MathHelper.c((double)(entityLiving.j(GenericAttributes.o) * 16.0));
        try {
            bPT.invoke(navigationAbstract, bPR.invoke(navigationAbstract, n2));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void callNPCMoveEvent(NPC nPC, net.minecraft.world.entity.Entity entity) {
        if (NPCMoveEvent.getHandlerList().getRegisteredListeners().length == 0) {
            return;
        }
        if (entity.Y != entity.dP() || entity.Z != entity.dR() || entity.aa != entity.dV() || entity.ab != entity.ec() || entity.ac != entity.ee()) {
            Location location = new Location((World)entity.ao().getWorld(), entity.Y, entity.Z, entity.aa, entity.ab, entity.ac);
            Location location2 = new Location((World)entity.ao().getWorld(), entity.dP(), entity.dR(), entity.dV(), entity.ec(), entity.ee());
            NPCMoveEvent nPCMoveEvent = new NPCMoveEvent(nPC, location, location2.clone());
            Bukkit.getPluginManager().callEvent((Event)nPCMoveEvent);
            if (nPCMoveEvent.isCancelled()) {
                Location location3 = nPCMoveEvent.lt();
                entity.a(location3.getX(), location3.getY(), location3.getZ(), location3.getYaw(), location3.getPitch());
            } else if (!location2.equals((Object)nPCMoveEvent.lu())) {
                entity.a(nPCMoveEvent.lu().getX(), nPCMoveEvent.lu().getY(), nPCMoveEvent.lu().getZ(), nPCMoveEvent.lu().getYaw(), nPCMoveEvent.lu().getPitch());
            }
        }
    }

    public static void checkAndUpdateHeight(EntityLiving entityLiving, DataWatcherObject<?> dataWatcherObject, Consumer<DataWatcherObject<?>> consumer) {
        EntitySize entitySize;
        try {
            entitySize = bQe.invoke(entityLiving);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        float f2 = entitySize.a();
        float f3 = entitySize.b();
        consumer.accept(dataWatcherObject);
        if (f2 != entitySize.a() || entitySize.b() != f3) {
            entityLiving.a_(entityLiving.dP() - 0.01, entityLiving.dR(), entityLiving.dV() - 0.01);
            entityLiving.a_(entityLiving.dP() + 0.01, entityLiving.dR(), entityLiving.dV() + 0.01);
        }
    }

    public static void clearGoals(NPC nPC, PathfinderGoalSelector ... pathfinderGoalSelectorArray) {
        if (pathfinderGoalSelectorArray == null) {
            return;
        }
        int n2 = 0;
        for (PathfinderGoalSelector pathfinderGoalSelector : pathfinderGoalSelectorArray) {
            try {
                Set set = pathfinderGoalSelector.b();
                if (set.isEmpty()) continue;
                nPC.mU().a(bQv + n2, Lists.newArrayList((Iterable)set));
                set.clear();
            }
            catch (Exception exception) {
                Messaging.a(bQw, exception.getLocalizedMessage());
            }
            catch (Throwable throwable) {
                Messaging.a(bQw, throwable.getLocalizedMessage());
            }
            ++n2;
        }
    }

    private static Object a(NBTBase nBTBase) {
        switch (nBTBase.b()) {
            case 10: {
                NBTTagCompound nBTTagCompound = (NBTTagCompound)nBTBase;
                HashMap hashMap = Maps.newHashMapWithExpectedSize((int)nBTTagCompound.i());
                for (String string : nBTTagCompound.e()) {
                    hashMap.put(string, NMSImpl.a(nBTTagCompound.a(string)));
                }
                return hashMap;
            }
            case 9: {
                NBTTagList nBTTagList = (NBTTagList)nBTBase;
                ArrayList arrayList = Lists.newArrayList((Object[])new Object[]{nBTTagList.size()});
                for (int i2 = 0; i2 < nBTTagList.size(); ++i2) {
                    arrayList.add(NMSImpl.a(nBTTagList.c(i2)));
                }
                return arrayList;
            }
            case 7: {
                return ((NBTTagByteArray)nBTBase).e();
            }
            case 11: {
                return ((NBTTagIntArray)nBTBase).g();
            }
            case 12: {
                return ((NBTTagLongArray)nBTBase).g();
            }
            case 8: {
                return ((NBTTagString)nBTBase).p_().get();
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                return ((NBTNumber)nBTBase).m();
            }
        }
        throw new IllegalArgumentException();
    }

    public static Map<?, ?> getBehaviorMap(EntityLiving entityLiving) {
        try {
            return bPn.invoke(entityLiving.ev());
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static net.minecraft.world.entity.Entity getHandle(Entity entity) {
        if (!(entity instanceof CraftEntity)) {
            return null;
        }
        return ((CraftEntity)entity).getHandle();
    }

    public static EntityLiving a(LivingEntity livingEntity) {
        return (EntityLiving)NMSImpl.getHandle((Entity)livingEntity);
    }

    private static EntityLiving a(Tameable tameable) {
        return (EntityLiving)NMSImpl.getHandle((Entity)tameable);
    }

    public static NavigationAbstract getNavigation(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        return entity2 instanceof EntityInsentient ? ((EntityInsentient)entity2).N() : (entity2 instanceof lQ ? ((lQ)entity2).getNavigation() : null);
    }

    public static PathEntity a(NavigationAbstract navigationAbstract) {
        try {
            return navigationAbstract instanceof lJ ? ((lJ)navigationAbstract).getPathEntity() : bPS.invoke(navigationAbstract);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static List<Packet<?>> getPositionUpdate(Entity entity, boolean bl2, Float f2, Float f3, Float f4) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (f2 == null) {
            f2 = Float.valueOf(entity2.ec());
        }
        if (f3 == null) {
            f3 = Float.valueOf(entity2.ee());
        }
        ArrayList arrayList = new ArrayList();
        if (bl2) {
            EntityTrackerEntry entityTrackerEntry;
            PlayerChunkMap.EntityTracker entityTracker = null;
            entityTracker = SpigotUtil.oF() ? NMSImpl.b(entity2) : (PlayerChunkMap.EntityTracker)((WorldServer)entity2.ao()).p().a.G.get(entity2.aA());
            if (entityTracker == null) {
                Messaging.d(bQx, entity);
                return Collections.emptyList();
            }
            VecDeltaCodec vecDeltaCodec = null;
            try {
                entityTrackerEntry = bQc.invoke(entityTracker);
                if (entityTrackerEntry == null) {
                    Messaging.d(bQy, entity);
                    return Collections.emptyList();
                }
                vecDeltaCodec = bPY.invoke(entityTrackerEntry);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return Collections.emptyList();
            }
            entityTrackerEntry = entity2.dJ();
            arrayList.add((Packet<?>)new PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook(entity2.aA(), (short)vecDeltaCodec.a((Vec3D)entityTrackerEntry), (short)vecDeltaCodec.b((Vec3D)entityTrackerEntry), (short)vecDeltaCodec.c((Vec3D)entityTrackerEntry), (byte)(f2.floatValue() * 256.0f / 360.0f), (byte)(f3.floatValue() * 256.0f / 360.0f), entity2.bc));
        } else {
            arrayList.add((Packet<?>)new PacketPlayOutEntity.PacketPlayOutEntityLook(entity2.aA(), (byte)(f2.floatValue() * 256.0f / 360.0f), (byte)(f3.floatValue() * 256.0f / 360.0f), entity2.bc));
        }
        if (f4 != null) {
            arrayList.add((Packet<?>)new PacketPlayOutEntityHeadRotation(entity2, (byte)(f4.floatValue() * 256.0f / 360.0f)));
        }
        return arrayList;
    }

    public static EntitySize getSize(net.minecraft.world.entity.Entity entity) {
        try {
            return bQe.invoke(entity);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static SoundEffect getSoundEffect(NPC nPC, SoundEffect soundEffect, NPC$Metadata nPC$Metadata) {
        if (nPC == null) {
            return soundEffect;
        }
        String string = (String)nPC.mU().a(nPC$Metadata);
        if (string == null) {
            return soundEffect;
        }
        MinecraftKey minecraftKey = MinecraftKey.c((String)string);
        if (minecraftKey == null) {
            return soundEffect;
        }
        Holder.c c2 = BuiltInRegistries.b.c(minecraftKey).orElse(null);
        if (c2 != null) {
            return (SoundEffect)c2.a();
        }
        return string.contains(bQz) ? SoundEffect.a((MinecraftKey)minecraftKey) : soundEffect;
    }

    private static PlayerChunkMap.EntityTracker b(net.minecraft.world.entity.Entity entity) {
        try {
            return bPB.invoke(entity);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static boolean isLeashed(NPC nPC, Supplier<Boolean> supplier, EntityInsentient entityInsentient) {
        return lc.a(nPC, supplier, () -> entityInsentient.o());
    }

    public static void markClientLoaded(PlayerConnection playerConnection) {
        try {
            WAITING_FOR_RESPAWN.invoke(playerConnection, false);
            for (int i2 = 0; i2 <= 60; ++i2) {
                playerConnection.r();
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void minecartItemLogic(EntityMinecartAbstract entityMinecartAbstract) {
        NPC nPC = ((hz)entityMinecartAbstract).getNPC();
        if (nPC == null) {
            return;
        }
        int n2 = nPC.mU().a(NPC$Metadata.MINECART_OFFSET, 0);
        if (nPC.mU().b(NPC$Metadata.ITEM_ID)) {
            Material material = nPC.mZ().get().getType();
            entityMinecartAbstract.a(Optional.of(((Block)BuiltInRegistries.e.a(MinecraftKey.a((String)material.getKey().toString()))).m()));
        } else {
            entityMinecartAbstract.a(Optional.empty());
        }
        entityMinecartAbstract.m(n2);
    }

    public static boolean moveFish(NPC nPC, EntityInsentient entityInsentient, Vec3D vec3D) {
        if (nPC == null || nPC.ny()) {
            return false;
        }
        if (entityInsentient.by() && !nPC.jn().isNavigating()) {
            entityInsentient.a(entityInsentient instanceof EntityDolphin || entityInsentient instanceof Axolotl ? entityInsentient.fM() : (entityInsentient instanceof EntityTurtle ? 0.1f : 0.01f), vec3D);
            entityInsentient.a(EnumMoveType.a, entityInsentient.dN());
            entityInsentient.k(entityInsentient.dN().c(0.9));
            return true;
        }
        return false;
    }

    public static void moveLogic(EntityLiving entityLiving, Vec3D vec3D) {
        if (entityLiving.dy() || entityLiving.dx()) {
            boolean bl2;
            double d2 = 0.08;
            boolean bl3 = bl2 = entityLiving.dN().h <= 0.0;
            if (bl2 && entityLiving.d(MobEffects.B)) {
                d2 = 0.01;
                entityLiving.an = 0.0;
            }
            Fluid fluid = entityLiving.ao().b_(entityLiving.dK());
            if ((entityLiving.by() || entityLiving.bN()) && !entityLiving.a(fluid)) {
                Vec3D vec3D2;
                double d3 = entityLiving.dR();
                double d4 = d2;
                if (entityLiving.by()) {
                    float f2 = entityLiving.cA() ? 0.9f : 0.8f;
                    float f3 = 0.02f;
                    float f4 = (float)entityLiving.i(GenericAttributes.H);
                    if (!entityLiving.aV()) {
                        f4 *= 0.5f;
                    }
                    if (f4 > 0.0f) {
                        f2 += (0.54600006f - f2) * f4;
                        f3 += (entityLiving.fM() - f3) * f4;
                    }
                    if (entityLiving.d(MobEffects.D)) {
                        f2 = 0.96f;
                    }
                    entityLiving.a(f3, vec3D);
                    entityLiving.a(EnumMoveType.a, entityLiving.dN());
                    Vec3D vec3D3 = entityLiving.dN();
                    if (entityLiving.ad && entityLiving.fl()) {
                        vec3D3 = new Vec3D(vec3D3.g, 0.2, vec3D3.i);
                    }
                    vec3D3 = vec3D3.d((double)f2, (double)0.8f, (double)f2);
                    entityLiving.k(entityLiving.a(d4, bl2, vec3D3));
                } else {
                    entityLiving.a(0.02f, vec3D);
                    entityLiving.a(EnumMoveType.a, entityLiving.dN());
                    if (entityLiving.b(TagsFluid.b) <= entityLiving.dE()) {
                        entityLiving.k(entityLiving.dN().d(0.5, (double)0.8f, 0.5));
                        vec3D2 = entityLiving.a(d4, bl2, entityLiving.dN());
                        entityLiving.k(vec3D2);
                    } else {
                        entityLiving.k(entityLiving.dN().c(0.5));
                    }
                    if (d4 != 0.0) {
                        entityLiving.k(entityLiving.dN().b(0.0, -d4 / 4.0, 0.0));
                    }
                }
                vec3D2 = entityLiving.dN();
                if (entityLiving.ad && entityLiving.f(vec3D2.g, vec3D2.h + (double)0.6f - entityLiving.dR() + d3, vec3D2.i)) {
                    entityLiving.m(vec3D2.g, (double)0.3f, vec3D2.i);
                }
            } else if (entityLiving.gj()) {
                double d5;
                float f5;
                double d6;
                Vec3D vec3D4 = entityLiving.dN();
                Vec3D vec3D5 = entityLiving.cj();
                float f6 = entityLiving.ee() * ((float)Math.PI / 180);
                double d7 = Math.sqrt(vec3D5.g * vec3D5.g + vec3D5.i * vec3D5.i);
                double d8 = vec3D4.i();
                double d9 = d2;
                double d10 = MathHelper.n((double)Math.cos(f6));
                vec3D4 = vec3D4.b(0.0, d9 * (-1.0 + d10 * 0.75), 0.0);
                if (vec3D4.h < 0.0 && d7 > 0.0) {
                    d6 = vec3D4.h * -0.1 * d10;
                    vec3D4 = vec3D4.b(vec3D5.g * d6 / d7, d6, vec3D5.i * d6 / d7);
                }
                if (f6 < 0.0f && d7 > 0.0) {
                    d6 = d8 * (double)(-MathHelper.a((double)f6)) * 0.04;
                    vec3D4 = vec3D4.b(-vec3D5.g * d6 / d7, d6 * 3.2, -vec3D5.i * d6 / d7);
                }
                if (d7 > 0.0) {
                    vec3D4 = vec3D4.b((vec3D5.g / d7 * d8 - vec3D4.g) * 0.1, 0.0, (vec3D5.i / d7 * d8 - vec3D4.i) * 0.1);
                }
                double d11 = vec3D4.i();
                entityLiving.k(vec3D4.d(0.99, 0.98, 0.99));
                entityLiving.a(EnumMoveType.a, entityLiving.dN());
                if (entityLiving.ad && (f5 = (float)((d5 = d11 - entityLiving.dN().i()) * 10.0 - 3.0)) > 0.0f) {
                    entityLiving.a((int)f6 > 4 ? entityLiving.fj().b() : entityLiving.fj().a(), 1.0f, 1.0f);
                    entityLiving.a(entityLiving.en().n(), f6);
                }
            } else {
                double d12;
                Vec3D vec3D6;
                BlockPosition blockPosition = entityLiving.bf();
                float f7 = entityLiving.aV() ? entityLiving.ao().a_(blockPosition).b().g() : 1.0f;
                float f8 = f7 * 0.91f;
                entityLiving.a(entityLiving.aV() ? entityLiving.fM() * (0.21600002f / (f7 * f7 * f7)) : (entityLiving.dl() instanceof Player ? entityLiving.fM() * 0.1f : 0.02f), vec3D);
                if (entityLiving.fl()) {
                    vec3D6 = entityLiving.dN();
                    entityLiving.l();
                    d12 = MathHelper.a((double)vec3D6.g, (double)-0.15, (double)0.15);
                    double d13 = MathHelper.a((double)vec3D6.i, (double)-0.15, (double)0.15);
                    double d14 = Math.max(vec3D6.h, -0.15);
                    if (d14 < 0.0 && !entityLiving.dL().a(Blocks.oP) && entityLiving.gi() && entityLiving instanceof Player) {
                        d14 = 0.0;
                    }
                    vec3D6 = new Vec3D(d12, d14, d13);
                    entityLiving.k(vec3D6);
                }
                entityLiving.a(EnumMoveType.a, entityLiving.dN());
                vec3D6 = entityLiving.dN();
                if ((entityLiving.ad || lc.shouldJump((Entity)entityLiving.getBukkitEntity())) && (entityLiving.fl() || entityLiving.dL().a(Blocks.rP) && PowderSnowBlock.a((net.minecraft.world.entity.Entity)entityLiving))) {
                    vec3D6 = new Vec3D(vec3D6.g, 0.2, vec3D6.i);
                }
                d12 = vec3D6.h;
                MobEffect mobEffect = entityLiving.e(MobEffects.y);
                d12 = mobEffect != null ? (d12 += (0.05 * (double)(mobEffect.e() + 1) - vec3D6.h) * 0.2) : (entityLiving.ao().B_() && !entityLiving.ao().H(blockPosition) ? (entityLiving.dR() > (double)entityLiving.ao().K_() ? -0.1 : 0.0) : (d12 -= d2));
                if (entityLiving.eQ()) {
                    entityLiving.m(vec3D6.g, d12, vec3D6.i);
                } else {
                    float f9 = entityLiving instanceof EntityBird ? f8 : 0.98f;
                    entityLiving.m(vec3D6.g * (double)f8, d12 * (double)f9, vec3D6.i * (double)f8);
                }
            }
        }
    }

    public static void resetPuffTicks(EntityPufferFish entityPufferFish) {
        try {
            bQa.invoke(entityPufferFish, 0);
            bPZ.invoke(entityPufferFish, 0);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void restoreGoals(NPC nPC, PathfinderGoalSelector ... pathfinderGoalSelectorArray) {
        if (pathfinderGoalSelectorArray == null) {
            return;
        }
        int n2 = 0;
        for (PathfinderGoalSelector pathfinderGoalSelector : pathfinderGoalSelectorArray) {
            try {
                Set set = pathfinderGoalSelector.b();
                set.clear();
                Collection collection = (Collection)nPC.mU().l1(bQv + n2);
                if (collection != null) {
                    set.addAll(collection);
                }
            }
            catch (Exception exception) {
                Messaging.a(bQA, exception.getLocalizedMessage());
            }
            catch (Throwable throwable) {
                Messaging.a(bQA, throwable.getLocalizedMessage());
            }
            ++n2;
        }
    }

    public static void sendPacket(Player player, Packet<?> packet) {
        if (packet == null) {
            return;
        }
        ((EntityPlayer)NMSImpl.a((LivingEntity)player)).g.b(packet);
    }

    public static void sendPackets(Player player, Iterable<Packet<?>> iterable) {
        if (iterable == null) {
            return;
        }
        for (Packet<?> packet : iterable) {
            ((EntityPlayer)NMSImpl.a((LivingEntity)player)).g.b(packet);
        }
    }

    public static void setAttribute(EntityLiving entityLiving, Holder<AttributeBase> holder, double d2) {
        AttributeModifiable attributeModifiable2 = entityLiving.h(holder);
        if (attributeModifiable2 == null) {
            try {
                AttributeProvider attributeProvider = bPm.invoke(entityLiving.fw());
                HashMap hashMap = Maps.newHashMap((Map)bPk.invoke(attributeProvider));
                hashMap.put(holder, new AttributeModifiable(holder, attributeModifiable -> {
                    throw new UnsupportedOperationException(bQC);
                }));
                bPl.invoke(attributeProvider, ImmutableMap.copyOf((Map)hashMap));
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            attributeModifiable2 = entityLiving.h(holder);
        }
        attributeModifiable2.a(d2);
    }

    public static void setBukkitEntity(net.minecraft.world.entity.Entity entity, CraftEntity craftEntity) {
        try {
            bPq.invoke(entity, craftEntity);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setFallingBlockState(EntityFallingBlock entityFallingBlock, IBlockData iBlockData) {
        try {
            bPD.invoke(entityFallingBlock, iBlockData);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setLife(EntityFishingHook entityFishingHook, int n2) {
        try {
            bPE.invoke(entityFishingHook, n2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setLookControl(EntityInsentient entityInsentient, ControllerLook controllerLook) {
        try {
            bPN.invoke(entityInsentient, controllerLook);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setNotInSchool(EntityFish entityFish) {
        try {
            if (bPx != null) {
                bPx.invoke(entityFish, 2);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setProfile(EntityHumanNPC entityHumanNPC, Object object) {
        if (bPW != null) {
            try {
                bPW.invoke(entityHumanNPC, object);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public static void setScuteTime(net.minecraft.world.entity.Entity entity, int n2) {
        if (bPj == null) {
            return;
        }
        try {
            bPj.invoke(entity, n2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setSize(net.minecraft.world.entity.Entity entity, boolean bl2) {
        try {
            AttributeMapBase attributeMapBase;
            if (entity instanceof EntityLiving && (attributeMapBase = ((EntityLiving)entity).fw()).b(GenericAttributes.A) && Math.abs(attributeMapBase.c(GenericAttributes.A) - 1.0) > 0.01) {
                return;
            }
            attributeMapBase = bQe.invoke(entity);
            EntityPose entityPose = entity.aF();
            EntitySize entitySize = entity.a(entityPose);
            bQf.invoke(entity, entitySize);
            bPw.invoke(entity, entity.ay().n().c());
            if (entitySize.a() < attributeMapBase.a()) {
                // empty if block
            }
            AxisAlignedBB axisAlignedBB = entity.dj();
            entity.a(new AxisAlignedBB(axisAlignedBB.a, axisAlignedBB.b, axisAlignedBB.c, axisAlignedBB.a + (double)entitySize.a(), axisAlignedBB.b + (double)entitySize.b(), axisAlignedBB.c + (double)entitySize.a()));
            if (entitySize.a() > attributeMapBase.a() && !bl2 && !entity.ao().B_()) {
                float f2 = attributeMapBase.a() - entitySize.a();
                entity.a(EnumMoveType.a, new Vec3D((double)f2, 0.0, (double)f2));
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setSize(net.minecraft.world.entity.Entity entity, EntitySize entitySize) {
        try {
            bQf.invoke(entity, entitySize);
            bPw.invoke(entity, entity.ay().n().c());
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static net.minecraft.world.entity.Entity teleportAcrossWorld(net.minecraft.world.entity.Entity entity, TeleportTransition teleportTransition) {
        if (entity.eh()) {
            return null;
        }
        NPC nPC = ((hz)entity).getNPC();
        if (nPC == null) {
            return null;
        }
        nPC.a(DespawnReason.PENDING_RESPAWN);
        nPC.i(new Location((World)teleportTransition.b().getWorld(), teleportTransition.c().g, teleportTransition.c().h, teleportTransition.c().i, teleportTransition.e(), teleportTransition.f()));
        net.minecraft.world.entity.Entity entity2 = ((CraftEntity)nPC.jw()).getHandle();
        entity2.k(teleportTransition.d());
        entity2.bt = entity.bt;
        return entity2;
    }

    public static void updateMinecraftAIState(NPC nPC, EntityInsentient entityInsentient) {
        if (nPC == null) {
            return;
        }
        if (nPC.ny()) {
            NMSImpl.restoreGoals(nPC, entityInsentient.cs, entityInsentient.ct);
            if (nPC.mU().has(bQB)) {
                try {
                    bPp.invoke(entityInsentient, nPC.mU().l1(bQB));
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
                nPC.mU().n0(bQB);
            }
        } else {
            NMSImpl.clearGoals(nPC, entityInsentient.cs, entityInsentient.ct);
            Map<?, ?> map = NMSImpl.getBehaviorMap((EntityLiving)entityInsentient);
            if (!nPC.mU().has(bQB) || map.size() > 0) {
                nPC.mU().a(bQB, entityInsentient.ev());
                try {
                    bPp.invoke(entityInsentient, entityInsentient.ev().h());
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }
        }
    }

    static {
        bQj = nL.h("424dWBSxiST/1BII5HltvJdzPHAMde/Ia7szmZO9ZNwQ3VJhg0MLhuZbH1rx6stTdcFZQKFoLlJm6glAdiysJeI=", -160018228);
        bQk = nL.h("8Z/jIyUvMSUd", 1646900752);
        bQl = nL.h("94tsKqthy1wWzNpm1g==", 887573796);
        bQm = nL.h("5t4lyB3Z45MS", -402106112);
        bQn = nL.h("tzqfjNozH2HDfXg=", 1467873713);
        bQo = nL.h("DqVKcHXeubSeRCBrwKSMMdbR9kqDQO7XMcEw9ece+CyGcCsq/XsWwDI=", 1765471445);
        bQp = nL.h("k6SlzL+G61JwoOxclckA7ayzQy4kq/5SdFb9cuiVOZARaaYgoMaODLach4+QwB2jBA==", -768021003);
        bQq = nL.h("rzS9Aw==", 229542305);
        bQr = nL.h("cf8N5vH0/FrqGsBg6/dGJMC0AAQssw==", 591662877);
        bQs = nL.h("J7Al2hGtE9zQqQ==", 2078637432);
        bQt = nL.h("SvTzj+cqFtLafspc+9vV", -139066152);
        bQu = nL.h("UDVljJQc+BvQtFjah6S66iiF7ChlxJeMs76co7PkDmCfayfoWZa7LF3Vv5za", -1146270480);
        bQv = nL.h("5Zs6Pg+ApSY=", 1745050846);
        bQw = nL.h("WBOjE657bk6wHXmWKNUi+PxZ8FuQ1uAVyZitZcVK7MZ5Hw==", 1092324256);
        bQx = nL.h("pEwh02MpmA1pMLsvHXSOP87vVTRyz7BK", -232133125);
        bQy = nL.h("m6ncCPN43W0vDi4mm7xzJgiOQq62Jbc=", -423037665);
        bQz = nL.h("qg==", -88011027);
        bQA = nL.h("Pu96FgBvtJIBmtLIFub6A89kmtKwLxRYGOqCTjCCN+Rzg2w=", 753384383);
        bQB = nL.h("eN5cxuA=", -410940646);
        bQC = nL.h("7UNf+9aMVBJYJ0VKKmhd6Rh9bU1Y7paCC9ofMHbEToOO3KBgjS13/VXMqTC7/xK+Xpx7jVDePSlU2qKs91Knalg=", 2022728950);
        bQD = nL.h("tmQ=", 589251497);
        bQE = nL.h("SA==", 92387144);
        bQF = nL.h("absdYw5AbHBAb8Ha", 1332018828);
        bQG = nL.h("lg==", 1316671383);
        bQH = nL.h("mg==", 455550049);
        bQI = nL.h("dA==", 96376706);
        bQJ = nL.h("Ijk=", -97952469);
        bQK = nL.h("eQ==", -181437645);
        bQL = nL.h("Fjg=", 1799978753);
        bQM = nL.h("UIg=", 1757181278);
        bQN = nL.h("9vmLQQ+fnypEt/4OQQ==", -2023815522);
        bQO = nL.h("aA==", -1207526547);
        bQP = nL.h("fQ==", 1571034569);
        bQQ = nL.h("0ys=", -47806218);
        bQR = nL.h("uio2qG29ivyYWoxd", 261929298);
        bQS = nL.h("dg==", 1691437487);
        bQT = nL.h("MbEG0CSw99pHQc57jFyNNhHOwSFauw==", 247362065);
        bQU = nL.h("oTrcFIbJB+NH", 1818793966);
        bQV = nL.h("99k=", 690311892);
        bQW = nL.h("zg==", -1171106440);
        bQX = nL.h("oA==", -810634089);
        bQY = nL.h("eQ==", 1838719831);
        bQZ = nL.h("fnfVTi3xOtwTPTTiKSOzB/dKPu10DMs9y+kFXVLlD5IQIp5eG8k=", 2000317377);
        bPj = lc.d(Armadillo.class, bQD);
        bPk = lc.d(AttributeProvider.class, Map.class);
        bPl = lc.c(AttributeProvider.class, Map.class);
        bPm = lc.d(AttributeMapBase.class, AttributeProvider.class);
        bPn = lc.c(BehaviorController.class, bQE);
        bPo = EnumSet.of(EntityType.POLAR_BEAR, new EntityType[]{EntityType.BEE, EntityType.SILVERFISH, EntityType.SHULKER, EntityType.ENDERMITE, EntityType.ENDER_DRAGON, EntityType.BAT, EntityType.SLIME, EntityType.DOLPHIN, EntityType.MAGMA_CUBE, EntityType.HORSE, EntityType.GHAST, EntityType.HAPPY_GHAST, EntityType.SHULKER, EntityType.PHANTOM});
        bPp = lc.e(EntityLiving.class, BehaviorController.class);
        bPq = lc.d(net.minecraft.world.entity.Entity.class, bQF);
        bPr = lc.a(PlayerChunkMap.class, bQG, true, EntityPlayer.class, Boolean.TYPE);
        CONNECTION_DISCONNECT_LISTENER = lc.d(NetworkManager.class, bQH);
        CONNECTION_PACKET_LISTENER = lc.d(NetworkManager.class, bQI);
        bPs = lc.e(CraftBossBar.class, BossBattleServer.class);
        bPt = (DataWatcherObject)lc.e(net.minecraft.world.entity.Entity.class, bQJ);
        ENDERDRAGON_CHECK_WALLS = lc.a(EntityEnderDragon.class, true, Boolean.TYPE, new Class[]{AxisAlignedBB.class});
        ENDERDRAGON_HURT = lc.a(EntityEnderDragon.class, bQK, true, WorldServer.class, List.class);
        ENDERDRAGON_KNOCKBACK = lc.a(EntityEnderDragon.class, bQG, true, WorldServer.class, List.class);
        bPv = (DataWatcherObject)lc.e(EntityEnderman.class, bQL);
        bPw = lc.d(net.minecraft.world.entity.Entity.class, bQM);
        bPx = lc.e(EntityFishSchool.class, Integer.TYPE);
        bPy = lc.e(EntityInsentient.class, NavigationAbstract.class);
        bPB = lc.c(net.minecraft.world.entity.Entity.class, bQN, false);
        bPC = lc.d(net.minecraft.world.entity.Entity.class, bQN, false);
        bPD = lc.e(EntityFallingBlock.class, IBlockData.class);
        bPE = lc.d(EntityFishingHook.class, bQO);
        bPF = lc.d(ControllerMoveFlying.class, Boolean.TYPE);
        bPG = lc.e(ControllerMoveFlying.class, Boolean.TYPE);
        FOX_SET_FACEPLANTED = lc.a(EntityFox.class, bQP, true, Boolean.TYPE);
        bPH = new Location(null, 0.0, 0.0, 0.0);
        bPI = new ConcurrentHashMap<UUID, Display.TextDisplay>();
        bPJ = new ConcurrentHashMap<UUID, Display.TextDisplay>();
        bPK = (DataWatcherObject)lc.e(Interaction.class, bQK);
        bPL = (DataWatcherObject)lc.e(Interaction.class, bQG);
        bPM = lc.c(EntityLiving.class, bQQ);
        bPN = lc.e(EntityInsentient.class, ControllerLook.class);
        bPP = lc.d(YggdrasilMinecraftSessionService.class, MinecraftClient.class);
        MOONRISE_IS_REAL_PLAYER = lc.d(EntityPlayer.class, bQR, false);
        bPQ = lc.d(ControllerMove.class, bQS);
        bPR = lc.a(NavigationAbstract.class, true, Pathfinder.class, new Class[]{Integer.TYPE});
        bPS = lc.d(NavigationAbstract.class, PathEntity.class);
        bPT = lc.c(NavigationAbstract.class, Pathfinder.class);
        bPU = lc.e(NavigationAbstract.class, net.minecraft.world.level.World.class);
        PAPER_LIVING_ENTITY_DETECT_EQUIPMENT_UPDATES = lc.a(EntityLiving.class, bQT, false, new Class[0]);
        PAPER_PLAYER_MOB_COUNTS = lc.c(EntityPlayer.class, bQU, false);
        bPV = lc.c(ClientboundPlayerInfoUpdatePacket.class, List.class);
        bPW = lc.c(EntityHuman.class, GameProfile.class);
        bPX = bPV;
        bPY = lc.d(EntityTrackerEntry.class, VecDeltaCodec.class);
        bPZ = lc.d(EntityPufferFish.class, bQV);
        bQa = lc.d(EntityPufferFish.class, bQE);
        RABBIT_TYPE_DATAWATCHER = (DataWatcherObject)lc.g(EntityRabbit.class, DataWatcherObject.class);
        bQb = lp.sW();
        bQc = lc.d(PlayerChunkMap.EntityTracker.class, EntityTrackerEntry.class);
        SERVER_ENTITY_TRACK_DELTA = lc.c(EntityTrackerEntry.class, bQO);
        SERVER_ENTITY_UPDATE_INTERVAL = lc.c(EntityTrackerEntry.class, bQW);
        bQe = lc.d(net.minecraft.world.entity.Entity.class, EntitySize.class);
        bQf = lc.e(net.minecraft.world.entity.Entity.class, EntitySize.class);
        bQi = lc.h(net.minecraft.world.entity.Entity.class, PlayerChunkMap.EntityTracker.class);
        WAITING_FOR_RESPAWN = lc.d(PlayerConnection.class, bQX);
        try {
            bPz = new CustomEntityRegistry(BuiltInRegistries.g);
            bPA = lc.b(BuiltInRegistries.class, bQY);
            bPA.invoke(bPz);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            Messaging.a(bQZ, throwable.getMessage());
        }
    }
}

