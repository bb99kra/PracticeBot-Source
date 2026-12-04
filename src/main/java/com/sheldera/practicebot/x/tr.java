package com.sheldera.practicebot.x;

import com.sheldera.practicebot.api.PracticeBotType;
import com.sheldera.practicebot.api.bot.PracticeBotLocationSnapshot;
import com.sheldera.practicebot.api.bot.PracticeBotStateSnapshot;
import com.sheldera.practicebot.api.bot.PracticeBotTargetSnapshot;
import com.sheldera.practicebot.api.bot.PracticeBotTargetSnapshot$Kind;
import com.sheldera.practicebot.api.cart.CartSettingsSnapshot;
import com.sheldera.practicebot.api.mace.MaceSettingsSnapshot;
import com.sheldera.practicebot.api.template.BotTemplateView;
import com.sheldera.practicebot.api.template.BotTemplateView$ArmorTrimView;
import com.sheldera.practicebot.api.template.BotTemplateView$BehaviorView;
import com.sheldera.practicebot.api.template.BotTemplateView$CombatView;
import com.sheldera.practicebot.api.template.BotTemplateView$CpvpView;
import com.sheldera.practicebot.api.template.BotTemplateView$DeathMode;
import com.sheldera.practicebot.api.template.BotTemplateView$InventoryView;
import com.sheldera.practicebot.api.template.BotTemplateView$KillMode;
import com.sheldera.practicebot.api.template.BotTemplateView$SkinView;
import com.sheldera.practicebot.api.template.BotTemplateView$TargetBindingMode;
import com.sheldera.practicebot.api.uhc.UhcSettingsSnapshot;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;

final class tr {
   private tr() {
   }

   static PracticeBotType k(nN var0) {
      if (var0 == null) {
         return PracticeBotType.NORMAL;
      } else {
         return switch (var0) {
            case NORMAL -> PracticeBotType.NORMAL;
            case CPVP -> PracticeBotType.CPVP;
            case MACE -> PracticeBotType.MACE;
            case CART -> PracticeBotType.CART;
            case UHC -> PracticeBotType.UHC;
            case DUMMY -> PracticeBotType.DUMMY;
         };
      }
   }

   static MaceSettingsSnapshot z(nM var0) {
      return new MaceSettingsSnapshot(
         var0.uv(),
         var0.ux(),
         var0.uy(),
         var0.uz(),
         var0.uA(),
         var0.uB(),
         var0.uC(),
         var0.uE(),
         var0.uF(),
         var0.uG(),
         var0.uH(),
         var0.uI(),
         var0.uJ(),
         var0.uK(),
         var0.uL(),
         var0.uM(),
         var0.uN(),
         var0.uO(),
         var0.uw()
      );
   }

   static MaceSettingsSnapshot a(uQ var0) {
      return new MaceSettingsSnapshot(
         var0.isEnabled(),
         var0.Pc(),
         var0.Pd(),
         var0.PX(),
         var0.PY(),
         var0.PZ(),
         var0.Qa(),
         var0.Qb(),
         var0.Hx(),
         var0.Qc(),
         var0.Qd(),
         var0.Qe(),
         var0.Ph(),
         var0.Qf(),
         var0.Qg(),
         var0.Qh(),
         var0.Qi(),
         var0.Qj(),
         var0.Qk()
      );
   }

   static UhcSettingsSnapshot aa(nM var0) {
      return new UhcSettingsSnapshot(
         var0.vy(),
         var0.vz(),
         var0.vA(),
         var0.vB(),
         var0.vD(),
         var0.vE(),
         var0.vF(),
         var0.vG(),
         var0.vH(),
         var0.vI(),
         var0.vJ(),
         var0.vK(),
         var0.vL(),
         var0.vM(),
         var0.vN(),
         var0.vO(),
         var0.vP(),
         var0.vQ(),
         var0.vR(),
         var0.vS(),
         var0.vT()
      );
   }

