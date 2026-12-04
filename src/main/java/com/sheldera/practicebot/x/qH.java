package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandSendEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.BoundingBox;

public class qH implements CommandExecutor, TabCompleter, Listener {
   private static final String cKh = "practicebot.admin";
   private static final String cKi = "practicebot.admin.license";
   private static final String cKj = "practicebot.admin.status";
   private static final String cKk = "practicebot.admin.trim";
   private static final String cKl = "practicebot.admin.egui";
   private static final String cKm = "practicebot.admin.config";
   private static final String cKn = "practicebot.admin.bot";
   private static final String cKo = "practicebot.admin.reload";
   private static final String cKp = "practicebot.admin.cleanup";
   private static final String cKq = "practicebot.admin.stats";
   private static final String cKr = "practicebot.admin.template.spawn";
   private static final String cKs = "practicebot.admin.despawn";
   private static final String cKt = "practicebot.admin.template.create";
   private static final String cKu = "practicebot.admin.template.edit";
   private static final String cKv = "practicebot.admin.template.cancel";
   private static final String cKw = "practicebot.admin.template.delete";
   private static final String cKx = "practicebot.admin.template.list";
   private static final String cKy = "practicebot.admin.template.info";
   private static final String cKz = "practicebot.admin.template.clone";
   private static final String cKA = "practicebot.admin.template.validate";
   private static final String cKB = "practicebot.admin.template.despawn";
   private static final int cKC = 8;
   private static final int cKD = 48;
   private static final int cKE = 8;
   private static final long cKF = 30000L;
   private static final int[] cKG = new int[]{0, 1, -1, 2, -2, 3, -3, 4, -4};
   private final PracticeBotPlugin cKH;
   private final qB cKI;
   private final qs cKJ;
   private final qF cKK;
   private final qy cKL;
   private final Map<UUID, UUID> cKM = new ConcurrentHashMap<>();

   public qH(PracticeBotPlugin var1) {
      this.cKH = var1;
      this.cKI = new qB(var1.Bs());
      this.cKJ = new qs(var1);
      this.cKK = new qF(var1);
      this.cKL = new qy(var1);
   }

