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
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Holder
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.ByteArrayTag
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.IntArrayTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.LongArrayTag
 *  net.minecraft.nbt.NumericTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.Connection
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.ComponentContents
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.network.chat.contents.PlainTextContents$LiteralContents
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundAddEntityPacket
 *  net.minecraft.network.protocol.game.ClientboundBundlePacket
 *  net.minecraft.network.protocol.game.ClientboundMoveEntityPacket$PosRot
 *  net.minecraft.network.protocol.game.ClientboundMoveEntityPacket$Rot
 *  net.minecraft.network.protocol.game.ClientboundOpenScreenPacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket$Entry
 *  net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket
 *  net.minecraft.network.protocol.game.ClientboundRotateHeadPacket
 *  net.minecraft.network.protocol.game.ClientboundSetCameraPacket
 *  net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket
 *  net.minecraft.network.protocol.game.ClientboundSetPassengersPacket
 *  net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket
 *  net.minecraft.network.protocol.game.VecDeltaCodec
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.network.syncher.SynchedEntityData$DataItem
 *  net.minecraft.network.syncher.SynchedEntityData$DataValue
 *  net.minecraft.resources.Identifier
 *  net.minecraft.server.dedicated.DedicatedPlayerList
 *  net.minecraft.server.dedicated.DedicatedServer
 *  net.minecraft.server.level.ChunkMap
 *  net.minecraft.server.level.ChunkMap$TrackedEntity
 *  net.minecraft.server.level.ServerBossEvent
 *  net.minecraft.server.level.ServerEntity
 *  net.minecraft.server.level.ServerEntity$Synchronizer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.server.network.ServerGamePacketListenerImpl
 *  net.minecraft.server.players.NameAndId
 *  net.minecraft.server.players.ServerOpList
 *  net.minecraft.server.players.ServerOpListEntry
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.tags.EntityTypeTags
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Display$BillboardConstraints
 *  net.minecraft.world.entity.Display$TextDisplay
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EntityDimensions
 *  net.minecraft.world.entity.EntityFluidInteraction
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.Interaction
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.entity.TamableAnimal
 *  net.minecraft.world.entity.ai.Brain
 *  net.minecraft.world.entity.ai.Brain$Visitor
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.ai.attributes.AttributeInstance
 *  net.minecraft.world.entity.ai.attributes.AttributeMap
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.ai.control.FlyingMoveControl
 *  net.minecraft.world.entity.ai.control.LookControl
 *  net.minecraft.world.entity.ai.control.MoveControl
 *  net.minecraft.world.entity.ai.goal.GoalSelector
 *  net.minecraft.world.entity.ai.navigation.GroundPathNavigation
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  net.minecraft.world.entity.ai.navigation.WallClimberNavigation
 *  net.minecraft.world.entity.animal.allay.Allay
 *  net.minecraft.world.entity.animal.armadillo.Armadillo
 *  net.minecraft.world.entity.animal.armadillo.Armadillo$ArmadilloState
 *  net.minecraft.world.entity.animal.axolotl.Axolotl
 *  net.minecraft.world.entity.animal.camel.Camel
 *  net.minecraft.world.entity.animal.dolphin.Dolphin
 *  net.minecraft.world.entity.animal.feline.Cat
 *  net.minecraft.world.entity.animal.fish.AbstractFish
 *  net.minecraft.world.entity.animal.fish.AbstractSchoolingFish
 *  net.minecraft.world.entity.animal.fish.Pufferfish
 *  net.minecraft.world.entity.animal.fox.Fox
 *  net.minecraft.world.entity.animal.panda.Panda
 *  net.minecraft.world.entity.animal.polarbear.PolarBear
 *  net.minecraft.world.entity.animal.rabbit.Rabbit
 *  net.minecraft.world.entity.animal.sniffer.Sniffer
 *  net.minecraft.world.entity.animal.sniffer.Sniffer$State
 *  net.minecraft.world.entity.animal.turtle.Turtle
 *  net.minecraft.world.entity.boss.enderdragon.EnderDragon
 *  net.minecraft.world.entity.boss.wither.WitherBoss
 *  net.minecraft.world.entity.decoration.Mannequin
 *  net.minecraft.world.entity.item.FallingBlockEntity
 *  net.minecraft.world.entity.monster.EnderMan
 *  net.minecraft.world.entity.monster.Shulker
 *  net.minecraft.world.entity.monster.piglin.Piglin
 *  net.minecraft.world.entity.monster.warden.Warden
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.FishingHook
 *  net.minecraft.world.entity.vehicle.minecart.AbstractMinecart
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.ContainerLevelAccess
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.EmptyBlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.PowderSnowBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.dimension.end.EnderDragonFight
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.pathfinder.Node
 *  net.minecraft.world.level.pathfinder.Path
 *  net.minecraft.world.level.pathfinder.PathFinder
 *  net.minecraft.world.level.pathfinder.PathType
 *  net.minecraft.world.level.portal.TeleportTransition
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  net.minecraft.world.scores.PlayerTeam
 *  net.minecraft.world.scores.Scoreboard
 *  net.minecraft.world.scores.Team$CollisionRule
 *  net.minecraft.world.scores.Team$Visibility
 *  net.minecraft.world.scores.TeamColor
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
 *  org.bukkit.craftbukkit.CraftServer
 *  org.bukkit.craftbukkit.CraftSound
 *  org.bukkit.craftbukkit.CraftWorld
 *  org.bukkit.craftbukkit.block.CraftBlock
 *  org.bukkit.craftbukkit.block.data.CraftBlockData
 *  org.bukkit.craftbukkit.boss.CraftBossBar
 *  org.bukkit.craftbukkit.command.CraftBlockCommandSender
 *  org.bukkit.craftbukkit.entity.CraftEntity
 *  org.bukkit.craftbukkit.entity.CraftPlayer
 *  org.bukkit.craftbukkit.util.CraftChatMessage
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
import com.sheldera.nexusnpc.nms.v26_2_R1.util.CustomEntityRegistry;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NexusEntityTracker;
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
import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nj;
import com.sheldera.practicebot.x.nk;
import com.sheldera.practicebot.x.nr;
import com.sheldera.practicebot.x.nv;
import com.sheldera.practicebot.x.nw;
import com.sheldera.practicebot.x.nx;
import com.sheldera.practicebot.x.ny;
import com.sheldera.practicebot.x.nz;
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
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.PlainTextContents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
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
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.dedicated.DedicatedPlayerList;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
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
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityFluidInteraction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Interaction;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.TamableAnimal;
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
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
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
import net.minecraft.world.scores.Team;
import net.minecraft.world.scores.TeamColor;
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
import org.bukkit.entity.Entity;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Ocelot;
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
    private static final MethodHandle bXh;
    private static final MethodHandle bXi;
    private static final MethodHandle bXj;
    private static final MethodHandle bXk;
    private static final MethodHandle bXl;
    private static final Set<org.bukkit.entity.EntityType> bXm;
    private static final MethodHandle bXn;
    private static final MethodHandle bXo;
    private static final MethodHandle bXp;
    private static final MethodHandle bXq;
    private static final MethodHandle bXr;
    private static final MethodHandle bXs;
    private static final MethodHandle bXt;
    private static final MethodHandle bXu;
    public static final MethodHandle CONNECTION_DISCONNECT_LISTENER;
    public static final MethodHandle CONNECTION_PACKET_LISTENER;
    private static final MethodHandle bXv;
    private static final EntityDataAccessor<Pose> bXw;
    private static final float bXx = 1.0f;
    public static final MethodHandle ENDERDRAGON_CHECK_WALLS;
    public static final MethodHandle ENDERDRAGON_HURT;
    public static final MethodHandle ENDERDRAGON_KNOCKBACK;
    private static final EntityDataAccessor<Boolean> bXy;
    private static final MethodHandle bXz;
    private static final MethodHandle bXA;
    private static final MethodHandle bXB;
    private static final MethodHandle bXC;
    private static final MethodHandle bXD;
    private static CustomEntityRegistry bXE;
    private static MethodHandle bPA;
    private static final MethodHandle bXF;
    private static final MethodHandle bXG;
    private static final MethodHandle bXH;
    private static final MethodHandle bXI;
    private static final MethodHandle bXJ;
    private static final MethodHandle bXK;
    public static final MethodHandle FOX_SET_FACEPLANTED;
    private static final Location bXL;
    private static final Map<UUID, Display.TextDisplay> bXM;
    private static final Map<UUID, Display.TextDisplay> bXN;
    private static final MethodHandle bXO;
    private static final MethodHandle bXP;
    private static final EntityDataAccessor<Float> bXQ;
    private static final EntityDataAccessor<Float> bXR;
    private static final MethodHandle bXS;
    private static final MethodHandle bXT;
    private static MethodHandle bPO;
    private static final MethodHandle bXU;
    public static final MethodHandle MOONRISE_IS_REAL_PLAYER;
    private static final MethodHandle bXV;
    private static final MethodHandle bXW;
    private static final MethodHandle bXX;
    private static final MethodHandle bXY;
    private static final MethodHandle bXZ;
    private static final MethodHandle bYa;
    public static final MethodHandle PAPER_LIVING_ENTITY_DETECT_EQUIPMENT_UPDATES;
    public static final MethodHandle PAPER_PLAYER_MOB_COUNTS;
    private static final MethodHandle bYb;
    private static final MethodHandle bYc;
    private static final MethodHandle bYd;
    private static final MethodHandle bYe;
    private static final MethodHandle bYf;
    private static final MethodHandle bYg;
    public static final EntityDataAccessor<Integer> RABBIT_TYPE_DATAWATCHER;
    private static final Random bYh;
    private static final MethodHandle bYi;
    public static final MethodHandle SERVER_ENTITY_TRACK_DELTA;
    public static final MethodHandle SERVER_ENTITY_UPDATE_INTERVAL;
    private static MethodHandle bQd;
    public static final MethodHandle bYj;
    public static final MethodHandle bYk;
    private static MethodHandle bQg;
    private static final MethodHandle bYl;
    private static MethodHandle bQh;
    private static final Collection<MethodHandle> bYm;
    public static final MethodHandle WAITING_FOR_RESPAWN;
    private static final /* synthetic */ String bYn;
    private static final /* synthetic */ String bYo;
    private static final /* synthetic */ String bYp;
    private static final /* synthetic */ String bYq;
    private static final /* synthetic */ String bYr;
    private static final /* synthetic */ String bYs;
    private static final /* synthetic */ String bYt;
    private static final /* synthetic */ String bYu;
    private static final /* synthetic */ String bYv;
    private static final /* synthetic */ String bYw;
    private static final /* synthetic */ String bYx;
    private static final /* synthetic */ String bYy;
    private static final /* synthetic */ String bYz;
    private static final /* synthetic */ String bYA;
    private static final /* synthetic */ String bYB;
    private static final /* synthetic */ String bYC;
    private static final /* synthetic */ String bYD;
    private static final /* synthetic */ String bYE;
    private static final /* synthetic */ String bYF;
    private static final /* synthetic */ String bYG;
    private static final /* synthetic */ String bYH;
    private static final /* synthetic */ String bYI;
    private static final /* synthetic */ String bYJ;
    private static final /* synthetic */ String bYK;
    private static final /* synthetic */ String bYL;
    private static final /* synthetic */ String bYM;
    private static final /* synthetic */ String bYN;
    private static final /* synthetic */ String bYO;
    private static final /* synthetic */ String bYP;
    private static final /* synthetic */ String bYQ;
    private static final /* synthetic */ String bYR;
    private static final /* synthetic */ String bYS;
    private static final /* synthetic */ String bYT;
    private static final /* synthetic */ String bYU;
    private static final /* synthetic */ String bYV;
    private static final /* synthetic */ String bYW;
    private static final /* synthetic */ String bYX;
    private static final /* synthetic */ String bYY;
    private static final /* synthetic */ String bYZ;
    private static final /* synthetic */ String bZa;
    private static final /* synthetic */ String bZb;
    private static final /* synthetic */ String bZc;
    private static final /* synthetic */ String bZd;
    private static final /* synthetic */ String bZe;
    private static final /* synthetic */ String bZf;
    private static final /* synthetic */ String bZg;
    private static final /* synthetic */ String bZh;
    private static final /* synthetic */ String bZi;
    private static final /* synthetic */ String bZj;
    private static final /* synthetic */ String bZk;
    private static final /* synthetic */ String bZl;
    private static final /* synthetic */ String bZm;
    private static final /* synthetic */ String bZn;
    private static final /* synthetic */ String bZo;
    private static final /* synthetic */ String bZp;
    private static final /* synthetic */ String bZq;
    private static final /* synthetic */ String bZr;
    private static final /* synthetic */ String bZs;
    private static final /* synthetic */ String bZt;
    private static final /* synthetic */ String bZu;
    private static final /* synthetic */ String bZv;
    private static final /* synthetic */ String bZw;
    private static final /* synthetic */ String bZx;

    public NMSImpl() {
        this.tj();
    }

    @Override
    public void activate(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        Long l2 = lc.sF();
        entity2.activatedTick = l2 != null ? l2 : (long)((ServerLevel)entity2.level()).getServer().getTickCount();
    }

    @Override
    public void addEntityToWorld(Entity entity, CreatureSpawnEvent.SpawnReason spawnReason, Consumer<Boolean> consumer) {
        boolean bl2 = bYn.equals(Bukkit.getName()) && entity instanceof org.bukkit.entity.Player;
        Runnable runnable = () -> {
            boolean bl3;
            Connection connection;
            net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
            ServerLevel serverLevel = (ServerLevel)entity2.level();
            ServerPlayer serverPlayer = bl2 ? (ServerPlayer)entity2 : null;
            Object object = serverPlayer == null ? null : NMSImpl.a(serverLevel);
            Connection connection2 = connection = serverPlayer == null ? null : NMSImpl.b(serverPlayer);
            if (object != null && connection != null && !NMSImpl.a(object, bYo, connection)) {
                NMSImpl.a(object, bYp, connection);
            }
            int n2 = -1;
            ChunkMap chunkMap = null;
            if (entity instanceof org.bukkit.entity.Player) {
                chunkMap = serverLevel.getChunkSource().chunkMap;
                n2 = chunkMap.serverViewDistance;
                chunkMap.serverViewDistance = -1;
            }
            try {
                bl3 = serverLevel.addFreshEntity(entity2, spawnReason);
            }
            finally {
                if (bl2) {
                    NMSImpl.removeCanvasNpcConnection(serverPlayer);
                }
                if (chunkMap != null) {
                    chunkMap.serverViewDistance = n2;
                }
            }
            consumer.accept(bl3);
        };
        if (SpigotUtil.oF()) {
            Location location = entity.getLocation();
            NexusCoreAPI.in().a(location.getWorld(), location.getBlockX() >> 4, location.getBlockZ() >> 4, runnable);
        } else {
            runnable.run();
        }
    }

    private static Connection b(ServerPlayer serverPlayer) {
        if (bXq == null) {
            return null;
        }
        try {
            return bXq.invoke(serverPlayer.connection);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    /*
     * Exception decompiling
     */
    private static boolean a(Object var0, String var1_1, Connection var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter$TooOptimisticMatchException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.getString(SwitchStringRewriter.java:404)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.access$600(SwitchStringRewriter.java:53)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter$SwitchStringMatchResultCollector.collectMatches(SwitchStringRewriter.java:368)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.ResetAfterTest.match(ResetAfterTest.java:24)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.KleeneN.match(KleeneN.java:24)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.MatchSequence.match(MatchSequence.java:26)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.ResetAfterTest.match(ResetAfterTest.java:23)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.rewriteComplex(SwitchStringRewriter.java:201)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.rewrite(SwitchStringRewriter.java:73)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:881)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static Object a(ServerLevel serverLevel) {
        if (bXr == null || bXs == null) {
            return null;
        }
        try {
            return bXs.invoke(bXr.invoke(serverLevel));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static boolean removeCanvasNpcConnection(ServerPlayer serverPlayer) {
        if (!bYn.equals(Bukkit.getName()) || serverPlayer == null || serverPlayer.level() == null) {
            return false;
        }
        Object object = NMSImpl.a(serverPlayer.level());
        Connection connection = NMSImpl.b(serverPlayer);
        return object != null && connection != null && NMSImpl.a(object, bYq, connection);
    }

    @Override
    public void addOrRemoveFromPlayerList(Entity entity, boolean bl2) {
        if (entity == null) {
            return;
        }
        ServerPlayer serverPlayer = (ServerPlayer)NMSImpl.getHandle(entity);
        if (serverPlayer.level() == null) {
            return;
        }
        List list = serverPlayer.level().players();
        boolean bl3 = false;
        if (bl2 && list.contains(serverPlayer)) {
            list.remove(serverPlayer);
            bl3 = true;
        } else if (!bl2 && !list.contains(serverPlayer)) {
            list.add(serverPlayer);
            bl3 = true;
        }
        if (!bl3) {
            return;
        }
        try {
            bXt.invokeExact(serverPlayer.level().getChunkSource().chunkMap, serverPlayer, !bl2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void attack(LivingEntity livingEntity, LivingEntity livingEntity2) {
        net.minecraft.world.entity.LivingEntity livingEntity3 = NMSImpl.b(livingEntity);
        net.minecraft.world.entity.LivingEntity livingEntity4 = NMSImpl.b(livingEntity2);
        if (livingEntity3 instanceof Player) {
            ((Player)livingEntity3).attack((net.minecraft.world.entity.Entity)livingEntity4);
            lh.ARM_SWING.play((org.bukkit.entity.Player)livingEntity3.getBukkitEntity());
            return;
        }
        boolean bl2 = livingEntity3.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE);
        if (livingEntity3 instanceof Mob && bl2) {
            ((Mob)livingEntity3).doHurtTarget((ServerLevel)livingEntity3.level(), (net.minecraft.world.entity.Entity)livingEntity4);
            return;
        }
        float f2 = (float)(bl2 ? livingEntity3.getAttributeValue(Attributes.ATTACK_DAMAGE) : 1.0);
        DamageSource damageSource = livingEntity4.damageSources().mobAttack(livingEntity3);
        f2 = EnchantmentHelper.modifyDamage((ServerLevel)((ServerLevel)livingEntity3.level()), (ItemStack)livingEntity3.getWeaponItem(), (net.minecraft.world.entity.Entity)livingEntity4, (DamageSource)damageSource, (float)f2);
        boolean bl3 = livingEntity4.hurtServer((ServerLevel)livingEntity3.level(), livingEntity4.damageSources().mobAttack(livingEntity3), f2);
        if (!bl3) {
            return;
        }
        float f3 = EnchantmentHelper.modifyKnockback((ServerLevel)((ServerLevel)livingEntity3.level()), (ItemStack)livingEntity3.getWeaponItem(), (net.minecraft.world.entity.Entity)livingEntity4, (DamageSource)damageSource, (float)((float)livingEntity3.getAttributeValue(Attributes.ATTACK_KNOCKBACK)));
        if (f3 > 0.0f) {
            livingEntity4.knockback((double)(f3 * 0.5f), (double)Mth.sin((double)(livingEntity3.getYRot() * ((float)Math.PI / 180))), (double)(-Mth.cos((double)(livingEntity3.getYRot() * ((float)Math.PI / 180)))), damageSource, f2, false, EntityKnockbackEvent.KnockbackCause.ENTITY_ATTACK);
            livingEntity3.setDeltaMovement(livingEntity3.getDeltaMovement().multiply(0.6, 1.0, 0.6));
        }
        livingEntity3.setLastHurtMob((net.minecraft.world.entity.Entity)livingEntity4);
        EnchantmentHelper.doPostAttackEffects((ServerLevel)((ServerLevel)livingEntity3.level()), (net.minecraft.world.entity.Entity)livingEntity4, (DamageSource)damageSource);
    }

    @Override
    public void cancelMoveDestination(Entity entity) {
        nr nr2 = nr.from(NMSImpl.getHandle(entity));
        if (nr2 == null) {
            return;
        }
        MoveControl moveControl = nr2.getMoveControl();
        if (moveControl instanceof nj) {
            ((nj)moveControl).moving = false;
        } else {
            try {
                bXV.invoke(moveControl, null);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    @Override
    public boolean canNavigateTo(Entity entity, Location location, NavigatorParameters navigatorParameters) {
        PathNavigation pathNavigation = NMSImpl.getNavigation(entity);
        return pathNavigation.createPath(BlockPos.containing((double)location.getX(), (double)location.getY(), (double)location.getZ()), 1) != null;
    }

    public Iterable<Object> createBundlePacket(List list) {
        return list.isEmpty() ? ImmutableList.of() : ImmutableList.of((Object)new ClientboundBundlePacket((Iterable)list));
    }

    @Override
    public kV createPacketTracker(Entity entity, kW kW2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        Set set = Sets.newIdentityHashSet();
        ServerEntity serverEntity = new ServerEntity((ServerLevel)entity2.level(), entity2, entity2.getType().updateInterval(), entity2.getType().trackDeltas(), (ServerEntity.Synchronizer)new nw(this, kW2), set);
        EnumMap enumMap = Maps.newEnumMap(EquipmentSlot.class);
        return new nx(this, entity2, serverEntity, set, kW2, enumMap);
    }

    @Override
    public GameProfile fillProfileProperties(GameProfile gameProfile, boolean bl2) {
        if (Bukkit.isPrimaryThread()) {
            throw new IllegalStateException(bYr);
        }
        MinecraftSessionService minecraftSessionService = ((CraftServer)Bukkit.getServer()).getServer().services().sessionService();
        if (!(minecraftSessionService instanceof YggdrasilMinecraftSessionService)) {
            return minecraftSessionService.fetchProfile(gameProfile.id(), bl2).profile();
        }
        URL uRL = HttpAuthenticationService.constantURL((String)(gw.AUTH_SERVER_URL.asString() + UndashedUuid.toString((UUID)gameProfile.id())));
        uRL = HttpAuthenticationService.concatenateURL((URL)uRL, (String)(bYs + !bl2));
        MinecraftClient minecraftClient = bXU.invoke(minecraftSessionService);
        MinecraftProfilePropertiesResponse minecraftProfilePropertiesResponse = (MinecraftProfilePropertiesResponse)minecraftClient.get(uRL, MinecraftProfilePropertiesResponse.class);
        return minecraftProfilePropertiesResponse.profile();
    }

    @Override
    public BlockBreaker getBlockBreaker(Entity entity, org.bukkit.block.Block block, BlockBreaker$BlockBreakerConfiguration blockBreaker$BlockBreakerConfiguration) {
        return new nH(entity, block, blockBreaker$BlockBreakerConfiguration);
    }

    public BossBar getBossBar(Entity entity) {
        EnderDragonFight enderDragonFight;
        ServerBossEvent serverBossEvent = null;
        try {
            if (entity.getType() == org.bukkit.entity.EntityType.WITHER) {
                serverBossEvent = ((WitherBoss)NMSImpl.getHandle((Entity)entity)).bossEvent;
            } else if (entity.getType() == org.bukkit.entity.EntityType.ENDER_DRAGON && (enderDragonFight = ((EnderDragon)NMSImpl.getHandle(entity)).getDragonFight()) != null) {
                serverBossEvent = enderDragonFight.dragonEvent;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        if (serverBossEvent == null) {
            return null;
        }
        enderDragonFight = Bukkit.createBossBar((String)"", (BarColor)BarColor.BLUE, (BarStyle)BarStyle.SEGMENTED_10, (BarFlag[])new BarFlag[0]);
        try {
            bXv.invoke((BossBar)enderDragonFight, serverBossEvent);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return enderDragonFight;
    }

    @Override
    public BoundingBox getBoundingBox(Entity entity) {
        return nv.wrap(NMSImpl.getHandle(entity).getBoundingBox());
    }

    @Override
    public BoundingBox getCollisionBox(Object object) {
        return nv.wrap(((CraftBlockData)object).getState().getCollisionShape((BlockGetter)EmptyBlockGetter.INSTANCE, BlockPos.ZERO, CollisionContext.empty()).bounds());
    }

    @Override
    public BoundingBox getCollisionBox(org.bukkit.block.Block block) {
        ServerLevel serverLevel = ((CraftWorld)block.getWorld()).getHandle();
        VoxelShape voxelShape = NMSImpl.h(block).getCollisionShape((BlockGetter)serverLevel, ((CraftBlock)block).getPosition());
        return voxelShape.isEmpty() ? BoundingBox.aIu : nv.wrap(voxelShape.bounds());
    }

    @Override
    public Map<String, Object> getComponentMap(org.bukkit.inventory.ItemStack itemStack) {
        CompoundTag compoundTag;
        Serializable serializable;
        if (bPO == null) {
            serializable = itemStack.getItemMeta().getClass();
            while (!((Class)serializable).getName().contains(bYt)) {
                serializable = ((Class)serializable).getSuperclass();
            }
            bPO = lc.c(serializable, bYu);
        }
        serializable = Maps.newHashMap(lf.super.getComponentMap(itemStack));
        try {
            compoundTag = bPO.invoke(itemStack.getItemMeta());
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return serializable;
        }
        if (compoundTag == null) {
            return serializable;
        }
        serializable.put(bYv, NMSImpl.a((Tag)compoundTag));
        return serializable;
    }

    @Override
    public Location getDestination(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        nr nr2 = nr.from(entity2);
        if (nr2 == null) {
            return null;
        }
        MoveControl moveControl = nr2.getMoveControl();
        if (moveControl.hasWanted()) {
            return new Location(entity.getWorld(), moveControl.getWantedX(), moveControl.getWantedY(), moveControl.getWantedZ());
        }
        if (nr2.getNavigation().isDone()) {
            return null;
        }
        Vec3 vec3 = nr2.getNavigation().getPath().getNextEntityPos(entity2);
        return new Location(entity.getWorld(), vec3.x(), vec3.y(), vec3.z());
    }

    @Override
    public float getForwardBackwardMovement(Entity entity) {
        if (!entity.getType().isAlive()) {
            return Float.NaN;
        }
        net.minecraft.world.entity.LivingEntity livingEntity = NMSImpl.b((LivingEntity)entity);
        return livingEntity.zza;
    }

    @Override
    public GameProfileRepository getGameProfileRepository() {
        return ((CraftServer)Bukkit.getServer()).getServer().services().profileRepository();
    }

    @Override
    public float getHeadYaw(Entity entity) {
        if (!(entity instanceof LivingEntity)) {
            return entity.getLocation().getYaw();
        }
        return NMSImpl.b((LivingEntity)entity).getYHeadRot();
    }

    @Override
    public List<kU> getMetadata(Entity entity) {
        SynchedEntityData synchedEntityData = NMSImpl.getHandle(entity).getEntityData();
        return synchedEntityData.getNonDefaultValues().stream().map(dataValue -> new kU(dataValue.id(), EntityDataSerializers.getSerializedId((EntityDataSerializer)dataValue.serializer()), dataValue.value())).collect(Collectors.toList());
    }

    @Override
    public float getMovementSpeed(Entity entity) {
        if (entity == null || !(entity instanceof LivingEntity)) {
            return 1.0f;
        }
        net.minecraft.world.entity.LivingEntity livingEntity = NMSImpl.b((LivingEntity)entity);
        if (livingEntity == null) {
            return 1.0f;
        }
        return (float)livingEntity.getAttributeBaseValue(Attributes.MOVEMENT_SPEED);
    }

    @Override
    public kV getPacketTracker(Entity entity) {
        ServerLevel serverLevel = (ServerLevel)NMSImpl.getHandle(entity).level();
        ChunkMap.TrackedEntity trackedEntity = (ChunkMap.TrackedEntity)serverLevel.getChunkSource().chunkMap.entityMap.get(entity.getEntityId());
        if (trackedEntity == null) {
            return null;
        }
        return new ny(this, trackedEntity);
    }

    @Override
    public List<Entity> getPassengers(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null || entity2.passengers == null) {
            return new ArrayList<Entity>();
        }
        return Lists.transform((List)entity2.passengers, net.minecraft.world.entity.Entity::getBukkitEntity);
    }

    @Override
    public GameProfile getProfile(org.bukkit.entity.Player player) {
        return ((Player)NMSImpl.b((LivingEntity)player)).getGameProfile();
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
        return (float)(entity3.getPassengerRidingPosition((net.minecraft.world.entity.Entity)NMSImpl.getHandle((Entity)entity2)).y - entity3.position().y);
    }

    @Override
    public String getSoundPath(Sound sound) {
        try {
            SoundEvent soundEvent = CraftSound.bukkitToMinecraft((Sound)sound);
            if (soundEvent == null) {
                throw new CommandException(bYw);
            }
            return soundEvent.location().getPath();
        }
        catch (Throwable throwable) {
            throw new CommandException(bYw);
        }
    }

    @Override
    public Entity getSource(BlockCommandSender blockCommandSender) {
        net.minecraft.world.entity.Entity entity = ((CraftBlockCommandSender)blockCommandSender).getWrapper().getEntity();
        return entity != null ? entity.getBukkitEntity() : null;
    }

    @Override
    public float getStepHeight(Entity entity) {
        return NMSImpl.getHandle(entity).maxUpStep();
    }

    @Override
    public ht getTargetNavigator(Entity entity, Iterable<Vector> iterable, NavigatorParameters navigatorParameters) {
        ArrayList arrayList = Lists.newArrayList((Iterable)Iterables.transform(iterable, vector -> new Node(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ())));
        Node node = arrayList.size() > 0 ? (Node)arrayList.get(arrayList.size() - 1) : null;
        Path path = new Path((List)arrayList, node != null ? new BlockPos(node.x, node.y, node.z) : null, true);
        return this.a(entity, navigatorParameters, pathNavigation -> pathNavigation.moveTo(path, (double)navigatorParameters.jh()));
    }

    @Override
    public ht getTargetNavigator(Entity entity, Location location, NavigatorParameters navigatorParameters) {
        return this.a(entity, navigatorParameters, pathNavigation -> pathNavigation.moveTo(location.getX(), location.getY(), location.getZ(), (double)navigatorParameters.jh()));
    }

    private ht a(Entity entity, NavigatorParameters navigatorParameters, Function<PathNavigation, Boolean> function) {
        float f2;
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        entity2.setOnGround(true);
        PathNavigation pathNavigation = NMSImpl.getNavigation(entity);
        float f3 = f2 = entity2 instanceof nr ? ((nr)entity2).getPathfindingMalus(PathType.WATER) : ((Mob)entity2).getPathfindingMalus(PathType.WATER);
        if (navigatorParameters.iP() && f2 >= 0.0f) {
            if (entity2 instanceof nr) {
                ((nr)entity2).setPathfindingMalus(PathType.WATER, f2 + 1.0f);
            } else {
                ((Mob)entity2).setPathfindingMalus(PathType.WATER, f2 + 1.0f);
            }
        }
        pathNavigation.getNodeEvaluator().setCanOpenDoors(navigatorParameters.c(DoorExaminer.class));
        return new nz(this, pathNavigation, navigatorParameters, entity, f2, entity2, function);
    }

    @Override
    public hx getTargetNavigator(Entity entity, Entity entity2, NavigatorParameters navigatorParameters) {
        PathNavigation pathNavigation = NMSImpl.getNavigation(entity);
        return pathNavigation == null ? null : new nC(entity, pathNavigation, entity2, navigatorParameters);
    }

    @Override
    public Entity getVehicle(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null) {
            return null;
        }
        net.minecraft.world.entity.Entity entity3 = entity2.getVehicle();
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
        net.minecraft.world.entity.LivingEntity livingEntity = NMSImpl.b((LivingEntity)entity);
        return livingEntity.xxa;
    }

    @Override
    public float getYaw(Entity entity) {
        return NMSImpl.getHandle(entity).getYRot();
    }

    @Override
    public boolean isOnGround(Entity entity) {
        return NMSImpl.getHandle(entity).onGround();
    }

    @Override
    public boolean isSneaking(Entity entity) {
        if (entity instanceof org.bukkit.entity.Player) {
            return ((org.bukkit.entity.Player)entity).isSneaking();
        }
        return NMSImpl.getHandle(entity).getPose() == Pose.CROUCHING;
    }

    @Override
    public boolean isSolid(org.bukkit.block.Block block) {
        BlockState blockState = NMSImpl.h(block);
        return blockState.isSuffocating((BlockGetter)((CraftWorld)block.getWorld()).getHandle(), new BlockPos(block.getX(), block.getY(), block.getZ()));
    }

    @Override
    public boolean isValid(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        return entity2.valid && entity2.isAlive();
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
        this.a(commandManager, SulfurCubeTrait.class);
        this.a(commandManager, VexTrait.class);
        this.a(commandManager, SnowmanTrait.class);
        this.a(commandManager, TextDisplayTrait.class);
        this.a(commandManager, TropicalFishTrait.class);
        this.a(commandManager, VillagerTrait.class);
        this.a(commandManager, WardenTrait.class);
    }

    private void tj() {
        hc.a(org.bukkit.entity.EntityType.PLAYER, mY.class);
    }

    @Override
    public void look(Entity entity, float f2, float f3) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null) {
            return;
        }
        f2 = lp.o(f2);
        entity2.setYRot(f2);
        this.setHeadYaw(entity, f2);
        entity2.setXRot(f3);
    }

    @Override
    public void look(Entity entity, Location location, boolean bl2, boolean bl3) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (bl3 || bl2 || bXm.contains(entity2.getBukkitEntity().getType()) || !(entity2 instanceof Mob) && !(entity2 instanceof nr)) {
            double d2;
            double d3;
            Location location2 = entity.getLocation(bXL);
            double d4 = location.getX() - location2.getX();
            double d5 = location.getY() - location2.getY();
            double d6 = location.getZ() - location2.getZ();
            double d7 = Math.sqrt(d4 * d4 + d6 * d6);
            double d8 = Math.sqrt(d7 * d7 + d5 * d5);
            double d9 = d3 = d7 == 0.0 ? 0.0 : Math.toDegrees(Math.acos(d4 / d7));
            double d10 = d8 == 0.0 ? 0.0 : (d2 = Math.toDegrees(Math.acos(d5 / d8)) - (double)(entity2.getBukkitEntity().getType() == org.bukkit.entity.EntityType.PHANTOM ? 45 : 90));
            if (d6 < 0.0) {
                d3 += Math.abs(180.0 - d3) * 2.0;
            }
            d3 = entity2.getBukkitEntity().getType() == org.bukkit.entity.EntityType.ENDER_DRAGON ? (double)lp.a((Entity)entity2.getBukkitEntity(), d4, d6) : (d3 -= 90.0);
            if (bl2) {
                this.setHeadYaw(entity, (float)d3);
            } else {
                this.look(entity, (float)d3, (float)d2);
            }
            return;
        }
        if (entity2 instanceof Mob) {
            ((Mob)entity2).getLookControl().setLookAt(location.getX(), location.getY(), location.getZ(), (float)((Mob)entity2).getHeadRotSpeed(), (float)((Mob)entity2).getMaxHeadXRot());
            while (((net.minecraft.world.entity.LivingEntity)entity2).yHeadRot >= 180.0f) {
                ((net.minecraft.world.entity.LivingEntity)entity2).yHeadRot -= 360.0f;
            }
            while (((net.minecraft.world.entity.LivingEntity)entity2).yHeadRot < -180.0f) {
                ((net.minecraft.world.entity.LivingEntity)entity2).yHeadRot += 360.0f;
            }
        } else if (entity2 instanceof hz) {
            ((hz)entity2).getNPC().l(RotationTrait.class).getPhysicalSession().n(location);
        }
    }

    @Override
    public void look(Entity entity, Entity entity2) {
        net.minecraft.world.entity.Entity entity3 = NMSImpl.getHandle(entity);
        net.minecraft.world.entity.Entity entity4 = NMSImpl.getHandle(entity2);
        if (bXm.contains(entity3.getBukkitEntity().getType()) || !(entity3 instanceof Mob) && !(entity3 instanceof nr)) {
            if (entity2 instanceof LivingEntity) {
                this.look(entity, ((LivingEntity)entity2).getEyeLocation(), false, true);
            } else {
                this.look(entity, entity2.getLocation(), false, true);
            }
        } else if (entity3 instanceof Mob) {
            ((Mob)entity3).getLookControl().setLookAt(entity4, (float)((Mob)entity3).getHeadRotSpeed(), (float)((Mob)entity3).getMaxHeadXRot());
            while (((net.minecraft.world.entity.LivingEntity)entity3).yHeadRot >= 180.0f) {
                ((net.minecraft.world.entity.LivingEntity)entity3).yHeadRot -= 360.0f;
            }
            while (((net.minecraft.world.entity.LivingEntity)entity3).yHeadRot < -180.0f) {
                ((net.minecraft.world.entity.LivingEntity)entity3).yHeadRot += 360.0f;
            }
        } else if (entity3 instanceof hz) {
            ((hz)entity3).getNPC().l(RotationTrait.class).getPhysicalSession().l(entity2);
        }
    }

    @Override
    public void markPoseDirty(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        entity2.getEntityData().markDirty(bXw);
    }

    @Override
    public void mount(Entity entity, Entity entity2) {
        net.minecraft.world.entity.Entity entity3 = NMSImpl.getHandle(entity2);
        if (entity3 == null) {
            return;
        }
        entity3.startRiding(NMSImpl.getHandle(entity), true, true);
    }

    @Override
    public InventoryView openAnvilInventory(org.bukkit.entity.Player player, Inventory inventory, String string) {
        ServerPlayer serverPlayer = (ServerPlayer)NMSImpl.b((LivingEntity)player);
        nF nF2 = new nF(this, serverPlayer.nextContainerCounter(), serverPlayer.getInventory(), ContainerLevelAccess.create((Level)serverPlayer.level(), (BlockPos)new BlockPos(0, 0, 0)), inventory);
        nF2.setTitle((Component)MutableComponent.create((ComponentContents)new PlainTextContents.LiteralContents(string == null ? "" : string)));
        nF2.getBukkitView().setItem(0, inventory.getItem(0));
        nF2.getBukkitView().setItem(1, inventory.getItem(1));
        nF2.checkReachable = false;
        serverPlayer.connection.send((Packet)new ClientboundOpenScreenPacket(nF2.containerId, nF2.getType(), nF2.getTitle()));
        serverPlayer.containerMenu = nF2;
        serverPlayer.initMenu((AbstractContainerMenu)nF2);
        return nF2.getBukkitView();
    }

    @Override
    public void playAnimation(lh lh2, org.bukkit.entity.Player player, Iterable<org.bukkit.entity.Player> iterable) {
        nJ.play(lh2, player, iterable);
    }

    @Override
    public Runnable playerTicker(NPC nPC, org.bukkit.entity.Player player) {
        ServerPlayer serverPlayer = (ServerPlayer)NMSImpl.b((LivingEntity)player);
        return () -> {
            if (!player.isValid()) {
                return;
            }
            serverPlayer.doTick();
        };
    }

    @Override
    public void positionInteractionText(org.bukkit.entity.Player player, Entity entity, Entity entity2, double d2) {
        NMSImpl.sendPacket(player, new ClientboundBundlePacket(List.of(new ClientboundSetEntityDataPacket(entity.getEntityId(), List.of(new SynchedEntityData.DataItem(bXR, (Object)Float.valueOf(0.05f)).value(), new SynchedEntityData.DataItem(bXQ, (Object)Float.valueOf((float)(d2 += (double)this.getRidingHeightOffset(entity, entity2)))).value())))));
    }

    @Override
    public void registerEntityClass(Class<?> clazz, Object object) {
        if (bXE == null) {
            return;
        }
        EntityType entityType = (EntityType)object;
        Class<?> clazz2 = clazz;
        while ((clazz2 = clazz2.getSuperclass()) != null && net.minecraft.world.entity.Entity.class.isAssignableFrom(clazz2)) {
            Identifier identifier = bXE.getKey(entityType);
            if (identifier == null || entityType == null) continue;
            int n2 = bXE.getId(entityType);
            bXE.put(n2, identifier, entityType);
            return;
        }
        throw new IllegalArgumentException(bYx + clazz.toString());
    }

    private void a(CommandManager commandManager, Class<? extends Trait> clazz) {
        NexusCoreAPI.iq().b(TraitInfo.x(clazz));
        commandManager.d(clazz);
    }

    @Override
    public void remove(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (!entity2.isRemoved()) {
            entity2.remove(Entity.RemovalReason.DISCARDED);
        }
    }

    @Override
    public void removeFromServerPlayerList(org.bukkit.entity.Player player) {
        ServerPlayer serverPlayer = (ServerPlayer)NMSImpl.b((LivingEntity)player);
        ((CraftServer)Bukkit.getServer()).getHandle().players.remove(serverPlayer);
    }

    @Override
    public void removeFromWorld(Entity entity) {
        Preconditions.checkNotNull((Object)entity);
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        ((ServerLevel)entity2.level()).getChunkSource().removeEntity(entity2);
    }

    @Override
    public void removeHookIfNecessary(FishHook fishHook) {
        FishingHook fishingHook = (FishingHook)NMSImpl.getHandle((Entity)fishHook);
        net.minecraft.world.entity.Entity entity = fishingHook.getHookedIn();
        if (entity == null) {
            return;
        }
        NPC nPC = NexusCoreAPI.il().e((Entity)entity.getBukkitEntity());
        if (nPC != null && nPC.nt()) {
            fishingHook.hookedIn = null;
            fishingHook.getBukkitEntity().remove();
        }
    }

    @Override
    public void replaceTrackerEntry(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        ChunkMap chunkMap = ((ServerLevel)entity2.level()).getChunkSource().chunkMap;
        if (SpigotUtil.oF()) {
            try {
                ServerLevel serverLevel = (ServerLevel)NMSImpl.getHandle(entity).level();
                ChunkMap.TrackedEntity trackedEntity = NMSImpl.c(entity2);
                if (trackedEntity == null) {
                    return;
                }
                NexusEntityTracker nexusEntityTracker = new NexusEntityTracker(serverLevel.getChunkSource().chunkMap, trackedEntity);
                NexusEntityTracker.a(trackedEntity, nexusEntityTracker);
                try {
                    bXG.invoke(entity2, nexusEntityTracker);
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
        ChunkMap.TrackedEntity trackedEntity = (ChunkMap.TrackedEntity)chunkMap.entityMap.get(entity.getEntityId());
        if (trackedEntity == null) {
            return;
        }
        trackedEntity.broadcastRemoved();
        NexusEntityTracker nexusEntityTracker = new NexusEntityTracker(chunkMap, trackedEntity);
        for (MethodHandle methodHandle : bYm) {
            try {
                methodHandle.invoke(entity2, nexusEntityTracker);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        chunkMap.entityMap.put(entity.getEntityId(), (Object)nexusEntityTracker);
    }

    @Override
    public void sendCameraPacket(org.bukkit.entity.Player player, Entity entity) {
        NMSImpl.sendPacket(player, new ClientboundSetCameraPacket(NMSImpl.getHandle(entity)));
    }

    @Override
    public void sendComponent(org.bukkit.entity.Player player, Object object) {
        ((ServerPlayer)NMSImpl.b((LivingEntity)player)).sendSystemMessage((Component)object);
    }

    @Override
    public void sendPositionUpdate(Entity entity, Iterable<org.bukkit.entity.Player> iterable, boolean bl2, Float f2, Float f3, Float f4) {
        List<Packet<?>> list = NMSImpl.getPositionUpdate(entity, bl2, f2, f3, f4);
        for (org.bukkit.entity.Player player : iterable) {
            NMSImpl.sendPackets(player, list);
        }
    }

    @Override
    public boolean sendTabListAdd(org.bukkit.entity.Player player, org.bukkit.entity.Player player2) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)player2);
        ServerPlayer serverPlayer = ((CraftPlayer)player2).getHandle();
        ClientboundPlayerInfoUpdatePacket clientboundPlayerInfoUpdatePacket = ClientboundPlayerInfoUpdatePacket.createPlayerInitializing(Arrays.asList(serverPlayer));
        boolean bl2 = serverPlayer instanceof hz ? !((hz)serverPlayer).getNPC().nx() : true;
        ClientboundPlayerInfoUpdatePacket.Entry entry = new ClientboundPlayerInfoUpdatePacket.Entry(serverPlayer.getUUID(), serverPlayer.getGameProfile(), bl2, serverPlayer.connection.latency(), serverPlayer.gameMode.getGameModeForPlayer(), (Component)(bl2 ? serverPlayer.getTabListDisplayName() : Component.empty()), false, serverPlayer.listOrder, serverPlayer.getChatSession() == null ? null : serverPlayer.getChatSession().asData());
        try {
            bYd.invoke(clientboundPlayerInfoUpdatePacket, Lists.newArrayList((Object[])new ClientboundPlayerInfoUpdatePacket.Entry[]{entry}));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        NMSImpl.sendPacket(player, clientboundPlayerInfoUpdatePacket);
        return true;
    }

    @Override
    public void sendTabListRemove(org.bukkit.entity.Player player, Collection<org.bukkit.entity.Player> collection) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull(collection);
        NMSImpl.sendPacket(player, new ClientboundPlayerInfoRemovePacket(collection.stream().map(OfflinePlayer::getUniqueId).collect(Collectors.toList())));
    }

    @Override
    public void sendTeamPacket(org.bukkit.entity.Player player, Team team, int n2) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)team);
        if (bQh == null) {
            bQh = lc.c(team.getClass(), bYy);
        }
        try {
            PlayerTeam playerTeam = bQh.invoke(team);
            if (n2 == 1) {
                NMSImpl.sendPacket(player, ClientboundSetPlayerTeamPacket.createRemovePacket((PlayerTeam)playerTeam));
            } else {
                NMSImpl.sendPacket(player, ClientboundSetPlayerTeamPacket.createAddOrModifyPacket((PlayerTeam)playerTeam, (n2 == 0 ? 1 : 0) != 0));
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void setAggressive(Entity entity, boolean bl2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (!(entity2 instanceof Mob)) {
            return;
        }
        ((Mob)entity2).setAggressive(bl2);
    }

    @Override
    public void setAllayDancing(Entity entity, boolean bl2) {
        Allay allay = (Allay)NMSImpl.getHandle(entity);
        allay.setDancing(bl2);
    }

    @Override
    public void setArmadilloState(Entity entity, jZ jZ2) {
        Armadillo.ArmadilloState armadilloState = Armadillo.ArmadilloState.IDLE;
        switch (jZ2) {
            case IDLE: {
                armadilloState = Armadillo.ArmadilloState.IDLE;
                break;
            }
            case ROLLING_UP: {
                armadilloState = Armadillo.ArmadilloState.ROLLING;
                break;
            }
            case ROLLING_OUT: {
                armadilloState = Armadillo.ArmadilloState.UNROLLING;
                break;
            }
            case SCARED: {
                armadilloState = Armadillo.ArmadilloState.SCARED;
            }
        }
        ((Armadillo)NMSImpl.getHandle(entity)).switchToState(armadilloState);
    }

    @Override
    public void setBodyYaw(Entity entity, float f2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 instanceof net.minecraft.world.entity.LivingEntity) {
            ((net.minecraft.world.entity.LivingEntity)entity2).yBodyRotO = f2;
        }
        entity2.setYBodyRot(f2);
        entity2.setYRot(f2);
    }

    @Override
    public void setBoundingBox(Entity entity, BoundingBox boundingBox) {
        NMSImpl.getHandle(entity).setBoundingBox(nv.convert(boundingBox));
    }

    @Override
    public void setCamelPose(Entity entity, kb kb2) {
        if (entity.getType() != org.bukkit.entity.EntityType.CAMEL) {
            throw new IllegalStateException();
        }
        Camel camel = (Camel)NMSImpl.getHandle(entity);
        switch (kb2) {
            case STANDING: {
                if (!camel.isStanding()) {
                    camel.standUp();
                }
                return;
            }
            case SITTING: {
                if (!camel.isCamelSitting()) {
                    camel.sitDown();
                }
                return;
            }
            case PANIC: {
                if (!camel.isPanicking()) {
                    camel.standUpInstantly();
                }
                return;
            }
        }
    }

    @Override
    public void setCustomName(Entity entity, Object object, String string) {
        NMSImpl.getHandle(entity).setCustomName((Component)object);
    }

    @Override
    public void setDestination(Entity entity, double d2, double d3, double d4, float f2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null) {
            return;
        }
        nr nr2 = nr.from(entity2);
        if (nr2 != null) {
            nr2.getMoveControl().setWantedPosition(d2, d3, d4, (double)f2);
        }
    }

    @Override
    public void setDimensions(Entity entity, EntityDim entityDim) {
        NMSImpl.setSize(NMSImpl.getHandle(entity), EntityDimensions.fixed((float)entityDim.width, (float)entityDim.height));
    }

    @Override
    public void setEndermanAngry(Enderman enderman, boolean bl2) {
        if (bXy == null) {
            return;
        }
        NMSImpl.b((LivingEntity)enderman).getEntityData().set(bXy, (Object)bl2);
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
        ((net.minecraft.world.entity.LivingEntity)NMSImpl.getHandle(entity)).setYHeadRot(lp.o(f2));
    }

    @Override
    public void setLocationDirectly(Entity entity, Location location) {
        if (!(!SpigotUtil.oF() || location.getWorld() == entity.getWorld() && NexusCoreAPI.in().k(location) && NexusCoreAPI.in().i(entity))) {
            SpigotUtil.a(entity, location);
            return;
        }
        NMSImpl.getHandle(entity).snapTo(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }

    @Override
    public void setLyingDown(Entity entity, boolean bl2) {
        ((Cat)NMSImpl.getHandle(entity)).setLying(bl2);
    }

    @Override
    public void setMannequinDescription(Entity entity, Object object) {
        ((Mannequin)NMSImpl.getHandle(entity)).setDescription((Component)object);
    }

    @Override
    public void setNavigationTarget(Entity entity, Entity entity2, float f2) {
        NMSImpl.getNavigation(entity).moveTo(NMSImpl.getHandle(entity2), (double)f2);
    }

    @Override
    public void setNavigationType(Entity entity, ld ld2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (!(entity2 instanceof Mob)) {
            return;
        }
        Mob mob = (Mob)entity2;
        switch (ld2) {
            case GROUND: {
                try {
                    bXD.invoke(mob, new GroundPathNavigation(mob, mob.level()));
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
                break;
            }
            case WALL_CLIMB: {
                try {
                    bXD.invoke(mob, new WallClimberNavigation(mob, mob.level()));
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
        entity2.setNoGravity(bl2);
        if (!(entity2 instanceof Mob) || !(entity instanceof hz)) {
            return;
        }
        Mob mob = (Mob)entity2;
        NPC nPC = ((hz)entity).getNPC();
        if (!(mob.getMoveControl() instanceof FlyingMoveControl) || nPC.mU().has(bYz)) {
            return;
        }
        try {
            if (bl2) {
                boolean bl3 = bXJ.invoke(mob.getMoveControl());
                bXK.invoke(mob.getMoveControl(), true);
                nPC.mU().a(bYz, (Object)bl3);
            } else if (nPC.mU().has(bYz)) {
                bXK.invoke(mob.getMoveControl(), nPC.mU().l1(bYz));
                nPC.mU().n0(bYz);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void setOpWithoutSaving(org.bukkit.entity.Player player, boolean bl2) {
        if (player.isOp() == bl2) {
            return;
        }
        ServerPlayer serverPlayer = ((CraftPlayer)player).getHandle();
        NameAndId nameAndId = new NameAndId(((CraftPlayer)player).getProfile());
        DedicatedPlayerList dedicatedPlayerList = ((CraftServer)player.getServer()).getHandle();
        DedicatedServer dedicatedServer = dedicatedPlayerList.getServer();
        ServerOpList serverOpList = dedicatedPlayerList.getOps();
        if (bl2) {
            serverOpList.add(new ServerOpListEntry(nameAndId, dedicatedServer.getProfilePermissions(nameAndId), serverOpList.canBypassPlayerLimit(nameAndId)));
        } else {
            serverOpList.remove(nameAndId);
        }
        dedicatedPlayerList.sendPlayerPermissionLevel(serverPlayer);
    }

    @Override
    public void setPandaSitting(Entity entity, boolean bl2) {
        ((Panda)NMSImpl.getHandle(entity)).sit(bl2);
    }

    @Override
    public void setPeekShulker(Entity entity, int n2) {
        ((Shulker)NMSImpl.getHandle(entity)).setRawPeekAmount(n2);
    }

    @Override
    public void setPiglinDancing(Entity entity, boolean bl2) {
        if (!(NMSImpl.getHandle(entity) instanceof Piglin)) {
            return;
        }
        ((Piglin)NMSImpl.getHandle(entity)).setDancing(bl2);
    }

    @Override
    public void setPitch(Entity entity, float f2) {
        NMSImpl.getHandle(entity).setXRot(f2);
    }

    @Override
    public void setPolarBearRearing(Entity entity, boolean bl2) {
        ((PolarBear)NMSImpl.getHandle(entity)).setStanding(bl2);
    }

    @Override
    public void setPose(Entity entity, iD iD2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        Pose pose = Pose.valueOf((String)iD2.name());
        if (entity2 instanceof ServerPlayer) {
            boolean bl2;
            boolean bl3;
            ServerPlayer serverPlayer = (ServerPlayer)entity2;
            boolean bl4 = bl3 = pose == Pose.FALL_FLYING;
            if (bl3 != serverPlayer.isFallFlying()) {
                if (bl3) {
                    serverPlayer.startFallFlying();
                } else {
                    serverPlayer.stopFallFlying();
                }
            }
            boolean bl5 = bl2 = pose == Pose.SPIN_ATTACK;
            if (bl2 != serverPlayer.isAutoSpinAttack()) {
                serverPlayer.setLivingEntityFlag(4, bl2);
            }
        }
        if (entity2.getPose() != pose) {
            entity2.setPose(pose);
            entity2.getEntityData().markDirty(bXw);
        }
    }

    @Override
    public void sendTeamPacket(org.bukkit.entity.Player player, String string, Collection<String> collection, ChatColor chatColor, boolean bl2, boolean bl3, int n2) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)string);
        Scoreboard scoreboard = new Scoreboard();
        PlayerTeam playerTeam = new PlayerTeam(scoreboard, string);
        playerTeam.getPlayers().addAll(collection);
        playerTeam.setColor(chatColor == null ? Optional.empty() : Optional.of(TeamColor.valueOf((String)chatColor.name())));
        playerTeam.setNameTagVisibility(bl2 ? Team.Visibility.ALWAYS : Team.Visibility.NEVER);
        playerTeam.setCollisionRule(bl3 ? Team.CollisionRule.ALWAYS : Team.CollisionRule.NEVER);
        NMSImpl.sendPacket(player, n2 == 1 ? ClientboundSetPlayerTeamPacket.createRemovePacket((PlayerTeam)playerTeam) : ClientboundSetPlayerTeamPacket.createAddOrModifyPacket((PlayerTeam)playerTeam, (n2 == 0 ? 1 : 0) != 0));
    }

    @Override
    public void sendEntityPose(Entity entity, iD iD2, org.bukkit.entity.Player player) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        Pose pose = Pose.valueOf((String)iD2.name());
        ArrayList<SynchedEntityData.DataValue> arrayList = entity2.getEntityData().getNonDefaultValues();
        arrayList = arrayList == null ? new ArrayList<SynchedEntityData.DataValue>() : new ArrayList(arrayList);
        arrayList.removeIf(dataValue -> dataValue.id() == bXw.id());
        arrayList.add(new SynchedEntityData.DataItem(bXw, (Object)pose).value());
        if (entity2 instanceof net.minecraft.world.entity.LivingEntity) {
            arrayList.removeIf(dataValue -> dataValue.id() == net.minecraft.world.entity.LivingEntity.DATA_HEALTH_ID.id());
            float f2 = pose == Pose.DYING ? 0.0f : Math.max(1.0f, ((net.minecraft.world.entity.LivingEntity)entity2).getHealth());
            arrayList.add(new SynchedEntityData.DataItem(net.minecraft.world.entity.LivingEntity.DATA_HEALTH_ID, (Object)Float.valueOf(f2)).value());
        }
        NMSImpl.sendPacket(player, new ClientboundSetEntityDataPacket(entity2.getId(), arrayList));
    }

    @Override
    public void sendSittingPacket(Entity entity, Location location, org.bukkit.entity.Player player, boolean bl2) {
        Display.TextDisplay textDisplay = bXM.get(entity.getUniqueId());
        if (!bl2) {
            if (textDisplay != null) {
                NMSImpl.sendPacket(player, new ClientboundRemoveEntitiesPacket(new int[]{textDisplay.getId()}));
            }
            return;
        }
        ServerLevel serverLevel = ((CraftWorld)location.getWorld()).getHandle();
        if (textDisplay == null || textDisplay.level() != serverLevel) {
            textDisplay = new Display.TextDisplay(EntityTypes.TEXT_DISPLAY, (Level)serverLevel);
            bXM.put(entity.getUniqueId(), textDisplay);
        }
        textDisplay.setPos(location.getX(), location.getY(), location.getZ());
        textDisplay.passengers = ImmutableList.of((Object)NMSImpl.getHandle(entity));
        NMSImpl.sendPacket(player, new ClientboundAddEntityPacket(textDisplay.getId(), textDisplay.getUUID(), location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f, textDisplay.getType(), 0, Vec3.ZERO, 0.0));
        NMSImpl.sendPacket(player, new ClientboundSetPassengersPacket((net.minecraft.world.entity.Entity)textDisplay));
    }

    @Override
    public void destroySittingVehicle(Entity entity) {
        bXM.remove(entity.getUniqueId());
    }

    @Override
    public void sendVirtualTextDisplay(Entity entity, org.bukkit.entity.Player player, UUID uUID, le le2) {
        ServerLevel serverLevel = ((CraftWorld)entity.getWorld()).getHandle();
        Display.TextDisplay textDisplay = bXN.get(uUID);
        if (textDisplay == null || textDisplay.level() != serverLevel) {
            textDisplay = new Display.TextDisplay(EntityTypes.TEXT_DISPLAY, (Level)serverLevel);
            bXN.put(uUID, textDisplay);
        }
        Location location = entity.getLocation();
        textDisplay.setPos(location.getX(), location.getY(), location.getZ());
        NMSImpl.a(textDisplay, le2);
        NMSImpl.sendPacket(player, new ClientboundAddEntityPacket(textDisplay.getId(), uUID, location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f, textDisplay.getType(), 0, Vec3.ZERO, 0.0));
        NMSImpl.a(player, textDisplay);
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        Display.TextDisplay textDisplay2 = new Display.TextDisplay(EntityTypes.TEXT_DISPLAY, (Level)serverLevel);
        textDisplay2.setId(entity2.getId());
        textDisplay2.passengers = ImmutableList.builder().addAll((Iterable)entity2.getPassengers()).add((Object)textDisplay).build();
        NMSImpl.sendPacket(player, new ClientboundSetPassengersPacket((net.minecraft.world.entity.Entity)textDisplay2));
    }

    @Override
    public void updateVirtualTextDisplay(org.bukkit.entity.Player player, UUID uUID, le le2) {
        Display.TextDisplay textDisplay = bXN.get(uUID);
        if (textDisplay == null) {
            return;
        }
        NMSImpl.a(textDisplay, le2);
        NMSImpl.a(player, textDisplay);
    }

    @Override
    public void destroyVirtualTextDisplay(Entity entity, org.bukkit.entity.Player player, UUID uUID) {
        Display.TextDisplay textDisplay = bXN.get(uUID);
        if (textDisplay != null) {
            NMSImpl.sendPacket(player, new ClientboundRemoveEntitiesPacket(new int[]{textDisplay.getId()}));
        }
        if (entity != null && entity.isValid()) {
            NMSImpl.sendPacket(player, new ClientboundSetPassengersPacket(NMSImpl.getHandle(entity)));
        }
    }

    @Override
    public void forgetVirtualTextDisplay(UUID uUID) {
        bXN.remove(uUID);
    }

    private static void a(Display.TextDisplay textDisplay, le le2) {
        textDisplay.setText(CraftChatMessage.fromStringOrEmpty((String)le2.sH()));
        textDisplay.setBillboardConstraints(Display.BillboardConstraints.valueOf((String)le2.sI()));
        textDisplay.setViewRange(le2.sL());
        textDisplay.setTextOpacity(le2.sN());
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
        textDisplay.setFlags(by2);
        textDisplay.getEntityData().set(Display.TextDisplay.DATA_LINE_WIDTH_ID, (Object)le2.sM());
        textDisplay.getEntityData().set(Display.TextDisplay.DATA_BACKGROUND_COLOR_ID, (Object)le2.sO());
        textDisplay.setTransformation(new Transformation((Vector3fc)new Vector3f(0.0f, le2.sR(), 0.0f), (Quaternionfc)new Quaternionf(), (Vector3fc)new Vector3f(le2.sQ(), le2.sQ(), le2.sQ()), (Quaternionfc)new Quaternionf()));
    }

    private static void a(org.bukkit.entity.Player player, Display.TextDisplay textDisplay) {
        List list = textDisplay.getEntityData().getNonDefaultValues();
        NMSImpl.sendPacket(player, new ClientboundSetEntityDataPacket(textDisplay.getId(), list == null ? List.of() : list));
    }

    @Override
    public void refreshEntityForPlayer(Entity entity, org.bukkit.entity.Player player) {
        ChunkMap.TrackedEntity trackedEntity;
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        ChunkMap.TrackedEntity trackedEntity2 = trackedEntity = SpigotUtil.oF() ? NMSImpl.c(entity2) : (ChunkMap.TrackedEntity)((ServerLevel)entity2.level()).getChunkSource().chunkMap.entityMap.get(entity2.getId());
        if (trackedEntity == null) {
            return;
        }
        try {
            ServerPlayer serverPlayer = (ServerPlayer)NMSImpl.b((LivingEntity)player);
            trackedEntity.removePlayer(serverPlayer);
            NexusCoreAPI.in().a(entity, () -> {
                ChunkMap.TrackedEntity trackedEntity;
                if (!entity.isValid() || !player.isOnline()) {
                    return;
                }
                net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
                ChunkMap.TrackedEntity trackedEntity2 = trackedEntity = SpigotUtil.oF() ? NMSImpl.c(entity2) : (ChunkMap.TrackedEntity)((ServerLevel)entity2.level()).getChunkSource().chunkMap.entityMap.get(entity2.getId());
                if (trackedEntity == null) {
                    return;
                }
                trackedEntity.updatePlayer((ServerPlayer)NMSImpl.b((LivingEntity)player));
            }, 1L);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void setProfile(SkullMeta skullMeta, GameProfile gameProfile) {
        if (bQd == null && (bQd = lc.a(skullMeta.getClass(), bYA, true, GameProfile.class)) == null) {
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
        nr nr2 = nr.from(entity2);
        if (nr2 != null) {
            nr2.getJumpControl().jump();
        }
        if (entity2 instanceof net.minecraft.world.entity.LivingEntity) {
            ((net.minecraft.world.entity.LivingEntity)entity2).setJumping(true);
        }
    }

    @Override
    public void setSitting(Ocelot ocelot, boolean bl2) {
        this.setSneaking((Entity)ocelot, bl2);
    }

    @Override
    public void setSitting(Tameable tameable, boolean bl2) {
        ((TamableAnimal)NMSImpl.b(tameable)).setInSittingPose(bl2);
    }

    @Override
    public void setSneaking(Entity entity, boolean bl2) {
        if (entity instanceof org.bukkit.entity.Player) {
            ((org.bukkit.entity.Player)entity).setSneaking(bl2);
        }
        Pose pose = bl2 ? Pose.CROUCHING : Pose.STANDING;
        NMSImpl.getHandle(entity).setPose(pose);
    }

    @Override
    public void setSnifferState(Entity entity, kd kd2) {
        Sniffer sniffer = (Sniffer)NMSImpl.getHandle(entity);
        sniffer.transitionTo(Sniffer.State.valueOf((String)kd2.name()));
    }

    @Override
    public void setStepHeight(Entity entity, float f2) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (!(entity2 instanceof net.minecraft.world.entity.LivingEntity)) {
            return;
        }
        ((net.minecraft.world.entity.LivingEntity)entity2).getAttribute(Attributes.STEP_HEIGHT).setBaseValue((double)f2);
    }

    @Override
    public void setTextDisplayComponent(Entity entity, Object object) {
        Display.TextDisplay textDisplay = (Display.TextDisplay)NMSImpl.getHandle(entity);
        textDisplay.setText((Component)object);
    }

    @Override
    public void setVerticalMovement(Entity entity, double d2) {
        if (!entity.getType().isAlive()) {
            return;
        }
        net.minecraft.world.entity.LivingEntity livingEntity = NMSImpl.b((LivingEntity)entity);
        livingEntity.xxa = (float)d2;
    }

    @Override
    public void setWardenPose(Entity entity, Object object) {
        Warden warden = (Warden)NMSImpl.getHandle(entity);
        if (object == org.bukkit.entity.Pose.DIGGING) {
            if (warden.hasPose(Pose.DIGGING)) {
                return;
            }
            warden.setPose(Pose.DIGGING);
            warden.playSound(SoundEvents.WARDEN_DIG, 5.0f, 1.0f);
        } else if (object == org.bukkit.entity.Pose.EMERGING) {
            if (warden.hasPose(Pose.EMERGING)) {
                return;
            }
            warden.setPose(Pose.EMERGING);
            warden.playSound(SoundEvents.WARDEN_EMERGE, 5.0f, 1.0f);
            NexusCoreAPI.in().a(entity, () -> {
                if (warden.hasPose(Pose.EMERGING)) {
                    warden.setPose(Pose.STANDING);
                }
            }, 134L);
        } else if (object == org.bukkit.entity.Pose.ROARING) {
            if (warden.hasPose(Pose.ROARING)) {
                return;
            }
            warden.setPose(Pose.ROARING);
            warden.playSound(SoundEvents.WARDEN_ROAR, 3.0f, 1.0f);
            NexusCoreAPI.in().a(entity, () -> {
                if (warden.hasPose(Pose.ROARING)) {
                    warden.setPose(Pose.STANDING);
                }
            }, 84L);
        } else {
            warden.setPose(Pose.STANDING);
        }
    }

    @Override
    public boolean shouldJump(Entity entity) {
        if (bXS == null || !(entity instanceof LivingEntity)) {
            return false;
        }
        try {
            return bXS.invoke(NMSImpl.getHandle(entity));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }

    @Override
    public void shutdown() {
        if (bXE == null) {
            return;
        }
        try {
            bPA.invoke(null, bXE.get());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @Override
    public void sleep(org.bukkit.entity.Player player, boolean bl2) {
        NMSImpl.b((LivingEntity)player).setPose(bl2 ? Pose.SLEEPING : Pose.STANDING);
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
        if (bYh.nextFloat() <= 0.85f && entity2.isInWater()) {
            entity2.setDeltaMovement(entity2.getDeltaMovement().x, entity2.getDeltaMovement().y + (double)f2, entity2.getDeltaMovement().z);
        }
    }

    @Override
    public void updateInventoryTitle(org.bukkit.entity.Player player, SpigotUtil$InventoryViewAPI spigotUtil$InventoryViewAPI, String string) {
        ServerPlayer serverPlayer = (ServerPlayer)NMSImpl.b((LivingEntity)player);
        MenuType menuType = null;
        switch (spigotUtil$InventoryViewAPI.oH().getType()) {
            case ANVIL: {
                menuType = MenuType.ANVIL;
                break;
            }
            case BARREL: {
                menuType = MenuType.GENERIC_9x3;
                break;
            }
            case BEACON: {
                menuType = MenuType.BEACON;
                break;
            }
            case BLAST_FURNACE: {
                menuType = MenuType.BLAST_FURNACE;
                break;
            }
            case BREWING: {
                menuType = MenuType.BREWING_STAND;
                break;
            }
            case CARTOGRAPHY: {
                menuType = MenuType.CARTOGRAPHY_TABLE;
                break;
            }
            case CHEST: {
                int n2 = spigotUtil$InventoryViewAPI.oH().getSize();
                if (n2 > 45) {
                    menuType = MenuType.GENERIC_9x6;
                    break;
                }
                if (n2 > 36) {
                    menuType = MenuType.GENERIC_9x5;
                    break;
                }
                if (n2 > 27) {
                    menuType = MenuType.GENERIC_9x4;
                    break;
                }
                if (n2 > 18) {
                    menuType = MenuType.GENERIC_9x3;
                    break;
                }
                if (n2 > 9) {
                    menuType = MenuType.GENERIC_9x2;
                    break;
                }
                menuType = MenuType.GENERIC_9x1;
                break;
            }
            case PLAYER: 
            case CRAFTING: 
            case CREATIVE: {
                return;
            }
            case DISPENSER: 
            case DROPPER: {
                menuType = MenuType.GENERIC_3x3;
                break;
            }
            case ENCHANTING: {
                menuType = MenuType.ENCHANTMENT;
                break;
            }
            case ENDER_CHEST: {
                menuType = MenuType.GENERIC_9x3;
                break;
            }
            case FURNACE: {
                menuType = MenuType.FURNACE;
                break;
            }
            case GRINDSTONE: {
                menuType = MenuType.GRINDSTONE;
                break;
            }
            case HOPPER: {
                menuType = MenuType.HOPPER;
                break;
            }
            case LECTERN: {
                menuType = MenuType.LECTERN;
                break;
            }
            case LOOM: {
                menuType = MenuType.LOOM;
                break;
            }
            case MERCHANT: {
                menuType = MenuType.MERCHANT;
                break;
            }
            case SHULKER_BOX: {
                menuType = MenuType.SHULKER_BOX;
                break;
            }
            case SMITHING: {
                menuType = MenuType.SMITHING;
                break;
            }
            case SMITHING_NEW: {
                menuType = MenuType.SMITHING;
                break;
            }
            case SMOKER: {
                menuType = MenuType.SMOKER;
                break;
            }
            case STONECUTTER: {
                menuType = MenuType.STONECUTTER;
                break;
            }
            case WORKBENCH: {
                menuType = MenuType.CRAFTING;
                break;
            }
            case CHISELED_BOOKSHELF: 
            case CRAFTER: 
            case JUKEBOX: 
            case COMPOSTER: {
                throw new IllegalStateException(bYB);
            }
        }
        serverPlayer.connection.send((Packet)new ClientboundOpenScreenPacket(serverPlayer.containerMenu.containerId, menuType, (Component)MutableComponent.create((ComponentContents)new PlainTextContents.LiteralContents(string))));
        player.updateInventory();
    }

    @Override
    public void updateNavigationWorld(Entity entity, World world) {
        if (bXZ == null) {
            return;
        }
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (entity2 == null || !(entity2 instanceof Mob)) {
            return;
        }
        Mob mob = (Mob)entity2;
        ServerLevel serverLevel = ((CraftWorld)world).getHandle();
        try {
            bXZ.invoke(mob.getNavigation(), serverLevel);
        }
        catch (Exception exception) {
            Messaging.a(bYC, exception.getMessage());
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
        net.minecraft.world.entity.LivingEntity livingEntity = NMSImpl.b((LivingEntity)nPC.jw());
        if (livingEntity instanceof nr) {
            ((nr)livingEntity).updatePathfindingRange(f2);
            return;
        }
        if (bXY == null) {
            return;
        }
        PathNavigation pathNavigation = ((Mob)livingEntity).getNavigation();
        AttributeInstance attributeInstance = livingEntity.getAttribute(Attributes.FOLLOW_RANGE);
        attributeInstance.setBaseValue((double)f2);
        int n2 = Mth.floor((double)(livingEntity.getAttributeBaseValue(Attributes.FOLLOW_RANGE) * 16.0));
        try {
            bXY.invoke(pathNavigation, bXW.invoke(pathNavigation, n2));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void callNPCMoveEvent(NPC nPC, net.minecraft.world.entity.Entity entity) {
        if (NPCMoveEvent.getHandlerList().getRegisteredListeners().length == 0) {
            return;
        }
        if (entity.xo != entity.getX() || entity.yo != entity.getY() || entity.zo != entity.getZ() || entity.yRotO != entity.getYRot() || entity.xRotO != entity.getXRot()) {
            Location location = new Location((World)entity.level().getWorld(), entity.xo, entity.yo, entity.zo, entity.yRotO, entity.xRotO);
            Location location2 = new Location((World)entity.level().getWorld(), entity.getX(), entity.getY(), entity.getZ(), entity.getYRot(), entity.getXRot());
            NPCMoveEvent nPCMoveEvent = new NPCMoveEvent(nPC, location, location2.clone());
            Bukkit.getPluginManager().callEvent((Event)nPCMoveEvent);
            if (nPCMoveEvent.isCancelled()) {
                Location location3 = nPCMoveEvent.lt();
                entity.absSnapTo(location3.getX(), location3.getY(), location3.getZ(), location3.getYaw(), location3.getPitch());
            } else if (!location2.equals((Object)nPCMoveEvent.lu())) {
                entity.absSnapTo(nPCMoveEvent.lu().getX(), nPCMoveEvent.lu().getY(), nPCMoveEvent.lu().getZ(), nPCMoveEvent.lu().getYaw(), nPCMoveEvent.lu().getPitch());
            }
        }
    }

    public static void checkAndUpdateHeight(net.minecraft.world.entity.LivingEntity livingEntity, EntityDataAccessor<?> entityDataAccessor, Consumer<EntityDataAccessor<?>> consumer) {
        EntityDimensions entityDimensions;
        try {
            entityDimensions = bYj.invoke(livingEntity);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        float f2 = entityDimensions.width();
        float f3 = entityDimensions.height();
        consumer.accept(entityDataAccessor);
        if (f2 != entityDimensions.width() || entityDimensions.height() != f3) {
            livingEntity.setPos(livingEntity.getX() - 0.01, livingEntity.getY(), livingEntity.getZ() - 0.01);
            livingEntity.setPos(livingEntity.getX() + 0.01, livingEntity.getY(), livingEntity.getZ() + 0.01);
        }
    }

    public static void clearFluidTracker(NPC nPC, net.minecraft.world.entity.Entity entity) {
        Map map;
        try {
            map = bXC.invoke(bXB.invoke(entity));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        nPC.mU().a(bYD, ImmutableMap.copyOf((Map)map));
        map.clear();
    }

    public static void clearGoals(NPC nPC, Mob mob) {
        GoalSelector[] goalSelectorArray;
        try {
            goalSelectorArray = new GoalSelector[]{bXP.invoke(mob), bYl.invoke(mob)};
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        int n2 = 0;
        for (GoalSelector goalSelector : goalSelectorArray) {
            try {
                Set set = goalSelector.getAvailableGoals();
                if (set.isEmpty()) continue;
                nPC.mU().a(bYE + n2, Lists.newArrayList((Iterable)set));
                set.clear();
            }
            catch (Exception exception) {
                Messaging.a(bYF, exception.getLocalizedMessage());
            }
            catch (Throwable throwable) {
                Messaging.a(bYF, throwable.getLocalizedMessage());
            }
            ++n2;
        }
    }

    private static Object a(Tag tag) {
        switch (tag.getId()) {
            case 10: {
                CompoundTag compoundTag = (CompoundTag)tag;
                HashMap hashMap = Maps.newHashMapWithExpectedSize((int)compoundTag.size());
                for (String string : compoundTag.keySet()) {
                    hashMap.put(string, NMSImpl.a(compoundTag.get(string)));
                }
                return hashMap;
            }
            case 9: {
                ListTag listTag = (ListTag)tag;
                ArrayList arrayList = Lists.newArrayList((Object[])new Object[]{listTag.size()});
                for (int i2 = 0; i2 < listTag.size(); ++i2) {
                    arrayList.add(NMSImpl.a(listTag.get(i2)));
                }
                return arrayList;
            }
            case 7: {
                return ((ByteArrayTag)tag).getAsByteArray();
            }
            case 11: {
                return ((IntArrayTag)tag).getAsIntArray();
            }
            case 12: {
                return ((LongArrayTag)tag).getAsLongArray();
            }
            case 8: {
                return ((StringTag)tag).asString().get();
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                return ((NumericTag)tag).box();
            }
        }
        throw new IllegalArgumentException();
    }

    public static Map<?, ?> getBehaviorMap(net.minecraft.world.entity.LivingEntity livingEntity) {
        try {
            return bXl.invoke(livingEntity.getBrain());
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    private static BlockState h(org.bukkit.block.Block block) {
        try {
            return bXO.invoke(block);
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

    public static net.minecraft.world.entity.LivingEntity b(LivingEntity livingEntity) {
        return (net.minecraft.world.entity.LivingEntity)NMSImpl.getHandle((Entity)livingEntity);
    }

    private static net.minecraft.world.entity.LivingEntity b(Tameable tameable) {
        return (net.minecraft.world.entity.LivingEntity)NMSImpl.getHandle((Entity)tameable);
    }

    public static PathNavigation getNavigation(Entity entity) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        return entity2 instanceof Mob ? ((Mob)entity2).getNavigation() : (entity2 instanceof nr ? ((nr)entity2).getNavigation() : null);
    }

    public static Path a(PathNavigation pathNavigation) {
        try {
            return pathNavigation instanceof nk ? ((nk)pathNavigation).getPathEntity() : bXX.invoke(pathNavigation);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static List<Packet<?>> getPositionUpdate(Entity entity, boolean bl2, Float f2, Float f3, Float f4) {
        net.minecraft.world.entity.Entity entity2 = NMSImpl.getHandle(entity);
        if (f2 == null) {
            f2 = Float.valueOf(entity2.getYRot());
        }
        if (f3 == null) {
            f3 = Float.valueOf(entity2.getXRot());
        }
        ArrayList arrayList = new ArrayList();
        if (bl2) {
            ServerEntity serverEntity;
            ChunkMap.TrackedEntity trackedEntity = null;
            trackedEntity = SpigotUtil.oF() ? NMSImpl.c(entity2) : (ChunkMap.TrackedEntity)((ServerLevel)entity2.level()).getChunkSource().chunkMap.entityMap.get(entity2.getId());
            if (trackedEntity == null) {
                Messaging.d(bYG, entity);
                return Collections.emptyList();
            }
            VecDeltaCodec vecDeltaCodec = null;
            try {
                serverEntity = bYi.invoke(trackedEntity);
                if (serverEntity == null) {
                    Messaging.d(bYH, entity);
                    return Collections.emptyList();
                }
                vecDeltaCodec = bYe.invoke(serverEntity);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return Collections.emptyList();
            }
            serverEntity = entity2.trackingPosition();
            arrayList.add((Packet<?>)new ClientboundMoveEntityPacket.PosRot(entity2.getId(), (short)vecDeltaCodec.encodeX((Vec3)serverEntity), (short)vecDeltaCodec.encodeY((Vec3)serverEntity), (short)vecDeltaCodec.encodeZ((Vec3)serverEntity), (byte)(f2.floatValue() * 256.0f / 360.0f), (byte)(f3.floatValue() * 256.0f / 360.0f), entity2.onGround));
        } else {
            arrayList.add((Packet<?>)new ClientboundMoveEntityPacket.Rot(entity2.getId(), (byte)(f2.floatValue() * 256.0f / 360.0f), (byte)(f3.floatValue() * 256.0f / 360.0f), entity2.onGround));
        }
        if (f4 != null) {
            arrayList.add((Packet<?>)new ClientboundRotateHeadPacket(entity2, (byte)(f4.floatValue() * 256.0f / 360.0f)));
        }
        return arrayList;
    }

    public static EntityDimensions getSize(net.minecraft.world.entity.Entity entity) {
        try {
            return bYj.invoke(entity);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static SoundEvent getSoundEffect(NPC nPC, SoundEvent soundEvent, NPC$Metadata nPC$Metadata) {
        if (nPC == null) {
            return soundEvent;
        }
        String string = (String)nPC.mU().a(nPC$Metadata);
        if (string == null) {
            return soundEvent;
        }
        Identifier identifier = Identifier.tryParse((String)string);
        if (identifier == null) {
            return soundEvent;
        }
        Holder.Reference reference = BuiltInRegistries.SOUND_EVENT.get(identifier).orElse(null);
        if (reference != null) {
            return (SoundEvent)reference.value();
        }
        return string.contains(bYI) ? SoundEvent.createVariableRangeEvent((Identifier)identifier) : soundEvent;
    }

    private static ChunkMap.TrackedEntity c(net.minecraft.world.entity.Entity entity) {
        try {
            return bXF.invoke(entity);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static boolean isLeashed(NPC nPC, Supplier<Boolean> supplier, Mob mob) {
        return lc.a(nPC, supplier, () -> mob.dropLeash());
    }

    public static void markClientLoaded(ServerGamePacketListenerImpl serverGamePacketListenerImpl) {
        try {
            WAITING_FOR_RESPAWN.invoke(serverGamePacketListenerImpl, false);
            bXu.invoke(serverGamePacketListenerImpl, 0);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void minecartItemLogic(AbstractMinecart abstractMinecart) {
        NPC nPC = ((hz)abstractMinecart).getNPC();
        if (nPC == null) {
            return;
        }
        int n2 = nPC.mU().a(NPC$Metadata.MINECART_OFFSET, 0);
        if (nPC.mU().b(NPC$Metadata.ITEM_ID)) {
            Material material = nPC.mZ().get().getType();
            abstractMinecart.setCustomDisplayBlockState(Optional.of(((Block)BuiltInRegistries.BLOCK.getValue(Identifier.parse((String)material.getKey().toString()))).defaultBlockState()));
        } else {
            abstractMinecart.setCustomDisplayBlockState(Optional.empty());
        }
        abstractMinecart.setDisplayOffset(n2);
    }

    public static boolean moveFish(NPC nPC, Mob mob, Vec3 vec3) {
        if (nPC == null || nPC.ny()) {
            return false;
        }
        if (mob.isInWater() && !nPC.jn().isNavigating()) {
            mob.moveRelative(mob instanceof Dolphin || mob instanceof Axolotl ? mob.getSpeed() : (mob instanceof Turtle ? 0.1f : 0.01f), vec3);
            mob.move(MoverType.SELF, mob.getDeltaMovement());
            mob.setDeltaMovement(mob.getDeltaMovement().scale(0.9));
            return true;
        }
        return false;
    }

    public static void moveLogic(net.minecraft.world.entity.LivingEntity livingEntity, Vec3 vec3) {
        if (livingEntity.isEffectiveAi() || livingEntity.canSimulateMovement()) {
            FluidState fluidState;
            double d2 = 0.08;
            boolean bl2 = livingEntity.getDeltaMovement().y <= 0.0;
            double d3 = livingEntity.getY();
            if (bl2 && livingEntity.hasEffect(MobEffects.SLOW_FALLING)) {
                d2 = 0.01;
                livingEntity.fallDistance = 0.0;
            }
            if (!livingEntity.canStandOnFluid(fluidState = livingEntity.level().getFluidState(livingEntity.blockPosition()))) {
                if (livingEntity.isInWater()) {
                    boolean bl3;
                    float f2 = livingEntity.isSprinting() ? 0.9f : 0.8f;
                    float f3 = 0.02f;
                    float f4 = (float)livingEntity.getAttributeValue(Attributes.WATER_MOVEMENT_EFFICIENCY);
                    if (!livingEntity.onGround()) {
                        f4 *= 0.5f;
                    }
                    if (f4 > 0.0f) {
                        f2 += (0.546f - f2) * f4;
                        f3 += (livingEntity.getSpeed() - f3) * f4;
                    }
                    if (livingEntity.hasEffect(MobEffects.DOLPHINS_GRACE)) {
                        f2 = 0.96f;
                    }
                    livingEntity.moveRelative(f3, vec3);
                    livingEntity.move(MoverType.SELF, livingEntity.getDeltaMovement());
                    Vec3 vec32 = livingEntity.getDeltaMovement();
                    if (livingEntity.horizontalCollision && livingEntity.onClimbable()) {
                        vec32 = new Vec3(vec32.x, 0.2, vec32.z);
                    }
                    vec32 = vec32.multiply((double)f2, 0.8, (double)f2);
                    livingEntity.setDeltaMovement(livingEntity.getFluidFallingAdjustedMovement(d2, bl2, vec32));
                    Vec3 vec33 = livingEntity.getDeltaMovement();
                    if (livingEntity.horizontalCollision && livingEntity.isFree(vec33.x, vec33.y + 0.6 - livingEntity.getY() + d3, vec33.z)) {
                        livingEntity.setDeltaMovement(vec33.x, 0.3, vec33.z);
                    }
                    if ((bl3 = livingEntity.is(EntityTypeTags.CAN_FLOAT_WHILE_RIDDEN)) && livingEntity.isVehicle() && livingEntity.getFluidHeight(FluidTags.WATER) > livingEntity.getFluidJumpThreshold()) {
                        livingEntity.setDeltaMovement(livingEntity.getDeltaMovement().add(0.0, 0.04, 0.0));
                    }
                } else {
                    boolean bl4;
                    livingEntity.moveRelative(0.02f, vec3);
                    livingEntity.move(MoverType.SELF, livingEntity.getDeltaMovement());
                    if (livingEntity.getFluidHeight(FluidTags.LAVA) <= livingEntity.getFluidJumpThreshold()) {
                        livingEntity.setDeltaMovement(livingEntity.getDeltaMovement().multiply(0.5, 0.8, 0.5));
                        Vec3 vec34 = livingEntity.getFluidFallingAdjustedMovement(d2, bl2, livingEntity.getDeltaMovement());
                        livingEntity.setDeltaMovement(vec34);
                    } else {
                        livingEntity.setDeltaMovement(livingEntity.getDeltaMovement().scale(0.5));
                    }
                    if (d2 != 0.0) {
                        livingEntity.setDeltaMovement(livingEntity.getDeltaMovement().add(0.0, -d2 / 4.0, 0.0));
                    }
                    if ((bl4 = livingEntity.is(EntityTypeTags.CAN_FLOAT_WHILE_RIDDEN)) && livingEntity.isVehicle() && livingEntity.getFluidHeight(FluidTags.WATER) > livingEntity.getFluidJumpThreshold()) {
                        livingEntity.setDeltaMovement(livingEntity.getDeltaMovement().add(0.0, 0.04, 0.0));
                    }
                }
            } else if (livingEntity.isFallFlying()) {
                if (livingEntity.onClimbable()) {
                    float f5;
                    BlockPos blockPos = livingEntity.getBlockPosBelowThatAffectsMyMovement();
                    float f6 = f5 = livingEntity.onGround() ? livingEntity.level().getBlockState(blockPos).getBlock().getFriction() : 1.0f;
                    livingEntity.moveRelative(livingEntity.onGround() ? livingEntity.getSpeed() * (0.216f / (f5 * f5 * f5)) : (livingEntity.getControllingPassenger() instanceof org.bukkit.entity.Player ? livingEntity.getSpeed() * 0.1f : 0.02f), vec3);
                    Vec3 vec35 = livingEntity.getDeltaMovement();
                    livingEntity.resetFallDistance();
                    float f7 = 0.15f;
                    double d4 = Mth.clamp((double)vec35.x, (double)(-f7), (double)f7);
                    double d5 = Mth.clamp((double)vec35.z, (double)(-f7), (double)f7);
                    double d6 = Math.max(vec35.y, (double)(-f7));
                    if (d6 < 0.0 && !livingEntity.getInBlockState().is((Object)Blocks.SCAFFOLDING) && livingEntity.isSuppressingSlidingDownLadder() && livingEntity instanceof org.bukkit.entity.Player) {
                        d6 = 0.0;
                    }
                    vec35 = new Vec3(d4, d6, d5);
                    livingEntity.setDeltaMovement(vec35);
                    livingEntity.move(MoverType.SELF, livingEntity.getDeltaMovement());
                    vec35 = livingEntity.getDeltaMovement();
                    if ((livingEntity.horizontalCollision || lc.shouldJump((Entity)livingEntity.getBukkitEntity())) && (livingEntity.onClimbable() || livingEntity.wasInPowderSnow && PowderSnowBlock.canEntityWalkOnPowderSnow((net.minecraft.world.entity.Entity)livingEntity))) {
                        vec35 = new Vec3(vec35.x, 0.2, vec35.z);
                    }
                    double d7 = vec35.y;
                    MobEffectInstance mobEffectInstance = livingEntity.getEffect(MobEffects.LEVITATION);
                    d7 = mobEffectInstance != null ? (d7 += (0.05 * (double)(mobEffectInstance.getAmplifier() + 1) - vec35.y) * 0.2) : (livingEntity.level().isClientSide() && !livingEntity.level().hasChunkAt(blockPos) ? (livingEntity.getY() > (double)livingEntity.level().getMinY() ? -0.1 : 0.0) : (d7 -= d2));
                    if (livingEntity.shouldDiscardFriction()) {
                        livingEntity.setDeltaMovement(vec35.x, d7, vec35.z);
                    } else {
                        float f8 = f5 * 0.91f;
                        float f9 = 0.98f;
                        try {
                            f9 = bYa.invoke(livingEntity) ? f8 : 0.98f;
                        }
                        catch (Throwable throwable) {
                            throwable.printStackTrace();
                        }
                        livingEntity.setDeltaMovement(vec35.x * (double)f8, d7 * (double)f9, vec35.z * (double)f8);
                    }
                    livingEntity.stopFallFlying();
                } else {
                    double d8;
                    float f10;
                    double d9;
                    Vec3 vec36 = livingEntity.getDeltaMovement();
                    double d10 = vec36.horizontalDistance();
                    Vec3 vec37 = livingEntity.getLookAngle();
                    float f11 = livingEntity.getXRot() * ((float)Math.PI / 180);
                    double d11 = Math.sqrt(vec37.x * vec37.x + vec37.z * vec37.z);
                    double d12 = vec36.horizontalDistance();
                    double d13 = Mth.square((double)Math.cos(f11));
                    vec36 = vec36.add(0.0, d2 * (-1.0 + d13 * 0.75), 0.0);
                    if (vec36.y < 0.0 && d11 > 0.0) {
                        d9 = vec36.y * -0.1 * d13;
                        vec36 = vec36.add(vec37.x * d9 / d11, d9, vec37.z * d9 / d11);
                    }
                    if (f11 < 0.0f && d11 > 0.0) {
                        d9 = d12 * (double)(-Mth.sin((double)f11)) * 0.04;
                        vec36 = vec36.add(-vec37.x * d9 / d11, d9 * 3.2, -vec37.z * d9 / d11);
                    }
                    if (d11 > 0.0) {
                        vec36 = vec36.add((vec37.x / d11 * d12 - vec36.x) * 0.1, 0.0, (vec37.z / d11 * d12 - vec36.z) * 0.1);
                    }
                    livingEntity.setDeltaMovement(vec36);
                    livingEntity.move(MoverType.SELF, livingEntity.getDeltaMovement());
                    double d14 = livingEntity.getDeltaMovement().horizontalDistance();
                    if (livingEntity.horizontalCollision && (f10 = (float)((d8 = d10 - d14) * 10.0 - 3.0)) > 0.0f) {
                        livingEntity.playSound((int)f10 > 4 ? livingEntity.getFallSounds().big() : livingEntity.getFallSounds().small(), 1.0f, 1.0f);
                        livingEntity.hurt(livingEntity.damageSources().flyIntoWall(), f10);
                    }
                }
            } else {
                float f12;
                BlockPos blockPos = livingEntity.getBlockPosBelowThatAffectsMyMovement();
                float f13 = f12 = livingEntity.onGround() ? livingEntity.level().getBlockState(blockPos).getBlock().getFriction() : 1.0f;
                livingEntity.moveRelative(livingEntity.onGround() ? livingEntity.getSpeed() * (0.216f / (f12 * f12 * f12)) : (livingEntity.getControllingPassenger() instanceof org.bukkit.entity.Player ? livingEntity.getSpeed() * 0.1f : 0.02f), vec3);
                Vec3 vec38 = livingEntity.getDeltaMovement();
                if (livingEntity.onClimbable()) {
                    livingEntity.resetFallDistance();
                    float f14 = 0.15f;
                    double d15 = Mth.clamp((double)vec38.x, (double)(-f14), (double)f14);
                    double d16 = Mth.clamp((double)vec38.z, (double)(-f14), (double)f14);
                    double d17 = Math.max(vec38.y, (double)(-f14));
                    if (d17 < 0.0 && !livingEntity.getInBlockState().is((Object)Blocks.SCAFFOLDING) && livingEntity.isSuppressingSlidingDownLadder() && livingEntity instanceof org.bukkit.entity.Player) {
                        d17 = 0.0;
                    }
                    vec38 = new Vec3(d15, d17, d16);
                }
                livingEntity.setDeltaMovement(vec38);
                livingEntity.move(MoverType.SELF, livingEntity.getDeltaMovement());
                vec38 = livingEntity.getDeltaMovement();
                if ((livingEntity.horizontalCollision || lc.shouldJump((Entity)livingEntity.getBukkitEntity())) && (livingEntity.onClimbable() || livingEntity.wasInPowderSnow && PowderSnowBlock.canEntityWalkOnPowderSnow((net.minecraft.world.entity.Entity)livingEntity))) {
                    vec38 = new Vec3(vec38.x, 0.2, vec38.z);
                }
                double d18 = vec38.y;
                MobEffectInstance mobEffectInstance = livingEntity.getEffect(MobEffects.LEVITATION);
                d18 = mobEffectInstance != null ? (d18 += (0.05 * (double)(mobEffectInstance.getAmplifier() + 1) - vec38.y) * 0.2) : (livingEntity.level().isClientSide() && !livingEntity.level().hasChunkAt(blockPos) ? (livingEntity.getY() > (double)livingEntity.level().getMinY() ? -0.1 : 0.0) : (d18 -= d2));
                if (livingEntity.shouldDiscardFriction()) {
                    livingEntity.setDeltaMovement(vec38.x, d18, vec38.z);
                } else {
                    float f15 = f12 * 0.91f;
                    float f16 = 0.98f;
                    try {
                        f16 = bYa.invoke(livingEntity) ? f15 : 0.98f;
                    }
                    catch (Throwable throwable) {
                        throwable.printStackTrace();
                    }
                    livingEntity.setDeltaMovement(vec38.x * (double)f15, d18 * (double)f16, vec38.z * (double)f15);
                }
            }
        }
    }

    public static void resetPuffTicks(Pufferfish pufferfish) {
        try {
            bYg.invoke(pufferfish, 0);
            bYf.invoke(pufferfish, 0);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void restoreFluidTracker(NPC nPC) {
        Map map;
        net.minecraft.world.entity.Entity entity = NMSImpl.getHandle(nPC.jw());
        try {
            map = bXC.invoke(bXB.invoke(entity));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        map.putAll((Map)nPC.mU().l1(bYD));
    }

    public static void restoreGoals(NPC nPC, Mob mob) {
        GoalSelector[] goalSelectorArray;
        try {
            goalSelectorArray = new GoalSelector[]{bXP.invoke(mob), bYl.invoke(mob)};
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        int n2 = 0;
        for (GoalSelector goalSelector : goalSelectorArray) {
            try {
                Set set = goalSelector.getAvailableGoals();
                set.clear();
                Collection collection = (Collection)nPC.mU().l1(bYE + n2);
                if (collection != null) {
                    set.addAll(collection);
                }
            }
            catch (Exception exception) {
                Messaging.a(bYJ, exception.getLocalizedMessage());
            }
            catch (Throwable throwable) {
                Messaging.a(bYJ, throwable.getLocalizedMessage());
            }
            ++n2;
        }
    }

    public static void sendPacket(org.bukkit.entity.Player player, Packet<?> packet) {
        if (packet == null) {
            return;
        }
        ((ServerPlayer)NMSImpl.b((LivingEntity)player)).connection.send(packet);
    }

    public static void sendPackets(org.bukkit.entity.Player player, Iterable<Packet<?>> iterable) {
        if (iterable == null) {
            return;
        }
        for (Packet<?> packet : iterable) {
            ((ServerPlayer)NMSImpl.b((LivingEntity)player)).connection.send(packet);
        }
    }

    public static void setAttribute(net.minecraft.world.entity.LivingEntity livingEntity, Holder<Attribute> holder, double d2) {
        AttributeInstance attributeInstance2 = livingEntity.getAttribute(holder);
        if (attributeInstance2 == null) {
            try {
                AttributeSupplier attributeSupplier = bXk.invoke(livingEntity.getAttributes());
                HashMap hashMap = Maps.newHashMap((Map)bXi.invoke(attributeSupplier));
                hashMap.put(holder, new AttributeInstance(holder, attributeInstance -> {
                    throw new UnsupportedOperationException(bYN);
                }));
                bXj.invoke(attributeSupplier, ImmutableMap.copyOf((Map)hashMap));
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            attributeInstance2 = livingEntity.getAttribute(holder);
        }
        attributeInstance2.setBaseValue(d2);
    }

    public static void setBukkitEntity(net.minecraft.world.entity.Entity entity, CraftEntity craftEntity) {
        try {
            bXp.invoke(entity, craftEntity);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setFallingBlockState(FallingBlockEntity fallingBlockEntity, BlockState blockState) {
        try {
            bXH.invoke(fallingBlockEntity, blockState);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setLife(FishingHook fishingHook, int n2) {
        try {
            bXI.invoke(fishingHook, n2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setLookControl(Mob mob, LookControl lookControl) {
        try {
            bXT.invoke(mob, lookControl);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setNotInSchool(AbstractFish abstractFish) {
        try {
            if (bXA != null) {
                bXA.invoke(abstractFish, 2);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setProfile(EntityHumanNPC entityHumanNPC, Object object) {
        if (bYc != null) {
            try {
                bYc.invoke(entityHumanNPC, object);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public static void setScuteTime(net.minecraft.world.entity.Entity entity, int n2) {
        if (bXh == null) {
            return;
        }
        try {
            bXh.invoke(entity, n2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setSize(net.minecraft.world.entity.Entity entity, boolean bl2) {
        try {
            AttributeMap attributeMap;
            if (entity instanceof net.minecraft.world.entity.LivingEntity && (attributeMap = ((net.minecraft.world.entity.LivingEntity)entity).getAttributes()).hasAttribute(Attributes.SCALE) && Math.abs(attributeMap.getValue(Attributes.SCALE) - 1.0) > 0.01) {
                return;
            }
            attributeMap = bYj.invoke(entity);
            Pose pose = entity.getPose();
            EntityDimensions entityDimensions = entity.getDimensions(pose);
            bYk.invoke(entity, entityDimensions);
            bXz.invoke(entity, entity.getType().getDimensions().eyeHeight());
            if (entityDimensions.width() < attributeMap.width()) {
                // empty if block
            }
            AABB aABB = entity.getBoundingBox();
            entity.setBoundingBox(new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.minX + (double)entityDimensions.width(), aABB.minY + (double)entityDimensions.height(), aABB.minZ + (double)entityDimensions.width()));
            if (entityDimensions.width() > attributeMap.width() && !bl2 && !entity.level().isClientSide()) {
                float f2 = attributeMap.width() - entityDimensions.width();
                entity.move(MoverType.SELF, new Vec3((double)f2, 0.0, (double)f2));
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setSize(net.minecraft.world.entity.Entity entity, EntityDimensions entityDimensions) {
        try {
            bYk.invoke(entity, entityDimensions);
            bXz.invoke(entity, entity.getType().getDimensions().eyeHeight());
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static net.minecraft.world.entity.Entity teleportAcrossWorld(net.minecraft.world.entity.Entity entity, TeleportTransition teleportTransition) {
        if (entity.isRemoved()) {
            return null;
        }
        NPC nPC = ((hz)entity).getNPC();
        if (nPC == null) {
            return null;
        }
        nPC.a(DespawnReason.PENDING_RESPAWN);
        nPC.i(new Location((World)teleportTransition.newLevel().getWorld(), teleportTransition.position().x, teleportTransition.position().y, teleportTransition.position().z, teleportTransition.yRot(), teleportTransition.xRot()));
        net.minecraft.world.entity.Entity entity2 = ((CraftEntity)nPC.jw()).getHandle();
        entity2.setDeltaMovement(teleportTransition.deltaMovement());
        entity2.portalCooldown = entity.portalCooldown;
        return entity2;
    }

    public static void updateMinecraftAIState(NPC nPC, Mob mob) {
        if (nPC == null) {
            return;
        }
        if (nPC.ny()) {
            NMSImpl.restoreGoals(nPC, mob);
            if (nPC.mU().has(bYK)) {
                try {
                    bXo.invoke(mob, nPC.mU().l1(bYK));
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
                nPC.mU().n0(bYK);
            }
        } else {
            NMSImpl.clearGoals(nPC, mob);
            Map<?, ?> map = NMSImpl.getBehaviorMap((net.minecraft.world.entity.LivingEntity)mob);
            if (!nPC.mU().has(bYK) || map.size() > 0) {
                nPC.mU().a(bYK, mob.getBrain());
                try {
                    HashSet hashSet = Sets.newHashSet();
                    nA nA2 = new nA(hashSet);
                    mob.getBrain().forEach((Brain.Visitor)nA2);
                    Map map2 = bXn.invoke(mob.getBrain());
                    bXo.invoke(mob, Brain.provider((Collection)hashSet, map2.keySet(), livingEntity -> Collections.EMPTY_LIST).makeBrain((net.minecraft.world.entity.LivingEntity)mob, mob.getBrain().pack()));
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }
        }
    }

    private static MethodHandle to() {
        if (!bYn.equals(Bukkit.getName())) {
            return null;
        }
        try {
            return lc.c(Class.forName(bYL), bYM, false);
        }
        catch (ClassNotFoundException classNotFoundException) {
            return null;
        }
    }

    static {
        bYn = nL.h("WZb9/THW", 2062461723);
        bYo = nL.h("wlddg9dpIuM=", 1980494047);
        bYp = nL.h("CLeV", -1794912223);
        bYq = nL.h("QfPGarf7", -2015998600);
        bYr = nL.h("ASUvCr4HaDcW6lVKSrCf6RS1AZmD2PHaM6vE2Khckqi6/EkumpDfqUvdY0SRvNUixXaIJG+I0yXAXXcq2ZGZG1k=", 1915724780);
        bYs = nL.h("FjvraWBj6FvX", -546453536);
        bYt = nL.h("e1o/nPEJ+oghFxFx7w==", 101659009);
        bYu = nL.h("l31lhXWuO8uB", 101743411);
        bYv = nL.h("ccdVkrhQu/dQ+04=", -560821855);
        bYw = nL.h("EcXcowDkcJ2UCANn8PwnFTmfjw7lPDNS4QMOHZj7bQz6Kxwg+LCQRAs=", 944735898);
        bYx = nL.h("PWlAaC5ryInrVCauZiH6l1zwxuRfEqvzSyX7lpgYFSEm52VMXSzp/Qw6v2cUxGcVeQ==", -1513897211);
        bYy = nL.h("apnCpA==", 1159939412);
        bYz = nL.h("+lr/a2DZxeg5uBG/7SHQ/GxlvdhLLQ==", -1173721092);
        bYA = nL.h("CpbTcJ+TPGdN9g==", -1063957313);
        bYB = nL.h("TWTyatjbwbaYhW9Y8n4k", 1397017012);
        bYC = nL.h("Ovuq1W9Izggc1Xhr6klSQ0IR0PErrQA0WIVftAe7Duy1ALr2HDDS9sZNjEKk", 1270255516);
        bYD = nL.h("cuDK", 602455995);
        bYE = nL.h("pdDAJLjoagY=", -1716508363);
        bYF = nL.h("Qhk2ji9jln1CPX4gkxFwLht5Gootrzxi8AOhjeo5J8jgMw==", -2021793447);
        bYG = nL.h("w2QkziWo/8AT3DdoQTx+uuK+cSRHue3z", 1253353213);
        bYH = nL.h("outoMe7swEcOvSumL4GJjPsu20T/75c=", 1659282559);
        bYI = nL.h("GA==", -735775189);
        bYJ = nL.h("DwPgdsowVXRwHJ+MekmnWSy9NXbS9zpeUwGuhy6OxkZK4s8=", -1316481076);
        bYK = nL.h("dnJdy7I=", -1093579348);
        bYL = nL.h("YB2ydu3ACcz0lnamFprCyKS/l8O0Z04NZUmh82631mnxRdNDZ3Ia9nmL1MYDTO3t6zYKtg==", 1164438638);
        bYM = nL.h("h/npn8atI9Qtqb4=", 1950098024);
        bYN = nL.h("8B3oJ6Nm723dSZZIFE4eMbK/5Bc7LNvw/xkbip9gYRltYzzNFLNw4V6p/0896PovRmBRyUmeX0T2WBHzvxKHCWs=", -425092636);
        bYO = nL.h("z7TOlYdK5cqL", -544784463);
        bYP = nL.h("sQZ7r2QjZIU1TTzOUWeyuVuEh+0MPAkODOR4mw==", -1560760290);
        bYQ = nL.h("L+TDlyLsew==", 1430012673);
        bYR = nL.h("o1MAZD14fwXlpe58", 1357071923);
        bYS = nL.h("/sQIQdVuzjF+MQ==", 282078650);
        bYT = nL.h("exQjhBKGr/LrQCHShyPomjF/BQ==", -641832543);
        bYU = nL.h("wSuaHBAAp6MccJoIvXm49Pod", 1601887263);
        bYV = nL.h("ox2MIUhMUiXZdtVA3fx9dpbRlsPB9tGT", 1869034390);
        bYW = nL.h("LmL2/KqYslkXgq8sf4fH/7bN", -1339255206);
        bYX = nL.h("5bCydJgFtTurgwqLqQs=", 426876154);
        bYY = nL.h("3zfZOfHr18IQ", 1724609907);
        bYZ = nL.h("/0+YzQ==", 661751229);
        bZa = nL.h("18InS0uHL3cw", 1552614038);
        bZb = nL.h("Zta0ylrMiyeMhq4=", -726240355);
        bZc = nL.h("KN3odNDaRlFv", -2104949096);
        bZd = nL.h("WarczuMdqWkVPcSUhw==", -1464830914);
        bZe = nL.h("H1C02A==", 2009325579);
        bZf = nL.h("xbalmzOniYIdX79GHLI=", -1367668263);
        bZg = nL.h("scTo+ldz8LWXn/ru", 1119315580);
        bZh = nL.h("lUmzJBC/EX4s3hckhGE=", -961760796);
        bZi = nL.h("MClf4CeWaDqspdZTlA==", 1390664616);
        bZj = nL.h("yEvtVne7Kw==", 82355046);
        bZk = nL.h("spcqHjIKYnSyG4FZ", -1498691770);
        bZl = nL.h("vjg8yQe+isEQ", 1790340123);
        bZm = nL.h("FLtlJS1zICcZry2lz1LGANvNCk0rG2w=", -741825922);
        bZn = nL.h("2CZQHadTFHM7NO8OA9ADw8A0Z/ChPg==", -1027617476);
        bZo = nL.h("N0yIeGGJgXLa", -1446085767);
        bZp = nL.h("unc6JhwI7BqQYMag", 1804592809);
        bZq = nL.h("qIta8B8b35F1IG27ROs=", 467221569);
        bZr = nL.h("C5z6Q19GXPKqJw==", -153261675);
        bZs = nL.h("wJmSvui/GrHwibtbR8o=", -1092995962);
        bZt = nL.h("DE+5WATMkhwlupKQeI1eN+o=", -1742515401);
        bZu = nL.h("intsVjq+", 994622200);
        bZv = nL.h("QUduGmxsDx3r6/N5jQ==", 1937335058);
        bZw = nL.h("Tr9zpCQYC1YFX5g=", -41445088);
        bZx = nL.h("f7JWDt+hnO6wbgyvc07aWwVvprn9nd3/sSktINdxZvkggbwcjyY=", 307990319);
        bXh = lc.d(Armadillo.class, bYO);
        bXi = lc.d(AttributeSupplier.class, Map.class);
        bXj = lc.c(AttributeSupplier.class, Map.class);
        bXk = lc.d(AttributeMap.class, AttributeSupplier.class);
        bXl = lc.c(Brain.class, bYP);
        bXm = EnumSet.of(org.bukkit.entity.EntityType.POLAR_BEAR, new org.bukkit.entity.EntityType[]{org.bukkit.entity.EntityType.BEE, org.bukkit.entity.EntityType.SILVERFISH, org.bukkit.entity.EntityType.SHULKER, org.bukkit.entity.EntityType.ENDERMITE, org.bukkit.entity.EntityType.ENDER_DRAGON, org.bukkit.entity.EntityType.BAT, org.bukkit.entity.EntityType.SLIME, org.bukkit.entity.EntityType.DOLPHIN, org.bukkit.entity.EntityType.MAGMA_CUBE, org.bukkit.entity.EntityType.HORSE, org.bukkit.entity.EntityType.GHAST, org.bukkit.entity.EntityType.HAPPY_GHAST, org.bukkit.entity.EntityType.SHULKER, org.bukkit.entity.EntityType.PHANTOM});
        bXn = lc.c(Brain.class, bYQ);
        bXo = lc.e(net.minecraft.world.entity.LivingEntity.class, Brain.class);
        bXp = lc.d(net.minecraft.world.entity.Entity.class, bYR);
        bXq = bYn.equals(Bukkit.getName()) ? lc.c(ServerGamePacketListenerImpl.class.getSuperclass(), bYS, false) : null;
        bXr = bYn.equals(Bukkit.getName()) ? lc.a(Level.class, bYT, false, new Class[0]) : null;
        bXs = NMSImpl.to();
        bXt = lc.a(ChunkMap.class, bYU, true, ServerPlayer.class, Boolean.TYPE);
        bXu = lc.d(ServerGamePacketListenerImpl.class, bYV);
        CONNECTION_DISCONNECT_LISTENER = lc.d(Connection.class, bYW);
        CONNECTION_PACKET_LISTENER = lc.d(Connection.class, bYX);
        bXv = lc.e(CraftBossBar.class, ServerBossEvent.class);
        bXw = (EntityDataAccessor)lc.e(net.minecraft.world.entity.Entity.class, bYY);
        ENDERDRAGON_CHECK_WALLS = lc.a(EnderDragon.class, true, Boolean.TYPE, new Class[]{AABB.class});
        ENDERDRAGON_HURT = lc.a(EnderDragon.class, bYZ, true, ServerLevel.class, List.class);
        ENDERDRAGON_KNOCKBACK = lc.a(EnderDragon.class, bZa, true, ServerLevel.class, List.class);
        bXy = (EntityDataAccessor)lc.e(EnderMan.class, bZb);
        bXz = lc.d(net.minecraft.world.entity.Entity.class, bZc);
        bXA = lc.e(AbstractSchoolingFish.class, Integer.TYPE);
        bXB = lc.d(net.minecraft.world.entity.Entity.class, EntityFluidInteraction.class);
        bXC = lc.d(EntityFluidInteraction.class, Map.class);
        bXD = lc.e(Mob.class, PathNavigation.class);
        bXF = lc.c(net.minecraft.world.entity.Entity.class, bZd, false);
        bXG = lc.d(net.minecraft.world.entity.Entity.class, bZd, false);
        bXH = lc.e(FallingBlockEntity.class, BlockState.class);
        bXI = lc.d(FishingHook.class, bZe);
        bXJ = lc.d(FlyingMoveControl.class, Boolean.TYPE);
        bXK = lc.e(FlyingMoveControl.class, Boolean.TYPE);
        FOX_SET_FACEPLANTED = lc.a(Fox.class, bZf, true, Boolean.TYPE);
        bXL = new Location(null, 0.0, 0.0, 0.0);
        bXM = new ConcurrentHashMap<UUID, Display.TextDisplay>();
        bXN = new ConcurrentHashMap<UUID, Display.TextDisplay>();
        bXP = lc.c(Mob.class, bZg);
        bXQ = (EntityDataAccessor)lc.e(Interaction.class, bZh);
        bXR = (EntityDataAccessor)lc.e(Interaction.class, bZi);
        bXS = lc.c(net.minecraft.world.entity.LivingEntity.class, bZj);
        bXT = lc.e(Mob.class, LookControl.class);
        bXU = lc.d(YggdrasilMinecraftSessionService.class, MinecraftClient.class);
        MOONRISE_IS_REAL_PLAYER = lc.d(ServerPlayer.class, bZk, false);
        bXV = lc.d(MoveControl.class, bZl);
        bXW = lc.a(PathNavigation.class, true, PathFinder.class, new Class[]{Integer.TYPE});
        bXX = lc.d(PathNavigation.class, Path.class);
        bXY = lc.c(PathNavigation.class, PathFinder.class);
        bXZ = lc.e(PathNavigation.class, Level.class);
        bYa = lc.a(net.minecraft.world.entity.Entity.class, bZm, true, new Class[0]);
        PAPER_LIVING_ENTITY_DETECT_EQUIPMENT_UPDATES = lc.a(net.minecraft.world.entity.LivingEntity.class, bZn, false, new Class[0]);
        PAPER_PLAYER_MOB_COUNTS = lc.c(ServerPlayer.class, bZo, false);
        bYb = lc.c(ClientboundPlayerInfoUpdatePacket.class, List.class);
        bYc = lc.c(Player.class, GameProfile.class);
        bYd = bYb;
        bYe = lc.d(ServerEntity.class, VecDeltaCodec.class);
        bYf = lc.d(Pufferfish.class, bZp);
        bYg = lc.d(Pufferfish.class, bZq);
        RABBIT_TYPE_DATAWATCHER = (EntityDataAccessor)lc.g(Rabbit.class, EntityDataAccessor.class);
        bYh = lp.sW();
        bYi = lc.d(ChunkMap.TrackedEntity.class, ServerEntity.class);
        SERVER_ENTITY_TRACK_DELTA = lc.c(ServerEntity.class, bZr);
        SERVER_ENTITY_UPDATE_INTERVAL = lc.c(ServerEntity.class, bZs);
        bYj = lc.d(net.minecraft.world.entity.Entity.class, EntityDimensions.class);
        bYk = lc.e(net.minecraft.world.entity.Entity.class, EntityDimensions.class);
        bYl = lc.c(Mob.class, bZg);
        bYm = lc.h(net.minecraft.world.entity.Entity.class, ChunkMap.TrackedEntity.class);
        WAITING_FOR_RESPAWN = lc.d(ServerGamePacketListenerImpl.class, bZt);
        bXO = lc.a(CraftBlock.class, bZu, false, new Class[0]) != null ? lc.a(CraftBlock.class, bZu, false, new Class[0]) : lc.a(CraftBlock.class, bZv, false, new Class[0]);
        try {
            bXE = new CustomEntityRegistry(BuiltInRegistries.ENTITY_TYPE);
            bPA = lc.b(BuiltInRegistries.class, bZw);
            bPA.invoke(bXE);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            Messaging.a(bZx, throwable.getMessage());
        }
    }
}

