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
import com.sheldera.nexusnpc.api.event.NPCTeleportEvent;
import com.sheldera.nexusnpc.api.event.PlayerCloneNPCEvent;
import com.sheldera.nexusnpc.api.event.PlayerCreateNPCEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.expr.CompiledExpression;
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
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.bukkit.Art;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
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
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Damageable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Zombie;
import org.bukkit.entity.Horse.Color;
import org.bukkit.entity.Horse.Style;
import org.bukkit.entity.Ocelot.Type;
import org.bukkit.entity.Wolf.Variant;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

@Requirements(
   kQ = true,
   kP = true
)
public class gD {
   private final gM aUI;
   private final hd aUJ;
   private final jW aUK;
   private final TemplateRegistry aUL;
   private final NPCRegistry aUM;
   private static boolean aUN = false;

   public gD(gh var1) {
      this.aUJ = var1.pa();
      this.aUK = var1.pd();
      this.aUL = var1.io();
      this.aUM = var1.ip();
      this.aUI = new gM(this.aUJ);
   }

   @Command(
      km = {"npc"},
      kv = "activationrange [range]",
      kn = "",
      ks = {"activationrange"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.activationrange"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) Integer var4) {
      if (var4 == null) {
         var3.mU().c(NPC$Metadata.ACTIVATION_RANGE);
      } else {
         var3.mU().c(NPC$Metadata.ACTIVATION_RANGE, var4);
      }

      Messaging.b(var2, aUO, var4);
   }

   @Command(
      km = {"npc"},
      kv = "age [age] (-l(ock))",
      kn = "",
      ko = "l",
      ks = {"age"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.age"
   )
   public void e(CommandContext var1, CommandSender var2, NPC var3) {
      if (var3.nv() && (var3.jw() instanceof Ageable || var3.jw() instanceof Zombie || var3.jw().getType().name().equals(aUP))) {
         Age var4 = var3.l(Age.class);
         boolean var5 = var1.a('l');
         if (var5) {
            Messaging.b(var2, var4.toggle() ? aUR : aUS);
         }

         if (var1.ky() <= 1) {
            if (!var5) {
               var4.describe(var2);
            }
         } else {
            int var6 = 0;

            try {
               var6 = var1.D(1);
               if (var6 > 0) {
                  throw new CommandException(aUT);
               }

               Messaging.b(var2, aUU, var3.jx(), var6);
            } catch (NumberFormatException var8) {
               if (var1.getString(1).equalsIgnoreCase(aUV)) {
                  var6 = -24000;
                  Messaging.b(var2, aUW, var3.jx());
               } else {
                  if (!var1.getString(1).equalsIgnoreCase(aUXX)) {
                     throw new CommandException(aUT);
                  }

                  var6 = 0;
                  Messaging.b(var2, aUY, var3.jx());
               }
            }

            var4.setAge(var6);
         }
      } else {
         throw new CommandException(aUQ, var3.jx());
      }
   }

   @Command(
      km = {"npc"},
      kv = "aggressive [true|false] (-t(emporary))",
      kn = "",
      ko = "t",
      ks = {"aggressive"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.aggressive"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) Boolean var4) {
      boolean var5 = var4 != null ? var4 : !var3.mU().a(NPC$Metadata.AGGRESSIVE, false);
      if (var1.a('t')) {
         var3.mU().b(NPC$Metadata.AGGRESSIVE, var4);
      } else {
         var3.mU().c(NPC$Metadata.AGGRESSIVE, var5);
      }

      lc.setAggressive(var3.jw(), var5);
   }

   @Command(
      km = {"npc"},
      kv = "ai (true|false)",
      kn = "",
      ks = {"ai"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.ai"
   )
   public void b(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) Boolean var4) {
      boolean var5 = var4 == null ? !var3.ny() : var4;
      var3.ad(var5);
      Messaging.b(var2, var5 ? aUZ : aVa);
   }

   @Command(
      km = {"npc"},
      kv = "anchor (--save [name]|--assume [name]|--remove [name]) (-a) (-c)",
      kn = "",
      ko = "ac",
      ks = {"anchor"},
      kr = 1,
      kq = 3,
      fO = "nexusnpc.npc.anchor"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"save"}) String var4,
      @Flag(kL = {"assume"}) String var5,
      @Flag(kL = {"remove"}) String var6
   ) {
      Anchors var7 = var3.l(Anchors.class);
      if (var4 != null) {
         if (var4.isEmpty()) {
            throw new CommandException(aVb);
         }

         if (var1.kC() == null) {
            throw new ServerCommandException();
         }

         if (var1.a('c')) {
            if (!var7.addAnchor(var4, var1.kD())) {
               throw new CommandException(aVd, var4);
            }

            Messaging.b(var2, aVc);
         } else {
            if (!var7.addAnchor(var4, var1.kC())) {
               throw new CommandException(aVd, var4);
            }

            Messaging.b(var2, aVc);
         }
      } else if (var5 != null) {
         if (var5.isEmpty()) {
            throw new CommandException(aVb);
         }

         kR var8 = var7.getAnchor(var5);
         if (var8 == null) {
            throw new CommandException(aVe, var5);
         }

         var3.a(var8.getLocation(), TeleportCause.COMMAND);
      } else if (var6 != null) {
         if (var6.isEmpty()) {
            throw new CommandException(aVb);
         }

         if (!var7.removeAnchor(var7.getAnchor(var6))) {
            throw new CommandException(aVe, var6);
         }

         Messaging.b(var2, aVf);
      } else if (!var1.a('a')) {
         Paginator var12 = new Paginator().S(aVg).ae(var2 instanceof ConsoleCommandSender);
         var12.addLine(aVh);

         for (int var9 = 0; var9 < var7.getAnchors().size(); var9++) {
            if (var7.getAnchors().get(var9).sA()) {
               String var10 = var9
                  + aVi
                  + var7.getAnchors().get(var9).jx()
                  + aVj
                  + var7.getAnchors().get(var9).getLocation().getWorld().getName()
                  + aVk
                  + var7.getAnchors().get(var9).getLocation().getBlockX()
                  + aVl
                  + var7.getAnchors().get(var9).getLocation().getBlockY()
                  + aVl
                  + var7.getAnchors().get(var9).getLocation().getBlockZ();
               var12.addLine(var10);
            } else {
               String[] var14 = var7.getAnchors().get(var9).sz();
               String var11 = var9 + aVi + var7.getAnchors().get(var9).jx() + aVm + var14[0] + aVk + var14[1] + aVl + var14[2] + aVl + var14[3] + aVn;
               var12.addLine(var11);
            }
         }

         int var13 = var1.z(1, 1);
         if (!var12.sendPage(var2, var13)) {
            throw new CommandException(aVo, var13);
         }
      }

      if (var1.a('a')) {
         if (var2 instanceof ConsoleCommandSender) {
            throw new ServerCommandException();
         } else {
            var3.a(var1.kC(), TeleportCause.COMMAND);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "armorstand --visible [visible] --small [small] --marker [marker] --gravity [gravity] --arms [arms] --baseplate [baseplate] --(head|body|leftarm|leftleg|rightarm|rightleg)pose [angle x,y,z]",
      kn = "",
      ks = {"armorstand"},
      kr = 1,
      kq = 1,
      kw = {"bodypose", "leftarmpose", "rightarmpose", "leftlegpose", "rightlegpose"},
      fO = "nexusnpc.npc.armorstand"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kS = {EntityType.ARMOR_STAND}
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"visible"}) Boolean var4,
      @Flag(kL = {"small"}) Boolean var5,
      @Flag(kL = {"gravity"}) Boolean var6,
      @Flag(kL = {"arms"}) Boolean var7,
      @Flag(kL = {"marker"}) Boolean var8,
      @Flag(kL = {"baseplate"}) Boolean var9
   ) {
      ArmorStandTrait var10 = var3.l(ArmorStandTrait.class);
      if (var4 != null) {
         var10.setVisible(var4);
      }

      if (var5 != null) {
         var10.setSmall(var5);
      }

      if (var6 != null) {
         var10.setGravity(var6);
      }

      if (var8 != null) {
         var10.setMarker(var8);
      }

      if (var7 != null) {
         var10.setHasArms(var7);
      }

      if (var9 != null) {
         var10.setHasBaseplate(var9);
      }

      ArmorStand var11 = (ArmorStand)var3.jw();
      if (var1.bz(aVp)) {
         var11.setHeadPose(var1.c1(var1.bv(aVp)));
      }

      if (var1.bz(aVq)) {
         var11.setBodyPose(var1.c1(var1.bv(aVq)));
      }

      if (var1.bz(aVr)) {
         var11.setLeftArmPose(var1.c1(var1.bv(aVr)));
      }

      if (var1.bz(aVs)) {
         var11.setLeftLegPose(var1.c1(var1.bv(aVs)));
      }

      if (var1.bz(aVt)) {
         var11.setRightArmPose(var1.c1(var1.bv(aVt)));
      }

      if (var1.bz(aVu)) {
         var11.setRightLegPose(var1.c1(var1.bv(aVu)));
      }
   }

   @Command(
      km = {"npc"},
      kv = "attribute [attribute] [value]",
      kn = "",
      ks = {"attribute"},
      kr = 2,
      kq = 3,
      fO = "nexusnpc.npc.attribute"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(value = 1,kj = gE.class) String var4, @Arg(2) Double var5) {
      Attribute var6 = SpigotUtil.a(Attribute.class, var4);
      if (var6 == null) {
         Messaging.a(var2, aVv, var4);
      } else {
         AttributeTrait var7 = var3.l(AttributeTrait.class);
         if (var5 == null) {
            var7.resetToDefaultValue(var6);
            Messaging.b(var2, aVw, var4);
         } else {
            var7.setAttributeValue(var6, var5);
            Messaging.b(var2, aVx, var4, var5);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "bat --awake [awake]",
      kn = "",
      ks = {"bat"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.bat"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.BAT}
   )
   public void c(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"awake"}) Boolean var4) {
      if (var4 == null) {
         throw new CommandException();
      } else {
         var3.l(BatTrait.class).setAwake(var4);
         Messaging.b(var2, var4 ? aVy : aVz, var3.jx());
      }
   }

   @Command(
      km = {"npc"},
      kv = "behavior [file.yml]",
      kn = "",
      ks = {"behavior"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.behavior"
   )
   public void d(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) String var4) {
      if (var4 == null) {
         throw new CommandException(aVA);
      } else {
         BehaviorTrait var5 = var3.l(BehaviorTrait.class);
         File var6 = new File(NexusCoreAPI.ie(), aVB);
         File var7 = new File(var6, var4);
         if (var7.exists() && var7.getParentFile().equals(var6)) {
            var5.applyBehaviorsFromFile(var7);
            Messaging.b(var2, aVC, var3.jx(), var4);
         } else {
            throw new CommandException(aVA);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "breakblock --location [x,y,z] --radius [radius]",
      kn = "",
      ks = {"breakblock"},
      kr = 1,
      kq = 1,
      kw = {"location"},
      fO = "nexusnpc.npc.breakblock"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"radius"}) Double var4) {
      BlockBreaker$BlockBreakerConfiguration var5 = new BlockBreaker$BlockBreakerConfiguration();
      if (var4 != null) {
         var5.o(var4);
      } else if (gw.DEFAULT_BLOCK_BREAKER_RADIUS.asDouble() > 0.0) {
         var5.o(gw.DEFAULT_BLOCK_BREAKER_RADIUS.asDouble());
      }

      if (var3.jw() instanceof InventoryHolder) {
         var5.a((var1x, var2x) -> {
            Inventory var3x = ((InventoryHolder)var3.jw()).getInventory();
            Location var4x = var3.jw().getLocation();
            Collection var5x = var1x.getDrops(var2x);
            var1x.setType(Material.AIR);

            for (ItemStack var7 : var5x) {
               for (ItemStack var9 : var3x.addItem(var7).values()) {
                  var4x.getWorld().dropItemNaturally(var3.jw().getLocation(), var9);
               }
            }
         });
      }

      BlockBreaker var6 = var3.a(var1.kD().getBlock(), var5);
      var3.mW().a(StatusMapper.g(var6));
   }

   @Command(
      km = {"npc"},
      kv = "chunkload (-t(emporary))",
      kn = "",
      ks = {"chunkload", "cload"},
      kr = 1,
      kq = 1,
      ko = "t",
      fO = "nexusnpc.npc.chunkload"
   )
   public void f(CommandContext var1, CommandSender var2, NPC var3) {
      boolean var4 = !var3.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, gw.KEEP_CHUNKS_LOADED.asBoolean());
      if (var1.a('t')) {
         var3.mU().b(NPC$Metadata.KEEP_CHUNK_LOADED, var4);
      } else {
         var3.mU().c(NPC$Metadata.KEEP_CHUNK_LOADED, var4);
      }

      Messaging.b(var2, var4 ? aVD : aVE, var3.jx());
   }

   @Command(
      km = {"npc"},
      kv = "collidable --fluids [true|false]",
      kn = "",
      ks = {"collidable", "pushable"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.collidable"
   )
   public void d(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"fluids"}) Boolean var4) {
      if (var4 != null) {
         var3.mU().c(NPC$Metadata.FLUID_PUSHABLE, var4);
         Messaging.b(var2, var4 ? aVF : aVG, var3.jx());
      } else {
         var3.mU().c(NPC$Metadata.COLLIDABLE, !var3.mU().a(NPC$Metadata.COLLIDABLE, !var3.nt()));
         Messaging.b(var2, var3.mU().<Boolean>a(NPC$Metadata.COLLIDABLE) ? aVH : aVI, var3.jx());
      }
   }