   static CartSettingsSnapshot ab(nM var0) {
      return new CartSettingsSnapshot(
         var0.uQ(),
         var0.uR(),
         var0.uS(),
         var0.uT(),
         var0.uU(),
         var0.vj(),
         var0.uX(),
         var0.uY(),
         var0.uZ(),
         var0.va(),
         var0.vb(),
         var0.vc(),
         var0.vd(),
         var0.ve(),
         var0.vf(),
         var0.vg(),
         var0.vh(),
         var0.vi(),
         var0.vk(),
         var0.vl(),
         var0.vm(),
         var0.vn(),
         var0.vo(),
         var0.vp(),
         var0.vq(),
         var0.vr(),
         var0.vs(),
         var0.vt(),
         var0.vv(),
         var0.vw()
      );
   }

   static CartSettingsSnapshot a(uK var0) {
      return new CartSettingsSnapshot(
         var0.isEnabled(),
         var0.Pc(),
         var0.Pd(),
         var0.Pe(),
         var0.Pf(),
         var0.Ps(),
         var0.Hx(),
         var0.Ph(),
         var0.Pi(),
         var0.Pj(),
         var0.Pk(),
         var0.Pl(),
         var0.Pm(),
         var0.Pn(),
         var0.Po(),
         var0.Pp(),
         var0.Pq(),
         var0.Pr(),
         var0.Pt(),
         var0.Pu(),
         var0.Pv(),
         var0.Pw(),
         var0.Px(),
         var0.Py(),
         var0.Pz(),
         var0.PA(),
         var0.PB(),
         var0.PC(),
         var0.PD(),
         var0.PE()
      );
   }

   static UhcSettingsSnapshot a(uS var0) {
      return new UhcSettingsSnapshot(
         var0.isEnabled(),
         var0.Pc(),
         var0.Pd(),
         var0.Qm(),
         var0.Qn(),
         var0.Po(),
         var0.Qo(),
         var0.Qp(),
         var0.Qq(),
         var0.Ph(),
         var0.Qg(),
         var0.Qr(),
         var0.Qs(),
         var0.Qt(),
         var0.Qu(),
         var0.Qv(),
         var0.Qw(),
         var0.PD(),
         var0.Qd(),
         var0.PC(),
         var0.Qx()
      );
   }

   static BotTemplateView b(uH var0) {
      if (var0 == null) {
         return null;
      } else {
         uL var1 = var0.OO();
         uO var2 = var0.OP();
         uJ var3 = var0.ON();
         uM var4 = var0.OQ();
         uI var5 = var2.PS();
         uI var6 = var2.PT();
         uI var7 = var2.PU();
         uI var8 = var2.PV();
         ItemStack var9 = var2.wl();
         return new BotTemplateView(
            var0.getKey(),
            var0.jx(),
            var0.iA(),
            k(var0.tp()),
            c(var0.OI()),
            a(var0.OJ()),
            a(var0.OK()),
            var0.OL(),
            var0.OM(),
            new BotTemplateView$BehaviorView(var0.OG(), var3.tO(), var3.OX(), var3.OY(), var3.tY(), var3.tZ(), var3.ua(), var3.ub(), var3.uc(), var3.ue()),
            new BotTemplateView$CombatView(
               var1.PF(), var1.PG(), var1.PH(), var1.PI(), var1.PJ(), var1.PK(), var1.PL(), var1.Pd(), var1.PM(), var1.PN(), var1.PO(), var1.PP(), var1.PQ()
            ),
            new BotTemplateView$InventoryView(
               var2.vZ(),
               var2.wa(),
               var2.wf(),
               var2.wg(),
               var2.wb(),
               var2.wc(),
               var2.wd(),
               var2.we(),
               var2.wi(),
               var2.wj(),
               var9 == null ? null : var9.getType().name(),
               new BotTemplateView$ArmorTrimView(var5.me(), var5.OV()),
               new BotTemplateView$ArmorTrimView(var6.me(), var6.OV()),
               new BotTemplateView$ArmorTrimView(var7.me(), var7.OV()),
               new BotTemplateView$ArmorTrimView(var8.me(), var8.OV())
            ),
            new BotTemplateView$CpvpView(
               var4.isEnabled(),
               var4.PR(),
               var4.Hv(),
               var4.Hx(),
               var4.Hy(),
               var4.Hz(),
               var4.HA(),
               var4.HB(),
               var4.HC(),
               var4.HD(),
               var4.HE(),
               var4.HF(),
               var4.HG()
            ),
            new BotTemplateView$SkinView("PLAYER_NAME", var0.getSkinName(), null, null)
         );
      }
   }

