/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.Entity
 *  org.bukkit.inventory.ItemStack
 *  org.jetbrains.annotations.Nullable
 */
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
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.tt;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uI;
import com.sheldera.practicebot.x.uJ;
import com.sheldera.practicebot.x.uK;
import com.sheldera.practicebot.x.uL;
import com.sheldera.practicebot.x.uM;
import com.sheldera.practicebot.x.uN;
import com.sheldera.practicebot.x.uO;
import com.sheldera.practicebot.x.uP;
import com.sheldera.practicebot.x.uQ;
import com.sheldera.practicebot.x.uR;
import com.sheldera.practicebot.x.uS;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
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

    static PracticeBotType k(nN nN2) {
        if (nN2 == null) {
            return PracticeBotType.NORMAL;
        }
        return switch (nN2) {
            default -> throw new MatchException(null, null);
            case nN.NORMAL -> PracticeBotType.NORMAL;
            case nN.CPVP -> PracticeBotType.CPVP;
            case nN.MACE -> PracticeBotType.MACE;
            case nN.CART -> PracticeBotType.CART;
            case nN.UHC -> PracticeBotType.UHC;
            case nN.DUMMY -> PracticeBotType.DUMMY;
        };
    }

    static MaceSettingsSnapshot z(nM nM2) {
        return new MaceSettingsSnapshot(nM2.uv(), nM2.ux(), nM2.uy(), nM2.uz(), nM2.uA(), nM2.uB(), nM2.uC(), nM2.uE(), nM2.uF(), nM2.uG(), nM2.uH(), nM2.uI(), nM2.uJ(), nM2.uK(), nM2.uL(), nM2.uM(), nM2.uN(), nM2.uO(), nM2.uw());
    }

    static MaceSettingsSnapshot a(uQ uQ2) {
        return new MaceSettingsSnapshot(uQ2.isEnabled(), uQ2.Pc(), uQ2.Pd(), uQ2.PX(), uQ2.PY(), uQ2.PZ(), uQ2.Qa(), uQ2.Qb(), uQ2.Hx(), uQ2.Qc(), uQ2.Qd(), uQ2.Qe(), uQ2.Ph(), uQ2.Qf(), uQ2.Qg(), uQ2.Qh(), uQ2.Qi(), uQ2.Qj(), uQ2.Qk());
    }

    static UhcSettingsSnapshot aa(nM nM2) {
        return new UhcSettingsSnapshot(nM2.vy(), nM2.vz(), nM2.vA(), nM2.vB(), nM2.vD(), nM2.vE(), nM2.vF(), nM2.vG(), nM2.vH(), nM2.vI(), nM2.vJ(), nM2.vK(), nM2.vL(), nM2.vM(), nM2.vN(), nM2.vO(), nM2.vP(), nM2.vQ(), nM2.vR(), nM2.vS(), nM2.vT());
    }

    static CartSettingsSnapshot ab(nM nM2) {
        return new CartSettingsSnapshot(nM2.uQ(), nM2.uR(), nM2.uS(), nM2.uT(), nM2.uU(), nM2.vj(), nM2.uX(), nM2.uY(), nM2.uZ(), nM2.va(), nM2.vb(), nM2.vc(), nM2.vd(), nM2.ve(), nM2.vf(), nM2.vg(), nM2.vh(), nM2.vi(), nM2.vk(), nM2.vl(), nM2.vm(), nM2.vn(), nM2.vo(), nM2.vp(), nM2.vq(), nM2.vr(), nM2.vs(), nM2.vt(), nM2.vv(), nM2.vw());
    }

    static CartSettingsSnapshot a(uK uK2) {
        return new CartSettingsSnapshot(uK2.isEnabled(), uK2.Pc(), uK2.Pd(), uK2.Pe(), uK2.Pf(), uK2.Ps(), uK2.Hx(), uK2.Ph(), uK2.Pi(), uK2.Pj(), uK2.Pk(), uK2.Pl(), uK2.Pm(), uK2.Pn(), uK2.Po(), uK2.Pp(), uK2.Pq(), uK2.Pr(), uK2.Pt(), uK2.Pu(), uK2.Pv(), uK2.Pw(), uK2.Px(), uK2.Py(), uK2.Pz(), uK2.PA(), uK2.PB(), uK2.PC(), uK2.PD(), uK2.PE());
    }

    static UhcSettingsSnapshot a(uS uS2) {
        return new UhcSettingsSnapshot(uS2.isEnabled(), uS2.Pc(), uS2.Pd(), uS2.Qm(), uS2.Qn(), uS2.Po(), uS2.Qo(), uS2.Qp(), uS2.Qq(), uS2.Ph(), uS2.Qg(), uS2.Qr(), uS2.Qs(), uS2.Qt(), uS2.Qu(), uS2.Qv(), uS2.Qw(), uS2.PD(), uS2.Qd(), uS2.PC(), uS2.Qx());
    }

    static BotTemplateView b(uH uH2) {
        if (uH2 == null) {
            return null;
        }
        uL uL2 = uH2.OO();
        uO uO2 = uH2.OP();
        uJ uJ2 = uH2.ON();
        uM uM2 = uH2.OQ();
        uI uI2 = uO2.PS();
        uI uI3 = uO2.PT();
        uI uI4 = uO2.PU();
        uI uI5 = uO2.PV();
        ItemStack itemStack = uO2.wl();
        return new BotTemplateView(uH2.getKey(), uH2.jx(), uH2.iA(), tr.k(uH2.tp()), tr.c(uH2.OI()), tr.a(uH2.OJ()), tr.a(uH2.OK()), uH2.OL(), uH2.OM(), new BotTemplateView$BehaviorView(uH2.OG(), uJ2.tO(), uJ2.OX(), uJ2.OY(), uJ2.tY(), uJ2.tZ(), uJ2.ua(), uJ2.ub(), uJ2.uc(), uJ2.ue()), new BotTemplateView$CombatView(uL2.PF(), uL2.PG(), uL2.PH(), uL2.PI(), uL2.PJ(), uL2.PK(), uL2.PL(), uL2.Pd(), uL2.PM(), uL2.PN(), uL2.PO(), uL2.PP(), uL2.PQ()), new BotTemplateView$InventoryView(uO2.vZ(), uO2.wa(), uO2.wf(), uO2.wg(), uO2.wb(), uO2.wc(), uO2.wd(), uO2.we(), uO2.wi(), uO2.wj(), itemStack == null ? null : itemStack.getType().name(), new BotTemplateView$ArmorTrimView(uI2.me(), uI2.OV()), new BotTemplateView$ArmorTrimView(uI3.me(), uI3.OV()), new BotTemplateView$ArmorTrimView(uI4.me(), uI4.OV()), new BotTemplateView$ArmorTrimView(uI5.me(), uI5.OV())), new BotTemplateView$CpvpView(uM2.isEnabled(), uM2.PR(), uM2.Hv(), uM2.Hx(), uM2.Hy(), uM2.Hz(), uM2.HA(), uM2.HB(), uM2.HC(), uM2.HD(), uM2.HE(), uM2.HF(), uM2.HG()), new BotTemplateView$SkinView("PLAYER_NAME", uH2.getSkinName(), null, null));
    }

    static PracticeBotStateSnapshot a(tt tt2, ud ud2, nM nM2) {
        UUID uUID = ud2.nv() && ud2.jw() != null ? ud2.jw().getUniqueId() : null;
        Location location = tr.ao(ud2);
        String string = tt2.Nf().BE().y(ud2);
        return new PracticeBotStateSnapshot(ud2.iE(), uUID, ud2.jx(), tr.k(nM2.tp()), ud2.nv(), ud2.nv() && ud2.jw() != null && !ud2.jw().isDead(), tt2.g(ud2, nM2), nM2.tO(), nM2.wP(), nM2.wP() && nM2.wQ().HD(), nM2.wP() && nM2.wQ().HB(), nM2.uc(), string != null, nM2.tH(), nM2.tI(), nM2.tE(), string, location == null ? null : new PracticeBotLocationSnapshot(location.getWorld().getUID(), location.getWorld().getName(), location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch()), tr.av(nM2.tG()));
    }

    static PracticeBotTargetSnapshot av(@Nullable UUID uUID) {
        if (uUID == null) {
            return null;
        }
        Entity entity = Bukkit.getEntity((UUID)uUID);
        if (entity != null) {
            ud ud2 = uk.Oa().at(entity);
            if (ud2 != null && ud2.o(nM.class)) {
                return new PracticeBotTargetSnapshot(uUID, ud2.iE(), ud2.jx(), PracticeBotTargetSnapshot$Kind.BOT);
            }
            return new PracticeBotTargetSnapshot(uUID, null, entity.getName(), PracticeBotTargetSnapshot$Kind.HUMAN);
        }
        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer((UUID)uUID);
        return new PracticeBotTargetSnapshot(uUID, null, offlinePlayer.getName(), PracticeBotTargetSnapshot$Kind.HUMAN);
    }

    static BotTemplateView$TargetBindingMode c(uR uR2) {
        if (uR2 == null) {
            return BotTemplateView$TargetBindingMode.REQUIRED;
        }
        return switch (uR2) {
            default -> throw new MatchException(null, null);
            case uR.REQUIRED -> BotTemplateView$TargetBindingMode.REQUIRED;
            case uR.NONE -> BotTemplateView$TargetBindingMode.NONE;
            case uR.BOT -> BotTemplateView$TargetBindingMode.BOT;
        };
    }

    static BotTemplateView$DeathMode a(uN uN2) {
        if (uN2 == null) {
            return BotTemplateView$DeathMode.REMOVE;
        }
        return switch (uN2) {
            default -> throw new MatchException(null, null);
            case uN.REMOVE -> BotTemplateView$DeathMode.REMOVE;
            case uN.RESPAWN -> BotTemplateView$DeathMode.RESPAWN;
        };
    }

    static BotTemplateView$KillMode a(uP uP2) {
        if (uP2 == null) {
            return BotTemplateView$KillMode.DESPAWN;
        }
        return switch (uP2) {
            default -> throw new MatchException(null, null);
            case uP.DESPAWN -> BotTemplateView$KillMode.DESPAWN;
            case uP.RESPAWN -> BotTemplateView$KillMode.RESPAWN;
            case uP.NONE -> BotTemplateView$KillMode.NONE;
        };
    }

    private static Location ao(ud ud2) {
        Location location = ud2.nr();
        if (location != null && location.getWorld() != null) {
            return location.clone();
        }
        if (ud2.nv() && ud2.jw() != null) {
            return ud2.jw().getLocation().clone();
        }
        return null;
    }
}