   @Command(
      km = {"npc"},
      kv = "command (add [command] | execute [player UUID] [hand] | remove [id|all] | permissions [permissions] (duration) | sequential | cycle | random | forgetplayer (uuid) | clearerror [type] (name|uuid) | errormsg [type] [msg] | persistsequence [true|false] | cost [cost] (id) | expcost [cost] (id) | itemcost (id)) (-s(hift)) (-l[eft]/-r[ight]) (-p[layer] -o[p]), --cooldown --gcooldown [seconds] --delay [ticks] --permissions [perms] --n [max # of uses] --gn [max # of global uses]",
      kn = "",
      ks = {"command", "cmd"},
      kr = 1,
      ko = "sproln",
      fO = "nexusnpc.npc.command"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"permissions", "permission"}) String var4,
      @Flag(kL = {"cost"},kk = "-1") Double var5,
      @Flag(kL = {"expcost"},kk = "-1") Integer var6,
      @Flag(kL = {"cooldown"},kk = "0") Duration var7,
      @Flag(kL = {"gcooldown"},kk = "0") Duration var8,
      @Flag(kL = {"n"},kk = "-1") int var9,
      @Flag(kL = {"gn"},kk = "-1") int var10,
      @Flag(kL = {"delay"},kk = "0") Duration var11,
      @Arg(value = 1,ki = {"add", "execute", "remove", "permissions", "persistsequence", "sequential", "cycle", "random", "forgetplayer", "hideerrors", "errormessage", "clearerror", "expcost", "itemcost", "cost"}) String var12
   ) {
      CommandTrait var13 = var3.l(CommandTrait.class);
      if (var1.ky() == 1) {
         var13.describe(var2);
      } else if (var12.equalsIgnoreCase(aVJ)) {
         if (var1.ky() == 2) {
            throw new CommandUsageException();
         }

         if (var1.a('o') && !var2.hasPermission(aVK)) {
            throw new NoPermissionsException();
         }

         String var14 = var1.E(2);
         im var15 = var1.a('l') && var1.a('r') ? im.BOTH : (var1.a('l') ? im.LEFT : im.RIGHT);
         if (var1.a('s') && var15 != im.BOTH) {
            var15 = var15 == im.LEFT ? im.SHIFT_LEFT : im.SHIFT_RIGHT;
         }

         ArrayList var16 = new ArrayList();
         if (var4 != null) {
            var16.addAll(Arrays.asList(var4.split(aVL)));
         }

         if (var14.startsWith(aVM)) {
            throw new CommandException(aVN);
         }

         try {
            int var17 = var13.addCommand(
               new ip(var14, var15)
                  .j(var16)
                  .ak(var1.a('p') || var1.a('o'))
                  .aj(var1.a('o'))
                  .a(var7)
                  .r(var5)
                  .Z(var6)
                  .c(var8)
                  .aC(var9)
                  .aB(var10)
                  .b(var11)
                  .ai(var1.a('n'))
            );
            Messaging.b(var2, aVO, var14, var17);
         } catch (NumberFormatException var19) {
            throw new CommandException(aVP);
         }
      } else if (var12.equalsIgnoreCase(aVQ)) {
         if (var1.ky() < 4) {
            throw new CommandUsageException();
         }

         Object var20 = null;

         try {
            UUID var27 = UUID.fromString(var1.getString(2));
            var20 = Bukkit.getPlayer(var27);
         } catch (IllegalArgumentException var18) {
            var20 = Bukkit.getPlayer(var1.getString(2));
         }

         if (var20 == null) {
            throw new CommandException(aVR, var1.getString(2));
         }

         im var28 = lp.a(im.values(), var1.getString(3));
         if (var28 == null) {
            throw new CommandException(aVS, lp.h(im.values()));
         }

         var13.dispatch((Player)var20, var28);
      } else if (var12.equalsIgnoreCase(aVT)) {
         if (var1.ky() < 3) {
            var13.clearPlayerHistory(null);
            Messaging.b(var2, aVU, var3.jx());
            return;
         }

         String var22 = var1.getString(2);
         Object var29 = Bukkit.getPlayerExact(var22);
         if (var29 == null) {
            var29 = Bukkit.getOfflinePlayer(UUID.fromString(var22));
         }

         if (var29 == null || !var29.hasPlayedBefore()) {
            throw new CommandException(aVR, var22);
         }

         var13.clearPlayerHistory(var29.getUniqueId());
         Messaging.b(var2, aVV, var29.getUniqueId());
      } else if (var12.equalsIgnoreCase(aVW)) {
         if (var1.ky() < 3) {
            throw new CommandException(aVX, lp.h(ik.values()));
         }

         ik var23 = lp.a(ik.values(), var1.getString(2));
         if (var23 == null) {
            throw new CommandException(aVX, lp.h(ik.values()));
         }

         if (var1.ky() < 4) {
            var13.clearHistory(var23, null);
            Messaging.b(var2, aVY, var3.jx(), lp.a(var23));
            return;
         }

         String var30 = var1.getString(3);
         Object var32 = Bukkit.getPlayerExact(var30);
         if (var32 == null) {
            var32 = Bukkit.getOfflinePlayer(UUID.fromString(var30));
         }

         if (var32 == null || !var32.hasPlayedBefore()) {
            throw new CommandException(aVR, var30);
         }

         var13.clearHistory(var23, var32.getUniqueId());
         Messaging.b(var2, aVZ, lp.a(var23), var32.getUniqueId());
      } else if (var12.equalsIgnoreCase(aWa)) {
         var13.setExecutionMode(var13.getExecutionMode() == il.SEQUENTIAL ? il.LINEAR : il.SEQUENTIAL);
         Messaging.b(var2, var13.getExecutionMode() == il.SEQUENTIAL ? aWb : aWc);
      } else if (var12.equalsIgnoreCase(aWd)) {
         var13.setExecutionMode(var13.getExecutionMode() == il.CYCLE ? il.LINEAR : il.CYCLE);
         Messaging.b(var2, var13.getExecutionMode() == il.CYCLE ? aWe : aWf);
      } else if (var12.equalsIgnoreCase(aWg)) {
         if (var1.ky() == 2) {
            var13.setRememberLastUsed(!var13.rememberLastUsed());
         } else {
            var13.setRememberLastUsed(Boolean.parseBoolean(var1.getString(3)));
         }

         Messaging.b(var2, var13.rememberLastUsed() ? aWh : aWi);
      } else if (var12.equalsIgnoreCase(aWj)) {
         if (var1.ky() == 2) {
            throw new CommandUsageException();
         }

         if (var1.getString(2).equalsIgnoreCase(aWk)) {
            var13.clear();
            Messaging.b(var2, aWl, var3.jx());
         } else {
            int var24 = var1.z(2, -1);
            if (!var13.hasCommandId(var24)) {
               throw new CommandException(aWm, var24);
            }

            var13.removeCommandById(var24);
            Messaging.b(var2, aWn, var24);
         }
      } else if (!var12.equalsIgnoreCase(aWo) && !var12.equalsIgnoreCase(aWp)) {
         if (var12.equalsIgnoreCase(aWr)) {
            if (var1.ky() == 2) {
               throw new CommandException(aWs);
            }

            var13.setCost(var1.getDouble(2));
            Messaging.b(var2, aWt, var1.getDouble(2));
         } else if (var12.equalsIgnoreCase(aWu)) {
            if (var1.ky() == 2) {
               throw new CommandException(aWs);
            }

            var13.setExperienceCost(var1.D(2));
            Messaging.b(var2, aWv, var1.D(2));
         } else if (var12.equalsIgnoreCase(aWw)) {
            var13.setHideErrorMessages(!var13.isHideErrorMessages());
            Messaging.b(var2, var13.isHideErrorMessages() ? aWx : aWy);
         } else if (var12.equalsIgnoreCase(aWz)) {
            var13.setExecutionMode(var13.getExecutionMode() == il.RANDOM ? il.LINEAR : il.RANDOM);
            Messaging.b(var2, var13.getExecutionMode() == il.RANDOM ? aWA : aWB);
         } else if (var12.equalsIgnoreCase(aWC)) {
            if (!(var2 instanceof Player)) {
               throw new CommandException(aWD);
            }

            if (var1.ky() == 2) {
               InventoryMenu.c(new in(var13)).c((Player)var2);
            } else {
               InventoryMenu.c(new in(var13, var1.D(2))).c((Player)var2);
            }
         } else {
            if (!var12.equalsIgnoreCase(aWE)) {
               throw new CommandUsageException();
            }

            ik var26 = lp.a(ik.values(), var1.getString(2));
            if (var26 == null) {
               throw new CommandException(aVX, lp.h(ik.values()));
            }

            var13.setCustomErrorMessage(var26, var1.getString(3));
         }
      } else {
         if (!var2.hasPermission(aVK)) {
            throw new NoPermissionsException();
         }

         if (var1.ky() == 2) {
            throw new CommandUsageException();
         }

         List var25 = Arrays.asList(var1.getString(2).split(aVL));
         int var31 = -1;
         if (var1.ky() == 4) {
            var31 = SpigotUtil.d1(var1.getString(3));
         }

         var13.setTemporaryPermissions(var25, var31);
         Messaging.b(var2, aWq, Joiner.on(' ').join(var25), var31);
      }
   }

   @Command(
      km = {"npc"},
      kv = "configgui",
      kn = "",
      ks = {"configgui"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.configgui"
   )
   public void e(CommandContext var1, Player var2, NPC var3) {
      InventoryMenu.c(new gJ(var3)).c(var2);
   }

   @Command(
      km = {"npc"},
      kv = "controllable|control (-m(ount),-o(wner required)) (--controls [controls]) (--enabled [true|false])",
      kn = "",
      ks = {"controllable", "control"},
      kr = 1,
      kq = 1,
      ko = "mo"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"controls"}) iu var4, @Flag(kL = {"enabled"}) Boolean var5) {
      if ((!var3.nv() || var2.hasPermission(aWF + var3.jw().getType().name().toLowerCase(Locale.ROOT))) && var2.hasPermission(aWG)) {
         if (!var3.o(Controllable.class) && var5 == null) {
            var3.l(Controllable.class).setEnabled(false);
         }

         Controllable var6 = var3.l(Controllable.class);
         if (var4 != null) {
            var6.setControls(var4);
            Messaging.b(var2, aWH, var4);
         } else {
            if (var5 != null) {
               var6.setEnabled(var5);
            } else {
               var5 = var6.toggle();
            }

            var6.setOwnerRequired(var1.a('o'));
            String var7 = var5 ? aWI : aWJ;
            Messaging.b(var2, var7, var3.jx());
            if (var6.isEnabled() && var1.a('m') && var2 instanceof Player) {
               var6.mount((Player)var2);
            }
         }
      } else {
         throw new NoPermissionsException();
      }
   }

   @Command(
      km = {"npc"},
      kv = "copy (--name newname)",
      kn = "",
      ks = {"copy"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.copy"
   )
   public void e(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"name"}) String var4) {
      if (var4 == null) {
         var4 = var3.nc();
      }

      NPC var5 = var3.mS();
      if (!var5.nc().equals(var4)) {
         var5.s0(var4);
      }

      if (var5.l(Spawned.class).shouldSpawn() && var1.kC() != null) {
         Location var6 = var1.kC();
         var6.getChunk().load();
         var5.a(var6, TeleportCause.COMMAND);
         var5.l(CurrentLocation.class).setLocation(var6);
      }

      Object var8 = var2 instanceof Player ? new PlayerCloneNPCEvent((Player)var2, var3, var5) : new CommandSenderCloneNPCEvent(var2, var3, var5);
      Bukkit.getPluginManager().callEvent((Event)var8);
      if (((CommandSenderCreateNPCEvent)var8).isCancelled()) {
         ((CommandSenderCreateNPCEvent)var8).getNPC().mV();
         String var7 = aWK;
         if (!((CommandSenderCreateNPCEvent)var8).kV().isEmpty()) {
            var7 = var7 + aWL + ((CommandSenderCreateNPCEvent)var8).kV();
         }

         throw new CommandException(var7);
      } else {
         Messaging.b(var2, aWM, var3.jx());
         this.aUJ.d(var2, var5);
         this.aUI.a(var2, new gO(var5));
      }
   }

   @Command(
      km = {"npc"},
      kv = "create [name] ((-b(aby),u(nspawned),s(ilent),t(emporary),c(enter),p(acket)) --at [x,y,z,world] --type [type] --item (item) --trait ['trait1, trait2...'] --model [model name] --nameplate [true|false|hover] --temporaryduration [duration] --registry [registry name]",
      kn = "",
      ko = "bustpc",
      ks = {"create"},
      kr = 2,
      fO = "nexusnpc.npc.create"
   )
   @Requirements
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"at"}) Location var4,
      @Flag(kL = {"type"},kk = "PLAYER") EntityType var5,
      @Flag(kL = {"trait"}) String var6,
      @Flag(kL = {"nameplate"},ki = {"true", "false", "hover"}) String var7,
      @Flag(kL = {"temporaryduration"}) Duration var8,
      @Flag(kL = {"item"}) String var9,
      @Flag(kL = {"template"},kj = gG.class) String var10,
      @Flag(kL = {"registry"}) String var11
   ) {
      String var12 = var1.E(1).trim();
      if (var1.bz(aWN)) {
         if (var5 == null) {
            throw new CommandException(Messaging.c(aWO, var1.bv(aWN)));
         }

         if (!hc.e(var5)) {
            throw new CommandException(Messaging.c(aWP, var1.bv(aWN)));
         }
      }

      int var13 = SpigotUtil.d(var5);
      if (Placeholders.a(Messaging.K(var12), var2, var3).length() > var13) {
         Messaging.a(var2, aWQ, var13);
         var12 = var12.substring(0, var13);
      }

      if (var12.length() == 0) {
         throw new CommandException();
      } else if (!var2.hasPermission(aWR) && !var2.hasPermission(aWS) && !var2.hasPermission(aWT + var5.name().toLowerCase(Locale.ROOT))) {
         throw new NoPermissionsException();
      } else if ((var4 != null || var11 != null || var6 != null || var10 != null) && !var2.hasPermission(aWU)) {
         throw new NoPermissionsException();
      } else {
         NPCRegistry var14 = NexusCoreAPI.il();
         if (var11 != null) {
            var14 = NexusCoreAPI.bo(var11);
            if (var14 == null) {
               var14 = NexusCoreAPI.a(var11, new MemoryNPCDataStore());
               Messaging.a(var2, aWV + var11 + aWW);
            }
         }

         if (var1.a('t') || var8 != null) {
            var14 = this.aUM;
         }

         if (var9 != null) {
            ItemStack var15 = SpigotUtil.b(null, var9);
            var3 = var14.a(var5, var12, var15);
         } else {
            var3 = var14.a(var5, var12);
         }

         String var23 = aWX + var3.jx() + aWY + var3.mY() + aWZ;
         if (var1.a('b')) {
            var23 = var23 + aXa;
            var3.l(Age.class).setAge(-24000);
         }

         if (var1.a('s')) {
            var3.mU().c(NPC$Metadata.SILENT, true);
         }

         if (var7 != null) {
            var3.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, var7.equalsIgnoreCase(aXb) ? var7.toLowerCase() : Boolean.parseBoolean(var7));
         }

         if (!gw.SERVER_OWNS_NPCS.asBoolean()) {
            var3.l(Owner.class).setOwner(var2);
         }

         if (var8 != null) {
            NPC var16 = var3;
            NexusCoreAPI.in().a(() -> {
               if (this.aUM.h(var16.iE()) == var16) {
                  var16.mV();
               }
            }, SpigotUtil.toTicks(var8));
         }

         var3.l(MobType.class).setType(var5);
         if (var1.a('p')) {
            var3.k(PacketNPC.class);
         }

         Object var24 = var2 instanceof Player ? new PlayerCreateNPCEvent((Player)var2, var3) : new CommandSenderCreateNPCEvent(var2, var3);
         Bukkit.getPluginManager().callEvent((Event)var24);
         if (((CommandSenderCreateNPCEvent)var24).isCancelled()) {
            var3.mV();
            String var26 = aXc;
            if (!((CommandSenderCreateNPCEvent)var24).kV().isEmpty()) {
               var26 = var26 + aXd + ((CommandSenderCreateNPCEvent)var24).kV();
            }

            throw new CommandException(var26);
         } else {
            if (var6 != null) {
               Iterable var17 = Splitter.on(',').trimResults().split(var6);
               StringBuilder var18 = new StringBuilder();

               for (String var20 : var17) {
                  Trait var21 = NexusCoreAPI.iq().w0(var20);
                  if (var21 != null) {
                     var3.a(var21);
                     var18.append(lo.ax(var20) + aVl);
                  }
               }

               if (var18.length() > 0) {
                  var18.delete(var18.length() - 2, var18.length());
               }

               var23 = var23 + aXe + var18.toString();
            }

            if (var10 != null) {
               Iterable var25 = Splitter.on(',').trimResults().split(var10);
               StringBuilder var27 = new StringBuilder();

               for (String var30 : var25) {
                  if (var30.contains(aXf)) {
                     Template var31 = this.aUL.a(SpigotUtil.U(var30));
                     if (var31 != null) {
                        var31.al(var3);
                        var27.append(lo.ax(var30) + aVl);
                     }
                  } else {
                     Collection var32 = this.aUL.t1(var30);
                     if (var32.size() == 1) {
                        ((Template)var32.iterator().next()).al(var3);
                        var27.append(lo.ax(var30) + aVl);
                     }
                  }
               }

               if (var27.length() > 0) {
                  var27.delete(var27.length() - 2, var27.length());
               }

               var23 = var23 + aXg + var27.toString();
            }

            this.aUJ.d(var2, var3);
            this.aUI.a(var2, new gO(var3));
            Messaging.a(var2, var23 + '.');
            Location var28 = var4 != null ? var4 : var1.kC();
            NexusCoreAPI.in().b(var28, () -> {
               Location var3x = var1.a('c') ? lp.g(var28.getBlock()) : var28;
               var3x.getChunk().load();
               if (!var1.a('u')) {
                  var3.a(var3x, SpawnReason.CREATE);
               }
            });
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "debug -p(aths) -n(avigation) -i(tem in hand)",
      kn = "",
      ks = {"debug"},
      kr = 1,
      kq = 1,
      ko = "pni",
      fO = "nexusnpc.npc.debug"
   )
   @Requirements(
      kP = true,
      kQ = true
   )
   public void g(CommandContext var1, CommandSender var2, NPC var3) {
      if (var1.a('p')) {
         var3.jn().iI().s(!var3.jn().iI().iU());
         Messaging.a(var2, aXh + var3.jn().iI().iU());
      } else if (var1.a('n')) {
         String var4 = aXi + var3.jn().iI().je();
         var4 = var4 + aXj + var3.jn().iI().iX() + aXk + var3.jn().iI().jd() + aXl;
         var4 = var4 + aXm + var3.jn().iI().iW() + aXn;
         var4 = var4 + aXo + var3.jn().iI().jf() + aXp + var3.jn().iI().jg() + aXq;
         var4 = var4 + aXr + var3.jn().iI().jk() + aXq;
         Messaging.a(var2, var4);
      } else if (var1.a('i')) {
         if (!(var2 instanceof Player)) {
            throw new CommandException(aWD);
         }

         Messaging.a(var2, lc.getComponentMap(((Player)var2).getItemInHand()));
      }
   }

   @Command(
      km = {"npc"},
      kv = "deselect",
      kn = "",
      ks = {"deselect", "desel"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.deselect"
   )
   @Requirements
   public void h(CommandContext var1, CommandSender var2, NPC var3) {
      this.aUJ.k(var2);
      Messaging.b(var2, aXs);
   }

   @Command(
      km = {"npc"},
      kv = "despawn (id)",
      kn = "",
      ks = {"despawn"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.despawn"
   )
   @Requirements
   public void i(CommandContext var1, CommandSender var2, NPC var3) {
      gC var4 = var2x -> {
         if (var2x == null) {
            throw new CommandException(bdQ, var1.getString(1));
         } else {
            var2x.l(Spawned.class).setSpawned(false);
            var2x.a(DespawnReason.REMOVAL);
            Messaging.b(var2, beb, var2x.jx());
         }
      };
      if (var3 != null && var1.ky() != 2) {
         var4.run(var3);
      } else {
         if (var1.ky() < 2) {
            throw new CommandException(aXt);
         }

         gB.a(var4, NexusCoreAPI.il(), var2, var1, var1.getString(1));
      }
   }

   @Command(
      km = {"npc"},
      kv = "disguise --type [type]",
      kn = "",
      ks = {"disguise"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.disguise"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"type"}) EntityType var4) {
      if (((gh)NexusCoreAPI.im()).pb() == null) {
         throw new CommandException(aXu);
      } else {
         DisguiseTrait var5 = var3.l(DisguiseTrait.class);
         if (var4 != null) {
            var5.disguiseAsType(var4);
            Messaging.b(var2, aXv, var4);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "drops",
      kn = "",
      ks = {"drops"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.drops"
   )
   public void f(CommandContext var1, Player var2, NPC var3) {
      DropsTrait var4 = var3.l(DropsTrait.class);
      var4.displayEditor(var2);
   }

   @Command(
      km = {"npc"},
      kv = "endercrystal -b(ottom)",
      kn = "",
      ks = {"endercrystal"},
      kr = 1,
      kq = 1,
      ko = "b",
      fO = "nexusnpc.npc.endercrystal"
   )
   public void j(CommandContext var1, CommandSender var2, NPC var3) {
      if (!var3.nq().name().equals(aXw) && !var3.nq().name().equals(aXx)) {
         throw new CommandException();
      } else if (var1.a('b')) {
         EnderCrystalTrait var4 = var3.l(EnderCrystalTrait.class);
         boolean var5 = !var4.isShowBase();
         var4.setShowBase(var5);
         Messaging.b(var2, var5 ? aXy : aXz, var3.jx());
      } else {
         throw new CommandException();
      }
   }

   @Command(
      km = {"npc"},
      kv = "enderman -a(ngry)",
      kn = "",
      ko = "a",
      ks = {"enderman"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.enderman"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.ENDERMAN}
   )
   public void k(CommandContext var1, CommandSender var2, NPC var3) {
      if (var1.a('a')) {
         boolean var4 = var3.l(EndermanTrait.class).toggleAngry();
         Messaging.b(var2, var4 ? aXA : aXB, var3.jx());
      } else {
         throw new CommandUsageException();
      }
   }

   @Command(
      km = {"npc"},
      kv = "entitypose [pose]",
      kn = "",
      ks = {"entitypose"},
      kr = 2,
      kq = 2,
      fO = "nexusnpc.npc.entitypose"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) iD var4) {
      if (var4 == null) {
         throw new CommandUsageException();
      } else {
         var3.l(EntityPoseTrait.class).setPose(var4);
         Messaging.b(var2, aXC, var4);
      }
   }

   @Command(
      km = {"npc"},
      kv = "eval [expression]",
      kn = "",
      ks = {"eval"},
      kr = 2,
      kq = -1,
      fO = "nexusnpc.npc.eval"
   )
   @Requirements
   public void l(CommandContext var1, CommandSender var2, NPC var3) {
      String var4 = NexusCoreAPI.ig().j0(var1.E(1));
      ExpressionScope var5 = var3 == null ? new ExpressionScope() : hM.av(var3);
      Messaging.a(var2, NexusCoreAPI.ig().k1(var4).a(var5));
   }

   @Command(
      km = {"npc"},
      kv = "fish [cast_out|reel_in] [location]",
      kn = "",
      ks = {"fish"},
      kr = 2,
      kq = 3,
      fO = "nexusnpc.npc.fish"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kS = {EntityType.PLAYER}
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(value = 1,ki = {"cast_out", "reel_in"}) String var4, @Arg(2) Location var5) {
      if (var4.equalsIgnoreCase(aXD)) {
         Player var9 = (Player)var3.jw();
         if (var9.getItemInHand().getType() != Material.FISHING_ROD) {
            throw new CommandException(aXE);
         } else {
            LivingEntity var10 = (LivingEntity)var3.jw();
            lh.ARM_SWING.play((Player)var3.jw());
            FishHook var8 = var10.launchProjectile(FishHook.class);
            var8.setVelocity(var5.toVector().subtract(var10.getLocation().toVector()).normalize());
            var3.mU().a(aXF, var8.getUniqueId());
         }
      } else if (var4.equalsIgnoreCase(aXG)) {
         if (var3.mU().has(aXF)) {
            UUID var6 = var3.mU().l1(aXF);
            Entity var7 = Bukkit.getEntity(var6);
            if (var7 != null) {
               if (var3.jw() instanceof Player) {
                  lh.ARM_SWING.play((Player)var3.jw());
               }

               var7.remove();
            }

            var3.mU().n0(aXF);
         }
      } else {
         throw new CommandUsageException();
      }
   }

   @Command(
      km = {"npc"},
      kv = "flyable (true|false)",
      kn = "",
      ks = {"flyable"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.flyable"
   )
   public void e(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) Boolean var4) {
      if (lp.g(var3.l(MobType.class).getType())) {
         throw new RequirementMissingException(Messaging.c(aXH, lp.a(var3.l(MobType.class).getType())));
      } else {
         boolean var5 = var4 != null ? var4 : !var3.ns();
         var3.ab(var5);
         var5 = var3.ns();
         Messaging.b(var2, var5 ? aXI : aXJ, var3.jx());
      }
   }

   @Command(
      km = {"npc"},
      kv = "follow (player name|NPC id) (-p[rotect]) (--margin [margin]) (--enable [boolean])",
      kn = "",
      ko = "p",
      ks = {"follow"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.follow"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"margin"}) Double var4, @Flag(kL = {"enable"}) Boolean var5) {
      boolean var6 = var1.a('p');
      FollowTrait var7 = var3.l(FollowTrait.class);
      if (var4 != null) {
         var7.setFollowingMargin(var4);
         Messaging.b(var2, aXK, var3.jx(), var4);
      } else {
         var7.setProtect(var6);
         String var8 = var2.getName();
         if (var1.ky() > 1) {
            var8 = var1.getString(1);
         }

         OfflinePlayer var9 = Bukkit.getOfflinePlayer(var8);
         if (!var9.hasPlayedBefore() && !var9.isOnline() && var2.hasPermission(aXL)) {
            gC var11 = var4x -> {
               if (var4x == null) {
                  throw new CommandException(aXt);
               } else if (!(var2 instanceof ConsoleCommandSender) && !var4x.l(Owner.class).isOwnedBy(var2)) {
                  throw new CommandException(bbX);
               } else {
                  boolean var5x = var5 == null ? !var7.isEnabled() : var5;
                  var7.follow(var5x ? var4x.jw() : null);
                  Messaging.b(var2, var5x ? aXN : aXO, var3.jx(), var4x.jx());
               }
            };
            gB.a(var11, NexusCoreAPI.il(), var2, var1, var1.getString(1));
         } else if (!var9.getPlayer().equals(var2) && !var2.hasPermission(aXL)) {
            throw new CommandException(aXM);
         } else {
            boolean var10 = var5 == null ? !var7.isEnabled() : var5;
            var7.follow(var10 ? var9.getPlayer() : null);
            Messaging.b(var2, var10 ? aXN : aXO, var3.jx(), var9.getName());
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "forcefield --width [width] --height [height] --strength [strength] --vertical-strength [vertical strength]",
      kn = "",
      ks = {"forcefield"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.forcefield"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"width"}) Double var4,
      @Flag(kL = {"height"}) Double var5,
      @Flag(kL = {"strength"}) Double var6,
      @Flag(kL = {"vertical-strength"}) Double var7
   ) {
      ForcefieldTrait var8 = var3.l(ForcefieldTrait.class);
      String var9 = "";
      if (var4 != null) {
         var8.setWidth(var4);
         var9 = var9 + Messaging.c(aXP, var4);
      }

      if (var5 != null) {
         var8.setHeight(var5);
         var9 = var9 + Messaging.c(aXQ, var5);
      }

      if (var6 != null) {
         var8.setStrength(var6);
         var9 = var9 + Messaging.c(aXR, var6);
      }

      if (var7 != null) {
         var8.setVerticalStrength(var7);
         var9 = var9 + Messaging.c(aXS, var7);
      }

      if (!var9.isEmpty()) {
         Messaging.a(var2, var9);
      } else {
         Messaging.b(var2, aXT, var3.jx(), var8.getHeight(), var8.getWidth(), var8.getStrength());
      }
   }

   @Command(
      km = {"npc"},
      kv = "gamemode [gamemode]",
      kn = "",
      ks = {"gamemode"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.gamemode"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kS = {EntityType.PLAYER}
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) GameMode var4) {
      Player var5 = (Player)var3.jw();
      if (var1.ky() == 1) {
         Messaging.b(var2, aXU, var3.jx(), lp.a(var5.getGameMode()));
      } else if (var4 == null) {
         Messaging.a(var2, aXV, var1.getString(1));
      } else {
         var3.l(GameModeTrait.class).setGameMode(var4);
         Messaging.b(var2, aXW, lp.a(var4));
      }
   }

   @Command(
      km = {"npc"},
      kv = "glowing --color [minecraft chat color]",
      kn = "",
      ks = {"glowing"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.glowing"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"color"}) ChatColor var4) {
      if (var4 != null) {
         if (var4.isFormat()) {
            throw new CommandException(aXX, var4.name());
         } else {
            var3.l(ScoreboardTrait.class).setColor(var4);
            if (!var3.mU().b(NPC$Metadata.GLOWING)) {
               var3.mU().c(NPC$Metadata.GLOWING, true);
            }

            Messaging.b(var2, aXY, var3.jx(), var4 + lp.a(var4));
         }
      } else {
         var3.mU().c(NPC$Metadata.GLOWING, !var3.mU().a(NPC$Metadata.GLOWING, false));
         boolean var5 = var3.mU().<Boolean>a(NPC$Metadata.GLOWING);
         Messaging.b(var2, var5 ? aXZ : aYa, var3.jx());
      }
   }

   @Command(
      km = {"npc"},
      kv = "gravity",
      kn = "",
      ks = {"gravity"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.gravity"
   )
   public void m(CommandContext var1, CommandSender var2, NPC var3) {
      boolean var4 = var3.l(Gravity.class).toggle();
      String var5 = !var4 ? aYb : aYc;
      Messaging.b(var2, var5, var3.jx());
   }

   @Command(
      km = {"npc"},
      kv = "hitbox --scale [scale] --width/height [value] --offset [x,y,z]",
      kn = "",
      ks = {"hitbox"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.hitbox"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"scale"}) Float var4,
      @Flag(kL = {"width"}) Float var5,
      @Flag(kL = {"height"}) Float var6,
      @Flag(kL = {"offset"}) Vector var7
   ) {
      if (var4 != null) {
         var3.l(BoundingBoxTrait.class).setScale(var4);
      }

      if (var5 != null) {
         var3.l(BoundingBoxTrait.class).setWidth(var5);
      }

      if (var6 != null) {
         var3.l(BoundingBoxTrait.class).setHeight(var6);
      }

      if (var7 != null) {
         var3.l(BoundingBoxTrait.class).setOffset(var7);
      }

      EntityDim var8 = var3.l(BoundingBoxTrait.class).getAdjustedDimensions();
      Messaging.b(var2, aYd, aYe + var8.width + aYf + var8.height);
   }

   @Command(
      km = {"npc"},
      kv = "hologram add [text] (--duration [duration]) | insert [line #] [text] | set [line #] [text] | remove [line #] | edit_npc [template | name | line #] | clear | lineheight [height] | viewrange [range] | margintop [line #] [margin] | marginbottom [line #] [margin] | bgcolor [line #] [color]",
      kn = "",
      ks = {"hologram"},
      kr = 1,
      kq = -1,
      fO = "nexusnpc.npc.hologram"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Arg(value = 1,ki = {"add", "insert", "set", "edit_npc", "remove", "clear", "lineheight", "viewrange", "bgcolor", "margintop", "marginbottom"}) String var4,
      @Arg(value = 2,kj = iO.class) String var5,
      @Flag(kL = {"duration"}) Duration var6
   ) {
      if (var3.o(ClickRedirectTrait.class)) {
         var3 = var3.l(ClickRedirectTrait.class).getRedirectToNPC();
         this.aUJ.d(var2, var3);
      }

      HologramTrait var7 = var3.l(HologramTrait.class);
      if (var1.ky() == 1) {
         String var18 = Messaging.c(aYg, var3.jx());
         List var20 = var7.getLines();

         for (int var22 = 0; var22 < var20.size(); var22++) {
            String var24 = (String)var20.get(var22);
            var18 = var18 + aYh + var22 + aYi + var24;
         }

         Messaging.a(var2, var18);
      } else {
         if (var4.equalsIgnoreCase(aYj)) {
            if (var1.ky() == 2) {
               throw new CommandException(aYk);
            }

            int var8 = var1.getString(2).equals(aYl) ? 0 : (var1.getString(2).equals(aYm) ? var7.getLines().size() - 1 : Math.max(0, var1.D(2)));
            if (var8 >= var7.getLines().size()) {
               throw new CommandException(aYk);
            }

            if (var1.ky() == 3) {
               throw new CommandException(aYn);
            }

            var7.setLine(var8, var1.E(3));
            Messaging.b(var2, aYo, var8, var1.E(3));
         } else if (var4.equalsIgnoreCase(aYp)) {
            iI var12 = null;
            if (var1.ky() <= 3) {
               throw new CommandException(aYk);
            }

            if (var1.getString(2).equals(aYq)) {
               var12 = var7.getNameRenderer();
            } else if (var1.getString(2).equals(aYr)) {
               var12 = var7.getTemplateRenderer();
            } else {
               int var9 = var1.getString(2).equals(aYl) ? 0 : (var1.getString(2).equals(aYm) ? var7.getLines().size() - 1 : Math.max(0, var1.D(2)));
               if (var9 >= var7.getLines().size()) {
                  throw new CommandException(aYk);
               }

               Iterator var10 = var7.getHologramRenderers().iterator();

               for (int var11 = 0; var11 <= var9; var12 = (iI)var10.next()) {
                  var11++;
               }
            }

            if (var12 != null && var12.qu() != null) {
               if (var12.qu().l(MobType.class).getType() != EntityType.TEXT_DISPLAY) {
                  throw new CommandException();
               }

               var12.qu().l(TextDisplayTrait.class).setBackgroundColor(SpigotUtil.V(var1.getString(3)));
               Messaging.b(var2, aYs, var1.getString(3));
            }
         } else if (var4.equalsIgnoreCase(aYt)) {
            iI var13 = null;
            if (var1.ky() == 2) {
               throw new CommandException(aYk);
            }

            if (var1.getString(2).equals(aYq)) {
               var13 = var7.getNameRenderer();
            } else if (var1.getString(2).equals(aYr)) {
               var13 = var7.getTemplateRenderer();
            } else {
               int var19 = var1.getString(2).equals(aYl) ? 0 : (var1.getString(2).equals(aYm) ? var7.getLines().size() - 1 : Math.max(0, var1.D(2)));
               if (var19 >= var7.getLines().size()) {
                  throw new CommandException(aYk);
               }

               Iterator var21 = var7.getHologramRenderers().iterator();

               for (int var23 = 0; var23 <= var19; var13 = (iI)var21.next()) {
                  var23++;
               }
            }

            if (var13 != null && var13.qu() != null) {
               this.aUJ.d(var2, var13.qu());
               Messaging.b(var2, aYu, var13.c(var3, null));
            }
         } else if (var4.equalsIgnoreCase(aYv)) {
            if (var1.ky() == 2) {
               throw new CommandUsageException();
            }

            var7.setViewRange(var1.D(2));
            Messaging.b(var2, aYw, var3.jx(), var1.D(2));
         } else if (var4.equalsIgnoreCase(aVJ)) {
            if (var1.ky() == 2) {
               throw new CommandException(aYn);
            }

            if (var6 != null) {
               var7.addTemporaryLine(var1.E(2), SpigotUtil.toTicks(var6));
            } else {
               var7.addLine(var1.E(2));
            }

            Messaging.b(var2, aYx, var1.E(2));
         } else if (var4.equalsIgnoreCase(aYy)) {
            if (var1.ky() == 2) {
               throw new CommandException(aYk);
            }

            if (var1.ky() == 3) {
               throw new CommandException(aYn);
            }

            int var14 = var1.getString(2).equals(aYl) ? 0 : (var1.getString(2).equals(aYm) ? var7.getLines().size() - 1 : Math.max(0, var1.D(2)));
            if (var14 > var7.getLines().size()) {
               throw new CommandException(aYk);
            }

            var7.insertLine(var14, var1.E(3));
            Messaging.b(var2, aYx, var1.E(3));
         } else if (var4.equalsIgnoreCase(aWj)) {
            if (var1.ky() == 2) {
               throw new CommandException(aYk);
            }

            int var15 = var1.getString(2).equals(aYl) ? 0 : (var1.getString(2).equals(aYm) ? var7.getLines().size() - 1 : Math.max(0, var1.D(2)));
            if (var15 >= var7.getLines().size()) {
               throw new CommandException(aYk);
            }

            var7.removeLine(var15);
            Messaging.b(var2, aYz, var15);
         } else if (var4.equalsIgnoreCase(aYA)) {
            var7.clear();
            Messaging.b(var2, aYB);
         } else if (var4.equalsIgnoreCase(aYC)) {
            if (var1.ky() == 2) {
               throw new CommandUsageException();
            }

            var7.setLineHeight(var1.getDouble(2));
            Messaging.b(var2, aYD, var1.getDouble(2));
         } else if (var4.equalsIgnoreCase(aYE)) {
            if (var1.ky() == 2) {
               throw new CommandException(aYk);
            }

            int var16 = var1.getString(2).equals(aYl) ? 0 : (var1.getString(2).equals(aYm) ? var7.getLines().size() - 1 : Math.max(0, var1.D(2)));
            if (var16 >= var7.getLines().size()) {
               throw new CommandException(aYk);
            }

            if (var1.ky() == 3) {
               throw new CommandException(aYF);
            }

            var7.setMargin(var16, aYm, var1.getDouble(3));
            Messaging.b(var2, aYG, var16, aYm, var1.getDouble(3));
         } else {
            if (!var4.equalsIgnoreCase(aYH)) {
               throw new CommandUsageException();
            }

            if (var1.ky() == 2) {
               throw new CommandException(aYk);
            }

            int var17 = var1.getString(2).equals(aYl) ? 0 : (var1.getString(2).equals(aYm) ? var7.getLines().size() - 1 : Math.max(0, var1.D(2)));
            if (var17 >= var7.getLines().size()) {
               throw new CommandException(aYk);
            }

            if (var1.ky() == 3) {
               throw new CommandException(aYF);
            }

            var7.setMargin(var17, aYl, var1.getDouble(3));
            Messaging.b(var2, aYG, var17, aYl, var1.getDouble(3));
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "home --location [loc] --delay [delay] --distance [distance] -h(ere) -p(athfind) -t(eleport)",
      kn = "",
      ks = {"home"},
      kr = 1,
      kq = 1,
      ko = "pth",
      fO = "nexusnpc.npc.home"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"location"}) Location var4,
      @Flag(kL = {"delay"}) Duration var5,
      @Flag(kL = {"distance"}) Double var6
   ) {
      HomeTrait var7 = var3.l(HomeTrait.class);
      String var8 = "";
      if (var1.a('h')) {
         if (!(var2 instanceof Player)) {
            throw new RequirementMissingException(Messaging.c(aYI));
         }

         var7.setHomeLocation(((Player)var2).getLocation());
         var8 = var8 + Messaging.c(aYJ, lp.x(var7.getHomeLocation()));
      }

      if (var4 != null) {
         var7.setHomeLocation(var4);
         var8 = var8 + aYK + Messaging.c(aYJ, lp.x(var7.getHomeLocation()));
      }

      if (var6 != null) {
         var7.setDistanceBlocks(var6);
         var8 = var8 + aYK + Messaging.c(aYL, var7.getDistanceBlocks());
      }

      if (var1.a('p')) {
         var7.setReturnStrategy(iR.PATHFIND);
         var8 = var8 + aYK + Messaging.c(aYM, var3.jx());
      }

      if (var1.a('t')) {
         var7.setReturnStrategy(iR.TELEPORT);
         var8 = var8 + aYK + Messaging.c(aYN, var3.jx());
      }

      if (var5 != null) {
         var7.setDelayTicks(SpigotUtil.toTicks(var5));
         var8 = var8 + aYK + Messaging.c(aYO, SpigotUtil.toTicks(var5));
      }

      if (!var8.isEmpty()) {
         Messaging.a(var2, var8.trim());
      }
   }

   @Command(
      km = {"npc"},
      kv = "horse|donkey|mule (--color color) (--type type) (--style style) (-cbt)",
      kn = "",
      ks = {"horse", "donkey", "mule"},
      kr = 1,
      kq = 1,
      ko = "cbt",
      fO = "nexusnpc.npc.horse"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"color", "colour"}) Color var4, @Flag(kL = {"style"}) Style var5) {
      EntityType var6 = var3.nq();
      if (!lp.h(var6)) {
         throw new CommandException(aXH, lp.a(var6));
      } else {
         HorseModifiers var7 = var3.l(HorseModifiers.class);
         String var8 = "";
         if (var1.a('c')) {
            var7.setCarryingChest(true);
            var8 = var8 + Messaging.c(aYP) + aYK;
         } else if (var1.a('b')) {
            var7.setCarryingChest(false);
            var8 = var8 + Messaging.c(aYQ) + aYK;
         }

         if (var1.a('t')) {
            var7.setTamed(!var7.isTamed());
            var8 = var8 + Messaging.c(var7.isTamed() ? aYR : aYS, var3.jx()) + aYK;
         }

         if (var6 == EntityType.HORSE && (var1.bz(aYT) || var1.bz(aYU))) {
            if (var4 == null) {
               String var10 = lp.h(Color.values());
               throw new CommandException(aYV, var10);
            }

            var7.setColor(var4);
            var8 = var8 + Messaging.c(aYW, lp.a(var4));
         }

         if (var6 == EntityType.HORSE && var1.bz(aYX)) {
            if (var5 == null) {
               String var9 = lp.h(Style.values());
               throw new CommandException(aYY, var9);
            }

            var7.setStyle(var5);
            var8 = var8 + Messaging.c(aYZ, lp.a(var5));
         }

         if (var8.isEmpty()) {
            Messaging.b(var2, aZa, lp.a(var7.getColor()), lp.a(var6), lp.a(var7.getStyle()));
         } else {
            Messaging.a(var2, var8);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "hurt [damage]",
      kn = "",
      ks = {"hurt"},
      kr = 2,
      kq = 2,
      fO = "nexusnpc.npc.hurt"
   )
   public void n(CommandContext var1, CommandSender var2, NPC var3) {
      if (!(var3.jw() instanceof Damageable)) {
         Messaging.a(var2, aZb, lp.a(var3.l(MobType.class).getType()));
      } else if (var3.nt()) {
         Messaging.a(var2, aZc);
      } else {
         ((Damageable)var3.jw()).damage(var1.D(1));
      }
   }

   @Command(
      km = {"npc"},
      kv = "id",
      kn = "",
      ks = {"id"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.id"
   )
   public void o(CommandContext var1, CommandSender var2, NPC var3) {
      var2.sendMessage(Integer.toString(var3.mY()));
   }

   @Command(
      km = {"npc"},
      kv = "inventory (player name/uuid)",
      kn = "",
      ks = {"inventory"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.inventory"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) Player var4) {
      if (var4 != null) {
         var2 = var4;
      }

      var3.l(com.sheldera.nexusnpc.api.trait.trait.Inventory.class).openInventory((Player)var2);
   }

   private boolean b(File var1, File var2) {
      Path var3 = Paths.get(var1.toURI()).toAbsolutePath().normalize();
      Path var4 = Paths.get(var2.toURI()).toAbsolutePath().normalize();
      return var3.startsWith(var4);
   }

   @Command(
      km = {"npc"},
      kv = "item [item] (-h(and))",
      kn = "",
      ks = {"item"},
      kr = 1,
      kq = 2,
      ko = "h",
      fO = "nexusnpc.npc.item"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) ItemStack var4) {
      EntityType var5 = var3.nq();
      if (!var5.name().equals(aZd)
         && !var5.name().contains(aZe)
         && !var5.name().contains(aZf)
         && !var5.name().contains(aZg)
         && !var5.name().contains(aZh)
         && !var5.name().equals(aZi)
         && !var5.name().equals(aZj)
         && var5 != EntityType.FALLING_BLOCK) {
         throw new CommandException(aXH, lp.a(var5));
      } else {
         ItemStack var6 = var1.a('h') ? ((Player)var2).getItemInHand() : var4;
         if (var4 == null && !var1.a('h')) {
            throw new CommandException(aZk);
         } else {
            var3.k(() -> var6.clone());
            if (var3.nv()) {
               var3.a(DespawnReason.PENDING_RESPAWN);
               var3.a(var3.nr(), SpawnReason.RESPAWN);
            }

            Messaging.b(var2, aZl, var3.jx(), lp.a(var6.getType()));
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "itemframe --visible [true|false] --fixed [true|false] --rotation [rotation] --item [item] --face [face]",
      kn = "",
      ks = {"itemframe"},
      kr = 1,
      kq = 1,
      ko = "",
      fO = "nexusnpc.npc.itemframe"
   )
   @Requirements(
      kP = true,
      kQ = true,
      kM = {EntityType.ITEM_FRAME}
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"visible"}) Boolean var4,
      @Flag(kL = {"fixed"}) Boolean var5,
      @Flag(kL = {"rotation"}) Rotation var6,
      @Flag(kL = {"item"}) ItemStack var7,
      @Flag(kL = {"face"}) BlockFace var8
   ) {
      ItemFrameTrait var9 = var3.l(ItemFrameTrait.class);
      String var10 = "";
      if (var4 != null) {
         var9.setVisible(var4);
         var10 = var10 + aYK + Messaging.c(aZm, var4);
      }

      if (var5 != null) {
         var9.setFixed(var5);
         var10 = var10 + aYK + Messaging.c(aZn, var5);
      }

      if (var7 != null) {
         var9.setItem(var7);
         var10 = var10 + aYK + Messaging.c(aZo, var7);
      }

      if (var8 != null) {
         var9.setFacing(var8);
         var10 = var10 + aYK + Messaging.c(aZp, var8);
      }

      if (var6 != null) {
         var9.setRotation(var6);
         var10 = var10 + aYK + Messaging.c(aZq, var6);
      }

      if (var10.isEmpty()) {
         throw new CommandUsageException();
      } else {
         Messaging.a(var2, var10.trim());
      }
   }

   @Command(
      km = {"npc"},
      kv = "jump",
      kn = "",
      ks = {"jump"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.jump"
   )
   public void p(CommandContext var1, CommandSender var2, NPC var3) {
      lc.setShouldJump(var3.jw());
   }

   @Command(
      km = {"npc"},
      kv = "knockback (--explicit true|false)",
      kn = "",
      ks = {"knockback"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.knockback"
   )
   public void f(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"explicit"}) Boolean var4) {
      boolean var5 = !var3.mU().a(NPC$Metadata.KNOCKBACK, true);
      if (var4 != null) {
         var5 = var4;
      }

      var3.mU().b(NPC$Metadata.KNOCKBACK, var5);
      Messaging.b(var2, var5 ? aZr : aZs, var3.jx());
   }

   @Command(
      km = {"npc"},
      kv = "leashable",
      kn = "",
      ks = {"leashable"},
      kr = 1,
      kq = 1,
      ko = "t",
      fO = "nexusnpc.npc.leashable"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kN = {EntityType.PLAYER}
   )
   public void q(CommandContext var1, CommandSender var2, NPC var3) {
      boolean var4 = !var3.mU().a(NPC$Metadata.LEASH_PROTECTED, true);
      if (var1.a('t')) {
         var3.mU().b(NPC$Metadata.LEASH_PROTECTED, var4);
      } else {
         var3.mU().c(NPC$Metadata.LEASH_PROTECTED, var4);
      }

      String var5 = var4 ? aZt : aZu;
      Messaging.b(var2, var5, var3.jx());
   }

   @Command(
      km = {"npc"},
      kv = "list (page) (-a[ll]) --owner [owner] --type [type] --registry [name] --tag [tag] --filter [filter expression]",
      kn = "",
      ko = "a",
      ks = {"list"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.list"
   )
   @Requirements
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"owner"}) String var4,
      @Flag(kL = {"type"}) EntityType var5,
      @Flag(kL = {"page"}) Integer var6,
      @Flag(kL = {"registry"}) String var7,
      @Flag(kL = {"tag"}) String var8,
      @Flag(kL = {"filter"}) String var9
   ) {
      NPCRegistry var10 = var7 != null ? NexusCoreAPI.bo(var7) : NexusCoreAPI.il();
      if (var10 == null) {
         throw new CommandException();
      } else {
         ArrayList var11 = new ArrayList();
         if (var1.a('a')) {
            for (NPC var13 : var10.nB()) {
               var11.add(var13);
            }
         } else if (var9 != null && var2.hasPermission(aVK)) {
            try {
               CompiledExpression var20 = NexusCoreAPI.ig().i1(var9);

               for (NPC var14 : var10.nB()) {
                  ExpressionScope var15 = new ExpressionScope();
                  var15.ag(var3);
                  if (var2 instanceof Player) {
                     var15.o((Player)var2);
                  }

                  if (var20.b(var15)) {
                     var11.add(var14);
                  }
               }
            } catch (ExpressionEngine$ExpressionCompileException var16) {
               throw new CommandException(var16.getMessage());
            }
         } else if (var8 != null) {
            for (NPC var23 : var10.nB()) {
               if (var23.o(ScoreboardTrait.class) && var23.l(ScoreboardTrait.class).getTags().contains(var8)) {
                  var11.add(var23);
               }
            }
         } else if (var4 != null) {
            for (NPC var24 : var10.nB()) {
               if (!var11.contains(var24) && var24.l(Owner.class).isOwnedBy(var4)) {
                  var11.add(var24);
               }
            }
         } else if (var2 instanceof Player) {
            for (NPC var25 : var10.nB()) {
               if (!var11.contains(var25) && var25.l(Owner.class).isOwnedBy(var2)) {
                  var11.add(var25);
               }
            }
         }

         if (var1.bz(aWN)) {
            if (var5 == null) {
               throw new CommandException(aZv, var5);
            }

            Iterator var21 = var11.iterator();

            while (var21.hasNext()) {
               if (((NPC)var21.next()).l(MobType.class).getType() != var5) {
                  var21.remove();
               }
            }
         }

         Paginator var22 = new Paginator().S(aZw).ae(var2 instanceof ConsoleCommandSender).R('/' + var1.kB() + aZx);

         for (int var27 = 0; var27 < var11.size(); var27++) {
            String var29 = ((NPC)var11.get(var27)).iE().toString();
            String var30 = lo.ax(((NPC)var11.get(var27)).mY()) + aYK + ((NPC)var11.get(var27)).jx() + aZy + var29 + aZz + var29 + aZA + var29 + aZB;
            var22.addLine(var30);
         }

         int var28 = var6 == null ? var1.z(1, 1) : var6;
         if (!var22.sendPage(var2, var28)) {
            throw new CommandException(aVo, var28);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "lookclose --range [range] --filter [filter] -r[ealistic looking] --randomlook [true|false] --perplayer [true|false] --randomswitchtargets [true|false] --randompitchrange [min,max] --randomyawrange [min,max] --disablewhennavigating [true|false] --targetnpcs [true|false]",
      kn = "",
      ks = {"lookclose", "look"},
      kr = 1,
      kq = 1,
      ko = "r",
      fO = "nexusnpc.npc.lookclose"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"randomlook", "rlook"}) Boolean var4,
      @Flag(kL = {"range"}) Double var5,
      @Flag(kL = {"filter"}) String var6,
      @Flag(kL = {"randomlookdelay"}) Duration var7,
      @Flag(kL = {"randomyawrange"}) String var8,
      @Flag(kL = {"randompitchrange"}) String var9,
      @Flag(kL = {"randomswitchtargets"}) Boolean var10,
      @Flag(kL = {"headonly"}) Boolean var11,
      @Flag(kL = {"linkedbody"}) Boolean var12,
      @Flag(kL = {"disablewhennavigating"}) Boolean var13,
      @Flag(kL = {"perplayer"}) Boolean var14,
      @Flag(kL = {"targetnpcs"}) Boolean var15
   ) {
      boolean var16 = true;
      LookClose var17 = var3.l(LookClose.class);
      if (var4 != null) {
         var17.setRandomLook(var4);
         Messaging.b(var2, var4 ? aZC : aZD, var3.jx());
         var16 = false;
      }

      if (var6 != null) {
         var17.setFilter(var6);
         Messaging.b(var2, aZE, var6);
         var16 = false;
      }

      if (var14 != null) {
         if (((gh)NexusCoreAPI.im()).pb() == null) {
            throw new CommandException(aXu);
         }

         var17.setPerPlayer(var14);
         Messaging.b(var2, var14 ? aZF : aZG, var3.jx());
         var16 = false;
      }

      if (var11 != null) {
         var17.setHeadOnly(var11);
         Messaging.b(var2, var11 ? aZH : aZI, var3.jx());
         var16 = false;
      }

      if (var12 != null) {
         var17.setLinkedBody(var12);
         Messaging.b(var2, var12 ? aZJ : aZK, var3.jx());
         var16 = false;
      }

      if (var10 != null) {
         var17.setRandomlySwitchTargets(var10);
         Messaging.b(var2, var10 ? aZL : aZM, var3.jx());
         var16 = false;
      }

      if (var15 != null) {
         var17.setTargetNPCs(var15);
         Messaging.b(var2, var15 ? aZN : aZO, var3.jx());
         var16 = false;
      }

      if (var13 != null) {
         var17.setDisableWhileNavigating(var13);
         Messaging.b(var2, var13 ? aZP : aZQ, var3.jx());
         var16 = false;
      }

      if (var5 != null) {
         var17.setRange(var5);
         Messaging.b(var2, aZR, var3.jx(), var5);
         var16 = false;
      }

      if (var1.a('r')) {
         var17.setRealisticLooking(!var17.useRealisticLooking());
         Messaging.b(var2, var17.useRealisticLooking() ? aZS : aZT, var3.jx());
         var16 = false;
      }

      if (var7 != null) {
         var17.setRandomLookDelay(Math.max(1, SpigotUtil.toTicks(var7)));
         Messaging.b(var2, aZU, var3.jx(), SpigotUtil.toTicks(var7));
         var16 = false;
      }

      if (var9 != null) {
         try {
            String[] var18 = var9.split(aVL);
            float var19 = Float.parseFloat(var18[0]);
            float var20 = Float.parseFloat(var18[1]);
            if (var19 > var20) {
               throw new IllegalArgumentException();
            }

            var17.setRandomLookPitchRange(var19, var20);
         } catch (Exception var22) {
            throw new CommandException(Messaging.c(aZV, var9));
         }

         Messaging.b(var2, aZW, var3.jx(), var9);
         var16 = false;
      }

      if (var8 != null) {
         try {
            String[] var23 = var8.split(aVL);
            float var24 = Float.parseFloat(var23[0]);
            float var25 = Float.parseFloat(var23[1]);
            if (var24 > var25) {
               throw new IllegalArgumentException();
            }

            var17.setRandomLookYawRange(var24, var25);
         } catch (Exception var21) {
            throw new CommandException(Messaging.c(aZV, var8));
         }

         Messaging.b(var2, aZX, var3.jx(), var8);
         var16 = false;
      }

      if (var16) {
         Messaging.b(var2, var17.toggle() ? aZY : aZZ, var3.jx());
      }
   }

   @Command(
      km = {"npc"},
      kv = "metadata set|get|remove [key] (value) (-t(emporary))",
      kn = "",
      ks = {"metadata"},
      ko = "t",
      kr = 3,
      kq = 4,
      fO = "nexusnpc.npc.metadata"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(value = 1,ki = {"set", "get", "remove"}) String var4, @Arg(2) NPC$Metadata var5) {
      String var6 = var1.getString(2);
      if (var4.equals(aYj)) {
         if (var1.ky() != 4) {
            throw new CommandException();
         }

         Object var7 = var1.getString(3);
         if (var7.equals(baa) || var7.equals(bab)) {
            var7 = Boolean.parseBoolean(var1.getString(3));
         }

         try {
            var7 = Integer.parseInt(var1.getString(3));
         } catch (NumberFormatException var11) {
            try {
               var7 = Double.parseDouble(var1.getString(3));
            } catch (NumberFormatException var10) {
            }
         }

         if (var1.a('t')) {
            if (var5 != null) {
               var3.mU().b(var5, var7);
            } else {
               var3.mU().a(var6, var7);
            }
         } else if (var5 != null) {
            var3.mU().c(var5, var7);
         } else {
            var3.mU().f(var6, var7);
         }

         Messaging.b(var2, bac, var5 != null ? var5 : var6, var1.getString(3));
      } else if (var4.equals(bad)) {
         if (var1.ky() != 3) {
            throw new CommandException();
         }

         Object var12 = var5 != null ? var3.mU().a(var5) : var3.mU().l1(var6);
         if (var12 == null) {
            var12 = bae;
         }

         var2.sendMessage(var12.toString());
      } else {
         if (!var4.equals(aWj)) {
            throw new CommandUsageException();
         }

         if (var1.ky() != 3) {
            throw new CommandException();
         }

         if (var5 != null) {
            var3.mU().c(var5);
         } else {
            var3.mU().n0(var6);
         }

         Messaging.b(var2, baf, var5 != null ? var5 : var6, var3.jx());
      }
   }

   @Command(
      km = {"npc"},
      kv = "minecart (--offset offset)",
      kn = "",
      ks = {"minecart"},
      kr = 1,
      kq = 1,
      ko = "",
      fO = "nexusnpc.npc.minecart"
   )
   public void f(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"item"}) String var4) {
      if (!var3.l(MobType.class).getType().name().contains(aZf)) {
         throw new CommandUsageException();
      } else {
         if (var1.bz(bag)) {
            var3.mU().c(NPC$Metadata.MINECART_OFFSET, var1.bx(bag));
         }

         Messaging.b(var2, bah, var3.jx(), var3.mU().a(NPC$Metadata.MINECART_OFFSET, 0));
      }
   }

   @Command(
      km = {"npc"},
      ks = {"mirror"},
      kv = "mirror --name [true|false] --equipment [true|false]",
      kn = "",
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.mirror"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"name"}) Boolean var4, @Flag(kL = {"equipment"}) Boolean var5) {
      if (((gh)NexusCoreAPI.im()).pb() == null) {
         throw new CommandException(aXu);
      } else {
         MirrorTrait var6 = var3.l(MirrorTrait.class);
         if (var5 != null) {
            var6.setMirrorEquipment(var5);
         }

         if (var4 != null) {
            var6.setEnabled(true);
            var6.setMirrorName(var4);
            Messaging.b(var2, var4 ? bai : baj, var3.jx());
         } else {
            boolean var7 = !var6.isEnabled();
            var6.setEnabled(var7);
            Messaging.b(var2, var7 ? bak : bal, var3.jx());
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "mount (--onnpc <npc id|uuid>) (-d(ismount)) (-c(ancel))",
      kn = "",
      ks = {"mount"},
      kr = 1,
      kq = 1,
      ko = "cd",
      fO = "nexusnpc.npc.mount"
   )
   public void g(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"onnpc"}) String var4) {
      if (var1.a('d')) {
         if (var2 instanceof Player) {
            ((Player)var2).leaveVehicle();
         }
      } else if (var4 != null) {
         NPC var9;
         try {
            UUID var10 = UUID.fromString(var4);
            var9 = NexusCoreAPI.il().h(var10);
         } catch (IllegalArgumentException var8) {
            var9 = NexusCoreAPI.il().N(var1.bx(bam));
         }

         if (var9 == null || !var9.nv()) {
            throw new CommandException(Messaging.c(ban, var4));
         } else if (var9.equals(var3)) {
            throw new CommandException(bao);
         } else {
            var3.l(MountTrait.class).setMountedOn(var9.iE());
         }
      } else if (var1.a('c')) {
         var3.l(MountTrait.class).unmount();
      } else {
         boolean var5 = var3.o(Controllable.class) && var3.l(Controllable.class).isEnabled();
         if (!var5) {
            Messaging.b(var2, bap, var3.jx());
         } else if (!(var2 instanceof Player var6)) {
            throw new CommandException(aWD);
         } else {
            boolean var7 = var3.l(Controllable.class).mount(var6);
            if (!var7) {
               Messaging.b(var6, baq, var3.jx());
            }
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "moveto x:y:z:world | x y z world",
      kn = "",
      ks = {"moveto"},
      kr = 1,
      kw = {"x", "y", "z", "yaw", "pitch", "world"},
      fO = "nexusnpc.npc.moveto"
   )
   public void r(CommandContext var1, CommandSender var2, NPC var3) {
      if (!var3.nv()) {
         var3.a(var3.l(CurrentLocation.class).getLocation(), SpawnReason.COMMAND);
         if (!var3.nv()) {
            throw new CommandException(bas);
         }
      }

      Location var4 = var3.jw().getLocation();
      Location var5;
      if (var1.ky() > 1) {
         String[] var6 = (String[])Iterables.toArray(Splitter.on(':').split(var1.a(1, ':')), String.class);
         if (var6.length != 4 && var6.length != 3) {
            throw new CommandException(bat);
         }

         double var7 = Double.parseDouble(var6[0]);
         double var9 = Double.parseDouble(var6[1]);
         double var11 = Double.parseDouble(var6[2]);
         World var13 = var6.length == 4 ? Bukkit.getWorld(var6[3]) : var4.getWorld();
         if (var13 == null) {
            throw new CommandException(bau);
         }

         var5 = new Location(var13, var7, var9, var11, var4.getYaw(), var4.getPitch());
      } else {
         var5 = var4.clone();
         if (var1.bz(bav)) {
            var5.setX(var1.bw(bav));
         }

         if (var1.bz(baw)) {
            var5.setY(var1.bw(baw));
         }

         if (var1.bz(bax)) {
            var5.setZ(var1.bw(bax));
         }

         if (var1.bz(bay)) {
            var5.setYaw((float)var1.bw(bay));
         }

         if (var1.bz(baz)) {
            var5.setPitch((float)var1.bw(baz));
         }

         if (var1.bz(baA)) {
            World var14 = Bukkit.getWorld(var1.bv(baA));
            if (var14 == null) {
               throw new CommandException(bau);
            }

            var5.setWorld(var14);
         }
      }

      var3.a(var5, TeleportCause.COMMAND);
      lc.look(var3.jw(), var5.getYaw(), var5.getPitch());
      Messaging.b(var2, baB, var3.jx(), lp.x(var5));
   }

   @Command(
      km = {"npc"},
      ks = {"name", "hidename"},
      kv = "name (-h(over))",
      kn = "",
      kr = 1,
      kq = 1,
      ko = "h",
      fO = "nexusnpc.npc.name"
   )
   public void s(CommandContext var1, CommandSender var2, NPC var3) {
      String var4 = var3.mU().a(NPC$Metadata.NAMEPLATE_VISIBLE, true).toString();
      if (var1.a('h')) {
         var4 = aXb;
      } else {
         var4 = var4.equals(aXb) ? bab : "" + !Boolean.parseBoolean(var4);
      }

      var3.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, var4);
      var3.b(NPC$NPCUpdate.PACKET);
      Messaging.b(var2, baC, var4);
   }

   @Command(
      km = {"npc"},
      kn = "",
      kq = 0,
      fO = "nexusnpc.npc.info"
   )
   public void t(CommandContext var1, CommandSender var2, NPC var3) {
      Messaging.a(var2, lo.ak(var3.jx()));
      Messaging.a(var2, baD + var3.mY());
      EntityType var4 = var3.l(MobType.class).getType();
      Messaging.a(var2, baE + var3.iE());
      Messaging.a(var2, baF + var4);
      if (var3.nv()) {
         Location var5 = var3.jw().getLocation();
         String var6 = baG;
         Messaging.a(
            var2,
            String.format(
               var6,
               var5.getBlockX(),
               var5.getBlockY(),
               var5.getBlockZ(),
               lc.getYaw(var3.jw()),
               var5.getPitch(),
               lc.getHeadYaw(var3.jw()),
               var5.getWorld().getName()
            )
         );
      }

      Messaging.a(var2, baH);

      for (Trait var9 : var3.nd()) {
         String var7 = baI + var9.getName();
         Messaging.a(var2, var7);
      }
   }

   @Command(
      km = {"npc"},
      kv = "ocelot (--type type) (-s(itting), -n(ot sitting))",
      kn = "",
      ks = {"ocelot"},
      kr = 1,
      kq = 1,
      ku = true,
      ko = "sn",
      fO = "nexusnpc.npc.ocelot"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.OCELOT}
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"type"}) Type var4) {
      OcelotModifiers var5 = var3.l(OcelotModifiers.class);
      if (var1.a('s')) {
         var5.setSitting(true);
      } else if (var1.a('n')) {
         var5.setSitting(false);
      }

      if (var1.bz(aWN)) {
         if (var4 == null) {
            String var6 = lp.h(Type.values());
            throw new CommandException(baJ, var6);
         }

         var5.setType(var4);
         if (!var5.supportsOcelotType()) {
            Messaging.a(var2, baK);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "owner [uuid|SERVER]",
      kn = "",
      ks = {"owner"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.owner"
   )
   public void u(CommandContext var1, CommandSender var2, NPC var3) {
      Owner var4 = var3.l(Owner.class);
      if (var1.ky() == 1) {
         Messaging.b(var2, baL, var3.jx(), var4.getOwner());
      } else {
         UUID var6;
         if (var1.getString(1).equalsIgnoreCase(baM)) {
            var6 = null;
         } else {
            OfflinePlayer var5;
            if (!(var5 = Bukkit.getOfflinePlayer(var1.getString(1))).hasPlayedBefore() && !var5.isOnline()) {
               var6 = UUID.fromString(var1.getString(1));
            } else {
               var6 = var5.getUniqueId();
            }
         }

         if (var4.isOwnedBy(var6)) {
            throw new CommandException(baN, var6, var3.jx());
         } else {
            var4.setOwner(var6);
            boolean var7 = var6 == null;
            Messaging.b(var2, var7 ? baO : baP, var3.jx(), var6);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "packet --enabled [true|false]",
      kn = "",
      ks = {"packet"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.packet"
   )
   public void g(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"enabled"}) Boolean var4) {
      if (var4 == null) {
         var4 = !var3.o(PacketNPC.class);
      }

      if (var4) {
         var3.l(PacketNPC.class);
         Messaging.b(var2, baQ, var3.jx());
      } else {
         var3.p(PacketNPC.class);
         Messaging.b(var2, baR, var3.jx());
      }
   }

   @Command(
      km = {"npc"},
      kv = "painting (--art art)",
      kn = "",
      ks = {"painting"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.painting"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kS = {EntityType.PAINTING}
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"art"}) Art var4) {
      PaintingTrait var5 = var3.l(PaintingTrait.class);
      if (var4 != null) {
         var5.setArt(var4);
         Messaging.b(var2, baS, var3.jx(), var4);
      } else {
         throw new CommandUsageException();
      }
   }

   @Command(
      km = {"npc"},
      kv = "passive (--set [true|false])",
      kn = "",
      ks = {"passive"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.passive"
   )
   public void h(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"set"}) Boolean var4) {
      boolean var5 = var4 != null ? var4 : !var3.mU().a(NPC$Metadata.DAMAGE_OTHERS, true);
      var3.mU().c(NPC$Metadata.DAMAGE_OTHERS, var5);
      Messaging.b(var2, var5 ? baT : baU, var3.jx());
   }

   @Command(
      km = {"npc"},
      kv = "pathopt --avoid-teleporting [true|false] --avoid-water [true|false] --attack-delay-duration [duration] --destination-teleport-margin [margin] --open-doors [true|false] --path-range [range] --stationary-ticks [ticks] --attack-range [range] --distance-margin [margin] --path-distance-margin [margin] --pathfinder-type [NEXUS|MINECRAFT] --falling-distance [distance]",
      kn = "",
      ks = {"pathopt", "po", "patho"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.pathfindingoptions"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"path-range"}) Float var4,
      @Flag(kL = {"avoid-water"}) Boolean var5,
      @Flag(kL = {"avoid-teleporting"}) Boolean var6,
      @Flag(kL = {"open-doors"}) Boolean var7,
      @Flag(kL = {"stationary-ticks"}) Integer var8,
      @Flag(kL = {"destination-teleport-margin"}) Double var9,
      @Flag(kL = {"distance-margin"}) Double var10,
      @Flag(kL = {"attack-delay-duration"}) Duration var11,
      @Flag(kL = {"path-distance-margin"}) Double var12,
      @Flag(kL = {"attack-range"}) Double var13,
      @Flag(kL = {"falling-distance"}) Integer var14,
      @Flag(kL = {"pathfinder-type"}) PathfinderType var15
   ) {
      String var16 = "";
      if (var6 != null) {
         var3.mU().c(NPC$Metadata.DISABLE_DEFAULT_STUCK_ACTION, var6);
         if (var6) {
            var3.jn().iI().a(null);
            var16 = var16 + Messaging.c(baV, var3.jx());
         } else {
            var3.jn().iI().a(TeleportStuckAction.apo);
            var16 = var16 + Messaging.c(baW, var3.jx());
         }
      }

      if (var5 != null) {
         var3.jn().iI().r(var5);
         var16 = var16 + Messaging.c(var5 ? baX : baY, var3.jx());
      }

      if (var11 != null) {
         var3.jn().iI().x0(SpigotUtil.toTicks(var11));
         var16 = var16 + Messaging.c(baZ, var3.jx(), SpigotUtil.toTicks(var11));
      }

      if (var7 != null) {
         var3.mU().c(NPC$Metadata.PATHFINDER_OPEN_DOORS, var7);
         var16 = var16 + Messaging.c(var7 ? bba : baX, var3.jx());
      }

      if (var8 != null) {
         if (var8 < 0) {
            throw new CommandUsageException();
         }

         var3.jn().iI().y0(var8);
         var16 = var16 + aYK + Messaging.c(bbb, var3.jx(), var8);
      }

      if (var9 != null) {
         if (var9 < 0.0) {
            throw new CommandUsageException();
         }

         var3.jn().iI().i(var9);
         var16 = var16 + aYK + Messaging.c(bbc, var3.jx(), var9);
      }

      if (var10 != null) {
         if (var10 < 0.0) {
            throw new CommandUsageException();
         }

         var3.jn().iI().j(var10);
         var16 = var16 + aYK + Messaging.c(bbd, var3.jx(), var10);
      }

      if (var4 != null) {
         if (var4 < 1.0F) {
            throw new CommandUsageException();
         }

         var3.jn().iI().e(var4);
         var16 = var16 + aYK + Messaging.c(bbe, var4);
      }

      if (var12 != null) {
         if (var12 < 0.0) {
            throw new CommandUsageException();
         }

         var3.jn().iI().k(var12);
         var16 = var16 + aYK + Messaging.c(bbf, var3.jx(), var12);
      }

      if (var13 != null) {
         if (var13 < 0.0) {
            throw new CommandUsageException();
         }

         var3.jn().iI().h(var13);
         var16 = var16 + aYK + Messaging.c(bbg, var3.jx(), var13);
      }

      if (var15 != null) {
         var3.jn().iI().a(var15);
         var16 = var16 + aYK + Messaging.c(bbh, var3.jx(), var15);
      }

      if (var14 != null) {
         var3.jn().iI().x1(var14);
         var16 = var16 + aYK + Messaging.c(bbi, var3.jx(), var14);
      }

      if (var16.isEmpty()) {
         throw new CommandUsageException();
      } else {
         Messaging.a(var2, var16.trim());
      }
   }

   @Command(
      km = {"npc"},
      kv = "pathto me | here | cursor | [x] [y] [z] (--margin [distance margin]) (-s[traight line])",
      kn = "",
      ks = {"pathto"},
      kr = 2,
      kq = 4,
      ko = "s",
      fO = "nexusnpc.npc.pathto"
   )
   public void b(
      CommandContext var1, CommandSender var2, NPC var3, @Arg(value = 1,ki = {"me", "here", "cursor"}) String var4, @Flag(kL = {"margin"}) Double var5
   ) {
      Location var6 = var3.nr();
      if (var1.ky() == 2) {
         if (!var4.equalsIgnoreCase(bbj) && !var4.equalsIgnoreCase(bbk)) {
            if (!var4.equalsIgnoreCase(bbl)) {
               throw new CommandUsageException();
            }

            var6 = ((Player)var2).getTargetBlockExact(32).getLocation();
         } else {
            var6 = var1.kC();
         }
      } else {
         var6.setX(var1.getDouble(1));
         var6.setY(var1.getDouble(2));
         var6.setZ(var1.getDouble(3));
      }

      if (var1.a('s')) {
         var3.jn().d(var6);
      } else {
         var3.jn().setTarget(var6);
      }

      if (var5 != null) {
         var3.jn().iK().j(var5);
      }
   }

   @Command(
      km = {"npc"},
      kv = "pausepathfinding --onrightclick [true|false] --when-player-within [range in blocks] --pauseduration [duration] --lockoutduration [duration]",
      kn = "",
      ks = {"pausepathfinding"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.pausepathfinding"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"onrightclick"}) Boolean var4,
      @Flag(kL = {"when-player-within"}) Double var5,
      @Flag(kL = {"pauseduration"}) Duration var6,
      @Flag(kL = {"lockoutduration"}) Duration var7
   ) {
      PausePathfindingTrait var8 = var3.l(PausePathfindingTrait.class);
      if (var5 != null) {
         if (var5 <= 0.0 && var5 != -1.0) {
            throw new CommandException(bbm);
         }

         var8.setPlayerRange(var5);
         Messaging.b(var2, bbn, var3.jx(), var5);
      }

      if (var4 != null) {
         var8.setPauseOnRightClick(var4);
         Messaging.b(var2, var4 ? bbo : bbp, var3.jx());
      }

      if (var7 != null) {
         var8.setLockoutDuration(SpigotUtil.toTicks(var7));
         Messaging.b(var2, bbq, var3.jx(), var7);
      }

      if (var6 != null) {
         var8.setPauseDuration(SpigotUtil.toTicks(var6));
         Messaging.b(var2, bbr, var3.jx(), var6);
      }
   }

   @Command(
      km = {"npc"},
      kv = "pickupitems (--set [true|false])",
      kn = "",
      ks = {"pickupitems"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.pickupitems"
   )
   public void i(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"set"}) Boolean var4) {
      boolean var5 = var4 == null ? !var3.mU().a(NPC$Metadata.PICKUP_ITEMS, !var3.nt()) : var4;
      var3.mU().c(NPC$Metadata.PICKUP_ITEMS, var5);
      Messaging.b(var2, var5 ? bbs : bbt, var3.jx());
   }

   @Command(
      km = {"npc"},
      kv = "panimate [animation]",
      kn = "",
      ks = {"panimate"},
      kr = 2,
      kq = 2,
      fO = "nexusnpc.npc.panimate"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kS = {EntityType.PLAYER}
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) lh var4) {
      if (var4 == null) {
         Messaging.a(var2, bbu, lp.h(lh.values()));
      } else {
         var4.play((Player)var3.jw(), 64);
      }
   }

   @Command(
      km = {"npc"},
      kv = "playerfilter -a(llowlist) -e(mpty) -d(enylist) --add [uuid] --remove [uuid] --addpermission [permission] --removepermission [permission] --addgroup [group] --removegroup [group] -c(lear) --applywithin [blocks range]",
      kn = "",
      ks = {"playerfilter"},
      kr = 1,
      kq = 1,
      ko = "adce",
      fO = "nexusnpc.npc.playerfilter"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"add"}) UUID var4,
      @Flag(kL = {"remove"}) UUID var5,
      @Flag(kL = {"removegroup"}) String var6,
      @Flag(kL = {"addgroup"}) String var7,
      @Flag(kL = {"addpermission"}) String var8,
      @Flag(kL = {"removepermission"}) String var9,
      @Flag(kL = {"applywithin"}) Double var10
   ) {
      PlayerFilter var11 = var3.l(PlayerFilter.class);
      if (var4 != null) {
         var11.addPlayer(var4);
         Messaging.b(var2, bbv, var4, var3.jx());
      }

      if (var5 != null) {
         var11.removePlayer(var5);
         Messaging.b(var2, bbw, var5, var3.jx());
      }

      if (var7 != null) {
         var11.addGroup(var7);
         Messaging.b(var2, bbx, var7, var3.jx());
      }

      if (var6 != null) {
         var11.removeGroup(var6);
         Messaging.b(var2, bby, var6, var3.jx());
      }

      if (var8 != null) {
         var11.addPermission(var8);
         Messaging.b(var2, bbz, var8, var3.jx());
      }

      if (var9 != null) {
         var11.removePermission(var9);
         Messaging.b(var2, bbA, var9, var3.jx());
      }

      if (var10 != null) {
         var11.setApplyRange(var10);
         Messaging.b(var2, bbB, var3.jx(), var10);
      }

      if (var1.a('e')) {
         var11.setPlayers(Collections.emptySet());
         Messaging.b(var2, bbC, var3.jx());
      }

      if (var1.a('a')) {
         var11.setAllowlist();
         Messaging.b(var2, bbD, var3.jx());
      }

      if (var1.a('d')) {
         var11.setDenylist();
         Messaging.b(var2, bbE, var3.jx());
      }

      if (var1.a('c')) {
         var11.clear();
         Messaging.b(var2, bbF, var3.jx());
      }
   }

   @Command(
      km = {"npc"},
      kv = "playerlist (-a(dd),r(emove))",
      kn = "",
      ks = {"playerlist"},
      kr = 1,
      kq = 1,
      ko = "ar",
      fO = "nexusnpc.npc.playerlist"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kS = {EntityType.PLAYER}
   )
   public void v(CommandContext var1, CommandSender var2, NPC var3) {
      boolean var4 = !var3.nw();
      if (var1.a('a')) {
         var4 = false;
      } else if (var1.a('r')) {
         var4 = true;
      }

      var3.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, var4);
      if (var3.nv()) {
         lc.addOrRemoveFromPlayerList(var3.jw(), var4);
      }

      Messaging.b(var2, var4 ? bbG : bbH, var3.jx());
   }

   @Command(
      km = {"npc"},
      kv = "playsound [sound] (category) (volume) (pitch) (--to [player]) (--at x:y:z:world)",
      kn = "",
      ks = {"playsound"},
      kr = 2,
      kq = 5,
      fO = "nexusnpc.npc.playsound"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Arg(1) String var4,
      @Arg(value = 2,kk = "master") SoundCategory var5,
      @Arg(value = 3,kk = "1") Float var6,
      @Arg(value = 4,kk = "1") Float var7,
      @Flag(kL = {"to"}) String var8,
      @Flag(kL = {"at"}) Location var9
   ) {
      if (var8 != null) {
         Player var13;
         try {
            UUID var11 = UUID.fromString(var8);
            var13 = Bukkit.getPlayer(var11);
         } catch (IllegalArgumentException var12) {
            var13 = Bukkit.getPlayerExact(var8);
         }

         if (var13 != null) {
            var13.playSound(var9 == null ? var3.nr() : var9, var4, var5, var6, var7);
         }
      } else {
         Location var10 = var9 == null ? var3.nr() : var9;
         var10.getWorld().playSound(var10, var4, var5, var6, var7);
      }
   }

   @Command(
      km = {"npc"},
      kv = "pose (--save [name] (-d) | --mirror [name] (-d) | --assume [name] | --remove [name] | --default [name]) (--yaw yaw) (--pitch pitch) (-a)",
      kn = "",
      ko = "ad",
      ks = {"pose"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.pose"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"save"}) String var4,
      @Flag(kL = {"mirror"}) String var5,
      @Flag(kL = {"assume"}) String var6,
      @Flag(kL = {"remove"}) String var7,
      @Flag(kL = {"default"}) String var8,
      @Flag(kL = {"yaw"}) Float var9,
      @Flag(kL = {"pitch"}) Float var10
   ) {
      Poses var11 = var3.l(Poses.class);
      if (var4 != null) {
         if (var4.isEmpty()) {
            throw new CommandException(bbI);
         }

         Location var12 = var3.nr();
         if (var9 != null) {
            var12.setYaw(var9);
         }

         if (var10 != null) {
            var12.setPitch(var10);
         }

         if (!var11.addPose(var4, var12, var1.a('d'))) {
            throw new CommandException(bbK, var4);
         }

         Messaging.b(var2, bbJ);
      } else if (var5 != null) {
         if (var5.isEmpty()) {
            throw new CommandException(bbI);
         }

         if (var1.kC() == null) {
            throw new ServerCommandException();
         }

         if (!var11.addPose(var5, var1.kC(), var1.a('d'))) {
            throw new CommandException(bbK, var5);
         }

         Messaging.b(var2, bbJ);
      } else if (var8 != null) {
         if (!var11.hasPose(var8)) {
            throw new CommandException(bbL, var8);
         }

         var11.setDefaultPose(var8);
         Messaging.b(var2, bbM, var8);
      } else if (var6 != null) {
         if (var6.isEmpty()) {
            throw new CommandException(bbI);
         }

         if (!var11.hasPose(var6)) {
            throw new CommandException(bbL, var6);
         }

         var11.assumePose(var6);
      } else if (var7 != null) {
         if (var7.isEmpty()) {
            throw new CommandException(bbI);
         }

         if (!var11.removePose(var7)) {
            throw new CommandException(bbL, var7);
         }

         Messaging.b(var2, bbN);
      } else if (!var1.a('a')) {
         var11.describe(var2, var1.z(1, 1));
      }

      if (var1.a('a')) {
         if (var1.kC() == null) {
            throw new ServerCommandException();
         }

         var11.assumePose(var1.kC());
      }
   }

   @Command(
      km = {"npc"},
      kv = "powered (--set true|false)",
      kn = "",
      ks = {"powered"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.powered"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kS = {EntityType.CREEPER}
   )
   public void j(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"set"}) Boolean var4) {
      boolean var5 = var4 != null ? var4 : !var3.l(Powered.class).isPowered();
      var3.l(Powered.class).setPowered(var5);
      Messaging.b(var2, var5 ? bbO : bbP);
   }

   @Command(
      km = {"npc"},
      kv = "rabbittype [type]",
      kn = "",
      ks = {"rabbittype", "rbtype"},
      kr = 2,
      fO = "nexusnpc.npc.rabbittype"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.RABBIT}
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) org.bukkit.entity.Rabbit.Type var4) {
      if (var4 == null) {
         throw new CommandException(bbQ, lp.h(org.bukkit.entity.Rabbit.Type.values()));
      } else {
         var3.l(RabbitType.class).setType(var4);
         Messaging.b(var2, bbR, var3.jx(), var4.name());
      }
   }

   @Command(
      km = {"npc"},
      kv = "remove|rem (all|id|name| --owner [owner] | --eid [entity uuid] | --world [world])",
      kn = "",
      ks = {"remove", "rem"},
      kr = 1,
      kq = 2
   )
   @Requirements
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"owner"}) String var4,
      @Flag(kL = {"eid"}) UUID var5,
      @Flag(kL = {"world"}) String var6,
      @Arg(value = 1,ki = {"all"}) String var7
   ) {
      if (var4 != null) {
         UUID var17 = null;

         try {
            var17 = UUID.fromString(var4);
         } catch (IllegalArgumentException var12) {
            try {
               var17 = Bukkit.getOfflinePlayer(var4).getUniqueId();
            } catch (Exception var11) {
            }
         }

         for (NPC var20 : Lists.newArrayList(NexusCoreAPI.il())) {
            if (var20.l(Owner.class).isOwnedBy(var2) && (var17 != null && var20.l(Owner.class).isOwnedBy(var17) || var20.l(Owner.class).isOwnedBy(var4))) {
               this.aUI.a(var2, new gP(var20));
               var20.j(var2);
            }
         }

         Messaging.b(var2, bbS);
      } else if (var6 != null) {
         for (NPC var18 : Lists.newArrayList(NexusCoreAPI.il())) {
            Location var10 = var18.nr();
            if (var10 != null
               && var18.l(Owner.class).isOwnedBy(var2)
               && var10.getWorld() != null
               && (var10.getWorld().getUID().toString().equals(var6) || var10.getWorld().getName().equalsIgnoreCase(var6))) {
               this.aUI.a(var2, new gP(var18));
               var18.j(var2);
            }
         }

         Messaging.b(var2, bbS);
      } else if (var5 != null) {
         Entity var15 = Bukkit.getServer().getEntity(var5);
         if (var15 != null && (var3 = NexusCoreAPI.il().e(var15)) != null && var3.l(Owner.class).isOwnedBy(var2)) {
            this.aUI.a(var2, new gP(var3));
            var3.j(var2);
            Messaging.b(var2, bbT, var3.jx(), var3.mY());
         } else {
            Messaging.a(var2, bbU);
         }
      } else if (var1.ky() != 2) {
         if (var3 == null) {
            throw new CommandException(aXt);
         } else if (!(var2 instanceof ConsoleCommandSender) && !var3.l(Owner.class).isOwnedBy(var2)) {
            throw new CommandException(bbX);
         } else if (!var2.hasPermission(bbY) && !var2.hasPermission(aVK)) {
            throw new NoPermissionsException();
         } else {
            this.aUI.a(var2, new gP(var3));
            var3.j(var2);
            Messaging.b(var2, bbT, var3.jx(), var3.mY());
         }
      } else {
         if (aWk.equalsIgnoreCase(var7)) {
            if (!var2.hasPermission(bbV) && !var2.hasPermission(aVK)) {
               throw new NoPermissionsException();
            }

            for (NPC var9 : NexusCoreAPI.il()) {
               this.aUI.a(var2, new gP(var9));
            }

            NexusCoreAPI.il().nz();
            Messaging.b(var2, bbW);
         } else {
            gC var14 = var2x -> {
               if (var2x == null) {
                  throw new CommandException(aXt);
               } else if (!(var2 instanceof ConsoleCommandSender) && !var2x.l(Owner.class).isOwnedBy(var2)) {
                  throw new CommandException(bbX);
               } else if (!var2.hasPermission(bbY) && !var2.hasPermission(aVK)) {
                  throw new NoPermissionsException();
               } else {
                  this.aUI.a(var2, new gP(var2x));
                  var2x.j(var2);
                  Messaging.b(var2, bbT, var2x.jx(), var2x.mY());
               }
            };
            gB.a(var14, NexusCoreAPI.il(), var2, var1, var1.getString(1));
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "rename [name]",
      kn = "",
      ks = {"rename"},
      kr = 2,
      fO = "nexusnpc.npc.rename"
   )
   public void w(CommandContext var1, CommandSender var2, NPC var3) {
      String var4 = var3.jx();
      String var5 = var1.E(1);
      int var6 = SpigotUtil.d(var3.l(MobType.class).getType());
      if (Placeholders.a(Messaging.K(var5), var2, var3).length() > var6) {
         Messaging.a(var2, aWQ, var6);
         var5 = var5.substring(0, var6);
      }

      var3.s0(var5);
      Messaging.b(var2, bbZ, var4, var5);
   }

   @Command(
      km = {"npc"},
      kv = "respawn [delay]",
      kn = "",
      ks = {"respawn"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.respawn"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) Duration var4) {
      if (var4 != null) {
         var3.mU().c(NPC$Metadata.RESPAWN_DELAY, SpigotUtil.toTicks(var4));
         Messaging.b(var2, bca, SpigotUtil.toTicks(var4));
      } else {
         Messaging.b(var2, bcb, var3.mU().a(NPC$Metadata.RESPAWN_DELAY, -1));
      }
   }

   @Command(
      km = {"npc"},
      kv = "rotate (--towards [x,y,z]) (--toentity [name|uuid|me]) (--body [yaw]) (--head [yaw]) (--pitch [pitch]) (-s(mooth))",
      kn = "",
      ko = "s",
      ks = {"rotate"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.rotate"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"body"}) Float var4,
      @Flag(kL = {"head"}) Float var5,
      @Flag(kL = {"pitch"}) Float var6,
      @Flag(kL = {"towards"}) Location var7,
      @Flag(kL = {"toentity"}) String var8
   ) {
      if (var1.a('s')) {
         if (var6 == null) {
            var6 = var3.nr().getPitch();
         }

         if (var4 == null) {
            if (var5 != null) {
               var4 = var5;
            } else {
               var4 = lc.getHeadYaw(var3.jw());
            }
         }

         var3.l(RotationTrait.class).getPhysicalSession().a(var4, var6);
      } else {
         if (var8 != null) {
            if (var8.equals(bbj)) {
               var7 = var1.kC();
            } else {
               try {
                  UUID var9 = UUID.fromString(var8);
                  var7 = Bukkit.getPlayer(var9).getLocation();
               } catch (IllegalArgumentException var10) {
                  var7 = Bukkit.getPlayerExact(var8).getLocation();
               }
            }
         }

         if (var7 != null) {
            var3.l(RotationTrait.class).getPhysicalSession().n(var7);
         } else {
            if (var4 != null) {
               lc.setBodyYaw(var3.jw(), var4);
               if (var3.jw().getType() == EntityType.PLAYER) {
                  lc.a(var3.jw(), var4, var3.jw().getLocation().getPitch(), null);
                  lh.ARM_SWING.play((Player)var3.jw());
               }
            }

            if (var6 != null) {
               lc.setPitch(var3.jw(), var6);
            }

            if (var5 != null) {
               lc.setHeadYaw(var3.jw(), var5);
            }
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "rotationsettings [linear|immediate] (--link_body) (--head_only) (--lock_pitch) (--max_pitch_per_tick) (--max_yaw_per_tick) (--pitch_range) (--yaw_range)",
      kn = "",
      ks = {"rotationsettings"},
      kr = 2,
      kq = 2,
      fO = "nexusnpc.npc.rotationsettings"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Arg(value = 1,ki = {"linear", "immediate"}) String var4,
      @Flag(kL = {"link_body"}) Boolean var5,
      @Flag(kL = {"lock_pitch"}) Boolean var6,
      @Flag(kL = {"head_only"}) Boolean var7,
      @Flag(kL = {"max_pitch_per_tick"}) Float var8,
      @Flag(kL = {"max_yaw_per_tick"}) Float var9,
      @Flag(kL = {"pitch_range"},kl = Arg$FloatArrayFlagValidator.class) float[] var10,
      @Flag(kL = {"yaw_range"},kl = Arg$FloatArrayFlagValidator.class) float[] var11
   ) {
      if (!bcc.equalsIgnoreCase(var4) && !bcd.equalsIgnoreCase(var4)) {
         throw new CommandUsageException();
      } else {
         iX var12 = var3.l(RotationTrait.class).getGlobalParameters();
         var12.am(bcd.equalsIgnoreCase(var4));
         if (var5 != null) {
            var12.an(var5);
         }

         if (var7 != null) {
            var12.al(var7);
         }

         if (var6 != null) {
            var12.ao(var6);
         }

         if (var8 != null) {
            var12.k(var8);
         }

         if (var9 != null) {
            var12.l(var9);
         }

         if (var10 != null) {
            var12.a(var10);
         }

         if (var11 != null) {
            var12.b(var11);
         }

         Messaging.b(var2, bce, var12.qF());
      }
   }

   @Command(
      km = {"npc"},
      kv = "scaledmaxhealth [health]",
      kn = "",
      ks = {"scaledmaxhealth"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.scaledmaxhealth"
   )
   public void b(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) Double var4) {
      var3.l(ScaledMaxHealthTrait.class).setMaxHealth(var4);
      Messaging.b(var2, bcf, var4);
   }

   @Command(
      km = {"npc"},
      kv = "select|sel [id|name] (--range range) (--registry [name])",
      kn = "",
      ks = {"select", "sel"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.select"
   )
   @Requirements
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"range"},kk = "15") double var4, @Flag(kL = {"registry"}) String var6) {
      gC var7 = var3x -> {
         if (var3x == null) {
            throw new CommandException(bbU);
         } else if (var3 != null && var3x.mY() == var3.mY()) {
            throw new CommandException(bea);
         } else {
            this.aUJ.d(var2, var3x);
            if (!gw.SELECTION_MESSAGE.asString().isEmpty()) {
               Messaging.a(var2, gw.SELECTION_MESSAGE.asString(), var3x);
            }
         }
      };
      NPCRegistry var8 = var6 != null ? NexusCoreAPI.bo(var6) : NexusCoreAPI.il();
      if (var8 == null) {
         throw new CommandException(bcg, var1.bv(bch));
      } else {
         if (var1.ky() <= 1) {
            if (var1.kC() == null) {
               throw new ServerCommandException();
            }

            Location var9 = var1.kC();
            if (aUN && var2 instanceof Player) {
               Location var10 = ((Player)var2).getEyeLocation();
               RayTraceResult var11 = var10.getWorld().rayTraceEntities(var10, var10.getDirection(), var4, 0.1, var1x -> !var1x.equals(var2));
               if (var11 != null && var8.f(var11.getHitEntity())) {
                  NPC var15 = var8.e(var11.getHitEntity());
                  if (var15.o(ClickRedirectTrait.class)) {
                     var15 = var15.n(ClickRedirectTrait.class).getRedirectToNPC();
                  }

                  var7.run(var15);
                  return;
               }
            }

            List var13 = var9.getWorld().getNearbyEntities(var9, var4, var4, var4).stream().map(var8::e).filter(Objects::nonNull).collect(Collectors.toList());
            var13.sort((var1x, var2x) -> Double.compare(var1x.jw().getLocation().distanceSquared(var9), var2x.jw().getLocation().distanceSquared(var9)));
            Iterator var14 = var13.iterator();
            if (var14.hasNext()) {
               NPC var12 = (NPC)var14.next();
               if (var12.o(ClickRedirectTrait.class)) {
                  var12 = var12.n(ClickRedirectTrait.class).getRedirectToNPC();
               }

               var7.run(var12);
            }
         } else {
            gB.a(var7, var8, var2, var1, var1.getString(1));
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "setequipment (-c(osmetic)) [slot] [item]",
      kn = "",
      ko = "c",
      ks = {"setequipment"},
      kr = 2,
      kq = 3,
      fO = "nexusnpc.npc.setequipment"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) Equipment$EquipmentSlot var4, @Arg(2) ItemStack var5) {
      if (var4 == null) {
         throw new CommandUsageException();
      } else {
         if (var1.ky() == 3 && var1.getString(2).equalsIgnoreCase(bci)) {
            if (!(var2 instanceof Player)) {
               throw new ServerCommandException();
            }

            var5 = ((Player)var2).getItemInHand().clone();
         }

         if (var1.a('c')) {
            var3.l(Equipment.class).setCosmetic(var4, var5);
            Messaging.b(var2, bcj, var4, var5);
         } else {
            var3.l(Equipment.class).set(var4, var5);
            Messaging.b(var2, bck, var4, var5);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "sheep (--color [color]) (--sheared [sheared])",
      kn = "",
      ks = {"sheep"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.sheep"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.SHEEP}
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"color"}) DyeColor var4, @Flag(kL = {"sheared"}) Boolean var5) {
      SheepTrait var6 = var3.l(SheepTrait.class);
      boolean var7 = false;
      if (var5 != null) {
         var6.setSheared(var5);
         var7 = true;
      }

      if (var1.bz(aYT)) {
         if (var4 != null) {
            var6.setColor(var4);
            Messaging.b(var2, bcl, lp.a(var4));
         } else {
            Messaging.a(var2, bcm, lp.h(DyeColor.values()));
         }

         var7 = true;
      }

      if (!var7) {
         throw new CommandException();
      }
   }

   @Command(
      km = {"npc"},
      kv = "shop (edit|show|delete|copyfrom) (name) (new_name)",
      kn = "",
      ks = {"shop"},
      kr = 1,
      kq = 4,
      fO = "nexusnpc.npc.shop"
   )
   @Requirements(
      kQ = false,
      kP = true
   )
   public void h(CommandContext var1, CommandSender var2, NPC var3, @Arg(value = 1,ki = {"edit", "show", "delete", "copyfrom"}) String var4) {
      Player var5 = var2 instanceof Player ? (Player)var2 : null;
      if (var1.ky() == 1) {
         if (var5 == null) {
            throw new CommandException(aWD);
         } else {
            if (var3 != null) {
               var3.l(ShopTrait.class).getDefaultShop().display(var5);
            }
         }
      } else {
         ja var6 = var3 != null ? var3.l(ShopTrait.class).getDefaultShop() : null;
         if (var1.ky() >= 3) {
            var6 = this.aUK.getShop(var1.getString(2));
            if (var6 == null && var4.equalsIgnoreCase(bcn)) {
               if (var5 == null) {
                  throw new CommandException(aWD);
               }

               var6 = this.aUK.bD(var1.getString(2));
               if (!var6.c(var3, var5)) {
                  this.aUK.a(var6);
                  throw new NoPermissionsException();
               }
            }
         }

         if (var6 == null) {
            throw new CommandException(bco, var1.ky() >= 3 ? var1.getString(2) : "");
         } else {
            if (var4.equalsIgnoreCase(bcp)) {
               if (!var6.c(var3, var2)) {
                  throw new NoPermissionsException();
               }

               this.aUK.a(var6);
               Messaging.b(var2, bcq, var6.jx());
            } else if (var4.equalsIgnoreCase(bcn)) {
               if (var5 == null) {
                  throw new CommandException(aWD);
               }

               if (!var6.c(var3, var5)) {
                  throw new NoPermissionsException();
               }

               var6.a(var3 == null ? null : var3.l(ShopTrait.class), var5);
            } else if (var4.equalsIgnoreCase(bcr)) {
               if (!var6.c(var3, var2) || !var3.l(ShopTrait.class).getDefaultShop().c(var3, var2)) {
                  throw new NoPermissionsException();
               }

               String var7 = var1.ky() == 4 ? var1.getString(3) : UUID.randomUUID().toString();
               MemoryDataKey var8 = new MemoryDataKey().C(var7);
               PersistenceLoader.a(var6, var8);
               ja var9 = PersistenceLoader.a(ja.class, var8);
               var3.l(ShopTrait.class).setDefaultShop(var9);
            } else {
               if (!var4.equalsIgnoreCase(bcs)) {
                  throw new CommandUsageException();
               }

               if (var1.ky() == 4) {
                  var5 = Bukkit.getPlayer(var1.getString(3));
                  if (var5 == null) {
                     throw new CommandException(bct, var1.getString(3));
                  }
               }

               if (var5 == null) {
                  throw new CommandException(aWD);
               }

               var6.display(var5);
            }
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "shopitem [shop name/id|all] [reset_purchases] [item index|all] (--page [page])",
      kn = "",
      ks = {"shopitem"},
      kr = 4,
      kq = 5,
      fO = "nexusnpc.npc.shopitem"
   )
   @Requirements(
      kQ = false,
      kP = true
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Arg(1) String var4,
      @Arg(value = 2,ki = {"reset_purchases"}) String var5,
      @Arg(3) String var6,
      @Flag(kL = {"page"}) Integer var7,
      @Flag(kL = {"player"}) UUID var8
   ) {
      if (!aWk.equals(var4) && this.aUK.getShop(var4) == null) {
         throw new CommandException(bco, var4);
      } else {
         if (var7 == null || var7 < 1) {
            var7 = 1;
         }

         var7 = var7 - 1;

         for (ja var10 : var4.equals(aWk)
            ? Iterables.concat(this.aUK.globalShops.values(), this.aUK.npcShops.values())
            : ImmutableList.of(this.aUK.getShop(var4))) {
            if (!var10.c(var3, var2)) {
               throw new NoPermissionsException();
            }

            Stream var11 = null;
            if (var6.equals(aWk)) {
               var11 = var10.qL().stream().flatMap(var0 -> var0.qW().stream());
            } else {
               je var12 = var10.qL().get(var7);
               if (var7 < var10.qL().size()) {
                  throw new CommandException(bcu, var7 + 1, var10.qL().size());
               }

               jc var13 = var12.aF(Integer.parseInt(var6) + 1);
               if (var13 == null) {
                  throw new CommandException(bcv, var6);
               }

               var11 = Stream.of(var13);
            }

            if (bcw.equals(var5)) {
               var11.forEach(var0 -> var0.qT());
            } else {
               if (!bcx.equals(var5)) {
                  throw new CommandUsageException();
               }

               var11.forEach(var1x -> var1x.p(var8));
            }
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "showshop (name)",
      kn = "",
      ks = {"showshop"},
      kr = 2,
      kq = 2,
      fO = "nexusnpc.npc.showshop"
   )
   @Requirements(
      kQ = false,
      kP = true
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) String var4, @Flag(kL = {"player"}) String var5) {
      Player var6 = null;
      if (var5 != null) {
         if (!var2.hasPermission(bcy)) {
            throw new NoPermissionsException();
         }

         var6 = Bukkit.getPlayer(var5);
      } else if (var2 instanceof Player) {
         var6 = (Player)var2;
      }

      if (var6 == null) {
         throw new CommandException(bct);
      } else if (var4 == null && var3 == null) {
         throw new CommandException(bco, "");
      } else {
         ja var7 = var4 == null && var3 != null ? var3.l(ShopTrait.class).getDefaultShop() : this.aUK.getShop(var4);
         if (var7 == null) {
            throw new CommandException(bco, var4);
         } else {
            var7.display(var6);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "sitting (--explicit [true|false]) (--at [at])",
      kn = "",
      ks = {"sitting"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.sitting"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"explicit"}) Boolean var4, @Flag(kL = {"at"}) Location var5) {
      SitTrait var6 = var3.l(SitTrait.class);
      boolean var7 = var4 != null ? var4 : !var6.isSitting();
      if (!var7) {
         var6.setSitting(null);
         Messaging.b(var2, bcz, var3.jx());
      } else {
         if (var5 == null) {
            var5 = var3.nr();
         }

         var6.setSitting(var5);
         Messaging.b(var2, bcA, var3.jx(), lp.x(var5));
      }
   }

   @Command(
      km = {"npc"},
      kv = "skin (-e(xport) -c(lear) -l(atest) -s(kull) -b(edrock) -u(rl)) [name] (or --url [url] --file [file] (-s(lim)) or -t [uuid/name] [data] [signature])",
      kn = "",
      ks = {"skin"},
      kr = 1,
      kq = 4,
      ko = "clusbet",
      fO = "nexusnpc.npc.skin"
   )
   public void b(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"url"}) String var4, @Flag(kL = {"file"}) String var5) {
      EntityType var6 = var3.nq();
      if (var6 != EntityType.PLAYER && !var6.name().equals(bcB)) {
         throw new RequirementMissingException(Messaging.c(aXH, lp.a(var6)));
      } else {
         String var7 = var3.jx();
         SkinTrait var8 = var3.l(SkinTrait.class);
         if (var1.a('c')) {
            var8.clearTexture();
            Messaging.b(var2, bcC);
         } else if (var1.a('u')) {
            if (var8.getTexture() == null) {
               throw new CommandException(bcD);
            } else {
               try {
                  JSONObject var27 = (JSONObject)new JSONParser().parse(new String(BaseEncoding.base64().decode(var8.getTexture())));
                  JSONObject var29 = (JSONObject)var27.get(bcE);
                  JSONObject var30 = (JSONObject)var29.get(bcF);
                  URL var31 = URI.create(var30.get(bcG).toString().replace(bcH, "")).toURL();
                  Messaging.a(var2, var31);
               } catch (Exception var21) {
                  throw new CommandException(bcI + var21.getMessage());
               }
            }
         } else if (var1.a('e')) {
            if (var8.getTexture() == null) {
               throw new CommandException(bcD);
            } else {
               File var26 = new File(NexusCoreAPI.ie(), bcJ);
               File var28 = var5 == null ? new File(var26, var3.iE().toString() + bcK) : new File(var26, var5);
               if (this.b(var28, var26) && var28.getName().endsWith(bcK)) {
                  try {
                     JSONObject var11 = (JSONObject)new JSONParser().parse(new String(BaseEncoding.base64().decode(var8.getTexture())));
                     JSONObject var12 = (JSONObject)var11.get(bcE);
                     JSONObject var13 = (JSONObject)var12.get(bcF);
                     URL var14 = URI.create(var13.get(bcG).toString().replace(bcH, "")).toURL();
                     if (!var14.getHost().equals(bcM)) {
                        throw new CommandException(bcN, bcO);
                     } else {
                        try (
                           ReadableByteChannel var15 = Channels.newChannel(var14.openStream());
                           FileOutputStream var16 = new FileOutputStream(var28);
                        ) {
                           var16.getChannel().transferFrom(var15, 0L, 10000L);
                        }

                        Messaging.b(var2, bcP, var28.getName());
                     }
                  } catch (Exception var24) {
                     throw new CommandException(bcI + var24.getMessage());
                  }
               } else {
                  throw new CommandException(bcL, var28.getName());
               }
            }
         } else if (var4 != null || var5 != null) {
            Messaging.b(var2, bcQ, var4 == null ? var5 : var4);
            NexusCoreAPI.in().j(() -> {
               try {
                  JSONObject var7x = null;
                  if (var5 != null) {
                     File var8x = new File(NexusCoreAPI.ie(), bcJ);
                     File var9x = new File(var8x, Placeholders.a(var5, var2, var3));
                     if (!var9x.exists() || !var9x.isFile() || var9x.isHidden() || !this.b(var9x, var8x)) {
                        NexusCoreAPI.in().i(() -> Messaging.a(var2, bcL, var5));
                        return;
                     }

                     var7x = lb.a(Files.readAllBytes(var9x.toPath()), var1.a('s'));
                  } else {
                     var7x = lb.b(Placeholders.a(var4, var2, var3), var1.a('s'));
                  }

                  String var14x = (String)var7x.get(bdV);
                  JSONObject var15x = (JSONObject)var7x.get(bdW);
                  String var10x = (String)var15x.get(bdX);
                  String var11x = (String)var15x.get(bdY);
                  NexusCoreAPI.in().a(var3.jw(), () -> {
                     try {
                        var8.setSkinPersistent(var14x, var11x, var10x);
                        Messaging.b(var2, bdZ, var3.jx(), var4 == null ? var5 : var4);
                     } catch (IllegalArgumentException var9xx) {
                        Messaging.a(var2, bcN, var4 == null ? var5 : var4);
                     }
                  });
               } catch (Throwable var12x) {
                  if (Messaging.ow()) {
                     var12x.printStackTrace();
                  }

                  NexusCoreAPI.in().i(() -> Messaging.a(var2, bcN, var4 == null ? var5 : var4));
               }
            });
         } else if (var1.a('t')) {
            if (var1.ky() != 4) {
               throw new CommandException(bcD);
            } else {
               var8.setSkinPersistent(var1.getString(1), var1.getString(3), var1.getString(2));
               Messaging.b(var2, bcR, var3.jx(), var1.getString(1));
            }
         } else if (var1.a('s') && var3.getCosmeticEntity() instanceof Player) {
            ItemStack var9 = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta var10 = (SkullMeta)var9.getItemMeta();
            lc.setProfile(var10, lc.getProfile((Player)var3.getCosmeticEntity()));
            var9.setItemMeta(var10);
            if (!(var2 instanceof Player) || !((Player)var2).getInventory().addItem(new ItemStack[]{var9}).isEmpty()) {
               if (var1.kC() == null) {
                  throw new ServerCommandException();
               }

               var1.kC().getWorld().dropItem(var1.kC(), var9);
            }
         } else {
            if (var1.a('l')) {
               var8.setShouldUpdateSkins(!var8.shouldUpdateSkins());
               Messaging.b(var2, bcS, var3.jx(), var7 != null ? var7 : var8.getSkinName());
               if (var1.ky() != 2) {
                  return;
               }
            }

            if (var1.ky() != 2) {
               Messaging.a(var2, var8.getSkinName());
            } else {
               var7 = var1.getString(1);
               if (var1.a('b')) {
                  var7 = lp.bL(var7);
               }

               Messaging.b(var2, bcR, var3.jx(), var7);
               var8.setSkinName(var7, true);
            }
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "skinlayers (--cape [true|false]) (--hat [true|false]) (--jacket [true|false]) (--sleeves [true|false]) (--pants [true|false])",
      kn = "",
      ks = {"skinlayers"},
      kr = 1,
      kq = 5,
      fO = "nexusnpc.npc.skinlayers"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"cape"}) Boolean var4,
      @Flag(kL = {"hat"}) Boolean var5,
      @Flag(kL = {"jacket"}) Boolean var6,
      @Flag(kL = {"sleeves"}) Boolean var7,
      @Flag(kL = {"pants"}) Boolean var8
   ) {
      EntityType var9 = var3.l(MobType.class).getType();
      if (var9 != EntityType.PLAYER && !var9.name().equals(bcB)) {
         throw new RequirementMissingException(Messaging.c(aXH, lp.a(var9)));
      } else {
         SkinLayers var10 = var3.l(SkinLayers.class);
         if (var4 != null) {
            var10.setVisible(jo.CAPE, var4);
         }

         if (var5 != null) {
            var10.setVisible(jo.HAT, var5);
         }

         if (var6 != null) {
            var10.setVisible(jo.JACKET, var6);
         }

         if (var7 != null) {
            var10.setVisible(jo.LEFT_SLEEVE, var7);
            var10.setVisible(jo.RIGHT_SLEEVE, var7);
         }

         if (var8 != null) {
            var10.setVisible(jo.LEFT_PANTS, var8);
            var10.setVisible(jo.RIGHT_PANTS, var8);
         }

         Messaging.b(
            var2,
            bcT,
            var3.jx(),
            var10.isVisible(jo.CAPE),
            var10.isVisible(jo.HAT),
            var10.isVisible(jo.JACKET),
            var10.isVisible(jo.LEFT_SLEEVE) || var10.isVisible(jo.RIGHT_SLEEVE),
            var10.isVisible(jo.LEFT_PANTS) || var10.isVisible(jo.RIGHT_PANTS)
         );
      }
   }

   @Command(
      km = {"npc"},
      kv = "slimesize [size]",
      kn = "",
      ks = {"slimesize"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.slimesize"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.MAGMA_CUBE, EntityType.SLIME}
   )
   public void x(CommandContext var1, CommandSender var2, NPC var3) {
      SlimeSize var4 = var3.l(SlimeSize.class);
      if (var1.ky() <= 1) {
         var4.describe(var2);
      } else {
         int var5 = Math.max(-2, var1.D(1));
         var4.setSize(var5);
         Messaging.b(var2, bcU, var3.jx(), var5);
      }
   }

   @Command(
      km = {"npc"},
      kv = "sound (--death [death sound|d]) (--ambient [ambient sound|d]) (--hurt [hurt sound|d]) (-n(one)/-s(ilent)) (-d(efault))",
      kn = "",
      ks = {"sound"},
      ko = "dns",
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.sound"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kO = true
   )
   public void a(
      CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"death"}) Sound var4, @Flag(kL = {"ambient"}) Sound var5, @Flag(kL = {"hurt"}) Sound var6
   ) {
      String var7 = var3.mU().a(NPC$Metadata.AMBIENT_SOUND);
      String var8 = var3.mU().a(NPC$Metadata.DEATH_SOUND);
      String var9 = var3.mU().a(NPC$Metadata.HURT_SOUND);
      if (var1.kE().size() == 0 && var1.kA().size() == 0) {
         Messaging.b(var2, bcV, var3.jx(), var7, var9, var8);
      } else {
         if (var1.a('n')) {
            var9 = "";
            var8 = "";
            var7 = "";
            var3.mU().c(NPC$Metadata.SILENT, true);
         }

         if (var1.a('s')) {
            var3.mU().c(NPC$Metadata.SILENT, !var3.mU().a(NPC$Metadata.SILENT, false));
            if (var3.mU().a(NPC$Metadata.SILENT, false)) {
               var9 = "";
               var8 = "";
               var7 = "";
            } else {
               var9 = null;
               var8 = null;
               var7 = null;
            }
         }

         if (var1.a('d')) {
            var9 = null;
            var8 = null;
            var7 = null;
            var3.mU().c(NPC$Metadata.SILENT, false);
         } else {
            if (var4 != null) {
               var8 = lc.getSoundPath(var4);
            } else if (var1.bz(bcW)) {
               var8 = var1.bv(bcW).equals(bcX) ? null : var1.bv(bcW);
            }

            if (var5 != null) {
               var7 = lc.getSoundPath(var5);
            } else if (var1.bz(bcY)) {
               var7 = var1.bv(bcY).equals(bcX) ? null : var1.bv(bcY);
            }

            if (var6 != null) {
               var9 = lc.getSoundPath(var6);
            } else if (var1.bz(bcZ)) {
               var9 = var1.bv(bcZ).equals(bcX) ? null : var1.bv(bcZ);
            }
         }

         if (var8 == null) {
            var3.mU().c(NPC$Metadata.DEATH_SOUND);
         } else {
            var3.mU().c(NPC$Metadata.DEATH_SOUND, var8);
         }

         if (var9 == null) {
            var3.mU().c(NPC$Metadata.HURT_SOUND);
         } else {
            var3.mU().c(NPC$Metadata.HURT_SOUND, var9);
         }

         if (var7 == null) {
            var3.mU().c(NPC$Metadata.AMBIENT_SOUND);
         } else {
            var3.mU().c(NPC$Metadata.AMBIENT_SOUND, var7);
         }

         if (var7 != null && var7.isEmpty()) {
            var7 = bda;
         }

         if (var9 != null && var9.isEmpty()) {
            var9 = bda;
         }

         if (var8 != null && var8.isEmpty()) {
            var8 = bda;
         }

         if (!Strings.isNullOrEmpty(var7) && !var7.equals(bda)
            || !Strings.isNullOrEmpty(var8) && !var8.equals(bda)
            || !Strings.isNullOrEmpty(var9) && !var9.equals(bda)) {
            var3.mU().c(NPC$Metadata.SILENT, false);
         }

         Messaging.b(var2, bdb, var3.jx(), var7, var9, var8);
      }
   }

   @Command(
      km = {"npc"},
      kv = "spawn (id|name) -l(oad chunks)",
      kn = "",
      ks = {"spawn"},
      kr = 1,
      kq = 2,
      ko = "l",
      fO = "nexusnpc.npc.spawn"
   )
   @Requirements(
      kP = true
   )
   public void y(CommandContext var1, CommandSender var2, NPC var3) {
      gC var4 = var3x -> {
         if (var3x == null) {
            if (var1.ky() > 1) {
               throw new CommandException(bdQ, var1.getString(1));
            } else {
               throw new CommandException(aXt);
            }
         } else if (var3x.nv()) {
            throw new CommandException(bdR, var3x.jx());
         } else {
            Location var4x = var3x.l(CurrentLocation.class).getLocation();
            if (var4x == null || var1.bz(bdS)) {
               if (var1.kC() == null) {
                  throw new CommandException(bdT);
               }

               var4x = var1.kC();
            }

            if (var1.a('l') && !lp.w(var4x)) {
               var4x.getChunk().load();
            }

            if (var3x.a(var4x, SpawnReason.COMMAND)) {
               this.aUJ.d(var2, var3x);
               Messaging.b(var2, bdU, var3x.jx());
            }
         }
      };
      if (var1.ky() > 1) {
         gB.a(var4, NexusCoreAPI.il(), var2, var1, var1.getString(1));
      } else {
         var4.run(var3);
      }
   }

   @Command(
      km = {"npc"},
      kv = "speak [message] --bubble [duration] --target [npcid|player name] --range (range to look for entities to speak to in blocks)",
      kn = "",
      ks = {"speak"},
      kr = 2,
      fO = "nexusnpc.npc.speak"
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"bubble"}) Duration var4,
      @Flag(kL = {"type"}) String var5,
      @Flag(kL = {"target"}) String var6,
      @Flag(kL = {"range"}) Float var7
   ) {
      String var8 = var1.E(1);
      SpeechContext var9 = new SpeechContext(var8);
      Player var10 = null;
      if (var6 != null) {
         if (Ints.tryParse(var6) != null) {
            NPC var11 = NexusCoreAPI.il().N(Integer.parseInt(var1.bv(bdc)));
            if (var11 != null) {
               var9.b(var11.jw());
            }
         } else {
            Player var12 = Bukkit.getPlayerExact(var6);
            if (var12 != null) {
               var9.b(var12);
               var10 = var12;
            }
         }
      }

      if (var4 != null) {
         HologramTrait var13 = var3.l(HologramTrait.class);
         var13.addTemporaryLine(Placeholders.a(var8, var10, var3), SpigotUtil.toTicks(var4));
      } else {
         if (var7 != null) {
            var3.jw()
               .getNearbyEntities(var7.floatValue(), var7.floatValue(), var7.floatValue())
               .stream()
               .filter(var0 -> !NexusCoreAPI.il().f(var0))
               .forEach(var9::b);
         }

         if (var3.nv()) {
            var9.c(var3.jw());
            var3.a(var9);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "spectate (-r(eset))",
      kn = "",
      ko = "r",
      ks = {"spectate"},
      kr = 2,
      kq = 2,
      fO = "nexusnpc.npc.spectate"
   )
   public void g(CommandContext var1, Player var2, NPC var3) {
      lc.sendCameraPacket(var2, var1.a('r') ? null : var3.jw());
   }

   @Command(
      km = {"npc"},
      kv = "speed [speed]",
      kn = "",
      ks = {"speed"},
      kr = 2,
      kq = 2,
      fO = "nexusnpc.npc.speed"
   )
   public void z(CommandContext var1, CommandSender var2, NPC var3) {
      float var4 = (float)Math.abs(var1.getDouble(1));
      var3.jn().iI().g(var4);
      Messaging.b(var2, bdd, var4);
   }

   @Command(
      km = {"npc"},
      kv = "swim (--set [true|false])",
      kn = "",
      ks = {"swim"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.swim"
   )
   public void k(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"set"}) Boolean var4) {
      boolean var5 = var4 != null ? var4 : !var3.mU().a(NPC$Metadata.SWIM, true);
      var3.mU().c(NPC$Metadata.SWIM, var5);
      Messaging.b(var2, var5 ? bde : bdf, var3.jx());
   }

   @Command(
      km = {"npc"},
      kv = "target [name|UUID] (-a[ggressive]) (-c[ancel])",
      kn = "",
      ks = {"target"},
      ko = "ac",
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.target"
   )
   public void b(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) Player var4) {
      if (var1.a('c')) {
         var3.jn().cancelNavigation();
      } else {
         Player var5 = var4 != null ? var4 : (var2 instanceof Player ? (Player)var2 : null);
         if (var5 == null) {
            throw new CommandUsageException();
         } else {
            var3.jn().b(var5, var1.a('a'));
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "targetable",
      kn = "",
      ks = {"targetable"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.targetable"
   )
   public void aa(CommandContext var1, CommandSender var2, NPC var3) {
      boolean var4 = !var3.l(TargetableTrait.class).isTargetable();
      var3.l(TargetableTrait.class).setTargetable(var4);
      if (var4 && var3.l(MobType.class).getType() == EntityType.PLAYER && var3.nw()) {
         Messaging.b(var2, bdg);
         if (var1.a('t')) {
            var3.mU().b(NPC$Metadata.REMOVE_FROM_PLAYERLIST, false);
         } else {
            var3.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, false);
         }

         if (var3.nv()) {
            lc.addOrRemoveFromPlayerList(var3.jw(), false);
         }
      }

      Messaging.b(var2, var4 ? bdh : bdi, var3.jx());
   }

   @Command(
      km = {"npc"},
      kv = "tp (-e(xact))",
      kn = "",
      ks = {"tp", "teleport"},
      kr = 1,
      kq = 1,
      ko = "e",
      fO = "nexusnpc.npc.tp"
   )
   public void h(CommandContext var1, Player var2, NPC var3) {
      Location var4 = var3.l(CurrentLocation.class).getLocation();
      if (var4 == null) {
         Messaging.c(var2, bdj);
      } else {
         if (!var1.a('e')) {
            var4 = var4.clone().add(var4.getDirection().setY(0));
            var4.setDirection(var4.getDirection().multiply(-1)).setPitch(0.0F);
         }

         SpigotUtil.b(var2, var4, TeleportCause.COMMAND);
         Messaging.b(var2, bdk, var3.jx());
      }
   }

   @Command(
      km = {"npc"},
      kv = "tphere (cursor) -c(enter) -f(ront)",
      kn = "",
      ko = "cf",
      ks = {"tphere", "tph", "move"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.tphere"
   )
   public void ab(CommandContext var1, CommandSender var2, NPC var3) {
      Location var4 = var1.kC();
      if (var4 == null) {
         throw new ServerCommandException();
      } else {
         if (var1.ky() > 1 && var1.getString(1).equalsIgnoreCase(bbl)) {
            if (!(var2 instanceof Player)) {
               throw new ServerCommandException();
            }

            Block var5 = ((Player)var2).getTargetBlock(null, 64);
            if (var5 == null) {
               throw new CommandException(bdl);
            }

            var4 = var5.getRelative(BlockFace.UP).getLocation();
         }

         if (!var2.hasPermission(bdm) && var3.nr().getWorld() != var1.kC().getWorld()) {
            throw new CommandException(bdn);
         } else {
            if (var1.a('c')) {
               var4 = var4.getBlock().getLocation();
               var4.setX(var4.getX() + 0.5);
               var4.setZ(var4.getZ() + 0.5);
            }

            if (var1.a('f')) {
               var4 = var4.clone().add(var4.getDirection().setY(0));
               var4.setDirection(var4.getDirection().multiply(-1)).setPitch(0.0F);
            }

            if (!var3.nv()) {
               NPCTeleportEvent var6 = new NPCTeleportEvent(var3, var4);
               Bukkit.getPluginManager().callEvent(var6);
               if (var6.isCancelled()) {
                  return;
               }

               var3.a(var4, SpawnReason.COMMAND);
            } else {
               var3.a(var4, TeleportCause.COMMAND);
            }

            Messaging.b(var2, bdo, var3.jx(), lp.x(var1.kC()));
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "tpto [player name|npc id] [player name|npc id]",
      kn = "",
      ks = {"tpto"},
      kr = 2,
      kq = 3,
      fO = "nexusnpc.npc.tpto",
      kt = true
   )
   @Requirements
   public void ac(CommandContext var1, CommandSender var2, NPC var3) {
      Object var4 = null;
      Object var5 = null;
      boolean var6 = false;
      if (var3 != null) {
         var4 = var3.jw();
      }

      try {
         int var7 = var1.D(1);
         NPC var8 = NexusCoreAPI.il().N(var7);
         if (var8 != null) {
            if (var1.ky() == 2) {
               var5 = var8.jw();
            } else {
               var4 = var8.jw();
            }
         }
      } catch (NumberFormatException var10) {
         if (var1.ky() == 2) {
            var5 = Bukkit.getPlayerExact(var1.getString(1));
         } else {
            var4 = Bukkit.getPlayerExact(var1.getString(1));
         }

         var6 = true;
      }

      if (var1.ky() == 3) {
         try {
            int var11 = var1.D(2);
            NPC var12 = NexusCoreAPI.il().N(var11);
            if (var12 != null) {
               var5 = var12.jw();
            }
         } catch (NumberFormatException var9) {
            if (!var6) {
               var5 = Bukkit.getPlayerExact(var1.getString(2));
            }
         }
      }

      if (var4 == null) {
         throw new CommandException(bdp);
      } else if (var5 == null) {
         throw new CommandException(bdq);
      } else {
         SpigotUtil.a((Entity)var4, var5.getLocation());
         Messaging.b(var2, bdr);
      }
   }

   @Command(
      km = {"npc"},
      kv = "trackingrange [range]",
      kn = "",
      ks = {"trackingrange"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.trackingrange"
   )
   public void b(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) Integer var4) {
      if (var4 == null) {
         var3.mU().c(NPC$Metadata.TRACKING_RANGE);
      } else {
         var3.mU().c(NPC$Metadata.TRACKING_RANGE, var4);
      }

      Messaging.b(var2, bds, var4);
   }

   @Command(
      km = {"npc"},
      kv = "type [type]",
      kn = "",
      ks = {"type"},
      kr = 2,
      kq = 2,
      fO = "nexusnpc.npc.type"
   )
   public void b(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) EntityType var4) {
      if (var4 == null) {
         throw new CommandException(bdt, var1.getString(1));
      } else {
         var3.c(var4);
         Messaging.b(var2, bdu, var3.jx(), var1.getString(1));
      }
   }

   @Command(
      km = {"npc"},
      kv = "undo (all)",
      kn = "",
      ks = {"undo"},
      kr = 1,
      kq = 2,
      fO = "nexusnpc.npc.undo"
   )
   @Requirements
   public void i(CommandContext var1, CommandSender var2, NPC var3, @Arg(value = 1,ki = {"all"}) String var4) {
      if (aWk.equalsIgnoreCase(var4)) {
         while (this.aUI.m(var2)) {
         }
      } else if (this.aUI.m(var2)) {
         Messaging.b(var2, bdv);
      } else {
         Messaging.b(var2, bdw);
      }
   }

   @Command(
      km = {"npc"},
      kv = "useitem (-o(ffhand))",
      kn = "",
      ks = {"useitem"},
      kr = 1,
      kq = 1,
      ko = "o",
      fO = "nexusnpc.npc.useitem"
   )
   public void ad(CommandContext var1, CommandSender var2, NPC var3) {
      boolean var4 = var1.a('o');
      if (var4) {
         var3.mU().c(NPC$Metadata.USING_OFFHAND_ITEM, !var3.mU().a(NPC$Metadata.USING_OFFHAND_ITEM, false));
         Messaging.b(var2, bdx, Boolean.toString(var3.mU().<Boolean>a(NPC$Metadata.USING_OFFHAND_ITEM)));
      } else {
         var3.mU().c(NPC$Metadata.USING_HELD_ITEM, !var3.mU().a(NPC$Metadata.USING_HELD_ITEM, false));
         Messaging.b(var2, bdy, Boolean.toString(var3.mU().<Boolean>a(NPC$Metadata.USING_HELD_ITEM)));
      }
   }

   @Command(
      km = {"npc"},
      kv = "velocity [x] [y] [z]",
      kn = "",
      ks = {"velocity", "vel"},
      kr = 4,
      kq = 4,
      fO = "nexusnpc.npc.velocity"
   )
   public void a(CommandContext var1, CommandSender var2, NPC var3, @Arg(1) double var4, @Arg(2) double var6, @Arg(3) double var8) {
      var3.jw().setVelocity(new Vector(var4, var6, var8));
   }

   @Command(
      km = {"npc"},
      kv = "vulnerable (-t(emporary))",
      kn = "",
      ks = {"vulnerable"},
      kr = 1,
      kq = 1,
      ko = "t",
      fO = "nexusnpc.npc.vulnerable"
   )
   public void ae(CommandContext var1, CommandSender var2, NPC var3) {
      boolean var4 = !var3.nt();
      if (var1.a('t')) {
         var3.mU().b(NPC$Metadata.DEFAULT_PROTECTED, var4);
      } else {
         var3.mU().c(NPC$Metadata.DEFAULT_PROTECTED, var4);
      }

      String var5 = var4 ? bdz : bdA;
      Messaging.b(var2, var5, var3.jx());
   }

   @Command(
      km = {"npc"},
      kv = "wander (add x y z world) | (worldguardregion [region]) | (xyrange [xrange] [yrange])",
      kn = "",
      ks = {"wander"},
      kr = 1,
      kq = 6,
      fO = "nexusnpc.npc.wander"
   )
   public void j(
      CommandContext var1, CommandSender var2, NPC var3, @Arg(value = 1,ki = {"add", "worldguardregion", "xyrange", "pathfind", "delay"}) String var4
   ) {
      Waypoints var5 = var3.l(Waypoints.class);
      if (var1.ky() == 1) {
         if (var2 instanceof Player && gR.r((Player)var2)) {
            gR.s((Player)var2);
         }

         var5.setWaypointProvider(var5.getCurrentProviderName().equals(bdB) ? bcc : bdB);
         Messaging.b(var2, bdC, var5.getCurrentProviderName());
      } else {
         if (!(var5.getCurrentProvider() instanceof ks)) {
            var5.setWaypointProvider(bdB);
         }

         ks var6 = (ks)var5.getCurrentProvider();
         if (var4.equals(aVJ)) {
            if (var1.ky() < 5) {
               throw new CommandUsageException();
            }

            World var7 = var1.ky() > 5 ? Bukkit.getWorld(var1.getString(5)) : var3.nr().getWorld();
            if (var7 == null) {
               throw new CommandException(bau);
            }

            Location var8 = new Location(var7, var1.D(2), var1.D(3), var1.D(4));
            var6.s(var8);
            Messaging.b(var2, bdD, lp.x(var8));
         } else if (var4.equals(bdE)) {
            if (var1.ky() != 3) {
               throw new CommandUsageException();
            }

            String var9 = var1.getString(2);
            var6.bG(var9);
            Messaging.b(var2, bdF, var9);
         } else if (var4.equals(bdG)) {
            if (var1.ky() != 4) {
               throw new CommandUsageException();
            }

            var6.s(var1.D(2), var1.D(3));
            Messaging.b(var2, bdH, var6.sn(), var6.so());
         } else if (var4.equals(bdI)) {
            if (var1.ky() != 3) {
               throw new CommandUsageException();
            }

            var6.v(Boolean.parseBoolean(var1.getString(2)));
            Messaging.b(var2, bdJ, var6.sp());
         } else if (var4.equals(bdK)) {
            if (var1.ky() != 3) {
               throw new CommandUsageException();
            }

            var6.setDelay(SpigotUtil.d1(var1.getString(2)));
            Messaging.b(var2, bdL, var6.sk());
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "wither (--invulnerable [true|false]) (--invulnerable-ticks [ticks]) (--arrow-shield [true|false])",
      kn = "",
      ks = {"wither"},
      kr = 1,
      kq = 1,
      ku = true,
      fO = "nexusnpc.npc.wither"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.WITHER}
   )
   public void a(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"invulnerable"}) Boolean var4,
      @Flag(kL = {"arrow-shield"}) Boolean var5,
      @Flag(kL = {"invulnerable-ticks"}) Integer var6
   ) {
      WitherTrait var7 = var3.l(WitherTrait.class);
      if (var4 != null) {
         var7.setInvulnerable(var4);
      }

      if (var6 != null) {
         var7.setInvulnerableTicks(var6);
      }

      if (var5 != null) {
         var7.setBlocksArrows(var5);
      }
   }

   @Command(
      km = {"npc"},
      kv = "wolf (-s(itting) a(ngry) t(amed) i(nterested)) --collar [hex rgb color|name] --variant [variant]",
      kn = "",
      ks = {"wolf"},
      kr = 1,
      kq = 1,
      ku = true,
      ko = "sati",
      fO = "nexusnpc.npc.wolf"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.WOLF}
   )
   public void c(
      CommandContext var1,
      CommandSender var2,
      NPC var3,
      @Flag(kL = {"collar"}) String var4,
      @Flag(kL = {"variant"},ki = {"ASHEN", "BLACK", "CHESTNUT", "PALE", "RUSTY", "SNOWY", "STRIPED", "WOODS", "SPOTTED"}) String var5
   ) {
      WolfModifiers var6 = var3.l(WolfModifiers.class);
      if (var1.a('a')) {
         var6.setAngry(!var6.isAngry());
      }

      if (var1.a('s')) {
         var6.setSitting(!var6.isSitting());
      }

      if (var1.a('t')) {
         var6.setTamed(!var6.isTamed());
      }

      if (var1.a('i')) {
         var6.setInterested(!var6.isInterested());
      }

      if (var5 != null) {
         var5 = var5.toUpperCase(Locale.ROOT);

         try {
            Variant.class.getField(var5);
         } catch (Throwable var13) {
            throw new CommandUsageException();
         }

         var6.setVariant(var5);
      }

      if (var4 != null) {
         String var7 = var4;
         Object var8 = null;

         try {
            var8 = DyeColor.valueOf(var7.toUpperCase().replace(' ', '_'));
         } catch (IllegalArgumentException var12) {
            try {
               int var10 = Integer.parseInt(var7.replace(bdM, ""), 16);
               var8 = DyeColor.getByColor(org.bukkit.Color.fromRGB(var10));
            } catch (NumberFormatException var11) {
               throw new CommandException(bdN, var4);
            }
         }

         if (var8 == null) {
            throw new CommandException(bdO, var4);
         }

         var6.setCollarColor((DyeColor)var8);
      }

      Messaging.b(var2, bdP, var3.jx(), var6.isAngry(), var6.isSitting(), var6.isTamed(), var6.getCollarColor().name());
   }

   static {
      try {
         aUN = World.class.getMethod(bec, Location.class, java.util.Vector.class, double.class) != null;
      } catch (Exception var1) {
      }
   }
}