   static PracticeBotStateSnapshot a(tt var0, ud var1, nM var2) {
      UUID var3 = var1.nv() && var1.jw() != null ? var1.jw().getUniqueId() : null;
      Location var4 = ao(var1);
      String var5 = var0.Nf().BE().y(var1);
      return new PracticeBotStateSnapshot(
         var1.iE(),
         var3,
         var1.jx(),
         k(var2.tp()),
         var1.nv(),
         var1.nv() && var1.jw() != null && !var1.jw().isDead(),
         var0.g(var1, var2),
         var2.tO(),
         var2.wP(),
         var2.wP() && var2.wQ().HD(),
         var2.wP() && var2.wQ().HB(),
         var2.uc(),
         var5 != null,
         var2.tH(),
         var2.tI(),
         var2.tE(),
         var5,
         var4 == null
            ? null
            : new PracticeBotLocationSnapshot(
               var4.getWorld().getUID(), var4.getWorld().getName(), var4.getX(), var4.getY(), var4.getZ(), var4.getYaw(), var4.getPitch()
            ),
         av(var2.tG())
      );
   }

   static PracticeBotTargetSnapshot av(@Nullable UUID var0) {
      if (var0 == null) {
         return null;
      } else {
         Entity var1 = Bukkit.getEntity(var0);
         if (var1 != null) {
            ud var3 = uk.Oa().at(var1);
            return var3 != null && var3.o(nM.class)
               ? new PracticeBotTargetSnapshot(var0, var3.iE(), var3.jx(), PracticeBotTargetSnapshot$Kind.BOT)
               : new PracticeBotTargetSnapshot(var0, null, var1.getName(), PracticeBotTargetSnapshot$Kind.HUMAN);
         } else {
            OfflinePlayer var2 = Bukkit.getOfflinePlayer(var0);
            return new PracticeBotTargetSnapshot(var0, null, var2.getName(), PracticeBotTargetSnapshot$Kind.HUMAN);
         }
      }
   }

   static BotTemplateView$TargetBindingMode c(uR var0) {
      if (var0 == null) {
         return BotTemplateView$TargetBindingMode.REQUIRED;
      } else {
         return switch (var0) {
            case REQUIRED -> BotTemplateView$TargetBindingMode.REQUIRED;
            case NONE -> BotTemplateView$TargetBindingMode.NONE;
            case BOT -> BotTemplateView$TargetBindingMode.BOT;
         };
      }
   }

   static BotTemplateView$DeathMode a(uN var0) {
      if (var0 == null) {
         return BotTemplateView$DeathMode.REMOVE;
      } else {
         return switch (var0) {
            case REMOVE -> BotTemplateView$DeathMode.REMOVE;
            case RESPAWN -> BotTemplateView$DeathMode.RESPAWN;
         };
      }
   }

   static BotTemplateView$KillMode a(uP var0) {
      if (var0 == null) {
         return BotTemplateView$KillMode.DESPAWN;
      } else {
         return switch (var0) {
            case DESPAWN -> BotTemplateView$KillMode.DESPAWN;
            case RESPAWN -> BotTemplateView$KillMode.RESPAWN;
            case NONE -> BotTemplateView$KillMode.NONE;
         };
      }
   }

   private static Location ao(ud var0) {
      Location var1 = var0.nr();
      if (var1 != null && var1.getWorld() != null) {
         return var1.clone();
      } else {
         return var0.nv() && var0.jw() != null ? var0.jw().getLocation().clone() : null;
      }
   }
}
