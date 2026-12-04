/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.base.Splitter
 *  com.google.common.base.Strings
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.io.BaseEncoding
 *  com.google.common.primitives.Ints
 *  org.bukkit.Art
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Color
 *  org.bukkit.DyeColor
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.Rotation
 *  org.bukkit.Sound
 *  org.bukkit.SoundCategory
 *  org.bukkit.World
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.block.BlockFace
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 *  org.bukkit.entity.Ageable
 *  org.bukkit.entity.ArmorStand
 *  org.bukkit.entity.Damageable
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.FishHook
 *  org.bukkit.entity.Horse$Color
 *  org.bukkit.entity.Horse$Style
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Ocelot$Type
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Rabbit$Type
 *  org.bukkit.entity.Wolf$Variant
 *  org.bukkit.entity.Zombie
 *  org.bukkit.event.Event
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.SkullMeta
 *  org.bukkit.util.Vector
 *  org.json.simple.JSONObject
 *  org.json.simple.parser.JSONParser
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.io.BaseEncoding;
import com.google.common.primitives.Ints;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.PathfinderType;
import com.sheldera.nexusnpc.api.ai.StuckAction;
import com.sheldera.nexusnpc.api.ai.TeleportStuckAction;
import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.ai.tree.StatusMapper;
import com.sheldera.nexusnpc.api.command.Arg;
import com.sheldera.nexusnpc.api.command.Arg$FloatArrayFlagValidator;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.command.exception.NoPermissionsException;
import com.sheldera.nexusnpc.api.command.exception.RequirementMissingException;
import com.sheldera.nexusnpc.api.command.exception.ServerCommandException;
import com.sheldera.nexusnpc.api.event.CommandSenderCloneNPCEvent;
import com.sheldera.nexusnpc.api.event.CommandSenderCreateNPCEvent;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.event.NPCTeleportEvent;
import com.sheldera.nexusnpc.api.event.PlayerCloneNPCEvent;
import com.sheldera.nexusnpc.api.event.PlayerCreateNPCEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.gui.InventoryMenu;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.MemoryNPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.npc.templates.Template;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.EntityDim;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Paginator;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.Age;
import com.sheldera.nexusnpc.core.trait.Anchors;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import com.sheldera.nexusnpc.core.trait.AttributeTrait;
import com.sheldera.nexusnpc.core.trait.BatTrait;
import com.sheldera.nexusnpc.core.trait.BehaviorTrait;
import com.sheldera.nexusnpc.core.trait.BoundingBoxTrait;
import com.sheldera.nexusnpc.core.trait.ClickRedirectTrait;
import com.sheldera.nexusnpc.core.trait.CommandTrait;
import com.sheldera.nexusnpc.core.trait.Controllable;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.DisguiseTrait;
import com.sheldera.nexusnpc.core.trait.DropsTrait;
import com.sheldera.nexusnpc.core.trait.EnderCrystalTrait;
import com.sheldera.nexusnpc.core.trait.EndermanTrait;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.nexusnpc.core.trait.ForcefieldTrait;
import com.sheldera.nexusnpc.core.trait.GameModeTrait;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.HomeTrait;
import com.sheldera.nexusnpc.core.trait.HorseModifiers;
import com.sheldera.nexusnpc.core.trait.ItemFrameTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import com.sheldera.nexusnpc.core.trait.MountTrait;
import com.sheldera.nexusnpc.core.trait.OcelotModifiers;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.nexusnpc.core.trait.PaintingTrait;
import com.sheldera.nexusnpc.core.trait.PausePathfindingTrait;
import com.sheldera.nexusnpc.core.trait.Poses;
import com.sheldera.nexusnpc.core.trait.Powered;
import com.sheldera.nexusnpc.core.trait.RabbitType;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.nexusnpc.core.trait.ScaledMaxHealthTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.core.trait.SheepTrait;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import com.sheldera.nexusnpc.core.trait.SitTrait;
import com.sheldera.nexusnpc.core.trait.SkinLayers;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.nexusnpc.core.trait.SlimeSize;
import com.sheldera.nexusnpc.core.trait.TargetableTrait;
import com.sheldera.nexusnpc.core.trait.WitherTrait;
import com.sheldera.nexusnpc.core.trait.WolfModifiers;
import com.sheldera.nexusnpc.core.trait.versioned.TextDisplayTrait;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import com.sheldera.practicebot.x.gB;
import com.sheldera.practicebot.x.gC;
import com.sheldera.practicebot.x.gE;
import com.sheldera.practicebot.x.gG;
import com.sheldera.practicebot.x.gJ;
import com.sheldera.practicebot.x.gM;
import com.sheldera.practicebot.x.gO;
import com.sheldera.practicebot.x.gP;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hM;
import com.sheldera.practicebot.x.hc;
import com.sheldera.practicebot.x.hd;
import com.sheldera.practicebot.x.iD;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iO;
import com.sheldera.practicebot.x.iR;
import com.sheldera.practicebot.x.iX;
import com.sheldera.practicebot.x.ik;
import com.sheldera.practicebot.x.il;
import com.sheldera.practicebot.x.im;
import com.sheldera.practicebot.x.in;
import com.sheldera.practicebot.x.ip;
import com.sheldera.practicebot.x.iu;
import com.sheldera.practicebot.x.jW;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jc;
import com.sheldera.practicebot.x.je;
import com.sheldera.practicebot.x.jo;
import com.sheldera.practicebot.x.kR;
import com.sheldera.practicebot.x.ks;
import com.sheldera.practicebot.x.lb;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.lo;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URI;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.Vector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.bukkit.Art;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.DyeColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Rotation;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.BlockFace;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Damageable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.Horse;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Player;
import org.bukkit.entity.Rabbit;
import org.bukkit.entity.Wolf;
import org.bukkit.entity.Zombie;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

@Requirements(kQ=true, kP=true)
public class gD {
    private final gM aUI;
    private final hd aUJ;
    private final jW aUK;
    private final TemplateRegistry aUL;
    private final NPCRegistry aUM;
    private static boolean aUN;
    private static final /* synthetic */ String aUO;
    private static final /* synthetic */ String aUP;
    private static final /* synthetic */ String aUQ;
    private static final /* synthetic */ String aUR;
    private static final /* synthetic */ String aUS;
    private static final /* synthetic */ String aUT;
    private static final /* synthetic */ String aUU;
    private static final /* synthetic */ String aUV;
    private static final /* synthetic */ String aUW;
    private static final /* synthetic */ String aUXX;
    private static final /* synthetic */ String aUY;
    private static final /* synthetic */ String aUZ;
    private static final /* synthetic */ String aVa;
    private static final /* synthetic */ String aVb;
    private static final /* synthetic */ String aVc;
    private static final /* synthetic */ String aVd;
    private static final /* synthetic */ String aVe;
    private static final /* synthetic */ String aVf;
    private static final /* synthetic */ String aVg;
    private static final /* synthetic */ String aVh;
    private static final /* synthetic */ String aVi;
    private static final /* synthetic */ String aVj;
    private static final /* synthetic */ String aVk;
    private static final /* synthetic */ String aVl;
    private static final /* synthetic */ String aVm;
    private static final /* synthetic */ String aVn;
    private static final /* synthetic */ String aVo;
    private static final /* synthetic */ String aVp;
    private static final /* synthetic */ String aVq;
    private static final /* synthetic */ String aVr;
    private static final /* synthetic */ String aVs;
    private static final /* synthetic */ String aVt;
    private static final /* synthetic */ String aVu;
    private static final /* synthetic */ String aVv;
    private static final /* synthetic */ String aVw;
    private static final /* synthetic */ String aVx;
    private static final /* synthetic */ String aVy;
    private static final /* synthetic */ String aVz;
    private static final /* synthetic */ String aVA;
    private static final /* synthetic */ String aVB;
    private static final /* synthetic */ String aVC;
    private static final /* synthetic */ String aVD;
    private static final /* synthetic */ String aVE;
    private static final /* synthetic */ String aVF;
    private static final /* synthetic */ String aVG;
    private static final /* synthetic */ String aVH;
    private static final /* synthetic */ String aVI;
    private static final /* synthetic */ String aVJ;
    private static final /* synthetic */ String aVK;
    private static final /* synthetic */ String aVL;
    private static final /* synthetic */ String aVM;
    private static final /* synthetic */ String aVN;
    private static final /* synthetic */ String aVO;
    private static final /* synthetic */ String aVP;
    private static final /* synthetic */ String aVQ;
    private static final /* synthetic */ String aVR;
    private static final /* synthetic */ String aVS;
    private static final /* synthetic */ String aVT;
    private static final /* synthetic */ String aVU;
    private static final /* synthetic */ String aVV;
    private static final /* synthetic */ String aVW;
    private static final /* synthetic */ String aVX;
    private static final /* synthetic */ String aVY;
    private static final /* synthetic */ String aVZ;
    private static final /* synthetic */ String aWa;
    private static final /* synthetic */ String aWb;
    private static final /* synthetic */ String aWc;
    private static final /* synthetic */ String aWd;
    private static final /* synthetic */ String aWe;
    private static final /* synthetic */ String aWf;
    private static final /* synthetic */ String aWg;
    private static final /* synthetic */ String aWh;
    private static final /* synthetic */ String aWi;
    private static final /* synthetic */ String aWj;
    private static final /* synthetic */ String aWk;
    private static final /* synthetic */ String aWl;
    private static final /* synthetic */ String aWm;
    private static final /* synthetic */ String aWn;
    private static final /* synthetic */ String aWo;
    private static final /* synthetic */ String aWp;
    private static final /* synthetic */ String aWq;
    private static final /* synthetic */ String aWr;
    private static final /* synthetic */ String aWs;
    private static final /* synthetic */ String aWt;
    private static final /* synthetic */ String aWu;
    private static final /* synthetic */ String aWv;
    private static final /* synthetic */ String aWw;
    private static final /* synthetic */ String aWx;
    private static final /* synthetic */ String aWy;
    private static final /* synthetic */ String aWz;
    private static final /* synthetic */ String aWA;
    private static final /* synthetic */ String aWB;
    private static final /* synthetic */ String aWC;
    private static final /* synthetic */ String aWD;
    private static final /* synthetic */ String aWE;
    private static final /* synthetic */ String aWF;
    private static final /* synthetic */ String aWG;
    private static final /* synthetic */ String aWH;
    private static final /* synthetic */ String aWI;
    private static final /* synthetic */ String aWJ;
    private static final /* synthetic */ String aWK;
    private static final /* synthetic */ String aWL;
    private static final /* synthetic */ String aWM;
    private static final /* synthetic */ String aWN;
    private static final /* synthetic */ String aWO;
    private static final /* synthetic */ String aWP;
    private static final /* synthetic */ String aWQ;
    private static final /* synthetic */ String aWR;
    private static final /* synthetic */ String aWS;
    private static final /* synthetic */ String aWT;
    private static final /* synthetic */ String aWU;
    private static final /* synthetic */ String aWV;
    private static final /* synthetic */ String aWW;
    private static final /* synthetic */ String aWX;
    private static final /* synthetic */ String aWY;
    private static final /* synthetic */ String aWZ;
    private static final /* synthetic */ String aXa;
    private static final /* synthetic */ String aXb;
    private static final /* synthetic */ String aXc;
    private static final /* synthetic */ String aXd;
    private static final /* synthetic */ String aXe;
    private static final /* synthetic */ String aXf;
    private static final /* synthetic */ String aXg;
    private static final /* synthetic */ String aXh;
    private static final /* synthetic */ String aXi;
    private static final /* synthetic */ String aXj;
    private static final /* synthetic */ String aXk;
    private static final /* synthetic */ String aXl;
    private static final /* synthetic */ String aXm;
    private static final /* synthetic */ String aXn;
    private static final /* synthetic */ String aXo;
    private static final /* synthetic */ String aXp;
    private static final /* synthetic */ String aXq;
    private static final /* synthetic */ String aXr;
    private static final /* synthetic */ String aXs;
    private static final /* synthetic */ String aXt;
    private static final /* synthetic */ String aXu;
    private static final /* synthetic */ String aXv;
    private static final /* synthetic */ String aXw;
    private static final /* synthetic */ String aXx;
    private static final /* synthetic */ String aXy;
    private static final /* synthetic */ String aXz;
    private static final /* synthetic */ String aXA;
    private static final /* synthetic */ String aXB;
    private static final /* synthetic */ String aXC;
    private static final /* synthetic */ String aXD;
    private static final /* synthetic */ String aXE;
    private static final /* synthetic */ String aXF;
    private static final /* synthetic */ String aXG;
    private static final /* synthetic */ String aXH;
    private static final /* synthetic */ String aXI;
    private static final /* synthetic */ String aXJ;
    private static final /* synthetic */ String aXK;
    private static final /* synthetic */ String aXL;
    private static final /* synthetic */ String aXM;
    private static final /* synthetic */ String aXN;
    private static final /* synthetic */ String aXO;
    private static final /* synthetic */ String aXP;
    private static final /* synthetic */ String aXQ;
    private static final /* synthetic */ String aXR;
    private static final /* synthetic */ String aXS;
    private static final /* synthetic */ String aXT;
    private static final /* synthetic */ String aXU;
    private static final /* synthetic */ String aXV;
    private static final /* synthetic */ String aXW;
    private static final /* synthetic */ String aXX;
    private static final /* synthetic */ String aXY;
    private static final /* synthetic */ String aXZ;
    private static final /* synthetic */ String aYa;
    private static final /* synthetic */ String aYb;
    private static final /* synthetic */ String aYc;
    private static final /* synthetic */ String aYd;
    private static final /* synthetic */ String aYe;
    private static final /* synthetic */ String aYf;
    private static final /* synthetic */ String aYg;
    private static final /* synthetic */ String aYh;
    private static final /* synthetic */ String aYi;
    private static final /* synthetic */ String aYj;
    private static final /* synthetic */ String aYk;
    private static final /* synthetic */ String aYl;
    private static final /* synthetic */ String aYm;
    private static final /* synthetic */ String aYn;
    private static final /* synthetic */ String aYo;
    private static final /* synthetic */ String aYp;
    private static final /* synthetic */ String aYq;
    private static final /* synthetic */ String aYr;
    private static final /* synthetic */ String aYs;
    private static final /* synthetic */ String aYt;
    private static final /* synthetic */ String aYu;
    private static final /* synthetic */ String aYv;
    private static final /* synthetic */ String aYw;
    private static final /* synthetic */ String aYx;
    private static final /* synthetic */ String aYy;
    private static final /* synthetic */ String aYz;
    private static final /* synthetic */ String aYA;
    private static final /* synthetic */ String aYB;
    private static final /* synthetic */ String aYC;
    private static final /* synthetic */ String aYD;
    private static final /* synthetic */ String aYE;
    private static final /* synthetic */ String aYF;
    private static final /* synthetic */ String aYG;
    private static final /* synthetic */ String aYH;
    private static final /* synthetic */ String aYI;
    private static final /* synthetic */ String aYJ;
    private static final /* synthetic */ String aYK;
    private static final /* synthetic */ String aYL;
    private static final /* synthetic */ String aYM;
    private static final /* synthetic */ String aYN;
    private static final /* synthetic */ String aYO;
    private static final /* synthetic */ String aYP;
    private static final /* synthetic */ String aYQ;
    private static final /* synthetic */ String aYR;
    private static final /* synthetic */ String aYS;
    private static final /* synthetic */ String aYT;
    private static final /* synthetic */ String aYU;
    private static final /* synthetic */ String aYV;
    private static final /* synthetic */ String aYW;
    private static final /* synthetic */ String aYX;
    private static final /* synthetic */ String aYY;
    private static final /* synthetic */ String aYZ;
    private static final /* synthetic */ String aZa;
    private static final /* synthetic */ String aZb;
    private static final /* synthetic */ String aZc;
    private static final /* synthetic */ String aZd;
    private static final /* synthetic */ String aZe;
    private static final /* synthetic */ String aZf;
    private static final /* synthetic */ String aZg;
    private static final /* synthetic */ String aZh;
    private static final /* synthetic */ String aZi;
    private static final /* synthetic */ String aZj;
    private static final /* synthetic */ String aZk;
    private static final /* synthetic */ String aZl;
    private static final /* synthetic */ String aZm;
    private static final /* synthetic */ String aZn;
    private static final /* synthetic */ String aZo;
    private static final /* synthetic */ String aZp;
    private static final /* synthetic */ String aZq;
    private static final /* synthetic */ String aZr;
    private static final /* synthetic */ String aZs;
    private static final /* synthetic */ String aZt;
    private static final /* synthetic */ String aZu;
    private static final /* synthetic */ String aZv;
    private static final /* synthetic */ String aZw;
    private static final /* synthetic */ String aZx;
    private static final /* synthetic */ String aZy;
    private static final /* synthetic */ String aZz;
    private static final /* synthetic */ String aZA;
    private static final /* synthetic */ String aZB;
    private static final /* synthetic */ String aZC;
    private static final /* synthetic */ String aZD;
    private static final /* synthetic */ String aZE;
    private static final /* synthetic */ String aZF;
    private static final /* synthetic */ String aZG;
    private static final /* synthetic */ String aZH;
    private static final /* synthetic */ String aZI;
    private static final /* synthetic */ String aZJ;
    private static final /* synthetic */ String aZK;
    private static final /* synthetic */ String aZL;
    private static final /* synthetic */ String aZM;
    private static final /* synthetic */ String aZN;
    private static final /* synthetic */ String aZO;
    private static final /* synthetic */ String aZP;
    private static final /* synthetic */ String aZQ;
    private static final /* synthetic */ String aZR;
    private static final /* synthetic */ String aZS;
    private static final /* synthetic */ String aZT;
    private static final /* synthetic */ String aZU;
    private static final /* synthetic */ String aZV;
    private static final /* synthetic */ String aZW;
    private static final /* synthetic */ String aZX;
    private static final /* synthetic */ String aZY;
    private static final /* synthetic */ String aZZ;
    private static final /* synthetic */ String baa;
    private static final /* synthetic */ String bab;
    private static final /* synthetic */ String bac;
    private static final /* synthetic */ String bad;
    private static final /* synthetic */ String bae;
    private static final /* synthetic */ String baf;
    private static final /* synthetic */ String bag;
    private static final /* synthetic */ String bah;
    private static final /* synthetic */ String bai;
    private static final /* synthetic */ String baj;
    private static final /* synthetic */ String bak;
    private static final /* synthetic */ String bal;
    private static final /* synthetic */ String bam;
    private static final /* synthetic */ String ban;
    private static final /* synthetic */ String bao;
    private static final /* synthetic */ String bap;
    private static final /* synthetic */ String baq;
    private static final /* synthetic */ String bas;
    private static final /* synthetic */ String bat;
    private static final /* synthetic */ String bau;
    private static final /* synthetic */ String bav;
    private static final /* synthetic */ String baw;
    private static final /* synthetic */ String bax;
    private static final /* synthetic */ String bay;
    private static final /* synthetic */ String baz;
    private static final /* synthetic */ String baA;
    private static final /* synthetic */ String baB;
    private static final /* synthetic */ String baC;
    private static final /* synthetic */ String baD;
    private static final /* synthetic */ String baE;
    private static final /* synthetic */ String baF;
    private static final /* synthetic */ String baG;
    private static final /* synthetic */ String baH;
    private static final /* synthetic */ String baI;
    private static final /* synthetic */ String baJ;
    private static final /* synthetic */ String baK;
    private static final /* synthetic */ String baL;
    private static final /* synthetic */ String baM;
    private static final /* synthetic */ String baN;
    private static final /* synthetic */ String baO;
    private static final /* synthetic */ String baP;
    private static final /* synthetic */ String baQ;
    private static final /* synthetic */ String baR;
    private static final /* synthetic */ String baS;
    private static final /* synthetic */ String baT;
    private static final /* synthetic */ String baU;
    private static final /* synthetic */ String baV;
    private static final /* synthetic */ String baW;
    private static final /* synthetic */ String baX;
    private static final /* synthetic */ String baY;
    private static final /* synthetic */ String baZ;
    private static final /* synthetic */ String bba;
    private static final /* synthetic */ String bbb;
    private static final /* synthetic */ String bbc;
    private static final /* synthetic */ String bbd;
    private static final /* synthetic */ String bbe;
    private static final /* synthetic */ String bbf;
    private static final /* synthetic */ String bbg;
    private static final /* synthetic */ String bbh;
    private static final /* synthetic */ String bbi;
    private static final /* synthetic */ String bbj;
    private static final /* synthetic */ String bbk;
    private static final /* synthetic */ String bbl;
    private static final /* synthetic */ String bbm;
    private static final /* synthetic */ String bbn;
    private static final /* synthetic */ String bbo;
    private static final /* synthetic */ String bbp;
    private static final /* synthetic */ String bbq;
    private static final /* synthetic */ String bbr;
    private static final /* synthetic */ String bbs;
    private static final /* synthetic */ String bbt;
    private static final /* synthetic */ String bbu;
    private static final /* synthetic */ String bbv;
    private static final /* synthetic */ String bbw;
    private static final /* synthetic */ String bbx;
    private static final /* synthetic */ String bby;
    private static final /* synthetic */ String bbz;
    private static final /* synthetic */ String bbA;
    private static final /* synthetic */ String bbB;
    private static final /* synthetic */ String bbC;
    private static final /* synthetic */ String bbD;
    private static final /* synthetic */ String bbE;
    private static final /* synthetic */ String bbF;
    private static final /* synthetic */ String bbG;
    private static final /* synthetic */ String bbH;
    private static final /* synthetic */ String bbI;
    private static final /* synthetic */ String bbJ;
    private static final /* synthetic */ String bbK;
    private static final /* synthetic */ String bbL;
    private static final /* synthetic */ String bbM;
    private static final /* synthetic */ String bbN;
    private static final /* synthetic */ String bbO;
    private static final /* synthetic */ String bbP;
    private static final /* synthetic */ String bbQ;
    private static final /* synthetic */ String bbR;
    private static final /* synthetic */ String bbS;
    private static final /* synthetic */ String bbT;
    private static final /* synthetic */ String bbU;
    private static final /* synthetic */ String bbV;
    private static final /* synthetic */ String bbW;
    private static final /* synthetic */ String bbX;
    private static final /* synthetic */ String bbY;
    private static final /* synthetic */ String bbZ;
    private static final /* synthetic */ String bca;
    private static final /* synthetic */ String bcb;
    private static final /* synthetic */ String bcc;
    private static final /* synthetic */ String bcd;
    private static final /* synthetic */ String bce;
    private static final /* synthetic */ String bcf;
    private static final /* synthetic */ String bcg;
    private static final /* synthetic */ String bch;
    private static final /* synthetic */ String bci;
    private static final /* synthetic */ String bcj;
    private static final /* synthetic */ String bck;
    private static final /* synthetic */ String bcl;
    private static final /* synthetic */ String bcm;
    private static final /* synthetic */ String bcn;
    private static final /* synthetic */ String bco;
    private static final /* synthetic */ String bcp;
    private static final /* synthetic */ String bcq;
    private static final /* synthetic */ String bcr;
    private static final /* synthetic */ String bcs;
    private static final /* synthetic */ String bct;
    private static final /* synthetic */ String bcu;
    private static final /* synthetic */ String bcv;
    private static final /* synthetic */ String bcw;
    private static final /* synthetic */ String bcx;
    private static final /* synthetic */ String bcy;
    private static final /* synthetic */ String bcz;
    private static final /* synthetic */ String bcA;
    private static final /* synthetic */ String bcB;
    private static final /* synthetic */ String bcC;
    private static final /* synthetic */ String bcD;
    private static final /* synthetic */ String bcE;
    private static final /* synthetic */ String bcF;
    private static final /* synthetic */ String bcG;
    private static final /* synthetic */ String bcH;
    private static final /* synthetic */ String bcI;
    private static final /* synthetic */ String bcJ;
    private static final /* synthetic */ String bcK;
    private static final /* synthetic */ String bcL;
    private static final /* synthetic */ String bcM;
    private static final /* synthetic */ String bcN;
    private static final /* synthetic */ String bcO;
    private static final /* synthetic */ String bcP;
    private static final /* synthetic */ String bcQ;
    private static final /* synthetic */ String bcR;
    private static final /* synthetic */ String bcS;
    private static final /* synthetic */ String bcT;
    private static final /* synthetic */ String bcU;
    private static final /* synthetic */ String bcV;
    private static final /* synthetic */ String bcW;
    private static final /* synthetic */ String bcX;
    private static final /* synthetic */ String bcY;
    private static final /* synthetic */ String bcZ;
    private static final /* synthetic */ String bda;
    private static final /* synthetic */ String bdb;
    private static final /* synthetic */ String bdc;
    private static final /* synthetic */ String bdd;
    private static final /* synthetic */ String bde;
    private static final /* synthetic */ String bdf;
    private static final /* synthetic */ String bdg;
    private static final /* synthetic */ String bdh;
    private static final /* synthetic */ String bdi;
    private static final /* synthetic */ String bdj;
    private static final /* synthetic */ String bdk;
    private static final /* synthetic */ String bdl;
    private static final /* synthetic */ String bdm;
    private static final /* synthetic */ String bdn;
    private static final /* synthetic */ String bdo;
    private static final /* synthetic */ String bdp;
    private static final /* synthetic */ String bdq;
    private static final /* synthetic */ String bdr;
    private static final /* synthetic */ String bds;
    private static final /* synthetic */ String bdt;
    private static final /* synthetic */ String bdu;
    private static final /* synthetic */ String bdv;
    private static final /* synthetic */ String bdw;
    private static final /* synthetic */ String bdx;
    private static final /* synthetic */ String bdy;
    private static final /* synthetic */ String bdz;
    private static final /* synthetic */ String bdA;
    private static final /* synthetic */ String bdB;
    private static final /* synthetic */ String bdC;
    private static final /* synthetic */ String bdD;
    private static final /* synthetic */ String bdE;
    private static final /* synthetic */ String bdF;
    private static final /* synthetic */ String bdG;
    private static final /* synthetic */ String bdH;
    private static final /* synthetic */ String bdI;
    private static final /* synthetic */ String bdJ;
    private static final /* synthetic */ String bdK;
    private static final /* synthetic */ String bdL;
    private static final /* synthetic */ String bdM;
    private static final /* synthetic */ String bdN;
    private static final /* synthetic */ String bdO;
    private static final /* synthetic */ String bdP;
    private static final /* synthetic */ String bdQ;
    private static final /* synthetic */ String bdR;
    private static final /* synthetic */ String bdS;
    private static final /* synthetic */ String bdT;
    private static final /* synthetic */ String bdU;
    private static final /* synthetic */ String bdV;
    private static final /* synthetic */ String bdW;
    private static final /* synthetic */ String bdX;
    private static final /* synthetic */ String bdY;
    private static final /* synthetic */ String bdZ;
    private static final /* synthetic */ String bea;
    private static final /* synthetic */ String beb;
    private static final /* synthetic */ String bec;

    public gD(gh gh2) {
        this.aUJ = gh2.pa();
        this.aUK = gh2.pd();
        this.aUL = gh2.io();
        this.aUM = gh2.ip();
        this.aUI = new gM(this.aUJ);
    }