   @Override
   public boolean onCommand(CommandSender var1, Command var2, String var3, String[] var4) {
      if (!this.ag(var1)) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var4.length == 0) {
         return !this.cKH.Bf() ? this.af(var1, new String[]{"license"}) : this.ad(var1);
      } else {
         String var5 = var4[0].toLowerCase(Locale.ROOT);
         if (var5.equals("license")) {
            return this.af(var1, var4);
         } else if (var5.equals("status")) {
            return this.ag(var1, var4);
         } else if (!this.cKH.Bf()) {
            var1.sendMessage(this.cKH.Bo());
            return true;
         } else {
            return switch (var5) {
               case "help" -> this.ad(var1);
               case "trim", "inventory" -> this.a(var1, this::k1);
               case "egui" -> this.a(var1, this::l0);
               case "config" -> this.ah(var1, var4);
               case "bot" -> this.ai(var1, var4);
               case "stats" -> this.aj(var1, var4);
               case "cleanup" -> this.ak(var1, var4);
               case "reload" -> this.al(var1, var4);
               case "template" -> this.am(var1, var4);
               case "despawn" -> this.au(var1, var4);
               default -> {
                  var1.sendMessage(nY.cK("invalid-usage.practicebot-admin"));
                  yield true;
               }
            };
         }
      }
   }

   private boolean af(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.license")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length == 1) {
         String var5 = this.cKH.Bf() ? "&aVALID" : "&cLOCKED";
         String var4 = this.cKH.Bm() != null ? this.cKH.Bm().zU() : "not_initialized";
         var1.sendMessage(nY.d("license-status", "{status}", var5, "{last}", var4));
         var1.sendMessage(nY.cK("license-usage"));
         return true;
      } else {
         String var3 = var2[1].toLowerCase(Locale.ROOT);
         if (var3.equals("status")) {
            return this.af(var1, new String[]{"license"});
         } else if (var3.equals("refresh")) {
            this.cKH.Bm().r(var1);
            return true;
         } else if (var3.equals("set")) {
            if (var2.length != 3) {
               var1.sendMessage(nY.cK("invalid-usage.license-set"));
               return true;
            } else {
               this.cKH.Bm().j(var1, var2[2]);
               return true;
            }
         } else if (var3.equals("request")) {
            if (var2.length != 2) {
               var1.sendMessage(nY.cK("invalid-usage.license"));
               return true;
            } else {
               this.cKH.Bm().s(var1);
               return true;
            }
         } else if (var3.equals("import")) {
            if (var2.length != 3) {
               var1.sendMessage(nY.cK("invalid-usage.license-import"));
               return true;
            } else {
               this.cKH.Bm().k(var1, var2[2]);
               return true;
            }
         } else {
            var1.sendMessage(nY.cK("invalid-usage.license"));
            return true;
         }
      }
   }

   private boolean ag(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.status")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length != 1) {
         var1.sendMessage(nY.cK("invalid-usage.status-admin"));
         return true;
      } else {
         oj var3 = this.cKH.BE() == null ? new oj(0, 0, 0, 0, Map.of(), Map.of()) : this.cKH.BE().Cq();
         String var4 = this.cKH.Bm() == null ? "not initialized" : this.cKH.Bm().zU();
         boolean var5 = Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
         boolean var6 = Arrays.stream(Bukkit.getPluginManager().getPlugins())
            .map(Plugin::getName)
            .map(var0 -> var0.replaceAll("[^A-Za-z0-9]", "").toLowerCase(Locale.ROOT))
            .anyMatch(var0 -> var0.contains("angleguard"));
         String var7 = this.cKH.BD() != null && this.cKH.BD().Og() ? "Folia / " + Bukkit.getName() : Bukkit.getName();
         var1.sendMessage(nY.cK("status-admin.header"));
         var1.sendMessage(
            nY.e("status-admin.plugin", "{version}", this.cKH.getDescription().getVersion(), "{platform}", var7, "{server}", Bukkit.getMinecraftVersion())
         );
         var1.sendMessage(nY.e("status-admin.license", "{status}", this.cKH.Bf() ? "VALID" : "LOCKED", "{last}", var4));
         var1.sendMessage(nY.e("status-admin.engine", "{status}", this.cKH.Br() ? "READY" : "NOT READY", "{debug}", this.cKH.Bq() ? "ON" : "OFF"));
         var1.sendMessage(nY.e("status-admin.hooks", "{papi}", var5 ? "ON" : "OFF", "{anticheat}", var6 ? "ON" : "OFF"));
         var1.sendMessage(
            nY.e(
               "status-admin.runtime",
               "{active}",
               String.valueOf(var3.CC()),
               "{controllers}",
               String.valueOf(var3.CD()),
               "{pending}",
               String.valueOf(var3.CE()),
               "{previews}",
               String.valueOf(var3.CF())
            )
         );
         var1.sendMessage(nY.e("status-admin.types", "{types}", this.a(var3)));
         var1.sendMessage(
            nY.e(
               "status-admin.data",
               "{templates}",
               String.valueOf(this.cKH.BJ() == null ? 0 : this.cKH.BJ().Qy().size()),
               "{players}",
               String.valueOf(this.cKH.BK() == null ? 0 : this.cKH.BK().Ot()),
               "{counters}",
               String.valueOf(this.cKH.BK() == null ? 0 : this.cKH.BK().Ou())
            )
         );
         return true;
      }
   }

   private String a(oj var1) {
      return var1.CG().isEmpty()
         ? "none"
         : var1.CG()
            .entrySet()
            .stream()
            .sorted(Entry.comparingByKey())
            .map(var0 -> var0.getKey().name() + "=" + var0.getValue())
            .collect(Collectors.joining(", "));
   }

   private boolean ad(CommandSender var1) {
      var1.sendMessage(nY.cL("help.admin-header"));

      for (String var3 : nY.cM("help.admin-commands")) {
         var1.sendMessage(var3);
      }

      var1.sendMessage(nY.cL("help.footer"));
      return true;
   }

   private boolean k1(Player var1) {
      if (!this.r(var1, "practicebot.admin.trim")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else {
         this.cKH.BH().aM(var1);
         return true;
      }
   }

   private boolean l0(Player var1) {
      if (!this.r(var1, "practicebot.admin.egui")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else {
         this.cKH.Bu().aC(var1);
         return true;
      }
   }

   private boolean ah(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.config")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else {
         return this.cKI.f(var1, var2);
      }
   }

   private boolean ai(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.bot")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else {
         return this.cKJ.f(var1, var2);
      }
   }

   private boolean aj(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.stats")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else {
         return this.cKK.f(var1, var2);
      }
   }

   private boolean ak(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.cleanup")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else {
         return this.cKL.f(var1, var2);
      }
   }

   private boolean al(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.reload")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length > 2) {
         var1.sendMessage(nY.cK("invalid-usage.reload-admin"));
         return true;
      } else {
         String var3 = var2.length == 2 ? var2[1].toLowerCase(Locale.ROOT) : "all";

         try {
            switch (var3) {
               case "config":
                  this.cKH.Bs().rJ();
                  break;
               case "guis":
                  this.cKH.Bt().LN();
                  break;
               case "templates":
                  this.cKH.BJ().rJ();
                  break;
               case "messages":
                  nY.hs();
                  break;
               case "all":
                  this.cKH.Bs().rJ();
                  nY.hs();
                  this.cKH.Bt().LN();
                  this.cKH.Bc();
                  this.cKH.BJ().rJ();
                  break;
               default:
                  var1.sendMessage(nY.cK("invalid-usage.reload-admin"));
                  return true;
            }
         } catch (RuntimeException var6) {
            this.cKH.getLogger().warning("Admin reload failed for '" + var3 + "': " + var6.getMessage());
            var1.sendMessage(nY.d("reload-admin.failed", "{target}", var3, "{error}", var6.getClass().getSimpleName()));
            return true;
         }

         var1.sendMessage(nY.d("reload-admin.success", "{target}", var3));
         return true;
      }
   }

   private boolean am(CommandSender var1, String[] var2) {
      if (var2.length < 2) {
         var1.sendMessage(nY.cK("invalid-usage.template"));
         return true;
      } else {
         String var3 = var2[1].toLowerCase(Locale.ROOT);

         return switch (var3) {
            case "list" -> this.an(var1, var2);
            case "info" -> this.ao(var1, var2);
            case "create" -> this.a(var1, var2x -> this.a(var2x, var2));
            case "edit" -> this.a(var1, var2x -> this.b(var2x, var2));
            case "cancel" -> this.a(var1, var2x -> this.c(var2x, var2));
            case "delete" -> this.as(var1, var2);
            case "clone" -> this.ap(var1, var2);
            case "validate" -> this.aq(var1, var2);
            case "despawn" -> this.ar(var1, var2);
            case "spawn" -> this.at(var1, var2);
            default -> {
               var1.sendMessage(nY.cK("invalid-usage.template"));
               yield true;
            }
         };
      }
   }

   private boolean an(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.template.list")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length >= 2 && var2.length <= 3) {
         Integer var3 = var2.length == 3 ? this.dF(var2[2]) : 1;
         if (var3 == null) {
            var1.sendMessage(nY.cK("invalid-usage.template-list"));
            return true;
         } else {
            List var4 = this.cKH.BJ().Qy().stream().sorted().toList();
            byte var5 = 8;
            int var6 = Math.max(1, (var4.size() + var5 - 1) / var5);
            int var7 = Math.min(var3, var6);
            int var8 = Math.min((var7 - 1) * var5, var4.size());
            int var9 = Math.min(var8 + var5, var4.size());
            var1.sendMessage(
               nY.d("template-admin.list-header", "{page}", String.valueOf(var7), "{pages}", String.valueOf(var6), "{total}", String.valueOf(var4.size()))
            );
            if (var4.isEmpty()) {
               var1.sendMessage(nY.cL("template-admin.none"));
            } else {
               for (String var11 : var4.subList(var8, var9)) {
                  uH var12 = this.cKH.BJ().eS(var11);
                  var1.sendMessage(
                     nY.e(
                        "template-admin.list-entry",
                        "{key}",
                        var11,
                        "{type}",
                        var12 == null ? "INVALID" : var12.tp().name(),
                        "{display}",
                        var12 == null ? "-" : var12.iA()
                     )
                  );
               }
            }

            return true;
         }
      } else {
         var1.sendMessage(nY.cK("invalid-usage.template-list"));
         return true;
      }
   }

   private boolean ao(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.template.info")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length != 3) {
         var1.sendMessage(nY.cK("invalid-usage.template-info"));
         return true;
      } else {
         uH var3 = this.cKH.BJ().eS(var2[2]);
         if (var3 == null) {
            var1.sendMessage(nY.d("errors.template-not-found", "{template}", var2[2]));
            return true;
         } else {
            var1.sendMessage(nY.d("template-admin.info-header", "{key}", var3.getKey()));
            var1.sendMessage(nY.e("template-admin.info-identity", "{name}", var3.jx(), "{display}", var3.iA(), "{type}", var3.tp().name()));
            var1.sendMessage(
               nY.e(
                  "template-admin.info-lifecycle",
                  "{target}",
                  var3.OI().name(),
                  "{death}",
                  var3.OJ().name(),
                  "{kill}",
                  var3.OK().name(),
                  "{respawn}",
                  this.bm(var3.OL()),
                  "{warmup}",
                  this.bm(var3.OM())
               )
            );
            uJ var4 = var3.ON();
            var1.sendMessage(
               nY.e(
                  "template-admin.info-behavior",
                  "{pvp}",
                  this.F(var4.tO()),
                  "{follow}",
                  this.F(var4.OY()),
                  "{random}",
                  this.F(var4.tY()),
                  "{frozen}",
                  this.F(var4.uc()),
                  "{gui}",
                  this.F(var3.OG())
               )
            );
            return true;
         }
      }
   }

   private boolean ap(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.template.clone")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length != 4) {
         var1.sendMessage(nY.cK("invalid-usage.template-clone"));
         return true;
      } else {
         uT var3 = this.cKH.BJ();
         String var4 = var3.normalizeTemplateKey(var2[2]);
         String var5 = var3.normalizeTemplateKey(var2[3]);
         if (!var3.eT(var4)) {
            var1.sendMessage(nY.d("errors.template-not-found", "{template}", var2[2]));
            return true;
         } else if (!var3.eV(var5)) {
            var1.sendMessage(nY.d("template-editor.invalid-key", "{key}", var2[3]));
            return true;
         } else if (var3.eT(var5)) {
            var1.sendMessage(nY.d("template-admin.clone-exists", "{template}", var5));
            return true;
         } else if (!var3.al(var4, var5)) {
            var1.sendMessage(nY.cK("template-admin.clone-failed"));
            return true;
         } else {
            var1.sendMessage(nY.d("template-admin.cloned", "{source}", var4, "{destination}", var5));
            return true;
         }
      }
   }

   private boolean aq(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.template.validate")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length != 3) {
         var1.sendMessage(nY.cK("invalid-usage.template-validate"));
         return true;
      } else {
         uT var3 = this.cKH.BJ();
         List var4 = var2[2].equals("*") ? var3.Qz().stream().sorted().toList() : List.of(var3.normalizeTemplateKey(var2[2]));
         if (var4.isEmpty()) {
            var1.sendMessage(nY.cK("template-admin.none"));
            return true;
         } else {
            int var5 = 0;
            int var6 = 0;

            for (String var8 : var4) {
               uU var9 = var3.eY(var8);
               if (var9.Ao()) {
                  var5++;
               } else {
                  var6++;
               }

               var1.sendMessage(
                  nY.e(
                     var9.Ao() ? "template-admin.validation-valid" : "template-admin.validation-invalid",
                     "{template}",
                     var8,
                     "{errors}",
                     String.valueOf(var9.gq().size()),
                     "{warnings}",
                     String.valueOf(var9.gr().size())
                  )
               );
               var9.gq().forEach(var1x -> var1.sendMessage(nY.e("template-admin.validation-error", "{message}", var1x)));
               var9.gr().forEach(var1x -> var1.sendMessage(nY.e("template-admin.validation-warning", "{message}", var1x)));
            }

            var1.sendMessage(nY.d("template-admin.validation-summary", "{valid}", String.valueOf(var5), "{invalid}", String.valueOf(var6)));
            return true;
         }
      }
   }

   private boolean ar(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.template.despawn")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length != 3) {
         var1.sendMessage(nY.cK("invalid-usage.template-despawn"));
         return true;
      } else {
         String var3 = this.cKH.BJ().normalizeTemplateKey(var2[2]);
         if (!this.cKH.BJ().eT(var3)) {
            var1.sendMessage(nY.d("errors.template-not-found", "{template}", var2[2]));
            return true;
         } else {
            om var4 = this.cKH.BE().a(var3, oi.TEMPLATE_DESPAWN);
            var1.sendMessage(
               nY.d("template-admin.despawned", "{template}", var3, "{count}", String.valueOf(var4.CS()), "{respawns}", String.valueOf(var4.CT()))
            );
            return true;
         }
      }
   }

   private boolean a(Player var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.template.create")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length != 3) {
         var1.sendMessage(nY.cK("invalid-usage.template-create"));
         return true;
      } else {
         return this.cKH.BL().r(var1, var2[2]);
      }
   }

   private boolean b(Player var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.template.edit")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length != 3) {
         var1.sendMessage(nY.cK("invalid-usage.template-edit"));
         return true;
      } else {
         return this.cKH.BL().s(var1, var2[2]);
      }
   }

   private boolean c(Player var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.template.cancel")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length != 2) {
         var1.sendMessage(nY.cK("invalid-usage.template-cancel"));
         return true;
      } else {
         return this.cKH.BL().g(var1, true);
      }
   }

   private boolean as(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.template.delete")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (var2.length != 3) {
         var1.sendMessage(nY.cK("invalid-usage.template-delete"));
         return true;
      } else {
         return this.cKH.BL().v(var1, var2[2]);
      }
   }

   private boolean at(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.template.spawn")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (!this.cKH.Br()) {
         var1.sendMessage(nY.cK("npc-engine-not-ready"));
         return true;
      } else if (var2.length != 3 && var2.length != 4 && var2.length != 9 && var2.length != 10) {
         var1.sendMessage(nY.cK("invalid-usage.template-spawn"));
         return true;
      } else {
         uH var3 = this.cKH.BJ().eS(var2[2]);
         if (var3 == null) {
            var1.sendMessage(nY.d("errors.template-not-found", "{template}", var2[2]));
            return true;
         } else {
            uR var4 = var3.OI();
            if (var2.length == 4 && var2[3].matches("[+-]?\\d+")) {
               if (var1 instanceof Player var18) {
                  Integer var20 = qN.dI(var2[3]);
                  if (var20 != null && qN.cF(var20)) {
                     return this.a(var18, var3, var20);
                  } else {
                     var1.sendMessage(nY.d("errors.template-bulk-amount", "{max}", String.valueOf(500)));
                     return true;
                  }
               } else {
                  var1.sendMessage(nY.cL("player-only"));
                  return true;
               }
            } else if (var2.length != 3 && var2.length != 4) {
               boolean var17 = var2.length == 10;
               if ((var4 == uR.NONE || var4 == uR.BOT) && var17) {
                  var1.sendMessage(nY.d("errors.template-target-not-allowed", "{template}", var3.getKey()));
                  return true;
               } else {
                  Player var19 = null;
                  byte var21 = 3;
                  if (var17) {
                     var19 = this.dm(var2[3]);
                     if (var19 == null) {
                        var1.sendMessage(nY.d("errors.player-not-found", "{player}", var2[3]));
                        return true;
                     }

                     var21 = 4;
                  } else if (var4 == uR.REQUIRED) {
                     if (!(var1 instanceof Player var22)) {
                        var1.sendMessage(nY.d("errors.template-target-required", "{template}", var3.getKey()));
                        return true;
                     }

                     var19 = var22;
                  }

                  World var23 = this.dl(var2[var21]);
                  if (var23 == null) {
                     var1.sendMessage(nY.d("errors.world-not-found", "{world}", var2[var21]));
                     return true;
                  } else {
                     Double var9 = this.dD(var2[var21 + 1]);
                     Double var10 = this.dD(var2[var21 + 2]);
                     Double var11 = this.dD(var2[var21 + 3]);
                     Float var12 = this.dE(var2[var21 + 4]);
                     Float var13 = this.dE(var2[var21 + 5]);
                     if (var9 != null && var10 != null && var11 != null && var12 != null && var13 != null) {
                        Location var14 = new Location(var23, var9, var10, var11, var12, var13);
                        if (Double.isFinite(var14.getX())
                           && Double.isFinite(var14.getY())
                           && Double.isFinite(var14.getZ())
                           && Float.isFinite(var14.getPitch())
                           && Float.isFinite(var14.getYaw())) {
                           Player var15 = var19;
                           String var16 = var19 != null ? var19.getName() : "";
                           this.cKH
                              .BD()
                              .c(
                                 var14,
                                 () -> {
                                    if (this.cKH.BE().a(var3, var14, var15) == null) {
                                       this.q(var1, nY.d("errors.template-spawn-failed", "{template}", var3.getKey()));
                                    } else {
                                       this.q(
                                          var1,
                                          nY.d(
                                             var15 != null ? "template-spawned-bound" : "template-spawned",
                                             "{template}",
                                             var3.getKey(),
                                             "{world}",
                                             var23.getName(),
                                             "{target}",
                                             var16
                                          )
                                       );
                                    }
                                 }
                              );
                           return true;
                        } else {
                           var1.sendMessage(nY.cK("errors.invalid-coordinates"));
                           return true;
                        }
                     } else {
                        var1.sendMessage(nY.cK("errors.invalid-coordinates"));
                        return true;
                     }
                  }
               }
            } else if (var1 instanceof Player var5) {
               Player var6 = null;
               boolean var7 = var2.length == 4;
               if (var7) {
                  if (var4 == uR.NONE || var4 == uR.BOT) {
                     var1.sendMessage(nY.d("errors.template-target-not-allowed", "{template}", var3.getKey()));
                     return true;
                  }

                  var6 = this.dm(var2[3]);
                  if (var6 == null) {
                     var1.sendMessage(nY.d("errors.player-not-found", "{player}", var2[3]));
                     return true;
                  }
               } else if (var4 == uR.REQUIRED) {
                  var6 = var5;
               }

               if (var4 == uR.REQUIRED && var6 == null) {
                  var1.sendMessage(nY.d("errors.template-target-required", "{template}", var3.getKey()));
                  return true;
               } else {
                  Location var8 = var5.getLocation();
                  if (this.cKH.BE().a(var3, var8, var6) == null) {
                     var1.sendMessage(nY.d("errors.template-spawn-failed", "{template}", var3.getKey()));
                     return true;
                  } else {
                     var1.sendMessage(
                        nY.d(
                           var6 != null ? "template-spawned-bound" : "template-spawned",
                           "{template}",
                           var3.getKey(),
                           "{world}",
                           var8.getWorld().getName(),
                           "{target}",
                           var6 != null ? var6.getName() : ""
                        )
                     );
                     return true;
                  }
               }
            } else {
               var1.sendMessage(nY.cK("invalid-usage.template-spawn"));
               return true;
            }
         }
      }
   }

   private void q(CommandSender var1, String var2) {
      if (var1 instanceof Player var3) {
         this.cKH.BD().c(var3, () -> var3.sendMessage(var2));
      } else {
         this.cKH.BD().n(() -> var1.sendMessage(var2));
      }
   }

   private boolean a(Player var1, uH var2, int var3) {
      UUID var4 = var1.getUniqueId();
      if (this.cKM.containsKey(var4)) {
         var1.sendMessage(nY.cK("errors.template-bulk-active"));
         return true;
      } else {
         Location var5 = var1.getLocation().clone();
         Player var6 = var2.OI() == uR.REQUIRED ? var1 : null;
         HashSet var7 = new HashSet();
         ArrayList var8 = new ArrayList(var3);

         for (qO var10 : qN.cG(var3)) {
            Location var11 = var5.clone().add(var10.x(), 0.0, var10.z());
            Location var12 = this.a(var11, var7);
            if (var12 != null) {
               var8.add(var12);
            }
         }

         if (var8.isEmpty()) {
            var1.sendMessage(nY.cK("errors.template-bulk-no-space"));
            return true;
         } else {
            UUID var17 = UUID.randomUUID();
            this.cKM.put(var4, var17);
            var1.sendMessage(nY.d("template-bulk-spawn-started", "{amount}", String.valueOf(var3), "{template}", var2.getKey()));
            int var18 = var3 - var8.size();
            int[] var19 = new int[]{0};
            int[] var20 = new int[]{0};
            int[] var13 = new int[]{var18};
            long[] var14 = new long[]{0L};
            HashMap var15 = new HashMap();
            ScheduledTask[] var16 = new ScheduledTask[1];
            var16[0] = this.cKH
               .BD()
               .b(
                  var5,
                  () -> {
                     if (var17.equals(this.cKM.get(var4)) && this.cKH.isEnabled() && this.cKH.Br()) {
                        long var14x = System.currentTimeMillis();
                        Iterator var16x = var15.entrySet().iterator();

                        while (var16x.hasNext()) {
                           qI var17x = (qI)((Entry)var16x.next()).getValue();
                           ud var18x = var17x.Hn();
                           if (var18x.nv()) {
                              var20[0]++;
                              var16x.remove();
                           } else if (var14x >= var17x.Ho()) {
                              var13[0]++;
                              var16x.remove();
                              this.cKH.BE().a(var18x, oi.TEMPLATE_DESPAWN);
                           }
                        }

                        if (var6 != null && !Bukkit.isOwnedByCurrentRegion(var6)) {
                           var13[0] += var8.size() - var19[0];
                           var19[0] = var8.size();
                        }

                        for (int var22 = 0; var19[0] < var8.size() && var22 < 8 && var15.size() < 48; var22++) {
                           Location var23 = (Location)var8.get((int)(var19[0]++));
                           World var19x = var23.getWorld();
                           Location var20x = null;
                           if (var19x != null && this.ah(var23)) {
                              var20x = var23;
                           } else if (var19x != null) {
                              var7.remove(this.b(var19x, var23.getBlockX(), var23.getBlockY(), var23.getBlockZ()));
                              var20x = this.a(var23, var7);
                           }

                           ud var21 = var20x == null ? null : this.cKH.BE().a(var2, var20x, var6, var17);
                           if (var21 == null) {
                              if (var20x != null && var20x.getWorld() != null) {
                                 var7.remove(this.b(var20x.getWorld(), var20x.getBlockX(), var20x.getBlockY(), var20x.getBlockZ()));
                              }

                              if (var14[0] == 0L) {
                                 var14[0] = var14x + 30000L;
                              }

                              if (var14x < var14[0]) {
                                 var19[0]--;
                                 break;
                              }

                              var13[0]++;
                              var14[0] = 0L;
                           } else if (var21.nv()) {
                              var14[0] = 0L;
                              var20[0]++;
                           } else {
                              var14[0] = 0L;
                              var15.put(var21.mY(), new qI(var21, var14x + 30000L));
                           }
                        }

                        if (var19[0] >= var8.size() && var15.isEmpty()) {
                           this.cKM.remove(var4, var17);
                           this.cKH.BE().w(var17);
                           Player var24 = Bukkit.getPlayer(var4);
                           if (var24 != null) {
                              this.cKH
                                 .BD()
                                 .c(
                                    var24,
                                    () -> var24.sendMessage(
                                       nY.d(
                                          "template-bulk-spawn-complete",
                                          "{template}",
                                          var2.getKey(),
                                          "{spawned}",
                                          String.valueOf(var20[0]),
                                          "{requested}",
                                          String.valueOf(var3),
                                          "{failed}",
                                          String.valueOf(var13[0])
                                       )
                                    )
                                 );
                           }

                           if (var16[0] != null) {
                              var16[0].cancel();
                           }
                        }
                     } else {
                        this.cKM.remove(var4, var17);
                        this.cKH.BE().w(var17);
                        if (var16[0] != null) {
                           var16[0].cancel();
                        }
                     }
                  },
                  1L,
                  1L
               );
            return true;
         }
      }
   }

   private boolean ah(Location var1) {
      World var2 = var1.getWorld();
      if (var2 == null) {
         return false;
      } else {
         int var3 = var1.getBlockX();
         int var4 = var1.getBlockY();
         int var5 = var1.getBlockZ();
         if (var4 > var2.getMinHeight() && var4 + 1 < var2.getMaxHeight()) {
            Block var6 = var2.getBlockAt(var3, var4, var5);
            Block var7 = var6.getRelative(0, 1, 0);
            Block var8 = var6.getRelative(0, -1, 0);
            return var2.getWorldBorder().isInside(var1) && this.q(var6) && this.q(var7) && this.r(var8) && !this.a(var2, var3, var4, var5);
         } else {
            return false;
         }
      }
   }

   private Location a(Location var1, Set<String> var2) {
      World var3 = var1.getWorld();
      if (var3 == null) {
         return null;
      } else {
         int var4 = var1.getBlockX();
         int var5 = var1.getBlockY();
         int var6 = var1.getBlockZ();

         for (int var7 = 0; var7 <= 8; var7++) {
            for (int var8 = -var7; var8 <= var7; var8++) {
               for (int var9 = -var7; var9 <= var7; var9++) {
                  if (var7 <= 0 || Math.max(Math.abs(var8), Math.abs(var9)) == var7) {
                     int var10 = var4 + var8;
                     int var11 = var6 + var9;

                     for (int var15 : cKG) {
                        int var16 = var5 + var15;
                        if (var16 > var3.getMinHeight() && var16 + 1 < var3.getMaxHeight()) {
                           String var17 = this.b(var3, var10, var16, var11);
                           if (!var2.contains(var17)) {
                              Block var18 = var3.getBlockAt(var10, var16, var11);
                              Block var19 = var18.getRelative(0, 1, 0);
                              Block var20 = var18.getRelative(0, -1, 0);
                              Location var21 = new Location(var3, var10 + 0.5, var16, var11 + 0.5, var1.getYaw(), var1.getPitch());
                              if (var3.getWorldBorder().isInside(var21)
                                 && this.q(var18)
                                 && this.q(var19)
                                 && this.r(var20)
                                 && !this.a(var3, var10, var16, var11)) {
                                 var2.add(var17);
                                 return var21;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   private boolean a(World var1, int var2, int var3, int var4) {
      if (!Bukkit.isOwnedByCurrentRegion(var1, var2 >> 4, var4 >> 4, 1)) {
         return true;
      } else {
         BoundingBox var5 = new BoundingBox(var2 + 0.2, var3, var4 + 0.2, var2 + 0.8, var3 + 1.8, var4 + 0.8);
         return !var1.getNearbyEntities(var5, var0 -> var0 instanceof Player).isEmpty();
      }
   }

   private String b(World var1, int var2, int var3, int var4) {
      return var1.getUID() + ":" + var2 + ":" + var3 + ":" + var4;
   }

   private boolean q(Block var1) {
      Material var2 = var1.getType();
      return var1.isPassable()
         && !var1.isLiquid()
         && var2 != Material.COBWEB
         && var2 != Material.FIRE
         && var2 != Material.SOUL_FIRE
         && var2 != Material.POWDER_SNOW
         && var2 != Material.SWEET_BERRY_BUSH
         && var2 != Material.WITHER_ROSE;
   }

   private boolean r(Block var1) {
      Material var2 = var1.getType();
      return var2.isSolid()
         && !var1.isLiquid()
         && var2 != Material.MAGMA_BLOCK
         && var2 != Material.CACTUS
         && var2 != Material.CAMPFIRE
         && var2 != Material.SOUL_CAMPFIRE
         && var2 != Material.POINTED_DRIPSTONE;
   }

   private boolean au(CommandSender var1, String[] var2) {
      if (!this.r(var1, "practicebot.admin.despawn")) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else if (!this.cKH.Br()) {
         var1.sendMessage(nY.cK("npc-engine-not-ready"));
         return true;
      } else if (var2.length < 2) {
         var1.sendMessage(nY.cK("invalid-usage.despawn"));
         return true;
      } else {
         World var3 = this.dl(var2[1]);
         if (var3 == null) {
            var1.sendMessage(nY.d("errors.world-not-found", "{world}", var2[1]));
            return true;
         } else if (var2.length >= 3) {
            String var5 = String.join(" ", Arrays.copyOfRange(var2, 2, var2.length)).trim();
            if (var5.isEmpty()) {
               var1.sendMessage(nY.cK("invalid-usage.despawn"));
               return true;
            } else if (!this.cKH.BE().a(var3, var5, oi.MANUAL)) {
               var1.sendMessage(nY.d("errors.bot-not-found-in-world", "{bot}", var5, "{world}", var3.getName()));
               return true;
            } else {
               var1.sendMessage(nY.d("world-despawned-one", "{world}", var3.getName(), "{bot}", var5));
               return true;
            }
         } else {
            op var4 = this.cKH.BE().a(var3, oi.MANUAL);
            var1.sendMessage(nY.d("world-despawned", "{world}", var3.getName(), "{count}", String.valueOf(var4.CS()), "{respawns}", String.valueOf(var4.CT())));
            return true;
         }
      }
   }

   @Override
   public List<String> onTabComplete(CommandSender var1, Command var2, String var3, String[] var4) {
      if (!this.ag(var1)) {
         return Collections.emptyList();
      } else if (var4.length == 0) {
         return Collections.emptyList();
      } else {
         String var5 = var4[0].toLowerCase(Locale.ROOT);
         if (var4.length == 1) {
            ArrayList var9 = new ArrayList();
            if (this.r(var1, "practicebot.admin.license")) {
               this.a(var9, "license", var4[0]);
            }

            if (this.r(var1, "practicebot.admin.status")) {
               this.a(var9, "status", var4[0]);
            }

            if (!this.cKH.Bf()) {
               return var9;
            } else {
               if (this.r(var1, "practicebot.admin.trim")) {
                  this.a(var9, "trim", var4[0]);
               }

               if (this.r(var1, "practicebot.admin.egui")) {
                  this.a(var9, "egui", var4[0]);
               }

               if (this.r(var1, "practicebot.admin.config")) {
                  this.a(var9, "config", var4[0]);
               }

               if (this.r(var1, "practicebot.admin.bot")) {
                  this.a(var9, "bot", var4[0]);
               }

               if (this.r(var1, "practicebot.admin.stats")) {
                  this.a(var9, "stats", var4[0]);
               }

               if (this.r(var1, "practicebot.admin.cleanup")) {
                  this.a(var9, "cleanup", var4[0]);
               }

               if (this.r(var1, "practicebot.admin.reload")) {
                  this.a(var9, "reload", var4[0]);
               }

               if (this.ae(var1)) {
                  this.a(var9, "template", var4[0]);
               }

               if (this.r(var1, "practicebot.admin.despawn")) {
                  this.a(var9, "despawn", var4[0]);
               }

               this.a(var9, "help", var4[0]);
               return var9;
            }
         } else if (var5.equals("license") && this.r(var1, "practicebot.admin.license")) {
            if (var4.length == 2) {
               ArrayList var8 = new ArrayList();
               this.a(var8, "status", var4[1]);
               this.a(var8, "refresh", var4[1]);
               this.a(var8, "set", var4[1]);
               this.a(var8, "request", var4[1]);
               this.a(var8, "import", var4[1]);
               return var8;
            } else {
               return Collections.emptyList();
            }
         } else if (!this.cKH.Bf()) {
            return Collections.emptyList();
         } else if (var5.equals("config") && this.r(var1, "practicebot.admin.config")) {
            return this.cKI.h(var4);
         } else if (var5.equals("bot") && this.r(var1, "practicebot.admin.bot")) {
            return this.cKJ.h(var4);
         } else if (var5.equals("stats") && this.r(var1, "practicebot.admin.stats")) {
            return this.cKK.h(var4);
         } else if (var5.equals("cleanup") && this.r(var1, "practicebot.admin.cleanup")) {
            return this.cKL.h(var4);
         } else if (var5.equals("reload") && this.r(var1, "practicebot.admin.reload") && var4.length == 2) {
            return this.b(List.of("all", "config", "guis", "templates", "messages"), var4[1]);
         } else if (var5.equals("template")) {
            return this.av(var1, var4);
         } else {
            if (var5.equals("despawn") && this.r(var1, "practicebot.admin.despawn")) {
               if (var4.length == 2) {
                  return this.dB(var4[1]);
               }

               if (var4.length >= 3) {
                  World var6 = this.dl(var4[1]);
                  if (var6 == null) {
                     return Collections.emptyList();
                  }

                  String var7 = var4[var4.length - 1];
                  return this.b(var6, var7);
               }
            }

            return Collections.emptyList();
         }
      }
   }

   @EventHandler(
      priority = EventPriority.LOWEST
   )
   public void onPlayerCommandSend(PlayerCommandSendEvent var1) {
      if (!this.ag(var1.getPlayer())) {
         var1.getCommands().removeIf(qH::dz);
      }
   }

   static boolean dz(String var0) {
      if (var0 == null) {
         return false;
      } else {
         String var1 = var0.toLowerCase(Locale.ROOT);
         return var1.equals("practicebot-admin")
            || var1.equals("pbadmin")
            || var1.equals("practicebot:practicebot-admin")
            || var1.equals("practicebot:pbadmin");
      }
   }

   private List<String> av(CommandSender var1, String[] var2) {
      if (var2.length == 2) {
         ArrayList var5 = new ArrayList();
         if (this.r(var1, "practicebot.admin.template.list")) {
            this.a(var5, "list", var2[1]);
         }

         if (this.r(var1, "practicebot.admin.template.info")) {
            this.a(var5, "info", var2[1]);
         }

         if (this.r(var1, "practicebot.admin.template.create")) {
            this.a(var5, "create", var2[1]);
         }

         if (this.r(var1, "practicebot.admin.template.edit")) {
            this.a(var5, "edit", var2[1]);
         }

         if (this.r(var1, "practicebot.admin.template.cancel")) {
            this.a(var5, "cancel", var2[1]);
         }

         if (this.r(var1, "practicebot.admin.template.delete")) {
            this.a(var5, "delete", var2[1]);
         }

         if (this.r(var1, "practicebot.admin.template.clone")) {
            this.a(var5, "clone", var2[1]);
         }

         if (this.r(var1, "practicebot.admin.template.validate")) {
            this.a(var5, "validate", var2[1]);
         }

         if (this.r(var1, "practicebot.admin.template.despawn")) {
            this.a(var5, "despawn", var2[1]);
         }

         if (this.r(var1, "practicebot.admin.template.spawn")) {
            this.a(var5, "spawn", var2[1]);
         }

         return var5;
      } else {
         String var3 = var2[1].toLowerCase(Locale.ROOT);
         if (var3.equals("list") && var2.length == 3) {
            return this.b(List.of("1", "2", "3"), var2[2]);
         } else if ((
               var3.equals("edit") || var3.equals("delete") || var3.equals("spawn") || var3.equals("info") || var3.equals("clone") || var3.equals("despawn")
            )
            && var2.length == 3) {
            return this.dA(var2[2]);
         } else if (var3.equals("validate") && var2.length == 3) {
            ArrayList var4 = new ArrayList<>(List.of("*"));
            var4.addAll(this.cKH.BJ().Qz());
            return this.b(var4, var2[2]);
         } else {
            return var3.equals("spawn") && this.r(var1, "practicebot.admin.template.spawn") ? this.k(var2) : Collections.emptyList();
         }
      }
   }

   private List<String> k(String[] var1) {
      if (var1.length < 3) {
         return Collections.emptyList();
      } else {
         uH var2 = this.cKH.BJ().eS(var1[2]);
         if (var2 == null) {
            return Collections.emptyList();
         } else {
            boolean var3 = this.a(var2, var1);
            if (var1.length == 4) {
               ArrayList var5 = new ArrayList();
               this.a(var5, "10", var1[3]);
               this.a(var5, "50", var1[3]);
               this.a(var5, "100", var1[3]);
               this.a(var5, "200", var1[3]);
               this.a(var5, "400", var1[3]);
               this.a(var5, "500", var1[3]);
               if (var2.OI() == uR.REQUIRED) {
                  var5.addAll(this.dC(var1[3]));
                  return var5;
               } else if (var2.OI() != uR.NONE && var2.OI() != uR.BOT) {
                  var5.addAll(this.dC(var1[3]));
                  var5.addAll(this.dB(var1[3]));
                  return var5;
               } else {
                  var5.addAll(this.dB(var1[3]));
                  return var5;
               }
            } else {
               int var4 = var3 ? 4 : 3;
               return var1.length == var4 + 1 ? this.dB(var1[var4]) : Collections.emptyList();
            }
         }
      }
   }

   private boolean a(uH var1, String[] var2) {
      if (var1.OI() == uR.REQUIRED) {
         return true;
      } else if (var1.OI() == uR.NONE || var1.OI() == uR.BOT) {
         return false;
      } else if (var2.length <= 4) {
         return false;
      } else {
         World var3 = Bukkit.getWorld(var2[3]);
         return var3 == null;
      }
   }

   private boolean ae(CommandSender var1) {
      return this.r(var1, "practicebot.admin.template.list")
         || this.r(var1, "practicebot.admin.template.info")
         || this.r(var1, "practicebot.admin.template.create")
         || this.r(var1, "practicebot.admin.template.edit")
         || this.r(var1, "practicebot.admin.template.cancel")
         || this.r(var1, "practicebot.admin.template.delete")
         || this.r(var1, "practicebot.admin.template.clone")
         || this.r(var1, "practicebot.admin.template.validate")
         || this.r(var1, "practicebot.admin.template.despawn")
         || this.r(var1, "practicebot.admin.template.spawn");
   }

   private List<String> b(List<String> var1, String var2) {
      return var1.stream().filter(var1x -> var1x.toLowerCase(Locale.ROOT).startsWith(var2.toLowerCase(Locale.ROOT))).toList();
   }

   private List<String> dA(String var1) {
      ArrayList var2 = new ArrayList();

      for (String var4 : this.cKH.BJ().Qy()) {
         this.a(var2, var4, var1);
      }

      return var2;
   }

   private List<String> dB(String var1) {
      ArrayList var2 = new ArrayList();

      for (World var4 : Bukkit.getWorlds()) {
         this.a(var2, var4.getName(), var1);
      }

      return var2;
   }

   private List<String> dC(String var1) {
      ArrayList var2 = new ArrayList();

      for (Player var4 : Bukkit.getOnlinePlayers()) {
         this.a(var2, var4.getName(), var1);
      }

      return var2;
   }

   private List<String> b(World var1, String var2) {
      ArrayList var3 = new ArrayList();

      for (String var5 : this.cKH.BE().c(var1)) {
         this.a(var3, var5, var2);
      }

      return var3;
   }

   private World dl(String var1) {
      World var2 = Bukkit.getWorld(var1);
      if (var2 != null) {
         return var2;
      } else {
         for (World var4 : Bukkit.getWorlds()) {
            if (var4.getName().equalsIgnoreCase(var1)) {
               return var4;
            }
         }

         return null;
      }
   }

   private Player dm(String var1) {
      Player var2 = Bukkit.getPlayerExact(var1);
      if (var2 != null) {
         return var2;
      } else {
         for (Player var4 : Bukkit.getOnlinePlayers()) {
            if (var4.getName().equalsIgnoreCase(var1)) {
               return var4;
            }
         }

         return null;
      }
   }

   private Double dD(String var1) {
      try {
         return Double.parseDouble(var1);
      } catch (NumberFormatException var3) {
         return null;
      }
   }

   private Float dE(String var1) {
      try {
         return Float.parseFloat(var1);
      } catch (NumberFormatException var3) {
         return null;
      }
   }

   private Integer dF(String var1) {
      try {
         int var2 = Integer.parseInt(var1);
         return var2 > 0 ? var2 : null;
      } catch (NumberFormatException var3) {
         return null;
      }
   }

   private String bm(long var1) {
      return String.format(Locale.ROOT, "%.2fs", Math.max(0L, var1) / 20.0);
   }

   private String F(boolean var1) {
      return var1 ? "yes" : "no";
   }

   private boolean a(CommandSender var1, qJ var2) {
      if (var1 instanceof Player var3) {
         return var2.handle(var3);
      } else {
         var1.sendMessage(nY.cL("player-only"));
         return true;
      }
   }

   private boolean af(CommandSender var1) {
      return !(var1 instanceof Player) || var1.hasPermission("practicebot.admin") || var1.hasPermission(this.cKH.Bs().yJ());
   }

   private boolean ag(CommandSender var1) {
      return this.af(var1)
         ? true
         : var1.hasPermission("practicebot.admin.license")
            || var1.hasPermission("practicebot.admin.status")
            || var1.hasPermission("practicebot.admin.trim")
            || var1.hasPermission("practicebot.admin.egui")
            || var1.hasPermission("practicebot.admin.config")
            || var1.hasPermission("practicebot.admin.bot")
            || var1.hasPermission("practicebot.admin.reload")
            || var1.hasPermission("practicebot.admin.cleanup")
            || var1.hasPermission("practicebot.admin.stats")
            || var1.hasPermission("practicebot.admin.despawn")
            || this.ae(var1);
   }

   private boolean r(CommandSender var1, String var2) {
      return !(var1 instanceof Player) || var1.hasPermission(var2) || this.af(var1);
   }

   private void a(List<String> var1, String var2, String var3) {
      if (var2.toLowerCase(Locale.ROOT).startsWith(var3.toLowerCase(Locale.ROOT))) {
         var1.add(var2);
      }
   }
}