    @Command(km={"npc"}, kv="activationrange [range]", kn="", ks={"activationrange"}, kr=1, kq=2, fO="nexusnpc.npc.activationrange")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Integer n2) {
        if (n2 == null) {
            nPC.mU().c(NPC$Metadata.ACTIVATION_RANGE);
        } else {
            nPC.mU().c(NPC$Metadata.ACTIVATION_RANGE, n2);
        }
        Messaging.b(commandSender, aUO, n2);
    }

    @Command(km={"npc"}, kv="age [age] (-l(ock))", kn="", ko="l", ks={"age"}, kr=1, kq=2, fO="nexusnpc.npc.age")
    public void e(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        if (!nPC.nv() || !(nPC.jw() instanceof Ageable) && !(nPC.jw() instanceof Zombie) && !nPC.jw().getType().name().equals(aUP)) {
            throw new CommandException(aUQ, nPC.jx());
        }
        Age age = nPC.l(Age.class);
        boolean bl2 = commandContext.a('l');
        if (bl2) {
            Messaging.b(commandSender, age.toggle() ? aUR : aUS, new Object[0]);
        }
        if (commandContext.ky() <= 1) {
            if (!bl2) {
                age.describe(commandSender);
            }
            return;
        }
        int n2 = 0;
        try {
            n2 = commandContext.D(1);
            if (n2 > 0) {
                throw new CommandException(aUT);
            }
            Messaging.b(commandSender, aUU, nPC.jx(), n2);
        }
        catch (NumberFormatException numberFormatException) {
            if (commandContext.getString(1).equalsIgnoreCase(aUV)) {
                n2 = -24000;
                Messaging.b(commandSender, aUW, nPC.jx());
            }
            if (commandContext.getString(1).equalsIgnoreCase(aUXX)) {
                n2 = 0;
                Messaging.b(commandSender, aUY, nPC.jx());
            }
            throw new CommandException(aUT);
        }
        age.setAge(n2);
    }

    @Command(km={"npc"}, kv="aggressive [true|false] (-t(emporary))", kn="", ko="t", ks={"aggressive"}, kr=1, kq=2, fO="nexusnpc.npc.aggressive")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Boolean bl2) {
        boolean bl3;
        boolean bl4 = bl2 != null ? bl2 : (bl3 = nPC.mU().a(NPC$Metadata.AGGRESSIVE, false) == false);
        if (commandContext.a('t')) {
            nPC.mU().b(NPC$Metadata.AGGRESSIVE, bl2);
        } else {
            nPC.mU().c(NPC$Metadata.AGGRESSIVE, bl3);
        }
        lc.setAggressive(nPC.jw(), bl3);
    }

    @Command(km={"npc"}, kv="ai (true|false)", kn="", ks={"ai"}, kr=1, kq=2, fO="nexusnpc.npc.ai")
    public void b(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Boolean bl2) {
        boolean bl3 = bl2 == null ? !nPC.ny() : bl2;
        nPC.ad(bl3);
        Messaging.b(commandSender, bl3 ? aUZ : aVa, new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Command(km={"npc"}, kv="anchor (--save [name]|--assume [name]|--remove [name]) (-a) (-c)", kn="", ko="ac", ks={"anchor"}, kr=1, kq=3, fO="nexusnpc.npc.anchor")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"save"}) String string, @Flag(kL={"assume"}) String string2, @Flag(kL={"remove"}) String string3) {
        Anchors anchors = nPC.l(Anchors.class);
        if (string != null) {
            if (string.isEmpty()) {
                throw new CommandException(aVb);
            }
            if (commandContext.kC() == null) {
                throw new ServerCommandException();
            }
            if (commandContext.a('c')) {
                if (!anchors.addAnchor(string, commandContext.kD())) throw new CommandException(aVd, string);
                Messaging.b(commandSender, aVc, new Object[0]);
            } else {
                if (!anchors.addAnchor(string, commandContext.kC())) throw new CommandException(aVd, string);
                Messaging.b(commandSender, aVc, new Object[0]);
            }
        } else if (string2 != null) {
            if (string2.isEmpty()) {
                throw new CommandException(aVb);
            }
            kR kR2 = anchors.getAnchor(string2);
            if (kR2 == null) {
                throw new CommandException(aVe, string2);
            }
            nPC.a(kR2.getLocation(), PlayerTeleportEvent.TeleportCause.COMMAND);
        } else if (string3 != null) {
            if (string3.isEmpty()) {
                throw new CommandException(aVb);
            }
            if (!anchors.removeAnchor(anchors.getAnchor(string3))) throw new CommandException(aVe, string3);
            Messaging.b(commandSender, aVf, new Object[0]);
        } else if (!commandContext.a('a')) {
            int n2;
            Paginator paginator = new Paginator().S(aVg).ae(commandSender instanceof ConsoleCommandSender);
            paginator.addLine(aVh);
            for (n2 = 0; n2 < anchors.getAnchors().size(); ++n2) {
                if (anchors.getAnchors().get(n2).sA()) {
                    String string4 = n2 + aVi + anchors.getAnchors().get(n2).jx() + aVj + anchors.getAnchors().get(n2).getLocation().getWorld().getName() + aVk + anchors.getAnchors().get(n2).getLocation().getBlockX() + aVl + anchors.getAnchors().get(n2).getLocation().getBlockY() + aVl + anchors.getAnchors().get(n2).getLocation().getBlockZ();
                    paginator.addLine(string4);
                    continue;
                }
                String[] stringArray = anchors.getAnchors().get(n2).sz();
                String string5 = n2 + aVi + anchors.getAnchors().get(n2).jx() + aVm + stringArray[0] + aVk + stringArray[1] + aVl + stringArray[2] + aVl + stringArray[3] + aVn;
                paginator.addLine(string5);
            }
            n2 = commandContext.z(1, 1);
            if (!paginator.sendPage(commandSender, n2)) {
                throw new CommandException(aVo, n2);
            }
        }
        if (!commandContext.a('a')) {
            return;
        }
        if (commandSender instanceof ConsoleCommandSender) {
            throw new ServerCommandException();
        }
        nPC.a(commandContext.kC(), PlayerTeleportEvent.TeleportCause.COMMAND);
    }

    @Command(km={"npc"}, kv="armorstand --visible [visible] --small [small] --marker [marker] --gravity [gravity] --arms [arms] --baseplate [baseplate] --(head|body|leftarm|leftleg|rightarm|rightleg)pose [angle x,y,z]", kn="", ks={"armorstand"}, kr=1, kq=1, kw={"bodypose", "leftarmpose", "rightarmpose", "leftlegpose", "rightlegpose"}, fO="nexusnpc.npc.armorstand")
    @Requirements(kQ=true, kP=true, kS={EntityType.ARMOR_STAND})
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"visible"}) Boolean bl2, @Flag(kL={"small"}) Boolean bl3, @Flag(kL={"gravity"}) Boolean bl4, @Flag(kL={"arms"}) Boolean bl5, @Flag(kL={"marker"}) Boolean bl6, @Flag(kL={"baseplate"}) Boolean bl7) {
        ArmorStandTrait armorStandTrait = nPC.l(ArmorStandTrait.class);
        if (bl2 != null) {
            armorStandTrait.setVisible(bl2);
        }
        if (bl3 != null) {
            armorStandTrait.setSmall(bl3);
        }
        if (bl4 != null) {
            armorStandTrait.setGravity(bl4);
        }
        if (bl6 != null) {
            armorStandTrait.setMarker(bl6);
        }
        if (bl5 != null) {
            armorStandTrait.setHasArms(bl5);
        }
        if (bl7 != null) {
            armorStandTrait.setHasBaseplate(bl7);
        }
        ArmorStand armorStand = (ArmorStand)nPC.jw();
        if (commandContext.bz(aVp)) {
            armorStand.setHeadPose(commandContext.c1(commandContext.bv(aVp)));
        }
        if (commandContext.bz(aVq)) {
            armorStand.setBodyPose(commandContext.c1(commandContext.bv(aVq)));
        }
        if (commandContext.bz(aVr)) {
            armorStand.setLeftArmPose(commandContext.c1(commandContext.bv(aVr)));
        }
        if (commandContext.bz(aVs)) {
            armorStand.setLeftLegPose(commandContext.c1(commandContext.bv(aVs)));
        }
        if (commandContext.bz(aVt)) {
            armorStand.setRightArmPose(commandContext.c1(commandContext.bv(aVt)));
        }
        if (commandContext.bz(aVu)) {
            armorStand.setRightLegPose(commandContext.c1(commandContext.bv(aVu)));
        }
    }

    @Command(km={"npc"}, kv="attribute [attribute] [value]", kn="", ks={"attribute"}, kr=2, kq=3, fO="nexusnpc.npc.attribute")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, kj=gE.class) String string, @Arg(value=2) Double d2) {
        Attribute attribute = SpigotUtil.a(Attribute.class, string);
        if (attribute == null) {
            Messaging.a(commandSender, aVv, string);
            return;
        }
        AttributeTrait attributeTrait = nPC.l(AttributeTrait.class);
        if (d2 == null) {
            attributeTrait.resetToDefaultValue(attribute);
            Messaging.b(commandSender, aVw, string);
        } else {
            attributeTrait.setAttributeValue(attribute, d2);
            Messaging.b(commandSender, aVx, string, d2);
        }
    }

    @Command(km={"npc"}, kv="bat --awake [awake]", kn="", ks={"bat"}, kr=1, kq=1, fO="nexusnpc.npc.bat")
    @Requirements(kQ=true, kP=true, kM={EntityType.BAT})
    public void c(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"awake"}) Boolean bl2) {
        if (bl2 == null) {
            throw new CommandException();
        }
        nPC.l(BatTrait.class).setAwake(bl2);
        Messaging.b(commandSender, bl2 != false ? aVy : aVz, nPC.jx());
    }

    @Command(km={"npc"}, kv="behavior [file.yml]", kn="", ks={"behavior"}, kr=1, kq=1, fO="nexusnpc.npc.behavior")
    public void d(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) String string) {
        if (string == null) {
            throw new CommandException(aVA);
        }
        BehaviorTrait behaviorTrait = nPC.l(BehaviorTrait.class);
        File file = new File(NexusCoreAPI.ie(), aVB);
        File file2 = new File(file, string);
        if (!file2.exists() || !file2.getParentFile().equals(file)) {
            throw new CommandException(aVA);
        }
        behaviorTrait.applyBehaviorsFromFile(file2);
        Messaging.b(commandSender, aVC, nPC.jx(), string);
    }

    @Command(km={"npc"}, kv="breakblock --location [x,y,z] --radius [radius]", kn="", ks={"breakblock"}, kr=1, kq=1, kw={"location"}, fO="nexusnpc.npc.breakblock")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"radius"}) Double d2) {
        BlockBreaker$BlockBreakerConfiguration blockBreaker$BlockBreakerConfiguration = new BlockBreaker$BlockBreakerConfiguration();
        if (d2 != null) {
            blockBreaker$BlockBreakerConfiguration.o(d2);
        } else if (gw.DEFAULT_BLOCK_BREAKER_RADIUS.asDouble() > 0.0) {
            blockBreaker$BlockBreakerConfiguration.o(gw.DEFAULT_BLOCK_BREAKER_RADIUS.asDouble());
        }
        if (nPC.jw() instanceof InventoryHolder) {
            blockBreaker$BlockBreakerConfiguration.a((block, itemStack) -> {
                Inventory inventory = ((InventoryHolder)nPC.jw()).getInventory();
                Location location = nPC.jw().getLocation();
                Collection collection = block.getDrops(itemStack);
                block.setType(Material.AIR);
                for (ItemStack itemStack2 : collection) {
                    for (ItemStack itemStack3 : inventory.addItem(new ItemStack[]{itemStack2}).values()) {
                        location.getWorld().dropItemNaturally(nPC.jw().getLocation(), itemStack3);
                    }
                }
            });
        }
        BlockBreaker blockBreaker = nPC.a(commandContext.kD().getBlock(), blockBreaker$BlockBreakerConfiguration);
        nPC.mW().a(StatusMapper.g(blockBreaker));
    }

    @Command(km={"npc"}, kv="chunkload (-t(emporary))", kn="", ks={"chunkload", "cload"}, kr=1, kq=1, ko="t", fO="nexusnpc.npc.chunkload")
    public void f(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        boolean bl2;
        boolean bl3 = bl2 = nPC.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, gw.KEEP_CHUNKS_LOADED.asBoolean()) == false;
        if (commandContext.a('t')) {
            nPC.mU().b(NPC$Metadata.KEEP_CHUNK_LOADED, (Object)bl2);
        } else {
            nPC.mU().c(NPC$Metadata.KEEP_CHUNK_LOADED, bl2);
        }
        Messaging.b(commandSender, bl2 ? aVD : aVE, nPC.jx());
    }

    @Command(km={"npc"}, kv="collidable --fluids [true|false]", kn="", ks={"collidable", "pushable"}, kr=1, kq=1, fO="nexusnpc.npc.collidable")
    public void d(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"fluids"}) Boolean bl2) {
        if (bl2 != null) {
            nPC.mU().c(NPC$Metadata.FLUID_PUSHABLE, bl2);
            Messaging.b(commandSender, bl2 != false ? aVF : aVG, nPC.jx());
            return;
        }
        nPC.mU().c(NPC$Metadata.COLLIDABLE, nPC.mU().a(NPC$Metadata.COLLIDABLE, !nPC.nt()) == false);
        Messaging.b(commandSender, (Boolean)nPC.mU().a(NPC$Metadata.COLLIDABLE) != false ? aVH : aVI, nPC.jx());
    }

    @Command(km={"npc"}, kv="command (add [command] | execute [player UUID] [hand] | remove [id|all] | permissions [permissions] (duration) | sequential | cycle | random | forgetplayer (uuid) | clearerror [type] (name|uuid) | errormsg [type] [msg] | persistsequence [true|false] | cost [cost] (id) | expcost [cost] (id) | itemcost (id)) (-s(hift)) (-l[eft]/-r[ight]) (-p[layer] -o[p]), --cooldown --gcooldown [seconds] --delay [ticks] --permissions [perms] --n [max # of uses] --gn [max # of global uses]", kn="", ks={"command", "cmd"}, kr=1, ko="sproln", fO="nexusnpc.npc.command")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"permissions", "permission"}) String string, @Flag(kL={"cost"}, kk="-1") Double d2, @Flag(kL={"expcost"}, kk="-1") Integer n2, @Flag(kL={"cooldown"}, kk="0") Duration duration, @Flag(kL={"gcooldown"}, kk="0") Duration duration2, @Flag(kL={"n"}, kk="-1") int n3, @Flag(kL={"gn"}, kk="-1") int n4, @Flag(kL={"delay"}, kk="0") Duration duration3, @Arg(value=1, ki={"add", "execute", "remove", "permissions", "persistsequence", "sequential", "cycle", "random", "forgetplayer", "hideerrors", "errormessage", "clearerror", "expcost", "itemcost", "cost"}) String string2) {
        CommandTrait commandTrait = nPC.l(CommandTrait.class);
        if (commandContext.ky() == 1) {
            commandTrait.describe(commandSender);
        } else {
            if (string2.equalsIgnoreCase(aVJ)) {
                im im2;
                if (commandContext.ky() == 2) {
                    throw new CommandUsageException();
                }
                if (commandContext.a('o') && !commandSender.hasPermission(aVK)) {
                    throw new NoPermissionsException();
                }
                String string3 = commandContext.E(2);
                im im3 = commandContext.a('l') && commandContext.a('r') ? im.BOTH : (im2 = commandContext.a('l') ? im.LEFT : im.RIGHT);
                if (commandContext.a('s') && im2 != im.BOTH) {
                    im2 = im2 == im.LEFT ? im.SHIFT_LEFT : im.SHIFT_RIGHT;
                }
                ArrayList<String> arrayList = new ArrayList<String>();
                if (string != null) {
                    arrayList.addAll(Arrays.asList(string.split(aVL)));
                }
                if (string3.startsWith(aVM)) {
                    throw new CommandException(aVN);
                }
                try {
                    int n5 = commandTrait.addCommand(new ip(string3, im2).j(arrayList).ak(commandContext.a('p') || commandContext.a('o')).aj(commandContext.a('o')).a(duration).r(d2).Z(n2).c(duration2).aC(n3).aB(n4).b(duration3).ai(commandContext.a('n')));
                    Messaging.b(commandSender, aVO, string3, n5);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new CommandException(aVP);
                }
            }
            if (string2.equalsIgnoreCase(aVQ)) {
                Object object;
                if (commandContext.ky() < 4) {
                    throw new CommandUsageException();
                }
                Player player = null;
                try {
                    object = UUID.fromString(commandContext.getString(2));
                    player = Bukkit.getPlayer((UUID)object);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    player = Bukkit.getPlayer((String)commandContext.getString(2));
                }
                if (player == null) {
                    throw new CommandException(aVR, commandContext.getString(2));
                }
                object = (im)lp.a((Enum[])im.values(), (String)commandContext.getString(3));
                if (object == null) {
                    throw new CommandException(aVS, lp.h((Object[])im.values()));
                }
                commandTrait.dispatch(player, (im)((Object)object));
            } else if (string2.equalsIgnoreCase(aVT)) {
                if (commandContext.ky() < 3) {
                    commandTrait.clearPlayerHistory(null);
                    Messaging.b(commandSender, aVU, nPC.jx());
                    return;
                }
                String string4 = commandContext.getString(2);
                Player player = Bukkit.getPlayerExact((String)string4);
                if (player == null) {
                    player = Bukkit.getOfflinePlayer((UUID)UUID.fromString(string4));
                }
                if (player == null || !player.hasPlayedBefore()) {
                    throw new CommandException(aVR, string4);
                }
                commandTrait.clearPlayerHistory(player.getUniqueId());
                Messaging.b(commandSender, aVV, player.getUniqueId());
            } else if (string2.equalsIgnoreCase(aVW)) {
                if (commandContext.ky() < 3) {
                    throw new CommandException(aVX, lp.h((Object[])ik.values()));
                }
                ik ik2 = (ik)lp.a((Enum[])ik.values(), (String)commandContext.getString(2));
                if (ik2 == null) {
                    throw new CommandException(aVX, lp.h((Object[])ik.values()));
                }
                if (commandContext.ky() < 4) {
                    commandTrait.clearHistory(ik2, null);
                    Messaging.b(commandSender, aVY, nPC.jx(), lp.a(ik2));
                    return;
                }
                String string5 = commandContext.getString(3);
                Player player = Bukkit.getPlayerExact((String)string5);
                if (player == null) {
                    player = Bukkit.getOfflinePlayer((UUID)UUID.fromString(string5));
                }
                if (player == null || !player.hasPlayedBefore()) {
                    throw new CommandException(aVR, string5);
                }
                commandTrait.clearHistory(ik2, player.getUniqueId());
                Messaging.b(commandSender, aVZ, lp.a(ik2), player.getUniqueId());
            } else if (string2.equalsIgnoreCase(aWa)) {
                commandTrait.setExecutionMode(commandTrait.getExecutionMode() == il.SEQUENTIAL ? il.LINEAR : il.SEQUENTIAL);
                Messaging.b(commandSender, commandTrait.getExecutionMode() == il.SEQUENTIAL ? aWb : aWc, new Object[0]);
            } else if (string2.equalsIgnoreCase(aWd)) {
                commandTrait.setExecutionMode(commandTrait.getExecutionMode() == il.CYCLE ? il.LINEAR : il.CYCLE);
                Messaging.b(commandSender, commandTrait.getExecutionMode() == il.CYCLE ? aWe : aWf, new Object[0]);
            } else if (string2.equalsIgnoreCase(aWg)) {
                if (commandContext.ky() == 2) {
                    commandTrait.setRememberLastUsed(!commandTrait.rememberLastUsed());
                } else {
                    commandTrait.setRememberLastUsed(Boolean.parseBoolean(commandContext.getString(3)));
                }
                Messaging.b(commandSender, commandTrait.rememberLastUsed() ? aWh : aWi, new Object[0]);
            } else if (string2.equalsIgnoreCase(aWj)) {
                if (commandContext.ky() == 2) {
                    throw new CommandUsageException();
                }
                if (commandContext.getString(2).equalsIgnoreCase(aWk)) {
                    commandTrait.clear();
                    Messaging.b(commandSender, aWl, nPC.jx());
                } else {
                    int n6 = commandContext.z(2, -1);
                    if (!commandTrait.hasCommandId(n6)) {
                        throw new CommandException(aWm, n6);
                    }
                    commandTrait.removeCommandById(n6);
                    Messaging.b(commandSender, aWn, n6);
                }
            } else if (string2.equalsIgnoreCase(aWo) || string2.equalsIgnoreCase(aWp)) {
                if (!commandSender.hasPermission(aVK)) {
                    throw new NoPermissionsException();
                }
                if (commandContext.ky() == 2) {
                    throw new CommandUsageException();
                }
                List<String> list = Arrays.asList(commandContext.getString(2).split(aVL));
                int n7 = -1;
                if (commandContext.ky() == 4) {
                    n7 = SpigotUtil.d1(commandContext.getString(3));
                }
                commandTrait.setTemporaryPermissions(list, n7);
                Messaging.b(commandSender, aWq, Joiner.on((char)' ').join(list), n7);
            } else if (string2.equalsIgnoreCase(aWr)) {
                if (commandContext.ky() == 2) {
                    throw new CommandException(aWs);
                }
                commandTrait.setCost(commandContext.getDouble(2));
                Messaging.b(commandSender, aWt, commandContext.getDouble(2));
            } else if (string2.equalsIgnoreCase(aWu)) {
                if (commandContext.ky() == 2) {
                    throw new CommandException(aWs);
                }
                commandTrait.setExperienceCost(commandContext.D(2));
                Messaging.b(commandSender, aWv, commandContext.D(2));
            } else if (string2.equalsIgnoreCase(aWw)) {
                commandTrait.setHideErrorMessages(!commandTrait.isHideErrorMessages());
                Messaging.b(commandSender, commandTrait.isHideErrorMessages() ? aWx : aWy, new Object[0]);
            } else if (string2.equalsIgnoreCase(aWz)) {
                commandTrait.setExecutionMode(commandTrait.getExecutionMode() == il.RANDOM ? il.LINEAR : il.RANDOM);
                Messaging.b(commandSender, commandTrait.getExecutionMode() == il.RANDOM ? aWA : aWB, new Object[0]);
            } else if (string2.equalsIgnoreCase(aWC)) {
                if (!(commandSender instanceof Player)) {
                    throw new CommandException(aWD);
                }
                if (commandContext.ky() == 2) {
                    InventoryMenu.c(new in(commandTrait)).c((HumanEntity)((Player)commandSender));
                } else {
                    InventoryMenu.c(new in(commandTrait, commandContext.D(2))).c((HumanEntity)((Player)commandSender));
                }
            } else if (string2.equalsIgnoreCase(aWE)) {
                ik ik3 = (ik)lp.a((Enum[])ik.values(), (String)commandContext.getString(2));
                if (ik3 == null) {
                    throw new CommandException(aVX, lp.h((Object[])ik.values()));
                }
                commandTrait.setCustomErrorMessage(ik3, commandContext.getString(3));
            } else {
                throw new CommandUsageException();
            }
        }
    }

    @Command(km={"npc"}, kv="configgui", kn="", ks={"configgui"}, kr=1, kq=1, fO="nexusnpc.npc.configgui")
    public void e(CommandContext commandContext, Player player, NPC nPC) {
        InventoryMenu.c(new gJ(nPC)).c((HumanEntity)player);
    }

    @Command(km={"npc"}, kv="controllable|control (-m(ount),-o(wner required)) (--controls [controls]) (--enabled [true|false])", kn="", ks={"controllable", "control"}, kr=1, kq=1, ko="mo")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"controls"}) iu iu2, @Flag(kL={"enabled"}) Boolean bl2) {
        if (nPC.nv() && !commandSender.hasPermission(aWF + nPC.jw().getType().name().toLowerCase(Locale.ROOT)) || !commandSender.hasPermission(aWG)) {
            throw new NoPermissionsException();
        }
        if (!nPC.o(Controllable.class) && bl2 == null) {
            nPC.l(Controllable.class).setEnabled(false);
        }
        Controllable controllable = nPC.l(Controllable.class);
        if (iu2 != null) {
            controllable.setControls(iu2);
            Messaging.b(commandSender, aWH, new Object[]{iu2});
            return;
        }
        if (bl2 != null) {
            controllable.setEnabled(bl2);
        } else {
            bl2 = controllable.toggle();
        }
        controllable.setOwnerRequired(commandContext.a('o'));
        String string = bl2 != false ? aWI : aWJ;
        Messaging.b(commandSender, string, nPC.jx());
        if (controllable.isEnabled() && commandContext.a('m') && commandSender instanceof Player) {
            controllable.mount((Player)commandSender);
        }
    }

    @Command(km={"npc"}, kv="copy (--name newname)", kn="", ks={"copy"}, kr=1, kq=1, fO="nexusnpc.npc.copy")
    public void e(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"name"}) String string) {
        Object object;
        NPC nPC2;
        if (string == null) {
            string = nPC.nc();
        }
        if (!(nPC2 = nPC.mS()).nc().equals(string)) {
            nPC2.s0(string);
        }
        if (nPC2.l(Spawned.class).shouldSpawn() && commandContext.kC() != null) {
            object = commandContext.kC();
            object.getChunk().load();
            nPC2.a((Location)object, PlayerTeleportEvent.TeleportCause.COMMAND);
            nPC2.l(CurrentLocation.class).setLocation((Location)object);
        }
        object = commandSender instanceof Player ? new PlayerCloneNPCEvent((Player)commandSender, nPC, nPC2) : new CommandSenderCloneNPCEvent(commandSender, nPC, nPC2);
        Bukkit.getPluginManager().callEvent((Event)object);
        if (((CommandSenderCreateNPCEvent)((Object)object)).isCancelled()) {
            ((NPCEvent)((Object)object)).getNPC().mV();
            String string2 = aWK;
            if (!((CommandSenderCreateNPCEvent)((Object)object)).kV().isEmpty()) {
                string2 = string2 + aWL + ((CommandSenderCreateNPCEvent)((Object)object)).kV();
            }
            throw new CommandException(string2);
        }
        Messaging.b(commandSender, aWM, nPC.jx());
        this.aUJ.d(commandSender, nPC2);
        this.aUI.a(commandSender, new gO(nPC2));
    }

    @Command(km={"npc"}, kv="create [name] ((-b(aby),u(nspawned),s(ilent),t(emporary),c(enter),p(acket)) --at [x,y,z,world] --type [type] --item (item) --trait ['trait1, trait2...'] --model [model name] --nameplate [true|false|hover] --temporaryduration [duration] --registry [registry name]", kn="", ko="bustpc", ks={"create"}, kr=2, fO="nexusnpc.npc.create")
    @Requirements
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"at"}) Location location, @Flag(kL={"type"}, kk="PLAYER") EntityType entityType, @Flag(kL={"trait"}) String string, @Flag(kL={"nameplate"}, ki={"true", "false", "hover"}) String string2, @Flag(kL={"temporaryduration"}) Duration duration, @Flag(kL={"item"}) String string3, @Flag(kL={"template"}, kj=gG.class) String string4, @Flag(kL={"registry"}) String string5) {
        Object object;
        String string6;
        Iterator iterator;
        StringBuilder stringBuilder;
        Object object2;
        Object object3;
        Object object4;
        String string7 = commandContext.E(1).trim();
        if (commandContext.bz(aWN)) {
            if (entityType == null) {
                throw new CommandException(Messaging.c(aWO, commandContext.bv(aWN)));
            }
            if (!hc.e(entityType)) {
                throw new CommandException(Messaging.c(aWP, commandContext.bv(aWN)));
            }
        }
        int n2 = SpigotUtil.d(entityType);
        if (Placeholders.a(Messaging.K(string7), commandSender, nPC).length() > n2) {
            Messaging.a(commandSender, aWQ, n2);
            string7 = string7.substring(0, n2);
        }
        if (string7.length() == 0) {
            throw new CommandException();
        }
        if (!(commandSender.hasPermission(aWR) || commandSender.hasPermission(aWS) || commandSender.hasPermission(aWT + entityType.name().toLowerCase(Locale.ROOT)))) {
            throw new NoPermissionsException();
        }
        if (!(location == null && string5 == null && string == null && string4 == null || commandSender.hasPermission(aWU))) {
            throw new NoPermissionsException();
        }
        NPCRegistry nPCRegistry = NexusCoreAPI.il();
        if (string5 != null && (nPCRegistry = NexusCoreAPI.bo(string5)) == null) {
            nPCRegistry = NexusCoreAPI.a(string5, new MemoryNPCDataStore());
            Messaging.a(commandSender, aWV + string5 + aWW);
        }
        if (commandContext.a('t') || duration != null) {
            nPCRegistry = this.aUM;
        }
        if (string3 != null) {
            object4 = SpigotUtil.b(null, string3);
            nPC = nPCRegistry.a(entityType, string7, (ItemStack)object4);
        } else {
            nPC = nPCRegistry.a(entityType, string7);
        }
        object4 = aWX + nPC.jx() + aWY + nPC.mY() + aWZ;
        if (commandContext.a('b')) {
            object4 = (String)object4 + aXa;
            nPC.l(Age.class).setAge(-24000);
        }
        if (commandContext.a('s')) {
            nPC.mU().c(NPC$Metadata.SILENT, true);
        }
        if (string2 != null) {
            nPC.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, string2.equalsIgnoreCase(aXb) ? string2.toLowerCase() : Boolean.valueOf(Boolean.parseBoolean(string2)));
        }
        if (!gw.SERVER_OWNS_NPCS.asBoolean()) {
            nPC.l(Owner.class).setOwner(commandSender);
        }
        if (duration != null) {
            object3 = nPC;
            NexusCoreAPI.in().a(() -> this.as((NPC)object3), SpigotUtil.toTicks(duration));
        }
        nPC.l(MobType.class).setType(entityType);
        if (commandContext.a('p')) {
            nPC.k(PacketNPC.class);
        }
        object3 = commandSender instanceof Player ? new PlayerCreateNPCEvent((Player)commandSender, nPC) : new CommandSenderCreateNPCEvent(commandSender, nPC);
        Bukkit.getPluginManager().callEvent((Event)object3);
        if (((CommandSenderCreateNPCEvent)((Object)object3)).isCancelled()) {
            nPC.mV();
            String string8 = aXc;
            if (!((CommandSenderCreateNPCEvent)((Object)object3)).kV().isEmpty()) {
                string8 = string8 + aXd + ((CommandSenderCreateNPCEvent)((Object)object3)).kV();
            }
            throw new CommandException(string8);
        }
        if (string != null) {
            object2 = Splitter.on((char)',').trimResults().split((CharSequence)string);
            stringBuilder = new StringBuilder();
            iterator = object2.iterator();
            while (iterator.hasNext()) {
                string6 = (String)iterator.next();
                object = NexusCoreAPI.iq().w0(string6);
                if (object == null) continue;
                nPC.a((Trait)object);
                stringBuilder.append(lo.ax(string6) + aVl);
            }
            if (stringBuilder.length() > 0) {
                stringBuilder.delete(stringBuilder.length() - 2, stringBuilder.length());
            }
            object4 = (String)object4 + aXe + stringBuilder.toString();
        }
        if (string4 != null) {
            object2 = Splitter.on((char)',').trimResults().split((CharSequence)string4);
            stringBuilder = new StringBuilder();
            iterator = object2.iterator();
            while (iterator.hasNext()) {
                string6 = (String)iterator.next();
                if (string6.contains(aXf)) {
                    object = this.aUL.a(SpigotUtil.U(string6));
                    if (object == null) continue;
                    ((Template)object).al(nPC);
                    stringBuilder.append(lo.ax(string6) + aVl);
                    continue;
                }
                object = this.aUL.t1(string6);
                if (object.size() != 1) continue;
                ((Template)object.iterator().next()).al(nPC);
                stringBuilder.append(lo.ax(string6) + aVl);
            }
            if (stringBuilder.length() > 0) {
                stringBuilder.delete(stringBuilder.length() - 2, stringBuilder.length());
            }
            object4 = (String)object4 + aXg + stringBuilder.toString();
        }
        this.aUJ.d(commandSender, nPC);
        this.aUI.a(commandSender, new gO(nPC));
        Messaging.a(commandSender, (String)object4 + '.');
        object2 = nPC;
        stringBuilder = location != null ? location : commandContext.kC();
        NexusCoreAPI.in().b((Location)stringBuilder, () -> gD.a(commandContext, (Location)stringBuilder, (NPC)object2));
    }

    @Command(km={"npc"}, kv="debug -p(aths) -n(avigation) -i(tem in hand)", kn="", ks={"debug"}, kr=1, kq=1, ko="pni", fO="nexusnpc.npc.debug")
    @Requirements(kP=true, kQ=true)
    public void g(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        if (commandContext.a('p')) {
            nPC.jn().iI().s(!nPC.jn().iI().iU());
            Messaging.a(commandSender, aXh + nPC.jn().iI().iU());
        } else if (commandContext.a('n')) {
            String string = aXi + (Object)((Object)nPC.jn().iI().je());
            string = string + aXj + nPC.jn().iI().iX() + aXk + nPC.jn().iI().jd() + aXl;
            string = string + aXm + nPC.jn().iI().iW() + aXn;
            string = string + aXo + nPC.jn().iI().jf() + aXp + nPC.jn().iI().jg() + aXq;
            string = string + aXr + nPC.jn().iI().jk() + aXq;
            Messaging.a(commandSender, string);
        } else if (commandContext.a('i')) {
            if (!(commandSender instanceof Player)) {
                throw new CommandException(aWD);
            }
            Messaging.a(commandSender, lc.getComponentMap(((Player)commandSender).getItemInHand()));
        }
    }

    @Command(km={"npc"}, kv="deselect", kn="", ks={"deselect", "desel"}, kr=1, kq=1, fO="nexusnpc.npc.deselect")
    @Requirements
    public void h(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        this.aUJ.k(commandSender);
        Messaging.b(commandSender, aXs, new Object[0]);
    }

    @Command(km={"npc"}, kv="despawn (id)", kn="", ks={"despawn"}, kr=1, kq=2, fO="nexusnpc.npc.despawn")
    @Requirements
    public void i(CommandContext commandContext, CommandSender commandSender, NPC nPC2) {
        gC gC2 = nPC -> {
            if (nPC == null) {
                throw new CommandException(bdQ, commandContext.getString(1));
            }
            nPC.l(Spawned.class).setSpawned(false);
            nPC.a(DespawnReason.REMOVAL);
            Messaging.b(commandSender, beb, nPC.jx());
        };
        if (nPC2 == null || commandContext.ky() == 2) {
            if (commandContext.ky() < 2) {
                throw new CommandException(aXt);
            }
            gB.a(gC2, NexusCoreAPI.il(), commandSender, commandContext, commandContext.getString(1));
        } else {
            gC2.run(nPC2);
        }
    }

    @Command(km={"npc"}, kv="disguise --type [type]", kn="", ks={"disguise"}, kr=1, kq=1, fO="nexusnpc.npc.disguise")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"type"}) EntityType entityType) {
        if (((gh)NexusCoreAPI.im()).pb() == null) {
            throw new CommandException(aXu);
        }
        DisguiseTrait disguiseTrait = nPC.l(DisguiseTrait.class);
        if (entityType != null) {
            disguiseTrait.disguiseAsType(entityType);
            Messaging.b(commandSender, aXv, entityType);
        }
    }

    @Command(km={"npc"}, kv="drops", kn="", ks={"drops"}, kr=1, kq=1, fO="nexusnpc.npc.drops")
    public void f(CommandContext commandContext, Player player, NPC nPC) {
        DropsTrait dropsTrait = nPC.l(DropsTrait.class);
        dropsTrait.displayEditor(player);
    }

    @Command(km={"npc"}, kv="endercrystal -b(ottom)", kn="", ks={"endercrystal"}, kr=1, kq=1, ko="b", fO="nexusnpc.npc.endercrystal")
    public void j(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        if (!nPC.nq().name().equals(aXw) && !nPC.nq().name().equals(aXx)) {
            throw new CommandException();
        }
        if (commandContext.a('b')) {
            EnderCrystalTrait enderCrystalTrait = nPC.l(EnderCrystalTrait.class);
            boolean bl2 = !enderCrystalTrait.isShowBase();
            enderCrystalTrait.setShowBase(bl2);
            Messaging.b(commandSender, bl2 ? aXy : aXz, nPC.jx());
            return;
        }
        throw new CommandException();
    }

    @Command(km={"npc"}, kv="enderman -a(ngry)", kn="", ko="a", ks={"enderman"}, kr=1, kq=1, fO="nexusnpc.npc.enderman")
    @Requirements(kQ=true, kP=true, kM={EntityType.ENDERMAN})
    public void k(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        if (commandContext.a('a')) {
            boolean bl2 = nPC.l(EndermanTrait.class).toggleAngry();
            Messaging.b(commandSender, bl2 ? aXA : aXB, nPC.jx());
            return;
        }
        throw new CommandUsageException();
    }

    @Command(km={"npc"}, kv="entitypose [pose]", kn="", ks={"entitypose"}, kr=2, kq=2, fO="nexusnpc.npc.entitypose")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) iD iD2) {
        if (iD2 == null) {
            throw new CommandUsageException();
        }
        nPC.l(EntityPoseTrait.class).setPose(iD2);
        Messaging.b(commandSender, aXC, new Object[]{iD2});
    }

    @Command(km={"npc"}, kv="eval [expression]", kn="", ks={"eval"}, kr=2, kq=-1, fO="nexusnpc.npc.eval")
    @Requirements
    public void l(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        String string = NexusCoreAPI.ig().j0(commandContext.E(1));
        ExpressionScope expressionScope = nPC == null ? new ExpressionScope() : hM.av(nPC);
        Messaging.a(commandSender, NexusCoreAPI.ig().k1(string).a(expressionScope));
    }

    @Command(km={"npc"}, kv="fish [cast_out|reel_in] [location]", kn="", ks={"fish"}, kr=2, kq=3, fO="nexusnpc.npc.fish")
    @Requirements(kQ=true, kP=true, kS={EntityType.PLAYER})
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, ki={"cast_out", "reel_in"}) String string, @Arg(value=2) Location location) {
        if (string.equalsIgnoreCase(aXD)) {
            Player player = (Player)nPC.jw();
            if (player.getItemInHand().getType() != Material.FISHING_ROD) {
                throw new CommandException(aXE);
            }
            LivingEntity livingEntity = (LivingEntity)nPC.jw();
            lh.ARM_SWING.play((Player)nPC.jw());
            FishHook fishHook = (FishHook)livingEntity.launchProjectile(FishHook.class);
            fishHook.setVelocity(location.toVector().subtract(livingEntity.getLocation().toVector()).normalize());
            nPC.mU().a(aXF, fishHook.getUniqueId());
            return;
        }
        if (string.equalsIgnoreCase(aXG)) {
            if (!nPC.mU().has(aXF)) {
                return;
            }
            UUID uUID = (UUID)nPC.mU().l1(aXF);
            Entity entity = Bukkit.getEntity((UUID)uUID);
            if (entity != null) {
                if (nPC.jw() instanceof Player) {
                    lh.ARM_SWING.play((Player)nPC.jw());
                }
                entity.remove();
            }
            nPC.mU().n0(aXF);
            return;
        }
        throw new CommandUsageException();
    }

    @Command(km={"npc"}, kv="flyable (true|false)", kn="", ks={"flyable"}, kr=1, kq=2, fO="nexusnpc.npc.flyable")
    public void e(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Boolean bl2) {
        if (lp.g(nPC.l(MobType.class).getType())) {
            throw new RequirementMissingException(Messaging.c(aXH, lp.a(nPC.l(MobType.class).getType())));
        }
        boolean bl3 = bl2 != null ? bl2 : !nPC.ns();
        nPC.ab(bl3);
        bl3 = nPC.ns();
        Messaging.b(commandSender, bl3 ? aXI : aXJ, nPC.jx());
    }

    @Command(km={"npc"}, kv="follow (player name|NPC id) (-p[rotect]) (--margin [margin]) (--enable [boolean])", kn="", ko="p", ks={"follow"}, kr=1, kq=2, fO="nexusnpc.npc.follow")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"margin"}) Double d2, @Flag(kL={"enable"}) Boolean bl2) {
        OfflinePlayer offlinePlayer;
        boolean bl3 = commandContext.a('p');
        FollowTrait followTrait = nPC.l(FollowTrait.class);
        if (d2 != null) {
            followTrait.setFollowingMargin(d2);
            Messaging.b(commandSender, aXK, nPC.jx(), d2);
            return;
        }
        followTrait.setProtect(bl3);
        String string = commandSender.getName();
        if (commandContext.ky() > 1) {
            string = commandContext.getString(1);
        }
        if (!(offlinePlayer = Bukkit.getOfflinePlayer((String)string)).hasPlayedBefore() && !offlinePlayer.isOnline() && commandSender.hasPermission(aXL)) {
            gC gC2 = nPC2 -> {
                if (nPC2 == null) {
                    throw new CommandException(aXt);
                }
                if (!(commandSender instanceof ConsoleCommandSender) && !nPC2.l(Owner.class).isOwnedBy(commandSender)) {
                    throw new CommandException(bbX);
                }
                boolean bl3 = bl2 == null ? !followTrait.isEnabled() : bl2;
                followTrait.follow(bl3 ? nPC2.jw() : null);
                Messaging.b(commandSender, bl3 ? aXN : aXO, nPC.jx(), nPC2.jx());
            };
            gB.a(gC2, NexusCoreAPI.il(), commandSender, commandContext, commandContext.getString(1));
            return;
        }
        if (!offlinePlayer.getPlayer().equals((Object)commandSender) && !commandSender.hasPermission(aXL)) {
            throw new CommandException(aXM);
        }
        boolean bl4 = bl2 == null ? !followTrait.isEnabled() : bl2;
        followTrait.follow((Entity)(bl4 ? offlinePlayer.getPlayer() : null));
        Messaging.b(commandSender, bl4 ? aXN : aXO, nPC.jx(), offlinePlayer.getName());
    }

    @Command(km={"npc"}, kv="forcefield --width [width] --height [height] --strength [strength] --vertical-strength [vertical strength]", kn="", ks={"forcefield"}, kr=1, kq=1, fO="nexusnpc.npc.forcefield")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"width"}) Double d2, @Flag(kL={"height"}) Double d3, @Flag(kL={"strength"}) Double d4, @Flag(kL={"vertical-strength"}) Double d5) {
        ForcefieldTrait forcefieldTrait = nPC.l(ForcefieldTrait.class);
        String string = "";
        if (d2 != null) {
            forcefieldTrait.setWidth(d2);
            string = string + Messaging.c(aXP, d2);
        }
        if (d3 != null) {
            forcefieldTrait.setHeight(d3);
            string = string + Messaging.c(aXQ, d3);
        }
        if (d4 != null) {
            forcefieldTrait.setStrength(d4);
            string = string + Messaging.c(aXR, d4);
        }
        if (d5 != null) {
            forcefieldTrait.setVerticalStrength(d5);
            string = string + Messaging.c(aXS, d5);
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        } else {
            Messaging.b(commandSender, aXT, nPC.jx(), forcefieldTrait.getHeight(), forcefieldTrait.getWidth(), forcefieldTrait.getStrength());
        }
    }

    @Command(km={"npc"}, kv="gamemode [gamemode]", kn="", ks={"gamemode"}, kr=1, kq=2, fO="nexusnpc.npc.gamemode")
    @Requirements(kQ=true, kP=true, kS={EntityType.PLAYER})
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) GameMode gameMode) {
        Player player = (Player)nPC.jw();
        if (commandContext.ky() == 1) {
            Messaging.b(commandSender, aXU, nPC.jx(), lp.a(player.getGameMode()));
            return;
        }
        if (gameMode == null) {
            Messaging.a(commandSender, aXV, commandContext.getString(1));
            return;
        }
        nPC.l(GameModeTrait.class).setGameMode(gameMode);
        Messaging.b(commandSender, aXW, lp.a(gameMode));
    }

    @Command(km={"npc"}, kv="glowing --color [minecraft chat color]", kn="", ks={"glowing"}, kr=1, kq=1, fO="nexusnpc.npc.glowing")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"color"}) ChatColor chatColor) {
        if (chatColor != null) {
            if (chatColor.isFormat()) {
                throw new CommandException(aXX, chatColor.name());
            }
            nPC.l(ScoreboardTrait.class).setColor(chatColor);
            if (!nPC.mU().b(NPC$Metadata.GLOWING)) {
                nPC.mU().c(NPC$Metadata.GLOWING, true);
            }
            Messaging.b(commandSender, aXY, nPC.jx(), chatColor + lp.a(chatColor));
            return;
        }
        nPC.mU().c(NPC$Metadata.GLOWING, nPC.mU().a(NPC$Metadata.GLOWING, false) == false);
        boolean bl2 = (Boolean)nPC.mU().a(NPC$Metadata.GLOWING);
        Messaging.b(commandSender, bl2 ? aXZ : aYa, nPC.jx());
    }

    @Command(km={"npc"}, kv="gravity", kn="", ks={"gravity"}, kr=1, kq=1, fO="nexusnpc.npc.gravity")
    public void m(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        boolean bl2 = nPC.l(Gravity.class).toggle();
        String string = !bl2 ? aYb : aYc;
        Messaging.b(commandSender, string, nPC.jx());
    }

    @Command(km={"npc"}, kv="hitbox --scale [scale] --width/height [value] --offset [x,y,z]", kn="", ks={"hitbox"}, kr=1, kq=1, fO="nexusnpc.npc.hitbox")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"scale"}) Float f2, @Flag(kL={"width"}) Float f3, @Flag(kL={"height"}) Float f4, @Flag(kL={"offset"}) org.bukkit.util.Vector vector) {
        if (f2 != null) {
            nPC.l(BoundingBoxTrait.class).setScale(f2.floatValue());
        }
        if (f3 != null) {
            nPC.l(BoundingBoxTrait.class).setWidth(f3.floatValue());
        }
        if (f4 != null) {
            nPC.l(BoundingBoxTrait.class).setHeight(f4.floatValue());
        }
        if (vector != null) {
            nPC.l(BoundingBoxTrait.class).setOffset(vector);
        }
        EntityDim entityDim = nPC.l(BoundingBoxTrait.class).getAdjustedDimensions();
        Messaging.b(commandSender, aYd, aYe + entityDim.width + aYf + entityDim.height);
    }

    @Command(km={"npc"}, kv="hologram add [text] (--duration [duration]) | insert [line #] [text] | set [line #] [text] | remove [line #] | edit_npc [template | name | line #] | clear | lineheight [height] | viewrange [range] | margintop [line #] [margin] | marginbottom [line #] [margin] | bgcolor [line #] [color]", kn="", ks={"hologram"}, kr=1, kq=-1, fO="nexusnpc.npc.hologram")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, ki={"add", "insert", "set", "edit_npc", "remove", "clear", "lineheight", "viewrange", "bgcolor", "margintop", "marginbottom"}) String string, @Arg(value=2, kj=iO.class) String string2, @Flag(kL={"duration"}) Duration duration) {
        if (nPC.o(ClickRedirectTrait.class)) {
            nPC = nPC.l(ClickRedirectTrait.class).getRedirectToNPC();
            this.aUJ.d(commandSender, nPC);
        }
        HologramTrait hologramTrait = nPC.l(HologramTrait.class);
        if (commandContext.ky() == 1) {
            String string3 = Messaging.c(aYg, nPC.jx());
            List<String> list = hologramTrait.getLines();
            for (int i2 = 0; i2 < list.size(); ++i2) {
                String string4 = list.get(i2);
                string3 = string3 + aYh + i2 + aYi + string4;
            }
            Messaging.a(commandSender, string3);
            return;
        }
        if (string.equalsIgnoreCase(aYj)) {
            int n2;
            if (commandContext.ky() == 2) {
                throw new CommandException(aYk);
            }
            int n3 = commandContext.getString(2).equals(aYl) ? 0 : (n2 = commandContext.getString(2).equals(aYm) ? hologramTrait.getLines().size() - 1 : Math.max(0, commandContext.D(2)));
            if (n2 >= hologramTrait.getLines().size()) {
                throw new CommandException(aYk);
            }
            if (commandContext.ky() == 3) {
                throw new CommandException(aYn);
            }
            hologramTrait.setLine(n2, commandContext.E(3));
            Messaging.b(commandSender, aYo, n2, commandContext.E(3));
        } else if (string.equalsIgnoreCase(aYp)) {
            iI iI2 = null;
            if (commandContext.ky() <= 3) {
                throw new CommandException(aYk);
            }
            if (commandContext.getString(2).equals(aYq)) {
                iI2 = hologramTrait.getNameRenderer();
            } else if (commandContext.getString(2).equals(aYr)) {
                iI2 = hologramTrait.getTemplateRenderer();
            } else {
                int n4;
                int n5 = commandContext.getString(2).equals(aYl) ? 0 : (n4 = commandContext.getString(2).equals(aYm) ? hologramTrait.getLines().size() - 1 : Math.max(0, commandContext.D(2)));
                if (n4 >= hologramTrait.getLines().size()) {
                    throw new CommandException(aYk);
                }
                Iterator<iI> iterator = hologramTrait.getHologramRenderers().iterator();
                for (int i3 = 0; i3 <= n4; ++i3) {
                    iI2 = iterator.next();
                }
            }
            if (iI2 != null && iI2.qu() != null) {
                if (iI2.qu().l(MobType.class).getType() != EntityType.TEXT_DISPLAY) {
                    throw new CommandException();
                }
                iI2.qu().l(TextDisplayTrait.class).setBackgroundColor(SpigotUtil.V(commandContext.getString(3)));
                Messaging.b(commandSender, aYs, commandContext.getString(3));
            }
        } else if (string.equalsIgnoreCase(aYt)) {
            iI iI3 = null;
            if (commandContext.ky() == 2) {
                throw new CommandException(aYk);
            }
            if (commandContext.getString(2).equals(aYq)) {
                iI3 = hologramTrait.getNameRenderer();
            } else if (commandContext.getString(2).equals(aYr)) {
                iI3 = hologramTrait.getTemplateRenderer();
            } else {
                int n6;
                int n7 = commandContext.getString(2).equals(aYl) ? 0 : (n6 = commandContext.getString(2).equals(aYm) ? hologramTrait.getLines().size() - 1 : Math.max(0, commandContext.D(2)));
                if (n6 >= hologramTrait.getLines().size()) {
                    throw new CommandException(aYk);
                }
                Iterator<iI> iterator = hologramTrait.getHologramRenderers().iterator();
                for (int i4 = 0; i4 <= n6; ++i4) {
                    iI3 = iterator.next();
                }
            }
            if (iI3 != null && iI3.qu() != null) {
                this.aUJ.d(commandSender, iI3.qu());
                Messaging.b(commandSender, aYu, iI3.c(nPC, null));
            }
        } else if (string.equalsIgnoreCase(aYv)) {
            if (commandContext.ky() == 2) {
                throw new CommandUsageException();
            }
            hologramTrait.setViewRange(commandContext.D(2));
            Messaging.b(commandSender, aYw, nPC.jx(), commandContext.D(2));
        } else if (string.equalsIgnoreCase(aVJ)) {
            if (commandContext.ky() == 2) {
                throw new CommandException(aYn);
            }
            if (duration != null) {
                hologramTrait.addTemporaryLine(commandContext.E(2), SpigotUtil.toTicks(duration));
            } else {
                hologramTrait.addLine(commandContext.E(2));
            }
            Messaging.b(commandSender, aYx, commandContext.E(2));
        } else if (string.equalsIgnoreCase(aYy)) {
            int n8;
            if (commandContext.ky() == 2) {
                throw new CommandException(aYk);
            }
            if (commandContext.ky() == 3) {
                throw new CommandException(aYn);
            }
            int n9 = commandContext.getString(2).equals(aYl) ? 0 : (n8 = commandContext.getString(2).equals(aYm) ? hologramTrait.getLines().size() - 1 : Math.max(0, commandContext.D(2)));
            if (n8 > hologramTrait.getLines().size()) {
                throw new CommandException(aYk);
            }
            hologramTrait.insertLine(n8, commandContext.E(3));
            Messaging.b(commandSender, aYx, commandContext.E(3));
        } else if (string.equalsIgnoreCase(aWj)) {
            int n10;
            if (commandContext.ky() == 2) {
                throw new CommandException(aYk);
            }
            int n11 = commandContext.getString(2).equals(aYl) ? 0 : (n10 = commandContext.getString(2).equals(aYm) ? hologramTrait.getLines().size() - 1 : Math.max(0, commandContext.D(2)));
            if (n10 >= hologramTrait.getLines().size()) {
                throw new CommandException(aYk);
            }
            hologramTrait.removeLine(n10);
            Messaging.b(commandSender, aYz, n10);
        } else if (string.equalsIgnoreCase(aYA)) {
            hologramTrait.clear();
            Messaging.b(commandSender, aYB, new Object[0]);
        } else if (string.equalsIgnoreCase(aYC)) {
            if (commandContext.ky() == 2) {
                throw new CommandUsageException();
            }
            hologramTrait.setLineHeight(commandContext.getDouble(2));
            Messaging.b(commandSender, aYD, commandContext.getDouble(2));
        } else if (string.equalsIgnoreCase(aYE)) {
            int n12;
            if (commandContext.ky() == 2) {
                throw new CommandException(aYk);
            }
            int n13 = commandContext.getString(2).equals(aYl) ? 0 : (n12 = commandContext.getString(2).equals(aYm) ? hologramTrait.getLines().size() - 1 : Math.max(0, commandContext.D(2)));
            if (n12 >= hologramTrait.getLines().size()) {
                throw new CommandException(aYk);
            }
            if (commandContext.ky() == 3) {
                throw new CommandException(aYF);
            }
            hologramTrait.setMargin(n12, aYm, commandContext.getDouble(3));
            Messaging.b(commandSender, aYG, n12, aYm, commandContext.getDouble(3));
        } else if (string.equalsIgnoreCase(aYH)) {
            int n14;
            if (commandContext.ky() == 2) {
                throw new CommandException(aYk);
            }
            int n15 = commandContext.getString(2).equals(aYl) ? 0 : (n14 = commandContext.getString(2).equals(aYm) ? hologramTrait.getLines().size() - 1 : Math.max(0, commandContext.D(2)));
            if (n14 >= hologramTrait.getLines().size()) {
                throw new CommandException(aYk);
            }
            if (commandContext.ky() == 3) {
                throw new CommandException(aYF);
            }
            hologramTrait.setMargin(n14, aYl, commandContext.getDouble(3));
            Messaging.b(commandSender, aYG, n14, aYl, commandContext.getDouble(3));
        } else {
            throw new CommandUsageException();
        }
    }

    @Command(km={"npc"}, kv="home --location [loc] --delay [delay] --distance [distance] -h(ere) -p(athfind) -t(eleport)", kn="", ks={"home"}, kr=1, kq=1, ko="pth", fO="nexusnpc.npc.home")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"location"}) Location location, @Flag(kL={"delay"}) Duration duration, @Flag(kL={"distance"}) Double d2) {
        HomeTrait homeTrait = nPC.l(HomeTrait.class);
        String string = "";
        if (commandContext.a('h')) {
            if (!(commandSender instanceof Player)) {
                throw new RequirementMissingException(Messaging.c(aYI, new Object[0]));
            }
            homeTrait.setHomeLocation(((Player)commandSender).getLocation());
            string = string + Messaging.c(aYJ, lp.x(homeTrait.getHomeLocation()));
        }
        if (location != null) {
            homeTrait.setHomeLocation(location);
            string = string + aYK + Messaging.c(aYJ, lp.x(homeTrait.getHomeLocation()));
        }
        if (d2 != null) {
            homeTrait.setDistanceBlocks(d2);
            string = string + aYK + Messaging.c(aYL, homeTrait.getDistanceBlocks());
        }
        if (commandContext.a('p')) {
            homeTrait.setReturnStrategy(iR.PATHFIND);
            string = string + aYK + Messaging.c(aYM, nPC.jx());
        }
        if (commandContext.a('t')) {
            homeTrait.setReturnStrategy(iR.TELEPORT);
            string = string + aYK + Messaging.c(aYN, nPC.jx());
        }
        if (duration != null) {
            homeTrait.setDelayTicks(SpigotUtil.toTicks(duration));
            string = string + aYK + Messaging.c(aYO, SpigotUtil.toTicks(duration));
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string.trim());
        }
    }

    @Command(km={"npc"}, kv="horse|donkey|mule (--color color) (--type type) (--style style) (-cbt)", kn="", ks={"horse", "donkey", "mule"}, kr=1, kq=1, ko="cbt", fO="nexusnpc.npc.horse")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"color", "colour"}) Horse.Color color, @Flag(kL={"style"}) Horse.Style style) {
        EntityType entityType = nPC.nq();
        if (!lp.h(entityType)) {
            throw new CommandException(aXH, lp.a(entityType));
        }
        HorseModifiers horseModifiers = nPC.l(HorseModifiers.class);
        String string = "";
        if (commandContext.a('c')) {
            horseModifiers.setCarryingChest(true);
            string = string + Messaging.c(aYP, new Object[0]) + aYK;
        } else if (commandContext.a('b')) {
            horseModifiers.setCarryingChest(false);
            string = string + Messaging.c(aYQ, new Object[0]) + aYK;
        }
        if (commandContext.a('t')) {
            horseModifiers.setTamed(!horseModifiers.isTamed());
            string = string + Messaging.c(horseModifiers.isTamed() ? aYR : aYS, nPC.jx()) + aYK;
        }
        if (entityType == EntityType.HORSE && (commandContext.bz(aYT) || commandContext.bz(aYU))) {
            if (color == null) {
                String string2 = lp.h(Horse.Color.values());
                throw new CommandException(aYV, string2);
            }
            horseModifiers.setColor(color);
            string = string + Messaging.c(aYW, lp.a(color));
        }
        if (entityType == EntityType.HORSE && commandContext.bz(aYX)) {
            if (style == null) {
                String string3 = lp.h(Horse.Style.values());
                throw new CommandException(aYY, string3);
            }
            horseModifiers.setStyle(style);
            string = string + Messaging.c(aYZ, lp.a(style));
        }
        if (string.isEmpty()) {
            Messaging.b(commandSender, aZa, lp.a(horseModifiers.getColor()), lp.a(entityType), lp.a(horseModifiers.getStyle()));
        } else {
            Messaging.a(commandSender, string);
        }
    }

    @Command(km={"npc"}, kv="hurt [damage]", kn="", ks={"hurt"}, kr=2, kq=2, fO="nexusnpc.npc.hurt")
    public void n(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        if (!(nPC.jw() instanceof Damageable)) {
            Messaging.a(commandSender, aZb, lp.a(nPC.l(MobType.class).getType()));
            return;
        }
        if (nPC.nt()) {
            Messaging.a(commandSender, aZc, new Object[0]);
            return;
        }
        ((Damageable)nPC.jw()).damage((double)commandContext.D(1));
    }

    @Command(km={"npc"}, kv="id", kn="", ks={"id"}, kr=1, kq=1, fO="nexusnpc.npc.id")
    public void o(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        commandSender.sendMessage(Integer.toString(nPC.mY()));
    }

    @Command(km={"npc"}, kv="inventory (player name/uuid)", kn="", ks={"inventory"}, kr=1, kq=2, fO="nexusnpc.npc.inventory")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Player player) {
        if (player != null) {
            commandSender = player;
        }
        nPC.l(com.sheldera.nexusnpc.api.trait.trait.Inventory.class).openInventory((Player)commandSender);
    }

    private boolean b(File file, File file2) {
        Path path = Paths.get(file.toURI()).toAbsolutePath().normalize();
        Path path2 = Paths.get(file2.toURI()).toAbsolutePath().normalize();
        return path.startsWith(path2);
    }

    @Command(km={"npc"}, kv="item [item] (-h(and))", kn="", ks={"item"}, kr=1, kq=2, ko="h", fO="nexusnpc.npc.item")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) ItemStack itemStack) {
        ItemStack itemStack2;
        EntityType entityType = nPC.nq();
        if (!(entityType.name().equals(aZd) || entityType.name().contains(aZe) || entityType.name().contains(aZf) || entityType.name().contains(aZg) || entityType.name().contains(aZh) || entityType.name().equals(aZi) || entityType.name().equals(aZj) || entityType == EntityType.FALLING_BLOCK)) {
            throw new CommandException(aXH, lp.a(entityType));
        }
        ItemStack itemStack3 = itemStack2 = commandContext.a('h') ? ((Player)commandSender).getItemInHand() : itemStack;
        if (itemStack == null && !commandContext.a('h')) {
            throw new CommandException(aZk);
        }
        ItemStack itemStack4 = itemStack2;
        nPC.k(() -> itemStack4.clone());
        if (nPC.nv()) {
            nPC.a(DespawnReason.PENDING_RESPAWN);
            nPC.a(nPC.nr(), SpawnReason.RESPAWN);
        }
        Messaging.b(commandSender, aZl, nPC.jx(), lp.a(itemStack2.getType()));
    }

    @Command(km={"npc"}, kv="itemframe --visible [true|false] --fixed [true|false] --rotation [rotation] --item [item] --face [face]", kn="", ks={"itemframe"}, kr=1, kq=1, ko="", fO="nexusnpc.npc.itemframe")
    @Requirements(kP=true, kQ=true, kM={EntityType.ITEM_FRAME})
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"visible"}) Boolean bl2, @Flag(kL={"fixed"}) Boolean bl3, @Flag(kL={"rotation"}) Rotation rotation, @Flag(kL={"item"}) ItemStack itemStack, @Flag(kL={"face"}) BlockFace blockFace) {
        ItemFrameTrait itemFrameTrait = nPC.l(ItemFrameTrait.class);
        String string = "";
        if (bl2 != null) {
            itemFrameTrait.setVisible(bl2);
            string = string + aYK + Messaging.c(aZm, bl2);
        }
        if (bl3 != null) {
            itemFrameTrait.setFixed(bl3);
            string = string + aYK + Messaging.c(aZn, bl3);
        }
        if (itemStack != null) {
            itemFrameTrait.setItem(itemStack);
            string = string + aYK + Messaging.c(aZo, itemStack);
        }
        if (blockFace != null) {
            itemFrameTrait.setFacing(blockFace);
            string = string + aYK + Messaging.c(aZp, blockFace);
        }
        if (rotation != null) {
            itemFrameTrait.setRotation(rotation);
            string = string + aYK + Messaging.c(aZq, rotation);
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    @Command(km={"npc"}, kv="jump", kn="", ks={"jump"}, kr=1, kq=1, fO="nexusnpc.npc.jump")
    public void p(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        lc.setShouldJump(nPC.jw());
    }

    @Command(km={"npc"}, kv="knockback (--explicit true|false)", kn="", ks={"knockback"}, kr=1, kq=1, fO="nexusnpc.npc.knockback")
    public void f(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"explicit"}) Boolean bl2) {
        boolean bl3;
        boolean bl4 = bl3 = nPC.mU().a(NPC$Metadata.KNOCKBACK, true) == false;
        if (bl2 != null) {
            bl3 = bl2;
        }
        nPC.mU().b(NPC$Metadata.KNOCKBACK, (Object)bl3);
        Messaging.b(commandSender, bl3 ? aZr : aZs, nPC.jx());
    }

    @Command(km={"npc"}, kv="leashable", kn="", ks={"leashable"}, kr=1, kq=1, ko="t", fO="nexusnpc.npc.leashable")
    @Requirements(kQ=true, kP=true, kN={EntityType.PLAYER})
    public void q(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        boolean bl2;
        boolean bl3 = bl2 = nPC.mU().a(NPC$Metadata.LEASH_PROTECTED, true) == false;
        if (commandContext.a('t')) {
            nPC.mU().b(NPC$Metadata.LEASH_PROTECTED, (Object)bl2);
        } else {
            nPC.mU().c(NPC$Metadata.LEASH_PROTECTED, bl2);
        }
        String string = bl2 ? aZt : aZu;
        Messaging.b(commandSender, string, nPC.jx());
    }

    /*
     * WARNING - void declaration
     */
    @Command(km={"npc"}, kv="list (page) (-a[ll]) --owner [owner] --type [type] --registry [name] --tag [tag] --filter [filter expression]", kn="", ko="a", ks={"list"}, kr=1, kq=2, fO="nexusnpc.npc.list")
    @Requirements
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"owner"}) String string, @Flag(kL={"type"}) EntityType entityType, @Flag(kL={"page"}) Integer n2, @Flag(kL={"registry"}) String string2, @Flag(kL={"tag"}) String string3, @Flag(kL={"filter"}) String string4) {
        int n3;
        void var13_21;
        Object object;
        Object object2;
        NPCRegistry nPCRegistry;
        NPCRegistry nPCRegistry2 = nPCRegistry = string2 != null ? NexusCoreAPI.bo(string2) : NexusCoreAPI.il();
        if (nPCRegistry == null) {
            throw new CommandException();
        }
        ArrayList<NPC> arrayList = new ArrayList<NPC>();
        if (commandContext.a('a')) {
            for (NPC object3 : nPCRegistry.nB()) {
                arrayList.add(object3);
            }
        } else {
            if (string4 != null && commandSender.hasPermission(aVK)) {
                try {
                    object2 = NexusCoreAPI.ig().i1(string4);
                    for (NPC nPC2 : nPCRegistry.nB()) {
                        object = new ExpressionScope();
                        ((ExpressionScope)object).ag(nPC);
                        if (commandSender instanceof Player) {
                            ((ExpressionScope)object).o((Player)commandSender);
                        }
                        if (!object2.b((ExpressionScope)object)) continue;
                        arrayList.add(nPC2);
                    }
                }
                catch (ExpressionEngine$ExpressionCompileException expressionEngine$ExpressionCompileException) {
                    throw new CommandException(expressionEngine$ExpressionCompileException.getMessage());
                }
            }
            if (string3 != null) {
                for (NPC nPC3 : nPCRegistry.nB()) {
                    if (!nPC3.o(ScoreboardTrait.class) || !nPC3.l(ScoreboardTrait.class).getTags().contains(string3)) continue;
                    arrayList.add(nPC3);
                }
            } else if (string != null) {
                for (NPC nPC4 : nPCRegistry.nB()) {
                    if (arrayList.contains(nPC4) || !nPC4.l(Owner.class).isOwnedBy(string)) continue;
                    arrayList.add(nPC4);
                }
            } else if (commandSender instanceof Player) {
                for (NPC nPC5 : nPCRegistry.nB()) {
                    if (arrayList.contains(nPC5) || !nPC5.l(Owner.class).isOwnedBy(commandSender)) continue;
                    arrayList.add(nPC5);
                }
            }
        }
        if (commandContext.bz(aWN)) {
            if (entityType == null) {
                throw new CommandException(aZv, entityType);
            }
            object2 = arrayList.iterator();
            while (object2.hasNext()) {
                if (object2.next().l(MobType.class).getType() == entityType) continue;
                object2.remove();
            }
        }
        object2 = new Paginator().S(aZw).ae(commandSender instanceof ConsoleCommandSender).R('/' + commandContext.kB() + aZx);
        boolean bl2 = false;
        while (var13_21 < arrayList.size()) {
            String string5 = ((NPC)arrayList.get((int)var13_21)).iE().toString();
            object = lo.ax(((NPC)arrayList.get((int)var13_21)).mY()) + aYK + ((NPC)arrayList.get((int)var13_21)).jx() + aZy + string5 + aZz + string5 + aZA + string5 + aZB;
            ((Paginator)object2).addLine((String)object);
            ++var13_21;
        }
        int n4 = n3 = n2 == null ? commandContext.z(1, 1) : n2.intValue();
        if (!((Paginator)object2).sendPage(commandSender, n3)) {
            throw new CommandException(aVo, n3);
        }
    }

    @Command(km={"npc"}, kv="lookclose --range [range] --filter [filter] -r[ealistic looking] --randomlook [true|false] --perplayer [true|false] --randomswitchtargets [true|false] --randompitchrange [min,max] --randomyawrange [min,max] --disablewhennavigating [true|false] --targetnpcs [true|false]", kn="", ks={"lookclose", "look"}, kr=1, kq=1, ko="r", fO="nexusnpc.npc.lookclose")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"randomlook", "rlook"}) Boolean bl2, @Flag(kL={"range"}) Double d2, @Flag(kL={"filter"}) String string, @Flag(kL={"randomlookdelay"}) Duration duration, @Flag(kL={"randomyawrange"}) String string2, @Flag(kL={"randompitchrange"}) String string3, @Flag(kL={"randomswitchtargets"}) Boolean bl3, @Flag(kL={"headonly"}) Boolean bl4, @Flag(kL={"linkedbody"}) Boolean bl5, @Flag(kL={"disablewhennavigating"}) Boolean bl6, @Flag(kL={"perplayer"}) Boolean bl7, @Flag(kL={"targetnpcs"}) Boolean bl8) {
        float f2;
        float f3;
        String[] stringArray;
        boolean bl9 = true;
        LookClose lookClose = nPC.l(LookClose.class);
        if (bl2 != null) {
            lookClose.setRandomLook(bl2);
            Messaging.b(commandSender, bl2 != false ? aZC : aZD, nPC.jx());
            bl9 = false;
        }
        if (string != null) {
            lookClose.setFilter(string);
            Messaging.b(commandSender, aZE, string);
            bl9 = false;
        }
        if (bl7 != null) {
            if (((gh)NexusCoreAPI.im()).pb() == null) {
                throw new CommandException(aXu);
            }
            lookClose.setPerPlayer(bl7);
            Messaging.b(commandSender, bl7 != false ? aZF : aZG, nPC.jx());
            bl9 = false;
        }
        if (bl4 != null) {
            lookClose.setHeadOnly(bl4);
            Messaging.b(commandSender, bl4 != false ? aZH : aZI, nPC.jx());
            bl9 = false;
        }
        if (bl5 != null) {
            lookClose.setLinkedBody(bl5);
            Messaging.b(commandSender, bl5 != false ? aZJ : aZK, nPC.jx());
            bl9 = false;
        }
        if (bl3 != null) {
            lookClose.setRandomlySwitchTargets(bl3);
            Messaging.b(commandSender, bl3 != false ? aZL : aZM, nPC.jx());
            bl9 = false;
        }
        if (bl8 != null) {
            lookClose.setTargetNPCs(bl8);
            Messaging.b(commandSender, bl8 != false ? aZN : aZO, nPC.jx());
            bl9 = false;
        }
        if (bl6 != null) {
            lookClose.setDisableWhileNavigating(bl6);
            Messaging.b(commandSender, bl6 != false ? aZP : aZQ, nPC.jx());
            bl9 = false;
        }
        if (d2 != null) {
            lookClose.setRange(d2);
            Messaging.b(commandSender, aZR, nPC.jx(), d2);
            bl9 = false;
        }
        if (commandContext.a('r')) {
            lookClose.setRealisticLooking(!lookClose.useRealisticLooking());
            Messaging.b(commandSender, lookClose.useRealisticLooking() ? aZS : aZT, nPC.jx());
            bl9 = false;
        }
        if (duration != null) {
            lookClose.setRandomLookDelay(Math.max(1, SpigotUtil.toTicks(duration)));
            Messaging.b(commandSender, aZU, nPC.jx(), SpigotUtil.toTicks(duration));
            bl9 = false;
        }
        if (string3 != null) {
            try {
                stringArray = string3.split(aVL);
                f3 = Float.parseFloat(stringArray[0]);
                f2 = Float.parseFloat(stringArray[1]);
                if (f3 > f2) {
                    throw new IllegalArgumentException();
                }
                lookClose.setRandomLookPitchRange(f3, f2);
            }
            catch (Exception exception) {
                throw new CommandException(Messaging.c(aZV, string3));
            }
            Messaging.b(commandSender, aZW, nPC.jx(), string3);
            bl9 = false;
        }
        if (string2 != null) {
            try {
                stringArray = string2.split(aVL);
                f3 = Float.parseFloat(stringArray[0]);
                f2 = Float.parseFloat(stringArray[1]);
                if (f3 > f2) {
                    throw new IllegalArgumentException();
                }
                lookClose.setRandomLookYawRange(f3, f2);
            }
            catch (Exception exception) {
                throw new CommandException(Messaging.c(aZV, string2));
            }
            Messaging.b(commandSender, aZX, nPC.jx(), string2);
            bl9 = false;
        }
        if (bl9) {
            Messaging.b(commandSender, lookClose.toggle() ? aZY : aZZ, nPC.jx());
        }
    }

    @Command(km={"npc"}, kv="metadata set|get|remove [key] (value) (-t(emporary))", kn="", ks={"metadata"}, ko="t", kr=3, kq=4, fO="nexusnpc.npc.metadata")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, ki={"set", "get", "remove"}) String string, @Arg(value=2) NPC$Metadata nPC$Metadata) {
        String string2 = commandContext.getString(2);
        if (string.equals(aYj)) {
            if (commandContext.ky() != 4) {
                throw new CommandException();
            }
            Object object = commandContext.getString(3);
            if (object.equals(baa) || object.equals(bab)) {
                object = Boolean.parseBoolean(commandContext.getString(3));
            }
            try {
                object = Integer.parseInt(commandContext.getString(3));
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    object = Double.parseDouble(commandContext.getString(3));
                }
                catch (NumberFormatException numberFormatException2) {
                    // empty catch block
                }
            }
            if (commandContext.a('t')) {
                if (nPC$Metadata != null) {
                    nPC.mU().b(nPC$Metadata, object);
                } else {
                    nPC.mU().a(string2, object);
                }
            } else if (nPC$Metadata != null) {
                nPC.mU().c(nPC$Metadata, object);
            } else {
                nPC.mU().f(string2, object);
            }
            Messaging.b(commandSender, bac, nPC$Metadata != null ? nPC$Metadata : string2, commandContext.getString(3));
        } else if (string.equals(bad)) {
            Object object;
            if (commandContext.ky() != 3) {
                throw new CommandException();
            }
            Object object2 = object = nPC$Metadata != null ? nPC.mU().a(nPC$Metadata) : nPC.mU().l1(string2);
            if (object == null) {
                object = bae;
            }
            commandSender.sendMessage(object.toString());
        } else if (string.equals(aWj)) {
            if (commandContext.ky() != 3) {
                throw new CommandException();
            }
            if (nPC$Metadata != null) {
                nPC.mU().c(nPC$Metadata);
            } else {
                nPC.mU().n0(string2);
            }
            Messaging.b(commandSender, baf, nPC$Metadata != null ? nPC$Metadata : string2, nPC.jx());
        } else {
            throw new CommandUsageException();
        }
    }

    @Command(km={"npc"}, kv="minecart (--offset offset)", kn="", ks={"minecart"}, kr=1, kq=1, ko="", fO="nexusnpc.npc.minecart")
    public void f(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"item"}) String string) {
        if (!nPC.l(MobType.class).getType().name().contains(aZf)) {
            throw new CommandUsageException();
        }
        if (commandContext.bz(bag)) {
            nPC.mU().c(NPC$Metadata.MINECART_OFFSET, commandContext.bx(bag));
        }
        Messaging.b(commandSender, bah, nPC.jx(), nPC.mU().a(NPC$Metadata.MINECART_OFFSET, 0));
    }

    @Command(km={"npc"}, ks={"mirror"}, kv="mirror --name [true|false] --equipment [true|false]", kn="", kr=1, kq=1, fO="nexusnpc.npc.mirror")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"name"}) Boolean bl2, @Flag(kL={"equipment"}) Boolean bl3) {
        if (((gh)NexusCoreAPI.im()).pb() == null) {
            throw new CommandException(aXu);
        }
        MirrorTrait mirrorTrait = nPC.l(MirrorTrait.class);
        if (bl3 != null) {
            mirrorTrait.setMirrorEquipment(bl3);
        }
        if (bl2 != null) {
            mirrorTrait.setEnabled(true);
            mirrorTrait.setMirrorName(bl2);
            Messaging.b(commandSender, bl2 != false ? bai : baj, nPC.jx());
        } else {
            boolean bl4 = !mirrorTrait.isEnabled();
            mirrorTrait.setEnabled(bl4);
            Messaging.b(commandSender, bl4 ? bak : bal, nPC.jx());
        }
    }

    @Command(km={"npc"}, kv="mount (--onnpc <npc id|uuid>) (-d(ismount)) (-c(ancel))", kn="", ks={"mount"}, kr=1, kq=1, ko="cd", fO="nexusnpc.npc.mount")
    public void g(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"onnpc"}) String string) {
        boolean bl2;
        if (commandContext.a('d')) {
            if (commandSender instanceof Player) {
                ((Player)commandSender).leaveVehicle();
            }
            return;
        }
        if (string != null) {
            NPC nPC2;
            try {
                UUID uUID = UUID.fromString(string);
                nPC2 = NexusCoreAPI.il().h(uUID);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                nPC2 = NexusCoreAPI.il().N(commandContext.bx(bam));
            }
            if (nPC2 == null || !nPC2.nv()) {
                throw new CommandException(Messaging.c(ban, string));
            }
            if (nPC2.equals(nPC)) {
                throw new CommandException(bao);
            }
            nPC.l(MountTrait.class).setMountedOn(nPC2.iE());
            return;
        }
        if (commandContext.a('c')) {
            nPC.l(MountTrait.class).unmount();
            return;
        }
        boolean bl3 = bl2 = nPC.o(Controllable.class) && nPC.l(Controllable.class).isEnabled();
        if (!bl2) {
            Messaging.b(commandSender, bap, nPC.jx());
            return;
        }
        if (!(commandSender instanceof Player)) {
            throw new CommandException(aWD);
        }
        Player player = (Player)commandSender;
        boolean bl4 = nPC.l(Controllable.class).mount(player);
        if (!bl4) {
            Messaging.b((CommandSender)player, baq, nPC.jx());
        }
    }

    @Command(km={"npc"}, kv="moveto x:y:z:world | x y z world", kn="", ks={"moveto"}, kr=1, kw={"x", "y", "z", "yaw", "pitch", "world"}, fO="nexusnpc.npc.moveto")
    public void r(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        Location location;
        if (!nPC.nv()) {
            nPC.a(nPC.l(CurrentLocation.class).getLocation(), SpawnReason.COMMAND);
            if (!nPC.nv()) {
                throw new CommandException(bas);
            }
        }
        Location location2 = nPC.jw().getLocation();
        if (commandContext.ky() > 1) {
            World world;
            String[] stringArray = (String[])Iterables.toArray((Iterable)Splitter.on((char)':').split((CharSequence)commandContext.a(1, ':')), String.class);
            if (stringArray.length != 4 && stringArray.length != 3) {
                throw new CommandException(bat);
            }
            double d2 = Double.parseDouble(stringArray[0]);
            double d3 = Double.parseDouble(stringArray[1]);
            double d4 = Double.parseDouble(stringArray[2]);
            World world2 = world = stringArray.length == 4 ? Bukkit.getWorld((String)stringArray[3]) : location2.getWorld();
            if (world == null) {
                throw new CommandException(bau);
            }
            location = new Location(world, d2, d3, d4, location2.getYaw(), location2.getPitch());
        } else {
            location = location2.clone();
            if (commandContext.bz(bav)) {
                location.setX(commandContext.bw(bav));
            }
            if (commandContext.bz(baw)) {
                location.setY(commandContext.bw(baw));
            }
            if (commandContext.bz(bax)) {
                location.setZ(commandContext.bw(bax));
            }
            if (commandContext.bz(bay)) {
                location.setYaw((float)commandContext.bw(bay));
            }
            if (commandContext.bz(baz)) {
                location.setPitch((float)commandContext.bw(baz));
            }
            if (commandContext.bz(baA)) {
                World world = Bukkit.getWorld((String)commandContext.bv(baA));
                if (world == null) {
                    throw new CommandException(bau);
                }
                location.setWorld(world);
            }
        }
        nPC.a(location, PlayerTeleportEvent.TeleportCause.COMMAND);
        lc.look(nPC.jw(), location.getYaw(), location.getPitch());
        Messaging.b(commandSender, baB, nPC.jx(), lp.x(location));
    }

    @Command(km={"npc"}, ks={"name", "hidename"}, kv="name (-h(over))", kn="", kr=1, kq=1, ko="h", fO="nexusnpc.npc.name")
    public void s(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        String string = ((Object)nPC.mU().a(NPC$Metadata.NAMEPLATE_VISIBLE, true)).toString();
        string = commandContext.a('h') ? aXb : (string.equals(aXb) ? bab : "" + !Boolean.parseBoolean(string));
        nPC.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, string);
        nPC.b(NPC$NPCUpdate.PACKET);
        Messaging.b(commandSender, baC, string);
    }

    @Command(km={"npc"}, kn="", kq=0, fO="nexusnpc.npc.info")
    public void t(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        Messaging.a(commandSender, lo.ak(nPC.jx()));
        Messaging.a(commandSender, baD + nPC.mY());
        EntityType entityType = nPC.l(MobType.class).getType();
        Messaging.a(commandSender, baE + nPC.iE());
        Messaging.a(commandSender, baF + entityType);
        if (nPC.nv()) {
            Location location = nPC.jw().getLocation();
            String object = baG;
            Messaging.a(commandSender, String.format(object, location.getBlockX(), location.getBlockY(), location.getBlockZ(), Float.valueOf(lc.getYaw(nPC.jw())), Float.valueOf(location.getPitch()), Float.valueOf(lc.getHeadYaw(nPC.jw())), location.getWorld().getName()));
        }
        Messaging.a(commandSender, baH);
        for (Trait trait : nPC.nd()) {
            String string = baI + trait.getName();
            Messaging.a(commandSender, string);
        }
    }

    @Command(km={"npc"}, kv="ocelot (--type type) (-s(itting), -n(ot sitting))", kn="", ks={"ocelot"}, kr=1, kq=1, ku=true, ko="sn", fO="nexusnpc.npc.ocelot")
    @Requirements(kQ=true, kP=true, kM={EntityType.OCELOT})
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"type"}) Ocelot.Type type) {
        OcelotModifiers ocelotModifiers = nPC.l(OcelotModifiers.class);
        if (commandContext.a('s')) {
            ocelotModifiers.setSitting(true);
        } else if (commandContext.a('n')) {
            ocelotModifiers.setSitting(false);
        }
        if (commandContext.bz(aWN)) {
            if (type == null) {
                String string = lp.h(Ocelot.Type.values());
                throw new CommandException(baJ, string);
            }
            ocelotModifiers.setType(type);
            if (!ocelotModifiers.supportsOcelotType()) {
                Messaging.a(commandSender, baK, new Object[0]);
            }
        }
    }

    @Command(km={"npc"}, kv="owner [uuid|SERVER]", kn="", ks={"owner"}, kr=1, kq=2, fO="nexusnpc.npc.owner")
    public void u(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        OfflinePlayer offlinePlayer;
        Owner owner = nPC.l(Owner.class);
        if (commandContext.ky() == 1) {
            Messaging.b(commandSender, baL, nPC.jx(), owner.getOwner());
            return;
        }
        UUID uUID = commandContext.getString(1).equalsIgnoreCase(baM) ? null : ((offlinePlayer = Bukkit.getOfflinePlayer((String)commandContext.getString(1))).hasPlayedBefore() || offlinePlayer.isOnline() ? offlinePlayer.getUniqueId() : UUID.fromString(commandContext.getString(1)));
        if (owner.isOwnedBy(uUID)) {
            throw new CommandException(baN, uUID, nPC.jx());
        }
        owner.setOwner(uUID);
        boolean bl2 = uUID == null;
        Messaging.b(commandSender, bl2 ? baO : baP, nPC.jx(), uUID);
    }

    @Command(km={"npc"}, kv="packet --enabled [true|false]", kn="", ks={"packet"}, kr=1, kq=1, fO="nexusnpc.npc.packet")
    public void g(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"enabled"}) Boolean bl2) {
        if (bl2 == null) {
            bl2 = !nPC.o(PacketNPC.class);
        }
        if (bl2.booleanValue()) {
            nPC.l(PacketNPC.class);
            Messaging.b(commandSender, baQ, nPC.jx());
        } else {
            nPC.p(PacketNPC.class);
            Messaging.b(commandSender, baR, nPC.jx());
        }
    }

    @Command(km={"npc"}, kv="painting (--art art)", kn="", ks={"painting"}, kr=1, kq=1, fO="nexusnpc.npc.painting")
    @Requirements(kQ=true, kP=true, kS={EntityType.PAINTING})
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"art"}) Art art) {
        PaintingTrait paintingTrait = nPC.l(PaintingTrait.class);
        if (art != null) {
            paintingTrait.setArt(art);
            Messaging.b(commandSender, baS, nPC.jx(), art);
            return;
        }
        throw new CommandUsageException();
    }

    @Command(km={"npc"}, kv="passive (--set [true|false])", kn="", ks={"passive"}, kr=1, kq=1, fO="nexusnpc.npc.passive")
    public void h(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"set"}) Boolean bl2) {
        boolean bl3 = bl2 != null ? bl2 : nPC.mU().a(NPC$Metadata.DAMAGE_OTHERS, true) == false;
        nPC.mU().c(NPC$Metadata.DAMAGE_OTHERS, bl3);
        Messaging.b(commandSender, bl3 ? baT : baU, nPC.jx());
    }

    @Command(km={"npc"}, kv="pathopt --avoid-teleporting [true|false] --avoid-water [true|false] --attack-delay-duration [duration] --destination-teleport-margin [margin] --open-doors [true|false] --path-range [range] --stationary-ticks [ticks] --attack-range [range] --distance-margin [margin] --path-distance-margin [margin] --pathfinder-type [NEXUS|MINECRAFT] --falling-distance [distance]", kn="", ks={"pathopt", "po", "patho"}, kr=1, kq=1, fO="nexusnpc.npc.pathfindingoptions")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"path-range"}) Float f2, @Flag(kL={"avoid-water"}) Boolean bl2, @Flag(kL={"avoid-teleporting"}) Boolean bl3, @Flag(kL={"open-doors"}) Boolean bl4, @Flag(kL={"stationary-ticks"}) Integer n2, @Flag(kL={"destination-teleport-margin"}) Double d2, @Flag(kL={"distance-margin"}) Double d3, @Flag(kL={"attack-delay-duration"}) Duration duration, @Flag(kL={"path-distance-margin"}) Double d4, @Flag(kL={"attack-range"}) Double d5, @Flag(kL={"falling-distance"}) Integer n3, @Flag(kL={"pathfinder-type"}) PathfinderType pathfinderType) {
        String string = "";
        if (bl3 != null) {
            nPC.mU().c(NPC$Metadata.DISABLE_DEFAULT_STUCK_ACTION, bl3);
            if (bl3.booleanValue()) {
                nPC.jn().iI().a((StuckAction)null);
                string = string + Messaging.c(baV, nPC.jx());
            } else {
                nPC.jn().iI().a(TeleportStuckAction.apo);
                string = string + Messaging.c(baW, nPC.jx());
            }
        }
        if (bl2 != null) {
            nPC.jn().iI().r(bl2);
            string = string + Messaging.c(bl2 != false ? baX : baY, nPC.jx());
        }
        if (duration != null) {
            nPC.jn().iI().x0(SpigotUtil.toTicks(duration));
            string = string + Messaging.c(baZ, nPC.jx(), SpigotUtil.toTicks(duration));
        }
        if (bl4 != null) {
            nPC.mU().c(NPC$Metadata.PATHFINDER_OPEN_DOORS, bl4);
            string = string + Messaging.c(bl4 != false ? bba : baX, nPC.jx());
        }
        if (n2 != null) {
            if (n2 < 0) {
                throw new CommandUsageException();
            }
            nPC.jn().iI().y0(n2);
            string = string + aYK + Messaging.c(bbb, nPC.jx(), n2);
        }
        if (d2 != null) {
            if (d2 < 0.0) {
                throw new CommandUsageException();
            }
            nPC.jn().iI().i(d2);
            string = string + aYK + Messaging.c(bbc, nPC.jx(), d2);
        }
        if (d3 != null) {
            if (d3 < 0.0) {
                throw new CommandUsageException();
            }
            nPC.jn().iI().j(d3);
            string = string + aYK + Messaging.c(bbd, nPC.jx(), d3);
        }
        if (f2 != null) {
            if (f2.floatValue() < 1.0f) {
                throw new CommandUsageException();
            }
            nPC.jn().iI().e(f2.floatValue());
            string = string + aYK + Messaging.c(bbe, f2);
        }
        if (d4 != null) {
            if (d4 < 0.0) {
                throw new CommandUsageException();
            }
            nPC.jn().iI().k(d4);
            string = string + aYK + Messaging.c(bbf, nPC.jx(), d4);
        }
        if (d5 != null) {
            if (d5 < 0.0) {
                throw new CommandUsageException();
            }
            nPC.jn().iI().h(d5);
            string = string + aYK + Messaging.c(bbg, nPC.jx(), d5);
        }
        if (pathfinderType != null) {
            nPC.jn().iI().a(pathfinderType);
            string = string + aYK + Messaging.c(bbh, new Object[]{nPC.jx(), pathfinderType});
        }
        if (n3 != null) {
            nPC.jn().iI().x1(n3);
            string = string + aYK + Messaging.c(bbi, nPC.jx(), n3);
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Command(km={"npc"}, kv="pathto me | here | cursor | [x] [y] [z] (--margin [distance margin]) (-s[traight line])", kn="", ks={"pathto"}, kr=2, kq=4, ko="s", fO="nexusnpc.npc.pathto")
    public void b(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, ki={"me", "here", "cursor"}) String string, @Flag(kL={"margin"}) Double d2) {
        Location location = nPC.nr();
        if (commandContext.ky() == 2) {
            if (string.equalsIgnoreCase(bbj) || string.equalsIgnoreCase(bbk)) {
                location = commandContext.kC();
            } else {
                if (!string.equalsIgnoreCase(bbl)) throw new CommandUsageException();
                location = ((Player)commandSender).getTargetBlockExact(32).getLocation();
            }
        } else {
            location.setX(commandContext.getDouble(1));
            location.setY(commandContext.getDouble(2));
            location.setZ(commandContext.getDouble(3));
        }
        if (commandContext.a('s')) {
            nPC.jn().d(location);
        } else {
            nPC.jn().setTarget(location);
        }
        if (d2 == null) return;
        nPC.jn().iK().j(d2);
    }

    @Command(km={"npc"}, kv="pausepathfinding --onrightclick [true|false] --when-player-within [range in blocks] --pauseduration [duration] --lockoutduration [duration]", kn="", ks={"pausepathfinding"}, kr=1, kq=1, fO="nexusnpc.npc.pausepathfinding")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"onrightclick"}) Boolean bl2, @Flag(kL={"when-player-within"}) Double d2, @Flag(kL={"pauseduration"}) Duration duration, @Flag(kL={"lockoutduration"}) Duration duration2) {
        PausePathfindingTrait pausePathfindingTrait = nPC.l(PausePathfindingTrait.class);
        if (d2 != null) {
            if (d2 <= 0.0 && d2 != -1.0) {
                throw new CommandException(bbm);
            }
            pausePathfindingTrait.setPlayerRange(d2);
            Messaging.b(commandSender, bbn, nPC.jx(), d2);
        }
        if (bl2 != null) {
            pausePathfindingTrait.setPauseOnRightClick(bl2);
            Messaging.b(commandSender, bl2 != false ? bbo : bbp, nPC.jx());
        }
        if (duration2 != null) {
            pausePathfindingTrait.setLockoutDuration(SpigotUtil.toTicks(duration2));
            Messaging.b(commandSender, bbq, nPC.jx(), duration2);
        }
        if (duration != null) {
            pausePathfindingTrait.setPauseDuration(SpigotUtil.toTicks(duration));
            Messaging.b(commandSender, bbr, nPC.jx(), duration);
        }
    }

    @Command(km={"npc"}, kv="pickupitems (--set [true|false])", kn="", ks={"pickupitems"}, kr=1, kq=1, fO="nexusnpc.npc.pickupitems")
    public void i(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"set"}) Boolean bl2) {
        boolean bl3 = bl2 == null ? !nPC.mU().a(NPC$Metadata.PICKUP_ITEMS, !nPC.nt()).booleanValue() : bl2;
        nPC.mU().c(NPC$Metadata.PICKUP_ITEMS, bl3);
        Messaging.b(commandSender, bl3 ? bbs : bbt, nPC.jx());
    }

    @Command(km={"npc"}, kv="panimate [animation]", kn="", ks={"panimate"}, kr=2, kq=2, fO="nexusnpc.npc.panimate")
    @Requirements(kQ=true, kP=true, kS={EntityType.PLAYER})
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) lh lh2) {
        if (lh2 == null) {
            Messaging.a(commandSender, bbu, lp.h((Object[])lh.values()));
            return;
        }
        lh2.play((Player)nPC.jw(), 64);
    }

    @Command(km={"npc"}, kv="playerfilter -a(llowlist) -e(mpty) -d(enylist) --add [uuid] --remove [uuid] --addpermission [permission] --removepermission [permission] --addgroup [group] --removegroup [group] -c(lear) --applywithin [blocks range]", kn="", ks={"playerfilter"}, kr=1, kq=1, ko="adce", fO="nexusnpc.npc.playerfilter")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"add"}) UUID uUID, @Flag(kL={"remove"}) UUID uUID2, @Flag(kL={"removegroup"}) String string, @Flag(kL={"addgroup"}) String string2, @Flag(kL={"addpermission"}) String string3, @Flag(kL={"removepermission"}) String string4, @Flag(kL={"applywithin"}) Double d2) {
        PlayerFilter playerFilter = nPC.l(PlayerFilter.class);
        if (uUID != null) {
            playerFilter.addPlayer(uUID);
            Messaging.b(commandSender, bbv, uUID, nPC.jx());
        }
        if (uUID2 != null) {
            playerFilter.removePlayer(uUID2);
            Messaging.b(commandSender, bbw, uUID2, nPC.jx());
        }
        if (string2 != null) {
            playerFilter.addGroup(string2);
            Messaging.b(commandSender, bbx, string2, nPC.jx());
        }
        if (string != null) {
            playerFilter.removeGroup(string);
            Messaging.b(commandSender, bby, string, nPC.jx());
        }
        if (string3 != null) {
            playerFilter.addPermission(string3);
            Messaging.b(commandSender, bbz, string3, nPC.jx());
        }
        if (string4 != null) {
            playerFilter.removePermission(string4);
            Messaging.b(commandSender, bbA, string4, nPC.jx());
        }
        if (d2 != null) {
            playerFilter.setApplyRange(d2);
            Messaging.b(commandSender, bbB, nPC.jx(), d2);
        }
        if (commandContext.a('e')) {
            playerFilter.setPlayers(Collections.emptySet());
            Messaging.b(commandSender, bbC, nPC.jx());
        }
        if (commandContext.a('a')) {
            playerFilter.setAllowlist();
            Messaging.b(commandSender, bbD, nPC.jx());
        }
        if (commandContext.a('d')) {
            playerFilter.setDenylist();
            Messaging.b(commandSender, bbE, nPC.jx());
        }
        if (commandContext.a('c')) {
            playerFilter.clear();
            Messaging.b(commandSender, bbF, nPC.jx());
        }
    }

    @Command(km={"npc"}, kv="playerlist (-a(dd),r(emove))", kn="", ks={"playerlist"}, kr=1, kq=1, ko="ar", fO="nexusnpc.npc.playerlist")
    @Requirements(kQ=true, kP=true, kS={EntityType.PLAYER})
    public void v(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        boolean bl2;
        boolean bl3 = bl2 = !nPC.nw();
        if (commandContext.a('a')) {
            bl2 = false;
        } else if (commandContext.a('r')) {
            bl2 = true;
        }
        nPC.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, bl2);
        if (nPC.nv()) {
            lc.addOrRemoveFromPlayerList(nPC.jw(), bl2);
        }
        Messaging.b(commandSender, bl2 ? bbG : bbH, nPC.jx());
    }

    @Command(km={"npc"}, kv="playsound [sound] (category) (volume) (pitch) (--to [player]) (--at x:y:z:world)", kn="", ks={"playsound"}, kr=2, kq=5, fO="nexusnpc.npc.playsound")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) String string, @Arg(value=2, kk="master") SoundCategory soundCategory, @Arg(value=3, kk="1") Float f2, @Arg(value=4, kk="1") Float f3, @Flag(kL={"to"}) String string2, @Flag(kL={"at"}) Location location) {
        if (string2 != null) {
            Player player;
            try {
                UUID uUID = UUID.fromString(string2);
                player = Bukkit.getPlayer((UUID)uUID);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                player = Bukkit.getPlayerExact((String)string2);
            }
            if (player != null) {
                player.playSound(location == null ? nPC.nr() : location, string, soundCategory, f2.floatValue(), f3.floatValue());
            }
            return;
        }
        Location location2 = location == null ? nPC.nr() : location;
        location2.getWorld().playSound(location2, string, soundCategory, f2.floatValue(), f3.floatValue());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Command(km={"npc"}, kv="pose (--save [name] (-d) | --mirror [name] (-d) | --assume [name] | --remove [name] | --default [name]) (--yaw yaw) (--pitch pitch) (-a)", kn="", ko="ad", ks={"pose"}, kr=1, kq=2, fO="nexusnpc.npc.pose")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"save"}) String string, @Flag(kL={"mirror"}) String string2, @Flag(kL={"assume"}) String string3, @Flag(kL={"remove"}) String string4, @Flag(kL={"default"}) String string5, @Flag(kL={"yaw"}) Float f2, @Flag(kL={"pitch"}) Float f3) {
        Poses poses = nPC.l(Poses.class);
        if (string != null) {
            if (string.isEmpty()) {
                throw new CommandException(bbI);
            }
            Location location = nPC.nr();
            if (f2 != null) {
                location.setYaw(f2.floatValue());
            }
            if (f3 != null) {
                location.setPitch(f3.floatValue());
            }
            if (!poses.addPose(string, location, commandContext.a('d'))) throw new CommandException(bbK, string);
            Messaging.b(commandSender, bbJ, new Object[0]);
        } else if (string2 != null) {
            if (string2.isEmpty()) {
                throw new CommandException(bbI);
            }
            if (commandContext.kC() == null) {
                throw new ServerCommandException();
            }
            if (!poses.addPose(string2, commandContext.kC(), commandContext.a('d'))) throw new CommandException(bbK, string2);
            Messaging.b(commandSender, bbJ, new Object[0]);
        } else if (string5 != null) {
            if (!poses.hasPose(string5)) {
                throw new CommandException(bbL, string5);
            }
            poses.setDefaultPose(string5);
            Messaging.b(commandSender, bbM, string5);
        } else if (string3 != null) {
            if (string3.isEmpty()) {
                throw new CommandException(bbI);
            }
            if (!poses.hasPose(string3)) {
                throw new CommandException(bbL, string3);
            }
            poses.assumePose(string3);
        } else if (string4 != null) {
            if (string4.isEmpty()) {
                throw new CommandException(bbI);
            }
            if (!poses.removePose(string4)) throw new CommandException(bbL, string4);
            Messaging.b(commandSender, bbN, new Object[0]);
        } else if (!commandContext.a('a')) {
            poses.describe(commandSender, commandContext.z(1, 1));
        }
        if (!commandContext.a('a')) return;
        if (commandContext.kC() == null) {
            throw new ServerCommandException();
        }
        poses.assumePose(commandContext.kC());
    }

    @Command(km={"npc"}, kv="powered (--set true|false)", kn="", ks={"powered"}, kr=1, kq=1, fO="nexusnpc.npc.powered")
    @Requirements(kQ=true, kP=true, kS={EntityType.CREEPER})
    public void j(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"set"}) Boolean bl2) {
        boolean bl3 = bl2 != null ? bl2 : !nPC.l(Powered.class).isPowered();
        nPC.l(Powered.class).setPowered(bl3);
        Messaging.b(commandSender, bl3 ? bbO : bbP, new Object[0]);
    }

    @Command(km={"npc"}, kv="rabbittype [type]", kn="", ks={"rabbittype", "rbtype"}, kr=2, fO="nexusnpc.npc.rabbittype")
    @Requirements(kQ=true, kP=true, kM={EntityType.RABBIT})
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Rabbit.Type type) {
        if (type == null) {
            throw new CommandException(bbQ, lp.h(Rabbit.Type.values()));
        }
        nPC.l(RabbitType.class).setType(type);
        Messaging.b(commandSender, bbR, nPC.jx(), type.name());
    }

    @Command(km={"npc"}, kv="remove|rem (all|id|name| --owner [owner] | --eid [entity uuid] | --world [world])", kn="", ks={"remove", "rem"}, kr=1, kq=2)
    @Requirements
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC2, @Flag(kL={"owner"}) String string, @Flag(kL={"eid"}) UUID uUID, @Flag(kL={"world"}) String string2, @Arg(value=1, ki={"all"}) String string3) {
        if (string != null) {
            UUID uUID2 = null;
            try {
                uUID2 = UUID.fromString(string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    uUID2 = Bukkit.getOfflinePlayer((String)string).getUniqueId();
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            for (NPC nPC3 : Lists.newArrayList((Iterable)NexusCoreAPI.il())) {
                if (!nPC3.l(Owner.class).isOwnedBy(commandSender) || (uUID2 == null || !nPC3.l(Owner.class).isOwnedBy(uUID2)) && !nPC3.l(Owner.class).isOwnedBy(string)) continue;
                this.aUI.a(commandSender, new gP(nPC3));
                nPC3.j(commandSender);
            }
            Messaging.b(commandSender, bbS, new Object[0]);
            return;
        }
        if (string2 != null) {
            for (NPC nPC4 : Lists.newArrayList((Iterable)NexusCoreAPI.il())) {
                Location location = nPC4.nr();
                if (location == null || !nPC4.l(Owner.class).isOwnedBy(commandSender) || location.getWorld() == null || !location.getWorld().getUID().toString().equals(string2) && !location.getWorld().getName().equalsIgnoreCase(string2)) continue;
                this.aUI.a(commandSender, new gP(nPC4));
                nPC4.j(commandSender);
            }
            Messaging.b(commandSender, bbS, new Object[0]);
            return;
        }
        if (uUID != null) {
            Entity entity = Bukkit.getServer().getEntity(uUID);
            if (entity != null && (nPC2 = NexusCoreAPI.il().e(entity)) != null && nPC2.l(Owner.class).isOwnedBy(commandSender)) {
                this.aUI.a(commandSender, new gP(nPC2));
                nPC2.j(commandSender);
                Messaging.b(commandSender, bbT, nPC2.jx(), nPC2.mY());
            } else {
                Messaging.a(commandSender, bbU, new Object[0]);
            }
            return;
        }
        if (commandContext.ky() == 2) {
            if (aWk.equalsIgnoreCase(string3)) {
                if (!commandSender.hasPermission(bbV) && !commandSender.hasPermission(aVK)) {
                    throw new NoPermissionsException();
                }
                for (NPC nPC5 : NexusCoreAPI.il()) {
                    this.aUI.a(commandSender, new gP(nPC5));
                }
                NexusCoreAPI.il().nz();
                Messaging.b(commandSender, bbW, new Object[0]);
            } else {
                gC gC2 = nPC -> {
                    if (nPC == null) {
                        throw new CommandException(aXt);
                    }
                    if (!(commandSender instanceof ConsoleCommandSender) && !nPC.l(Owner.class).isOwnedBy(commandSender)) {
                        throw new CommandException(bbX);
                    }
                    if (!commandSender.hasPermission(bbY) && !commandSender.hasPermission(aVK)) {
                        throw new NoPermissionsException();
                    }
                    this.aUI.a(commandSender, new gP(nPC));
                    nPC.j(commandSender);
                    Messaging.b(commandSender, bbT, nPC.jx(), nPC.mY());
                };
                gB.a(gC2, NexusCoreAPI.il(), commandSender, commandContext, commandContext.getString(1));
            }
            return;
        }
        if (nPC2 == null) {
            throw new CommandException(aXt);
        }
        if (!(commandSender instanceof ConsoleCommandSender) && !nPC2.l(Owner.class).isOwnedBy(commandSender)) {
            throw new CommandException(bbX);
        }
        if (!commandSender.hasPermission(bbY) && !commandSender.hasPermission(aVK)) {
            throw new NoPermissionsException();
        }
        this.aUI.a(commandSender, new gP(nPC2));
        nPC2.j(commandSender);
        Messaging.b(commandSender, bbT, nPC2.jx(), nPC2.mY());
    }

    @Command(km={"npc"}, kv="rename [name]", kn="", ks={"rename"}, kr=2, fO="nexusnpc.npc.rename")
    public void w(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        String string = nPC.jx();
        String string2 = commandContext.E(1);
        int n2 = SpigotUtil.d(nPC.l(MobType.class).getType());
        if (Placeholders.a(Messaging.K(string2), commandSender, nPC).length() > n2) {
            Messaging.a(commandSender, aWQ, n2);
            string2 = string2.substring(0, n2);
        }
        nPC.s0(string2);
        Messaging.b(commandSender, bbZ, string, string2);
    }

    @Command(km={"npc"}, kv="respawn [delay]", kn="", ks={"respawn"}, kr=1, kq=2, fO="nexusnpc.npc.respawn")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Duration duration) {
        if (duration != null) {
            nPC.mU().c(NPC$Metadata.RESPAWN_DELAY, SpigotUtil.toTicks(duration));
            Messaging.b(commandSender, bca, SpigotUtil.toTicks(duration));
        } else {
            Messaging.b(commandSender, bcb, nPC.mU().a(NPC$Metadata.RESPAWN_DELAY, -1));
        }
    }

    @Command(km={"npc"}, kv="rotate (--towards [x,y,z]) (--toentity [name|uuid|me]) (--body [yaw]) (--head [yaw]) (--pitch [pitch]) (-s(mooth))", kn="", ko="s", ks={"rotate"}, kr=1, kq=1, fO="nexusnpc.npc.rotate")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"body"}) Float f2, @Flag(kL={"head"}) Float f3, @Flag(kL={"pitch"}) Float f4, @Flag(kL={"towards"}) Location location, @Flag(kL={"toentity"}) String string) {
        if (commandContext.a('s')) {
            if (f4 == null) {
                f4 = Float.valueOf(nPC.nr().getPitch());
            }
            if (f2 == null) {
                f2 = f3 != null ? f3 : Float.valueOf(lc.getHeadYaw(nPC.jw()));
            }
            nPC.l(RotationTrait.class).getPhysicalSession().a(f2.floatValue(), f4.floatValue());
            return;
        }
        if (string != null) {
            if (string.equals(bbj)) {
                location = commandContext.kC();
            } else {
                try {
                    UUID uUID = UUID.fromString(string);
                    location = Bukkit.getPlayer((UUID)uUID).getLocation();
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    location = Bukkit.getPlayerExact((String)string).getLocation();
                }
            }
        }
        if (location != null) {
            nPC.l(RotationTrait.class).getPhysicalSession().n(location);
            return;
        }
        if (f2 != null) {
            lc.setBodyYaw(nPC.jw(), f2.floatValue());
            if (nPC.jw().getType() == EntityType.PLAYER) {
                lc.a(nPC.jw(), f2, Float.valueOf(nPC.jw().getLocation().getPitch()), null);
                lh.ARM_SWING.play((Player)nPC.jw());
            }
        }
        if (f4 != null) {
            lc.setPitch(nPC.jw(), f4.floatValue());
        }
        if (f3 != null) {
            lc.setHeadYaw(nPC.jw(), f3.floatValue());
        }
    }

    @Command(km={"npc"}, kv="rotationsettings [linear|immediate] (--link_body) (--head_only) (--lock_pitch) (--max_pitch_per_tick) (--max_yaw_per_tick) (--pitch_range) (--yaw_range)", kn="", ks={"rotationsettings"}, kr=2, kq=2, fO="nexusnpc.npc.rotationsettings")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, ki={"linear", "immediate"}) String string, @Flag(kL={"link_body"}) Boolean bl2, @Flag(kL={"lock_pitch"}) Boolean bl3, @Flag(kL={"head_only"}) Boolean bl4, @Flag(kL={"max_pitch_per_tick"}) Float f2, @Flag(kL={"max_yaw_per_tick"}) Float f3, @Flag(kL={"pitch_range"}, kl=Arg.FloatArrayFlagValidator.class) float[] fArray, @Flag(kL={"yaw_range"}, kl=Arg.FloatArrayFlagValidator.class) float[] fArray2) {
        if (!bcc.equalsIgnoreCase(string) && !bcd.equalsIgnoreCase(string)) {
            throw new CommandUsageException();
        }
        iX iX2 = nPC.l(RotationTrait.class).getGlobalParameters();
        iX2.am(bcd.equalsIgnoreCase(string));
        if (bl2 != null) {
            iX2.an(bl2);
        }
        if (bl4 != null) {
            iX2.al(bl4);
        }
        if (bl3 != null) {
            iX2.ao(bl3);
        }
        if (f2 != null) {
            iX2.k(f2.floatValue());
        }
        if (f3 != null) {
            iX2.l(f3.floatValue());
        }
        if (fArray != null) {
            iX2.a(fArray);
        }
        if (fArray2 != null) {
            iX2.b(fArray2);
        }
        Messaging.b(commandSender, bce, iX2.qF());
    }

    @Command(km={"npc"}, kv="scaledmaxhealth [health]", kn="", ks={"scaledmaxhealth"}, kr=1, kq=2, fO="nexusnpc.npc.scaledmaxhealth")
    public void b(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Double d2) {
        nPC.l(ScaledMaxHealthTrait.class).setMaxHealth(d2);
        Messaging.b(commandSender, bcf, d2);
    }

    @Command(km={"npc"}, kv="select|sel [id|name] (--range range) (--registry [name])", kn="", ks={"select", "sel"}, kr=1, kq=2, fO="nexusnpc.npc.select")
    @Requirements
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC3, @Flag(kL={"range"}, kk="15") double d2, @Flag(kL={"registry"}) String string) {
        NPCRegistry nPCRegistry;
        gC gC2 = nPC2 -> {
            if (nPC2 == null) {
                throw new CommandException(bbU);
            }
            if (nPC3 != null && nPC2.mY() == nPC3.mY()) {
                throw new CommandException(bea);
            }
            this.aUJ.d(commandSender, nPC2);
            if (!gw.SELECTION_MESSAGE.asString().isEmpty()) {
                Messaging.a(commandSender, (Object)gw.SELECTION_MESSAGE.asString(), nPC2);
            }
        };
        NPCRegistry nPCRegistry2 = nPCRegistry = string != null ? NexusCoreAPI.bo(string) : NexusCoreAPI.il();
        if (nPCRegistry == null) {
            throw new CommandException(bcg, commandContext.bv(bch));
        }
        if (commandContext.ky() <= 1) {
            Object object;
            Object object2;
            if (commandContext.kC() == null) {
                throw new ServerCommandException();
            }
            Location location = commandContext.kC();
            if (aUN && commandSender instanceof Player && (object2 = (object = ((Player)commandSender).getEyeLocation()).getWorld().rayTraceEntities((Location)object, object.getDirection(), d2, 0.1, entity -> !entity.equals((Object)commandSender))) != null && nPCRegistry.f(object2.getHitEntity())) {
                NPC nPC4 = nPCRegistry.e(object2.getHitEntity());
                if (nPC4.o(ClickRedirectTrait.class)) {
                    nPC4 = nPC4.n(ClickRedirectTrait.class).getRedirectToNPC();
                }
                gC2.run(nPC4);
                return;
            }
            object = location.getWorld().getNearbyEntities(location, d2, d2, d2).stream().map(nPCRegistry::e).filter(Objects::nonNull).collect(Collectors.toList());
            object.sort((nPC, nPC2) -> Double.compare(nPC.jw().getLocation().distanceSquared(location), nPC2.jw().getLocation().distanceSquared(location)));
            object2 = object.iterator();
            if (object2.hasNext()) {
                NPC nPC5 = (NPC)object2.next();
                if (nPC5.o(ClickRedirectTrait.class)) {
                    nPC5 = nPC5.n(ClickRedirectTrait.class).getRedirectToNPC();
                }
                gC2.run(nPC5);
            }
        } else {
            gB.a(gC2, nPCRegistry, commandSender, commandContext, commandContext.getString(1));
        }
    }

    @Command(km={"npc"}, kv="setequipment (-c(osmetic)) [slot] [item]", kn="", ko="c", ks={"setequipment"}, kr=2, kq=3, fO="nexusnpc.npc.setequipment")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Equipment$EquipmentSlot equipment$EquipmentSlot, @Arg(value=2) ItemStack itemStack) {
        if (equipment$EquipmentSlot == null) {
            throw new CommandUsageException();
        }
        if (commandContext.ky() == 3 && commandContext.getString(2).equalsIgnoreCase(bci)) {
            if (!(commandSender instanceof Player)) {
                throw new ServerCommandException();
            }
            itemStack = ((Player)commandSender).getItemInHand().clone();
        }
        if (commandContext.a('c')) {
            nPC.l(Equipment.class).setCosmetic(equipment$EquipmentSlot, itemStack);
            Messaging.b(commandSender, bcj, new Object[]{equipment$EquipmentSlot, itemStack});
        } else {
            nPC.l(Equipment.class).set(equipment$EquipmentSlot, itemStack);
            Messaging.b(commandSender, bck, new Object[]{equipment$EquipmentSlot, itemStack});
        }
    }

    @Command(km={"npc"}, kv="sheep (--color [color]) (--sheared [sheared])", kn="", ks={"sheep"}, kr=1, kq=1, fO="nexusnpc.npc.sheep")
    @Requirements(kQ=true, kP=true, kM={EntityType.SHEEP})
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"color"}) DyeColor dyeColor, @Flag(kL={"sheared"}) Boolean bl2) {
        SheepTrait sheepTrait = nPC.l(SheepTrait.class);
        boolean bl3 = false;
        if (bl2 != null) {
            sheepTrait.setSheared(bl2);
            bl3 = true;
        }
        if (commandContext.bz(aYT)) {
            if (dyeColor != null) {
                sheepTrait.setColor(dyeColor);
                Messaging.b(commandSender, bcl, lp.a(dyeColor));
            } else {
                Messaging.a(commandSender, bcm, lp.h(DyeColor.values()));
            }
            bl3 = true;
        }
        if (!bl3) {
            throw new CommandException();
        }
    }

    @Command(km={"npc"}, kv="shop (edit|show|delete|copyfrom) (name) (new_name)", kn="", ks={"shop"}, kr=1, kq=4, fO="nexusnpc.npc.shop")
    @Requirements(kQ=false, kP=true)
    public void h(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, ki={"edit", "show", "delete", "copyfrom"}) String string) {
        ja ja2;
        Player player;
        Player player2 = player = commandSender instanceof Player ? (Player)commandSender : null;
        if (commandContext.ky() == 1) {
            if (player == null) {
                throw new CommandException(aWD);
            }
            if (nPC != null) {
                nPC.l(ShopTrait.class).getDefaultShop().display(player);
            }
            return;
        }
        ja ja3 = ja2 = nPC != null ? nPC.l(ShopTrait.class).getDefaultShop() : null;
        if (commandContext.ky() >= 3 && (ja2 = this.aUK.getShop(commandContext.getString(2))) == null && string.equalsIgnoreCase(bcn)) {
            if (player == null) {
                throw new CommandException(aWD);
            }
            ja2 = this.aUK.bD(commandContext.getString(2));
            if (!ja2.c(nPC, (CommandSender)player)) {
                this.aUK.a(ja2);
                throw new NoPermissionsException();
            }
        }
        if (ja2 == null) {
            throw new CommandException(bco, commandContext.ky() >= 3 ? commandContext.getString(2) : "");
        }
        if (string.equalsIgnoreCase(bcp)) {
            if (!ja2.c(nPC, commandSender)) {
                throw new NoPermissionsException();
            }
            this.aUK.a(ja2);
            Messaging.b(commandSender, bcq, ja2.jx());
        } else if (string.equalsIgnoreCase(bcn)) {
            if (player == null) {
                throw new CommandException(aWD);
            }
            if (!ja2.c(nPC, (CommandSender)player)) {
                throw new NoPermissionsException();
            }
            ja2.a(nPC == null ? null : nPC.l(ShopTrait.class), player);
        } else if (string.equalsIgnoreCase(bcr)) {
            if (!ja2.c(nPC, commandSender) || !nPC.l(ShopTrait.class).getDefaultShop().c(nPC, commandSender)) {
                throw new NoPermissionsException();
            }
            String string2 = commandContext.ky() == 4 ? commandContext.getString(3) : UUID.randomUUID().toString();
            MemoryDataKey memoryDataKey = new MemoryDataKey().C(string2);
            PersistenceLoader.a(ja2, (DataKey)memoryDataKey);
            ja ja4 = PersistenceLoader.a(ja.class, (DataKey)memoryDataKey);
            nPC.l(ShopTrait.class).setDefaultShop(ja4);
        } else if (string.equalsIgnoreCase(bcs)) {
            if (commandContext.ky() == 4 && (player = Bukkit.getPlayer((String)commandContext.getString(3))) == null) {
                throw new CommandException(bct, commandContext.getString(3));
            }
            if (player == null) {
                throw new CommandException(aWD);
            }
            ja2.display(player);
        } else {
            throw new CommandUsageException();
        }
    }

    @Command(km={"npc"}, kv="shopitem [shop name/id|all] [reset_purchases] [item index|all] (--page [page])", kn="", ks={"shopitem"}, kr=4, kq=5, fO="nexusnpc.npc.shopitem")
    @Requirements(kQ=false, kP=true)
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) String string, @Arg(value=2, ki={"reset_purchases"}) String string2, @Arg(value=3) String string3, @Flag(kL={"page"}) Integer n2, @Flag(kL={"player"}) UUID uUID) {
        if (!aWk.equals(string) && this.aUK.getShop(string) == null) {
            throw new CommandException(bco, string);
        }
        if (n2 == null || n2 < 1) {
            n2 = 1;
        }
        n2 = n2 - 1;
        for (ja ja2 : string.equals(aWk) ? Iterables.concat(this.aUK.globalShops.values(), this.aUK.npcShops.values()) : ImmutableList.of((Object)this.aUK.getShop(string))) {
            if (!ja2.c(nPC, commandSender)) {
                throw new NoPermissionsException();
            }
            Stream<Object> stream = null;
            if (string3.equals(aWk)) {
                stream = ja2.qL().stream().flatMap(je2 -> je2.qW().stream());
            } else {
                je je3 = ja2.qL().get(n2);
                if (n2 < ja2.qL().size()) {
                    throw new CommandException(bcu, n2 + 1, ja2.qL().size());
                }
                jc jc3 = je3.aF(Integer.parseInt(string3) + 1);
                if (jc3 == null) {
                    throw new CommandException(bcv, string3);
                }
                stream = Stream.of(jc3);
            }
            if (bcw.equals(string2)) {
                stream.forEach(jc2 -> jc2.qT());
                continue;
            }
            if (bcx.equals(string2)) {
                stream.forEach(jc2 -> jc2.p(uUID));
                continue;
            }
            throw new CommandUsageException();
        }
    }

    @Command(km={"npc"}, kv="showshop (name)", kn="", ks={"showshop"}, kr=2, kq=2, fO="nexusnpc.npc.showshop")
    @Requirements(kQ=false, kP=true)
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) String string, @Flag(kL={"player"}) String string2) {
        ja ja2;
        Player player = null;
        if (string2 != null) {
            if (!commandSender.hasPermission(bcy)) {
                throw new NoPermissionsException();
            }
            player = Bukkit.getPlayer((String)string2);
        } else if (commandSender instanceof Player) {
            player = (Player)commandSender;
        }
        if (player == null) {
            throw new CommandException(bct);
        }
        if (string == null && nPC == null) {
            throw new CommandException(bco, "");
        }
        ja ja3 = ja2 = string == null && nPC != null ? nPC.l(ShopTrait.class).getDefaultShop() : this.aUK.getShop(string);
        if (ja2 == null) {
            throw new CommandException(bco, string);
        }
        ja2.display(player);
    }

    @Command(km={"npc"}, kv="sitting (--explicit [true|false]) (--at [at])", kn="", ks={"sitting"}, kr=1, kq=2, fO="nexusnpc.npc.sitting")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"explicit"}) Boolean bl2, @Flag(kL={"at"}) Location location) {
        boolean bl3;
        SitTrait sitTrait = nPC.l(SitTrait.class);
        boolean bl4 = bl2 != null ? bl2 : (bl3 = !sitTrait.isSitting());
        if (!bl3) {
            sitTrait.setSitting(null);
            Messaging.b(commandSender, bcz, nPC.jx());
            return;
        }
        if (location == null) {
            location = nPC.nr();
        }
        sitTrait.setSitting(location);
        Messaging.b(commandSender, bcA, nPC.jx(), lp.x(location));
    }

    @Command(km={"npc"}, kv="skin (-e(xport) -c(lear) -l(atest) -s(kull) -b(edrock) -u(rl)) [name] (or --url [url] --file [file] (-s(lim)) or -t [uuid/name] [data] [signature])", kn="", ks={"skin"}, kr=1, kq=4, ko="clusbet", fO="nexusnpc.npc.skin")
    public void b(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"url"}) String string, @Flag(kL={"file"}) String string2) {
        EntityType entityType = nPC.nq();
        if (entityType != EntityType.PLAYER && !entityType.name().equals(bcB)) {
            throw new RequirementMissingException(Messaging.c(aXH, lp.a(entityType)));
        }
        String string3 = nPC.jx();
        SkinTrait skinTrait = nPC.l(SkinTrait.class);
        if (commandContext.a('c')) {
            skinTrait.clearTexture();
            Messaging.b(commandSender, bcC, new Object[0]);
            return;
        }
        if (commandContext.a('u')) {
            if (skinTrait.getTexture() == null) {
                throw new CommandException(bcD);
            }
            try {
                JSONObject jSONObject = (JSONObject)new JSONParser().parse(new String(BaseEncoding.base64().decode((CharSequence)skinTrait.getTexture())));
                JSONObject jSONObject2 = (JSONObject)jSONObject.get((Object)bcE);
                JSONObject jSONObject3 = (JSONObject)jSONObject2.get((Object)bcF);
                URL uRL = URI.create(jSONObject3.get((Object)bcG).toString().replace(bcH, "")).toURL();
                Messaging.a(commandSender, uRL);
            }
            catch (Exception exception) {
                throw new CommandException(bcI + exception.getMessage());
            }
            return;
        }
        if (commandContext.a('e')) {
            File file;
            if (skinTrait.getTexture() == null) {
                throw new CommandException(bcD);
            }
            File file2 = new File(NexusCoreAPI.ie(), bcJ);
            File file3 = file = string2 == null ? new File(file2, nPC.iE().toString() + bcK) : new File(file2, string2);
            if (!this.b(file, file2) || !file.getName().endsWith(bcK)) {
                throw new CommandException(bcL, file.getName());
            }
            try {
                JSONObject jSONObject = (JSONObject)new JSONParser().parse(new String(BaseEncoding.base64().decode((CharSequence)skinTrait.getTexture())));
                JSONObject jSONObject4 = (JSONObject)jSONObject.get((Object)bcE);
                JSONObject jSONObject5 = (JSONObject)jSONObject4.get((Object)bcF);
                URL uRL = URI.create(jSONObject5.get((Object)bcG).toString().replace(bcH, "")).toURL();
                if (!uRL.getHost().equals(bcM)) {
                    throw new CommandException(bcN, bcO);
                }
                try (ReadableByteChannel readableByteChannel = Channels.newChannel(uRL.openStream());
                     FileOutputStream fileOutputStream = new FileOutputStream(file);){
                    fileOutputStream.getChannel().transferFrom(readableByteChannel, 0L, 10000L);
                }
                Messaging.b(commandSender, bcP, file.getName());
            }
            catch (Exception exception) {
                throw new CommandException(bcI + exception.getMessage());
            }
            return;
        }
        if (string != null || string2 != null) {
            Messaging.b(commandSender, bcQ, string == null ? string2 : string);
            NexusCoreAPI.in().j(() -> {
                try {
                    File file;
                    Object object;
                    JSONObject jSONObject = null;
                    if (string2 != null) {
                        object = new File(NexusCoreAPI.ie(), bcJ);
                        file = new File((File)object, Placeholders.a(string2, commandSender, nPC));
                        if (!file.exists() || !file.isFile() || file.isHidden() || !this.b(file, (File)object)) {
                            NexusCoreAPI.in().i(() -> Messaging.a(commandSender, bcL, string2));
                            return;
                        }
                        jSONObject = lb.a(Files.readAllBytes(file.toPath()), commandContext.a('s'));
                    } else {
                        jSONObject = lb.b(Placeholders.a(string, commandSender, nPC), commandContext.a('s'));
                    }
                    object = (String)jSONObject.get((Object)bdV);
                    file = (JSONObject)jSONObject.get((Object)bdW);
                    String string3 = (String)file.get(bdX);
                    String string4 = (String)file.get(bdY);
                    NexusCoreAPI.in().a(nPC.jw(), () -> gD.a(skinTrait, (String)object, string4, string3, commandSender, nPC, string, string2));
                }
                catch (Throwable throwable) {
                    if (Messaging.ow()) {
                        throwable.printStackTrace();
                    }
                    NexusCoreAPI.in().i(() -> Messaging.a(commandSender, bcN, string == null ? string2 : string));
                }
            });
            return;
        }
        if (commandContext.a('t')) {
            if (commandContext.ky() != 4) {
                throw new CommandException(bcD);
            }
            skinTrait.setSkinPersistent(commandContext.getString(1), commandContext.getString(3), commandContext.getString(2));
            Messaging.b(commandSender, bcR, nPC.jx(), commandContext.getString(1));
            return;
        }
        if (commandContext.a('s') && nPC.getCosmeticEntity() instanceof Player) {
            ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta skullMeta = (SkullMeta)itemStack.getItemMeta();
            lc.setProfile(skullMeta, lc.getProfile((Player)nPC.getCosmeticEntity()));
            itemStack.setItemMeta((ItemMeta)skullMeta);
            if (!(commandSender instanceof Player) || !((Player)commandSender).getInventory().addItem(new ItemStack[]{itemStack}).isEmpty()) {
                if (commandContext.kC() != null) {
                    commandContext.kC().getWorld().dropItem(commandContext.kC(), itemStack);
                } else {
                    throw new ServerCommandException();
                }
            }
            return;
        }
        if (commandContext.a('l')) {
            skinTrait.setShouldUpdateSkins(!skinTrait.shouldUpdateSkins());
            Messaging.b(commandSender, bcS, nPC.jx(), string3 != null ? string3 : skinTrait.getSkinName());
            if (commandContext.ky() != 2) {
                return;
            }
        }
        if (commandContext.ky() != 2) {
            Messaging.a(commandSender, skinTrait.getSkinName());
            return;
        }
        string3 = commandContext.getString(1);
        if (commandContext.a('b')) {
            string3 = lp.bL(string3);
        }
        Messaging.b(commandSender, bcR, nPC.jx(), string3);
        skinTrait.setSkinName(string3, true);
    }

    @Command(km={"npc"}, kv="skinlayers (--cape [true|false]) (--hat [true|false]) (--jacket [true|false]) (--sleeves [true|false]) (--pants [true|false])", kn="", ks={"skinlayers"}, kr=1, kq=5, fO="nexusnpc.npc.skinlayers")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"cape"}) Boolean bl2, @Flag(kL={"hat"}) Boolean bl3, @Flag(kL={"jacket"}) Boolean bl4, @Flag(kL={"sleeves"}) Boolean bl5, @Flag(kL={"pants"}) Boolean bl6) {
        EntityType entityType = nPC.l(MobType.class).getType();
        if (entityType != EntityType.PLAYER && !entityType.name().equals(bcB)) {
            throw new RequirementMissingException(Messaging.c(aXH, lp.a(entityType)));
        }
        SkinLayers skinLayers = nPC.l(SkinLayers.class);
        if (bl2 != null) {
            skinLayers.setVisible(jo.CAPE, bl2);
        }
        if (bl3 != null) {
            skinLayers.setVisible(jo.HAT, bl3);
        }
        if (bl4 != null) {
            skinLayers.setVisible(jo.JACKET, bl4);
        }
        if (bl5 != null) {
            skinLayers.setVisible(jo.LEFT_SLEEVE, bl5);
            skinLayers.setVisible(jo.RIGHT_SLEEVE, bl5);
        }
        if (bl6 != null) {
            skinLayers.setVisible(jo.LEFT_PANTS, bl6);
            skinLayers.setVisible(jo.RIGHT_PANTS, bl6);
        }
        Messaging.b(commandSender, bcT, nPC.jx(), skinLayers.isVisible(jo.CAPE), skinLayers.isVisible(jo.HAT), skinLayers.isVisible(jo.JACKET), skinLayers.isVisible(jo.LEFT_SLEEVE) || skinLayers.isVisible(jo.RIGHT_SLEEVE), skinLayers.isVisible(jo.LEFT_PANTS) || skinLayers.isVisible(jo.RIGHT_PANTS));
    }

    @Command(km={"npc"}, kv="slimesize [size]", kn="", ks={"slimesize"}, kr=1, kq=2, fO="nexusnpc.npc.slimesize")
    @Requirements(kQ=true, kP=true, kM={EntityType.MAGMA_CUBE, EntityType.SLIME})
    public void x(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        SlimeSize slimeSize = nPC.l(SlimeSize.class);
        if (commandContext.ky() <= 1) {
            slimeSize.describe(commandSender);
            return;
        }
        int n2 = Math.max(-2, commandContext.D(1));
        slimeSize.setSize(n2);
        Messaging.b(commandSender, bcU, nPC.jx(), n2);
    }

    @Command(km={"npc"}, kv="sound (--death [death sound|d]) (--ambient [ambient sound|d]) (--hurt [hurt sound|d]) (-n(one)/-s(ilent)) (-d(efault))", kn="", ks={"sound"}, ko="dns", kr=1, kq=1, fO="nexusnpc.npc.sound")
    @Requirements(kQ=true, kP=true, kO=true)
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"death"}) Sound sound, @Flag(kL={"ambient"}) Sound sound2, @Flag(kL={"hurt"}) Sound sound3) {
        String string = (String)nPC.mU().a(NPC$Metadata.AMBIENT_SOUND);
        String string2 = (String)nPC.mU().a(NPC$Metadata.DEATH_SOUND);
        String string3 = (String)nPC.mU().a(NPC$Metadata.HURT_SOUND);
        if (commandContext.kE().size() == 0 && commandContext.kA().size() == 0) {
            Messaging.b(commandSender, bcV, nPC.jx(), string, string3, string2);
            return;
        }
        if (commandContext.a('n')) {
            string3 = "";
            string2 = "";
            string = "";
            nPC.mU().c(NPC$Metadata.SILENT, true);
        }
        if (commandContext.a('s')) {
            nPC.mU().c(NPC$Metadata.SILENT, nPC.mU().a(NPC$Metadata.SILENT, false) == false);
            if (nPC.mU().a(NPC$Metadata.SILENT, false).booleanValue()) {
                string3 = "";
                string2 = "";
                string = "";
            } else {
                string3 = null;
                string2 = null;
                string = null;
            }
        }
        if (commandContext.a('d')) {
            string3 = null;
            string2 = null;
            string = null;
            nPC.mU().c(NPC$Metadata.SILENT, false);
        } else {
            if (sound != null) {
                string2 = lc.getSoundPath(sound);
            } else if (commandContext.bz(bcW)) {
                String string4 = string2 = commandContext.bv(bcW).equals(bcX) ? null : commandContext.bv(bcW);
            }
            if (sound2 != null) {
                string = lc.getSoundPath(sound2);
            } else if (commandContext.bz(bcY)) {
                String string5 = string = commandContext.bv(bcY).equals(bcX) ? null : commandContext.bv(bcY);
            }
            if (sound3 != null) {
                string3 = lc.getSoundPath(sound3);
            } else if (commandContext.bz(bcZ)) {
                String string6 = string3 = commandContext.bv(bcZ).equals(bcX) ? null : commandContext.bv(bcZ);
            }
        }
        if (string2 == null) {
            nPC.mU().c(NPC$Metadata.DEATH_SOUND);
        } else {
            nPC.mU().c(NPC$Metadata.DEATH_SOUND, string2);
        }
        if (string3 == null) {
            nPC.mU().c(NPC$Metadata.HURT_SOUND);
        } else {
            nPC.mU().c(NPC$Metadata.HURT_SOUND, string3);
        }
        if (string == null) {
            nPC.mU().c(NPC$Metadata.AMBIENT_SOUND);
        } else {
            nPC.mU().c(NPC$Metadata.AMBIENT_SOUND, string);
        }
        if (string != null && string.isEmpty()) {
            string = bda;
        }
        if (string3 != null && string3.isEmpty()) {
            string3 = bda;
        }
        if (string2 != null && string2.isEmpty()) {
            string2 = bda;
        }
        if (!Strings.isNullOrEmpty((String)string) && !string.equals(bda) || !Strings.isNullOrEmpty((String)string2) && !string2.equals(bda) || !Strings.isNullOrEmpty((String)string3) && !string3.equals(bda)) {
            nPC.mU().c(NPC$Metadata.SILENT, false);
        }
        Messaging.b(commandSender, bdb, nPC.jx(), string, string3, string2);
    }

    @Command(km={"npc"}, kv="spawn (id|name) -l(oad chunks)", kn="", ks={"spawn"}, kr=1, kq=2, ko="l", fO="nexusnpc.npc.spawn")
    @Requirements(kP=true)
    public void y(CommandContext commandContext, CommandSender commandSender, NPC nPC2) {
        gC gC2 = nPC -> {
            if (nPC == null) {
                if (commandContext.ky() > 1) {
                    throw new CommandException(bdQ, commandContext.getString(1));
                }
                throw new CommandException(aXt);
            }
            if (nPC.nv()) {
                throw new CommandException(bdR, nPC.jx());
            }
            Location location = nPC.l(CurrentLocation.class).getLocation();
            if (location == null || commandContext.bz(bdS)) {
                if (commandContext.kC() == null) {
                    throw new CommandException(bdT);
                }
                location = commandContext.kC();
            }
            if (commandContext.a('l') && !lp.w(location)) {
                location.getChunk().load();
            }
            if (nPC.a(location, SpawnReason.COMMAND)) {
                this.aUJ.d(commandSender, nPC);
                Messaging.b(commandSender, bdU, nPC.jx());
            }
        };
        if (commandContext.ky() > 1) {
            gB.a(gC2, NexusCoreAPI.il(), commandSender, commandContext, commandContext.getString(1));
        } else {
            gC2.run(nPC2);
        }
    }

    @Command(km={"npc"}, kv="speak [message] --bubble [duration] --target [npcid|player name] --range (range to look for entities to speak to in blocks)", kn="", ks={"speak"}, kr=2, fO="nexusnpc.npc.speak")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"bubble"}) Duration duration, @Flag(kL={"type"}) String string, @Flag(kL={"target"}) String string2, @Flag(kL={"range"}) Float f2) {
        Object object;
        String string3 = commandContext.E(1);
        SpeechContext speechContext = new SpeechContext(string3);
        Object object2 = null;
        if (string2 != null) {
            if (Ints.tryParse((String)string2) != null) {
                object = NexusCoreAPI.il().N(Integer.parseInt(commandContext.bv(bdc)));
                if (object != null) {
                    speechContext.b(object.jw());
                }
            } else {
                object = Bukkit.getPlayerExact((String)string2);
                if (object != null) {
                    speechContext.b((Entity)object);
                    object2 = object;
                }
            }
        }
        if (duration != null) {
            object = nPC.l(HologramTrait.class);
            ((HologramTrait)object).addTemporaryLine(Placeholders.a(string3, object2, nPC), SpigotUtil.toTicks(duration));
            return;
        }
        if (f2 != null) {
            nPC.jw().getNearbyEntities((double)f2.floatValue(), (double)f2.floatValue(), (double)f2.floatValue()).stream().filter(entity -> !NexusCoreAPI.il().f((Entity)entity)).forEach(speechContext::b);
        }
        if (nPC.nv()) {
            speechContext.c(nPC.jw());
            nPC.a(speechContext);
        }
    }

    @Command(km={"npc"}, kv="spectate (-r(eset))", kn="", ko="r", ks={"spectate"}, kr=2, kq=2, fO="nexusnpc.npc.spectate")
    public void g(CommandContext commandContext, Player player, NPC nPC) {
        lc.sendCameraPacket(player, commandContext.a('r') ? null : nPC.jw());
    }

    @Command(km={"npc"}, kv="speed [speed]", kn="", ks={"speed"}, kr=2, kq=2, fO="nexusnpc.npc.speed")
    public void z(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        float f2 = (float)Math.abs(commandContext.getDouble(1));
        nPC.jn().iI().g(f2);
        Messaging.b(commandSender, bdd, Float.valueOf(f2));
    }

    @Command(km={"npc"}, kv="swim (--set [true|false])", kn="", ks={"swim"}, kr=1, kq=1, fO="nexusnpc.npc.swim")
    public void k(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"set"}) Boolean bl2) {
        boolean bl3 = bl2 != null ? bl2 : nPC.mU().a(NPC$Metadata.SWIM, true) == false;
        nPC.mU().c(NPC$Metadata.SWIM, bl3);
        Messaging.b(commandSender, bl3 ? bde : bdf, nPC.jx());
    }

    @Command(km={"npc"}, kv="target [name|UUID] (-a[ggressive]) (-c[ancel])", kn="", ks={"target"}, ko="ac", kr=1, kq=2, fO="nexusnpc.npc.target")
    public void b(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Player player) {
        Player player2;
        if (commandContext.a('c')) {
            nPC.jn().cancelNavigation();
            return;
        }
        Object object = player != null ? player : (player2 = commandSender instanceof Player ? (Player)commandSender : null);
        if (player2 == null) {
            throw new CommandUsageException();
        }
        nPC.jn().b((Entity)player2, commandContext.a('a'));
    }

    @Command(km={"npc"}, kv="targetable", kn="", ks={"targetable"}, kr=1, kq=1, fO="nexusnpc.npc.targetable")
    public void aa(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        boolean bl2 = !nPC.l(TargetableTrait.class).isTargetable();
        nPC.l(TargetableTrait.class).setTargetable(bl2);
        if (bl2 && nPC.l(MobType.class).getType() == EntityType.PLAYER && nPC.nw()) {
            Messaging.b(commandSender, bdg, new Object[0]);
            if (commandContext.a('t')) {
                nPC.mU().b(NPC$Metadata.REMOVE_FROM_PLAYERLIST, (Object)false);
            } else {
                nPC.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, false);
            }
            if (nPC.nv()) {
                lc.addOrRemoveFromPlayerList(nPC.jw(), false);
            }
        }
        Messaging.b(commandSender, bl2 ? bdh : bdi, nPC.jx());
    }

    @Command(km={"npc"}, kv="tp (-e(xact))", kn="", ks={"tp", "teleport"}, kr=1, kq=1, ko="e", fO="nexusnpc.npc.tp")
    public void h(CommandContext commandContext, Player player, NPC nPC) {
        Location location = nPC.l(CurrentLocation.class).getLocation();
        if (location == null) {
            Messaging.c((CommandSender)player, bdj);
            return;
        }
        if (!commandContext.a('e')) {
            location = location.clone().add(location.getDirection().setY(0));
            location.setDirection(location.getDirection().multiply(-1)).setPitch(0.0f);
        }
        SpigotUtil.b((Entity)player, location, PlayerTeleportEvent.TeleportCause.COMMAND);
        Messaging.b((CommandSender)player, bdk, nPC.jx());
    }

    @Command(km={"npc"}, kv="tphere (cursor) -c(enter) -f(ront)", kn="", ko="cf", ks={"tphere", "tph", "move"}, kr=1, kq=2, fO="nexusnpc.npc.tphere")
    public void ab(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        Object object;
        Location location = commandContext.kC();
        if (location == null) {
            throw new ServerCommandException();
        }
        if (commandContext.ky() > 1 && commandContext.getString(1).equalsIgnoreCase(bbl)) {
            if (!(commandSender instanceof Player)) {
                throw new ServerCommandException();
            }
            object = ((Player)commandSender).getTargetBlock(null, 64);
            if (object == null) {
                throw new CommandException(bdl);
            }
            location = object.getRelative(BlockFace.UP).getLocation();
        }
        if (!commandSender.hasPermission(bdm) && nPC.nr().getWorld() != commandContext.kC().getWorld()) {
            throw new CommandException(bdn);
        }
        if (commandContext.a('c')) {
            location = location.getBlock().getLocation();
            location.setX(location.getX() + 0.5);
            location.setZ(location.getZ() + 0.5);
        }
        if (commandContext.a('f')) {
            location = location.clone().add(location.getDirection().setY(0));
            location.setDirection(location.getDirection().multiply(-1)).setPitch(0.0f);
        }
        if (!nPC.nv()) {
            object = new NPCTeleportEvent(nPC, location);
            Bukkit.getPluginManager().callEvent((Event)object);
            if (((NPCTeleportEvent)((Object)object)).isCancelled()) {
                return;
            }
            nPC.a(location, SpawnReason.COMMAND);
        } else {
            nPC.a(location, PlayerTeleportEvent.TeleportCause.COMMAND);
        }
        Messaging.b(commandSender, bdo, nPC.jx(), lp.x(commandContext.kC()));
    }

    @Command(km={"npc"}, kv="tpto [player name|npc id] [player name|npc id]", kn="", ks={"tpto"}, kr=2, kq=3, fO="nexusnpc.npc.tpto", kt=true)
    @Requirements
    public void ac(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        Player player;
        Entity entity;
        block14: {
            NPC nPC2;
            int n2;
            entity = null;
            player = null;
            boolean bl2 = false;
            if (nPC != null) {
                entity = nPC.jw();
            }
            try {
                n2 = commandContext.D(1);
                nPC2 = NexusCoreAPI.il().N(n2);
                if (nPC2 != null) {
                    if (commandContext.ky() == 2) {
                        player = nPC2.jw();
                    } else {
                        entity = nPC2.jw();
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                if (commandContext.ky() == 2) {
                    player = Bukkit.getPlayerExact((String)commandContext.getString(1));
                } else {
                    entity = Bukkit.getPlayerExact((String)commandContext.getString(1));
                }
                bl2 = true;
            }
            if (commandContext.ky() == 3) {
                try {
                    n2 = commandContext.D(2);
                    nPC2 = NexusCoreAPI.il().N(n2);
                    if (nPC2 != null) {
                        player = nPC2.jw();
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    if (bl2) break block14;
                    player = Bukkit.getPlayerExact((String)commandContext.getString(2));
                }
            }
        }
        if (entity == null) {
            throw new CommandException(bdp);
        }
        if (player == null) {
            throw new CommandException(bdq);
        }
        SpigotUtil.a(entity, player.getLocation());
        Messaging.b(commandSender, bdr, new Object[0]);
    }

    @Command(km={"npc"}, kv="trackingrange [range]", kn="", ks={"trackingrange"}, kr=1, kq=2, fO="nexusnpc.npc.trackingrange")
    public void b(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) Integer n2) {
        if (n2 == null) {
            nPC.mU().c(NPC$Metadata.TRACKING_RANGE);
        } else {
            nPC.mU().c(NPC$Metadata.TRACKING_RANGE, n2);
        }
        Messaging.b(commandSender, bds, n2);
    }

    @Command(km={"npc"}, kv="type [type]", kn="", ks={"type"}, kr=2, kq=2, fO="nexusnpc.npc.type")
    public void b(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) EntityType entityType) {
        if (entityType == null) {
            throw new CommandException(bdt, commandContext.getString(1));
        }
        nPC.c(entityType);
        Messaging.b(commandSender, bdu, nPC.jx(), commandContext.getString(1));
    }

    @Command(km={"npc"}, kv="undo (all)", kn="", ks={"undo"}, kr=1, kq=2, fO="nexusnpc.npc.undo")
    @Requirements
    public void i(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, ki={"all"}) String string) {
        if (aWk.equalsIgnoreCase(string)) {
            while (this.aUI.m(commandSender)) {
            }
        } else if (this.aUI.m(commandSender)) {
            Messaging.b(commandSender, bdv, new Object[0]);
        } else {
            Messaging.b(commandSender, bdw, new Object[0]);
        }
    }

    @Command(km={"npc"}, kv="useitem (-o(ffhand))", kn="", ks={"useitem"}, kr=1, kq=1, ko="o", fO="nexusnpc.npc.useitem")
    public void ad(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        boolean bl2 = commandContext.a('o');
        if (bl2) {
            nPC.mU().c(NPC$Metadata.USING_OFFHAND_ITEM, nPC.mU().a(NPC$Metadata.USING_OFFHAND_ITEM, false) == false);
            Messaging.b(commandSender, bdx, Boolean.toString((Boolean)nPC.mU().a(NPC$Metadata.USING_OFFHAND_ITEM)));
        } else {
            nPC.mU().c(NPC$Metadata.USING_HELD_ITEM, nPC.mU().a(NPC$Metadata.USING_HELD_ITEM, false) == false);
            Messaging.b(commandSender, bdy, Boolean.toString((Boolean)nPC.mU().a(NPC$Metadata.USING_HELD_ITEM)));
        }
    }

    @Command(km={"npc"}, kv="velocity [x] [y] [z]", kn="", ks={"velocity", "vel"}, kr=4, kq=4, fO="nexusnpc.npc.velocity")
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1) double d2, @Arg(value=2) double d3, @Arg(value=3) double d4) {
        nPC.jw().setVelocity(new org.bukkit.util.Vector(d2, d3, d4));
    }

    @Command(km={"npc"}, kv="vulnerable (-t(emporary))", kn="", ks={"vulnerable"}, kr=1, kq=1, ko="t", fO="nexusnpc.npc.vulnerable")
    public void ae(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        boolean bl2;
        boolean bl3 = bl2 = !nPC.nt();
        if (commandContext.a('t')) {
            nPC.mU().b(NPC$Metadata.DEFAULT_PROTECTED, (Object)bl2);
        } else {
            nPC.mU().c(NPC$Metadata.DEFAULT_PROTECTED, bl2);
        }
        String string = bl2 ? bdz : bdA;
        Messaging.b(commandSender, string, nPC.jx());
    }

    @Command(km={"npc"}, kv="wander (add x y z world) | (worldguardregion [region]) | (xyrange [xrange] [yrange])", kn="", ks={"wander"}, kr=1, kq=6, fO="nexusnpc.npc.wander")
    public void j(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, ki={"add", "worldguardregion", "xyrange", "pathfind", "delay"}) String string) {
        Waypoints waypoints = nPC.l(Waypoints.class);
        if (commandContext.ky() == 1) {
            if (commandSender instanceof Player && gR.r((Player)commandSender)) {
                gR.s((Player)commandSender);
            }
            waypoints.setWaypointProvider(waypoints.getCurrentProviderName().equals(bdB) ? bcc : bdB);
            Messaging.b(commandSender, bdC, waypoints.getCurrentProviderName());
            return;
        }
        if (!(waypoints.getCurrentProvider() instanceof ks)) {
            waypoints.setWaypointProvider(bdB);
        }
        ks ks2 = (ks)waypoints.getCurrentProvider();
        if (string.equals(aVJ)) {
            World world;
            if (commandContext.ky() < 5) {
                throw new CommandUsageException();
            }
            World world2 = world = commandContext.ky() > 5 ? Bukkit.getWorld((String)commandContext.getString(5)) : nPC.nr().getWorld();
            if (world == null) {
                throw new CommandException(bau);
            }
            Location location = new Location(world, (double)commandContext.D(2), (double)commandContext.D(3), (double)commandContext.D(4));
            ks2.s(location);
            Messaging.b(commandSender, bdD, lp.x(location));
        } else if (string.equals(bdE)) {
            if (commandContext.ky() != 3) {
                throw new CommandUsageException();
            }
            String string2 = commandContext.getString(2);
            ks2.bG(string2);
            Messaging.b(commandSender, bdF, string2);
        } else if (string.equals(bdG)) {
            if (commandContext.ky() != 4) {
                throw new CommandUsageException();
            }
            ks2.s(commandContext.D(2), commandContext.D(3));
            Messaging.b(commandSender, bdH, ks2.sn(), ks2.so());
        } else if (string.equals(bdI)) {
            if (commandContext.ky() != 3) {
                throw new CommandUsageException();
            }
            ks2.v(Boolean.parseBoolean(commandContext.getString(2)));
            Messaging.b(commandSender, bdJ, ks2.sp());
        } else if (string.equals(bdK)) {
            if (commandContext.ky() != 3) {
                throw new CommandUsageException();
            }
            ks2.setDelay(SpigotUtil.d1(commandContext.getString(2)));
            Messaging.b(commandSender, bdL, ks2.sk());
        }
    }

    @Command(km={"npc"}, kv="wither (--invulnerable [true|false]) (--invulnerable-ticks [ticks]) (--arrow-shield [true|false])", kn="", ks={"wither"}, kr=1, kq=1, ku=true, fO="nexusnpc.npc.wither")
    @Requirements(kQ=true, kP=true, kM={EntityType.WITHER})
    public void a(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"invulnerable"}) Boolean bl2, @Flag(kL={"arrow-shield"}) Boolean bl3, @Flag(kL={"invulnerable-ticks"}) Integer n2) {
        WitherTrait witherTrait = nPC.l(WitherTrait.class);
        if (bl2 != null) {
            witherTrait.setInvulnerable(bl2);
        }
        if (n2 != null) {
            witherTrait.setInvulnerableTicks(n2);
        }
        if (bl3 != null) {
            witherTrait.setBlocksArrows(bl3);
        }
    }

    @Command(km={"npc"}, kv="wolf (-s(itting) a(ngry) t(amed) i(nterested)) --collar [hex rgb color|name] --variant [variant]", kn="", ks={"wolf"}, kr=1, kq=1, ku=true, ko="sati", fO="nexusnpc.npc.wolf")
    @Requirements(kQ=true, kP=true, kM={EntityType.WOLF})
    public void c(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"collar"}) String string, @Flag(kL={"variant"}, ki={"ASHEN", "BLACK", "CHESTNUT", "PALE", "RUSTY", "SNOWY", "STRIPED", "WOODS", "SPOTTED"}) String string2) {
        WolfModifiers wolfModifiers = nPC.l(WolfModifiers.class);
        if (commandContext.a('a')) {
            wolfModifiers.setAngry(!wolfModifiers.isAngry());
        }
        if (commandContext.a('s')) {
            wolfModifiers.setSitting(!wolfModifiers.isSitting());
        }
        if (commandContext.a('t')) {
            wolfModifiers.setTamed(!wolfModifiers.isTamed());
        }
        if (commandContext.a('i')) {
            wolfModifiers.setInterested(!wolfModifiers.isInterested());
        }
        if (string2 != null) {
            string2 = string2.toUpperCase(Locale.ROOT);
            try {
                Wolf.Variant.class.getField(string2);
            }
            catch (Throwable throwable) {
                throw new CommandUsageException();
            }
            wolfModifiers.setVariant(string2);
        }
        if (string != null) {
            String string3 = string;
            DyeColor dyeColor = null;
            try {
                dyeColor = DyeColor.valueOf((String)string3.toUpperCase().replace(' ', '_'));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    int n2 = Integer.parseInt(string3.replace(bdM, ""), 16);
                    dyeColor = DyeColor.getByColor((Color)Color.fromRGB((int)n2));
                }
                catch (NumberFormatException numberFormatException) {
                    throw new CommandException(bdN, string3);
                }
            }
            if (dyeColor == null) {
                throw new CommandException(bdO, string3);
            }
            wolfModifiers.setCollarColor(dyeColor);
        }
        Messaging.b(commandSender, bdP, nPC.jx(), wolfModifiers.isAngry(), wolfModifiers.isSitting(), wolfModifiers.isTamed(), wolfModifiers.getCollarColor().name());
    }

    private static /* synthetic */ void a(SkinTrait skinTrait, String string, String string2, String string3, CommandSender commandSender, NPC nPC, String string4, String string5) {
        try {
            skinTrait.setSkinPersistent(string, string2, string3);
            Messaging.b(commandSender, bdZ, nPC.jx(), string4 == null ? string5 : string4);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            Messaging.a(commandSender, bcN, string4 == null ? string5 : string4);
        }
    }

    private static /* synthetic */ void a(CommandContext commandContext, Location location, NPC nPC) {
        Location location2 = commandContext.a('c') ? lp.g(location.getBlock()) : location;
        location2.getChunk().load();
        if (!commandContext.a('u')) {
            nPC.a(location2, SpawnReason.CREATE);
        }
    }

    private /* synthetic */ void as(NPC nPC) {
        if (this.aUM.h(nPC.iE()) == nPC) {
            nPC.mV();
        }
    }

    static {
        aUO = nL.h("1R39a1FpgidqOnkCTTKBfVr/1AvFeVYhje+apR7rM2R1fMcWnpJcBj0=", -1220823982);
        aUP = nL.h("vW6mJX+0xQ==", 1259940063);
        aUQ = nL.h("Ul8LGwqKcFXgsWibET6erdz5i3s2ABChI7BnHZNo+3a465FV77DNoA==", -1026702456);
        aUR = nL.h("h68Edr2XbVXiuspeWA5KLxKDJ26AfOWioJmUCi05MVs=", 2124328053);
        aUS = nL.h("85Bu1kNW/W15lp3tezaVJDIxhzm4BB7J+MfcOIW5oRF1Qg==", 26875664);
        aUT = nL.h("r+Pw1KODcwCUDa+dtyE8B8/en+frttFo2nb4NJlG+nZ/Eddjkw==", -702345984);
        aUU = nL.h("/776HD5glGci7SGIJHQQdAIIi9Xnly6CCOyldYceCX68r2/7", 1776461253);
        aUV = nL.h("QNFCrg==", 391257893);
        aUW = nL.h("tBa6u7QsZJ/DeOrkzjtn/BPzvv9GoMqEvCK4TXTkdusP1A==", 2129778918);
        aUXX = nL.h("ApMlneo=", 53056854);
        aUY = nL.h("Kpeq3CGsKsfxNS2olOVFW33BRZb9VDfLAnUlnBJsCf3vNqU=", -765317095);
        aUZ = nL.h("tjKWYhJk+WWlRzMWKZsdcb1NE8uCsnOksjPx7nPRtzU=", -877865888);
        aVa = nL.h("SePJZewiK9x1sRPQ2WTvy+fCbmBHJyQB9StIBdyEr9s=", -319939458);
        aVb = nL.h("lEfHe9bxuM+lW9cR+PlS8Pu6rUManJxQKrWc/Rcn915sgAbRvV+1T1M=", -1900151614);
        aVc = nL.h("g4zFsGBaGDOdkKgVCNUqKqJQcaL9nkQPSyv1ANAbN1eEQw==", 202043470);
        aVd = nL.h("149C8bIoUnksAIby/Y7/IbToplx8+fN8BUNUC5x7NlajRKYuFOhao2dekw==", -1329110797);
        aVe = nL.h("wFS/6T5v+2HoCSMcxYtF0q9/l0cO4W359DTLIibH9MicHJ0/", -1319471345);
        aVf = nL.h("Q7qMpmhR/2V19JdQ9frB45B7xuw+AuqKu9ay7m7eFd5i/cOD", 1465264149);
        aVg = nL.h("bIw1B/on7g==", 1777578487);
        aVh = nL.h("r4d6rAUUAxdzWnujmCjJCMwwuv2luC11lOFS2wn1Lth1RYBgoXhQhlA+rcwzW8DIw6mI2VKt6oo7x8E=", -451295404);
        aVi = nL.h("Guz3aeb5OlY=", 986432927);
        aVj = nL.h("FzA9G53HEO8XNA==", 202289732);
        aVk = nL.h("wPWXiuP98uc=", 942669298);
        aVl = nL.h("p3I=", 988118178);
        aVm = nL.h("EaawxJ0YyA==", 439333991);
        aVn = nL.h("v/NNor5W+U5/20no5uRG8SE2", 1474694887);
        aVo = nL.h("3YL8DePbviZiTHPPqGnGSFTnubS9aezcCYgFE3xG", 1932980880);
        aVp = nL.h("ac6rfqzNov0=", -2064918220);
        aVq = nL.h("LZL4AHzIbSI=", -216020791);
        aVr = nL.h("lErrlK5bHDM8Vjc=", -573949386);
        aVs = nL.h("YKmvFjxSKZBHCyA=", -1328598866);
        aVt = nL.h("zjBhoQbmH+suXd1t", 277311104);
        aVu = nL.h("O4g1N4zT+5JflJe7", 775038255);
        aVv = nL.h("pvax5B7k7UAVNCLadTPTp1CAWFp5b3wZpWrGFy11Bpj7KL2R8MkWK6c=", -531566302);
        aVw = nL.h("RVTv7HTGVMpy6/4SHLXcRGVo44P2/3xCGuas42q9vmAbfQvPSA==", 1577303174);
        aVx = nL.h("e/tL/BeIABKv4mqUD29MQC6eOZ0iSVmdnFkL1CswZ5q9Usg=", -1384442327);
        aVy = nL.h("RPQiQsx1w9MHi3dgiE9qqbxWmrdgRvQ8TQizlWcfDAPrkNo=", -1457363364);
        aVz = nL.h("6MuhOhNyq3Zqjx3OVkXxc9sDklCNgkTThphpi/pUlbj/oD4I4g==", 2119393677);
        aVA = nL.h("GBndrw9Tj9su8JP9Z2N5UgfZo/VLwTYE43x+mAn4ypgt16Bs79gnGrQf9g==", -1400719453);
        aVB = nL.h("udEEqdyzqLSD", 1362637015);
        aVC = nL.h("1Nur202wN2snaJv//HmoPHFtKxeybr7tRYHO8W4Bi2LqEs73SG0KDgMhYQ==", 203179257);
        aVD = nL.h("dskVVwVJPGDTchRgpX8vCw47Bw49i8z7ESRVgwhZABPh4Dg=", -1077729342);
        aVE = nL.h("Hmx0aeVC0iLAoVhAayPyp5s3NBnnPF8j5NqyIToeBYGGo8WO5A==", 826104738);
        aVF = nL.h("LjAks15orT/bDMJdozPhs0Qfs5p6bqZUyJUqvmLJIoXbib79b85PCBjx", -1297928487);
        aVG = nL.h("hZUWumscNp6JYEj98FkbehZOjwna/v89GHHmBstetyx6Wu52gRtXt3QJUf8=", -233247501);
        aVH = nL.h("Z0k6ST9IFGodnYdrAlgMUiubOFWm4x20yCXZFe+svR8n1Xcz", 1667345601);
        aVI = nL.h("mvd6fnB/OvVWgE7p21SRDNrYh+iLM8xHgN0C7CVae/OWuiWsxN8=", 736533156);
        aVJ = nL.h("kKbT", 821989168);
        aVK = nL.h("BcXHr/VE7a5N1r5ASac=", 611796417);
        aVL = nL.h("gQ==", -203719473);
        aVM = nL.h("f6GMA8bHP62HUg==", 946935906);
        aVN = nL.h("hiU0lVyZg8jaaE2P7qRxLVP7QC2b9SdF/+Z6+Nm3YXLm3Ms4PbfNnBtGxo8uWhF+Atr4tVOUtTRelE2xfNQzGRXMaC0fnl2V8A==", -1441720753);
        aVO = nL.h("o0KIr+1mjZ0YuVC2uzMprmaXd/YECxTG1Ds+bbvYaipu/so9HDbY41EAQQ==", -1701874087);
        aVP = nL.h("Co66odjdOGe0mX7fTdcRLdOTqN3itCrMbotu45T3PtI=", 218393051);
        aVQ = nL.h("5sbJDo57gw==", -2047768636);
        aVR = nL.h("tUNLG8jayAlRJCfxP73DAIsSoBN2JU6Jx7K0gDab+ZgUZ86fU7VIGEeUrC4=", -1769715606);
        aVS = nL.h("rTTXttcqmdIcm9I2Ke3A0wy2df5SyQ5c7F2JmhtAV4Zm2kucbCQ6ewmx", 2141920048);
        aVT = nL.h("7uLVzrL/OzK/V0Ue", 754218612);
        aVU = nL.h("xVoGsguIQlWNOH5iUHFKT3KH+MFSWJeRV052uQlXCnloi/aFWjAhY6CwY6LK0kj3Z215", -265680888);
        aVV = nL.h("cu5jqIC6EBoDw0i2bYAuocQsfE3osJsSc9MAp00Nw2EAHJCRjNuqGpFqBCzY5Q==", -834809243);
        aVW = nL.h("aKaidWDBz3P0iQ==", -1676811186);
        aVX = nL.h("Vs5FLiiOBIlThPHmdnPiMbioyBzNO1olLsGyzPPvLF7zaE5l8EcwZP0QJVeMzN/Ck0gf", 586254656);
        aVY = nL.h("DKmiMcDc8EsCSe0Z0sSU7GDoGvCJmJuNJAKzBkTfuoC4gPQemNfnHyOu1bIZOC5X", 856808729);
        aVZ = nL.h("H49gTWjZaxPSHoz5UtCgFEda2lbDrGIl6Ozmt2tYP7gf4w0lO8AKRsp5oKY=", -2013170826);
        aWa = nL.h("cTzYMUTQ75/RNg==", -1916366430);
        aWb = nL.h("Xg3TCFnLB1mGlS/CPs8eajkP/ukBJ4z9WW0767YuliTpqj0u4+ZRYLgLMT+E", -1915885789);
        aWc = nL.h("OlqyfCoj/kn+0qeoJRCzfPUNtnLZMatTT9zgJQLl0jCXhVwdLH93VD2Err8ZY8s=", -1587650520);
        aWd = nL.h("js6zT0M=", 1950671751);
        aWe = nL.h("LQQR6Tfrja4AOohpSuy22pILfkCDvI9uCWXBrWgXJCaVxk0Bbs1s", -1030424565);
        aWf = nL.h("SkFlnyr5eueFNW4Ocv1vUlpKktmuPSrPKmR+fUmBETTDEGNmUEdsYdQ=", 484776923);
        aWg = nL.h("9nsh8D6hoJ+O5RT61DwXUg==", -941736939);
        aWh = nL.h("1p3gFJJ04RQvMczLfGEAGwkJj+qmyBpZBLm+lACfEFx4bfmDSNJfAkJy/vmx3HwCURt6cA==", -1430985643);
        aWi = nL.h("P5SrldpHn8naRGQn14W/pX5mlv5dpdRtiQV4ZMlP83VvjctL51CRIQ7VJz+11DHNqafqSLa0", 1485893072);
        aWj = nL.h("iur51aKT", -1215005680);
        aWk = nL.h("UldH", -174612893);
        aWl = nL.h("5xzcOR4uw109Dbd3ox+IgHQsruHpa/QS0zY91HQz70KvFG7QtA==", -731598789);
        aWm = nL.h("WTPa4bXtgHgw33gip5SXV1VMENwXL6ymfz3adE+nE9wfSQfo3T8/qg==", 1764207906);
        aWn = nL.h("aVU/hb2L13r3KXoGMJ6J2lbLZ9Z73ZAG2oBW+zmQ/fh/fYOj3A1MA4CTxdHU", -1008314956);
        aWo = nL.h("It5NCQo6TlR7tMY=", 572780834);
        aWp = nL.h("6lH8DJo=", -926719310);
        aWq = nL.h("7Z+5EfHfPWdBvPO69Bb0fmj0OYLcl0Pz2OvWtM8SFT+FkJ/Sm/tzKZ9FQqp8ZF+AKgSecF/M6g==", 2137421023);
        aWr = nL.h("cQKWWw==", -1504213685);
        aWs = nL.h("ZOpeg9xNbjaJs+gx3XzN50704aWfCxqfrHe7lULHzt3ObZI/cQ6NnM3J", -509991019);
        aWt = nL.h("9AYm+oU8v4x8Z5rpyZmiuWmfWHqfWEMgZ34iayFIe+80XOE0oq0=", 1023952046);
        aWu = nL.h("w6DcOTpQsg==", 1903152818);
        aWv = nL.h("SWTGFf1rePO7L3lh13a60aKBy6fHxsitKTtntSDEsbbjE9mUC70l+48eAgNLjRKf3w==", -321049560);
        aWw = nL.h("8jYKhPIleqKWRg==", -464331928);
        aWx = nL.h("ON5FInvtICCYqY4aLKCu7hgtoNkU5VFi1zulBCoGnjM6dJNNJY8HbvlqCnZSQjjO/bfUcSM=", -952222509);
        aWy = nL.h("+9FEuDpyQPNpLaY/95HZA5JWVd6GbbJcLZeUjuCeV34U7Hc7jG2YSpwSpd/lAdiN/eZn8smYTQ==", -105266592);
        aWz = nL.h("3Qf5+KDa", 417259041);
        aWA = nL.h("e9yMm3w+Au2reyJvcyUfxvNEmXwBZWdTNiOt86MG4Bp14OBQ9oHs438=", 1706459304);
        aWB = nL.h("WJhZUO/bN+cLR+uLVOSxC5/lhL4DpJP0nYpxlfy+AT6BLu4HImPpnXA+CA==", 1748352775);
        aWC = nL.h("10YdhJIiIdc=", -1726677809);
        aWD = nL.h("bYd8IvxWyYULEv4rvUBbZAYbqOKQc5ZJQNTEmCTIslgE1vcyXrFTuYryKtT4", 1836178946);
        aWE = nL.h("pSlqYAIKvTINCSMe", 1015346758);
        aWF = nL.h("8WysQiMXtUCIf/gdDWh2mhpscadqKQ0k2tc=", -1377178297);
        aWG = nL.h("BS/HrIIGNj17ry7LRE92dZEjn9dVcXf+ZA==", 1184003092);
        aWH = nL.h("M6z+WiEGHcNsnwdcfVb/Nu9L5UWG+C7xOvfRIypaY3uLavf6DtHOnBYeQjAUCl8=", -1963839106);
        aWI = nL.h("1+FGiFJdBv0dDxJHzzwOcYFZK7xQg+at9mobVi8VJZrad5kzgVo=", 27498190);
        aWJ = nL.h("sqDzuJlgJcScxD/FQd5ljoahnRH+6UIQmx5+fHNdIQ7koaC59PFZ4lYh", 1086717546);
        aWK = nL.h("wFpPRmkRNnReUOJ/xJIRO/+L0g==", -1586476768);
        aWL = nL.h("mUuRhg==", 183724229);
        aWM = nL.h("cJtzSgFzes38BQqz0KIrvIJQHkjoAPSew9v1vDXSLbIY", -990951247);
        aWN = nL.h("oWFjyA==", 494255238);
        aWO = nL.h("U/GT07CN3z0Zsjo1Lgg7VUF/5mtX9Z2QkrNkkGlc/NVrcmaNo4V/xR4Bn9M=", 566521882);
        aWP = nL.h("KPV8XgHY4/a0zOKovEjdLABWSGzQaQQ9Op80NIcsXrVDY+DtD8tohQ1wcu4=", -1894537256);
        aWQ = nL.h("RSLV5xXZ2IXFctSr8fhdpKpcKn2aQiMkKLXRUCoP+k7i8cSKi7FK6PLcbV7c0A==", -23327831);
        aWR = nL.h("J0783Q27f73gSiX4SsMJoOBiKjF7", -1464277194);
        aWS = nL.h("3WLhOFWl+UTqov3d0/eglcIY8onF4A==", -1115745326);
        aWT = nL.h("cEJMw69fnXZMr1YbACJyE61o0PY=", -30376770);
        aWU = nL.h("np1Zd5NjbxqCqheCSuQFjIOe", 725425211);
        aWV = nL.h("nwBSEp6iFiQRYI2Vs8CtVop4a7eMzPGqY9gAt5H54ODpPeXcVCdzp6eEplfnl6I=", -1684301990);
        aWW = nL.h("upk7", -1851092556);
        aWX = nL.h("6nUnSu+5/ebMlw==", -1459403980);
        aWY = nL.h("HsRlzBZortRw", -1727643831);
        aWZ = nL.h("ibJ8", -1103222277);
        aXa = nL.h("qAxknWRJu7EsnA==", 252739561);
        aXb = nL.h("x8LSq1Q=", 221043814);
        aXc = nL.h("kHW/YHIHI9xLPRdGyxrnBWkeTmY=", -181851358);
        aXd = nL.h("J733gg+ZA1y3", -1873737254);
        aXe = nL.h("C8CredoceD0UsUKp1w==", 1918590513);
        aXf = nL.h("OQ==", 1382851202);
        aXg = nL.h("gzJkbbCO2nhga8q3+mBphg==", 955244106);
        aXh = nL.h("/XZcOqth7Go64P7bJBBK2bQPaCE8IQ==", -146155979);
        aXi = nL.h("Q77PiaK5O/1Sspo4s635L18U", -351757899);
        aXj = nL.h("NKcJlF1cB9Ag13OrOvGZIwcVl8ju", -1171923919);
        aXk = nL.h("orkPCQmK//8H798hw/0yUkSC", -1407193286);
        aXl = nL.h("+htY1YyZJA==", -1485263172);
        aXm = nL.h("xr55tJPU7Hj57nnbU4ygLmiF", -766831232);
        aXn = nL.h("brofaWe+fHi0YDQ=", -430842721);
        aXo = nL.h("llLic160ufE=", -2096417700);
        aXp = nL.h("ISnvFPTEOK8ZCnw=", -229695846);
        aXq = nL.h("YIIgVov0", -1525435776);
        aXr = nL.h("UFIC0gE6cUqIqm3g0LxV", -243584314);
        aXs = nL.h("K4ov4MHfzlQNniqpC2TrJjzMJMvZT5qZbsNtSyWK", 1075039051);
        aXt = nL.h("p2ZdRnhK9yLArWfYrfKYFo3VErbt84S8IUCvwshjDToj8eX2h8mYkQrMXdeV77WXoQ==", -1565564227);
        aXu = nL.h("9AA3vhbSvtAtrmvYakroCYJDNJW63I32OeqT3uX6FaPrQeBGic2HCmM7qW9G7mW7", 353347266);
        aXv = nL.h("RZVtaaIDdvHqcvXJWSkX06HdFi1TYpggpF56XtBwgEoxS6fZWPoD4D8Fjg==", -911317373);
        aXw = nL.h("C7NRtM0L3a3Guxc=", 1112584706);
        aXx = nL.h("y6v57YkMz0hian6Q6w==", 1672817538);
        aXy = nL.h("ZOCiN6cQuXS00FsrYJtM+qt84FrtdJOOgzBs+0HbGBaPCkp2KGst99C/WcUTHCIsXA==", -1473299646);
        aXz = nL.h("FQWCGKnzFuu86crSnANMFANJLCylv/6D58tNfHxZ1iyK85P/pop94GkSH97F5woUUzm7RNk=", -23127389);
        aXA = nL.h("Ukr0mpqw/n6eQZwSgNuamu6yBrcyJVfLSBri5B0Q1YqdAjpM7eRNQQ==", -2061466603);
        aXB = nL.h("WwdVtYX8kKHHO5xqREM+RS1dMGPxNu2hM7SFh1lMRgUmBEJ/ngdY/j6k", -1972552893);
        aXC = nL.h("Lbb2D+CO3EkzIYP5RZz3ZfnWPqUfvHwml2hTtTt58WyIn3qQ", 1570965996);
        aXD = nL.h("SSyAObSTxTE=", -748908765);
        aXE = nL.h("bu60APy7XH89TqXspVDc6/cTQzHdDVQQGW4E", -143390);
        aXF = nL.h("84mLLfzgsC+2", -903070022);
        aXG = nL.h("ahmakHl9sQ==", -1773174005);
        aXH = nL.h("4jHdncO3WHCdxBeV7EWQD1kekJ1wjsgKfootoaAJoCAvTE5IRCRMjQ7HkCu0jmZVlA==", 1776455918);
        aXI = nL.h("LHqXG3DypNjQdOyd8flRIh9tQHKo8rpsC8gbOhhDJJ70", 632331519);
        aXJ = nL.h("4h00PhnRMbwjUDAWp4OUr1k/Jt5XscN88+fHXXGkD+LglMU=", 1124243735);
        aXK = nL.h("iD+JwTPV0gEA2fHwQ1fO9ghYjyaCnUUwOZXrcFVBWtM44FnhTwBI", -772916484);
        aXL = nL.h("tmMDgLdu6Tw1W+A2fuxen9NJABZJ8UykVCY=", 413723668);
        aXM = nL.h("2UfNfLp4mhJ5d/e0xoa6/01PcuCbdTCE4WZREMMWZ61hK9d/fQcu87te5Fcu/FGtEg==", -1170953305);
        aXN = nL.h("P3WOg/q8MkPLl9jEyd6ikaJ2NpX6pgGI/aLuOTEVhoM=", 1968873617);
        aXO = nL.h("ovDrR7bWTsjaW4VhIHvzmnVUQ1RpWAwLH+sef5nhQx7DRw==", 471957604);
        aXP = nL.h("Ti4EmAv/WoLWarGnWsfaMh0pZmX+pSPf6rXXuoS15h7DdbjDWQbgWV7S", -1758240210);
        aXQ = nL.h("J/jVcG8zVsmnmpfxZNV4hexdkJvLu3M4YR5CYB2G+IcU5KV9m/efFxblcA==", 464994135);
        aXR = nL.h("Lk4NfIJ15x4PhCDaq8ULM/VvCiBKVRj8GxaLcKvvuL0Lo7+pwcFECEVnpUEn", 262963929);
        aXS = nL.h("CKHYVXRHtoIASmRbwB1RS0uDm/XlvNZM7TaCv19AwOx+m0qWv/TkJDvj4bw6dRlx/cNTlCx1", -1482186227);
        aXT = nL.h("v8n9Gvqu4qmfGit2B3Ij/cJJWyfIdqzPJ5aA9Ug4Pjc2NVKRTTeNb2s=", -1815309144);
        aXU = nL.h("XNmDfswBKX5fBgcLyuAaGufecb00WhLkl8OQHeIG2cdg1PV9NdSQ", -902623650);
        aXV = nL.h("54fHS0Gd3SXPJIKPjdqc6kaFTFg9KKpADUSIUIoqOWWIG9+orLk=", 439678023);
        aXW = nL.h("ykqaDGhylXx36cMvlvqZZrdnHxoTJPNj+n3PEzGRM+Bz2w==", -205196129);
        aXX = nL.h("g7+5VZVSTGPoBy/T+o4CyLU8AhYDtdGmUaMNu1NVEPP62P45LXsDBYGpUigBscqZQnqBdQ==", -22232887);
        aXY = nL.h("krJJnxHG4ZYFAckuJ2j03wspy7/NrOFONNGXoVz2ahED6BOeD9LW", -404513715);
        aXZ = nL.h("bXvrTdUCaWK8RPTyoKfWelCH38TO103IubmkY4eZgl8X", 1776191655);
        aYa = nL.h("xx1+zX42K5rBervAtEwbe5y+m9JV4m0NAI6xwtCntMvPZ3w=", -521598122);
        aYb = nL.h("ESlpj8aZitOLq1nr4xBmayIjfrb1Qz2MvOr88ddjz3sLgZtGyA==", 1731552533);
        aYc = nL.h("MzdVMBuRWo0Hye4FKVcYNjQnBbPOoBpANoqFJxnw2bAIv++eeOM=", -2086370137);
        aYd = nL.h("bJlxiNM+oSA7UzOAmBK2zta4BpO2xln5ubnSrIdrkHk=", 225892130);
        aYe = nL.h("khcnDcDu", -1739055886);
        aYf = nL.h("gYjBawVOZA8=", -1813443055);
        aYg = nL.h("teKrcGz4GWxpuLeiNC+gGifWBrOPjpL25fDvU7IAisOjH2+ckyBXQOgHt8LKRNwDOcEX", 1715028496);
        aYh = nL.h("kYjL3cR7O4EEWg==", -797109956);
        aYi = nL.h("lISIwgg=", -138626838);
        aYj = nL.h("WInI", 476908388);
        aYk = nL.h("WuE06FVj6lICI7MekybhewSR5TAhv6zNqyfhkenjIxK3q08JZ/jNQjSng8QUkA==", -2030761302);
        aYl = nL.h("pd7QIULm", -1753513193);
        aYm = nL.h("1GDY", -1628938898);
        aYn = nL.h("ewo2Zg7MrOOiP0tUSw31uLtRoG7kgx1H/5w3dgZbsqUyKFERGJ1j3KoC7Q==", 65682748);
        aYo = nL.h("dlEQYmv4uh74Tct9MOdAZ9HIF1eIzS09Tx6sxXlufoQEJ6bqsY+U", 1404196446);
        aYp = nL.h("bF/NQX9mNw==", 659530729);
        aYq = nL.h("82pv/g==", 238514085);
        aYr = nL.h("GmdOIkTczpc=", -1164923691);
        aYs = nL.h("DESDFQ0NEU0rh+3fjskXfjhfsNe3laB8vt3qH84xVqmCYQ7JX4IR/xOnQOQEXd59+M1v", 932427768);
        aYt = nL.h("QCC4AEKfa6g=", -1185187282);
        aYu = nL.h("W7pf5+w5R1C8aRt5bEt6THdl5X0ZhrI2cZlR04R22NNOVNZw9Rub26IX8gKLObsl", 1080687676);
        aYv = nL.h("7ajqFCsIylF5", 406695786);
        aYw = nL.h("+up1N0pdzWQlGB5d+xUwMiq1yte8PiJgyCggUbpMbipkFa6T+6VUSzfR2vpy", -2054295882);
        aYx = nL.h("5uydBFAitXoE+W6L96HUEd/htf0S8lDA8Vk8ez9JO2ZF5ZjvNe+1", 1780315217);
        aYy = nL.h("euRTE+J6", 447056749);
        aYz = nL.h("ziY3EpON8d3T1qpcrsaOoiob6h4ABkWvKTdePuesv0tPRUJuwpMKxNm0Ng==", 102515136);
        aYA = nL.h("/2YaEHk=", -864757367);
        aYB = nL.h("fIl6+B8t3+jI/8HtO+kbG2j9MqbQX5lYaY70G9YE+UPccR+79gY=", 1142217219);
        aYC = nL.h("PoDjLLYLBlf74g==", -1429103111);
        aYD = nL.h("kZwG15Ykqv6LntIbTSxVS0T1P0gKVcQ7WoKPubesw9IFePYETPgCeQxMy5qkCg==", 1633211169);
        aYE = nL.h("d1Wic4LfEKPd", 1473807664);
        aYF = nL.h("8MCBB7wVzp+gTdPMwP27I8a82DUzzi3cleCrDz2tO9QsY5UDEnv9gu7eHjMd", 493725271);
        aYG = nL.h("UFFuqh+/HK1BP1/gmTgZTg2/5eDcoUeCbxJbdjwegbWI6B71Q6laN1Q=", -830986350);
        aYH = nL.h("I/P91VHRhq3MiLvt", 856043618);
        aYI = nL.h("pKYpU5EeSlcfQZn2hNy+yS4cfCTxabloP9CdXWauSqwnhOqzsAKxSNTIITA=", 1595233109);
        aYJ = nL.h("4B1ifeUnTlNXyJz8bFj+EdD6EUmz/fgYwfRb5IaxSqkc3Sw=", 700137040);
        aYK = nL.h("Zw==", 1396261769);
        aYL = nL.h("8AlCNVlCxWONIElEgRDufEnts+XdTHFg56zaNTtvKvXJhnOccWoA", 1466663515);
        aYM = nL.h("uG9LQAaRU17aiE5fr8no5p5nN14pqXHyi1Ko9CIYgKKAtFKOKpmU", 171452269);
        aYN = nL.h("pxpQWA2F6FSeCVBqdhGvgupMDFRyVxf/ftSwxy/V8Ek/K7PlMK5m", 1525714778);
        aYO = nL.h("itsz5UInOog4bCO4Si8DJ916pR4aMxHZKiyluMCAlKY3P9K/", 464078194);
        aYP = nL.h("4McjSf+ra7noXY5Ej0GBimmEPgmNyIkv/FyNvJMCQkVVgKdY9g==", 339564796);
        aYQ = nL.h("oiczrIKiHvqReBQMrb50eCRt0J2+qCeXUDlyC0OTJ/qAgfVfLCo/", 1798348894);
        aYR = nL.h("QnY8WLF+1SsYxZjDIdG1qsUr333A4aY/nh80dNxg/0SL5+MInA==", -83688131);
        aYS = nL.h("HId+yTFy0XZHNgkWnoJdYoyZPXoN93mwbCeozXuMjfOOulr3sBws", -194012085);
        aYT = nL.h("2mtbGbM=", -1210616954);
        aYU = nL.h("udfW3Wsv", -534043276);
        aYV = nL.h("xObmGS9COlYnISscc+BthXIiYJkPTXGq9lbqm2wxTBjIirVIA0aIPu0=", -845408239);
        aYW = nL.h("+L+XEa6sr1aLnKZhL3H9VlQWDqGU1s171bXyfzB1NyzjBUX96Q==", 1821215126);
        aYX = nL.h("Xs00VIM=", 843970233);
        aYY = nL.h("Vxl/VLLVbN0J1f6Bkk5yYJPu4Qt8bI+iomB+W/tKS5uOkIStU6mjh38=", 570848719);
        aYZ = nL.h("wLBsjZqxEqtlXWrWbDQRX1NcWA0KmwAhaNBAVc8bd0Q20UIGrA==", -197815627);
        aZa = nL.h("wClTT6wUebxt04V+avOyqoljFug+naKasafFMr2yg+c04OfP", -1874784987);
        aZb = nL.h("B5M7ZYNKkx9onkm00+eeJ6odkQ8jr55snRZ6D2dzknTX7AY5VmUciFc=", -1767202638);
        aZc = nL.h("6n7/uoquixfaig/2rtqK2bhNSCY6nuu53yMqe3nHCftWF9XP", 1298716550);
        aZd = nL.h("gYu9p33p6CHJa5+SFqUjaJ0zrE8=", 2119077743);
        aZe = nL.h("ZzjNwrq5ZQpWCw==", -19894789);
        aZf = nL.h("8H9fiIU4KS4=", -1915975764);
        aZg = nL.h("tj/WPQFNGHHRapml", -299551405);
        aZh = nL.h("Q2STsn5PGvLhmjBQGQ==", 1040367150);
        aZi = nL.h("f4J7RA1cSEGRgdGI", -1927775570);
        aZj = nL.h("m5eLKQ==", 624551210);
        aZk = nL.h("EHRq5BbApnWi33ozb6H3YMe2NaYFSteiQWfyFKj8NJ/p/X3Pfjfyn2rGrw==", 1761877567);
        aZl = nL.h("kns1E2pn5PEQ/n+o3vlFi78ab7T2EpC+4RCiio4K0LoaT2Q=", 1004811095);
        aZm = nL.h("wOIBCgeqTE1RqVfI3Ag3Ww1pxvbyUf00LJZdYkc1vlbP7VXxcB7gQGi/yw==", 1575573398);
        aZn = nL.h("Dr5oa9ApHC6zSHiZZqkP7iURdKJcFyWFOMljTlbHYHBbtgGYrVOpNAo=", 768410448);
        aZo = nL.h("1EbI65h0TUE69+IwtzoENECWdUn+0mlALS8janehFmW72HsD8IHQgw==", -1078756304);
        aZp = nL.h("5CKo295QiXxmldCDDcGD+C6VE1KrqBL6RaEd0q1qHcQ8IGYGGdOTh1L8pkiz", -330025169);
        aZq = nL.h("i+glpR0glDHXD4UvN38hyakFl9xRsM5MNO4WDC6ZgeYvc/w3aIk0UhlzwhY=", 2092809927);
        aZr = nL.h("kzGI6uYq90/7Bwftx3qF0QOXV6thMnyWdQGGqaxKMy12WzI=", 360589834);
        aZs = nL.h("42XHK/tOxrh/IMo8yrLcITJvnRCQbrkK3KKbVEOimNOb5qnbnQ==", -2070347118);
        aZt = nL.h("mie5YNKyUGBV36vR1nZAjgDXiO3ISXWDpbIvvy6SuDyRxk2K5KCj", 477045124);
        aZu = nL.h("5bBw7WL8dnVHaeHtm+6RzB8Sdm9otUp/+YCVFeZg4k8IXXY=", -768381638);
        aZv = nL.h("D9b1GjFD1nFIaIQNMKRitDbdLHBGekJfZowDQb6lXyP2", -665901124);
        aZw = nL.h("2yPWqw==", -328713);
        aZx = nL.h("7dH1lGQ2bk8f9uL/gA==", -1634771700);
        aZy = nL.h("jJIc0/yovAj0PACYJRh3HiXYAsG/MpgwCWZAx7o0yRjLWQY1", 436992085);
        aZz = nL.h("di7vmE/3+CN18YPy5clhkzb9K/Al9gycd3Tj/ow/VIMqcWFyy8WA/aQa8+HXyrqN+PftvdmoTtB+TP4OtWz1b2pjFgu7lOQEXy+KC4BlawQQO36RdfhJmABoRvPUVVcp9Z+G", -1755108545);
        aZA = nL.h("wVVy4/JpupvycpsXo5ypQyngfjXIPX5MeXRBMbRogiXp8pAlokiewB493KpyKmGob9Dcf2jX9jdtNPY6Ov8OBDH29U3/y1EHRXgbEtrEnQGnkEJkVxHojKtCYmlPl+C6GQ==", 215275183);
        aZB = nL.h("8HS88W8tJ7zRE2NY3jO1LGGa7fknkhm85mgH21hSr/ETRk3OhQbXR8DFhppgCmLWeS4oOh+tLEZuU5TRm0va", -977764099);
        aZC = nL.h("T0Cxg9tPZLiDHaznGrpIdgrIfw8kG0jeIOaJwtqy1Er3D4fE02UZKCB2", -909098248);
        aZD = nL.h("46KnFiFF/3o55rhV+rpT4uQWW+/E+0To+if3njydEaGuiXNQOJn5N17kwpVVew==", -1838897497);
        aZE = nL.h("9+iBTx/ROmasQhmH7lp2X/wJ6EIcuqZySDIF2BwZpqXPtltWzb2FQ53a", 73605006);
        aZF = nL.h("MF6Npg1PS/aaW5Jt+r5zAnchSyfbMB1pg3BKglIo1YGN8b4b3BsjSRmtvWQy", 1475716669);
        aZG = nL.h("chJSB5MsPlDbS7zEpt9mEwJ4t79A3RR2Di3n/1yiI3PlSl2+QqxyEQtgVRz1QqI=", 1991475);
        aZH = nL.h("xygytZdHQqghrShRoTlCG8b36idTBANyySWgEQ9NjLB+yEs192m8LAv0fBM=", -1035162013);
        aZI = nL.h("3EQOeVPg/JrN8O0kspXSLek/BUED/tPslMhkFD9WzoLLuYsp1ydi9vYdFT4jtA==", 496698044);
        aZJ = nL.h("n3Ueb1qIrEwuxn2iFsKlMAt+hdxJ92kBl2GS0odmHlef2dt0+mixEiw8WDE33A==", -376977388);
        aZK = nL.h("wj2hxCkGSkD34DA4wAtXfNtB9bFw2UGvyZ2lvjKkczmJbjSvGsmNTW6XEgKPw27/", -145223717);
        aZL = nL.h("xXS/BBh7y0DbA5E8JtFhEJepMpWONppEBpjN053QpsSyh6OkrMf8lHL7xbvGASr6I+lX7MEL7wZ08MXV", 1882577182);
        aZM = nL.h("QofeE2y4lmMe0hpXzjSR7kx4qjwVjyQbU4etqYeXoah1VAxVlWaaxC8GOhQtQ2XbJwyrzxRvGBfEmVKFKw==", 871281973);
        aZN = nL.h("AYJEUDNtqeUoOwXgW2nsvzmr7CCILcHiA9W1CnnR+yt8bJKPZOcecOsZmIFIniw=", 142794280);
        aZO = nL.h("14aU7AR9LbKIUa+Zl4gg7hqMHcIavqCHrzSK+0dXydbslHjq0UTgqjNeOHQPdbJpLA==", 385455330);
        aZP = nL.h("wueqHFVVkSZ+K6hBnEeTWfQoOZHWJlvvV1NydfrlT6Ks77fSrHR9a1jTeLX1Ph8wYA1i3f7/iw==", -1538248582);
        aZQ = nL.h("gKU8FaiCAmECIkeKAyoY1r+V6+FjKz1R1r0NyK39wDvWumLAxecdwba3LIYTWKEjwpaESCeg", -1761306737);
        aZR = nL.h("sJFLOt5aEgy+dO8K/YmhykkJvvFkb8aLPxkes2MFUv6IUz4A3CYNv+g=", 989790684);
        aZS = nL.h("j4woGWOtSTJvjCW9YPn0mHGTuXiH+jOl4Wr8eGxhzGhx0P68tpQ=", 134490214);
        aZT = nL.h("n7UruMO67tXaj//UuzaVCaW3fxGLOL2Dxr0WQj3CF89wft5gPVt28g==", 151501832);
        aZU = nL.h("Iln+gUxtrrkENtXdDHU+jXC+DeGhTMek6DUZRY4lNLLOLrAQ1x6aA19JyS0/Y0eLbPoq+Y0=", 1661910912);
        aZV = nL.h("VTuXu0ubDohEqoMXJkMX5UlUCMFUlZtenOsbXTVUJ8MwPDaGXZBBvnX+mCVhjThb9OI=", -1994448833);
        aZW = nL.h("O5CMhtVPxzJdPpDYjZdihvw0ArTE+k+he4tMaWTRtnXir5PWpaD7eoItBx4rRufmJctnX6ME", 547570091);
        aZX = nL.h("pCAOFIE0KaXI4IBjhgIQCtgNDXHXfiyqTAPGNruuptfXDhhv7ZlkB8EqSrBrRC9T8C7/MQ==", -1523805157);
        aZY = nL.h("bYDOl6POo0qESqonj8MlpQLEBkYWnsOQfEEKyDV/V45x6Bo=", -783068382);
        aZZ = nL.h("r4hgEfCjCv/sXAegyFlPflo7MRbBOHaCwYzyd6qoztpUyWEpMq87", -89548148);
        baa = nL.h("0ur0NUM=", 1329706870);
        bab = nL.h("nZv0yw==", 1007139765);
        bac = nL.h("VZ1IbhZcXU7XyJky6bAmPR2eswBpOtkQCD7HEAYnJZLKZw==", 872132015);
        bad = nL.h("v37W", 164042805);
        bae = nL.h("SKasZA==", 128239611);
        baf = nL.h("oXv3nlqFeJiBo872NyBwtGa61lugeEl3UV8cwkhdYkg10Nev", 2115188653);
        bag = nL.h("2lkBf+UG", 1786630396);
        bah = nL.h("kTx7HWxpZnfbWBx+Eyc2LDKfTZp57pG6KSecaHLfVIsFrA==", 590544347);
        bai = nL.h("VyW6GklYVfEb9T6r9cZJo2TN1DSk+vlHg04CX2Pybb8BR0ES4yG4j5XMmQ==", 1897543887);
        baj = nL.h("qxX8dkYTYXDoqXH/4iMLOdRwSccF2U2d0kWjl2Prrpgcy7KoP7tq/4qk/b9i", 844115755);
        bak = nL.h("TyPaKPqNjrHo+E6QG0lG5FTngegQPhhzCnEMInVtWkw=", -450134971);
        bal = nL.h("WoJi7/Rjj3UTxApvRAHfO5RCHq93Paqeau+wKiELO18jNw==", 1819540510);
        bam = nL.h("zaeae/c=", 1089633429);
        ban = nL.h("MRlOG5dJ9HN+4uUXcDwN4LctnqJGy42jpDRedFuISTpxxoARIDSLNpMMlg==", -959635220);
        bao = nL.h("7qknuFyq3RBtSl7fxzWmoRpraFpGMKuVkU6IUpbv+/Uv3sCArdwzWkztwg==", -1660890647);
        bap = nL.h("kpXKrq7OoQfCFwvmXAc750mUD59aUG9jDe8qQIACIxiQ6dMPuHyKSgIgqP8QnxjoOOAI", -1469873286);
        baq = nL.h("OMpYVekAUzExq4YkRE3GtA3GG5AJgVdHT4tMfKxyU8UYtA==", -2008823497);
        bas = nL.h("KPo82Jw+w7a6VPbW4ShXdGMSw1/Xe2BA3Q==", -1866215967);
        bat = nL.h("Jvfi54vUXJYJUnEHd1DtSiusER/lqdI7pHEJ3RtKrlcGwPw=", -631885574);
        bau = nL.h("BgpAb2qo+d/QcLE9lvb6Goz7JTiHWqsJS+5APhwIyRcq6PoTRrU=", -544883592);
        bav = nL.h("fQ==", -2089059888);
        baw = nL.h("8Q==", 850778424);
        bax = nL.h("PQ==", -142126098);
        bay = nL.h("KLml", 1512021018);
        baz = nL.h("0seazn0=", -1451900241);
        baA = nL.h("W31fOxU=", -744313994);
        baB = nL.h("CQmc1JmPz9fvXW7TR9gASu4D/uQ6XCkZ3bZTkXHtY0TBccnIGvQj", 184335737);
        baC = nL.h("fer51mKDfSTnaqxu1llhBoVmM8CyLgnjfivg0dq67kh9oQU=", 1156342588);
        baD = nL.h("cPpU0gNEQ7vNLw==", -1701804517);
        baE = nL.h("xEGhUTDNech1SQg9", -1684785210);
        baF = nL.h("zqzhk80k2I2CfIis", 938014375);
        baG = nL.h("pWzzxcbAFjaDtaYPb3I9q3y0kRPznW7x7yb9G/CC8DaZnwQJFt47QESo6cS4RgGsqcmto8V4tDbp6w==", 1923382853);
        baH = nL.h("Z/KOskjTez1dyA==", 587394968);
        baI = nL.h("B4dfpd/BPhap", 620989447);
        baJ = nL.h("03i+WT+hM46hLfdUqoXvoaUtRrNlSPYfdRc1nck6nTQdBYp/HhL8b/E=", -1424823796);
        baK = nL.h("WVWC/dJ8xL418dfZsu7BENF/xoSoXbR8BXyzlxfLrqkN2U1BeTuT", -2001886960);
        baL = nL.h("Eh0wQcqNRyytevVi/VB4dZKVOVhYqyruKLGBuC8beI5d", -181804147);
        baM = nL.h("mZMX1nuK", 2028345714);
        baN = nL.h("ef9NMEpP99g//lpUEviJjJqFsg9OHhy1X+0/eOUvmQl2vPVgYZ8Dy8o=", 1257749480);
        baO = nL.h("m2U72qc4U65DDgk4dp4p41Fim5YoksAERWz6iVHuE5qgIKoWee0=", 1607167226);
        baP = nL.h("nYckmsgVjM4m7auP11uz308NIM85pOsPCsGu7CLRKA==", -1638490861);
        baQ = nL.h("1IV+X3BlYl7gobobFf17V74ne6Ki5rj6s3x9T/cItqXpnJdi", 77099431);
        baR = nL.h("M4WhvlYmglckRQ+EjF/DY/cBsg7CK9pQKEtjmORYB3Br+bzuSA==", 1023607872);
        baS = nL.h("3nwi7jwWzfeJApXiDNGYSI1KBd8+mgp2S5HURllH3pyNhu5BoJc=", -558136186);
        baT = nL.h("HuQrDXn1qrzmNi5+Rcw4d4Si456Z898dlgjeJuA9k20BdZ0=", 254982605);
        baU = nL.h("NdZbRjgbrBAGpikKBETBXCTiYMT7uOb944DqJOVOcSzZ", 331883736);
        baV = nL.h("tZ2rjsO9Ur7l0ejjiCsH3ajw6OIY3uIY2dMn1i7Z80e2qBFWFhwd4giwEmNLBMnTq1M=", 2079341507);
        baW = nL.h("ur2D8E2zb+xKFgI+eHF9KWjs17WVCBqwrFAPKlld4tbiz8tCMOH1UTVXF6SjEAfD4w==", -889521773);
        baX = nL.h("UXftbELN1mYlQqFf2ucSftBzGPjIv1K7KFeKo+hIwEMo73wX+tHKP1OLSFIh", 1411144157);
        baY = nL.h("UbqhvwKFkSOZMv5QsO25v4moZKaBNaMHlZkUVL78J7NPsNFKeYpDHpcrZwZIzdE=", 225139388);
        baZ = nL.h("wzOlnRJx6I4l1vwzw1j3WBmapTjja2RVqEQ4GlfggMajTZje8PNTbZviuAseCw==", -1206392419);
        bba = nL.h("6/8wi0fPAT+V9GwF1y5PZtn2qsmPF2CnA3+YRHl/o9dVu37f5ZMLTTHAFs8=", -1016451401);
        bbb = nL.h("V/Y//6u9y1yoh6bsyz/QD7G/6enXpoggv92G5NQdrBBhYmb/cI56CWbHObMh2hggKU8=", -761136734);
        bbc = nL.h("WxpdEN9Axt/+4TgGQabp9YfJVMeuPtqP3VKtvtleSILTf8pIF9nOaHG+K2p2H8BDiAGGgRqjh5vjy0gc7g==", 243108595);
        bbd = nL.h("Ty8jrIsNuZJO9x8nuMfpkrV2aaD5L5fNft5tmRB1l+NqJI5zbHSnKfeWEgo97syEJg==", 5306579);
        bbe = nL.h("JdgYeGlmGtSv2gFX9xQEoYKp9DmI8WJw7MtOwB8m0Gcw17LyUo+ERhsQ", 1611088118);
        bbf = nL.h("RGkFCZB2/xcN4eo/Ri1WNpr71Y4/cG4t8U77l2PBBIKrd7MKqcYcN18+3PRo9HGFtbIRR1X8", -1547958114);
        bbg = nL.h("rJAha7fRK5++FxSHBy2Z3naN8P+7U0ZqZdJzNo7Oxy7DLvHfJA21m2TJ1xVSqw==", -368773957);
        bbh = nL.h("CrjmNdwPIjiwBnkYvRlk8X6USKDAKjojsBCKv8qDcxNTe9tr6VgBOkoeo8RVRnKSLQ==", 1594291633);
        bbi = nL.h("XIiUwnZHkHBN5Z0V+Jpuso6mZhXahTAGVZk/PU5pxlIZdLteWgd/YC6qeB3x4DJ6V2M=", -581593794);
        bbj = nL.h("aLg=", 346255742);
        bbk = nL.h("o24XxA==", -325844442);
        bbl = nL.h("hrtKlx6Z", -2105155313);
        bbm = nL.h("YjU79LbFJvtwAF254A==", -135530088);
        bbn = nL.h("XZ2gnP5KLXQt2DWPIrUnSCYuQKTB1Ku0JR/Fd+4+GwF724pcXwwG0ytYQirofIGcpcwXhHEj", -1704037802);
        bbo = nL.h("JPFHQp9J+3miJhVeE4gLmDvla+wdWPgWI46yKG4ehwEuNwwKqnd8HKP/2HIdOBLrWOvtGMI=", -421236650);
        bbp = nL.h("swqwzOzLZQ2bp4v0xnQcIU/IAVJ7UVukvo/dF3aYD6ae8/F063Kfnn7EnvwmWB9+oigMdUudPg==", -1126249065);
        bbq = nL.h("BP1LjMyQ5oCNCo+9l1yh2cLAli74NSmUBtNXIRch/wJGhglKzg46h6EeNqduMEJaoYNpgf4gIeI3TD8=", 708649628);
        bbr = nL.h("rlsKsvE5GA2HCYtqcHwUNffTptUQ0oEW29ipBK8mQq2fHG1LB9RP+UZRugCL6+/e15ir3fu/", 24970317);
        bbs = nL.h("MDHllCed/ZHqyzGXTfQR4dfVFpFEfXRVaCsKcbde4/PkHiLIUg==", -1226051824);
        bbt = nL.h("Gqy82u/VJqJhKgcHmhNYj1IutZ1VVmVFEPljdTzizsS96S+gY5eu", 1771639514);
        bbu = nL.h("aJ50tXncg3rXlzB8SQDpoCOgLAvKH4enmqsZ6rxwgloDFIbuTOupjk+n+tJYvg6W", 1744715371);
        bbv = nL.h("BrYy6NqaKnnRr0mhy6XXsG/GQWiNBAlrfkySglJFU+zt3wH0ZrCj7A==", -1348609752);
        bbw = nL.h("EZxfVB0c2DTxtcAJ/CTINNkXtw7LICzF9o+8C6PHDOKq1Aww3EbImO2u", 901077148);
        bbx = nL.h("694TIHXqs2nVgZhFP9FhMDVOuUibDEuJH671He2K1YnPKIxPievZSCe1BxVqJQ==", 1067647891);
        bby = nL.h("e080LZBDLF7AlFQDcN9JHZHItLWWELLCLLC902grIhG304QD3QvVHpK+O7T1ko1w", -258587150);
        bbz = nL.h("AJ5nt2L+BCHBFwVBMpXaUPMgqE5OWyELKI1dbnoud2Al5Cx27NrU/pu/SLg4bQJr/fwo", 1564780992);
        bbA = nL.h("mwqOQXn1BK9CQ/nQH8edY8WoRrREd6Su6F4nGBKMCi8ksJVZUr5WyuLo5fsegL8XviF0eSg=", -1816365736);
        bbB = nL.h("LCkNF+B1BVHJ3Q1JCIPSrtPSiHRCTOQViZelARevWQTHMW6ECP05O9JTL+BVuRTq+A==", -11745989);
        bbC = nL.h("8kcks0UPemVgjCYFLZENKmcHIs2BnavNQwhAvM70M964Pv9giUk487SL", 2021278328);
        bbD = nL.h("aroFNlF63pvrJamIqnZoQQW/FgBfigKo/VfDAn2kX0mrIsr4N3UbR6YZqaK9eZMv", 1052537566);
        bbE = nL.h("+E16RihrWpkIovag7ExKoECEI55IztrLzCOndzyeqTE6DHabM39KqPye74vOqrI=", 1688456564);
        bbF = nL.h("YXZzf/056eJcUeg0UcrKHNyOFLTnqs4qdzPe8ro8VSUDsD1TUJCddhOP", 327426297);
        bbG = nL.h("PyXeaAxQ5WOrd2pImoQHIVjoqh975KkYrhWpfvIIfHZt+Z4hn7GHRA==", 1769001632);
        bbH = nL.h("t4F9qdGdJn0EQkCUXJCJfNhaZgsk0r2+4CuJq20jSJrDArLxWpU=", -396290985);
        bbI = nL.h("uHXP3y1etQqcpCfAITs9womRzPgDtrMs7Z1MUixn8lElGDC0ec/O", -976387278);
        bbJ = nL.h("40cjvPUbr0YdcQemTzwPp57l9eU1W3aBM+Lm6WOtdus=", -620507746);
        bbK = nL.h("hPqWEGQpho3nN/q3ZbNzFGKc8dFxDC8+rtZRIxNraAX9reySVEXPCPM=", -833833828);
        bbL = nL.h("tIn6H4mtD31OPh3pT4ATLISp5E6zgFTSZBTL3lv/8uLutg==", -1142812184);
        bbM = nL.h("4rx0vu20z72QBq0qRQrF9Ckt/PObkgS8Tdo0zBpHITZXWuG60wLGRpFDGw==", -2133692821);
        bbN = nL.h("i3BcwokxLjrAIxQXx1KUXjE/DpFZKNQkN7X3CtjVsAbyMg==", 2080408094);
        bbO = nL.h("QOchMkyYVnOu+K15cx3sqDM1xMr9FNgHHXlQb9+J5tgG", 1415118354);
        bbP = nL.h("s+RAalyOMIo9oX+CncdC5nqT2Reh7HPZ3SFAl5gjpW3zUNJdtA==", -1348046147);
        bbQ = nL.h("pnqNW8tXZkUYd3tNwuSVieaIhKzQTmIMXLYNh0gzipGxycw/iRL+Yw4vRRKs", -2076250780);
        bbR = nL.h("Mhzj5wfXzavcrwJ7pBBPJVWRwdr1Z0cn1dMWKEybudgGIJnsNJX6myM=", 1696607684);
        bbS = nL.h("k0/CCt35SRwpMm08NEhPRWFwdV4u/9Dr/3QjFwAo7jgRQkx1qRuL0mQ=", -367773133);
        bbT = nL.h("X+Bw+jCpw7K9D3pi2wn8smPzg6ovMJhwHkpH5sngBZV9fkvf", 170476416);
        bbU = nL.h("uodiXwnxwFNdzNjAyQQz3JIypEnQa5q2th4rdWyj5P5HperL", 1053726410);
        bbV = nL.h("cX9wXAn5vxWplTuA0CCE9G6MCADh9cWlyg==", -536176470);
        bbW = nL.h("mIBGFuO5vOMQ/IunONFM7gILjcfBJhxEf8B4igNTZl+5nKn8R7eoOg==", -489773471);
        bbX = nL.h("fs/5x2PsFj40iaJfA34Kks18Qah25jprQk4XmnN7yVZDOCKDg0fc1rsR+KE=", -1329959765);
        bbY = nL.h("qKmisq9LswHAItWfoTjoa0+gJw==", 1061044837);
        bbZ = nL.h("4ClvkgNyUYNFGfvVh75WE6Sk9ca4ZMEb5KboGY1Dt9XN+hbU", 457953280);
        bca = nL.h("wAc9lrFqakJezN6P/9ojF1s0LIaoYpGFW6pZ4Sp10GlgGO4Hsjq0", 1908183455);
        bcb = nL.h("fvQ240DJ80P0ywZpITYIfylbgUChIK0x3nMYH5JTWARTNrprmw4=", -21561432);
        bcc = nL.h("xjgpTlqp", 1539531802);
        bcd = nL.h("Yo+gvwfLu/1P", -967708356);
        bce = nL.h("KzzSprdFtb1lK7/QM7rBUiUw7W2gfHElGvIum9E0jIQ0T7iA0HoNjQkZDWFxXwI=", -1867189449);
        bcf = nL.h("B/PAHkSAbpnXL0SGm6jguRL9B8tvs+eEpxDz+G8Ke0GdTS07O02AjLw=", -307796168);
        bcg = nL.h("OM3UnorwgH8/rlqGrbyVSBeYmN2o1BfyqpUTHj6j4j4U7cvLEXXkNbU=", -1017713446);
        bch = nL.h("/Hpow6VIYAQ=", -1754112129);
        bci = nL.h("VlAHXA==", 1755570927);
        bcj = nL.h("8d2iJ7Wbzx/yIhVqWJcJhmOZzn31mM9++yCsAdpavHGwCQJaU81dJaof5hG1r6U=", 1040904436);
        bck = nL.h("n8xLlxmMyUjL098LFF7KAv6CH8UVBwlYHMwpQLhy7qFjTBL160k=", -1920446591);
        bcl = nL.h("5LWPsh+uoROHR/PrgcZDWMgEY9RIsQ+x/mKSkefDioIr94/HLA==", 1588678589);
        bcm = nL.h("orkiRMp+kAoR6GGbv+6YcYA0daapfhpw6tW/jX2a1FhlCiMgiOKaBOw=", 80612423);
        bcn = nL.h("RRJNKw==", 481661468);
        bco = nL.h("Otfa45zGpUbZa4uy1nsY09UQFwx8Owaoi21PV5baPuAXd6UUKyDa1X0=", 945632301);
        bcp = nL.h("7qUn9+uB", -1291346045);
        bcq = nL.h("Hthi67Loop0nxNlQxS10WNSCLpy+YkLSMqnfuiULAObXBg==", -1601715500);
        bcr = nL.h("eREFNRSNQ+4=", 1565575646);
        bcs = nL.h("HrJUpA==", 163671660);
        bct = nL.h("+2tqYgX7yHLHDJqEcSBwRSsGbTVI9eEd5XaFdpoAnAGT21GrUb4P/2IeFpj5tykS", -345551662);
        bcu = nL.h("JDPUSZh2VkGyLsLlvZQQKkC+VAJCcy8Fa6QXg04RY7XUq0FvKU2Eui+sYZfX", -2115013859);
        bcv = nL.h("hcTnl4yZfmWzk3Dur7WRNRICaebaOikb2bAEu/1T9Ibfi7PkgPnjnMXSt+1Z", 9160326);
        bcw = nL.h("A587oqKQNkpM4+NEZfi0", -1021063163);
        bcx = nL.h("zC+pBPibM+uGQc1JZj/lXKa2fATLmg==", 1186457695);
        bcy = nL.h("896aKAQLfVuJ6Q8Uch1GXJWUtooS8RNe5tjTS6LdPw==", -2122756255);
        bcz = nL.h("hLEJE9hIP6RKgFwC7MfgOjTPhT6nGLWBxbq2r7mXgaNTzTo=", 1667897971);
        bcA = nL.h("t1NwZjLcUN0bYxcy6U1w3fTR8ScHuEV5oDvIznt+5k3v", -1861422811);
        bcB = nL.h("qGNurF/WAjns", 738794277);
        bcC = nL.h("XCUcr6xt6Zo/NrkNk9eTsbaH6dizKdcMRg+vjDX+JpXiRw==", -969274406);
        bcD = nL.h("wyhKs/EVltL/S6DJi01buDCJmY3QFVmOSn7b3Vk7j/XBYzRPx8Sp", -478908012);
        bcE = nL.h("7o49A6gQNNE=", 314704591);
        bcF = nL.h("K5Jg9Q==", 50625151);
        bcG = nL.h("lYWX", -829687135);
        bcH = nL.h("nA==", -963477665);
        bcI = nL.h("GYSiRRs/Q+3Fh/ZJ5YhF2dogoAhLBTBE", 1597974702);
        bcJ = nL.h("I4uY8LQ=", 1076433978);
        bcK = nL.h("EvxleQ==", -1634823488);
        bcL = nL.h("g0zw1DF9cbxYqdNF5hd/JfhqqY/rGkrXkxRsqkFxbIDfWfLG6Hav", 345004109);
        bcM = nL.h("zC6+gmn0wuUven955iwQ7VkBWSMQ2w==", 2118809265);
        bcN = nL.h("p/7AnjjCVdHpjhgIw1ffOscp54CDOARylsbFHkOIYm9LP6Q1KNOTwMH/thA=", 1977403835);
        bcO = nL.h("CZvq6enI", -1057633919);
        bcP = nL.h("khfpaF31+mly0HuJ7RnYTht4W0KspJPqNWECA1eOOIU56WU=", -709526508);
        bcQ = nL.h("nfZVQsM1xtt8m9ExkcRx3+nx2KZnY+BJEJIR7GuuXDSGYC8=", -2127732734);
        bcR = nL.h("WacnTi/Ko8L7Ci+fqk2/XXpjf+W/kzgdUJR1zX6I", -32393998);
        bcS = nL.h("i6YmKzxFFCWtlgL3oQSp62yMMtohY5slD9ZLX7Vf2RETRIoz8A==", 2095470755);
        bcT = nL.h("15mzoPTU8xzQx496w12PCcCj0TcMi84Lv2SmfqyjWnTeHz9Jcw==", -1095009974);
        bcU = nL.h("dvrNqN/8gYzzW7kIXXa//WqKlrT95PdJdclmVl9B", -2137276753);
        bcV = nL.h("rGGnYNM0SGo/Z4vqhPBsluVx3UOm2R3utIOz9pHcs4U=", 2120059156);
        bcW = nL.h("+Fkn4gY=", 1652734755);
        bcX = nL.h("dA==", 1887198366);
        bcY = nL.h("vdJZZ58VWw==", 1554765632);
        bcZ = nL.h("6rAFIg==", -2050455919);
        bda = nL.h("O/8Ogg==", 1098184842);
        bdb = nL.h("TadcKI2PJ/r1ijx3RS51ULlK0PW26iUpmfp+oKadpQ==", 685095651);
        bdc = nL.h("62yqRRyb", 1250681413);
        bdd = nL.h("5u2pWNSXs3gaFiCNOhhPMsA5jzfDgNqj+Df9TSYkdA==", -1331783966);
        bde = nL.h("MHi7wzvwZ2rK5zIBZADjWMgVFX/3l1RCJHwh6NG4", 330306312);
        bdf = nL.h("fITml2gk+My+7MrdYoDLewqhbsa1HoqpP8O8KeuyV7Q=", 1737449086);
        bdg = nL.h("HpHeUbu1DvzO0J+EBKUzh6xBKzp2sG3WuuZUfO38/0rGShxY84PKk7+h/kgMbCvHjd0i", 1164001857);
        bdh = nL.h("QnrMFgWZsWbmPKvZE4bughIXx+slQ32/Q5cYVAbRVtPaOpJr", 2077054241);
        bdi = nL.h("G6iXsbVgoI5Wh7xzlieTuiqrNyl2bVI79IL7KBXZRdmfcUjYalQ=", 1911855783);
        bdj = nL.h("4DkrwanI1btEcUL3YmCL29+uoHoYr3RNA/uJBR5CzoyzqSxiQOSO3hlzPg==", 383042654);
        bdk = nL.h("2UySCBYM3iTlfSU4em6w0cHggHSm3jPEYQn0LSwCxCwJ3q4=", 1641081647);
        bdl = nL.h("t4lS8qj39QDrXSTm54WywqpzRIYtxFIJSR2sB4fR9/dOjIP5ac3krLmyIiHqvL7Dig==", -690335317);
        bdm = nL.h("Uo5g4AUiGoLzXTzFEsABUbhNr62wvDFW99qnk+Hw", -10571832);
        bdn = nL.h("9QqpcyGxFGSqqx/RS2+cC8WSYBA3Wjhiq7pxuDv5ZicsqoqIBoi5fXpbyiS0uJPFQ4wV", -2072698612);
        bdo = nL.h("nXxDXMAmhXlJ84PIO65B2PBIVtHZpkH+xJasA2cTokCtPlvmEYYg", -1224519714);
        bdp = nL.h("08AyKIOeHinXCDmTjlbQqIZvevqpxGuKh1381zX6jfFbTsKbp2lM9gQ=", -1035826506);
        bdq = nL.h("S3Hf1wOuc8gvA+pWdH15vGyDe/dcmZKzsJ3kq5n9eLJKLGNlquPO", -1031802042);
        bdr = nL.h("uC9DSh5NvAVE1Y6QdciNqWevumWKYOrmmU1W3MqljP4Wnw==", 808575943);
        bds = nL.h("v/9WBENKGgLZYzfPXMkoaLBZuhKd1z4WqawI9vA+EvhZ8OEs1XO7", 1574795183);
        bdt = nL.h("uLBwiKCZipEjX7CXujlTRG2vzCrma5oDZwGrWACTilvddA==", -998026151);
        bdu = nL.h("L6F8Eid8gHcmp9Sbke1bXjgbXi/MBHKhd97Y7Iqn", -2129336583);
        bdv = nL.h("jHMilnqZ+bomILwqMXsBmAKxbPlkzq6rrO7MKvnQ6eY7Ve0lkA==", 730107988);
        bdw = nL.h("KekfmlXrP3Ow8+bBMhwSyNCgdF+s6fWI51f51jNRnsGYwkoqm8rx", -2023389685);
        bdx = nL.h("BVaMCoLcM0kFlplCmB5xsKlxcZwF73Q+4jsgL0raf/173BM9t+gq191EKiGMyJNB5NA=", 1125524228);
        bdy = nL.h("/R/bgraXM5Eu07wHlyt5IbNrBnmhQTPHfi8PAFPZYe7XMDe9if7LAUWDDkcVTGY=", -752889321);
        bdz = nL.h("FLaPwdsuWSGKQRKci08x4xA6IwL8PppqVZO/IxbdX70jJ68Dk57yrw==", 260636387);
        bdA = nL.h("Xtl0DF1xLz9EAxeesPypOhDExyCUAdgWQg6HitDSHG9zWTzI", -140011157);
        bdB = nL.h("sxIB7JLd", 1122550332);
        bdC = nL.h("JlXVql+O7P4TBE8aUso5eJLRAS5YSSMH7M8anW1EWhlWb+PA1bhPLQ==", -54161499);
        bdD = nL.h("s6ckgzzp76JzSjpHafxDw80bZuB25x0zFqBzmDWUixWrVOhHa+OKPYYhZAycRA==", 648019458);
        bdE = nL.h("jpG56+nDpwFFhmNAOhpKcA==", 303300994);
        bdF = nL.h("wkmeDv5twKXPY5acLXDwpMpQJFLOUutf9T5snjUVpnrpKweSc/ufnBcfkCWVXRygiFc=", -1818058807);
        bdG = nL.h("IT6+rJyI8A==", 563922966);
        bdH = nL.h("u9WxIjwkhV3GH+XL2WxGfSSImuC0Pc/96rrq4xRcJ0UKPGHM7AEhxQ==", -817553561);
        bdI = nL.h("MTmOm6uzGJQ=", -255653924);
        bdJ = nL.h("tceu95kvugYkOyZMEkEdkmzc8HLGyM8tpXXTksBn/O2JZszbswGzA7U=", 1811309226);
        bdK = nL.h("koy2GC0=", 518964986);
        bdL = nL.h("qolhC043zhbg0xw77fpOA3HL+eprlE/i6KGVVgRUo1e2cdjA/8E=", -201279048);
        bdM = nL.h("rg==", -988401343);
        bdN = nL.h("hnlsiNWzDN1bgKq04IjZt4xoGyzjI+AVcOdB/TTViH+GFhC/sRzDc5nrAn2/3aM=", 130473450);
        bdO = nL.h("ecF/lkEUVne40dLzThdq7D9xR1hHtCfb4GFZPlv7CCOdCw29YZtUXNKo+Yqylm9nKjcp", -1255344507);
        bdP = nL.h("2I5FZX/qF2wu0oLAGnF3n9UDqVrBr4l60JLZFaNi/wFEHZcvTw==", 584262113);
        bdQ = nL.h("AAanEzhs4/vfPVQ0zzMYSacWIEWqQxom5vy0JiW5f+924VLdaUhToSjO", 1141861426);
        bdR = nL.h("kae/+SBfJ+2GPEgw9nmIw5ieTUm4PrWZo2aDiFWci1G2VM3Q6QmwcCHj7Q==", 1232409574);
        bdS = nL.h("jmIrDn7zVe8=", 2000587267);
        bdT = nL.h("1YZzTOpcQBnHo+Bk1DpQdCRCnwOq75/Jq7zjH1FIPujsVJ8+Mwn7", -1418290675);
        bdU = nL.h("QIiKDH5f5hdjlQO4ne6RaVsyKymzkMcYg+RoYunczj68c9E=", 1950260586);
        bdV = nL.h("fiTVKg==", 1615561061);
        bdW = nL.h("3LkKFSomzg==", -1925290555);
        bdX = nL.h("4x6M0J0=", -2088812621);
        bdY = nL.h("V+VghiyyEdDL", 1507228113);
        bdZ = nL.h("O6gvYMTjD4QLiD9CK5QGkKqUvwrWYr30ugWpZd3wSujAuYCFbw72", -1443950652);
        bea = nL.h("prDRpf7n/pfa9C5DH+1ojH2CNockGplmny7yAz+M+88q0djRp6Jfi4M51eOk", 175120731);
        beb = nL.h("ZGip8Zh5YQYMKNYT1psjQi/cJGia6JM3B9nVB8uGfyrXQcBVKmyc", -163102149);
        bec = nL.h("VT1bndRP6uS+L791yxgn0w==", 1969053575);
        aUN = false;
        try {
            aUN = World.class.getMethod(bec, Location.class, Vector.class, Double.TYPE) != null;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

