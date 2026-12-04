/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.Registry
 *  org.bukkit.World
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCCloneEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.npc.templates.Template;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.AttributeTrait;
import com.sheldera.nexusnpc.core.trait.BoundingBoxTrait;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.nexusnpc.core.trait.ForcefieldTrait;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.HomeTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import com.sheldera.nexusnpc.core.trait.SkinLayers;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.nexusnpc.core.trait.TargetableTrait;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import com.sheldera.practicebot.x.eA;
import com.sheldera.practicebot.x.eB;
import com.sheldera.practicebot.x.eC;
import com.sheldera.practicebot.x.eD;
import com.sheldera.practicebot.x.eE;
import com.sheldera.practicebot.x.eG;
import com.sheldera.practicebot.x.eH;
import com.sheldera.practicebot.x.eI;
import com.sheldera.practicebot.x.eK;
import com.sheldera.practicebot.x.eM;
import com.sheldera.practicebot.x.eN;
import com.sheldera.practicebot.x.eO;
import com.sheldera.practicebot.x.eQ;
import com.sheldera.practicebot.x.eR;
import com.sheldera.practicebot.x.eS;
import com.sheldera.practicebot.x.eT;
import com.sheldera.practicebot.x.eU;
import com.sheldera.practicebot.x.eY;
import com.sheldera.practicebot.x.ev;
import com.sheldera.practicebot.x.ew;
import com.sheldera.practicebot.x.fA;
import com.sheldera.practicebot.x.fB;
import com.sheldera.practicebot.x.fH;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fJ;
import com.sheldera.practicebot.x.fd;
import com.sheldera.practicebot.x.fl;
import com.sheldera.practicebot.x.fm;
import com.sheldera.practicebot.x.fn;
import com.sheldera.practicebot.x.fr;
import com.sheldera.practicebot.x.fu;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.fx;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.iR;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.je;
import com.sheldera.practicebot.x.jo;
import com.sheldera.practicebot.x.kl;
import com.sheldera.practicebot.x.ks;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.kx;
import com.sheldera.practicebot.x.ky;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.Registry;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

final class ey {
    private static final DecimalFormat uw;
    private static final Pattern ux;
    private static final Pattern uy;
    private static final List<String> uz;
    private final eD uA;
    private final eH uB;
    private final ev uC;
    private final eY uD;
    private eR uE;
    private final eK uF;
    private final fl uG;
    private final fn uH;
    private final fu uI;
    private final fI uJ;
    private final fx uK;
    private final fw uL;
    private final fd uM;
    private final fA uN;
    private final fH uO;
    private final Set<UUID> uP = ConcurrentHashMap.newKeySet();
    private final AtomicBoolean uQ = new AtomicBoolean();
    private final AtomicLong uR = new AtomicLong();
    private final AtomicBoolean uS = new AtomicBoolean();
    private static final /* synthetic */ String uT;
    private static final /* synthetic */ String uU;
    private static final /* synthetic */ String uV;
    private static final /* synthetic */ String uW;
    private static final /* synthetic */ String uX;
    private static final /* synthetic */ String uY;
    private static final /* synthetic */ String uZ;
    private static final /* synthetic */ String va;
    private static final /* synthetic */ String vb;
    private static final /* synthetic */ String vc;
    private static final /* synthetic */ String vd;
    private static final /* synthetic */ String ve;
    private static final /* synthetic */ String vf;
    private static final /* synthetic */ String vg;
    private static final /* synthetic */ String vh;
    private static final /* synthetic */ String vi;
    private static final /* synthetic */ String vj;
    private static final /* synthetic */ String vk;
    private static final /* synthetic */ String vl;
    private static final /* synthetic */ String vm;
    private static final /* synthetic */ String vn;
    private static final /* synthetic */ String vo;
    private static final /* synthetic */ String vp;
    private static final /* synthetic */ String vq;
    private static final /* synthetic */ String vr;
    private static final /* synthetic */ String vs;
    private static final /* synthetic */ String vt;
    private static final /* synthetic */ String vu;
    private static final /* synthetic */ String vv;
    private static final /* synthetic */ String vw;
    private static final /* synthetic */ String vx;
    private static final /* synthetic */ String vy;
    private static final /* synthetic */ String vz;
    private static final /* synthetic */ String vA;
    private static final /* synthetic */ String vB;
    private static final /* synthetic */ String vC;
    private static final /* synthetic */ String vD;
    private static final /* synthetic */ String vE;
    private static final /* synthetic */ String vF;
    private static final /* synthetic */ String vG;
    private static final /* synthetic */ String vH;
    private static final /* synthetic */ String vI;
    private static final /* synthetic */ String vJ;
    private static final /* synthetic */ String vK;
    private static final /* synthetic */ String vL;
    private static final /* synthetic */ String vM;
    private static final /* synthetic */ String vN;
    private static final /* synthetic */ String vO;
    private static final /* synthetic */ String vP;
    private static final /* synthetic */ String vQ;
    private static final /* synthetic */ String vR;
    private static final /* synthetic */ String vS;
    private static final /* synthetic */ String vT;
    private static final /* synthetic */ String vU;
    private static final /* synthetic */ String vV;
    private static final /* synthetic */ String vW;
    private static final /* synthetic */ String vX;
    private static final /* synthetic */ String vY;
    private static final /* synthetic */ String vZ;
    private static final /* synthetic */ String wa;
    private static final /* synthetic */ String wb;
    private static final /* synthetic */ String wc;
    private static final /* synthetic */ String wd;
    private static final /* synthetic */ String we;
    private static final /* synthetic */ String wf;
    private static final /* synthetic */ String wg;
    private static final /* synthetic */ String wh;
    private static final /* synthetic */ String wi;
    private static final /* synthetic */ String wj;
    private static final /* synthetic */ String wk;
    private static final /* synthetic */ String wl;
    private static final /* synthetic */ String wm;
    private static final /* synthetic */ String wn;
    private static final /* synthetic */ String wo;
    private static final /* synthetic */ String wp;
    private static final /* synthetic */ String wq;
    private static final /* synthetic */ String wr;
    private static final /* synthetic */ String ws;
    private static final /* synthetic */ String wt;
    private static final /* synthetic */ String wu;
    private static final /* synthetic */ String wv;
    private static final /* synthetic */ String ww;
    private static final /* synthetic */ String wx;
    private static final /* synthetic */ String wy;
    private static final /* synthetic */ String wz;
    private static final /* synthetic */ String wA;
    private static final /* synthetic */ String wB;
    private static final /* synthetic */ String wC;
    private static final /* synthetic */ String wD;
    private static final /* synthetic */ String wE;
    private static final /* synthetic */ String wF;
    private static final /* synthetic */ String wG;
    private static final /* synthetic */ String wH;
    private static final /* synthetic */ String wI;
    private static final /* synthetic */ String wJ;
    private static final /* synthetic */ String wK;
    private static final /* synthetic */ String wL;
    private static final /* synthetic */ String wM;
    private static final /* synthetic */ String wN;
    private static final /* synthetic */ String wO;
    private static final /* synthetic */ String wP;
    private static final /* synthetic */ String wQ;
    private static final /* synthetic */ String wR;
    private static final /* synthetic */ String wS;
    private static final /* synthetic */ String wT;
    private static final /* synthetic */ String wU;
    private static final /* synthetic */ String wV;
    private static final /* synthetic */ String wW;
    private static final /* synthetic */ String wX;
    private static final /* synthetic */ String wY;
    private static final /* synthetic */ String wZ;
    private static final /* synthetic */ String xa;
    private static final /* synthetic */ String xb;
    private static final /* synthetic */ String xc;
    private static final /* synthetic */ String xd;
    private static final /* synthetic */ String xe;
    private static final /* synthetic */ String xf;
    private static final /* synthetic */ String xg;
    private static final /* synthetic */ String xh;
    private static final /* synthetic */ String xi;
    private static final /* synthetic */ String xj;
    private static final /* synthetic */ String xk;
    private static final /* synthetic */ String xl;
    private static final /* synthetic */ String xm;
    private static final /* synthetic */ String xn;
    private static final /* synthetic */ String xo;
    private static final /* synthetic */ String xp;
    private static final /* synthetic */ String xq;
    private static final /* synthetic */ String xr;
    private static final /* synthetic */ String xs;
    private static final /* synthetic */ String xt;
    private static final /* synthetic */ String xu;
    private static final /* synthetic */ String xv;
    private static final /* synthetic */ String xw;
    private static final /* synthetic */ String xx;
    private static final /* synthetic */ String xy;
    private static final /* synthetic */ String xz;
    private static final /* synthetic */ String xA;
    private static final /* synthetic */ String xB;
    private static final /* synthetic */ String xC;
    private static final /* synthetic */ String xD;
    private static final /* synthetic */ String xE;
    private static final /* synthetic */ String xF;
    private static final /* synthetic */ String xG;
    private static final /* synthetic */ String xH;
    private static final /* synthetic */ String xI;
    private static final /* synthetic */ String xJ;
    private static final /* synthetic */ String xK;
    private static final /* synthetic */ String xL;
    private static final /* synthetic */ String xM;
    private static final /* synthetic */ String xN;
    private static final /* synthetic */ String xO;
    private static final /* synthetic */ String xP;
    private static final /* synthetic */ String xQ;
    private static final /* synthetic */ String xR;
    private static final /* synthetic */ String xS;
    private static final /* synthetic */ String xT;
    private static final /* synthetic */ String xU;
    private static final /* synthetic */ String xV;
    private static final /* synthetic */ String xW;
    private static final /* synthetic */ String xX;
    private static final /* synthetic */ String xY;
    private static final /* synthetic */ String xZ;
    private static final /* synthetic */ String ya;
    private static final /* synthetic */ String yb;
    private static final /* synthetic */ String yc;
    private static final /* synthetic */ String yd;
    private static final /* synthetic */ String ye;
    private static final /* synthetic */ String yf;
    private static final /* synthetic */ String yg;
    private static final /* synthetic */ String yh;
    private static final /* synthetic */ String yi;
    private static final /* synthetic */ String yj;
    private static final /* synthetic */ String yk;
    private static final /* synthetic */ String yl;
    private static final /* synthetic */ String ym;
    private static final /* synthetic */ String yn;
    private static final /* synthetic */ String yo;
    private static final /* synthetic */ String yp;
    private static final /* synthetic */ String yq;
    private static final /* synthetic */ String yr;
    private static final /* synthetic */ String ys;
    private static final /* synthetic */ String yt;
    private static final /* synthetic */ String yu;
    private static final /* synthetic */ String yv;
    private static final /* synthetic */ String yw;
    private static final /* synthetic */ String yx;
    private static final /* synthetic */ String yy;
    private static final /* synthetic */ String yz;
    private static final /* synthetic */ String yA;
    private static final /* synthetic */ String yB;
    private static final /* synthetic */ String yC;
    private static final /* synthetic */ String yD;
    private static final /* synthetic */ String yE;
    private static final /* synthetic */ String yF;
    private static final /* synthetic */ String yG;
    private static final /* synthetic */ String yH;
    private static final /* synthetic */ String yI;
    private static final /* synthetic */ String yJ;
    private static final /* synthetic */ String yK;
    private static final /* synthetic */ String yL;
    private static final /* synthetic */ String yM;
    private static final /* synthetic */ String yN;
    private static final /* synthetic */ String yO;
    private static final /* synthetic */ String yP;
    private static final /* synthetic */ String yQ;
    private static final /* synthetic */ String yR;
    private static final /* synthetic */ String yS;
    private static final /* synthetic */ String yT;
    private static final /* synthetic */ String yU;
    private static final /* synthetic */ String yV;
    private static final /* synthetic */ String yW;
    private static final /* synthetic */ String yX;
    private static final /* synthetic */ String yY;
    private static final /* synthetic */ String yZ;
    private static final /* synthetic */ String za;
    private static final /* synthetic */ String zb;
    private static final /* synthetic */ String zc;
    private static final /* synthetic */ String zd;
    private static final /* synthetic */ String ze;
    private static final /* synthetic */ String zf;
    private static final /* synthetic */ String zg;
    private static final /* synthetic */ String zh;
    private static final /* synthetic */ String zi;
    private static final /* synthetic */ String zj;
    private static final /* synthetic */ String zk;
    private static final /* synthetic */ String zl;
    private static final /* synthetic */ String zm;
    private static final /* synthetic */ String zn;
    private static final /* synthetic */ String zo;
    private static final /* synthetic */ String zp;
    private static final /* synthetic */ String zq;
    private static final /* synthetic */ String zr;
    private static final /* synthetic */ String zs;
    private static final /* synthetic */ String zt;
    private static final /* synthetic */ String zu;
    private static final /* synthetic */ String zv;
    private static final /* synthetic */ String zw;
    private static final /* synthetic */ String zx;
    private static final /* synthetic */ String zy;
    private static final /* synthetic */ String zz;
    private static final /* synthetic */ String zA;
    private static final /* synthetic */ String zB;
    private static final /* synthetic */ String zC;
    private static final /* synthetic */ String zD;
    private static final /* synthetic */ String zE;
    private static final /* synthetic */ String zF;
    private static final /* synthetic */ String zG;
    private static final /* synthetic */ String zH;
    private static final /* synthetic */ String zI;
    private static final /* synthetic */ String zJ;
    private static final /* synthetic */ String zK;
    private static final /* synthetic */ String zL;
    private static final /* synthetic */ String zM;
    private static final /* synthetic */ String zN;
    private static final /* synthetic */ String zO;
    private static final /* synthetic */ String zP;
    private static final /* synthetic */ String zQ;
    private static final /* synthetic */ String zR;
    private static final /* synthetic */ String zS;
    private static final /* synthetic */ String zT;
    private static final /* synthetic */ String zU;
    private static final /* synthetic */ String zV;
    private static final /* synthetic */ String zW;
    private static final /* synthetic */ String zX;
    private static final /* synthetic */ String zY;
    private static final /* synthetic */ String zZ;
    private static final /* synthetic */ String Aa;
    private static final /* synthetic */ String Ab;
    private static final /* synthetic */ String Ac;
    private static final /* synthetic */ String Ad;
    private static final /* synthetic */ String Ae;
    private static final /* synthetic */ String Af;
    private static final /* synthetic */ String Ag;
    private static final /* synthetic */ String Ah;
    private static final /* synthetic */ String Ai;
    private static final /* synthetic */ String Aj;
    private static final /* synthetic */ String Ak;
    private static final /* synthetic */ String Al;
    private static final /* synthetic */ String Am;
    private static final /* synthetic */ String An;
    private static final /* synthetic */ String Ao;
    private static final /* synthetic */ String Ap;
    private static final /* synthetic */ String Aq;
    private static final /* synthetic */ String Ar;
    private static final /* synthetic */ String As;
    private static final /* synthetic */ String At;
    private static final /* synthetic */ String Au;
    private static final /* synthetic */ String Av;
    private static final /* synthetic */ String Aw;
    private static final /* synthetic */ String Ax;
    private static final /* synthetic */ String Ay;
    private static final /* synthetic */ String Az;
    private static final /* synthetic */ String AA;
    private static final /* synthetic */ String AB;
    private static final /* synthetic */ String AC;
    private static final /* synthetic */ String AD;
    private static final /* synthetic */ String AE;
    private static final /* synthetic */ String AF;
    private static final /* synthetic */ String AG;
    private static final /* synthetic */ String AH;
    private static final /* synthetic */ String AI;
    private static final /* synthetic */ String AJ;
    private static final /* synthetic */ String AK;
    private static final /* synthetic */ String AL;
    private static final /* synthetic */ String AM;
    private static final /* synthetic */ String AN;
    private static final /* synthetic */ String AO;
    private static final /* synthetic */ String AP;
    private static final /* synthetic */ String AQ;
    private static final /* synthetic */ String AR;
    private static final /* synthetic */ String AS;
    private static final /* synthetic */ String AT;
    private static final /* synthetic */ String AU;
    private static final /* synthetic */ String AV;
    private static final /* synthetic */ String AW;
    private static final /* synthetic */ String AX;
    private static final /* synthetic */ String AY;
    private static final /* synthetic */ String AZ;
    private static final /* synthetic */ String Ba;
    private static final /* synthetic */ String Bb;
    private static final /* synthetic */ String Bc;
    private static final /* synthetic */ String Bd;
    private static final /* synthetic */ String Be;
    private static final /* synthetic */ String Bf;
    private static final /* synthetic */ String Bg;
    private static final /* synthetic */ String Bh;
    private static final /* synthetic */ String Bi;
    private static final /* synthetic */ String Bj;
    private static final /* synthetic */ String Bk;
    private static final /* synthetic */ String Bl;
    private static final /* synthetic */ String Bm;
    private static final /* synthetic */ String Bn;
    private static final /* synthetic */ String Bo;
    private static final /* synthetic */ String Bp;
    private static final /* synthetic */ String Bq;
    private static final /* synthetic */ String Br;
    private static final /* synthetic */ String Bs;
    private static final /* synthetic */ String Bt;
    private static final /* synthetic */ String Bu;
    private static final /* synthetic */ String Bv;
    private static final /* synthetic */ String Bw;
    private static final /* synthetic */ String Bx;
    private static final /* synthetic */ String By;
    private static final /* synthetic */ String Bz;
    private static final /* synthetic */ String BA;
    private static final /* synthetic */ String BB;
    private static final /* synthetic */ String BC;
    private static final /* synthetic */ String BD;
    private static final /* synthetic */ String BE;
    private static final /* synthetic */ String BF;
    private static final /* synthetic */ String BG;
    private static final /* synthetic */ String BH;
    private static final /* synthetic */ String BI;
    private static final /* synthetic */ String BJ;
    private static final /* synthetic */ String BK;
    private static final /* synthetic */ String BL;
    private static final /* synthetic */ String BM;
    private static final /* synthetic */ String BN;
    private static final /* synthetic */ String BO;
    private static final /* synthetic */ String BP;
    private static final /* synthetic */ String BQ;
    private static final /* synthetic */ String BS;
    private static final /* synthetic */ String BT;
    private static final /* synthetic */ String BU;
    private static final /* synthetic */ String BV;
    private static final /* synthetic */ String BW;
    private static final /* synthetic */ String BX;
    private static final /* synthetic */ String BY;
    private static final /* synthetic */ String BZ;
    private static final /* synthetic */ String Ca;
    private static final /* synthetic */ String Cb;
    private static final /* synthetic */ String Cc;
    private static final /* synthetic */ String Cd;
    private static final /* synthetic */ String Ce;
    private static final /* synthetic */ String Cf;
    private static final /* synthetic */ String Cg;
    private static final /* synthetic */ String Ch;
    private static final /* synthetic */ String Ci;
    private static final /* synthetic */ String Cj;
    private static final /* synthetic */ String Ck;
    private static final /* synthetic */ String Cl;
    private static final /* synthetic */ String Cm;
    private static final /* synthetic */ String Cn;
    private static final /* synthetic */ String Co;
    private static final /* synthetic */ String Cp;
    private static final /* synthetic */ String Cq;
    private static final /* synthetic */ String Cr;
    private static final /* synthetic */ String Cs;
    private static final /* synthetic */ String Ct;
    private static final /* synthetic */ String Cu;
    private static final /* synthetic */ String Cv;
    private static final /* synthetic */ String Cw;
    private static final /* synthetic */ String Cx;
    private static final /* synthetic */ String Cy;
    private static final /* synthetic */ String Cz;
    private static final /* synthetic */ String CA;
    private static final /* synthetic */ String CB;
    private static final /* synthetic */ String CC;
    private static final /* synthetic */ String CD;
    private static final /* synthetic */ String CE;
    private static final /* synthetic */ String CF;
    private static final /* synthetic */ String CG;
    private static final /* synthetic */ String CH;
    private static final /* synthetic */ String CI;
    private static final /* synthetic */ String CJ;
    private static final /* synthetic */ String CK;
    private static final /* synthetic */ String CL;
    private static final /* synthetic */ String CM;
    private static final /* synthetic */ String CN;
    private static final /* synthetic */ String CO;
    private static final /* synthetic */ String CP;
    private static final /* synthetic */ String CQ;
    private static final /* synthetic */ String CR;
    private static final /* synthetic */ String CS;
    private static final /* synthetic */ String CT;
    private static final /* synthetic */ String CU;
    private static final /* synthetic */ String CV;
    private static final /* synthetic */ String CW;
    private static final /* synthetic */ String CX;
    private static final /* synthetic */ String CY;
    private static final /* synthetic */ String CZ;
    private static final /* synthetic */ String Da;
    private static final /* synthetic */ String Db;
    private static final /* synthetic */ String Dc;
    private static final /* synthetic */ String Dd;
    private static final /* synthetic */ String De;
    private static final /* synthetic */ String Df;
    private static final /* synthetic */ String Dg;
    private static final /* synthetic */ String Dh;
    private static final /* synthetic */ String Di;
    private static final /* synthetic */ String Dj;
    private static final /* synthetic */ String Dk;
    private static final /* synthetic */ String Dl;
    private static final /* synthetic */ String Dm;
    private static final /* synthetic */ String Dn;
    private static final /* synthetic */ String Do;
    private static final /* synthetic */ String Dp;
    private static final /* synthetic */ String Dq;
    private static final /* synthetic */ String Dr;
    private static final /* synthetic */ String Ds;
    private static final /* synthetic */ String Dt;
    private static final /* synthetic */ String Du;
    private static final /* synthetic */ String Dv;
    private static final /* synthetic */ String Dw;
    private static final /* synthetic */ String Dx;
    private static final /* synthetic */ String Dy;
    private static final /* synthetic */ String Dz;
    private static final /* synthetic */ String DA;
    private static final /* synthetic */ String DB;
    private static final /* synthetic */ String DC;
    private static final /* synthetic */ String DD;
    private static final /* synthetic */ String DE;
    private static final /* synthetic */ String DF;
    private static final /* synthetic */ String DG;
    private static final /* synthetic */ String DH;
    private static final /* synthetic */ String DI;
    private static final /* synthetic */ String DJ;
    private static final /* synthetic */ String DK;
    private static final /* synthetic */ String DL;
    private static final /* synthetic */ String DM;
    private static final /* synthetic */ String DN;
    private static final /* synthetic */ String DO;
    private static final /* synthetic */ String DP;
    private static final /* synthetic */ String DQ;
    private static final /* synthetic */ String DR;
    private static final /* synthetic */ String DS;
    private static final /* synthetic */ String DT;
    private static final /* synthetic */ String DU;
    private static final /* synthetic */ String DV;
    private static final /* synthetic */ String DW;
    private static final /* synthetic */ String DX;
    private static final /* synthetic */ String DY;
    private static final /* synthetic */ String DZ;
    private static final /* synthetic */ String Ea;
    private static final /* synthetic */ String Eb;
    private static final /* synthetic */ String Ec;
    private static final /* synthetic */ String Ed;
    private static final /* synthetic */ String Ee;
    private static final /* synthetic */ String Ef;
    private static final /* synthetic */ String Eg;
    private static final /* synthetic */ String Eh;
    private static final /* synthetic */ String Ei;
    private static final /* synthetic */ String Ej;
    private static final /* synthetic */ String Ek;
    private static final /* synthetic */ String El;
    private static final /* synthetic */ String Em;
    private static final /* synthetic */ String En;
    private static final /* synthetic */ String Eo;
    private static final /* synthetic */ String Ep;
    private static final /* synthetic */ String Eq;
    private static final /* synthetic */ String Er;
    private static final /* synthetic */ String Es;
    private static final /* synthetic */ String Et;
    private static final /* synthetic */ String Eu;
    private static final /* synthetic */ String Ev;
    private static final /* synthetic */ String Ew;
    private static final /* synthetic */ String Ex;
    private static final /* synthetic */ String Ey;
    private static final /* synthetic */ String Ez;
    private static final /* synthetic */ String EA;
    private static final /* synthetic */ String EB;
    private static final /* synthetic */ String EC;
    private static final /* synthetic */ String ED;
    private static final /* synthetic */ String EE;
    private static final /* synthetic */ String EF;
    private static final /* synthetic */ String EG;
    private static final /* synthetic */ String EH;
    private static final /* synthetic */ String EI;
    private static final /* synthetic */ String EJ;
    private static final /* synthetic */ String EK;
    private static final /* synthetic */ String EL;
    private static final /* synthetic */ String EN;
    private static final /* synthetic */ String EO;
    private static final /* synthetic */ String EP;
    private static final /* synthetic */ String EQ;
    private static final /* synthetic */ String ER;
    private static final /* synthetic */ String ES;
    private static final /* synthetic */ String ET;
    private static final /* synthetic */ String EU;
    private static final /* synthetic */ String EV;
    private static final /* synthetic */ String EW;
    private static final /* synthetic */ String EX;
    private static final /* synthetic */ String EY;
    private static final /* synthetic */ String EZ;
    private static final /* synthetic */ String Fa;
    private static final /* synthetic */ String Fb;
    private static final /* synthetic */ String Fc;
    private static final /* synthetic */ String Fd;
    private static final /* synthetic */ String Fe;
    private static final /* synthetic */ String Ff;
    private static final /* synthetic */ String Fg;
    private static final /* synthetic */ String Fh;
    private static final /* synthetic */ String Fi;
    private static final /* synthetic */ String Fj;
    private static final /* synthetic */ String Fk;
    private static final /* synthetic */ String Fl;
    private static final /* synthetic */ String Fm;
    private static final /* synthetic */ String Fn;
    private static final /* synthetic */ String Fo;
    private static final /* synthetic */ String Fp;
    private static final /* synthetic */ String Fq;
    private static final /* synthetic */ String Fr;
    private static final /* synthetic */ String Fs;
    private static final /* synthetic */ String Ft;
    private static final /* synthetic */ String Fu;
    private static final /* synthetic */ String Fv;
    private static final /* synthetic */ String Fw;
    private static final /* synthetic */ String Fx;
    private static final /* synthetic */ String Fy;
    private static final /* synthetic */ String Fz;
    private static final /* synthetic */ String FA;
    private static final /* synthetic */ String FB;
    private static final /* synthetic */ String FC;
    private static final /* synthetic */ String FD;
    private static final /* synthetic */ String FE;
    private static final /* synthetic */ String FF;
    private static final /* synthetic */ String FG;
    private static final /* synthetic */ String FH;
    private static final /* synthetic */ String FI;
    private static final /* synthetic */ String FJ;
    private static final /* synthetic */ String FK;
    private static final /* synthetic */ String FL;
    private static final /* synthetic */ String FM;
    private static final /* synthetic */ String FN;
    private static final /* synthetic */ String FO;
    private static final /* synthetic */ String FP;
    private static final /* synthetic */ String FQ;
    private static final /* synthetic */ String FR;
    private static final /* synthetic */ String FS;
    private static final /* synthetic */ String FT;
    private static final /* synthetic */ String FU;
    private static final /* synthetic */ String FV;
    private static final /* synthetic */ String FW;
    private static final /* synthetic */ String FX;
    private static final /* synthetic */ String FY;
    private static final /* synthetic */ String FZ;
    private static final /* synthetic */ String Ga;
    private static final /* synthetic */ String Gb;
    private static final /* synthetic */ String Gc;
    private static final /* synthetic */ String Gd;
    private static final /* synthetic */ String Ge;
    private static final /* synthetic */ String Gf;
    private static final /* synthetic */ String Gg;
    private static final /* synthetic */ String Gh;
    private static final /* synthetic */ String Gi;
    private static final /* synthetic */ String Gj;
    private static final /* synthetic */ String Gk;
    private static final /* synthetic */ String Gl;
    private static final /* synthetic */ String Gm;
    private static final /* synthetic */ String Gn;
    private static final /* synthetic */ String Go;
    private static final /* synthetic */ String Gp;
    private static final /* synthetic */ String Gq;
    private static final /* synthetic */ String Gr;
    private static final /* synthetic */ String Gs;
    private static final /* synthetic */ String Gt;
    private static final /* synthetic */ String Gu;
    private static final /* synthetic */ String Gv;
    private static final /* synthetic */ String Gw;
    private static final /* synthetic */ String Gx;
    private static final /* synthetic */ String Gy;
    private static final /* synthetic */ String Gz;
    private static final /* synthetic */ String GA;
    private static final /* synthetic */ String GB;
    private static final /* synthetic */ String GC;
    private static final /* synthetic */ String GD;
    private static final /* synthetic */ String GE;
    private static final /* synthetic */ String GF;
    private static final /* synthetic */ String GG;
    private static final /* synthetic */ String GH;
    private static final /* synthetic */ String GI;
    private static final /* synthetic */ String GJ;
    private static final /* synthetic */ String GK;
    private static final /* synthetic */ String GL;
    private static final /* synthetic */ String GM;
    private static final /* synthetic */ String GN;
    private static final /* synthetic */ String GO;
    private static final /* synthetic */ String GP;
    private static final /* synthetic */ String GQ;
    private static final /* synthetic */ String GR;
    private static final /* synthetic */ String GS;
    private static final /* synthetic */ String GT;
    private static final /* synthetic */ String GU;
    private static final /* synthetic */ String GV;
    private static final /* synthetic */ String GW;
    private static final /* synthetic */ String GX;
    private static final /* synthetic */ String GY;
    private static final /* synthetic */ String GZ;
    private static final /* synthetic */ String Ha;
    private static final /* synthetic */ String Hb;
    private static final /* synthetic */ String Hc;
    private static final /* synthetic */ String Hd;
    private static final /* synthetic */ String He;
    private static final /* synthetic */ String Hf;
    private static final /* synthetic */ String Hg;
    private static final /* synthetic */ String Hh;
    private static final /* synthetic */ String Hi;
    private static final /* synthetic */ String Hj;
    private static final /* synthetic */ String Hk;
    private static final /* synthetic */ String Hl;
    private static final /* synthetic */ String Hm;
    private static final /* synthetic */ String Hn;
    private static final /* synthetic */ String Ho;
    private static final /* synthetic */ String Hp;
    private static final /* synthetic */ String Hq;
    private static final /* synthetic */ String Hr;
    private static final /* synthetic */ String Hs;
    private static final /* synthetic */ String Ht;
    private static final /* synthetic */ String Hu;
    private static final /* synthetic */ String Hv;
    private static final /* synthetic */ String Hw;
    private static final /* synthetic */ String Hx;
    private static final /* synthetic */ String Hy;
    private static final /* synthetic */ String Hz;
    private static final /* synthetic */ String HA;
    private static final /* synthetic */ String HB;
    private static final /* synthetic */ String HC;
    private static final /* synthetic */ String HD;
    private static final /* synthetic */ String HE;
    private static final /* synthetic */ String HF;
    private static final /* synthetic */ String HG;
    private static final /* synthetic */ String HH;
    private static final /* synthetic */ String HI;
    private static final /* synthetic */ String HJ;
    private static final /* synthetic */ String HK;
    private static final /* synthetic */ String HL;
    private static final /* synthetic */ String HM;
    private static final /* synthetic */ String HN;
    private static final /* synthetic */ String HO;
    private static final /* synthetic */ String HP;
    private static final /* synthetic */ String HQ;
    private static final /* synthetic */ String HR;
    private static final /* synthetic */ String HS;
    private static final /* synthetic */ String HT;
    private static final /* synthetic */ String HU;
    private static final /* synthetic */ String HV;
    private static final /* synthetic */ String HW;
    private static final /* synthetic */ String HX;
    private static final /* synthetic */ String HY;
    private static final /* synthetic */ String HZ;
    private static final /* synthetic */ String Ia;
    private static final /* synthetic */ String Ib;
    private static final /* synthetic */ String Ic;
    private static final /* synthetic */ String Id;
    private static final /* synthetic */ String Ie;
    private static final /* synthetic */ String If;
    private static final /* synthetic */ String Ig;
    private static final /* synthetic */ String Ih;
    private static final /* synthetic */ String Ii;
    private static final /* synthetic */ String Ij;
    private static final /* synthetic */ String Ik;
    private static final /* synthetic */ String Il;
    private static final /* synthetic */ String Im;
    private static final /* synthetic */ String In;
    private static final /* synthetic */ String Io;
    private static final /* synthetic */ String Ip;
    private static final /* synthetic */ String Iq;
    private static final /* synthetic */ String Ir;
    private static final /* synthetic */ String Is;
    private static final /* synthetic */ String It;
    private static final /* synthetic */ String Iu;
    private static final /* synthetic */ String Iv;
    private static final /* synthetic */ String Iw;
    private static final /* synthetic */ String Ix;
    private static final /* synthetic */ String Iy;
    private static final /* synthetic */ String Iz;
    private static final /* synthetic */ String IA;
    private static final /* synthetic */ String IB;
    private static final /* synthetic */ String IC;
    private static final /* synthetic */ String IE;
    private static final /* synthetic */ String IF;
    private static final /* synthetic */ String IG;
    private static final /* synthetic */ String IH;
    private static final /* synthetic */ String II;
    private static final /* synthetic */ String IJ;
    private static final /* synthetic */ String IK;
    private static final /* synthetic */ String IL;
    private static final /* synthetic */ String IM;
    private static final /* synthetic */ String IN;
    private static final /* synthetic */ String IO;
    private static final /* synthetic */ String IP;
    private static final /* synthetic */ String IQ;
    private static final /* synthetic */ String IR;
    private static final /* synthetic */ String IS;
    private static final /* synthetic */ String IT;
    private static final /* synthetic */ String IU;
    private static final /* synthetic */ String IV;
    private static final /* synthetic */ String IW;
    private static final /* synthetic */ String IX;
    private static final /* synthetic */ String IY;
    private static final /* synthetic */ String IZ;
    private static final /* synthetic */ String Ja;
    private static final /* synthetic */ String Jb;
    private static final /* synthetic */ String Jc;
    private static final /* synthetic */ String Jd;
    private static final /* synthetic */ String Je;
    private static final /* synthetic */ String Jf;
    private static final /* synthetic */ String Jg;
    private static final /* synthetic */ String Jh;
    private static final /* synthetic */ String Ji;
    private static final /* synthetic */ String Jj;
    private static final /* synthetic */ String Jk;
    private static final /* synthetic */ String Jl;
    private static final /* synthetic */ String Jm;
    private static final /* synthetic */ String Jn;
    private static final /* synthetic */ String Jo;
    private static final /* synthetic */ String Jp;
    private static final /* synthetic */ String Jq;
    private static final /* synthetic */ String Jr;
    private static final /* synthetic */ String Js;
    private static final /* synthetic */ String Jt;
    private static final /* synthetic */ String Ju;
    private static final /* synthetic */ String Jv;
    private static final /* synthetic */ String Jw;
    private static final /* synthetic */ String Jx;
    private static final /* synthetic */ String Jy;
    private static final /* synthetic */ String Jz;
    private static final /* synthetic */ String JA;
    private static final /* synthetic */ String JB;
    private static final /* synthetic */ String JC;
    private static final /* synthetic */ String JD;
    private static final /* synthetic */ String JE;
    private static final /* synthetic */ String JF;
    private static final /* synthetic */ String JG;
    private static final /* synthetic */ String JH;
    private static final /* synthetic */ String JI;
    private static final /* synthetic */ String JJ;
    private static final /* synthetic */ String JK;
    private static final /* synthetic */ String JL;
    private static final /* synthetic */ String JM;
    private static final /* synthetic */ String JN;
    private static final /* synthetic */ String JO;
    private static final /* synthetic */ String JP;
    private static final /* synthetic */ String JQ;
    private static final /* synthetic */ String JR;
    private static final /* synthetic */ String JS;
    private static final /* synthetic */ String JT;
    private static final /* synthetic */ String JU;
    private static final /* synthetic */ String JV;
    private static final /* synthetic */ String JW;
    private static final /* synthetic */ String JX;
    private static final /* synthetic */ String JY;
    private static final /* synthetic */ String JZ;
    private static final /* synthetic */ String Ka;
    private static final /* synthetic */ String Kb;
    private static final /* synthetic */ String Kc;
    private static final /* synthetic */ String Kd;
    private static final /* synthetic */ String Ke;
    private static final /* synthetic */ String Kf;
    private static final /* synthetic */ String Kg;
    private static final /* synthetic */ String Kh;
    private static final /* synthetic */ String Ki;
    private static final /* synthetic */ String Kj;
    private static final /* synthetic */ String Kk;
    private static final /* synthetic */ String Kl;
    private static final /* synthetic */ String Km;
    private static final /* synthetic */ String Kn;
    private static final /* synthetic */ String Ko;
    private static final /* synthetic */ String Kp;
    private static final /* synthetic */ String Kq;
    private static final /* synthetic */ String Kr;
    private static final /* synthetic */ String Ks;
    private static final /* synthetic */ String Kt;
    private static final /* synthetic */ String Ku;
    private static final /* synthetic */ String Kv;
    private static final /* synthetic */ String Kw;
    private static final /* synthetic */ String Kx;
    private static final /* synthetic */ String Ky;
    private static final /* synthetic */ String Kz;
    private static final /* synthetic */ String KA;
    private static final /* synthetic */ String KB;
    private static final /* synthetic */ String KC;
    private static final /* synthetic */ String KD;
    private static final /* synthetic */ String KE;
    private static final /* synthetic */ String KF;
    private static final /* synthetic */ String KG;
    private static final /* synthetic */ String KH;
    private static final /* synthetic */ String KI;
    private static final /* synthetic */ String KJ;
    private static final /* synthetic */ String KK;
    private static final /* synthetic */ String KL;
    private static final /* synthetic */ String KM;
    private static final /* synthetic */ String KN;
    private static final /* synthetic */ String KO;
    private static final /* synthetic */ String KP;
    private static final /* synthetic */ String KQ;
    private static final /* synthetic */ String KR;
    private static final /* synthetic */ String KS;
    private static final /* synthetic */ String KT;
    private static final /* synthetic */ String KU;
    private static final /* synthetic */ String KV;
    private static final /* synthetic */ String KW;
    private static final /* synthetic */ String KX;
    private static final /* synthetic */ String KY;
    private static final /* synthetic */ String KZ;
    private static final /* synthetic */ String La;
    private static final /* synthetic */ String Lb;
    private static final /* synthetic */ String Lc;
    private static final /* synthetic */ String Ld;
    private static final /* synthetic */ String Le;
    private static final /* synthetic */ String Lf;
    private static final /* synthetic */ String Lg;
    private static final /* synthetic */ String Lh;
    private static final /* synthetic */ String Li;
    private static final /* synthetic */ String Lj;
    private static final /* synthetic */ String Lk;
    private static final /* synthetic */ String Ll;
    private static final /* synthetic */ String Lm;
    private static final /* synthetic */ String Ln;
    private static final /* synthetic */ String Lo;
    private static final /* synthetic */ String Lp;
    private static final /* synthetic */ String Lq;
    private static final /* synthetic */ String Lr;
    private static final /* synthetic */ String Ls;
    private static final /* synthetic */ String Lt;
    private static final /* synthetic */ String Lu;
    private static final /* synthetic */ String Lv;
    private static final /* synthetic */ String Lw;
    private static final /* synthetic */ String Lx;
    private static final /* synthetic */ String Ly;
    private static final /* synthetic */ String Lz;
    private static final /* synthetic */ String LA;
    private static final /* synthetic */ String LB;
    private static final /* synthetic */ String LC;
    private static final /* synthetic */ String LD;
    private static final /* synthetic */ String LE;
    private static final /* synthetic */ String LF;
    private static final /* synthetic */ String LG;
    private static final /* synthetic */ String LH;
    private static final /* synthetic */ String LI;
    private static final /* synthetic */ String LJ;
    private static final /* synthetic */ String LK;
    private static final /* synthetic */ String LL;
    private static final /* synthetic */ String LM;
    private static final /* synthetic */ String LN;
    private static final /* synthetic */ String LO;

    ey(fw fw2, fI fI2, eD eD2, fx fx2, ev ev2, fd fd2, eY eY2, eK eK2, fA fA2, fl fl2, eH eH2, fH fH2, fn fn2, fu fu2) {
        this.uL = fw2;
        this.uJ = fI2;
        this.uA = eD2;
        this.uK = fx2;
        this.uC = ev2;
        this.uM = fd2;
        this.uD = eY2;
        this.uF = eK2;
        this.uN = fA2;
        this.uG = fl2;
        this.uB = eH2;
        this.uO = fH2;
        this.uH = fn2;
        this.uI = fu2;
    }

    void a(eR eR2) {
        this.uE = eR2;
    }

    List<String> a(CommandSender commandSender) {
        if (!this.c(commandSender)) {
            return Collections.emptyList();
        }
        return Arrays.asList(uT, uU, uV, uW, uX, uY, uZ);
    }

    List<String> a(CommandSender commandSender, String[] stringArray) {
        if (!this.c(commandSender) || stringArray.length < 2 || !stringArray[0].equalsIgnoreCase(uX)) {
            return Collections.emptyList();
        }
        if (stringArray.length == 2) {
            return Arrays.asList(va, vb, vc, vd, ve, vf);
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase(ve)) {
            return Arrays.asList(vg, vh);
        }
        return Collections.emptyList();
    }

    Boolean b(CommandSender commandSender, String[] stringArray) {
        if (!commandSender.hasPermission(vi) && !commandSender.hasPermission(vi)) {
            this.a(commandSender, vj);
            return Boolean.TRUE;
        }
        if (stringArray.length == 0 || stringArray[0].equalsIgnoreCase(uU) || stringArray[0].equalsIgnoreCase(uT)) {
            this.uI.g(commandSender, vk + this.uL.getDescription().getVersion());
            this.uI.g(commandSender, vl);
            this.uI.g(commandSender, vm);
            this.uI.g(commandSender, vn);
            return Boolean.TRUE;
        }
        if (stringArray[0].equalsIgnoreCase(uZ)) {
            if (!this.uS.compareAndSet(false, true)) {
                this.a(commandSender, vo);
                return Boolean.TRUE;
            }
            this.uI.g(commandSender, this.prefix() + vp);
            this.uL.a(true, () -> {
                this.uS.set(false);
                this.uI.g(commandSender, this.prefix() + LM);
            });
            return Boolean.TRUE;
        }
        if (stringArray[0].equalsIgnoreCase(uV)) {
            eU eU2 = this.uE.gs();
            this.uI.g(commandSender, this.p(vq));
            for (eS eS2 : eU2.gy()) {
                String string = eS2.gw() == eT.PASS ? vr : (eS2.gw() == eT.FAIL ? vs : (eS2.gw() == eT.WARN ? vt : vu));
                this.uI.g(commandSender, vv + string + eS2.name() + vw + this.i(eS2.gv()));
            }
            this.uI.g(commandSender, vx + eU2.gx() + vy + eU2.gz());
            return Boolean.TRUE;
        }
        if (stringArray[0].equalsIgnoreCase(uW)) {
            this.uI.g(commandSender, this.p(vz));
            List<eI> list = this.uB.w0(10);
            if (list.isEmpty()) {
                this.uI.g(commandSender, vA);
                return Boolean.TRUE;
            }
            int n2 = 1;
            for (eI eI2 : list) {
                NPC nPC = null;
                try {
                    nPC = this.uJ.h(UUID.fromString(eI2.gd()));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    // empty catch block
                }
                String string = nPC == null ? eI2.gd() : fI.s(nPC);
                this.uI.g(commandSender, vB + n2++ + vC + this.i(string) + vD + eI2.gh() + vE);
            }
            return Boolean.TRUE;
        }
        if (stringArray[0].equalsIgnoreCase(uX)) {
            if (stringArray.length < 2) {
                this.uI.g(commandSender, this.p(vF));
                this.uI.g(commandSender, vG);
                this.uI.g(commandSender, vH);
                this.uI.g(commandSender, vI);
                return Boolean.TRUE;
            }
            if (stringArray[1].equalsIgnoreCase(vf)) {
                this.uH.i(commandSender);
            } else if (stringArray[1].equalsIgnoreCase(ve)) {
                if (stringArray.length < 3) {
                    this.a(commandSender, vJ);
                } else {
                    this.uH.f(commandSender, stringArray[2]);
                }
            } else if (stringArray[1].equalsIgnoreCase(vd)) {
                if (commandSender instanceof Player && this.uH.j((Player)commandSender) != null) {
                    fr fr2 = this.uH.j((Player)commandSender);
                    this.uI.g(commandSender, this.p(vK));
                    this.uI.g(commandSender, vL + fr2.hq().name().toLowerCase(Locale.ROOT));
                    this.uI.g(commandSender, vM + fr2.count() + vN + fr2.ho() + vO + fr2.gz());
                    this.uI.g(commandSender, vP + fr2.hr().name().toLowerCase(Locale.ROOT));
                } else {
                    this.a(commandSender, vQ);
                }
            } else {
                this.uH.b(commandSender, stringArray[1], stringArray.length > 2 ? this.b(stringArray, 2) : "");
            }
            return Boolean.TRUE;
        }
        if (stringArray[0].equalsIgnoreCase(uY)) {
            if (!this.uQ.compareAndSet(false, true)) {
                this.a(commandSender, vR);
                return Boolean.TRUE;
            }
            this.uI.g(commandSender, this.prefix() + vS);
            this.uL.a(true, () -> this.b(commandSender));
            return Boolean.TRUE;
        }
        this.a(commandSender, vT);
        return Boolean.TRUE;
    }

    private void b(CommandSender commandSender) {
        Object object2;
        ArrayList<NPC> arrayList = new ArrayList<NPC>();
        for (Object object2 : NexusCoreAPI.il()) {
            arrayList.add((NPC)object2);
        }
        AtomicInteger atomicInteger = new AtomicInteger(arrayList.size());
        object2 = () -> NexusCoreAPI.in().i(() -> {
            try {
                this.uL.hs();
                this.uL.hx();
                this.uI.g(commandSender, this.prefix() + LJ);
            }
            catch (Exception exception) {
                this.uL.getLogger().log(Level.SEVERE, LK, exception);
                this.a(commandSender, LL);
            }
            finally {
                this.uQ.set(false);
            }
        });
        if (arrayList.isEmpty()) {
            object2.run();
            return;
        }
        for (NPC nPC : arrayList) {
            this.b(nPC, () -> ey.a(nPC, atomicInteger, (Runnable)object2));
        }
    }

    /*
     * Exception decompiling
     */
    void a(CommandSender var1_1, ew var2_2, String[] var3_3) {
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

    void a(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (ew2.name().equals(vY)) {
            this.a(nPC, () -> {
                if (this.a(commandSender, nPC, ew2, true)) {
                    this.uM.b(commandSender, nPC);
                }
            });
            return;
        }
        this.a(nPC, () -> {
            if (this.a(ew2, stringArray)) {
                this.uG.a(nPC, commandSender, LI + ew2.name());
            }
            this.b(commandSender, ew2, nPC, stringArray);
        });
    }

    /*
     * Exception decompiling
     */
    private void b(CommandSender var1_1, ew var2_2, NPC var3_3, String[] var4_4) {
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

    boolean a(CommandSender commandSender, ew ew2) {
        return this.c(commandSender) || commandSender.hasPermission(wS) || commandSender.hasPermission(ew2.fO()) || commandSender.hasPermission(ew2.fN());
    }

    boolean a(ew ew2) {
        return ew2.name().equals(vU) || ew2.name().equals(uT) || ew2.name().equals(vV) || ew2.name().equals(vW) || ew2.name().equals(vX);
    }

    private boolean a(ew ew2, String[] stringArray) {
        String string;
        String string2 = ew2.name();
        if (string2.equals(uW) || string2.equals(vY) || string2.equals(wh) || string2.equals(wp) || string2.equals(ws) || string2.equals(wI) || string2.equals(wJ)) {
            return false;
        }
        return stringArray.length <= 2 || !(string = this.normalize(stringArray[2])).equals(vV) && !string.equals(wT) && !string.equals(wU) && !string.equals(wV);
    }

    boolean h(String string) {
        return this.s(string) != null;
    }

    List<String> b(CommandSender commandSender, ew ew2, String[] stringArray) {
        Object object;
        Object object2;
        String string = ew2.name();
        int n2 = stringArray.length - 1;
        if (string.equals(uT) && n2 == 1) {
            ArrayList<String> arrayList = new ArrayList<String>(this.uC.fK());
            arrayList.addAll(Arrays.asList(wW, wX, wY, wZ, xa, xb, xc));
            return arrayList;
        }
        if (string.equals(we) && n2 == 2) {
            return Arrays.asList(we, xd, xe);
        }
        if (string.equals(wr) && n2 == 2) {
            return Arrays.asList(xf, xg, xh);
        }
        if (string.equals(wf) && n2 == 2) {
            ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(xi, xj, xk));
            for (Player player : Bukkit.getOnlinePlayers()) {
                arrayList.add(player.getName());
            }
            return arrayList;
        }
        if (string.equals(wC)) {
            if (n2 == 2) {
                return Arrays.asList(xl, xm, xn, xo);
            }
            if (n2 == 3) {
                return Arrays.asList(xl, xp, xq, xm);
            }
        }
        if (string.equals(wx)) {
            if (n2 >= 2 && n2 <= 4) {
                return Arrays.asList(xr, xs, xt, xl);
            }
            if (n2 == 5) {
                return this.fV();
            }
            if (n2 == 6 && commandSender instanceof Player) {
                return Collections.singletonList(xu);
            }
        }
        if (string.equals(vZ)) {
            return this.c(stringArray, n2);
        }
        if (string.equals(wb)) {
            if (n2 == 2) {
                return Arrays.asList(vV, uZ, xv);
            }
            if (n2 == 3 && stringArray.length > 2) {
                if (stringArray[2].equalsIgnoreCase(uZ)) {
                    return Arrays.asList(xw, xx, xy);
                }
                if (stringArray[2].equalsIgnoreCase(xv)) {
                    ArrayList<String> arrayList = new ArrayList<String>();
                    for (Template template : this.uL.io().nD()) {
                        arrayList.add(template.nC().getKey());
                    }
                    return arrayList;
                }
            }
        }
        if (string.equals(wg)) {
            if (n2 == 2) {
                return Arrays.asList(vV, xz, xA, wB, xB, xC);
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xC)) {
                return Arrays.asList(xD, xE, xF, xG);
            }
            if (n2 == 3 && stringArray.length > 2 && (stringArray[2].equalsIgnoreCase(xA) || stringArray[2].equalsIgnoreCase(wB))) {
                return Arrays.asList(wW, wX, wY);
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xz)) {
                return Arrays.asList(xH, xI, xJ);
            }
            if (n2 == 4 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xA)) {
                return Arrays.asList(xH, xI, xJ);
            }
        }
        if (string.equals(wm)) {
            if (n2 == 2) {
                return Arrays.asList(wV, vV, xz, xK, wB, xL, wU, xB);
            }
            if (n2 == 3 && stringArray.length > 2) {
                object2 = this.normalize(stringArray[2]);
                if (((String)object2).equals(wV) || ((String)object2).equals(vV) || ((String)object2).equals(xz) || ((String)object2).equals(wU) || ((String)object2).equals(xB)) {
                    return Arrays.asList(xM, xN, xO);
                }
                if (((String)object2).equals(xK) || ((String)object2).equals(wB) || ((String)object2).equals(xL)) {
                    return Arrays.asList(xM, xN, xO);
                }
            }
            if (n2 == 4 && stringArray.length > 3 && stringArray[2].equalsIgnoreCase(xz)) {
                object2 = new ArrayList<String>();
                for (eO eO2 : eO.values()) {
                    object2.add(eO2.name().toLowerCase(Locale.ROOT));
                }
                return object2;
            }
            if ((n2 == 4 || n2 == 5) && stringArray.length > 3 && (stringArray[2].equalsIgnoreCase(xK) || stringArray[2].equalsIgnoreCase(wB) || stringArray[2].equalsIgnoreCase(xL))) {
                object2 = eG.parse(stringArray[3]);
                object = this.uJ.bi(stringArray[1]).hN();
                if (object2 != null && object != null) {
                    ArrayList<String> arrayList = new ArrayList<String>();
                    for (eN eN2 : this.uF.d((NPC)object, (eG)((Object)object2)).gk()) {
                        arrayList.add(eN2.id());
                    }
                    return arrayList;
                }
            }
            if (n2 == 6 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xK)) {
                return Arrays.asList(xP, xQ);
            }
        }
        if (string.equals(wp)) {
            if (n2 == 2) {
                return Arrays.asList(vV, xR, xS, xT, xU, xV);
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xV) && ((fJ)(object2 = this.uJ.bi(stringArray[1]))).hN() != null) {
                object = new ArrayList();
                for (fm fm2 : this.uG.h(((fJ)object2).hN())) {
                    object.add((String)Long.toString(fm2.hl()));
                }
                return object;
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xR)) {
                return Arrays.asList(xW, xX, xY);
            }
        }
        if (string.equals(wI)) {
            if (n2 == 2) {
                return Arrays.asList(xZ, xA, xz, xB);
            }
            if (n2 == 3) {
                object2 = new ArrayList();
                for (Player player : Bukkit.getOnlinePlayers()) {
                    object2.add(player.getName());
                }
                return object2;
            }
            if (n2 == 4) {
                return Arrays.asList(ya, yb, yc, yd, ye);
            }
            if (n2 == 5 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xz)) {
                return Arrays.asList(wW, yf, xa, yg);
            }
        }
        if (string.equals(wj)) {
            if (n2 == 2) {
                return Arrays.asList(wT, yh, yi, yj, yk);
            }
            if (n2 == 3 && stringArray.length > 2) {
                if (stringArray[2].equalsIgnoreCase(yh)) {
                    object2 = new ArrayList<String>(Collections.singletonList(yl));
                    for (Player player : Bukkit.getOnlinePlayers()) {
                        object2.add(player.getName());
                    }
                    return object2;
                }
                if (stringArray[2].equalsIgnoreCase(yj)) {
                    return Arrays.asList(ym, yn, wX, wY, xa);
                }
                if (stringArray[2].equalsIgnoreCase(yk)) {
                    return uz;
                }
            }
        }
        if (string.equals(wk)) {
            if (n2 == 2) {
                return Arrays.asList(wT, yo, yp, yq, yr, ys, yt);
            }
            if (n2 == 3 && stringArray.length > 2) {
                if (stringArray[2].equalsIgnoreCase(yq) || stringArray[2].equalsIgnoreCase(yr)) {
                    return Arrays.asList(ym, wW, wX, wZ, yu);
                }
                if (stringArray[2].equalsIgnoreCase(ys)) {
                    return Arrays.asList(ym, yv, yw, yx, yy);
                }
                if (stringArray[2].equalsIgnoreCase(yt)) {
                    return Arrays.asList(ym, xl, yw, yx);
                }
            }
        }
        if (string.equals(wq)) {
            if (n2 == 2) {
                return Arrays.asList(wT, yo, yp, yz, wD, yq, yr, yA);
            }
            if (n2 == 3 && stringArray.length > 2) {
                if (stringArray[2].equalsIgnoreCase(wD)) {
                    return Arrays.asList(ym, yy, wW, yn, wX);
                }
                if (stringArray[2].equalsIgnoreCase(yq) || stringArray[2].equalsIgnoreCase(yr)) {
                    return Arrays.asList(ym, yy, wW, wX, wZ);
                }
                if (stringArray[2].equalsIgnoreCase(yA)) {
                    return Arrays.asList(yz, xl);
                }
            }
            if ((n2 == 4 || n2 == 5) && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(yA)) {
                return Arrays.asList(xl, yx, yB, wW);
            }
        }
        if (string.equals(wn)) {
            if (n2 == 2) {
                return Arrays.asList(vV, xz, yC, xA, wB, xB, yD, yE);
            }
            if (n2 == 3 && stringArray.length > 2) {
                object2 = this.normalize(stringArray[2]);
                if (((String)object2).equals(wB) || ((String)object2).equals(xA) || ((String)object2).equals(yC)) {
                    return Arrays.asList(wW, wX, wY);
                }
                if (((String)object2).equals(yD)) {
                    return Arrays.asList(ym, yx, yF, yy);
                }
                if (((String)object2).equals(yE)) {
                    return Arrays.asList(ym, yG, yH, yI);
                }
                if (((String)object2).equals(xz)) {
                    return Arrays.asList(xI, yJ, yK);
                }
            }
            if (n2 == 4 && stringArray.length > 2 && (stringArray[2].equalsIgnoreCase(xA) || stringArray[2].equalsIgnoreCase(yC))) {
                return Arrays.asList(xI, yJ, yK);
            }
        }
        if (string.equals(wo)) {
            if (n2 == 2) {
                return Arrays.asList(wT, yL, xA, yj, yM, ve, yN, xB);
            }
            if (n2 == 3 && stringArray.length > 2) {
                if (stringArray[2].equalsIgnoreCase(yj)) {
                    return Arrays.asList(yO, wZ, yu, yG, yH);
                }
                if (stringArray[2].equalsIgnoreCase(yM)) {
                    return Arrays.asList(yP, xF, yQ, yR);
                }
                if (stringArray[2].equalsIgnoreCase(ve) || stringArray[2].equalsIgnoreCase(yN)) {
                    return Arrays.asList(wJ, yS);
                }
                if (stringArray[2].equalsIgnoreCase(xA)) {
                    return Arrays.asList(xr, xs, xt, xl);
                }
            }
            if (n2 >= 4 && n2 <= 5 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xA)) {
                return Arrays.asList(xr, xs, xt, xl);
            }
            if (n2 == 6 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xA)) {
                return this.fV();
            }
        }
        if (string.equals(wu)) {
            if (n2 == 2) {
                return Arrays.asList(wT, yT);
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(yT)) {
                return Arrays.asList(xD, xF, yQ, yR);
            }
        }
        if (string.equals(wv)) {
            if (n2 == 2) {
                return Arrays.asList(wT, yU, yV, yW, yX, yY, yZ, za, zb, zc, zd, ze, zf, zg, zh);
            }
            if (n2 == 3) {
                if (stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zh)) {
                    return Arrays.asList(ym, yG, yH, yI, zi);
                }
                return uz;
            }
        }
        if (string.equals(wz)) {
            if (n2 == 2) {
                return Arrays.asList(wT, xA, zj);
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xA)) {
                object2 = new ArrayList();
                for (Player player : Bukkit.getOnlinePlayers()) {
                    object2.add(player.getName());
                }
                return object2;
            }
        }
        if (string.equals(wH)) {
            if (n2 == 2) {
                return Arrays.asList(wT, zg, zk, zl, zm, yz);
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zg)) {
                return uz;
            }
            if (n2 == 3 && stringArray.length > 2 && (stringArray[2].equalsIgnoreCase(zk) || stringArray[2].equalsIgnoreCase(zl) || stringArray[2].equalsIgnoreCase(zm))) {
                return Arrays.asList(ym, zn, zo, zp, zq);
            }
        }
        if (string.equals(wy)) {
            if (n2 == 2) {
                return Arrays.asList(zr, zs, yi, zt, zu, wT);
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zt)) {
                return uz;
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zu)) {
                return Arrays.asList(ym, yy, wW, yn, wX);
            }
            if (n2 >= 3 && n2 <= 5 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zs)) {
                return Arrays.asList(xr, xs, xt, xl);
            }
            if (n2 == 6 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zs)) {
                return this.fV();
            }
        }
        if (string.equals(wA) && n2 == 2) {
            return this.a(stringArray);
        }
        if (string.equals(wF) && n2 == 2) {
            return Arrays.asList(wV, vY, wT);
        }
        if (string.equals(wR)) {
            if (n2 == 2) {
                return Arrays.asList(vV, xz, wB, xB, zv, zt);
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zv)) {
                return Arrays.asList(zw, wQ, zx);
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zt)) {
                return uz;
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xz)) {
                return Arrays.asList(zr, xr, xs, xl);
            }
            if (n2 >= 4 && n2 <= 5 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xz) && !stringArray[3].equalsIgnoreCase(zr)) {
                return Arrays.asList(xr, xs, xt, xl);
            }
            if (n2 == 6 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xz)) {
                return this.fV();
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(wB)) {
                return Arrays.asList(wW, wX, wY, wZ, xa);
            }
        }
        if (string.equals(wQ)) {
            if (n2 == 2) {
                return Arrays.asList(wT, yo, yp, zy, yM, yS, zt, wc);
            }
            if (n2 == 3 && stringArray.length > 2) {
                if (stringArray[2].equalsIgnoreCase(yS) || stringArray[2].equalsIgnoreCase(zt)) {
                    return uz;
                }
                if (stringArray[2].equalsIgnoreCase(yM)) {
                    return Arrays.asList(ym, xF, zz, yQ);
                }
                if (stringArray[2].equalsIgnoreCase(wc)) {
                    return Arrays.asList(vV, zA, xB);
                }
                if (stringArray[2].equalsIgnoreCase(yo) || stringArray[2].equalsIgnoreCase(zy)) {
                    return Arrays.asList(wZ, yu, yG, yH, yI);
                }
            }
            if (n2 == 4 && stringArray.length > 2 && (stringArray[2].equalsIgnoreCase(yo) || stringArray[2].equalsIgnoreCase(zy))) {
                return Arrays.asList(wX, wZ, yu, yG, yH);
            }
        }
        if (string.equals(wa)) {
            if (n2 == 2) {
                return Arrays.asList(vV, xA);
            }
            if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xA)) {
                return this.fT();
            }
            if (n2 == 4 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(xA)) {
                return Arrays.asList(ym, xl, yy, wW, wX, zB);
            }
        } else {
            if (string.equals(wh)) {
                return Collections.emptyList();
            }
            if (string.equals(wd) || string.equals(wE) || string.equals(wK)) {
                if (n2 == 2) {
                    return uz;
                }
            } else {
                if (string.equals(wl) && n2 == 2) {
                    object2 = new ArrayList<String>(Arrays.asList(xD, zC, xQ));
                    for (ChatColor chatColor : ChatColor.values()) {
                        if (!chatColor.isColor()) continue;
                        object2.add(chatColor.name().toLowerCase(Locale.ROOT));
                    }
                    return object2;
                }
                if (string.equals(wG) && n2 == 2) {
                    object2 = new ArrayList<String>(Arrays.asList(xi, zD, zE, zF));
                    for (Player player : Bukkit.getOnlinePlayers()) {
                        object2.add(player.getName());
                    }
                    return object2;
                }
                if (string.equals(wG) && n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zF)) {
                    return Arrays.asList(wT, zG, zH, zI, zJ, zK, zL);
                }
                if (string.equals(wG) && n2 == 4 && stringArray.length > 3 && stringArray[2].equalsIgnoreCase(zF) && !stringArray[3].equalsIgnoreCase(wT)) {
                    return uz;
                }
                if (string.equals(wM) && n2 == 2) {
                    object2 = new ArrayList();
                    for (EntityType entityType : EntityType.values()) {
                        object2.add(entityType.name().toLowerCase(Locale.ROOT));
                    }
                    return object2;
                }
                if (string.equals(wN) && n2 == 2) {
                    return Arrays.asList(zG, zM, zN, yh, zO);
                }
                if (string.equals(wN) && n2 == 3 && stringArray.length > 2 && (stringArray[2].equalsIgnoreCase(yh) || stringArray[2].equalsIgnoreCase(zO))) {
                    return Arrays.asList(xz, wB, vV);
                }
                if (string.equals(wN) && n2 == 4 && stringArray.length > 3 && stringArray[2].equalsIgnoreCase(yh)) {
                    object2 = new ArrayList();
                    for (Player player : Bukkit.getOnlinePlayers()) {
                        object2.add(player.getName());
                    }
                    return object2;
                }
                if (string.equals(wN) && n2 == 4 && stringArray.length > 3 && stringArray[2].equalsIgnoreCase(zO)) {
                    return Arrays.asList(zP, zQ, zR);
                }
                if (string.equals(wO) && n2 == 2) {
                    return Arrays.asList(ym, zS, zT, yG, yH, yI, zi);
                }
                if (string.equals(wP)) {
                    if (n2 == 2) {
                        return Arrays.asList(wT, zU, zV, xB);
                    }
                    if (n2 == 3 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zU)) {
                        return Arrays.asList(zW, xB);
                    }
                    if (n2 == 3 && stringArray.length > 2 && (stringArray[2].equalsIgnoreCase(zV) || stringArray[2].equalsIgnoreCase(xB))) {
                        return Arrays.asList(zX, zY, zZ, Aa, Ab, Ac, Ad, Ae, zU, zG);
                    }
                    if (n2 == 4 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zV)) {
                        return this.uO.hE();
                    }
                    if (n2 == 5 && stringArray.length > 2 && stringArray[2].equalsIgnoreCase(zV)) {
                        return Arrays.asList(Af, Ag);
                    }
                } else {
                    if (string.equals(wL) && n2 == 2) {
                        return Arrays.asList(ym, wZ, yu, yG, yH);
                    }
                    if (string.equals(wt) && n2 == 2) {
                        return Arrays.asList(xD, xF, yQ, yR, Ah);
                    }
                    if (string.equals(wD) && n2 == 2) {
                        return Arrays.asList(ym, yy, wW, wX);
                    }
                    if (string.equals(vU)) {
                        if (n2 == 1) {
                            return Arrays.asList(xe, xw, xx);
                        }
                        if (n2 == 2) {
                            return this.fU();
                        }
                        if (n2 == 3 && !(commandSender instanceof Player)) {
                            return this.fV();
                        }
                        if (n2 >= 4 && n2 <= 6 && !(commandSender instanceof Player)) {
                            return Arrays.asList(xl, xr, xs, xt);
                        }
                    } else if (string.equals(vV)) {
                        if (n2 == 1) {
                            object2 = new ArrayList<String>(Arrays.asList(wW, wX, wY));
                            object2.addAll(this.fU());
                            return object2;
                        }
                        if (n2 == 2 && stringArray.length > 1 && this.q(stringArray[1]) != null) {
                            return this.fU();
                        }
                        if (n2 == 2 || n2 == 3) {
                            return Arrays.asList(Ai, Aj, wr, Ak);
                        }
                    } else if (string.equals(vX)) {
                        if (n2 == 1) {
                            object2 = new ArrayList<String>(Arrays.asList(yu, yG, yH, yI));
                            object2.addAll(this.fU());
                            return object2;
                        }
                        if (n2 == 2 && stringArray.length > 1 && this.m(stringArray[1]) != null) {
                            return this.fU();
                        }
                        if (n2 == 2 || n2 == 3) {
                            return Arrays.asList(Al, Am, Ai, Aj);
                        }
                    }
                }
            }
        }
        return Collections.emptyList();
    }

    private boolean a(CommandSender commandSender, NPC nPC, ew ew2, boolean bl2) {
        if (!this.a(commandSender, ew2)) {
            this.a(commandSender, An);
            return false;
        }
        if (!bl2 || this.c(commandSender)) {
            return true;
        }
        Owner owner = nPC.n(Owner.class);
        if (owner != null && owner.isOwnedBy(commandSender)) {
            return true;
        }
        if (commandSender instanceof ConsoleCommandSender || commandSender.hasPermission(Ao)) {
            return true;
        }
        this.a(commandSender, Ap);
        return false;
    }

    private boolean c(CommandSender commandSender) {
        return commandSender.hasPermission(vi) || commandSender.hasPermission(vi);
    }

    private void a(CommandSender commandSender, NPC nPC) {
        eI eI2 = this.uB.c(nPC);
        this.uI.g(commandSender, this.p(fI.s(nPC) + Aq));
        this.uI.g(commandSender, Ar + eI2.gh() + As + eI2.gc() + At + eI2.ge() + Au);
        this.uI.g(commandSender, Av + eI2.ga());
        this.uI.g(commandSender, Aw + eI2.gf());
        this.uI.g(commandSender, Ax + eI2.gg() + Ay + new DecimalFormat(Az).format(eI2.gb()) + AA);
    }

    private void c(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        String string;
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        ShopTrait shopTrait = nPC.l(ShopTrait.class);
        ja ja2 = shopTrait.getDefaultShop();
        String string2 = string = stringArray.length > 2 ? this.normalize(stringArray[2]) : wV;
        if (string.equals(wT)) {
            int n2 = 0;
            for (je je2 : ja2.qL()) {
                n2 += je2.qW().size();
            }
            this.uI.g(commandSender, this.p(fI.s(nPC) + AB));
            this.a(commandSender, AC, ja2.getTitle().isEmpty() ? ym : ja2.getTitle());
            this.a(commandSender, AD, String.valueOf(ja2.qL().size()));
            this.a(commandSender, AE, String.valueOf(n2));
            this.a(commandSender, AF, ja2.qN().name().toLowerCase(Locale.ROOT));
            return;
        }
        if (!(commandSender instanceof Player)) {
            this.a(commandSender, AG);
            return;
        }
        Player player = (Player)commandSender;
        if (string.equals(wV)) {
            this.a(commandSender, () -> ja2.display(player));
            return;
        }
        if (string.equals(vY)) {
            if (!ja2.c(nPC, commandSender)) {
                this.a(commandSender, AH);
                return;
            }
            this.a(commandSender, () -> ja2.a(shopTrait, player));
            return;
        }
        this.b(commandSender, ew2);
    }

    private void d(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        String string;
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        String string2 = string = stringArray.length > 2 ? this.normalize(stringArray[2]) : wT;
        if (string.equals(wT)) {
            this.uI.g(commandSender, this.p(fI.s(nPC) + AI));
            String string3 = this.uO.o(nPC);
            this.uI.g(commandSender, AJ + (this.uO.bg(AK) ? AL : AM) + (string3.isEmpty() ? "" : AN + this.i(string3)));
            for (String string4 : this.uO.hE()) {
                this.uI.g(commandSender, vB + string4 + AO + (this.uO.bg(string4) ? AL : AP));
            }
            for (Equipment$EquipmentSlot equipment$EquipmentSlot : Equipment$EquipmentSlot.values()) {
                String string5 = this.uO.b(nPC, equipment$EquipmentSlot);
                if (string5.isEmpty()) continue;
                this.uI.g(commandSender, vB + this.a(equipment$EquipmentSlot) + AQ + this.i(string5));
            }
            return;
        }
        if (string.equals(zU)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            if (stringArray[3].equalsIgnoreCase(xB)) {
                this.uO.n(nPC);
                this.a(commandSender, nPC, AR);
            } else if (this.uO.f(nPC, stringArray[3])) {
                this.a(commandSender, nPC, AS + this.i(stringArray[3]) + AT);
            } else {
                this.a(commandSender, AU + this.i(stringArray[3]) + AV);
            }
            return;
        }
        if (string.equals(zV)) {
            if (stringArray.length < 6) {
                this.b(commandSender, ew2);
                return;
            }
            Equipment$EquipmentSlot equipment$EquipmentSlot = this.t(stringArray[3]);
            if (equipment$EquipmentSlot == null) {
                this.a(commandSender, AW);
                return;
            }
            if (this.uO.a(nPC, equipment$EquipmentSlot, stringArray[4], this.b(stringArray, 5))) {
                this.a(commandSender, nPC, this.a(equipment$EquipmentSlot) + AX + this.i(stringArray[4]) + AY + this.i(this.b(stringArray, 5)) + AT);
            } else {
                this.a(commandSender, AZ);
            }
            return;
        }
        if (string.equals(xB)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            if (stringArray[3].equalsIgnoreCase(zG)) {
                this.uO.n(nPC);
                for (Equipment$EquipmentSlot equipment$EquipmentSlot : Equipment$EquipmentSlot.values()) {
                    this.uO.a(nPC, equipment$EquipmentSlot);
                }
                this.a(commandSender, nPC, Ba);
                return;
            }
            if (stringArray[3].equalsIgnoreCase(zU)) {
                this.uO.n(nPC);
                this.a(commandSender, nPC, AR);
                return;
            }
            Equipment$EquipmentSlot equipment$EquipmentSlot = this.t(stringArray[3]);
            if (equipment$EquipmentSlot == null) {
                this.a(commandSender, Bb);
                return;
            }
            this.uO.a(nPC, equipment$EquipmentSlot);
            this.a(commandSender, nPC, this.a(equipment$EquipmentSlot) + Bc);
            return;
        }
        this.b(commandSender, ew2);
    }

    private void e(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        eG eG2;
        if (stringArray.length < 3 || stringArray[2].equalsIgnoreCase(wV)) {
            eG eG3;
            eG eG4 = eG3 = stringArray.length > 3 ? eG.parse(stringArray[3]) : eG.RIGHT_CLICK;
            if (eG3 == null) {
                this.a(commandSender, Bd);
                return;
            }
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            this.uM.a(commandSender, nPC, eG3);
            return;
        }
        String string = this.normalize(stringArray[2]);
        eG eG5 = eG2 = stringArray.length > 3 ? eG.parse(stringArray[3]) : null;
        if (eG2 == null) {
            this.a(commandSender, Be);
            return;
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        if (string.equals(vV)) {
            eM eM2 = this.uF.d(nPC, eG2);
            this.uI.g(commandSender, this.p(fI.s(nPC) + Bf + eG2.name().toLowerCase(Locale.ROOT) + Bg));
            if (eM2.gk().isEmpty()) {
                this.uI.g(commandSender, Bh);
                return;
            }
            for (eN eN2 : eM2.gk()) {
                this.uI.g(commandSender, Bi + eN2.id() + Bj + eN2.gp().name().toLowerCase(Locale.ROOT) + (eN2.value().isEmpty() ? "" : Bk + this.i(eN2.value())) + Bl + (eN2.I().isEmpty() ? Bm : eN2.I()) + (eN2.gm().isEmpty() ? "" : Bn + eN2.gm()));
            }
            return;
        }
        if (string.equals(wU)) {
            eQ eQ2 = this.uF.a(this.uF.d(nPC, eG2));
            if (eQ2.gq().isEmpty() && eQ2.gr().isEmpty()) {
                this.a(commandSender, nPC, Bo);
                return;
            }
            for (String string2 : eQ2.gq()) {
                this.uI.g(commandSender, Bp + this.i(string2));
            }
            for (String string2 : eQ2.gr()) {
                this.uI.g(commandSender, Bq + this.i(string2));
            }
            return;
        }
        if (string.equals(xB)) {
            this.uF.a(nPC, eG2);
            this.a(commandSender, nPC, Br + eG2.name().toLowerCase(Locale.ROOT) + Bs);
            return;
        }
        if (string.equals(xz)) {
            eO eO2;
            if (stringArray.length < 5) {
                this.b(commandSender, ew2);
                return;
            }
            try {
                eO2 = eO.valueOf(this.normalize(stringArray[4]).toUpperCase(Locale.ROOT));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.a(commandSender, Bt + this.i(stringArray[4]) + Bu);
                return;
            }
            String string3 = this.b(stringArray, 5);
            if (string3.isEmpty() && eO2 != eO.END && eO2 != eO.OPEN_SHOP && eO2 != eO.LOOP) {
                this.a(commandSender, Bv);
                return;
            }
            try {
                eN eN3 = this.uF.a(nPC, eG2, eO2, string3);
                this.a(commandSender, nPC, Bw + eO2.name().toLowerCase(Locale.ROOT) + Bx + eN3.id() + AT);
            }
            catch (IllegalArgumentException | IllegalStateException runtimeException) {
                this.a(commandSender, runtimeException.getMessage());
            }
            return;
        }
        if (string.equals(wB) || string.equals(xL)) {
            if (stringArray.length < 5) {
                this.b(commandSender, ew2);
                return;
            }
            try {
                if (string.equals(wB)) {
                    this.uF.a(nPC, eG2, stringArray[4]);
                    this.a(commandSender, nPC, By + this.i(stringArray[4]) + Bz);
                } else {
                    this.uF.b(nPC, eG2, stringArray[4]);
                    this.a(commandSender, nPC, BA + this.i(stringArray[4]) + AT);
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.a(commandSender, illegalArgumentException.getMessage());
            }
            return;
        }
        if (string.equals(xK)) {
            if (stringArray.length < 6) {
                this.b(commandSender, ew2);
                return;
            }
            boolean bl2 = stringArray.length > 6 && stringArray[6].equalsIgnoreCase(xQ);
            try {
                this.uF.a(nPC, eG2, stringArray[4], stringArray[5], bl2);
                this.a(commandSender, nPC, BB + this.i(stringArray[4]) + BC + this.i(stringArray[5]) + (bl2 ? BD : AT));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.a(commandSender, illegalArgumentException.getMessage());
            }
            return;
        }
        this.b(commandSender, ew2);
    }

    private void f(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        String string;
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        String string2 = string = stringArray.length > 2 ? this.normalize(stringArray[2]) : vV;
        if (string.equals(vV)) {
            List<fm> list = this.uG.h(nPC);
            this.uI.g(commandSender, this.p(fI.s(nPC) + BE + (this.uG.g(nPC) ? BF : "")));
            if (list.isEmpty()) {
                this.uI.g(commandSender, BG);
                return;
            }
            int n2 = 0;
            for (fm fm2 : list) {
                this.uI.g(commandSender, Bi + fm2.hl() + Bk + this.i(fm2.hk()) + BH + this.i(fm2.hi()));
                if (++n2 < 10) continue;
                break;
            }
            return;
        }
        if (string.equals(xR)) {
            this.uG.b(nPC, commandSender, stringArray.length > 3 ? this.b(stringArray, 3) : BI);
            this.a(commandSender, nPC, BJ);
            return;
        }
        if (string.equals(xS)) {
            try {
                this.uG.a(nPC, commandSender);
                this.a(commandSender, nPC, BK);
            }
            catch (IllegalStateException illegalStateException) {
                this.a(commandSender, illegalStateException.getMessage());
            }
            return;
        }
        if (string.equals(xT)) {
            fm fm3 = this.uG.i(nPC);
            if (fm3 == null) {
                this.a(commandSender, BL);
            } else {
                this.uJ.q(nPC);
                this.a(commandSender, nPC, BM);
            }
            return;
        }
        if (string.equals(xU)) {
            fm fm4 = this.uG.b(nPC, commandSender);
            if (fm4 == null) {
                this.a(commandSender, BN);
            } else {
                this.uJ.q(nPC);
                this.a(commandSender, nPC, BO + fm4.hl() + AT);
            }
            return;
        }
        if (string.equals(xV)) {
            Long l2;
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            try {
                l2 = Long.valueOf(stringArray[3]);
            }
            catch (NumberFormatException numberFormatException) {
                this.a(commandSender, BP + fI.s(nPC) + BQ);
                return;
            }
            fm fm5 = this.uG.a(nPC, l2, commandSender);
            if (fm5 == null) {
                this.a(commandSender, BS + l2 + BT);
            } else {
                this.uJ.q(nPC);
                this.a(commandSender, nPC, BU + l2 + AT);
            }
            return;
        }
        this.b(commandSender, ew2);
    }

    private void g(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        if (stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        OfflinePlayer offlinePlayer = this.o(stringArray[3]);
        if (offlinePlayer == null) {
            this.a(commandSender, BV + this.i(stringArray[3]) + BW);
            return;
        }
        if (string.equals(xB) && stringArray.length == 4) {
            this.uN.a(offlinePlayer.getUniqueId(), nPC, null);
            this.a(commandSender, nPC, BX + this.i(offlinePlayer.getName()) + AT);
            return;
        }
        if (stringArray.length < 5 || !this.uN.bc(stringArray[4])) {
            this.a(commandSender, BY);
            return;
        }
        String string2 = stringArray[4];
        if (string.equals(xZ)) {
            String string3 = this.uN.a(offlinePlayer.getUniqueId(), nPC, string2, BZ);
            this.uI.g(commandSender, this.p(fI.s(nPC) + Ca));
            this.uI.g(commandSender, vB + this.i(offlinePlayer.getName()) + Cb + this.i(string2) + Cc + this.i(string3));
            return;
        }
        if (string.equals(xB)) {
            this.uN.a(offlinePlayer.getUniqueId(), nPC, string2);
            this.a(commandSender, nPC, Cd + this.i(string2) + Ce + this.i(offlinePlayer.getName()) + AT);
            return;
        }
        if (stringArray.length < 6) {
            this.b(commandSender, ew2);
            return;
        }
        String string4 = this.b(stringArray, 5);
        if (string4.length() > 512) {
            this.a(commandSender, Cf);
            return;
        }
        if (string.equals(xA)) {
            this.uN.b(offlinePlayer.getUniqueId(), nPC, string2, string4);
            this.a(commandSender, nPC, Cg + this.i(string2) + Ce + this.i(offlinePlayer.getName()) + AT);
            return;
        }
        if (string.equals(xz)) {
            try {
                long l2 = this.uN.a(offlinePlayer.getUniqueId(), nPC, string2, Long.parseLong(string4));
                this.a(commandSender, nPC, Ch + this.i(string2) + Ci + l2 + Cj + this.i(offlinePlayer.getName()) + AT);
            }
            catch (NumberFormatException numberFormatException) {
                this.a(commandSender, Ck);
            }
            return;
        }
        this.b(commandSender, ew2);
    }

    private void h(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        Object object;
        int n2;
        if (stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        eG eG2 = eG.parse(stringArray[2]);
        if (eG2 == null) {
            this.a(commandSender, Cl);
            return;
        }
        String string = this.normalize(stringArray[3]);
        if (!this.a(commandSender, ew2, nPC, string)) {
            return;
        }
        List<eE> list = this.uA.b(nPC, eG2);
        if (string.equals(vV)) {
            if (list.isEmpty()) {
                this.a(commandSender, Cm + eG2.name().toLowerCase(Locale.ROOT) + Cn);
                return;
            }
            this.uI.g(commandSender, this.p(fI.s(nPC) + Co));
            for (int i2 = 0; i2 < list.size(); ++i2) {
                eE eE2 = list.get(i2);
                this.uI.g(commandSender, vB + (i2 + 1) + vC + eE2.fX() + (eE2.value().isEmpty() ? "" : Bk + this.i(eE2.value())));
            }
            return;
        }
        if (string.equals(xB)) {
            this.uA.a(nPC, eG2);
            this.a(commandSender, nPC, Cp + eG2.name().toLowerCase(Locale.ROOT) + Cq);
            return;
        }
        if (string.equals(wB) || string.equals(Cr) || string.equals(Cs)) {
            if (stringArray.length < 5) {
                this.b(commandSender, ew2);
                return;
            }
            Integer n3 = this.q(stringArray[4]);
            if (n3 == null || n3 < 1 || n3 > list.size()) {
                this.a(commandSender, Ct + list.size() + AT);
                return;
            }
            int n4 = n3 - 1;
            if (string.equals(wB)) {
                list.remove(n4);
            } else if (string.equals(Cr)) {
                if (n4 == 0) {
                    this.a(commandSender, Cu);
                    return;
                }
                Collections.swap(list, n4, n4 - 1);
            } else {
                if (n4 >= list.size() - 1) {
                    this.a(commandSender, Cv);
                    return;
                }
                Collections.swap(list, n4, n4 + 1);
            }
            this.uA.a(nPC, eG2, list);
            this.a(commandSender, nPC, Cw);
            return;
        }
        int n5 = -1;
        if (string.equals(xz)) {
            n2 = 4;
        } else if (string.equals(Cx) || string.equals(Cy) || string.equals(xA)) {
            if (stringArray.length < 6) {
                this.b(commandSender, ew2);
                return;
            }
            object = this.q(stringArray[4]);
            if (object == null) {
                this.a(commandSender, Cz);
                return;
            }
            n5 = (Integer)object;
            n2 = 5;
        } else {
            this.a(commandSender, CA + this.i(stringArray[3]) + Bu);
            return;
        }
        if (stringArray.length <= n2) {
            this.b(commandSender, ew2);
            return;
        }
        object = this.normalize(stringArray[n2]);
        if (!this.uA.z((String)object)) {
            this.a(commandSender, CB + this.i((String)object) + Bu);
            return;
        }
        String string2 = this.b(stringArray, n2 + 1);
        if (this.uA.aa((String)object) && string2.isEmpty()) {
            this.a(commandSender, CC + (String)object + CD);
            return;
        }
        if (this.c((String)object, string2)) {
            this.a(commandSender, CE);
            return;
        }
        eE eE3 = new eE((String)object, string2);
        if (string.equals(xz)) {
            list.add(eE3);
        } else if (string.equals(xA)) {
            if (n5 < 1 || n5 > list.size()) {
                this.a(commandSender, Ct + list.size() + AT);
                return;
            }
            list.set(n5 - 1, eE3);
        } else {
            int n6 = string.equals(Cx) ? n5 - 1 : n5;
            n6 = Math.max(0, Math.min(n6, list.size()));
            list.add(n6, eE3);
        }
        this.uA.a(nPC, eG2, list);
        this.a(commandSender, nPC, CF + (list.indexOf(eE3) + 1) + AT);
    }

    private boolean a(CommandSender commandSender, ew ew2, NPC nPC, String string) {
        if (!this.a(commandSender, nPC, ew2, true)) {
            return false;
        }
        return this.c(commandSender) || commandSender.hasPermission(CG) || commandSender.hasPermission(CH + string) || commandSender.hasPermission(CI);
    }

    private void i(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        if (string.equals(vV)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            AttributeTrait attributeTrait = nPC.n(AttributeTrait.class);
            this.uI.g(commandSender, this.p(fI.s(nPC) + CJ));
            int n2 = 0;
            if (attributeTrait != null) {
                for (Attribute attribute : Attribute.values()) {
                    if (!attributeTrait.hasAttribute(attribute)) continue;
                    this.uI.g(commandSender, CK + attribute.getKey() + CL + attributeTrait.getAttributeValue(attribute));
                    ++n2;
                }
            }
            if (n2 == 0) {
                this.uI.g(commandSender, CM);
            }
            return;
        }
        if (!string.equals(xA) || stringArray.length < 5) {
            this.b(commandSender, ew2);
            return;
        }
        Attribute attribute = this.r(stringArray[3]);
        if (attribute == null) {
            this.a(commandSender, CN + this.i(stringArray[3]) + Bu);
            return;
        }
        this.b(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            AttributeTrait attributeTrait = nPC.l(AttributeTrait.class);
            if (stringArray[4].equalsIgnoreCase(ym)) {
                if (nPC.nv() && nPC.jw() instanceof LivingEntity && ((LivingEntity)nPC.jw()).getAttribute(attribute) == null) {
                    this.a(commandSender, LF);
                    return;
                }
                attributeTrait.resetToDefaultValue(attribute);
                this.a(commandSender, nPC, LG + attribute.getKey() + Eb);
                return;
            }
            Double d2 = this.m(stringArray[4]);
            if (d2 == null || !Double.isFinite(d2)) {
                this.a(commandSender, LH);
                return;
            }
            if (nPC.nv() && (!(nPC.jw() instanceof LivingEntity) || ((LivingEntity)nPC.jw()).getAttribute(attribute) == null)) {
                this.a(commandSender, LF);
                return;
            }
            attributeTrait.setAttributeValue(attribute, d2);
            this.a(commandSender, nPC, LG + attribute.getKey() + Ec + d2 + AT);
        });
    }

    private void j(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        String string = this.normalize(stringArray[2]);
        if (string.equals(vV)) {
            this.uI.g(commandSender, this.p(CO));
            if (this.uL.io().nD().isEmpty()) {
                this.uI.g(commandSender, CP);
                return;
            }
            for (Template template : this.uL.io().nD()) {
                this.uI.g(commandSender, CK + this.i(template.nC().getKey()));
            }
            return;
        }
        if (stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        String string2 = stringArray[3].toLowerCase(Locale.ROOT);
        if (!string2.matches(CQ)) {
            this.a(commandSender, CR);
            return;
        }
        NamespacedKey namespacedKey = new NamespacedKey((Plugin)this.uL, string2);
        if (string.equals(uZ)) {
            if (this.uL.io().a(namespacedKey) != null) {
                this.a(commandSender, CS + this.i(string2) + CT);
                return;
            }
            this.uL.io().a(namespacedKey, nPC);
            this.a(commandSender, nPC, CU + this.i(string2) + CV);
            return;
        }
        if (string.equals(xv)) {
            Template template = this.uL.io().a(namespacedKey);
            if (template == null) {
                this.a(commandSender, CW + this.i(string2) + CX);
                return;
            }
            String string3 = fI.s(nPC);
            template.al(nPC);
            this.uJ.h(nPC, string3);
            this.uJ.q(nPC);
            this.uK.k(nPC);
            this.a(commandSender, nPC, CU + this.i(string2) + CY);
            return;
        }
        this.a(commandSender, CZ + this.i(stringArray[2]) + Bu);
    }

    private void a(CommandSender commandSender, NPC nPC, String[] stringArray) {
        ew ew2 = this.uC.g(wc);
        this.b(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            Location location = nPC.nr();
            if (location == null || location.getWorld() == null) {
                this.a(commandSender, GV);
                return;
            }
            Location location2 = location.clone();
            location2.setX((double)location2.getBlockX() + 0.5);
            location2.setZ((double)location2.getBlockZ() + 0.5);
            this.a(nPC, location2);
            this.a(commandSender, nPC, LE + this.a(location2) + AT);
        });
    }

    private void b(CommandSender commandSender, NPC nPC, String[] stringArray) {
        Boolean bl2;
        ew ew2 = this.uC.g(wd);
        Boolean bl3 = bl2 = stringArray.length > 2 ? this.j(stringArray[2]) : null;
        if (stringArray.length > 2 && bl2 == null) {
            this.a(commandSender, Da);
            return;
        }
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            boolean bl3 = bl2 == null ? !nPC.mU().a(NPC$Metadata.COLLIDABLE, !nPC.nt()).booleanValue() : bl2;
            nPC.mU().c(NPC$Metadata.COLLIDABLE, bl3);
            ScoreboardTrait scoreboardTrait = nPC.l(ScoreboardTrait.class);
            if (nPC.nv()) {
                scoreboardTrait.update();
            }
            nPC.b(NPC$NPCUpdate.PACKET);
            this.a(commandSender, nPC, LD + this.n(bl3) + AT);
        });
    }

    private void k(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (!(commandSender instanceof Player)) {
            this.a(commandSender, Db);
            return;
        }
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = stringArray[2];
        if (!this.e(commandSender, string) || !this.uJ.a(string, (NPC)null)) {
            if (this.uJ.bj(string) != null) {
                this.a(commandSender, Dc + this.i(string) + CT);
            }
            return;
        }
        Player player = (Player)commandSender;
        this.a(player, false, (Location location) -> this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            MemoryDataKey memoryDataKey = new MemoryDataKey();
            nPC.save(memoryDataKey);
            ((DataKey)memoryDataKey).z1(Ly).z1(FK).setBoolean("", false);
            EntityType entityType = nPC.l(MobType.class).getType();
            String string2 = nPC.nc();
            NexusCoreAPI.in().i(() -> {
                NPC nPC2 = null;
                try {
                    nPC2 = nPC.nb().a(entityType, string2);
                    nPC2.load(memoryDataKey);
                    nPC2.l(Spawned.class).setSpawned(true);
                    this.uJ.h(nPC2, string);
                    nPC2.s0(string2);
                    nPC2.l(Owner.class).setOwner(commandSender);
                    for (Trait trait : nPC2.nd()) {
                        trait.onCopy();
                    }
                    Bukkit.getPluginManager().callEvent((Event)new NPCCloneEvent(nPC, nPC2));
                }
                catch (RuntimeException runtimeException) {
                    if (nPC2 != null) {
                        nPC2.j(commandSender);
                    }
                    this.uL.getLogger().log(Level.SEVERE, Lz + fI.s(nPC), runtimeException);
                    this.a(commandSender, LA);
                    return;
                }
                NPC nPC3 = nPC2;
                NexusCoreAPI.in().b((Location)location, () -> {
                    nPC3.l(CurrentLocation.class).setLocation((Location)location);
                    if (!nPC3.a((Location)location, SpawnReason.COMMAND)) {
                        nPC3.j(commandSender);
                        this.a(commandSender, LB);
                        return;
                    }
                    this.uJ.q(nPC3);
                    this.a(commandSender, nPC3, LC + fI.s(nPC) + AT);
                });
            });
        }));
    }

    private void c(CommandSender commandSender, ew ew2, String[] stringArray) {
        if (stringArray.length < 2) {
            this.b(commandSender, ew2);
            return;
        }
        String string = stringArray[1];
        if (!this.e(commandSender, string)) {
            return;
        }
        if (!this.uJ.a(string, (NPC)null)) {
            this.a(commandSender, Dc + this.i(string) + CT);
            return;
        }
        String string2 = this.b(stringArray, Dd);
        int n2 = 2;
        EntityType entityType = this.s(string2);
        if (string2 == null && stringArray.length > 2 && !stringArray[2].startsWith(De)) {
            entityType = this.s(stringArray[2]);
            n2 = 3;
        }
        if (string2 == null && stringArray.length <= 2) {
            entityType = EntityType.PLAYER;
        }
        if (entityType == null) {
            this.a(commandSender, Df);
            this.b(commandSender, ew2);
            return;
        }
        World world = null;
        String string3 = this.b(stringArray, Dg);
        if (string3 != null && (world = Bukkit.getWorld((String)string3)) == null) {
            this.a(commandSender, Dh + this.i(string3) + Di);
            return;
        }
        Location location = this.a(commandSender, stringArray, world, n2);
        if (location == null || location.getWorld() == null) {
            this.a(commandSender, Dj);
            return;
        }
        EntityType entityType2 = entityType;
        Location location2 = location.clone();
        NexusCoreAPI.in().i(() -> {
            NPC nPC;
            if (!this.uJ.a(string, (NPC)null)) {
                this.a(commandSender, Dc + this.i(string) + CT);
                return;
            }
            try {
                nPC = NexusCoreAPI.il().a(entityType2, string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.a(commandSender, Lt + entityType2.name().toLowerCase(Locale.ROOT) + Lu);
                return;
            }
            this.uJ.h(nPC, string);
            nPC.l(Owner.class).setOwner(commandSender);
            if (entityType2 == EntityType.PLAYER) {
                nPC.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, true);
                nPC.mU().c(NPC$Metadata.REMOVE_FROM_TABLIST, true);
            }
            NexusCoreAPI.in().b(location2, () -> {
                if (nPC.a(location2, SpawnReason.COMMAND)) {
                    this.a(commandSender, nPC, Lv + entityType2.name().toLowerCase(Locale.ROOT) + Lw + this.a(location2) + AT);
                } else {
                    nPC.j(commandSender);
                    this.a(commandSender, Lx);
                }
            });
        });
    }

    private void l(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.b(stringArray, 2);
        if (this.k(string)) {
            this.a(commandSender, Dk);
            return;
        }
        this.b(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            if (string.equalsIgnoreCase(xi)) {
                nPC.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, false);
                nPC.b(NPC$NPCUpdate.PACKET);
                this.a(commandSender, nPC, Lp);
                return;
            }
            EntityType entityType = nPC.l(MobType.class).getType();
            int n2 = SpigotUtil.d(entityType);
            if (Messaging.K(string).length() > n2) {
                this.a(commandSender, Lq + n2 + Lr);
                return;
            }
            nPC.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, true);
            nPC.s0(string);
            this.a(commandSender, nPC, Ls + this.i(string) + AT);
        });
    }

    private void m(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        String string = this.normalize(stringArray[2]);
        List<String> list = this.uD.f(nPC);
        if (string.equals(vV)) {
            this.uI.g(commandSender, this.p(fI.s(nPC) + Dl));
            if (list.isEmpty()) {
                this.uI.g(commandSender, Dm);
                return;
            }
            for (int i2 = 0; i2 < list.size(); ++i2) {
                this.uI.g(commandSender, vB + (i2 + 1) + Dn + this.i(list.get(i2)));
            }
            return;
        }
        if (string.equals(xB)) {
            this.uD.d(nPC);
            this.a(commandSender, nPC, Do);
            return;
        }
        if (string.equals(xC)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            Long l2 = this.n(stringArray[3]);
            if (l2 == null) {
                this.a(commandSender, Dp);
                return;
            }
            this.uD.a(nPC, l2);
            this.a(commandSender, nPC, Dq + this.z(l2) + AT);
            return;
        }
        if (string.equals(xz)) {
            String string2 = this.b(stringArray, 3);
            if (!this.b(commandSender, string2)) {
                return;
            }
            if (list.size() >= 64) {
                this.a(commandSender, Dr);
                return;
            }
            list.add(string2);
            this.uD.a(nPC, list);
            this.a(commandSender, nPC, Ds + list.size() + Dt);
            return;
        }
        if (string.equals(xA) || string.equals(wB)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            Integer n2 = this.q(stringArray[3]);
            if (n2 == null || n2 < 1 || n2 > list.size()) {
                this.a(commandSender, Du + list.size() + AT);
                return;
            }
            int n3 = n2 - 1;
            if (string.equals(wB)) {
                list.remove(n3);
                this.uD.a(nPC, list);
                this.a(commandSender, nPC, Ds + n2 + Dv);
                return;
            }
            String string3 = this.b(stringArray, 4);
            if (!this.b(commandSender, string3)) {
                return;
            }
            list.set(n3, string3);
            this.uD.a(nPC, list);
            this.a(commandSender, nPC, Ds + n2 + Dw);
            return;
        }
        this.a(commandSender, Dx + this.i(stringArray[2]) + Bu);
    }

    private void n(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        this.uM.c(commandSender, nPC);
    }

    private void c(CommandSender commandSender, NPC nPC, String[] stringArray) {
        ew ew2 = this.uC.g(wi);
        UUID uUID = nPC.iE();
        if (!this.uP.add(uUID)) {
            this.a(commandSender, Dy);
            return;
        }
        this.b(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                this.uP.remove(uUID);
                return;
            }
            if (nPC.mU().b(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS)) {
                this.uP.remove(uUID);
                this.a(commandSender, Kc);
                return;
            }
            Location location = nPC.nr();
            if (location == null || location.getWorld() == null) {
                this.uP.remove(uUID);
                this.a(commandSender, GV);
                return;
            }
            Entity entity = nPC.jw();
            try {
                if (entity != null && !nPC.a(DespawnReason.PENDING_RESPAWN)) {
                    this.uP.remove(uUID);
                    this.a(commandSender, Li);
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                this.uP.remove(uUID);
                this.uL.getLogger().log(Level.SEVERE, Lj + fI.s(nPC), runtimeException);
                this.a(commandSender, Lk);
                return;
            }
            NexusCoreAPI.in().a(location, () -> {
                if (nPC.nb().h(uUID) != nPC) {
                    this.uP.remove(uUID);
                    return;
                }
                if (nPC.nv()) {
                    this.uP.remove(uUID);
                    this.a(commandSender, nPC, Lm);
                    return;
                }
                if (!nPC.a(location, SpawnReason.RESPAWN, (Entity entity) -> {
                    this.uP.remove(uUID);
                    this.a(commandSender, nPC, Lo);
                })) {
                    this.uP.remove(uUID);
                    this.a(commandSender, Ln);
                }
            }, 2L);
            NexusCoreAPI.in().a(location, () -> {
                if (this.uP.remove(uUID)) {
                    this.a(commandSender, Ll);
                }
            }, 100L);
        });
    }

    private void o(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        FollowTrait followTrait = nPC.l(FollowTrait.class);
        if (string.equals(wT)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            this.uI.g(commandSender, this.p(fI.s(nPC) + Dz));
            this.a(commandSender, DA, String.valueOf(followTrait.isEnabled()));
            this.a(commandSender, DB, followTrait.getFollowingUUID() == null ? zn : followTrait.getFollowingUUID().toString());
            this.a(commandSender, DC, followTrait.getFollowingMargin() > 0.0 ? uw.format(followTrait.getFollowingMargin()) + DD : ym);
            this.a(commandSender, DE, String.valueOf(followTrait.isProtecting()));
            return;
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        if (string.equals(yi)) {
            followTrait.follow(null);
            this.a(commandSender, nPC, DF);
            return;
        }
        if (string.equals(yh)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            Player player = stringArray[3].equalsIgnoreCase(yl) && commandSender instanceof Player ? (Player)commandSender : Bukkit.getPlayerExact((String)stringArray[3]);
            if (player == null) {
                this.a(commandSender, DG);
                return;
            }
            followTrait.follow((Entity)player);
            this.a(commandSender, nPC, DH + this.i(player.getName()) + AT);
            return;
        }
        if (string.equals(yj)) {
            Double d2;
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            boolean bl2 = stringArray[3].equalsIgnoreCase(ym);
            Double d3 = d2 = bl2 ? Double.valueOf(-1.0) : this.m(stringArray[3]);
            if (d2 == null || !Double.isFinite(d2) || !bl2 && (d2 < 0.5 || d2 > 64.0)) {
                this.a(commandSender, DI);
                return;
            }
            followTrait.setFollowingMargin(d2);
            this.a(commandSender, nPC, bl2 ? DJ : DK + uw.format(d2) + DL);
            return;
        }
        if (string.equals(yk)) {
            Boolean bl3;
            Boolean bl4 = bl3 = stringArray.length > 3 ? this.j(stringArray[3]) : null;
            if (stringArray.length > 3 && bl3 == null) {
                this.a(commandSender, Da);
                return;
            }
            boolean bl5 = bl3 == null ? !followTrait.isProtecting() : bl3;
            followTrait.setProtect(bl5);
            this.a(commandSender, nPC, DM + this.n(bl5) + AT);
            return;
        }
        this.b(commandSender, ew2);
    }

    private void p(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        Double d2;
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        ForcefieldTrait forcefieldTrait = nPC.n(ForcefieldTrait.class);
        if (string.equals(wT)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            this.uI.g(commandSender, this.p(fI.s(nPC) + DN));
            this.a(commandSender, DA, String.valueOf(forcefieldTrait != null));
            if (forcefieldTrait != null) {
                this.a(commandSender, DO, this.a(forcefieldTrait.getConfiguredWidth(), DP));
                this.a(commandSender, DQ, this.a(forcefieldTrait.getConfiguredHeight(), DR));
                this.a(commandSender, DS, this.a(forcefieldTrait.getConfiguredStrength(), yw));
                this.a(commandSender, DT, this.a(forcefieldTrait.getConfiguredVerticalStrength(), xl));
            }
            return;
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        if (string.equals(yo)) {
            nPC.l(ForcefieldTrait.class);
            this.a(commandSender, nPC, DU);
            return;
        }
        if (string.equals(yp)) {
            if (forcefieldTrait != null) {
                nPC.p(ForcefieldTrait.class);
            }
            this.a(commandSender, nPC, DV);
            return;
        }
        if (!(string.equals(yq) || string.equals(yr) || string.equals(ys) || string.equals(yt))) {
            this.b(commandSender, ew2);
            return;
        }
        if (stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        boolean bl2 = stringArray[3].equalsIgnoreCase(ym);
        Double d3 = d2 = bl2 ? null : this.m(stringArray[3]);
        if (!(bl2 || d2 != null && Double.isFinite(d2))) {
            this.a(commandSender, DW);
            return;
        }
        if (!bl2 && (string.equals(yq) || string.equals(yr)) && (d2 < 0.1 || d2 > 64.0)) {
            this.a(commandSender, DX);
            return;
        }
        if (!bl2 && string.equals(ys) && (d2 < 0.0 || d2 > 10.0)) {
            this.a(commandSender, DY);
            return;
        }
        if (!bl2 && string.equals(yt) && (d2 < -10.0 || d2 > 10.0)) {
            this.a(commandSender, DZ);
            return;
        }
        ForcefieldTrait forcefieldTrait2 = nPC.l(ForcefieldTrait.class);
        if (string.equals(yq)) {
            forcefieldTrait2.setWidth(d2);
        } else if (string.equals(yr)) {
            forcefieldTrait2.setHeight(d2);
        } else if (string.equals(ys)) {
            forcefieldTrait2.setStrength(d2);
        } else {
            forcefieldTrait2.setVerticalStrength(d2);
        }
        this.a(commandSender, nPC, bl2 ? Ea + string.replace('_', ' ') + Eb : Ea + string.replace('_', ' ') + Ec + uw.format(d2) + AT);
    }

    private void d(CommandSender commandSender, NPC nPC, String[] stringArray) {
        ew ew2 = this.uC.g(wl);
        String string = stringArray.length > 2 ? stringArray[2] : null;
        Boolean bl2 = this.j(string);
        ChatColor chatColor = null;
        if (string != null && bl2 == null && !string.equalsIgnoreCase(xD)) {
            try {
                chatColor = ChatColor.valueOf((String)string.toUpperCase(Locale.ROOT));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
            if (chatColor == null || !chatColor.isColor()) {
                this.a(commandSender, Ed + this.i(string) + Bu);
                return;
            }
        }
        ChatColor chatColor2 = chatColor;
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            boolean bl3 = string == null ? nPC.mU().a(NPC$Metadata.GLOWING, false) == false : (string.equalsIgnoreCase(xD) ? false : chatColor2 != null || bl2 != false);
            nPC.mU().c(NPC$Metadata.GLOWING, bl3);
            ScoreboardTrait scoreboardTrait = nPC.l(ScoreboardTrait.class);
            if (chatColor2 != null) {
                scoreboardTrait.setColor(chatColor2);
            }
            if (nPC.nv()) {
                scoreboardTrait.update();
            }
            nPC.b(NPC$NPCUpdate.PACKET);
            this.a(commandSender, nPC, Lg + this.n(bl3) + (chatColor2 == null ? "" : Lh + chatColor2.name().toLowerCase(Locale.ROOT)) + AT);
        });
    }

    private void q(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        String string = this.normalize(stringArray[2]);
        HologramTrait hologramTrait = nPC.l(HologramTrait.class);
        List<String> list = hologramTrait.getLines();
        if (string.equals(vV)) {
            this.uI.g(commandSender, this.p(fI.s(nPC) + Ee));
            if (list.isEmpty()) {
                this.uI.g(commandSender, Ef);
                return;
            }
            for (int i2 = 0; i2 < list.size(); ++i2) {
                this.uI.g(commandSender, vB + (i2 + 1) + Dn + this.i(list.get(i2)));
            }
            return;
        }
        if (string.equals(xB)) {
            hologramTrait.clear();
            this.a(commandSender, nPC, Eg);
            return;
        }
        if (string.equals(yD)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            Double d2 = this.m(stringArray[3]);
            if (d2 == null || !Double.isFinite(d2) || d2 < 0.05 || d2 > 4.0) {
                this.a(commandSender, Eh);
                return;
            }
            hologramTrait.setLineHeight(d2);
            this.a(commandSender, nPC, Ei + d2 + AT);
            return;
        }
        if (string.equals(yE)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            Integer n2 = this.q(stringArray[3]);
            if (n2 == null || n2 < 1 || n2 > 512) {
                this.a(commandSender, Ej);
                return;
            }
            hologramTrait.setViewRange(n2);
            this.a(commandSender, nPC, Ek + n2 + AT);
            return;
        }
        if (string.equals(xz)) {
            String string2 = this.b(stringArray, 3);
            if (!this.c(commandSender, string2)) {
                return;
            }
            if (list.size() >= 64) {
                this.a(commandSender, El);
                return;
            }
            int n3 = list.size() + 1;
            hologramTrait.addLine(string2);
            this.a(commandSender, nPC, Em + n3 + Dt);
            return;
        }
        if (string.equals(yC) || string.equals(xA) || string.equals(wB)) {
            int n4;
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            Integer n5 = this.q(stringArray[3]);
            int n6 = n4 = string.equals(yC) ? list.size() + 1 : list.size();
            if (n5 == null || n5 < 1 || n5 > n4) {
                this.a(commandSender, En + n4 + AT);
                return;
            }
            int n7 = n5 - 1;
            if (string.equals(wB)) {
                hologramTrait.removeLine(n7);
                this.a(commandSender, nPC, Em + n5 + Dv);
                return;
            }
            String string3 = this.b(stringArray, 4);
            if (!this.c(commandSender, string3)) {
                return;
            }
            if (string.equals(yC)) {
                hologramTrait.insertLine(n7, string3);
            } else {
                hologramTrait.setLine(n7, string3);
            }
            this.a(commandSender, nPC, Em + n5 + (string.equals(yC) ? Eo : Dw));
            return;
        }
        this.a(commandSender, Ep + this.i(stringArray[2]) + Bu);
    }

    private void r(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        HomeTrait homeTrait = nPC.n(HomeTrait.class);
        if (string.equals(wT)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            this.uI.g(commandSender, this.p(fI.s(nPC) + Eq));
            if (homeTrait == null || homeTrait.getHomeLocation() == null) {
                this.a(commandSender, Er, Es);
                return;
            }
            Location location2 = homeTrait.getHomeLocation();
            this.a(commandSender, Er, location2.getWorld() == null ? Et : location2.getWorld().getName() + Bf + this.a(location2));
            this.a(commandSender, Eu, homeTrait.getDistanceBlocks() < 0.0 ? Ev : uw.format(homeTrait.getDistanceBlocks()) + DD);
            this.a(commandSender, Ew, homeTrait.getDelayTicks() < 0 ? yP : this.z((long)homeTrait.getDelayTicks() * 50L));
            this.a(commandSender, Ex, homeTrait.getReturnStrategy().name().toLowerCase(Locale.ROOT));
            return;
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        if (string.equals(yL)) {
            if (!(commandSender instanceof Player)) {
                this.a(commandSender, Ey);
                return;
            }
            this.a((Player)commandSender, false, (Location location) -> this.a(nPC, () -> {
                if (this.uJ.h(nPC.iE()) != nPC) {
                    return;
                }
                nPC.l(HomeTrait.class).setHomeLocation((Location)location);
                this.a(commandSender, nPC, Lf);
            }));
            return;
        }
        if (string.equals(xA)) {
            eB eB2 = this.a(commandSender, nPC, stringArray, 3);
            if (eB2 == null) {
                this.b(commandSender, ew2);
                return;
            }
            nPC.l(HomeTrait.class).setHomeLocation(eB2.LR);
            this.a(commandSender, nPC, Ez + eB2.LR.getWorld().getName() + Bf + this.a(eB2.LR) + AT);
            return;
        }
        if (string.equals(yj)) {
            Double d2;
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            boolean bl2 = stringArray[3].equalsIgnoreCase(yO) || stringArray[3].equalsIgnoreCase(ym);
            Double d3 = d2 = bl2 ? Double.valueOf(-1.0) : this.m(stringArray[3]);
            if (d2 == null || !Double.isFinite(d2) || !bl2 && (d2 <= 0.0 || d2 > 100000.0)) {
                this.a(commandSender, EA);
                return;
            }
            nPC.l(HomeTrait.class).setDistanceBlocks(d2);
            this.a(commandSender, nPC, bl2 ? EB : EC + uw.format(d2) + DL);
            return;
        }
        if (string.equals(yM)) {
            Long l2;
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            boolean bl3 = stringArray[3].equalsIgnoreCase(yP) || stringArray[3].equalsIgnoreCase(ym);
            Long l3 = l2 = bl3 ? Long.valueOf(-1L) : this.n(stringArray[3]);
            if (l2 == null || !bl3 && l2 <= 0L || l2 > 107374182350L) {
                this.a(commandSender, ED);
                return;
            }
            int n2 = bl3 ? -1 : (int)Math.max(1L, (l2 + 49L) / 50L);
            nPC.l(HomeTrait.class).setDelayTicks(n2);
            this.a(commandSender, nPC, bl3 ? EE : EF + this.z((long)n2 * 50L) + AT);
            return;
        }
        if (string.equals(ve)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            iR iR2 = this.w(stringArray[3]);
            if (iR2 == null) {
                this.a(commandSender, EG);
                return;
            }
            nPC.l(HomeTrait.class).setReturnStrategy(iR2);
            this.a(commandSender, nPC, EH + iR2.name().toLowerCase(Locale.ROOT) + AT);
            return;
        }
        if (string.equals(yN)) {
            iR iR3;
            if (homeTrait == null || homeTrait.getHomeLocation() == null) {
                this.a(commandSender, EI);
                return;
            }
            iR iR4 = iR3 = stringArray.length > 3 ? this.w(stringArray[3]) : homeTrait.getReturnStrategy();
            if (iR3 == null) {
                this.a(commandSender, EG);
                return;
            }
            this.a(commandSender, nPC, homeTrait.getHomeLocation(), iR3);
            return;
        }
        if (string.equals(xB)) {
            if (homeTrait != null) {
                nPC.p(HomeTrait.class);
            }
            this.a(commandSender, nPC, EJ);
            return;
        }
        this.b(commandSender, ew2);
    }

    private void s(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        double d2;
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        BoundingBoxTrait boundingBoxTrait = nPC.n(BoundingBoxTrait.class);
        if (string.equals(wT)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            this.uI.g(commandSender, this.p(fI.s(nPC) + EK));
            this.a(commandSender, DA, String.valueOf(boundingBoxTrait != null && boundingBoxTrait.isEnabled()));
            this.a(commandSender, EL, String.valueOf(boundingBoxTrait != null));
            if (boundingBoxTrait != null) {
                this.a(commandSender, EN, this.a(boundingBoxTrait.getConfiguredScale(), ym));
                this.a(commandSender, DO, this.a(boundingBoxTrait.getConfiguredWidth(), ym));
                this.a(commandSender, DQ, this.a(boundingBoxTrait.getConfiguredHeight(), ym));
                Vector vector = boundingBoxTrait.getConfiguredOffset();
                this.a(commandSender, EO, uw.format(vector.getX()) + Bf + uw.format(vector.getY()) + Bf + uw.format(vector.getZ()));
            }
            return;
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        if (string.equals(yo)) {
            BoundingBoxTrait boundingBoxTrait2 = nPC.l(BoundingBoxTrait.class);
            boundingBoxTrait2.setEnabled(true);
            nPC.b(NPC$NPCUpdate.PACKET);
            this.a(commandSender, nPC, EP);
            return;
        }
        if (string.equals(yp)) {
            if (boundingBoxTrait != null) {
                boundingBoxTrait.setEnabled(false);
                nPC.b(NPC$NPCUpdate.PACKET);
            }
            this.a(commandSender, nPC, EQ);
            return;
        }
        if (string.equals(yz)) {
            if (boundingBoxTrait != null) {
                boundingBoxTrait.reset();
                boundingBoxTrait.refresh();
                nPC.b(NPC$NPCUpdate.PACKET);
            }
            this.a(commandSender, nPC, ER);
            return;
        }
        if (string.equals(yA)) {
            Object object;
            Vector vector;
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            if (stringArray[3].equalsIgnoreCase(yz) || stringArray[3].equalsIgnoreCase(ym)) {
                vector = new Vector();
            } else {
                if (stringArray.length < 6) {
                    this.b(commandSender, ew2);
                    return;
                }
                object = this.m(stringArray[3]);
                Double d3 = this.m(stringArray[4]);
                Double d4 = this.m(stringArray[5]);
                if (object == null || d3 == null || d4 == null || !Double.isFinite((Double)object) || !Double.isFinite(d3) || !Double.isFinite(d4) || Math.abs((Double)object) > 64.0 || Math.abs(d3) > 64.0 || Math.abs(d4) > 64.0) {
                    this.a(commandSender, ES);
                    return;
                }
                vector = new Vector(((Double)object).doubleValue(), d3.doubleValue(), d4.doubleValue());
            }
            object = nPC.l(BoundingBoxTrait.class);
            ((BoundingBoxTrait)object).setEnabled(true);
            ((BoundingBoxTrait)object).setOffset(vector);
            ((BoundingBoxTrait)object).refresh();
            nPC.b(NPC$NPCUpdate.PACKET);
            this.a(commandSender, nPC, ET);
            return;
        }
        if (!(string.equals(wD) || string.equals(yq) || string.equals(yr))) {
            this.b(commandSender, ew2);
            return;
        }
        if (stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        boolean bl2 = stringArray[3].equalsIgnoreCase(ym);
        Double d5 = bl2 ? Double.valueOf(-1.0) : this.m(stringArray[3]);
        double d6 = d2 = string.equals(wD) ? 16.0 : 64.0;
        if (d5 == null || !Double.isFinite(d5) || !bl2 && (d5 < 0.1 || d5 > d2)) {
            this.a(commandSender, EU + string + EV + d2 + AT);
            return;
        }
        BoundingBoxTrait boundingBoxTrait3 = nPC.l(BoundingBoxTrait.class);
        boundingBoxTrait3.setEnabled(true);
        if (string.equals(wD)) {
            boundingBoxTrait3.setScale(d5.floatValue());
        } else if (string.equals(yq)) {
            boundingBoxTrait3.setWidth(d5.floatValue());
        } else {
            boundingBoxTrait3.setHeight(d5.floatValue());
        }
        boundingBoxTrait3.refresh();
        nPC.b(NPC$NPCUpdate.PACKET);
        this.a(commandSender, nPC, bl2 ? EW + string + Eb : EW + string + Ec + uw.format(d5) + AT);
    }

    private void t(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = stringArray[2];
        if (!this.e(commandSender, string)) {
            return;
        }
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            if (!this.uJ.a(string, nPC)) {
                this.a(commandSender, Dc + this.i(string) + CT);
                return;
            }
            String string2 = fI.s(nPC);
            if (string2.equalsIgnoreCase(string)) {
                this.a(commandSender, nPC, Lc + this.i(string) + AT);
                return;
            }
            PlayerFilter playerFilter = nPC.n(PlayerFilter.class);
            if (playerFilter != null && zM.equals(nPC.mU().b(FT, zG))) {
                String string3 = this.x(string2);
                if (playerFilter.getPermissions().contains(string3)) {
                    playerFilter.removePermission(string3);
                    playerFilter.addPermission(this.x(string));
                    playerFilter.recalculate();
                }
            }
            this.uJ.h(nPC, string);
            this.a(commandSender, nPC, Ld + this.i(string2) + Le);
        });
    }

    private void u(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        if (string.equals(wT)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            int n2 = this.uK.j(nPC);
            this.uI.g(commandSender, this.p(fI.s(nPC) + EX));
            this.a(commandSender, EY, String.valueOf(nPC.nv()));
            this.a(commandSender, EZ, n2 < 0 ? xD : this.z((long)n2 * 50L));
            this.a(commandSender, Fa, nPC.jw() == null ? zn : nPC.jw().getUniqueId().toString());
            return;
        }
        if (!string.equals(yT) || stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        Long l2 = this.n(stringArray[3]);
        if (l2 == null) {
            this.a(commandSender, Fb);
            return;
        }
        int n3 = l2 <= 0L ? -1 : (int)Math.min(Integer.MAX_VALUE, Math.max(1L, (l2 + 49L) / 50L));
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            this.uK.a(nPC, n3);
            this.a(commandSender, nPC, n3 < 0 ? KZ : La + this.z((long)n3 * 50L) + Lb);
        });
    }

    private void v(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        boolean bl2;
        Boolean bl3;
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        if (!this.a(commandSender, nPC, ew2, !string.equals(wT))) {
            return;
        }
        Gravity gravity = nPC.l(Gravity.class);
        TargetableTrait targetableTrait = nPC.l(TargetableTrait.class);
        if (string.equals(wT)) {
            this.uI.g(commandSender, this.p(fI.s(nPC) + Fc));
            this.a(commandSender, Fd, String.valueOf(nPC.ny()));
            this.a(commandSender, Fe, String.valueOf(gravity.hasGravity()));
            this.a(commandSender, Ff, String.valueOf(nPC.ns()));
            this.a(commandSender, Fg, String.valueOf(nPC.nt()));
            this.a(commandSender, Fh, String.valueOf(targetableTrait.isTargetable()));
            this.a(commandSender, Fi, String.valueOf(nPC.mU().a(NPC$Metadata.DAMAGE_OTHERS, true)));
            this.a(commandSender, Fj, String.valueOf(nPC.mU().a(NPC$Metadata.PICKUP_ITEMS, !nPC.nt())));
            this.a(commandSender, Fk, String.valueOf(nPC.mU().a(NPC$Metadata.SWIM, true)));
            this.a(commandSender, Fl, String.valueOf(nPC.mU().a(NPC$Metadata.KNOCKBACK, true)));
            this.a(commandSender, Fm, String.valueOf(nPC.mU().a(NPC$Metadata.LEASH_PROTECTED, nPC.nt()) == false));
            this.a(commandSender, Fn, String.valueOf(nPC.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, false)));
            this.a(commandSender, Fo, String.valueOf(nPC.o(PacketNPC.class)));
            this.a(commandSender, Fp, String.valueOf(nPC.mU().a(NPC$Metadata.SILENT, false)));
            Integer n2 = (Integer)nPC.mU().a(NPC$Metadata.ACTIVATION_RANGE);
            this.a(commandSender, Fq, n2 == null ? ym : String.valueOf(n2));
            return;
        }
        if (string.equals(zh)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            if (stringArray[3].equalsIgnoreCase(ym)) {
                nPC.mU().c(NPC$Metadata.ACTIVATION_RANGE);
                this.a(commandSender, nPC, Fr);
                return;
            }
            Integer n3 = this.q(stringArray[3]);
            if (n3 == null || n3 < 1 || n3 > 512) {
                this.a(commandSender, Fs);
                return;
            }
            nPC.mU().c(NPC$Metadata.ACTIVATION_RANGE, (int)n3);
            this.a(commandSender, nPC, Ft + n3 + DL);
            return;
        }
        Boolean bl4 = bl3 = stringArray.length > 3 ? this.j(stringArray[3]) : null;
        if (stringArray.length > 3 && bl3 == null) {
            this.a(commandSender, Da);
            return;
        }
        if (string.equals(yU)) {
            bl2 = bl3 == null ? !nPC.ny() : bl3;
            nPC.ad(bl2);
        } else if (string.equals(yV)) {
            bl2 = bl3 == null ? !gravity.hasGravity() : bl3;
            gravity.setHasGravity(bl2);
        } else if (string.equals(yW)) {
            bl2 = bl3 == null ? !nPC.ns() : bl3;
            nPC.ab(bl2);
            bl2 = nPC.ns();
        } else if (string.equals(yX)) {
            bl2 = bl3 == null ? !nPC.nt() : bl3;
            nPC.ac(bl2);
        } else if (string.equals(yY)) {
            bl2 = bl3 == null ? !targetableTrait.isTargetable() : bl3;
            targetableTrait.setTargetable(bl2);
        } else if (string.equals(yZ)) {
            boolean bl5 = nPC.mU().a(NPC$Metadata.DAMAGE_OTHERS, true);
            bl2 = bl3 == null ? !bl5 : bl3;
            nPC.mU().c(NPC$Metadata.DAMAGE_OTHERS, bl2);
        } else if (string.equals(za)) {
            boolean bl6 = nPC.mU().a(NPC$Metadata.PICKUP_ITEMS, !nPC.nt());
            bl2 = bl3 == null ? !bl6 : bl3;
            nPC.mU().c(NPC$Metadata.PICKUP_ITEMS, bl2);
        } else if (string.equals(zb)) {
            boolean bl7 = nPC.mU().a(NPC$Metadata.SWIM, true);
            bl2 = bl3 == null ? !bl7 : bl3;
            nPC.mU().c(NPC$Metadata.SWIM, bl2);
        } else if (string.equals(zc)) {
            boolean bl8 = nPC.mU().a(NPC$Metadata.KNOCKBACK, true);
            bl2 = bl3 == null ? !bl8 : bl3;
            nPC.mU().c(NPC$Metadata.KNOCKBACK, bl2);
        } else if (string.equals(zd)) {
            boolean bl9;
            boolean bl10 = bl9 = nPC.mU().a(NPC$Metadata.LEASH_PROTECTED, nPC.nt()) == false;
            bl2 = bl3 == null ? !bl9 : bl3;
            nPC.mU().c(NPC$Metadata.LEASH_PROTECTED, !bl2);
        } else if (string.equals(ze)) {
            boolean bl11 = nPC.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, false);
            bl2 = bl3 == null ? !bl11 : bl3;
            nPC.mU().c(NPC$Metadata.KEEP_CHUNK_LOADED, bl2);
        } else if (string.equals(zf)) {
            boolean bl12 = nPC.o(PacketNPC.class);
            boolean bl13 = bl3 == null ? !bl12 : (bl2 = bl3.booleanValue());
            if (bl2) {
                nPC.l(PacketNPC.class);
            } else {
                nPC.p(PacketNPC.class);
            }
        } else if (string.equals(zg)) {
            boolean bl14 = nPC.mU().a(NPC$Metadata.SILENT, false);
            bl2 = bl3 == null ? !bl14 : bl3;
            nPC.mU().c(NPC$Metadata.SILENT, bl2);
        } else {
            this.a(commandSender, Fu + this.i(stringArray[2]) + Bu);
            return;
        }
        this.a(commandSender, nPC, string.replace('_', ' ') + Fv + this.n(bl2) + AT);
    }

    private void c(CommandSender commandSender, String[] stringArray) {
        ew ew2;
        if (stringArray.length > 1 && (ew2 = this.uC.g(stringArray[1])) != null) {
            if (!this.a(commandSender, ew2)) {
                this.a(commandSender, Fw);
                return;
            }
            this.uI.g(commandSender, this.p(Fx));
            this.uI.g(commandSender, vu + this.l(ew2.fP()));
            this.uI.g(commandSender, Fy + ew2.fM());
            if (!ew2.fL().isEmpty()) {
                this.uI.g(commandSender, Fz + String.join((CharSequence)FA, ew2.fL()));
            }
            return;
        }
        int n2 = stringArray.length > 1 && this.q(stringArray[1]) != null ? this.q(stringArray[1]) : 1;
        this.a(commandSender, n2);
    }

    void a(CommandSender commandSender, int n2) {
        int n3;
        ArrayList<ew> arrayList = new ArrayList<ew>();
        for (ew ew2 : this.uC.fJ()) {
            if (!this.a(commandSender, ew2)) continue;
            arrayList.add(ew2);
        }
        int n4 = 7;
        int n5 = Math.max(1, (arrayList.size() + n4 - 1) / n4);
        int n6 = Math.max(1, Math.min(n2, n5));
        this.uI.g(commandSender, this.p(FB + n6 + FC + n5));
        for (int i2 = n3 = (n6 - 1) * n4; i2 < Math.min(n3 + n4, arrayList.size()); ++i2) {
            ew ew3 = (ew)arrayList.get(i2);
            this.uI.g(commandSender, vu + this.l(ew3.fP()));
            this.uI.g(commandSender, vB + ew3.fM());
        }
        this.uI.g(commandSender, FD + (n5 > 1 ? FE + Math.min(n6 + 1, n5) : ""));
        this.uI.g(commandSender, FF);
    }

    private void e(CommandSender commandSender, NPC nPC, String[] stringArray) {
        ew ew2 = this.uC.g(ws);
        if (!this.a(commandSender, nPC, ew2, false)) {
            return;
        }
        EntityType entityType = nPC.l(MobType.class).getType();
        Location location = nPC.nr();
        LookClose lookClose = nPC.n(LookClose.class);
        int n2 = 0;
        for (Trait trait : nPC.nd()) {
            ++n2;
        }
        this.uI.g(commandSender, this.p(fI.s(nPC)));
        this.a(commandSender, FG, this.i(nPC.nc()));
        this.a(commandSender, FH, nPC.iE().toString());
        this.a(commandSender, AF, entityType.name().toLowerCase(Locale.ROOT));
        this.a(commandSender, FI, nPC.mU().b(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS) ? FJ : (nPC.nv() ? FK : FL));
        this.a(commandSender, FM, String.valueOf(nPC.mU().a(NPC$Metadata.COLLIDABLE, !nPC.nt())));
        this.a(commandSender, FN, String.valueOf(nPC.mU().a(NPC$Metadata.GLOWING, false)));
        this.a(commandSender, FO, String.valueOf(!nPC.nw() && !nPC.nx()));
        this.a(commandSender, FP, String.valueOf(lookClose != null && lookClose.isEnabled()));
        if (lookClose != null) {
            this.a(commandSender, FQ, uw.format(lookClose.getRange()));
        }
        this.a(commandSender, FR, this.z(this.uA.b(nPC)));
        this.a(commandSender, FS, nPC.mU().b(FT, zG));
        Integer n3 = (Integer)nPC.mU().a(NPC$Metadata.TRACKING_RANGE);
        this.a(commandSender, FU, n3 == null ? ym : String.valueOf(n3));
        int n4 = this.uK.j(nPC);
        this.a(commandSender, EZ, n4 < 0 ? xD : this.z((long)n4 * 50L));
        EntityPoseTrait entityPoseTrait = nPC.n(EntityPoseTrait.class);
        this.a(commandSender, FV, entityPoseTrait == null || entityPoseTrait.getPose() == null ? ym : entityPoseTrait.getPose().name().toLowerCase(Locale.ROOT));
        this.a(commandSender, FW, nPC.jn().isNavigating() ? FX : (nPC.jn().iH() ? FY : FZ));
        this.a(commandSender, Ga, String.valueOf(n2));
        if (location != null && location.getWorld() != null) {
            this.a(commandSender, Er, location.getWorld().getName() + Bf + this.a(location));
        }
    }

    private void w(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        Long l2 = this.n(stringArray[2]);
        if (l2 == null) {
            this.a(commandSender, Gb);
            return;
        }
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            this.uA.a(nPC, l2);
            this.a(commandSender, nPC, l2 == 0L ? KX : KY + this.z(l2) + AT);
        });
    }

    private void d(CommandSender commandSender, String[] stringArray) {
        int n2 = this.a(stringArray, 1, 1);
        int n3 = stringArray.length > 1 && this.q(stringArray[1]) != null ? 2 : 1;
        String string = this.b(stringArray, Dd);
        if (string == null && stringArray.length > n3 && !stringArray[n3].startsWith(De)) {
            string = stringArray[n3++];
        }
        EntityType entityType = this.s(string);
        if (string != null && entityType == null) {
            this.a(commandSender, Gc + this.i(string) + Bu);
            return;
        }
        String string2 = this.b(stringArray, Gd);
        if (string2 == null && stringArray.length > n3 && !stringArray[n3].startsWith(De)) {
            string2 = stringArray[n3];
        }
        String string3 = this.normalize(this.b(string2, Ai));
        this.a(this.uJ.hG(), (List<eA> list) -> {
            ArrayList<eA> arrayList = new ArrayList<eA>();
            for (eA eA3 : list) {
                if (entityType != null && eA3.type != entityType) continue;
                arrayList.add(eA3);
            }
            Comparator<eA> comparator = Comparator.comparing(eA2 -> eA2.LQ, String.CASE_INSENSITIVE_ORDER);
            if (string3.equals(Aj) || string3.equals(KC) || string3.equals(KU)) {
                arrayList.sort(comparator.reversed());
            } else if (string3.equals(wr)) {
                arrayList.sort(comparator);
            } else if (string3.equals(Ak) || string3.equals(KV)) {
                arrayList.sort(comparator.reversed());
            } else {
                arrayList.sort(comparator);
            }
            this.a(commandSender, () -> this.a(commandSender, arrayList, n2, KW, null));
        });
    }

    private void f(CommandSender commandSender, NPC nPC, String[] stringArray) {
        ew ew2 = this.uC.g(ww);
        if (!(commandSender instanceof Player)) {
            this.a(commandSender, Ge);
            return;
        }
        this.a((Player)commandSender, false, (Location location) -> this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            Location location2 = nPC.nr();
            if (location2 != null && location2.getWorld() != location.getWorld() && !commandSender.hasPermission(KR) && !this.c(commandSender)) {
                this.a(commandSender, KS);
                return;
            }
            this.a(nPC, (Location)location);
            this.a(commandSender, nPC, KT);
        }));
    }

    private void x(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        boolean bl2;
        boolean bl3 = bl2 = this.a(stringArray, Gf) || this.a(stringArray, Gg) || this.a(stringArray, xu);
        if (commandSender instanceof Player) {
            this.a((Player)commandSender, (eC eC2) -> this.a(nPC, () -> this.a(commandSender, ew2, nPC, stringArray, eC2.LT, eC2.LS, bl2)));
            return;
        }
        if (bl2) {
            this.a(commandSender, Gh);
            return;
        }
        this.a(commandSender, ew2, nPC, stringArray, null, null, false);
    }

    private void a(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray, Location location, Location location2, boolean bl2) {
        eB eB2 = this.a(commandSender, nPC, stringArray, 2, location);
        if (eB2 == null) {
            this.b(commandSender, ew2);
            return;
        }
        Location location3 = eB2.LR;
        if (bl2 && location2 != null) {
            location3.setDirection(location2.toVector().subtract(location3.toVector()));
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        this.b(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            this.a(nPC, location3);
            this.a(commandSender, nPC, KQ + location3.getWorld().getName() + Bf + this.a(location3) + AT);
        });
    }

    private void y(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        Owner owner = nPC.l(Owner.class);
        if (string.equals(wT)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            UUID uUID = owner.getOwnerId();
            this.uI.g(commandSender, this.p(fI.s(nPC) + Gi));
            this.a(commandSender, Gj, uUID == null ? zj : uUID.toString());
            return;
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        if (string.equals(zj)) {
            owner.setOwner((UUID)null);
            this.a(commandSender, nPC, Gk);
            return;
        }
        if (!string.equals(xA) || stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        UUID uUID = null;
        if (stringArray[3].equalsIgnoreCase(yl) && commandSender instanceof Player) {
            uUID = ((Player)commandSender).getUniqueId();
        } else {
            Player player = Bukkit.getPlayerExact((String)stringArray[3]);
            if (player != null) {
                uUID = player.getUniqueId();
            } else {
                try {
                    uUID = UUID.fromString(stringArray[3]);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    this.a(commandSender, Gl);
                    return;
                }
            }
        }
        owner.setOwner(uUID);
        this.a(commandSender, nPC, Gm + uUID + AT);
    }

    private void z(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        if (string.equals(wT)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            Navigator navigator = nPC.jn();
            this.uI.g(commandSender, this.p(fI.s(nPC) + Gn));
            this.a(commandSender, Go, String.valueOf(navigator.isNavigating()));
            this.a(commandSender, Gp, String.valueOf(navigator.iH()));
            Location location2 = navigator.getTargetAsLocation();
            if (location2 != null && location2.getWorld() != null) {
                this.a(commandSender, DB, location2.getWorld().getName() + Bf + this.a(location2));
            }
            this.a(commandSender, Gq, String.valueOf(navigator.iI().jh()));
            return;
        }
        if (string.equals(yi)) {
            this.a(nPC, () -> {
                if (!this.a(commandSender, nPC, ew2, true)) {
                    return;
                }
                nPC.jn().cancelNavigation();
                this.a(commandSender, nPC, KP);
            });
            return;
        }
        if (string.equals(zt)) {
            Boolean bl2;
            Boolean bl3 = bl2 = stringArray.length > 3 ? this.j(stringArray[3]) : null;
            if (stringArray.length > 3 && bl2 == null) {
                this.a(commandSender, Da);
                return;
            }
            this.a(nPC, () -> {
                if (!this.a(commandSender, nPC, ew2, true)) {
                    return;
                }
                Navigator navigator = nPC.jn();
                boolean bl3 = bl2 == null ? !navigator.iH() : bl2;
                navigator.q(bl3);
                this.a(commandSender, nPC, KO + this.n(bl3) + AT);
            });
            return;
        }
        if (string.equals(zu)) {
            Double d2;
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            boolean bl4 = stringArray[3].equalsIgnoreCase(ym);
            Double d3 = d2 = bl4 ? Double.valueOf(1.0) : this.m(stringArray[3]);
            if (d2 == null || !Double.isFinite(d2) || d2 <= 0.0 || d2 > 10.0) {
                this.a(commandSender, Gr);
                return;
            }
            this.a(nPC, () -> {
                if (!this.a(commandSender, nPC, ew2, true)) {
                    return;
                }
                nPC.jn().iI().g(d2.floatValue());
                this.a(commandSender, nPC, bl4 ? KM : KN + d2 + AT);
            });
            return;
        }
        if (string.equals(zr)) {
            if (!(commandSender instanceof Player)) {
                this.a(commandSender, Gs);
                return;
            }
            this.a((Player)commandSender, false, (Location location) -> this.a(commandSender, ew2, nPC, (Location)location));
            return;
        }
        if (string.equals(zs)) {
            if (commandSender instanceof Player) {
                this.a((Player)commandSender, false, (Location location) -> this.a(nPC, () -> {
                    eB eB2 = this.a(commandSender, nPC, stringArray, 3, (Location)location);
                    if (eB2 == null) {
                        this.b(commandSender, ew2);
                        return;
                    }
                    this.a(commandSender, ew2, nPC, eB2.LR);
                }));
                return;
            }
            eB eB2 = this.a(commandSender, nPC, stringArray, 3, null);
            if (eB2 == null) {
                this.b(commandSender, ew2);
                return;
            }
            this.a(commandSender, ew2, nPC, eB2.LR);
            return;
        }
        this.b(commandSender, ew2);
    }

    private void a(CommandSender commandSender, ew ew2, NPC nPC, Location location) {
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            if (!nPC.nv()) {
                this.a(commandSender, KJ);
                return;
            }
            Location location2 = nPC.jw().getLocation();
            if (location2.getWorld() != location.getWorld()) {
                this.a(commandSender, KK);
                return;
            }
            nPC.jn().q(false);
            nPC.jn().setTarget(location);
            this.a(commandSender, nPC, KL + this.a(location) + AT);
        });
    }

    private void aa(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        boolean bl2 = stringArray[2].equalsIgnoreCase(ym);
        String string = stringArray[2].replace('-', '_').toLowerCase(Locale.ROOT);
        if (Gt.equals(string)) {
            string = Gu;
        }
        String string2 = bl2 ? null : string;
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            if (string2 != null && !this.a(new String[]{wA, fI.s(nPC), ""}).contains(string2)) {
                this.a(commandSender, string2 + KE);
                this.uI.g(commandSender, this.prefix() + KF + String.join((CharSequence)KG, this.a(new String[]{wA, fI.s(nPC), ""})));
                return;
            }
            nPC.l(EntityPoseTrait.class).setPoseName(string2);
            nPC.b(NPC$NPCUpdate.PACKET);
            this.a(commandSender, nPC, bl2 ? KH : KI + string2 + AT);
        });
    }

    private void e(CommandSender commandSender, String[] stringArray) {
        Object object;
        if (!(commandSender instanceof Player)) {
            this.a(commandSender, Gv);
            return;
        }
        Player player = (Player)commandSender;
        Location location = player.getLocation();
        Object object2 = this.m(this.b(stringArray, Gw));
        int n2 = 1;
        if (object2 == null && stringArray.length > 1 && !stringArray[1].startsWith(Gx) && (object = this.m(stringArray[1])) != null) {
            object2 = object;
            n2 = 2;
        }
        if (object2 != null && (!Double.isFinite((Double)object2) || (Double)object2 < 0.0)) {
            this.a(commandSender, Gy);
            return;
        }
        object = this.b(stringArray, Dd);
        if (object == null && stringArray.length > n2 && !stringArray[n2].startsWith(De)) {
            object = stringArray[n2++];
        }
        EntityType entityType = this.s((String)object);
        if (object != null && entityType == null) {
            this.a(commandSender, Gc + this.i((String)object) + Bu);
            return;
        }
        String string = this.b(stringArray, Gd);
        if (string == null && stringArray.length > n2 && !stringArray[n2].startsWith(De)) {
            string = stringArray[n2];
        }
        String string2 = this.normalize(this.b(string, Al));
        Object object3 = object2;
        this.a(this.uJ.hG(), arg_0 -> this.a(location, (Double)object3, entityType, string2, commandSender, arg_0));
    }

    private void g(CommandSender commandSender, NPC nPC, String[] stringArray) {
        ew ew2 = this.uC.g(wB);
        this.b(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            String string = fI.s(nPC);
            nPC.j(commandSender);
            this.fS();
            this.uI.g(commandSender, this.prefix() + KA + this.i(string) + KB);
        });
    }

    private void fS() {
        long l2 = this.uR.incrementAndGet();
        NexusCoreAPI.in().a(() -> {
            if (this.uL.isEnabled() && this.uR.get() == l2) {
                this.uL.a(false, null);
            }
        }, 20L);
    }

    private void ab(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        Double d2 = this.m(stringArray[2]);
        Double d3 = this.m(stringArray[3]);
        if (d2 == null || d3 == null || !Double.isFinite(d2) || !Double.isFinite(d3)) {
            this.a(commandSender, Gz);
            return;
        }
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            Location location = nPC.nr();
            if (location == null || location.getWorld() == null) {
                this.a(commandSender, GV);
                return;
            }
            location.setYaw(d2.floatValue());
            location.setPitch((float)Math.max(-90.0, Math.min(90.0, d3)));
            this.a(nPC, location);
            this.a(commandSender, nPC, Ky + d2.floatValue() + Kz + location.getPitch() + AT);
        });
    }

    private void ac(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        Double d2;
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        boolean bl2 = stringArray[2].equalsIgnoreCase(ym);
        Double d3 = d2 = bl2 ? null : this.m(stringArray[2]);
        if (!bl2 && (d2 == null || !Double.isFinite(d2) || d2 <= 0.0 || d2 > 16.0)) {
            this.a(commandSender, GA);
            return;
        }
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            if (nPC.nv() && (!(nPC.jw() instanceof LivingEntity) || ((LivingEntity)nPC.jw()).getAttribute(Attribute.SCALE) == null)) {
                this.a(commandSender, Kv);
                return;
            }
            AttributeTrait attributeTrait = nPC.l(AttributeTrait.class);
            if (bl2) {
                attributeTrait.resetToDefaultValue(Attribute.SCALE);
                this.a(commandSender, nPC, Kw);
            } else {
                attributeTrait.setAttributeValue(Attribute.SCALE, d2);
                this.a(commandSender, nPC, Kx + d2 + AT);
            }
        });
    }

    private void h(CommandSender commandSender, NPC nPC, String[] stringArray) {
        Boolean bl2;
        ew ew2 = this.uC.g(wE);
        Boolean bl3 = bl2 = stringArray.length > 2 ? this.j(stringArray[2]) : null;
        if (stringArray.length > 2 && bl2 == null) {
            this.a(commandSender, Da);
            return;
        }
        this.b(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            EntityType entityType = nPC.l(MobType.class).getType();
            if (entityType != EntityType.PLAYER) {
                this.a(commandSender, Kt);
                return;
            }
            boolean bl3 = bl2 == null ? nPC.nw() : bl2.booleanValue();
            nPC.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, !bl3);
            nPC.mU().c(NPC$Metadata.REMOVE_FROM_TABLIST, !bl3);
            if (nPC.nv()) {
                lc.addOrRemoveFromPlayerList(nPC.jw(), !bl3);
            }
            this.a(commandSender, nPC, Ku + this.n(bl3) + AT);
        });
    }

    private void ad(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = stringArray[2];
        this.b(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            EntityType entityType = nPC.l(MobType.class).getType();
            if (entityType != EntityType.PLAYER && !entityType.name().equals(Km)) {
                this.a(commandSender, Kn);
                return;
            }
            if (string.equalsIgnoreCase(zF)) {
                this.ae(commandSender, ew2, nPC, stringArray);
                return;
            }
            MirrorTrait mirrorTrait = nPC.l(MirrorTrait.class);
            SkinTrait skinTrait = nPC.l(SkinTrait.class);
            if (string.equalsIgnoreCase(zD)) {
                if (!mirrorTrait.isEnabled()) {
                    mirrorTrait.setEnabled(true);
                }
                this.a(commandSender, nPC, Ko);
            } else if (string.equalsIgnoreCase(xi)) {
                if (mirrorTrait.isEnabled()) {
                    mirrorTrait.setEnabled(false);
                }
                skinTrait.clearTexture();
                this.uK.k(nPC);
                this.a(commandSender, nPC, Kp);
            } else if (string.equalsIgnoreCase(zE)) {
                String string2 = skinTrait.getSkinName();
                if (string2 == null || string2.trim().isEmpty()) {
                    this.a(commandSender, Kq);
                    return;
                }
                if (mirrorTrait.isEnabled()) {
                    mirrorTrait.setEnabled(false);
                }
                skinTrait.setSkinName(string2, true);
                this.a(commandSender, nPC, Kr);
            } else {
                if (mirrorTrait.isEnabled()) {
                    mirrorTrait.setEnabled(false);
                }
                skinTrait.setSkinName(string, true);
                this.a(commandSender, nPC, Ks + this.i(string) + AT);
            }
        });
    }

    private void ae(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        Boolean bl2;
        if (stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        SkinLayers skinLayers = nPC.l(SkinLayers.class);
        String string = this.normalize(stringArray[3]);
        if (string.equals(wT)) {
            this.uI.g(commandSender, this.p(fI.s(nPC) + GB));
            this.a(commandSender, GC, String.valueOf(skinLayers.isVisible(jo.CAPE)));
            this.a(commandSender, GD, String.valueOf(skinLayers.isVisible(jo.HAT)));
            this.a(commandSender, GE, String.valueOf(skinLayers.isVisible(jo.JACKET)));
            this.a(commandSender, GF, String.valueOf(skinLayers.isVisible(jo.LEFT_SLEEVE) && skinLayers.isVisible(jo.RIGHT_SLEEVE)));
            this.a(commandSender, GG, String.valueOf(skinLayers.isVisible(jo.LEFT_PANTS) && skinLayers.isVisible(jo.RIGHT_PANTS)));
            return;
        }
        Boolean bl3 = bl2 = stringArray.length > 4 ? this.j(stringArray[4]) : null;
        if (stringArray.length > 4 && bl2 == null) {
            this.a(commandSender, Da);
            return;
        }
        if (bl2 == null) {
            if (string.equals(zG)) {
                bl2 = !skinLayers.isVisible(jo.CAPE) || !skinLayers.isVisible(jo.HAT) || !skinLayers.isVisible(jo.JACKET) || !skinLayers.isVisible(jo.LEFT_SLEEVE) || !skinLayers.isVisible(jo.RIGHT_SLEEVE) || !skinLayers.isVisible(jo.LEFT_PANTS) || !skinLayers.isVisible(jo.RIGHT_PANTS);
            } else if (string.equals(zH)) {
                bl2 = !skinLayers.isVisible(jo.CAPE);
            } else if (string.equals(zI)) {
                bl2 = !skinLayers.isVisible(jo.HAT);
            } else if (string.equals(zJ)) {
                bl2 = !skinLayers.isVisible(jo.JACKET);
            } else if (string.equals(zK)) {
                bl2 = !skinLayers.isVisible(jo.LEFT_SLEEVE) || !skinLayers.isVisible(jo.RIGHT_SLEEVE);
            } else if (string.equals(zL)) {
                bl2 = !skinLayers.isVisible(jo.LEFT_PANTS) || !skinLayers.isVisible(jo.RIGHT_PANTS);
            }
        }
        if (bl2 == null) {
            this.a(commandSender, GH + this.i(stringArray[3]) + Bu);
            return;
        }
        if (string.equals(zG)) {
            if (bl2.booleanValue()) {
                skinLayers.show();
            } else {
                skinLayers.hide();
            }
        } else if (string.equals(zH)) {
            skinLayers.setVisible(jo.CAPE, bl2);
        } else if (string.equals(zI)) {
            skinLayers.setVisible(jo.HAT, bl2);
        } else if (string.equals(zJ)) {
            skinLayers.setVisible(jo.JACKET, bl2);
        } else if (string.equals(zK)) {
            skinLayers.setVisible(jo.LEFT_SLEEVE, bl2);
            skinLayers.setVisible(jo.RIGHT_SLEEVE, bl2);
        } else if (string.equals(zL)) {
            skinLayers.setVisible(jo.LEFT_PANTS, bl2);
            skinLayers.setVisible(jo.RIGHT_PANTS, bl2);
        } else {
            this.a(commandSender, GH + this.i(stringArray[3]) + Bu);
            return;
        }
        this.a(commandSender, nPC, string + GI + this.n(bl2) + AT);
    }

    private void af(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        if (!this.a(commandSender, nPC, ew2, !string.equals(wT))) {
            return;
        }
        if (string.equals(wT)) {
            this.uI.g(commandSender, this.p(fI.s(nPC) + GJ));
            this.a(commandSender, Fp, String.valueOf(nPC.mU().a(NPC$Metadata.SILENT, false)));
            this.a(commandSender, GK, this.v((String)nPC.mU().a(NPC$Metadata.AMBIENT_SOUND)));
            this.a(commandSender, GL, this.v((String)nPC.mU().a(NPC$Metadata.HURT_SOUND)));
            this.a(commandSender, GM, this.v((String)nPC.mU().a(NPC$Metadata.DEATH_SOUND)));
            return;
        }
        if (string.equals(yz)) {
            nPC.mU().c(NPC$Metadata.AMBIENT_SOUND);
            nPC.mU().c(NPC$Metadata.HURT_SOUND);
            nPC.mU().c(NPC$Metadata.DEATH_SOUND);
            nPC.mU().c(NPC$Metadata.SILENT);
            this.a(commandSender, nPC, GN);
            return;
        }
        if (string.equals(zg)) {
            Boolean bl2;
            Boolean bl3 = bl2 = stringArray.length > 3 ? this.j(stringArray[3]) : null;
            if (stringArray.length > 3 && bl2 == null) {
                this.a(commandSender, Da);
                return;
            }
            boolean bl4 = nPC.mU().a(NPC$Metadata.SILENT, false);
            boolean bl5 = bl2 == null ? !bl4 : bl2;
            nPC.mU().c(NPC$Metadata.SILENT, bl5);
            this.a(commandSender, nPC, GO + (bl5 ? GP : GQ));
            return;
        }
        NPC$Metadata nPC$Metadata = this.u(string);
        if (nPC$Metadata == null || stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        String string2 = this.normalize(stringArray[3]);
        if (string2.equals(ym)) {
            nPC.mU().c(nPC$Metadata);
        } else if (string2.equals(zn)) {
            nPC.mU().c(nPC$Metadata, "");
        } else {
            if (!string2.matches(GR)) {
                this.a(commandSender, GS);
                return;
            }
            nPC.mU().c(nPC$Metadata, string2);
            nPC.mU().c(NPC$Metadata.SILENT, false);
        }
        String string3 = Character.toUpperCase(string.charAt(0)) + string.substring(1);
        this.a(commandSender, nPC, string3 + GT + this.v((String)nPC.mU().a(nPC$Metadata)) + AT);
    }

    private void i(CommandSender commandSender, NPC nPC, String[] stringArray) {
        ew ew2 = this.uC.g(wJ);
        if (!(commandSender instanceof Player)) {
            this.a(commandSender, GU);
            return;
        }
        Player player = (Player)commandSender;
        if (!this.a(commandSender, nPC, ew2, false)) {
            return;
        }
        Location location = nPC.nr();
        if (location == null || location.getWorld() == null) {
            this.a(commandSender, GV);
            return;
        }
        Location location2 = location.clone();
        NexusCoreAPI.in().a((Entity)player, () -> {
            SpigotUtil.b((Entity)player, location2, PlayerTeleportEvent.TeleportCause.COMMAND);
            this.a(commandSender, nPC, Kl);
        });
    }

    private void j(CommandSender commandSender, NPC nPC, String[] stringArray) {
        Boolean bl2;
        ew ew2 = this.uC.g(wK);
        Boolean bl3 = bl2 = stringArray.length > 2 ? this.j(stringArray[2]) : null;
        if (stringArray.length > 2 && bl2 == null) {
            this.a(commandSender, Da);
            return;
        }
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            LookClose lookClose = nPC.l(LookClose.class);
            boolean bl3 = bl2 == null ? !lookClose.isEnabled() : bl2;
            lookClose.lookClose(bl3);
            this.a(commandSender, nPC, Kk + this.n(bl3) + AT);
        });
    }

    private void ag(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        Double d2;
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        boolean bl2 = stringArray[2].equalsIgnoreCase(ym);
        Double d3 = d2 = bl2 ? null : this.m(stringArray[2]);
        if (!(bl2 || d2 != null && Double.isFinite(d2) && !(d2 < 0.0))) {
            this.a(commandSender, GW);
            return;
        }
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            LookClose lookClose = nPC.l(LookClose.class);
            double d3 = bl2 ? gw.DEFAULT_LOOK_CLOSE_RANGE.asDouble() : d2.doubleValue();
            lookClose.setRange(d3);
            this.a(commandSender, nPC, bl2 ? Kh + uw.format(d3) + Ki : Kj + uw.format(d3) + AT);
        });
    }

    private void ah(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        EntityType entityType = this.s(stringArray[2]);
        if (entityType == null) {
            this.a(commandSender, Gc + this.i(stringArray[2]) + Bu);
            return;
        }
        this.b(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            try {
                boolean bl2;
                if (nPC.mU().b(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS)) {
                    this.a(commandSender, Kc);
                    return;
                }
                Location location = nPC.l(CurrentLocation.class).getLocation();
                boolean bl3 = bl2 = nPC.jw() != null;
                if (bl2 && !nPC.a(DespawnReason.PENDING_RESPAWN)) {
                    this.a(commandSender, Kd);
                    return;
                }
                Runnable runnable = () -> {
                    try {
                        nPC.c(entityType);
                        this.uJ.q(nPC);
                        if (entityType != EntityType.PLAYER) {
                            nPC.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, true);
                            nPC.mU().c(NPC$Metadata.REMOVE_FROM_TABLIST, true);
                            MirrorTrait mirrorTrait = nPC.n(MirrorTrait.class);
                            if (mirrorTrait != null && mirrorTrait.isEnabled()) {
                                mirrorTrait.setEnabled(false);
                            }
                        }
                        if (!bl2 || location == null || location.getWorld() == null) {
                            this.a(commandSender, nPC, Kf + entityType.name().toLowerCase(Locale.ROOT) + AT);
                            return;
                        }
                        if (!nPC.a(location, SpawnReason.RESPAWN, (Entity entity) -> this.a(commandSender, nPC, Kf + entityType.name().toLowerCase(Locale.ROOT) + AT))) {
                            this.a(commandSender, Kg);
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        this.a(commandSender, Ke);
                    }
                };
                if (bl2 && location != null && location.getWorld() != null) {
                    NexusCoreAPI.in().a(location, runnable, 1L);
                } else {
                    runnable.run();
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.a(commandSender, Ke);
            }
        });
    }

    private void ai(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        if (string.equals(yh)) {
            this.ak(commandSender, ew2, nPC, stringArray);
            return;
        }
        if (string.equals(zO)) {
            this.aj(commandSender, ew2, nPC, stringArray);
            return;
        }
        if (!(string.equals(zG) || string.equals(zM) || string.equals(zN))) {
            this.a(commandSender, GX);
            return;
        }
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            PlayerFilter playerFilter = nPC.l(PlayerFilter.class);
            if (string.equals(zG)) {
                playerFilter.clear();
                playerFilter.setDenylist();
            } else if (string.equals(zM)) {
                playerFilter.clear();
                playerFilter.setAllowlist();
                playerFilter.addPermission(this.x(fI.s(nPC)));
            } else {
                LinkedHashSet<UUID> linkedHashSet = playerFilter.getPlayerUUIDs() == null ? Collections.emptySet() : new LinkedHashSet<UUID>(playerFilter.getPlayerUUIDs());
                playerFilter.clear();
                playerFilter.setPlayers(linkedHashSet);
                playerFilter.setAllowlist();
            }
            playerFilter.recalculate();
            nPC.mU().f(FT, string);
            this.a(commandSender, nPC, Kb + string + AT);
        });
    }

    private void aj(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[3]);
        if (string.equals(vV)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            PlayerFilter playerFilter = nPC.l(PlayerFilter.class);
            this.uI.g(commandSender, this.p(fI.s(nPC) + GY));
            if (playerFilter.getPermissions().isEmpty()) {
                this.uI.g(commandSender, GZ);
            } else {
                for (String string2 : playerFilter.getPermissions()) {
                    this.uI.g(commandSender, CK + this.i(string2));
                }
            }
            return;
        }
        if (!string.equals(xz) && !string.equals(wB) || stringArray.length < 5) {
            this.b(commandSender, ew2);
            return;
        }
        String string3 = stringArray[4].trim().toLowerCase(Locale.ROOT);
        if (!string3.matches(Ha)) {
            this.a(commandSender, Hb);
            return;
        }
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            PlayerFilter playerFilter = nPC.l(PlayerFilter.class);
            playerFilter.setAllowlist();
            if (string.equals(xz)) {
                playerFilter.addPermission(string3);
            } else {
                playerFilter.removePermission(string3);
            }
            playerFilter.recalculate();
            nPC.mU().f(FT, zM);
            this.a(commandSender, nPC, JY + this.i(string3) + Bf + (string.equals(xz) ? JZ : Ka));
        });
    }

    private void ak(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 4) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[3]);
        if (string.equals(vV)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            PlayerFilter playerFilter = nPC.l(PlayerFilter.class);
            this.uI.g(commandSender, this.p(fI.s(nPC) + Hc));
            Set<UUID> set = playerFilter.getPlayerUUIDs();
            if (set == null || set.isEmpty()) {
                this.uI.g(commandSender, Hd);
            } else {
                for (UUID uUID : set) {
                    OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer((UUID)uUID);
                    String string2 = offlinePlayer.getName();
                    this.uI.g(commandSender, CK + this.i(string2 == null ? uUID.toString() : string2) + He + uUID + Hf);
                }
            }
            return;
        }
        if (!string.equals(xz) && !string.equals(wB) || stringArray.length < 5) {
            this.b(commandSender, ew2);
            return;
        }
        OfflinePlayer offlinePlayer = this.o(stringArray[4]);
        if (offlinePlayer == null) {
            this.a(commandSender, Hg + this.i(stringArray[4]) + Bu);
            return;
        }
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            PlayerFilter playerFilter = nPC.l(PlayerFilter.class);
            playerFilter.setAllowlist();
            if (string.equals(xz)) {
                playerFilter.addPlayer(offlinePlayer.getUniqueId());
            } else {
                playerFilter.removePlayer(offlinePlayer.getUniqueId());
            }
            playerFilter.recalculate();
            nPC.mU().f(FT, zN);
            this.a(commandSender, nPC, JU + this.i(offlinePlayer.getName() == null ? offlinePlayer.getUniqueId().toString() : offlinePlayer.getName()) + Bf + (string.equals(xz) ? JV : JW) + JX);
        });
    }

    private void al(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        Integer n2;
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        if (stringArray[2].equalsIgnoreCase(ym)) {
            n2 = null;
        } else if (stringArray[2].equalsIgnoreCase(zS)) {
            n2 = Integer.MAX_VALUE;
        } else if (stringArray[2].equalsIgnoreCase(zT)) {
            n2 = 0;
        } else {
            n2 = this.q(stringArray[2]);
            if (n2 == null || n2 < 0) {
                this.a(commandSender, Hh);
                return;
            }
        }
        Integer n3 = n2;
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            if (n3 == null) {
                nPC.mU().c(NPC$Metadata.TRACKING_RANGE);
            } else {
                nPC.mU().c(NPC$Metadata.TRACKING_RANGE, n3);
            }
            nPC.b(NPC$NPCUpdate.PACKET);
            this.a(commandSender, nPC, JR + (n3 == null ? ym : (n3 == Integer.MAX_VALUE ? JS : (n3 == 0 ? JT : n3.toString()))) + AT);
        });
    }

    private void am(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        ks ks2;
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        Waypoints waypoints = nPC.l(Waypoints.class);
        ks ks3 = ks2 = waypoints.getCurrentProvider() instanceof ks ? (ks)waypoints.getCurrentProvider() : null;
        if (string.equals(wT)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            this.uI.g(commandSender, this.p(fI.s(nPC) + Hi));
            this.a(commandSender, DA, String.valueOf(ks2 != null));
            if (ks2 != null) {
                this.a(commandSender, Hj, String.valueOf(ks2.sn()));
                this.a(commandSender, Hk, String.valueOf(ks2.so()));
                this.a(commandSender, Ew, ks2.sk() < 0 ? ym : this.z((long)ks2.sk() * 50L));
                this.a(commandSender, FW, String.valueOf(ks2.sp()));
                this.a(commandSender, Gp, String.valueOf(ks2.iH()));
                this.a(commandSender, Hl, String.valueOf(ks2.sl().size()));
            }
            return;
        }
        if (!this.a(commandSender, nPC, ew2, true)) {
            return;
        }
        if (string.equals(yo)) {
            if (ks2 == null) {
                if (!waypoints.setWaypointProvider(wQ)) {
                    this.a(commandSender, Hm);
                    return;
                }
                ks2 = (ks)waypoints.getCurrentProvider();
            }
            if (stringArray.length > 3) {
                Integer n2;
                Integer n3 = this.q(stringArray[3]);
                Integer n4 = n2 = stringArray.length > 4 ? this.q(stringArray[4]) : Integer.valueOf(ks2.so());
                if (!this.a(n3, n2)) {
                    this.a(commandSender, Hn);
                    return;
                }
                ks2.s(n3, n2);
            }
            ks2.q(false);
            this.a(commandSender, nPC, Ho);
            return;
        }
        if (string.equals(yp)) {
            if (ks2 != null) {
                nPC.jn().cancelNavigation();
                waypoints.setWaypointProvider(zw);
            }
            this.a(commandSender, nPC, Hp);
            return;
        }
        if (ks2 == null) {
            this.a(commandSender, Hq + fI.s(nPC) + Hr);
            return;
        }
        if (string.equals(zy)) {
            Integer n5;
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            Integer n6 = this.q(stringArray[3]);
            Integer n7 = n5 = stringArray.length > 4 ? this.q(stringArray[4]) : Integer.valueOf(ks2.so());
            if (!this.a(n6, n5)) {
                this.a(commandSender, Hn);
                return;
            }
            ks2.s(n6, n5);
            this.a(commandSender, nPC, Hs + n6 + Ht + n5 + AT);
            return;
        }
        if (string.equals(yM)) {
            Long l2;
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            boolean bl2 = stringArray[3].equalsIgnoreCase(ym);
            Long l3 = l2 = bl2 ? Long.valueOf(-1L) : this.n(stringArray[3]);
            if (l2 == null || !bl2 && l2 <= 0L || l2 > 107374182350L) {
                this.a(commandSender, Hu);
                return;
            }
            int n8 = bl2 ? -1 : (int)Math.max(1L, (l2 + 49L) / 50L);
            ks2.setDelay(n8);
            this.a(commandSender, nPC, bl2 ? Hv : Hw + this.z((long)n8 * 50L) + AT);
            return;
        }
        if (string.equals(yS) || string.equals(zt)) {
            Boolean bl3;
            Boolean bl4 = bl3 = stringArray.length > 3 ? this.j(stringArray[3]) : null;
            if (stringArray.length > 3 && bl3 == null) {
                this.a(commandSender, Da);
                return;
            }
            if (string.equals(yS)) {
                boolean bl5 = bl3 == null ? !ks2.sp() : bl3;
                ks2.v(bl5);
                this.a(commandSender, nPC, Hx + this.n(bl5) + AT);
            } else {
                boolean bl6 = bl3 == null ? !ks2.iH() : bl3;
                ks2.q(bl6);
                this.a(commandSender, nPC, Hy + this.n(bl6) + AT);
            }
            return;
        }
        if (string.equals(wc)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            String string2 = this.normalize(stringArray[3]);
            if (string2.equals(vV)) {
                this.uI.g(commandSender, this.p(fI.s(nPC) + Hz));
                int n9 = 0;
                for (Location location2 : ks2.sl()) {
                    this.uI.g(commandSender, vB + ++n9 + vC + this.i(location2.getWorld() == null ? Et : location2.getWorld().getName() + Bf + this.a(location2)));
                }
                if (n9 == 0) {
                    this.uI.g(commandSender, HA);
                }
                return;
            }
            if (string2.equals(xB)) {
                ArrayList<Location> arrayList = new ArrayList<Location>(ks2.sl());
                ks2.n(arrayList);
                this.a(commandSender, nPC, HB + arrayList.size() + HC);
                return;
            }
            if (string2.equals(zA)) {
                if (!(commandSender instanceof Player)) {
                    this.a(commandSender, HD);
                    return;
                }
                this.a((Player)commandSender, false, (Location location) -> this.a(nPC, () -> {
                    Waypoints waypoints = nPC.l(Waypoints.class);
                    if (!(waypoints.getCurrentProvider() instanceof ks)) {
                        this.a(commandSender, JP);
                        return;
                    }
                    ((ks)waypoints.getCurrentProvider()).s((Location)location);
                    this.a(commandSender, nPC, JQ + this.a((Location)location) + AT);
                }));
                return;
            }
        }
        this.b(commandSender, ew2);
    }

    private void an(CommandSender commandSender, ew ew2, NPC nPC, String[] stringArray) {
        if (stringArray.length < 3) {
            this.b(commandSender, ew2);
            return;
        }
        String string = this.normalize(stringArray[2]);
        if (string.equals(vV)) {
            if (!this.a(commandSender, nPC, ew2, false)) {
                return;
            }
            Waypoints waypoints = nPC.l(Waypoints.class);
            kx kx2 = waypoints.getCurrentProvider();
            this.uI.g(commandSender, this.p(fI.s(nPC) + HE));
            this.a(commandSender, HF, waypoints.getCurrentProviderName());
            this.a(commandSender, Gp, String.valueOf(kx2 != null && kx2.iH()));
            if (!(kx2 instanceof ky)) {
                this.uI.g(commandSender, HG);
                return;
            }
            int n2 = 0;
            for (kv kv2 : ((ky)kx2).rO()) {
                Location location2 = kv2.getLocation();
                this.uI.g(commandSender, vB + ++n2 + vC + this.i(location2.getWorld() == null ? Et : location2.getWorld().getName() + Bf + this.a(location2)));
            }
            if (n2 == 0) {
                this.uI.g(commandSender, HH);
            }
            return;
        }
        if (string.equals(zv)) {
            if (stringArray.length < 4) {
                this.b(commandSender, ew2);
                return;
            }
            String string2 = this.normalize(stringArray[3]);
            this.a(nPC, () -> {
                if (!this.a(commandSender, nPC, ew2, true)) {
                    return;
                }
                if (!nPC.l(Waypoints.class).setWaypointProvider(string2)) {
                    this.a(commandSender, JN + this.i(stringArray[3]) + Bu);
                    return;
                }
                this.a(commandSender, nPC, JO + string2 + AT);
            });
            return;
        }
        if (string.equals(zt)) {
            Boolean bl2;
            Boolean bl3 = bl2 = stringArray.length > 3 ? this.j(stringArray[3]) : null;
            if (stringArray.length > 3 && bl2 == null) {
                this.a(commandSender, Da);
                return;
            }
            this.a(nPC, () -> {
                if (!this.a(commandSender, nPC, ew2, true)) {
                    return;
                }
                kx kx2 = nPC.l(Waypoints.class).getCurrentProvider();
                if (kx2 == null) {
                    this.a(commandSender, JL);
                    return;
                }
                boolean bl3 = bl2 == null ? !kx2.iH() : bl2;
                kx2.q(bl3);
                this.a(commandSender, nPC, JM + this.n(bl3) + AT);
            });
            return;
        }
        if (string.equals(xz)) {
            Integer n3 = this.q(this.b(stringArray, HI));
            if (stringArray.length > 3 && stringArray[3].equalsIgnoreCase(zr)) {
                if (!(commandSender instanceof Player)) {
                    this.a(commandSender, HJ);
                    return;
                }
                this.a((Player)commandSender, false, (Location location) -> this.a(commandSender, ew2, nPC, (Location)location, n3));
                return;
            }
            eB eB2 = this.a(commandSender, nPC, stringArray, 3);
            if (eB2 == null) {
                this.b(commandSender, ew2);
                return;
            }
            this.a(commandSender, ew2, nPC, eB2.LR, n3);
            return;
        }
        if (string.equals(xB)) {
            this.a(nPC, () -> {
                if (!this.a(commandSender, nPC, ew2, true)) {
                    return;
                }
                List<kv> list = this.a(nPC);
                if (list == null) {
                    this.a(commandSender, JJ);
                    return;
                }
                int n2 = list.size();
                list.clear();
                nPC.jn().cancelNavigation();
                this.a(commandSender, nPC, HB + n2 + JK);
            });
            return;
        }
        if (string.equals(wB) && stringArray.length >= 4) {
            Integer n4 = this.q(stringArray[3]);
            if (n4 == null || n4 < 1) {
                this.a(commandSender, HK);
                return;
            }
            this.a(nPC, () -> {
                if (!this.a(commandSender, nPC, ew2, true)) {
                    return;
                }
                List<kv> list = this.a(nPC);
                if (list == null) {
                    this.a(commandSender, JH);
                    return;
                }
                if (n4 > list.size()) {
                    this.a(commandSender, JI + list.size() + AT);
                    return;
                }
                list.remove(n4 - 1);
                this.a(commandSender, nPC, JF + n4 + Dv);
            });
            return;
        }
        this.b(commandSender, ew2);
    }

    void a(CommandSender commandSender, String string, List<NPC> list) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = Math.min(list.size(), 5);
        for (int i2 = 0; i2 < n2; ++i2) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(FA);
            }
            NPC nPC = list.get(i2);
            stringBuilder.append(fI.s(nPC));
        }
        this.a(commandSender, Ch + this.i(string) + HL + stringBuilder + HM);
    }

    void a(CommandSender commandSender, String string) {
        this.uI.a(commandSender, string);
    }

    void b(CommandSender commandSender, ew ew2) {
        this.uI.d(commandSender, this.l(ew2.fP()), ew2.fM());
    }

    String i(String string) {
        String string2 = ChatColor.stripColor((String)(string == null ? "" : string));
        return string2 == null ? "" : string2.replace(HN, "").replace(HO, "");
    }

    private List<String> fT() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Attribute attribute : Attribute.values()) {
            arrayList.add(attribute.getKey().toString());
        }
        arrayList.add(ym);
        return arrayList;
    }

    private List<String> fU() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (EntityType entityType : EntityType.values()) {
            if (entityType == EntityType.UNKNOWN) continue;
            arrayList.add(entityType.name().toLowerCase(Locale.ROOT));
        }
        return arrayList;
    }

    private List<String> a(String[] stringArray) {
        fJ fJ2;
        NPC nPC;
        EntityType entityType = EntityType.PLAYER;
        if (stringArray.length > 1 && (nPC = (fJ2 = this.uJ.bi(stringArray[1])).hN()) != null) {
            MobType mobType = nPC.n(MobType.class);
            entityType = mobType == null ? EntityType.PLAYER : mobType.getType();
        }
        return fB.b(entityType);
    }

    private List<String> fV() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (World world : Bukkit.getWorlds()) {
            arrayList.add(world.getName());
        }
        return arrayList;
    }

    private Boolean j(String string) {
        if (string == null) {
            return null;
        }
        if (string.equalsIgnoreCase(zC) || string.equalsIgnoreCase(HP) || string.equalsIgnoreCase(HQ) || string.equalsIgnoreCase(HR)) {
            return Boolean.TRUE;
        }
        if (string.equalsIgnoreCase(xQ) || string.equalsIgnoreCase(HS) || string.equalsIgnoreCase(xD) || string.equalsIgnoreCase(HT)) {
            return Boolean.FALSE;
        }
        return null;
    }

    private boolean k(String string) {
        String string2 = string.toLowerCase(Locale.ROOT).replace(Bf, "");
        return string2.contains(HU) || string2.contains(HV);
    }

    private boolean b(CommandSender commandSender, String string) {
        if (string == null || string.trim().isEmpty()) {
            this.a(commandSender, HW);
            return false;
        }
        if (string.length() > 512) {
            this.a(commandSender, HX);
            return false;
        }
        if (this.k(string)) {
            this.a(commandSender, HY);
            return false;
        }
        return true;
    }

    private boolean c(CommandSender commandSender, String string) {
        if (string == null || string.trim().isEmpty()) {
            this.a(commandSender, HZ);
            return false;
        }
        if (string.length() > 512) {
            this.a(commandSender, Ia);
            return false;
        }
        if (this.k(string)) {
            this.a(commandSender, Ib);
            return false;
        }
        return true;
    }

    private String a(Location location) {
        return uw.format(location.getX()) + Bf + uw.format(location.getY()) + Bf + uw.format(location.getZ());
    }

    private String a(Double d2, String string) {
        return d2 == null ? string : uw.format(d2);
    }

    private String a(float f2, String string) {
        return f2 < 0.0f ? string : uw.format(f2);
    }

    private Location a(CommandSender commandSender, String[] stringArray, World world, int n2) {
        String[] stringArray2;
        Location location;
        Location location2 = commandSender instanceof Player ? ((Player)commandSender).getLocation().clone() : null;
        int n3 = this.a(stringArray, Ic, Id);
        if (n3 < 0) {
            if (stringArray.length >= n2 + 4) {
                World world2 = Bukkit.getWorld((String)stringArray[n2]);
                if (world2 == null) {
                    return null;
                }
                Location location3 = location2 == null ? new Location(world2, 0.0, 0.0, 0.0) : location2;
                Double d2 = this.a(stringArray[n2 + 1], location3.getX());
                Double d3 = this.a(stringArray[n2 + 2], location3.getY());
                Double d4 = this.a(stringArray[n2 + 3], location3.getZ());
                if (d2 == null || d3 == null || d4 == null) {
                    return null;
                }
                return new Location(world2, d2.doubleValue(), d3.doubleValue(), d4.doubleValue(), location3.getYaw(), location3.getPitch());
            }
            if (location2 != null && world != null) {
                location2.setWorld(world);
            }
            return location2;
        }
        if (n3 + 1 >= stringArray.length) {
            return null;
        }
        World world3 = world != null ? world : (location2 == null ? null : location2.getWorld());
        Location location4 = location = location2 == null ? new Location(world3, 0.0, 0.0, 0.0) : location2;
        if (stringArray[n3 + 1].contains(Ie) || stringArray[n3 + 1].contains(AY)) {
            stringArray2 = stringArray[n3 + 1].split(If);
        } else if (n3 + 3 < stringArray.length) {
            stringArray2 = new String[]{stringArray[n3 + 1], stringArray[n3 + 2], stringArray[n3 + 3]};
        } else {
            return null;
        }
        if (stringArray2.length != 3) {
            return null;
        }
        Double d5 = this.a(stringArray2[0], location.getX());
        Double d6 = this.a(stringArray2[1], location.getY());
        Double d7 = this.a(stringArray2[2], location.getZ());
        if (d5 == null || d6 == null || d7 == null) {
            return null;
        }
        return new Location(world3, d5.doubleValue(), d6.doubleValue(), d7.doubleValue(), location.getYaw(), location.getPitch());
    }

    private Double a(String string, double d2) {
        if (string.startsWith(xr)) {
            if (string.length() == 1) {
                return d2;
            }
            Double d3 = this.m(string.substring(1));
            return d3 == null ? null : Double.valueOf(d2 + d3);
        }
        return this.m(string);
    }

    private String b(String string, String string2) {
        return string == null ? string2 : string;
    }

    private String l(String string) {
        return string;
    }

    private Double m(String string) {
        if (string == null) {
            return null;
        }
        try {
            return Double.valueOf(string);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private Long n(String string) {
        long l2;
        if (string.equalsIgnoreCase(xD) || string.equals(xl)) {
            return 0L;
        }
        Matcher matcher = ux.matcher(string);
        if (!matcher.matches()) {
            return null;
        }
        try {
            l2 = Long.parseLong(matcher.group(1));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        String string2 = matcher.group(2).toLowerCase(Locale.ROOT);
        long l3 = string2.equals(Ig) ? 1L : (string2.equals(Ih) ? 1000L : (string2.equals(Ii) || string2.equals(Ij) ? 60000L : (string2.equals(Ik) ? 3600000L : 86400000L)));
        if (l2 > Long.MAX_VALUE / l3) {
            return null;
        }
        return l2 * l3;
    }

    private String a(Equipment$EquipmentSlot equipment$EquipmentSlot) {
        switch (equipment$EquipmentSlot) {
            case HAND: {
                return Il;
            }
            case OFF_HAND: {
                return Im;
            }
            case HELMET: {
                return In;
            }
            case CHESTPLATE: {
                return Io;
            }
            case LEGGINGS: {
                return Ip;
            }
            case BOOTS: {
                return Iq;
            }
            case BODY: {
                return Ad;
            }
            case SADDLE: {
                return Ae;
            }
        }
        return equipment$EquipmentSlot.name().toLowerCase(Locale.ROOT);
    }

    private String a(String[] stringArray, int n2) {
        for (int i2 = n2; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].startsWith(De)) {
                if (stringArray[i2].contains(Ir) || stringArray[i2].equalsIgnoreCase(Gf) || stringArray[i2].equalsIgnoreCase(Gg)) continue;
                ++i2;
                continue;
            }
            return stringArray[i2];
        }
        return null;
    }

    private String z(long l2) {
        if (l2 <= 0L) {
            return xD;
        }
        if (l2 % 3600000L == 0L) {
            return l2 / 3600000L + Ik;
        }
        if (l2 % 60000L == 0L) {
            return l2 / 60000L + Ij;
        }
        if (l2 % 1000L == 0L) {
            return l2 / 1000L + Ih;
        }
        return l2 + Ig;
    }

    private OfflinePlayer o(String string) {
        Player player = Bukkit.getPlayerExact((String)string);
        if (player != null) {
            return player;
        }
        try {
            return Bukkit.getOfflinePlayer((UUID)UUID.fromString(string));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            for (OfflinePlayer offlinePlayer : Bukkit.getOfflinePlayers()) {
                if (offlinePlayer.getName() == null || !offlinePlayer.getName().equalsIgnoreCase(string)) continue;
                return offlinePlayer;
            }
            return null;
        }
    }

    private boolean a(String[] stringArray, String string) {
        for (String string2 : stringArray) {
            if (!string2.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    private String p(String string) {
        return this.uI.p(this.i(string));
    }

    private void a(CommandSender commandSender, String string, String string2) {
        this.uI.c(commandSender, string, this.i(string2));
    }

    private Integer q(String string) {
        if (string == null) {
            return null;
        }
        try {
            return Integer.valueOf(string);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private boolean c(String string, String string2) {
        if (!string.equals(Is) && !string.equals(It)) {
            return false;
        }
        String string3 = string2.startsWith(FC) ? string2.substring(1) : string2;
        String string4 = string3.trim().split(Iu)[0].toLowerCase(Locale.ROOT);
        int n2 = string4.indexOf(58);
        if (n2 >= 0) {
            string4 = string4.substring(n2 + 1);
        }
        return string4.equals(Iv) || string4.equals(Iw) || string4.equals(yi) || string4.equals(uY) || string4.equals(Ix);
    }

    private String b(String[] stringArray, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = n2; i2 < stringArray.length; ++i2) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(stringArray[i2]);
        }
        return stringBuilder.toString();
    }

    private List<kv> a(NPC nPC) {
        kx kx2 = nPC.l(Waypoints.class).getCurrentProvider();
        if (!(kx2 instanceof kl)) {
            return null;
        }
        return (List)((kl)kx2).rO();
    }

    private void a(NPC nPC, Location location) {
        nPC.l(CurrentLocation.class).setLocation(location);
        if (nPC.nv()) {
            nPC.a(location, PlayerTeleportEvent.TeleportCause.COMMAND);
        }
    }

    private String normalize(String string) {
        return string.toLowerCase(Locale.ROOT).replace('-', '_');
    }

    private String b(String[] stringArray, String string) {
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].equalsIgnoreCase(string)) {
                return i2 + 1 < stringArray.length ? stringArray[i2 + 1] : null;
            }
            if (!stringArray[i2].regionMatches(true, 0, string + Ir, 0, string.length() + 1)) continue;
            return stringArray[i2].substring(string.length() + 1);
        }
        return null;
    }

    private int a(String[] stringArray, String ... stringArray2) {
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            for (String string : stringArray2) {
                if (!stringArray[i2].equalsIgnoreCase(string)) continue;
                return i2;
            }
        }
        return -1;
    }

    private Attribute r(String string) {
        String string2 = string.toLowerCase(Locale.ROOT);
        String string3 = string2.startsWith(Iy) ? string2.substring(Iy.length()) : string2;
        String string4 = string3.startsWith(Iz) ? string3.substring(Iz.length()) : string3;
        return (Attribute)SpigotUtil.a(Registry.ATTRIBUTE, string2, string3, string4);
    }

    private eB a(CommandSender commandSender, NPC nPC, String[] stringArray, int n2, Location location) {
        World world;
        Location location2;
        int n3;
        String[] stringArray2;
        ArrayList<String> arrayList = new ArrayList<String>();
        String string = this.b(stringArray, Dg);
        for (int i2 = n2; i2 < stringArray.length; ++i2) {
            String string2 = stringArray[i2];
            if (string2.equalsIgnoreCase(Gf) || string2.equalsIgnoreCase(Gg) || string2.equalsIgnoreCase(xu)) continue;
            if (string2.equalsIgnoreCase(Dg)) {
                ++i2;
                continue;
            }
            if (string2.startsWith(IA)) continue;
            arrayList.add(string2);
        }
        if (!arrayList.isEmpty() && (((String)arrayList.get(0)).contains(Ie) || ((String)arrayList.get(0)).contains(AY))) {
            stringArray2 = ((String)arrayList.get(0)).split(If);
            n3 = 1;
        } else if (arrayList.size() >= 3) {
            stringArray2 = new String[]{(String)arrayList.get(0), (String)arrayList.get(1), (String)arrayList.get(2)};
            n3 = 3;
        } else {
            return null;
        }
        if (stringArray2.length != 3) {
            return null;
        }
        Location location3 = nPC.nr();
        Location location4 = location != null ? location : (location2 = location3 == null ? new Location(null, 0.0, 0.0, 0.0) : location3);
        String string3 = string != null ? string : (arrayList.size() > n3 ? (String)arrayList.get(n3) : null);
        World world2 = world = string3 == null ? location2.getWorld() : Bukkit.getWorld((String)string3);
        if (world == null) {
            this.a(commandSender, string3 == null ? IB : Dh + this.i(string3) + Di);
            return null;
        }
        Double d2 = this.a(stringArray2[0], location2.getX());
        Double d3 = this.a(stringArray2[1], location2.getY());
        Double d4 = this.a(stringArray2[2], location2.getZ());
        if (d2 == null || d3 == null || d4 == null) {
            return null;
        }
        float f2 = location3 == null ? location2.getYaw() : location3.getYaw();
        float f3 = location3 == null ? location2.getPitch() : location3.getPitch();
        return new eB(new Location(world, d2.doubleValue(), d3.doubleValue(), d4.doubleValue(), f2, f3));
    }

    private eB a(CommandSender commandSender, NPC nPC, String[] stringArray, int n2) {
        return this.a(commandSender, nPC, stringArray, n2, null);
    }

    private EntityType s(String string) {
        if (string == null) {
            return null;
        }
        try {
            EntityType entityType = EntityType.valueOf((String)string.replace('-', '_').toUpperCase(Locale.ROOT));
            return entityType == EntityType.UNKNOWN ? null : entityType;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    private Equipment$EquipmentSlot t(String string) {
        String string2 = this.normalize(string);
        if (string2.equals(Il) || string2.equals(zX) || string2.equals(IC)) {
            return Equipment$EquipmentSlot.HAND;
        }
        if (string2.equals(Im) || string2.equals(zY)) {
            return Equipment$EquipmentSlot.OFF_HAND;
        }
        if (string2.equals(In) || string2.equals(zZ)) {
            return Equipment$EquipmentSlot.HELMET;
        }
        if (string2.equals(Io) || string2.equals(Aa)) {
            return Equipment$EquipmentSlot.CHESTPLATE;
        }
        if (string2.equals(Ip) || string2.equals(Ab)) {
            return Equipment$EquipmentSlot.LEGGINGS;
        }
        if (string2.equals(Iq) || string2.equals(Ac)) {
            return Equipment$EquipmentSlot.BOOTS;
        }
        if (string2.equals(Ad)) {
            return Equipment$EquipmentSlot.BODY;
        }
        if (string2.equals(Ae)) {
            return Equipment$EquipmentSlot.SADDLE;
        }
        return null;
    }

    private ItemStack d(CommandSender commandSender, String string) {
        if (string.equalsIgnoreCase(xi) || string.equalsIgnoreCase(IE) || string.equalsIgnoreCase(IF)) {
            return null;
        }
        if (string.equalsIgnoreCase(IG)) {
            return commandSender instanceof Player ? ((Player)commandSender).getInventory().getItemInMainHand().clone() : null;
        }
        Material material = Material.matchMaterial((String)string);
        return material == null || !material.isItem() ? null : new ItemStack(material);
    }

    private int a(String[] stringArray, int n2, int n3) {
        for (int i2 = n2; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].startsWith(De)) {
                if (stringArray[i2].contains(Ir)) continue;
                ++i2;
                continue;
            }
            Integer n4 = this.q(stringArray[i2]);
            return n4 == null ? n3 : Math.max(1, n4);
        }
        return n3;
    }

    private String prefix() {
        return this.uI.prefix();
    }

    private NPC$Metadata u(String string) {
        if (string.equals(zk)) {
            return NPC$Metadata.AMBIENT_SOUND;
        }
        if (string.equals(zl)) {
            return NPC$Metadata.HURT_SOUND;
        }
        if (string.equals(zm)) {
            return NPC$Metadata.DEATH_SOUND;
        }
        return null;
    }

    private String v(String string) {
        if (string == null) {
            return ym;
        }
        return string.isEmpty() ? zn : string;
    }

    private void a(CommandSender commandSender, ew ew2, NPC nPC, Location location, Integer n2) {
        Location location2 = location.clone();
        this.a(nPC, () -> {
            int n3;
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            List<kv> list = this.a(nPC);
            if (list == null) {
                this.a(commandSender, JD);
                return;
            }
            int n4 = n3 = n2 == null ? list.size() : n2 - 1;
            if (n3 < 0 || n3 > list.size()) {
                this.a(commandSender, JE + (list.size() + 1) + AT);
                return;
            }
            list.add(n3, new kv(location2));
            this.a(commandSender, nPC, JF + (n3 + 1) + JG + this.a(location2) + AT);
        });
    }

    private void a(Player player, Consumer<eC> consumer) {
        NexusCoreAPI.in().a((Entity)player, () -> consumer.accept(new eC(player.getLocation().clone(), player.getEyeLocation().clone())));
    }

    private void a(Player player, boolean bl2, Consumer<Location> consumer) {
        NexusCoreAPI.in().a((Entity)player, () -> consumer.accept((bl2 ? player.getEyeLocation() : player.getLocation()).clone()));
    }

    private iR w(String string) {
        if (string == null) {
            return null;
        }
        String string2 = this.normalize(string);
        if (string2.equals(wJ)) {
            return iR.TELEPORT;
        }
        if (string2.equals(yS) || string2.equals(wy)) {
            return iR.PATHFIND;
        }
        return null;
    }

    private void a(CommandSender commandSender, NPC nPC, Location location, iR iR2) {
        Location location2 = location.clone();
        if (location2.getWorld() == null) {
            this.a(commandSender, IH);
            return;
        }
        Location location3 = nPC.nr();
        if (iR2 == iR.PATHFIND && nPC.nv() && location3 != null && location3.getWorld() == location2.getWorld()) {
            nPC.jn().q(false);
            nPC.jn().setTarget(location2);
            nPC.jn().iK().j(0.9).k(0.0).i(1.0);
            this.a(commandSender, nPC, II);
            return;
        }
        this.a(nPC, location2);
        this.a(commandSender, nPC, iR2 == iR.PATHFIND ? IJ : IK);
    }

    private void a(CommandSender commandSender, ew ew2, NPC nPC, Equipment$EquipmentSlot equipment$EquipmentSlot, ItemStack itemStack) {
        ItemStack itemStack2 = itemStack == null ? null : itemStack.clone();
        this.a(nPC, () -> {
            if (!this.a(commandSender, nPC, ew2, true)) {
                return;
            }
            try {
                nPC.l(Equipment.class).set(equipment$EquipmentSlot, itemStack2);
                this.a(commandSender, nPC, this.a(equipment$EquipmentSlot) + Ec + (itemStack2 == null ? JB : itemStack2.getType().name().toLowerCase(Locale.ROOT)) + AT);
            }
            catch (RuntimeException runtimeException) {
                this.a(commandSender, JC);
            }
        });
    }

    private boolean a(Integer n2, Integer n3) {
        return n2 != null && n3 != null && n2 >= 1 && n2 <= 256 && n3 >= 1 && n3 <= 64;
    }

    private String x(String string) {
        return IL + string.toLowerCase(Locale.ROOT) + IM;
    }

    private void a(NPC nPC, Runnable runnable) {
        Entity entity = nPC.jw();
        if (entity != null) {
            if (!SpigotUtil.oF() && NexusCoreAPI.in().i(entity)) {
                runnable.run();
            } else {
                NexusCoreAPI.in().b(entity, runnable);
            }
            return;
        }
        Location location = nPC.l(CurrentLocation.class).getLocation();
        if (location != null && location.getWorld() != null) {
            if (NexusCoreAPI.in().k(location)) {
                runnable.run();
            } else {
                NexusCoreAPI.in().b(location, runnable);
            }
        } else {
            NexusCoreAPI.in().i(runnable);
        }
    }

    private void b(NPC nPC, Runnable runnable) {
        Location location;
        if (SpigotUtil.oF() && (location = nPC.l(CurrentLocation.class).getLocation()) != null && location.getWorld() != null) {
            NexusCoreAPI.in().b(location, runnable);
            return;
        }
        this.a(nPC, runnable);
    }

    private void a(List<NPC> list, Consumer<List<eA>> consumer) {
        if (list.isEmpty()) {
            consumer.accept(Collections.emptyList());
            return;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        AtomicInteger atomicInteger = new AtomicInteger(list.size());
        for (NPC nPC : list) {
            this.a(nPC, () -> {
                try {
                    Location location = nPC.nr();
                    concurrentLinkedQueue.add(new eA(fI.s(nPC), nPC.l(MobType.class).getType(), location == null ? null : location.clone()));
                }
                finally {
                    if (atomicInteger.decrementAndGet() == 0) {
                        consumer.accept(new ArrayList(concurrentLinkedQueue));
                    }
                }
            });
        }
    }

    private void a(CommandSender commandSender, Runnable runnable) {
        if (commandSender instanceof Player) {
            NexusCoreAPI.in().a((Entity)((Player)commandSender), runnable);
        } else {
            NexusCoreAPI.in().i(runnable);
        }
    }

    private void a(CommandSender commandSender, List<eA> list, int n2, String string, Location location) {
        int n3;
        int n4 = location == null ? 8 : Math.max(1, Math.min(50, list.size()));
        int n5 = Math.max(1, (list.size() + n4 - 1) / n4);
        int n6 = Math.max(1, Math.min(n2, n5));
        this.uI.g(commandSender, this.p(string + Bf + n6 + FC + n5));
        for (int i2 = n3 = (n6 - 1) * n4; i2 < Math.min(n3 + n4, list.size()); ++i2) {
            eA eA2 = list.get(i2);
            Location location2 = eA2.location;
            String string2 = location2 == null || location2.getWorld() == null ? Et : location2.getWorld().getName() + Bf + this.a(location2);
            String string3 = location == null || location2 == null ? "" : He + uw.format(Math.sqrt(location2.distanceSquared(location))) + IN;
            this.uI.g(commandSender, vB + (i2 + 1) + vC + this.i(eA2.LQ) + Bk + this.i(string2) + string3);
        }
        if (list.isEmpty()) {
            this.uI.g(commandSender, IO);
        }
        this.uI.g(commandSender, IP + Math.min(n4, Math.max(0, list.size() - n3)) + IQ + list.size() + IR);
    }

    private void a(CommandSender commandSender, NPC nPC, String string) {
        this.uI.a(commandSender, nPC, string);
    }

    private String n(boolean bl2) {
        return bl2 ? HQ : xD;
    }

    private List<String> c(String[] stringArray, int n2) {
        if (n2 == 2) {
            return Arrays.asList(xO, xN, xM);
        }
        if (n2 == 3) {
            return Arrays.asList(xz, Cx, Cy, xA, wB, Cr, Cs, xB, vV);
        }
        if (stringArray.length > 3) {
            String string = this.normalize(stringArray[3]);
            if (string.equals(xz) && n2 == 4) {
                return this.uA.fW();
            }
            if ((string.equals(wB) || string.equals(Cr) || string.equals(Cs)) && n2 == 4) {
                return Arrays.asList(wW, wX, wY, wZ, xa);
            }
            if (string.equals(Cx) || string.equals(Cy) || string.equals(xA)) {
                if (n2 == 4) {
                    return Arrays.asList(wW, wX, wY, wZ, xa);
                }
                if (n2 == 5) {
                    return this.uA.fW();
                }
                if (n2 == 6 && stringArray.length > 5) {
                    return this.y(stringArray[5]);
                }
            }
            if (string.equals(xz) && n2 == 5 && stringArray.length > 4) {
                return this.y(stringArray[4]);
            }
        }
        return Collections.emptyList();
    }

    private List<String> y(String string) {
        String string2 = this.normalize(string);
        if (string2.equals(IS)) {
            return Arrays.asList(IT, IU);
        }
        if (string2.equals(Is)) {
            return Arrays.asList(IV, vW, IW);
        }
        if (string2.equals(It)) {
            return Arrays.asList(IX, IY);
        }
        if (string2.equals(wJ)) {
            return Arrays.asList(zr, IZ, Ja);
        }
        if (string2.equals(Jb)) {
            return Arrays.asList(Jc, Jd, Je);
        }
        if (string2.equals(Jf)) {
            return Arrays.asList(wW, wX, xa, yg);
        }
        if (string2.equals(Jg)) {
            return Arrays.asList(Jh, Ji, Jj);
        }
        if (string2.equals(Jk)) {
            return Arrays.asList(Jl, Jm, Jn);
        }
        if (string2.equals(Jo)) {
            return Arrays.asList(Jp, Jq);
        }
        if (string2.equals(Jr)) {
            return Arrays.asList(Js, Jt, Ju);
        }
        if (string2.equals(Jv)) {
            return Arrays.asList(Jw, Jx, Jy);
        }
        if (string2.equals(Jz)) {
            return Arrays.asList(yb, yc, ye);
        }
        return Collections.emptyList();
    }

    private boolean e(CommandSender commandSender, String string) {
        if (!uy.matcher(string).matches()) {
            this.a(commandSender, JA);
            return false;
        }
        return true;
    }

    private /* synthetic */ void a(Location location, Double d2, EntityType entityType, String string, CommandSender commandSender, List list) {
        ArrayList<eA> arrayList = new ArrayList<eA>();
        for (eA eA3 : list) {
            Location location2 = eA3.location;
            if (location2 == null || location2.getWorld() != location.getWorld() || d2 != null && location2.distanceSquared(location) > d2 * d2 || entityType != null && eA3.type != entityType) continue;
            arrayList.add(eA3);
        }
        Comparator<eA> comparator = Comparator.comparingDouble(eA2 -> eA2.location.distanceSquared(location));
        if (string.equals(Am)) {
            arrayList.sort(comparator.reversed());
        } else if (string.equals(Ai)) {
            arrayList.sort(Comparator.comparing(eA2 -> eA2.LQ, String.CASE_INSENSITIVE_ORDER));
        } else if (string.equals(Aj) || string.equals(KC)) {
            arrayList.sort(Comparator.comparing(eA2 -> eA2.LQ, String.CASE_INSENSITIVE_ORDER).reversed());
        } else {
            arrayList.sort(comparator);
        }
        this.a(commandSender, () -> this.a(commandSender, arrayList, 1, KD, location));
    }

    private static /* synthetic */ void a(NPC nPC, AtomicInteger atomicInteger, Runnable runnable) {
        try {
            if (nPC.jw() != null) {
                nPC.a(DespawnReason.RELOAD);
            }
        }
        finally {
            if (atomicInteger.decrementAndGet() == 0) {
                runnable.run();
            }
        }
    }

    static {
        uT = nL.h("y9XZQQ==", 478263385);
        uU = nL.h("m+haQsnn0Q==", 1893104171);
        uV = nL.h("UURIL8Zm", -2013107388);
        uW = nL.h("qHZnnCbDZNpG", -1528815970);
        uX = nL.h("mb8+7fAL", -235644951);
        uY = nL.h("xIfGKudk", 1677710450);
        uZ = nL.h("N7SUng==", 883576622);
        va = nL.h("/XbZpLC8pyWd8A==", 1686658049);
        vb = nL.h("ghW+G4x1O2qH8G4=", -2059485987);
        vc = nL.h("z/Je/kfIdNxPLg4hzK1s", -141548792);
        vd = nL.h("ikXAArwxXA==", -106018837);
        ve = nL.h("k1KoFpq8mJM=", 229079024);
        vf = nL.h("VNIWW4mhWw==", 925313822);
        vg = nL.h("TDQDLZmH", 291706003);
        vh = nL.h("3xXmHA==", 1854878128);
        vi = nL.h("wJrB5b7OxSVbOjhqw+c=", 1830018704);
        vj = nL.h("NZGx5WDsBotsKMgNpSWrgMk2JfJnquYL5T4gQSYXkFtRQIOb6uc4hh2A/46/L4o=", -1323406371);
        vk = nL.h("aHSTLXqhlCqp68BDHLG4PT6MAsO7fqhHCN94OZTx6pZJCARE8CKgNao8vcHmH6Ok4ElUZRHIxDfs9o1+Ysiwewc=", -1532665296);
        vl = nL.h("ZMw+C094fQ1MJjzBGKwXyVAUfZ5Tz5gauzpxKcPz74rMmiev+1v6/ebLdXc/KUnTHMbLowk=", 871204805);
        vm = nL.h("4cChnYd22lE6h/P7CI0nkFOByeCh/yqE7w4mIx9sHi/79PwfLtRXpmGw9jtx7sU1j7MTz4MeYKA0jw==", -460771853);
        vn = nL.h("WvD0yDdzucEokQSdSv9X5+wIbxgzEMkNpQvHOVf+LZzDo1MhzSF8A8i2aOLT4CoNmVtKi3ugeFkV1p4=", 1635870766);
        vo = nL.h("VmZcuQORw2QvGUmvH2pBRWZUI5ONrxMIxI9k5X77apZIknRVUzw4IaeIJJeXZhAr/aWob0JrGIA=", -1112557066);
        vp = nL.h("Fykt+Kk4QyPSRl2QPGMqw9qNKxVM/kEl", 2100879175);
        vq = nL.h("rKVLmpCCsm225NPy7FIhWKQ78KM=", 258433134);
        vr = nL.h("0cU1rBI4Nw==", 1139125418);
        vs = nL.h("BJeyVOo=", -2127109482);
        vt = nL.h("OfoyhjNc7l8=", -1237079305);
        vu = nL.h("j3QE0965", -2083869520);
        vv = nL.h("VKvMMforya7+cDUyN849L3w=", 814644212);
        vw = nL.h("1BID79mfKRT4IU8xXP3UWT8LOQ==", -620361387);
        vx = nL.h("XLLk9dUKICaq0RBVthnRfaEd/EyOBZbDxzOLNnUG", -1412631133);
        vy = nL.h("HvEMiljwlCLLG0b96fhXW5rrMHuCP+3gET3c6P165dRY", 1546978986);
        vz = nL.h("OUVgOV9NMmcdibnZ", 388235980);
        vA = nL.h("U+wyRA57gUwgQyp0DuTA0zbz15vaMDAUMNtTY+0gFJH2kdH8KQhUtiylMQM/rT2n6O+4MMHmVg==", 12445183);
        vB = nL.h("wUtlSTJNg9D2kZecrQ==", -347240996);
        vC = nL.h("xso3FrkHcY8=", 2135882824);
        vD = nL.h("9sLUR0tYKErPYHC2ursc9QGJCNiVhf0=", 788596156);
        vE = nL.h("CtknbsCtlQ==", -2098187379);
        vF = nL.h("3GE+LLydso6F2kbpug==", -1638974885);
        vG = nL.h("kIqszAiTm5sFxF47X+mcB/rtpQFzp93rk4qd6+z2M9mibAlE5qi4AMQ92ZeMK2LCWzzBQtk+N6GMYnaQu01b58t2Mpa9jvneci2IrIU0fMhq76Dx0XS5", -287435867);
        vH = nL.h("1Uj4fVrxlMaDdRwTuTMEgjhVaSHFTgAtooO8ZRPYVf9PmO2jCe7aGkEySeOCxXkEHSyMhoIRordZcNCbWzE=", 1648156827);
        vI = nL.h("4aXoUA7FGw3Jn7atKOthh1zpgJW5KwZUUro5MRlg84CGNwM2oPq5Hedj2YRUtsM=", -1190123537);
        vJ = nL.h("ezQqUdaDUc3x5xRyY0qBPozQ4WAMOA==", -2086711427);
        vK = nL.h("hIHtxJQsREgct7yOH4E=", 735372122);
        vL = nL.h("fFH2GmFaFUKXpGg/I9rku/kncJwB8AbG8i3bOQ==", 1813990689);
        vM = nL.h("gwLmqmeQpDSKEXh0bWoGgoLRA9ZplFei2JM=", 532298609);
        vN = nL.h("5u6bRNuQouh06BcFmPXdSuzX0IIWxf2azQINuu/dgY4=", 515185792);
        vO = nL.h("/OydXwUO4yyJs1sLL8/kj7CgEnlwCV0kX9ntONAWfw==", -1614724454);
        vP = nL.h("uz9+MQLou8nFy+W5UKgqXH5VwxyiG/QpwTSb1rw=", -1219582916);
        vQ = nL.h("mmt9GwvaCC+0hBzfZWR/SYKTUKlEPDYCKEw=", 139355632);
        vR = nL.h("iN1v+sNiaamve1Bqq6ylqYoczkXKBxPgoGQI6pxigQ7JInJYq3NLSdyAzT3JoebCnrbK3vQ2x0koxw==", 84372079);
        vS = nL.h("p0OW6wdFqmNdSZUlz6T+e/AkYMGkWwnvJYTdQ0DYSN+uYw==", 1358744160);
        vT = nL.h("l86YCg49EDIZ6MzuumGhVwe34rUWmDaFSlJN32VtGtWH5WkG6BUWc0Y9AQqGmrteu/iX+zPTXNrMVUqcEuyJ2WDH0kf4CY6nnnTQZDumbpY1T8nP/FLlzA==", 33783820);
        vU = nL.h("TzhTLRrP", 1333783005);
        vV = nL.h("Zk2xtw==", 202700327);
        vW = nL.h("/ItUWg==", 439065425);
        vX = nL.h("AwtWdfh0", -384353725);
        vY = nL.h("R9N2og==", -1442075735);
        vZ = nL.h("T78W7bxa", 1683490011);
        wa = nL.h("JSfrdAn78sx+", 1098802795);
        wb = nL.h("/V6nuW8P2cbm", 1538200035);
        wc = nL.h("gie7/mLY", -2101729997);
        wd = nL.h("NLQNw3QRz/O2vg==", -289513332);
        we = nL.h("ItX/6w==", 1363782945);
        wf = nL.h("1XHIyEHy96E8HRKZ", -1739570826);
        wg = nL.h("kn4/nmL1mHE=", -599490993);
        wh = nL.h("geYFcoI+4d4P", -1384218311);
        wi = nL.h("oiJF", 792769125);
        wj = nL.h("T5ag/DJE", 1008825616);
        wk = nL.h("r533JNcpBrnjpQ==", -335237653);
        wl = nL.h("LEWfO9tnkA==", 352158417);
        wm = nL.h("2UXZh4k=", 1688012392);
        wn = nL.h("bbqbkjXwHJY=", 2102932611);
        wo = nL.h("EE/+NA==", -636563323);
        wp = nL.h("3cCTUqFL3A==", 1539458947);
        wq = nL.h("YRPDBBqk", 1456567675);
        wr = nL.h("RmY=", -476373451);
        ws = nL.h("H1Frag==", 1431973514);
        wt = nL.h("rd6aUBvu2+Pdb2NK5zPkPidPqqI=", -1162230184);
        wu = nL.h("KUBBK/KpOfuM", -2040749761);
        wv = nL.h("3ZvhXKYCxAoL", -1028306368);
        ww = nL.h("2O62dThCWz4O", -666949358);
        wx = nL.h("rvgXh3LPGQ==", -925527751);
        wy = nL.h("gqAFLQ==", -590503508);
        wz = nL.h("72wKdo0=", -401340680);
        wA = nL.h("WWgBUw==", -1267715681);
        wB = nL.h("kgluZRdV", -1399640489);
        wC = nL.h("fGdr0egB", 1861229160);
        wD = nL.h("BIzoPHo=", 462749951);
        wE = nL.h("3XmzTLvRzJHJfvA=", -209532166);
        wF = nL.h("a2Xguw==", 1391331199);
        wG = nL.h("J0ufnA==", -1974956009);
        wH = nL.h("idLFEOY=", 1733872178);
        wI = nL.h("MXhI0rs=", 945942343);
        wJ = nL.h("hJWewAbh3BM=", 392640561);
        wK = nL.h("VyhonlOJEM+N1H/FOw8=", 397386497);
        wL = nL.h("1bY7jwVRZg9KtztWXXRCw9XU/nH72k4=", -1309293189);
        wM = nL.h("cytOiA==", 1883728934);
        wN = nL.h("oJmtnFv+PktHGQ==", -310857305);
        wO = nL.h("BqtBx6rIQ31d5zqTpfQS68vaGg==", -1843124161);
        wP = nL.h("rT5RSfpe", -122252233);
        wQ = nL.h("ybCJyV36", -1647286363);
        wR = nL.h("H/WyBTMv4cE=", 1655367461);
        wS = nL.h("QwIgiDYtdYva12bUv4RxQ33J26nYJQ==", 1146664036);
        wT = nL.h("qM1Tjage", -51431533);
        wU = nL.h("3X4JTuEOypU=", 2141258033);
        wV = nL.h("JabiMw==", -919096678);
        wW = nL.h("hA==", -84545484);
        wX = nL.h("FQ==", 726468595);
        wY = nL.h("SQ==", 811346065);
        wZ = nL.h("Bw==", 183213715);
        xa = nL.h("4Q==", 1494729859);
        xb = nL.h("fw==", -1363865380);
        xc = nL.h("vg==", 134518402);
        xd = nL.h("RfybVPkn", 904306501);
        xe = nL.h("PcemNofmrg==", -143840033);
        xf = nL.h("/QI1+TYh", 1339437585);
        xg = nL.h("Ab4xyfmRsR4=", 561398643);
        xh = nL.h("5fZ/jJKEiMU=", 590009987);
        xi = nL.h("uqnQ9nI=", 518534013);
        xj = nL.h("nr7+", -2005156523);
        xk = nL.h("LM8NDnqpPAmuVA==", 635535457);
        xl = nL.h("RA==", 223492062);
        xm = nL.h("IhM=", -879435469);
        xn = nL.h("JU2Z", 1344060111);
        xo = nL.h("QPBj", -546882355);
        xp = nL.h("fQI=", 1354363876);
        xq = nL.h("a5OV", -545845616);
        xr = nL.h("wA==", -705698822);
        xs = nL.h("35M=", 2032941841);
        xt = nL.h("fM4O", 1573171036);
        xu = nL.h("9kQVJ5ZhNw==", 205073154);
        xv = nL.h("34gqHWk=", 1857254913);
        xw = nL.h("0t3I/HNEs0X4BA==", 689507133);
        xx = nL.h("HZ2f8aQ=", -233322372);
        xy = nL.h("n8WR76o=", -96829358);
        xz = nL.h("Artq", 632937034);
        xA = nL.h("TYWs", -42168114);
        xB = nL.h("s60IQRM=", 515448245);
        xC = nL.h("dx2X6oiGQsU=", 1227222458);
        xD = nL.h("FDE49IwgoK0=", 25964173);
        xE = nL.h("ivEOy4Y=", -1685571051);
        xF = nL.h("oTk=", -1336817632);
        xG = nL.h("siA=", -1072097706);
        xH = nL.h("CxoUsm+t", -1672225519);
        xI = nL.h("xCTfZNxn2GQ=", -2064080139);
        xJ = nL.h("wJ472h6OVsSDb5c9", 302926709);
        xK = nL.h("XwPI9El4CQ==", -926583994);
        xL = nL.h("7BtBuzE=", -143985967);
        xM = nL.h("RcNY6O4kD8EBcuE=", -251948272);
        xN = nL.h("Uik9Bj+wqGPbfQ==", -330778311);
        xO = nL.h("gMZsYHLXd9/i", -977636396);
        xP = nL.h("jg0QeA==", 936927110);
        xQ = nL.h("5cPJlhk=", -1725745525);
        xR = nL.h("DUpnJw8=", 1673581837);
        xS = nL.h("Bxvn99zu", -716605357);
        xT = nL.h("f0JPKvvc", 1159973108);
        xU = nL.h("S4D2EA==", 1986725948);
        xV = nL.h("T2xeDb+AAb0=", -1111080065);
        xW = nL.h("0wxOSy6+UD/pUqkAZys=", -1735249525);
        xX = nL.h("xwY0ys3fpA4XhxI=", -1487965399);
        xY = nL.h("gONvWb25MT8Xn4hwxcJAPvI=", -164006454);
        xZ = nL.h("SUh6", 602827176);
        ya = nL.h("fVu7GkyEO52A5R71z6w8", 1761372589);
        yb = nL.h("YeILMaOuaGimbRk=", 409406734);
        yc = nL.h("/u6pCjKtfYXA/vTtbw==", -1553057955);
        yd = nL.h("0kbiGMnt7/MpZw==", -1912496872);
        ye = nL.h("voiG9gw60aAE", 296251560);
        yf = nL.h("sno=", 1689782769);
        yg = nL.h("WSI=", 119202465);
        yh = nL.h("+hzYA51d", -1727576509);
        yi = nL.h("Aiea5Q==", 94773431);
        yj = nL.h("h/DIDkHipsk=", 548269979);
        yk = nL.h("LcyhphtRPw==", 400566327);
        yl = nL.h("qDI=", -1748629606);
        ym = nL.h("QH/sMXomBw==", 1947000215);
        yn = nL.h("nnop", -1479238146);
        yo = nL.h("fNyLXgnO", 116938096);
        yp = nL.h("Hkx601nJBw==", -1141130582);
        yq = nL.h("n0re3k8=", 587619257);
        yr = nL.h("Yqdvvdgs", -1539668798);
        ys = nL.h("tkh+ej8TpDs=", 1020503734);
        yt = nL.h("uZLpEXfURO39gfzP6skEGSA=", 2101789122);
        yu = nL.h("+w==", 1262764560);
        yv = nL.h("7sVd5g==", -1146697272);
        yw = nL.h("oWUA", -344954574);
        yx = nL.h("ORIz8w==", -1398034819);
        yy = nL.h("NJ4w", 1052871925);
        yz = nL.h("ur/RLQk=", 777549535);
        yA = nL.h("O0nacpVg", 1592569863);
        yB = nL.h("kLRwrN0=", -678194729);
        yC = nL.h("SbbYqPvR", -521889988);
        yD = nL.h("pLcqFSINUtUrMDE=", -1176232856);
        yE = nL.h("O+9JMVH8GXI+Mpmx4Q==", -1803767072);
        yF = nL.h("+/mK", -1049499557);
        yG = nL.h("SJg=", -890226772);
        yH = nL.h("fKw=", 129003924);
        yI = nL.h("t+w=", 748360230);
        yJ = nL.h("RosTvKxWlWmEXPm/yw0=", -278253733);
        yK = nL.h("47q6yHnqlJcRXZTSMVc=", -1385758742);
        yL = nL.h("yhOGHcecObc=", -1293208740);
        yM = nL.h("7ttdhis=", 936280327);
        yN = nL.h("nvNhgFI/", -1247316601);
        yO = nL.h("zs06", 1468829255);
        yP = nL.h("/UPr/B28hN/B", 1266917037);
        yQ = nL.h("JsU=", -807640646);
        yR = nL.h("7L81", 323438149);
        yS = nL.h("l1sOseanSuk=", -2060981641);
        yT = nL.h("KeKSolSj9P/zRX9x", -67216497);
        yU = nL.h("ufJpabg9iKEHEmlC", 1712100223);
        yV = nL.h("y49cIf+hvw==", -1894722824);
        yW = nL.h("gg8UuShJ/w==", -1481243587);
        yX = nL.h("TYEcorWxeD7jwLbZ", 1054526274);
        yY = nL.h("EvtdB50IhQYvIQ==", 1562220284);
        yZ = nL.h("2SjlGTgrf1NDEhBO7w==", -1804844825);
        za = nL.h("olnx2Y8+5YBJn1SO", -593610957);
        zb = nL.h("j9Q72w==", -430643550);
        zc = nL.h("sEsduBjk6BwH", 755069821);
        zd = nL.h("mr7iRMZ45C6W", -1097565068);
        ze = nL.h("UoSWwSs2z4r9P7M=", 1547890771);
        zf = nL.h("d9LipViR", 34821771);
        zg = nL.h("zRQjvIoP", -561950004);
        zh = nL.h("b0uJDsYdm+ceHb1DVeSdHQ==", -1023670471);
        zi = nL.h("RduR", -933626030);
        zj = nL.h("vrF9gpX4", -337844928);
        zk = nL.h("+2MsXP6KSA==", 1597690864);
        zl = nL.h("E9easQ==", 1949844311);
        zm = nL.h("7vtlt90=", 1604858167);
        zn = nL.h("zaeD2Q==", 793547230);
        zo = nL.h("IxEr5m3YhUYzxMIdDobA+csahSns2L0Js07KR+FIF/Po", -1066952773);
        zp = nL.h("oeZYUuepfwOzEd+gDhT+pqNNeYm8AQmt4V38jQ==", 444319126);
        zq = nL.h("1yasA1UN2nQ9YBfMdJiZEKaXhHwyYLJiAP25pAWN", -1675470630);
        zr = nL.h("Sa2rOQ==", 494178991);
        zs = nL.h("OYM=", 866531046);
        zt = nL.h("g50oB7A=", 432502036);
        zu = nL.h("JlWaOoU=", -120543953);
        zv = nL.h("7ts9xm+eqBc=", -2018020362);
        zw = nL.h("f2COT3vi", -973041728);
        zx = nL.h("b8yM/S6A", 1661832878);
        zy = nL.h("6zpfFww=", 730194052);
        zz = nL.h("9Kk=", -662564232);
        zA = nL.h("ohPXqh2zw2s=", -559560728);
        zB = nL.h("oPc=", -787028715);
        zC = nL.h("xzlyYQ==", -441641619);
        zD = nL.h("24LhpYXAvw==", -750773845);
        zE = nL.h("yNWxeGdClw==", 550073482);
        zF = nL.h("r1wL0FoT", -680687678);
        zG = nL.h("Rh/p", 1543645303);
        zH = nL.h("c8eXzg==", -491440490);
        zI = nL.h("ma+1", -1865188344);
        zJ = nL.h("n1ah4lYI", 1754099435);
        zK = nL.h("DMmbEMftJA==", -197473676);
        zL = nL.h("pn6wOyI=", -323698205);
        zM = nL.h("hHk3qcegXR+2TejxxcuVfiwBdQ==", -1782227882);
        zN = nL.h("5AbyvdtX", -689468039);
        zO = nL.h("bkB2a8atLmtNgw==", 1023548530);
        zP = nL.h("axmDbbkoj0V7vme3ZH2iI10=", 1006977923);
        zQ = nL.h("Kem0VFh3PjfOaGrfW5mW", 1083300878);
        zR = nL.h("Td4q7boUVOioltE=", 76728064);
        zS = nL.h("Zkx0G0C1+pEtx3OWSAU=", -2141564103);
        zT = nL.h("p/sOF6GceA7ILbc=", -1713292042);
        zU = nL.h("pvKCQlk=", 1240815623);
        zV = nL.h("GuLieg==", 991763364);
        zW = nL.h("OlITkI0NBYE=", -336167453);
        zX = nL.h("nALVrPu7ISTO", 129209740);
        zY = nL.h("ERbjNGObA6o=", -721728739);
        zZ = nL.h("NZhGMF0x", -2054011156);
        Aa = nL.h("/77eZcfcf7cvKQ==", 1942920657);
        Ab = nL.h("dG5naqOl6SE=", -537524047);
        Ac = nL.h("RuNAtaY=", -565700372);
        Ad = nL.h("HAIjFQ==", 787203752);
        Ae = nL.h("RIV4v9z3", -2022528139);
        Af = nL.h("4uBc11YBhoENHl3n0uycb6A=", 934545657);
        Ag = nL.h("C/X3Nk/4Yw==", 1493809053);
        Ah = nL.h("iJ7umQ==", -901568662);
        Ai = nL.h("4qGrOg==", 608428092);
        Aj = nL.h("evMjESrGU/dEVCizIA==", 384421225);
        Ak = nL.h("+fCe/jGZyFfoQow=", 1409016377);
        Al = nL.h("Gfkamnz4Kw==", -1769070275);
        Am = nL.h("iVXEiYNoPO0=", 1145382539);
        An = nL.h("0wgwVQIsymtRNyueXhzJxyECEvT9JQwtS81F6ZXT4GxQ8r2qNLmj++/4ECBgPw==", 2092260209);
        Ao = nL.h("gdQpIfkvGOkwwmxxYo3xv1kYqiWF", -1760517510);
        Ap = nL.h("PMU62sEgePhhLhzvwu6F2wa07Mtw9zFzq21CFhn0Yr5bAQ==", -1525173161);
        Aq = nL.h("in2JQrRf2iYv/Q==", -37566156);
        Ar = nL.h("ZIjGwo6hpPAZRmOdFSaW4FCBN/J+QZPqgIJnTg==", -1051005915);
        As = nL.h("CV/aREzBLdfchcMC6yu7+umhL4JuzSL21A==", 187230867);
        At = nL.h("WKOCHFwhmb7H8Do/Epqkxi54nzZUs9qKsXk=", -1310554059);
        Au = nL.h("0bLx+k6wrJ1Onc7+", 1317936095);
        Av = nL.h("boODXZN+Oy9osxor8iYoFtU6v9uCCzuWKZI/Vw+Q6R4616W5h19n", -1888980341);
        Aw = nL.h("BBMGvfp1mmVDlTc/cd+qGbWZ9fdosLPwlrtXkMedoRk=", -533546650);
        Ax = nL.h("797zuYwvF6Oq52SaSFrKI1Ul6JhwrjkdzoBocrDhHQ==", 962367788);
        Ay = nL.h("vJTYl7IEtdyXsnCqj0CoB4CWQY6EV6KsBAHJP8Bmt2UHIg==", -1899850332);
        Az = nL.h("f+5vTA==", 811540680);
        AA = nL.h("Ew==", -1049149360);
        AB = nL.h("qXr5WiI=", -1328543465);
        AC = nL.h("4doPW98=", 1501610445);
        AD = nL.h("HzkebBM=", 1042259240);
        AE = nL.h("evvyL60=", -331619244);
        AF = nL.h("KaCkYQ==", -90325015);
        AG = nL.h("2LtsGrkawzPx0Pwws2gvGNxJEoUBqH9KWM7h6Y81tC2HjFvE2q8nLqD43d6HGwAcquo=", -583023692);
        AH = nL.h("9MrcZJ0aHqdnmnTTemX6ehNc9E+HlMgYk4sgixK5mQBFY4FFRieSXukw4KmR", -1063792867);
        AI = nL.h("hE2/KyFgXqc=", 1248794263);
        AJ = nL.h("cE0k73DMzasqEE10rjcNnR9tsbWlgVcEYRA=", 95312767);
        AK = nL.h("5YRVksKQZNkICho=", -1279366378);
        AL = nL.h("r37vQ9PvGBR11TstG+/jdA==", -583271398);
        AM = nL.h("eLLMQgWsyNwM/J2sRZot42it1b5d", -604218494);
        AN = nL.h("JYRM450M8WY7/FeEYkoimdSV28Ah", 1873274443);
        AO = nL.h("kAI=", 970259231);
        AP = nL.h("Bv9Nsm3Ev7V5d3+sPOjR81vMFg==", 1797768195);
        AQ = nL.h("vKhfLgOjQdUT", -344845539);
        AR = nL.h("vVXF7eJP215FXZX3MaioUHW97cVLaMEeWNfnEGqxy7ktS/5D70jWHwM=", -1980039982);
        AS = nL.h("ypPLpV9icMn/Mih8LPv0cM/taBGMvbQuBw==", -1967315284);
        AT = nL.h("nw==", -746744841);
        AU = nL.h("eb289SfWrl9drHCybuXCHpdSzbleSMMv1TzV/I3Xn5CY2vy4pw==", -1257430741);
        AV = nL.h("QqSifo+0Cobo3RjWFmojD/g=", -287637354);
        AW = nL.h("xjMcSVYrDRfK+HHaaroeValurU7U7MmQQI5dUn+xyhK4tMNmT6xMlZurckQUeRdm+mGFVeiGrwk3L5ijm4dnnM/7Mb/JGR71LhuyeBk26HRC", -834557050);
        AX = nL.h("LwTtznH476TLaw==", 1510322021);
        AY = nL.h("mA==", -49220910);
        AZ = nL.h("vk/jbjZYRtx7OTdsQzffy/Ydy9RXlZBS+BY7yWDqoU9E4fpQvDcECT1ofVt+DHdqRmP8Oz9gHqfXj3XXuwg=", 1347665370);
        Ba = nL.h("Q363J9/Itj++qJQMoLDk9xoyoilDUIx3AUtVqbTaImf6DdtzvZcZMD8DCsw=", 755091465);
        Bb = nL.h("2UIhbPQN8KhFDX8z3yS1XSmf39q6GMvuGUex4UIvlmSh5YJFtgBZXA==", -724905429);
        Bc = nL.h("isJ0InGsVJKxYrp5kBfN+E3RZ0YHoaBATSa+fLx/", 2004584667);
        Bd = nL.h("JZfjjupYMFOebiexqGvsmfQiZSkD3bPVFqh1lqAghsiRxM+8pedEEtuCbmiyU156HNBZ/LHy", -877758203);
        Be = nL.h("X4anf1S1HCpOOy4tGN+7iSj8ZTJ3u6Yh8BOXrzvdO2wtdwhLfJ+2aD2i0MJp", 1939872644);
        Bf = nL.h("kw==", 303378858);
        Bg = nL.h("wWXehKSt", -1069300797);
        Bh = nL.h("nvL8z/NzarGvrzq5wa9rNYpgXbBM5GG3lPfBgH3ybope", 162347854);
        Bi = nL.h("U/hrFXrpy9iWWZmjTXE=", -643139041);
        Bj = nL.h("tWBOK5WkBQ==", 157834154);
        Bk = nL.h("ckDywpSVEg==", -2003357017);
        Bl = nL.h("5Thoi13hwkNT1L7LptTuztsvgAz+YDY=", -544009960);
        Bm = nL.h("/Aca", -1986030809);
        Bn = nL.h("Zi5lQOZ9N+KJBvHLeU/dtyMN4NzPGIWm9EX/8Fz5vg==", -802343344);
        Bo = nL.h("h8/S9s2aEsRgaZJ4sUalbtCm/ocmOJUmhQvXR7Poepyk6qJwTjXUIHvWnhGEhs8=", 1656271758);
        Bp = nL.h("Lz5YXNiF6woeHEAR+RVhB0n1", 2001505691);
        Bq = nL.h("onoxYWyEUuHDbHJK9xRKANwSUe6MumM=", 1517050404);
        Br = nL.h("JbV+EA==", 789877884);
        Bs = nL.h("gCyJUA/gX1VyHWsW3h2hynXejw==", -1640754064);
        Bt = nL.h("tC5joCqOoI/OeTlecPtq7nCmRMBu8RtdWQ==", -500902630);
        Bu = nL.h("7Yc=", 690871084);
        Bv = nL.h("aBcqs1MYqbZ0wyzX3LGvWRsoGfdr8PNDwJ8HbaE=", -1653762136);
        Bw = nL.h("P6oRWyrp", -2028727735);
        Bx = nL.h("of96/hCoHw==", -1357156251);
        By = nL.h("1PlA2p61GVefokUz", -818699362);
        Bz = nL.h("fSUYx8PA/M40LMnCBA==", -444954091);
        BA = nL.h("QMbnbEfSuBTQAVLoKPCDv1lrkwV5P3//yQ==", -165922767);
        BB = nL.h("1vuvvZcfeW6dbnx0US7Y4A==", 273149009);
        BC = nL.h("rv6gXYk=", 1748209798);
        BD = nL.h("9hdsat4Us8to2w==", 1071702728);
        BE = nL.h("ZqC8OEs7brg=", 1727753752);
        BF = nL.h("pjtepba15fO4NAY=", 549657905);
        BG = nL.h("jAZ77y0Rlu4oOz/Oihw7R3oWBnD5aT2GsowQrTPBPg3FRIGn2a3kZ19TRJca9jQqgw==", -615197268);
        BH = nL.h("IbL5xAowclSozi3FRbttIWCWhv0CKg==", -1957279971);
        BI = nL.h("6x0VqyKfTKnSFGbL", 1975023143);
        BJ = nL.h("fYTYFyME6wQBh759rEPSVeexXRFvpPKTFhReeWgd", 944030088);
        BK = nL.h("F6ViUG5yXqe2yviHTZIeRo+6/bEOe6I8I4ZnzmiBM+xXgBh5di8sZXF7ttXe", 1752754292);
        BL = nL.h("nIq0cJq3j94VyGVkgtB5yRV7V43kAyxrZEOrbRCpHqA=", -1285576293);
        BM = nL.h("0KwP6ygZDAyemaMedItfS2aDqupgsUQSf13DrtE/vpgI", -1376423824);
        BN = nL.h("EgKxKm4SM85PJozkOLARoko90G3rSX7Du4ffuC3QHwSJ7i0cEQfzCA==", 2040473865);
        BO = nL.h("UV4ot/WEwVOVqcOGaXOB3coo2Q==", -635273397);
        BP = nL.h("pz8oiyraPeFaGuD2a+1KAw0M6uZc8k71NWZHUz0PF0ppowBACUp/+5p5C+M=", -577594442);
        BQ = nL.h("GbQUc40+", 2006878985);
        BS = nL.h("Iw+2XYp+KCgSNw==", 173890423);
        BT = nL.h("GZEk7rDiA1TKzeEnKftS6jv9LYy8SaqTO7maVOs=", -514131875);
        BU = nL.h("O3MF3ResD8rrJOFlig3T9UGHVYw7AAz42g==", 301254792);
        BV = nL.h("lIWrJ3RHZCE=", 454688618);
        BW = nL.h("Wg0C+UVlnyGrQsHU4l+Mk4x4b3dP5np8A3/nPnGLvg==", 239543079);
        BX = nL.h("+Ff2bdqh5/p4SiZW3UjUfnA+X5Z2THva2a3Iag==", -1498398779);
        BY = nL.h("W5m3MWbhannNDazEtLMrU9XlyDRjBzPKNwLjbbJj2/Z6DVtyenGyDsCIw0m0DtDQ75Z07F24tA==", -1847000631);
        BZ = nL.h("jIC4dXhBHQ==", 1217813806);
        Ca = nL.h("5FcVJHQPhbiDD/lJ", -1744824034);
        Cb = nL.h("0HFLiw8=", -1421226576);
        Cc = nL.h("51UGhi8m22RmSg==", 1597608312);
        Cd = nL.h("Ppy5yhdX5ETj", -818951934);
        Ce = nL.h("dOOn7Xoy", -1946672106);
        Cf = nL.h("K7/cLRtEXSjIHgdxETzwqEhtkJvzbXkPXgf9MLj99AHZpwtKXlvQRMl8", 1848233480);
        Cg = nL.h("6sf7VCY=", -1956208277);
        Ch = nL.h("fA==", 1146154027);
        Ci = nL.h("9ZyQWnp3T6nW", -64660736);
        Cj = nL.h("HUjZiu8=", -1611257108);
        Ck = nL.h("XExw00vIFnkDC5rgxssNLriMo8keINA9Nwd9xwaaK2qnhYSwsmxIRWH9tlo=", -1185979720);
        Cl = nL.h("+N8eJvv0vygvEjlwq1Z5nb62hepfFAzvOiIvO+iD+VURiUcWDpUUGyNmtRXFaHYKMvztUwgM", -558071906);
        Cm = nL.h("hQtO", 880131376);
        Cn = nL.h("p7ueEPWWZHPMgqIn3adxQbH1LBDulx88", -2086957682);
        Co = nL.h("TdKCGINij/A=", 1314436926);
        Cp = nL.h("bWnm1Q==", 492962621);
        Cq = nL.h("BWZ5LAbDPpaDhIcPvkAqM/V3BP+5oA==", 1013624961);
        Cr = nL.h("DsfzIfTLLQ==", 1857924930);
        Cs = nL.h("cLf4Np3kZcV2", 1753167348);
        Ct = nL.h("xtKR2jBjFCwH3cvigbpjxb4KyEnJXJthnypz5mux8Huxo8GA", 1868702530);
        Cu = nL.h("i2N+uYxmR3Md0tDJVxnku1jz0HIQOEIBP+BVAwc=", 1871102341);
        Cv = nL.h("Uwlrf3qla/S33yxs+Ov/dt0aswagOfbD46Fkmg==", 294738457);
        Cw = nL.h("PM8L5kCrOjFAJ0fj/Vv01vENCRY=", 556710898);
        Cx = nL.h("aEVHXzcFh3hNag==", 46481245);
        Cy = nL.h("7MTw/Wh3mIAF", 318791614);
        Cz = nL.h("skb7FZnyR99vC1ouaziDiWJmFFYsJ5hVaRLmyx2o", -1540724067);
        CA = nL.h("VBRT26Pk/rhc9lWOoxRLmC81D2tfkD1zQT4=", 800489027);
        CB = nL.h("N6WtMagWFLVNGHeSuLc23aKfrVUK", 966345104);
        CC = nL.h("dbzE2i7LpZhziARaRQ==", -265970793);
        CD = nL.h("3sddtxugfwbyx+FRjVbpqqA5uA==", 1691446797);
        CE = nL.h("go+2j8vnOvGEq7Dc3qKzBG8Wc08BTTa7o303KNawQarG2D+HmM7Q", -1276490089);
        CF = nL.h("zMyvHbV0EVQDO6oAcGfNqg09Yci6lO5P2g==", 1955942301);
        CG = nL.h("DqQ5UkJxKaFwdiancKm1W2I1HShG/l8S9LDVCVU=", 420822636);
        CH = nL.h("YJpqfbZeY1snxkYr49M8g2VrSCqD3mTvYljg6w==", -1387481212);
        CI = nL.h("lxiR74Casjwip2eNeOGZxPsDom8=", -458108910);
        CJ = nL.h("K39WmGbLAGDDZKM=", -871727288);
        CK = nL.h("nAh8Me5hpCouNO03cC5ool8GAw8i", -495600390);
        CL = nL.h("E+xXynYPMHuVNyPqhhW28w==", -1219445047);
        CM = nL.h("cktskVj0SC/oyYL0ebo98yHdJNGuylWFuwGQ328CNesh8OjaIP+Ys9cDxLWEH0Z9", -954026012);
        CN = nL.h("YUjIoO4Ib2mP3K3uZr2s639reQ==", -1303077841);
        CO = nL.h("WlCoCFCxIM6hzxBM1UIDPQ==", 1548789998);
        CP = nL.h("3eLI+qiT/MN7HwQ7kp4aScS74TILjcHmdp/kY43DFHbySE/X+/cMK4eSfg==", -1218617511);
        CQ = nL.h("sU70q1W47B4NWXH95aJr94nd", -1799361911);
        CR = nL.h("rYFVyue4U8pgQJ08H0vS2lsYwFMd3A6DEZGNHXkuadPicm4kSeeySV1Eml+9HzP90UtZ1dqM4xq9VE04EjIm9SSH9eCrvlE=", 1912561613);
        CS = nL.h("pnNHE4Pvs4e5q72/ar7XZGJAdw==", 331900611);
        CT = nL.h("iKqaMrb5RHsqvm1DErlVpns=", 1509801219);
        CU = nL.h("wRrCF9k6jUEvNCA=", -1641167990);
        CV = nL.h("0QdnxGglNI0=", -1244531286);
        CW = nL.h("PxqCYEDxE9JlBiPotTOL4pm9uz8=", 397769121);
        CX = nL.h("62qZ7YgnA5bQ", 926178301);
        CY = nL.h("GnVYrFiQkmGW8A==", 1109445717);
        CZ = nL.h("yb/IktfyQZPnBeY/c3wWJ42OXk9dwCum/Sjfzrg=", -2016062028);
        Da = nL.h("GEmeyNRGnR4hnoryE2WWFRLnx8310rpoRBq6Hw==", -1580564656);
        Db = nL.h("j0mzmQKPYJEMrXXYVI50G+S/tpLqw9t2BSms8JDom97CoUmS6G9qGXTPgdWLsOvEjFJNVs+C8AabJZoq/s4=", -109832259);
        Dc = nL.h("AqeZCzirpBqZT+1HTN/bOej2IlP7Z34=", -1758111837);
        Dd = nL.h("3KMwYCY0", -482670983);
        De = nL.h("6Mc=", 108202723);
        Df = nL.h("1O2JF9MGYDsH4qTzEYZIhnGGOt/waEbPlxZ5J33Q+iINtw6DK5lqQ4F3vLbqSOlXBm8YKeZtY8IL1JsWWZ1TBAauK24=", -1595128757);
        Dg = nL.h("ScCvNTS4VA==", -430031029);
        Dh = nL.h("NSbvfMpabA==", 2066573033);
        Di = nL.h("8VYXMqog5+T63tWgnzbuKA==", 242230379);
        Dj = nL.h("sC1A30RUf4FcdNigkeMSi/orPCcy6S3NQZM+dgBlmgiE1V4ryN6Xql2QdF7KdcdfW5kmLkNKRSZdTkSHqFz/3fo49ok=", -1782624203);
        Dk = nL.h("2hGl8oTne1mDgaUBiBC9HBZkFc42MuKSax29eL49XRJ+vYCrsiekthcNnESWsUIHxFqa6pK46X4k1ER4kQ==", 287582044);
        Dl = nL.h("cIZVMev16jxW", -10961750);
        Dm = nL.h("vPS81uK3cPSmUo01bVHtQh2+KJbs/Q4312BBocJ8XYNOAQ3yuYkd35y5", -1736876943);
        Dn = nL.h("CwE3NTTBcAI=", 352580156);
        Do = nL.h("OFGpkAY9lBDslHiqkvMmJeI=", 2077473564);
        Dp = nL.h("xP64i6v9JnXzFbDSgvcWuP6QXE0RjnO96JqfrapRZ7xL89gU9G9IAMo/yxsgTu0aWXRQ", -1955424445);
        Dq = nL.h("ALPiED1EhEtdjIJBVBy99agVuPh4aC7l8w==", 737784161);
        Dr = nL.h("rQyqwXWt+SBw2CmQBg1Le8r9CUB3XX3Dqx4utcdJd6kqltWfTDc2F1zW", -1762720721);
        Ds = nL.h("kDIbaLsUhwvdnrtTB3g=", 728764004);
        Dt = nL.h("tIJkMxC3Jg==", -555600110);
        Du = nL.h("mhLYDx/fU+GV5sNAGl9maxjYB5rUbUQTBR4kmg0PfrKJS9Xg", 1454134765);
        Dv = nL.h("Lkbjb546DZ5H", -291998887);
        Dw = nL.h("vELEZD2dvLoD", -1107940135);
        Dx = nL.h("fcAFMMgQZjMmxhDnJQ2Jul8SJAkd+82waF/flQ==", 1441991019);
        Dy = nL.h("4Yb6f+ipC6Ll3nPkwhae7tCxs79uYr3opk/fWCFHDeTBkRDPcGih90UUV5ZD7RrDx9CZJATDPQs=", 1505313698);
        Dz = nL.h("QA7inlpjxA==", 976045648);
        DA = nL.h("1xbivrRpVQ==", 1575066261);
        DB = nL.h("AwInTFx0", 199332523);
        DC = nL.h("JnY9ke8UZHg=", -1510404756);
        DD = nL.h("ilA9qFOMgQ==", 1552265215);
        DE = nL.h("i3gT5zfaCOdb9TSoWlU=", -174587777);
        DF = nL.h("gX8l8ttMqtrCQEEIduKOQvSj", 1244264389);
        DG = nL.h("8PZ1Te4svmISk+6AuQ5qUwzkeq1aTP/EssI=", -1752147110);
        DH = nL.h("OcfnFP5irZK230ENv8c=", 1203952606);
        DI = nL.h("gYqlI2mFxye9AUQE1dCR8fgmsfc1Te3pndNmMqo7F2owU2b3gI8VZDqHu1srEGcaAETemYsBJneOEGDk6w==", 1329213411);
        DJ = nL.h("axmfjNQjqB9yYnTg3RGitP+eXmItIAt5ffNPDCsOXnhB", -312604857);
        DK = nL.h("/kXNdiBYEN0UD0+JNZI5zxcUwsF1Pbw=", 1736399792);
        DL = nL.h("3Tb5bTDOFqU=", 1053504730);
        DM = nL.h("CcodvCX9H0/SrC9ZhzifFaIn5B7M2Qn7Ug==", -934352160);
        DN = nL.h("8VDx2o+qSIY3oos=", 1509224770);
        DO = nL.h("Y8P+YuM=", -1646175161);
        DP = nL.h("7CpTGVqykXUPbC3E", -2072976118);
        DQ = nL.h("e97luaxz", -1430410271);
        DR = nL.h("82iXrxgN4BfpKR6BMQ==", 2076035686);
        DS = nL.h("pr/YMeIAyXM=", -100542031);
        DT = nL.h("kH3xUH0bpk/WWd4ph7hmAM8=", -1895667011);
        DU = nL.h("eX3jNPRhO5YaedC1Ue3/rek32w==", 412720106);
        DV = nL.h("QUgcV8cywK/qduBKZ2kSm2tPQ7k=", 1024959639);
        DW = nL.h("kUcM2ahmjfL+fjDY8smICPQnSHa6bivSgeg/EH4av9sux8nutTMJxXjv981Mn74JSrP7/w==", -544566325);
        DX = nL.h("19BHe/AtljphASQJo7TIQCkq8M1XsSal373gN5eOhoJtfenbL0Tlf0e1smyUJOQP+UwJ4hMOZw==", 755251407);
        DY = nL.h("1qJTR/l+43BI1LIwxGuU4JM7loh+RtSdOUlbhcS2csSJhFXCPnO1DXX4qBaj", 222520244);
        DZ = nL.h("1DQldx1SHSfcQ/VcTlGtWj8uUQaEkxg0aY17p6Ff+tAVpfxpnackPbnhIP/5", 2084110295);
        Ea = nL.h("Jz4VM9EFXdO8JlQ=", 663514183);
        Eb = nL.h("LGSAIDTiTOhuSuX9r7vLLILY", -1937951436);
        Ec = nL.h("+WXHzy1lVZk=", -1337072121);
        Ed = nL.h("xV5rhyuy7rCDsUH2y4R7IOtUwj/s7WM=", 1923756671);
        Ee = nL.h("zCJKZQyZk0l6", 1316557275);
        Ef = nL.h("XCjovXnuEL8AX6iulnIYqjVK47MZLuWhj45dU5BEbJ33W85Z1a6ToDbp", 385054626);
        Eg = nL.h("RfQaH6KJ/Q+sEVuAqgiGTjI=", 950813893);
        Eh = nL.h("rVdjZQPNt/wCcByVUvrshq3LCTOeGDUyY6/cyAyMMmkxYgEFLi5j", 1745182232);
        Ei = nL.h("3UoyG4b8tBV5++0z1KG3xakCZJDyU6gxwcu21g==", 369749656);
        Ej = nL.h("SaA7zAO3ETnc2hk5tPNCjv+EwsdlJW+MIqIWQT2eigzF971FwDRW79IyvL0fE/P/bg==", -1819290851);
        Ek = nL.h("VGgiDSUiyRkAij6Y1u6lxMI27nLBvUk7700gaYzp", 631977111);
        El = nL.h("9Jfsbk1oXCD5V81Q/DK/H+8N9oe5TM/lxUkBriNmar7L6YtvK031Teps", 422768172);
        Em = nL.h("htspWcomFEqeglO3W5c=", -1940271150);
        En = nL.h("uRXRCJFpBSWsPIbDclTDaNMJKt2XmRl3TJ3AnL18HQiUi7ht", 415584880);
        Eo = nL.h("WqS1OPv81vJsSA==", 1767991881);
        Ep = nL.h("gV0nVFJ3krkLsuq1DFwaF5zEw4rWMbBztl9Ixw==", 1298473970);
        Eq = nL.h("3Yk6+0Q=", 113233637);
        Er = nL.h("EqDZihnERZA=", -1234001401);
        Es = nL.h("ZA2ZMY/ShPD4Xx1BvCk=", 1116195025);
        Et = nL.h("LqP1RBdXc5Q=", -633403025);
        Eu = nL.h("PG8ShrQ+2e52hacwBSwM", 1951027592);
        Ev = nL.h("CdGxYwn3yZzguPx7QoQk+g==", -403452772);
        Ew = nL.h("cg4ARk0=", 1863357194);
        Ex = nL.h("B30MPHOWC0Q=", 1485078672);
        Ey = nL.h("fmtEuUANNjxGlkXz8NNxMUrPxD8BsXTY6QKmKAA/sFYbKCVdqH7FYJdtTXDNdbU8LA==", -2080940545);
        Ez = nL.h("2A/bFOO6gi5Db1eE", 1395588658);
        EA = nL.h("RZF8x+cAzTDv0TIwL8hN5RjH5hGebDcQCu66akB2G1RtI4+kbf+guDEL4ws/L+aOMX/X19l0r4f6zx7y/J9o8AypjyTkMZ8y", -368860207);
        EB = nL.h("iwmo4Hu+cPjEUDiMMZxy/GU2mnJmBQucE+SnxIjL5a2Y9BnxKeOoLPlJZD8LtY8KZw==", -442458025);
        EC = nL.h("w9we0Yem8Z7uDdMn/2J/F9ve2EGK6KT5jUTaVQ==", -1454012237);
        ED = nL.h("QyeIQA3R+u8tpfZdmwVAb6wT4NdMxAdOknig+HGsVAXRI2Dokj0XK6dZMevBotJEvn4rlg==", -1319852188);
        EE = nL.h("Ezcc2ie36voxVMNPDs9SVxnXTfw3dzfz/MnBXQPbYMTKuLE=", 349792615);
        EF = nL.h("dMXHazDmgv5iCVZtH6mC7oYcqT00C4IOmA==", 1444505354);
        EG = nL.h("d92otmHk7Rssg9k1CyRNmDIcA/9hG2en3aFKAvFjNz4HefAjrIq/zL36hA==", 1758817517);
        EH = nL.h("VelVsGWR2wdstZlWsOVIb1G2gf66", 484598574);
        EI = nL.h("vYQP2xMTcm2/1tAhgZHaMi+9JySJdh5ugMkelSTkkdqIwpcuezjI", -338497898);
        EJ = nL.h("+7Rtra3+Jgxc/+whVSKT03JdqdDaHGh+feEFxm9dcQ==", 1334681441);
        EK = nL.h("sx17UsQ5/g==", -982943582);
        EL = nL.h("OOQiOhR2ekCN6w==", 1521901079);
        EN = nL.h("EQRM0jg=", -1674252489);
        EO = nL.h("3NLx1xIj", -590062809);
        EP = nL.h("kj326mrliG/92nll7Vgd6orCNUj3h5D68pj9", -59496660);
        EQ = nL.h("wH+50vVWpRWLDDVSWpglm/rBxHBjXgwPQ1gDkQ==", -1296604775);
        ER = nL.h("/Jqdv+wwl0Fb2lziK5tt2/QhuW/SK6ZLNy1uJJQq/UULC/WVXvX0CAvpljU=", 1430911922);
        ES = nL.h("34ZL2MVlx0SXBzTxmPIxQVakCdlYXKK2I8qWE/LhMbER62P0HjjgtntMvPbxQjHv1hdmAJ12PyJv", 1617323409);
        ET = nL.h("Bcp4z13sZ6HsjdqeoQ3Va4zswvSw7sdQDmaPIbTpMJrMmQ==", -1127227016);
        EU = nL.h("PDuJt/CApQ==", -1003956035);
        EV = nL.h("oPbDMYg8Y4l1zqW0+HtRUHGh4xvg3pElWM+42TycYuUO2n+9", -719558487);
        EW = nL.h("UWrldLthuck2j4G8N+PxjK4uKA==", 1068767145);
        EX = nL.h("VupjZaVv2SOh4Q==", -274501392);
        EY = nL.h("GpsnudnLAA==", 121984064);
        EZ = nL.h("pZvW8b2gIFtiDCfZ", 1012064431);
        Fa = nL.h("H4UfZ2oPwPjMY4wsBvTvTOY=", 2133540212);
        Fb = nL.h("xDWPCiDagKBzucLJ1RqbJACgp5OgVuYa/FAIHAgifeJ7ZHXvu4te0q+wKXevvAHXgPc0", 1896274758);
        Fc = nL.h("yw2VGZVB0eDbTw==", -259362187);
        Fd = nL.h("NW5kvxu+AcQ0U9Rw", 1347223956);
        Fe = nL.h("YE2kaZTatA==", -1591734476);
        Ff = nL.h("PgcLy/CKqQ==", -1917739388);
        Fg = nL.h("VoOHSh6xPwfj1MVk", -1654782738);
        Fh = nL.h("7YtJj0OF34aCPg==", 1546816756);
        Fi = nL.h("EfIWfqIb/vaCrAikIBs2d2c=", 1330681039);
        Fj = nL.h("rSgY81Ya2MiZYkQb", 12631359);
        Fk = nL.h("afni4vZSEvM=", -1753134392);
        Fl = nL.h("fCOC1bxHbCe2", -322199659);
        Fm = nL.h("KViKkucFU6i3", -512284391);
        Fn = nL.h("ZlPrFsCP1uV+UnukaEs8GNI=", -1782285494);
        Fo = nL.h("2xktypzgme5JA+E=", 530063497);
        Fp = nL.h("qrLHX/iV", 1116235554);
        Fq = nL.h("ljIdJczgcd1uuLZEyLRbuA==", 1674004826);
        Fr = nL.h("xJ41et8y4z0JA37sRkW/Myzo/eLrERnL/jbwe5Ys8gr7ALbVkevHqr0RKvR+", 1509241382);
        Fs = nL.h("1ykHQxG8KIGpjCp/7wUMydaqx7+fd5PGV9LSIR25xW3K8IvL1Npkqe3um/myOJwEtR2sCYupQA==", 488492144);
        Ft = nL.h("42Ieku4PYsliN2Fqu/48cp4HtxQ3phup", -587209087);
        Fu = nL.h("jwYu9OQSGC8xHsxpEROpSl5Plg/OUmtigOY=", -291793829);
        Fv = nL.h("pMw99I/Bv3g=", -1143699231);
        Fw = nL.h("yxXBFjs10kVio+KNtOriEq2wURwRm+4F/iN//yVrFBhwAzBa9zfBPlniXyXTrZc=", 2056165995);
        Fx = nL.h("dACLINqOcLoCiLhn", -1435252795);
        Fy = nL.h("2yypc5wQ", 1036260415);
        Fz = nL.h("PBqGl2xB8FfUOQrVgVWU2OLEg324ATpI8ZM=", 370708723);
        FA = nL.h("yLU=", 1795434724);
        FB = nL.h("cmHn0iInBiC5", 13528648);
        FC = nL.h("qQ==", 1097496953);
        FD = nL.h("UpDstLiGpo5A8Z75RxRY+UmQ4MuXr2Lazi/MCCDoYHxqIuwDwZGcPnTsCp9fSjkAo9bq69gELDUsbbU=", 1700101506);
        FE = nL.h("j0tQd7ae0zOJZQ6CZv8EGisRYphKJsc=", -824623161);
        FF = nL.h("0X//xq4hMovG198UNPMPaqUQzHT81Z7dKjvnkXZkJEO+wtDd0TzBtOu1i6ADEyYHId0hIg2ltbRYgzmBQ0rEN6662QdXScXRb2AAq+lZSQ==", -1607899354);
        FG = nL.h("G5jx6Mz1y/KZMRe4", -185638447);
        FH = nL.h("mi+0yQ==", -849751174);
        FI = nL.h("a0uLWTY=", 404127242);
        FJ = nL.h("HKBwI3HjFAs=", -594259934);
        FK = nL.h("5Mq3A9zXMQ==", 1244033146);
        FL = nL.h("A96V1MbPXbKX", 1167080254);
        FM = nL.h("6c9jvywFbs1LEg==", 1874367016);
        FN = nL.h("Gc/tX6XL3w==", -1666423656);
        FO = nL.h("DrpguFepvQHyzekkPTLlRQWqsyi2AgLy5VQ=", -1615879826);
        FP = nL.h("Kru8PAkm+kb/iRgxFm4=", -1123148264);
        FQ = nL.h("SUSxE0Kot8Yk7CTJ8w==", 265115707);
        FR = nL.h("oTad6hncGSMWJDy+8LfLn1AJjHo=", -986701786);
        FS = nL.h("56IpUExtoB1tTQ==", 1669342633);
        FT = nL.h("+/vASS5iemJQlUR2j09LKi8xqQ==", 897117376);
        FU = nL.h("sdIbv0nNlFMZA+De6vRcxKEvHg==", -202417360);
        FV = nL.h("81/shQ==", -1019813925);
        FW = nL.h("vPIezEYDQHLe+Og=", -1681288823);
        FX = nL.h("aMONmqDk", 689010535);
        FY = nL.h("1cPXzjBO", -1225364087);
        FZ = nL.h("I8iPkw==", -993506446);
        Ga = nL.h("/gr54chv", -971013244);
        Gb = nL.h("bC+Q2CWkJdEqvNALSVRcaoVAJK1DFiMXlFeVCuspo54EDcHA+wsurCKspgWa/DbuDLlsopAEH8m5Eg==", 1972091718);
        Gc = nL.h("YFfSv8mbUTLOpQSZd/LTFnHExQa1", -601912108);
        Gd = nL.h("PtqciH8Q", -150625470);
        Ge = nL.h("p0RteGLrfDEFnP2VN6BjV8F7OXvklYtHFMCouXl5fYc=", 2081820801);
        Gf = nL.h("GR2T1ELStdkj5i1s", 1681667480);
        Gg = nL.h("bKzfaHXENy2gJZRdqJosg3xBOeKzsg==", -347260901);
        Gh = nL.h("yZXn/pPsw/r7oeykAs20tlsYkjB48jWiZ63nTME1Czr7", -248593199);
        Gi = nL.h("+Gzf8p4F2YT9jQ==", 318814113);
        Gj = nL.h("73adlfE=", -1655661276);
        Gk = nL.h("8bSghR2g4dkpVeCv+uQpsFfbdhfAGzR9kaaMbxGWamf4zxzx", -818045334);
        Gl = nL.h("DmoxUuZS4SHmL/K1qzFRFAEUnd5/9ES70rtdg4tClj0LQaaSY6/5rosqhyCT1l7pq8Hi", 844628720);
        Gm = nL.h("DzAxS7/QW9xn8zVsPw==", 380932346);
        Gn = nL.h("i3xxxQipzUcAJy0J", 858526082);
        Go = nL.h("JopHw91LiEoE7w==", -758878647);
        Gp = nL.h("hzwu51jl", -1742515032);
        Gq = nL.h("GT5YUw8=", 150119446);
        Gr = nL.h("Zd7WxPARz9gvoIWVhT6Fa0A+Ols8ud0eMYUZBfJWvOUj7TLinyx/uRW/6OKmjtfm5I17vJWMBEQ=", 1427311441);
        Gs = nL.h("28+xPGomBdQSlx7Whj1saVy0paqjpAQxI8WikRxbjTY=", 1418223577);
        Gt = nL.h("HJYgUMko", 1845216559);
        Gu = nL.h("pXu0IICS4BGPk9A=", -1470264133);
        Gv = nL.h("tGt0uUEpw6ArDa64ErM7zQ3/GsxdyI9baZNg3sg=", 1289172055);
        Gw = nL.h("Trtr16gM94g=", 2121373507);
        Gx = nL.h("Lg==", 842915328);
        Gy = nL.h("Cftuomx+xOc7xZrGuGZgAGtwx33If7oZtIiHROsc1rALb9Wk71VAUw0=", 789194136);
        Gz = nL.h("dVtugllUZwlzT8+COvPOJFuqzil58UPJXUq/PokcfeQv+Xzunw==", -797687446);
        GA = nL.h("BtFZjaWtqmMcLDshLUoYHGuJM3jaG5+bnNJjPJLuLxKWzAZa7TXsNhR1LnarGBHFb7m0iPwGvpxLcv8z", -212228462);
        GB = nL.h("D3u2VdUma7aeLacL", -882263584);
        GC = nL.h("tHasjg==", -1190829863);
        GD = nL.h("6tdU", -372112053);
        GE = nL.h("i0X8djIe", -2084764597);
        GF = nL.h("IhoQRmia8A==", -757411193);
        GG = nL.h("jaNliUQ=", 1071166117);
        GH = nL.h("QJBkOdZvvUUfIN1pYkqeILkrmBM=", -1234604423);
        GI = nL.h("UFmezqctjG6OGX3eERCOod6ixw==", 633596555);
        GJ = nL.h("J8rcMY98Ng==", 727406535);
        GK = nL.h("dCRr0zsAsA==", 814757081);
        GL = nL.h("ccd32w==", 588616147);
        GM = nL.h("x731aH0=", -120521470);
        GN = nL.h("o4CcaIhrYhlfj5U8vA6o6xV0rIlznlqgM0yCXYCAn5SvDGuHEC3/", -935342779);
        GO = nL.h("3rno8Oh6LfEZ2oYkjDhQoqnPGfs=", -1387806489);
        GP = nL.h("Z4AzJsvi", -919800844);
        GQ = nL.h("bllCs0VQCUg=", -1007084470);
        GR = nL.h("g9SO1Mt34rr1Lebm97/XiJ3VMbPWmAfYMuqzuA==", 1738019212);
        GS = nL.h("ouLpt6/ocUBOJHJGpINCGfhlA/pMrnVs8DVkEjvxY6PGIhptq4fTANJbxp/Xfb7KOrvzzEGkYWmscnvXQi19+j6VmYF3rFSDEg==", -1174379744);
        GT = nL.h("0/KtAsww5vh4WK9LKNc=", -1521030210);
        GU = nL.h("GxMyn/rcF5f1Gfta1acSb3r7tkmWtGaEx92bdy/iIvVan50ALw==", -656692422);
        GV = nL.h("LMwNrcASIcdFlXOJEQnJGGlfnLEELJ44dnw/lVamKQ==", 1413928954);
        GW = nL.h("eBFmsZaSce07Q1NxPgsgJ4DD3zReDpnXwgEMj1NwTXszV3osl0Oc1Forhw==", 864311992);
        GX = nL.h("BIChaIgKeUa3iMXusaydDLNPwAooZBhEW5kvQi0c27fxQ0G7sY0FlYfmnqPUXTkWyL1WnYfiFY9puWXagrmk0l9MZIc1Anl8wBKy", -238225223);
        GY = nL.h("lMOZLi2ky2F8kwpM7NIgthjPvncp9x4=", 741739027);
        GZ = nL.h("a8xreHykaFTPzXFRGfguRHC3tN7/jdmL5fX2tu57FsRABsw9RxHTKlH1E3uSzI0=", 299538206);
        Ha = nL.h("KMntO9X6kyG7d4jFGjqTrM2YAqc=", -2050161851);
        Hb = nL.h("LiD0EMBE5CaTBKbgEaExp8/rSK3QDjGBRPov5PGEPReYtFyhCLUMzN2ctvNmHO657uE5mcFN3nfQBrXQeaLz2g==", 1560797148);
        Hc = nL.h("G6ffwIw2T8nPOFE7q9KOSg==", -1675969126);
        Hd = nL.h("LdPepVZh7qbmBCFmYAUMri5hiNCrDkUh5DBM2ERvXiO+dx0cgMG+yBpqqg==", -497186300);
        He = nL.h("OzHizEkra4bs14VP6w==", -279660220);
        Hf = nL.h("1Q==", 2044529836);
        Hg = nL.h("+rS7zJKwSmHnIOkVgboaRmRlbQ==", 1447519693);
        Hh = nL.h("fNy+HesJalVQ0Y8cY6WlPzvwqOYRjnRkz0UWz0glKCc0yXPXvv/hSssZD942DuOiWb9ZH38Tcg==", -350846267);
        Hi = nL.h("bCL74pkxfQ==", -997639911);
        Hj = nL.h("cGSEpgPsF+jTlbCZsnLo4w==", -83583963);
        Hk = nL.h("ftUcpHBKz1oKlSW7cOg=", 353589617);
        Hl = nL.h("2nK6wpdsAhCOdBPS3JQ=", 704122238);
        Hm = nL.h("6mjJ6Ai2eTc+aAU6EmXlRLK1+5s9cAZjDN7PaTcl/hPP9EXbvZYb5E7HDaA=", 1355688940);
        Hn = nL.h("NoE10UmHI39gmipr0wNC82/ska/u+3OZDmqUgIIawzylec9pS9GIS/lfSif5BZiI+uiWNUratW3R", 1804551225);
        Ho = nL.h("tcaSToH7O/0EUE5osKA0pQkyc1Y5DJ3C8AiY8Ss=", -151403022);
        Hp = nL.h("n5neHuMH8XVZaA7eG/gVVWCXEFB+zz6zg2YF5gJe", -1228363972);
        Hq = nL.h("oDmptFEsNZSUaRJcAuXg+cuRxLN8cq6oukXmti/R0PFVK+Aeemil1g==", 1823484581);
        Hr = nL.h("uIKnLg4w478=", -1528971828);
        Hs = nL.h("wYsyrVvJtAFmFwXis/jyx1r/fO0=", -1554635360);
        Ht = nL.h("YNDu", -1852513849);
        Hu = nL.h("GqNGupV1eacAx+wn303NxixG8ieNOaBLNAda11tR6kuI4kJVJZUekpmVkb9osABZQ0hhQfBMwiP3", -1538324128);
        Hv = nL.h("5bTNjhRdMp0w1WT5dgJ8XKkj/xONe3lbeQXhkSZk", 1098566059);
        Hw = nL.h("LgCXJ43KaE8D/hJ+k07o+kXIkw4=", -238121767);
        Hx = nL.h("JaM4cqRzxzby/Vt9KQmas6KRAhCpXApWdX4=", 704751741);
        Hy = nL.h("lEha7/Ot92UOL7vKwScnileViGa/DC8yre03G1aJLWUwDA==", 1919422992);
        Hz = nL.h("r3iEBZ6ESzG7yMwMsPrd", -988917633);
        HA = nL.h("Qccmy4c52CKeuLHW8O/4sdlxi7BGYX6OKc4p82ArT2RqbrvTkpdcD93E/GC8K28ladrmC8Mo", -822486623);
        HB = nL.h("0q44pEe3ffY=", 410931887);
        HC = nL.h("gAG0+G0CBYTjgS2JbGfnJg==", -1541249132);
        HD = nL.h("TGhyZ9dAre+baYSE5/ioYKmbS35El0gV6GYhkUdsHekkUNcntsDgYGJHuskYJ8s63Xu3NuO4m0U=", 219807435);
        HE = nL.h("+k8KSoEAN5hsyA==", -1886926706);
        HF = nL.h("x8pRnGMm7c0=", 285595052);
        HG = nL.h("TGxM+/ybfqIV3j6rFLtz8uArSvSgWroCZE8gBfNCBB9ZB4gyB/s0/kmzz9E4rbI+Ig8bipbTwyTsIFki+TqbqfATOtE=", 2069190035);
        HH = nL.h("QhAmjTHNl6hNFJv2uTcYi7dSaC+QJWA6RVhlsb0rSeql2aivoeC+FyDjpebc", -512569505);
        HI = nL.h("rHB9s/X+9w==", -1056671206);
        HJ = nL.h("wb3KjZaM6hardSzQZxEuJZ/ckBiRGM7c9N7yjPIS48XF20/FYB2TgiU=", 330219153);
        HK = nL.h("cUkcBdP0aDb9E23gtteG6sXeAMd7HHvS0Wy4wzgkV5JbjmwU1qAyjCW1ow==", 783360728);
        HL = nL.h("12U4zK4TbRoj3q/M+IRVU/VckeeOfQRyTg==", 773415803);
        HM = nL.h("fg4hC6Qv5JXiPzxZG2BsqEUvEL6HGM1wa/Y=", -1412105769);
        HN = nL.h("fQ==", -1128537921);
        HO = nL.h("Wg==", 742104925);
        HP = nL.h("lPo=", -443586258);
        HQ = nL.h("pEJzOgpE/w==", -729035142);
        HR = nL.h("wFU7", -2079893441);
        HS = nL.h("97fs", -1495951007);
        HT = nL.h("ukk=", 1033288647);
        HU = nL.h("xtdYAO4dxkrErHNhGoTNjVFe", 718901023);
        HV = nL.h("6eB0Rf4ucIQ3dmByuxUbNkzn", 659485785);
        HW = nL.h("YRBANcKK3t+J86+iYOalAhwXYXUTqc7NLmaHztdz", -628577218);
        HX = nL.h("rS5COpuezpIqWr45jHz5HpSFW9fgkNPZ65zfiQM7fiSzj5+HFv+iOc9ABg==", 1306185262);
        HY = nL.h("TgNJWtm44NTnf1L0cOmW7EwocAOJsmTTU2YYFN6gvPaPbt7sTfXDdJzKK7/BVPn8j7JT8A==", -955590314);
        HZ = nL.h("3lrS8lA2wxi3UqUdnaOUvJSxRkqPJrPNIgcdT0h6", 25024228);
        Ia = nL.h("g2lE61hqmYia/iN06OIaA5yO8i9FAfOEq3ogmB+LGYLmEds+xcm5WE5osQ==", 1006165268);
        Ib = nL.h("oyQ7ZLicHnVJ1JEdNNMsU0gXOZdKPpZVDPGDIv563QGf8H8vOPJq0AN46tYpquS649pJUb8=", 1317252602);
        Ic = nL.h("Vnz3OQ==", -1737984099);
        Id = nL.h("9kwGUrqZ2vPGnw==", 429867429);
        Ie = nL.h("+w==", 1470560443);
        If = nL.h("PjiPtQ==", -290290131);
        Ig = nL.h("pqc=", 571342342);
        Ih = nL.h("Yg==", -623887269);
        Ii = nL.h("vw==", 1930610337);
        Ij = nL.h("gih4", -1535316796);
        Ik = nL.h("OQ==", -104047523);
        Il = nL.h("LcDf6NnKu9s=", 1540212389);
        Im = nL.h("FIIbbJ4NpQ==", 1912145697);
        In = nL.h("Q54yIQ==", 224951031);
        Io = nL.h("4PQ3V2c=", -2139889271);
        Ip = nL.h("15r0lQ==", -130758944);
        Iq = nL.h("DsqP+Q==", -1561639553);
        Ir = nL.h("qw==", -926951626);
        Is = nL.h("PcHjzcxLFkISUX+aqwI=", 1921303889);
        It = nL.h("48qHhv+ldCHW/UR41U7W", -535205990);
        Iu = nL.h("3Clm", -406790538);
        Iv = nL.h("pi0=", -1082774806);
        Iw = nL.h("wjqFnA==", 348864647);
        Ix = nL.h("tck=", 1672426079);
        Iy = nL.h("Dq+SvThXO/c6DA==", -231929471);
        Iz = nL.h("OgATwemWLwY=", 1591271728);
        IA = nL.h("TMIx5IQNm+8=", 2062045170);
        IB = nL.h("UyyDs+QFr2NEw75KQZ7rwnBeVuGATN7q/iuB", 1549681599);
        IC = nL.h("XxMuQQ==", 340991672);
        IE = nL.h("5n8E", 1488765047);
        IF = nL.h("Z+YN/1ltX3pNTrIGGQ==", -1188917423);
        IG = nL.h("/ls3Y+k=", -1599302008);
        IH = nL.h("s9vHl3vkDdArbvhxdJFgS5aaWHV8mjvSL+1wSuBHIe+v4d5G6JvTTg==", 2004434618);
        II = nL.h("ZTwXI1wLqhneH/Bgvt5P2Frn11uapxdGFiBjpVv7", 1279976628);
        IJ = nL.h("B+f1d45iciz/DDHZ20sWKHZqM9eDcLO5+zJPyHR4YTZzZIucwUW7jknSrlYWfTZIZ5VdtmSpuUOnjUUG07h7N6STjnH3QSFSnA==", 1534948255);
        IK = nL.h("NElai0swZBBralGfL1I=", -1954240669);
        IL = nL.h("NqisYkdJbRoomDOUVg==", -271396453);
        IM = nL.h("c12Sdw==", 2099818390);
        IN = nL.h("DT0=", -1825287030);
        IO = nL.h("s6UsJIy3WfF7fiCrT1eEI5Tezz8Rotz7W7Vfk5I9hcuqZj7ifiE=", 948695641);
        IP = nL.h("X9p54MM7IfBeMWcIrYIpYcp1+Mk=", 634413052);
        IQ = nL.h("2xhIBKxO8p+8mz5JHWPB2g==", 1080919693);
        IR = nL.h("NGwt+yjKi+5Ok78C", -417002468);
        IS = nL.h("ORcieso8KA==", 1172357212);
        IT = nL.h("u4gQnmc4ONUOrfaa7k0AX8NEOnQA", 430551954);
        IU = nL.h("aShChSnyEbpKS8p7bvkJBwo6nhKKmiCKjN9MhA==", -1140792553);
        IV = nL.h("MDALI1U=", -2077454368);
        IW = nL.h("29cs8vpU5c0p", 233495647);
        IX = nL.h("lp+p56WDbuFk0PZbXWPhUb6lkVDFdn4=", -209285784);
        IY = nL.h("b3Dc/3Fx4jNbF+w4vMsNi0TgJT8F5ASf+uo=", -1744663616);
        IZ = nL.h("uXhJnZs=", 1461900578);
        Ja = nL.h("Hx3ljauK0KiyoPczgA==", 1799964361);
        Jb = nL.h("gMs3yEzrPa/CZzhB5UY=", 1935054307);
        Jc = nL.h("f8QPjRI=", 487109841);
        Jd = nL.h("4/omDSSoKp4=", 2014473033);
        Je = nL.h("WscnGDzoXY4=", -1189171672);
        Jf = nL.h("C2Dplg==", 550508435);
        Jg = nL.h("FjZ1jn9UdzLfufH6e8e5", -1765346648);
        Jh = nL.h("ANR00ghoaROHHQ==", 1762471508);
        Ji = nL.h("GhPzoFb9IgVaKKiQV/cZtMY=", -1396668133);
        Jj = nL.h("7FM1VwdNoZb192ajRSE=", 1496236199);
        Jk = nL.h("xwbeyLAbe/MT", -636039517);
        Jl = nL.h("eDp0zwYcPxIk", -1997910509);
        Jm = nL.h("TFpo1pIPCUu6", 1500551880);
        Jn = nL.h("q3BBWHar3qS4yX/8IQ==", -1829349666);
        Jo = nL.h("G7n2MqFket557w==", -1719653352);
        Jp = nL.h("Jz5wn1r4hdodzMm7hyjkyrqEP6iptu6URV/ZdC2HIUM=", -569912761);
        Jq = nL.h("nRKmTlKGiCUP7H0udQZuHA2uAZ3gnpn89iO/mgI=", 1405541585);
        Jr = nL.h("I0H0fGQoLMH2", -897161897);
        Js = nL.h("gdoWhsAG1jD8XqhvP2wR+uyVOA==", -674812417);
        Jt = nL.h("iCnOLFQj5rThiYcYfaqn", 1247322690);
        Ju = nL.h("pJNdoM69zX6W9ynqns0=", 1883933307);
        Jv = nL.h("9YdFXYGU5sYc", -1266900010);
        Jw = nL.h("s/fMZTnW450RbX7Z", -2146679551);
        Jx = nL.h("rbXbXFvZMagLaWQQMaTRLg==", 159791540);
        Jy = nL.h("LozkA6ZL8U0=", 84692820);
        Jz = nL.h("hIJX+ovBn+8Cokc=", -883768611);
        JA = nL.h("S0W5i63Sh1GT9SKEc2gi/NYvpQZvLN9VJ4hHJis+QKZhJZUTYF+2qqOXtfImowkWqILhtdPCmdd1HlE=", -29451081);
        JB = nL.h("F4jxKGU=", 248748850);
        JC = nL.h("5/WO9/MCVoMuJz3f4gWSrELXWQZxTrsze53K1NQis5RKCyRe3+LFPqj5oJncupPnPwBHIdGU", 2036988535);
        JD = nL.h("0Yd5bgChCQddhQqUIDnCryZKP8vZDuCIIzTEzzROTggY6MxUxHjkuZKhLrbKo/Q=", 1565909491);
        JE = nL.h("1qzsFTQPqyzr7Hu3w2rSC2t34nYaZH67O70UVIBq6h7IflEQrQ==", 2082010706);
        JF = nL.h("+Qw8Gd2NCb2V", 1421721575);
        JG = nL.h("9sTS+fjAzxMwMw==", 523085346);
        JH = nL.h("EIWFpACXCr8jK6adFsJf7PTXiKMH+VUtmRCNcDYBLFWRPRStf6goD2MhOy5u", 1293192938);
        JI = nL.h("0ucY2B6eSnVjCwqvKahd3FaqCRWkWGHHPCvKE4Gf0btcvllOdZI=", -1271811965);
        JJ = nL.h("IHaJtam5WYp0Zj30vUDBS8w4kibtZHQPbcwjM5mBmQKDawxt68z9F1w35uQ=", -1642241273);
        JK = nL.h("OXBsbOz6rEbYr6I=", 30980974);
        JL = nL.h("k0+dFvFk8lVGnrrqSJoLBiw7M9Fg3DMMtMmkLOYgBR6psA6A3MSvCvo=", -474422617);
        JM = nL.h("IFnDPMx8OdC6ICLDaIyNXSnwHyQbYBoxcLy9zA==", 1024208313);
        JN = nL.h("WOr6DUIdCJUs0NCQ275rLXSOepZadEfsZgi/", 874354161);
        JO = nL.h("F/HC5+96P9v9G08Aje79HjjWpxaW0GtxvQ==", -2108590059);
        JP = nL.h("E+FJXBcOEG4mgBaIG85wy2RfA1jt+Mv273m3+DVORdJm1cBx/HKTYXs6rQI=", 652120766);
        JQ = nL.h("s5BBFMW1m0n5sEfZCivM91s9Fe1Nn38=", -742156487);
        JR = nL.h("1NSBInUCS7LLcpTHV5v9BL/A38Ox/ASM+GRb", 736929009);
        JS = nL.h("WAri5eDCTBgxfrW/RQI=", 941803695);
        JT = nL.h("WlrNz9kI0Fxa4HU=", 759729168);
        JU = nL.h("kyDeSow5Jg==", -2037342546);
        JV = nL.h("/npVd2SRXlk=", 19797815);
        JW = nL.h("xA64rbEFjEGtVzBB", 426073320);
        JX = nL.h("gJHeIPlz3KyFGnM+O//HZ6VoJCHX", 141082380);
        JY = nL.h("JMXPCIERX78LWF9UpSEeFUfvO0Zgrg==", 1196461232);
        JZ = nL.h("HFws+qeS", 2085072218);
        Ka = nL.h("ylZ3I6lNVq4=", -839340169);
        Kb = nL.h("7EYJoyLn5HudyabeYaCtC1i2", -320593195);
        Kc = nL.h("n7j44E1GdX8zPkjlnd9OYuUpGE5N9sP+J1Tiy8PXBHlEAhDgIhzq6EG9aSH7fVad5A==", -619525599);
        Kd = nL.h("71YFYwxJ1/FbN4JYLO51F3IqqMOGTtWUN027qCzVkQeRRD1mdbWO39l5t45oOnigzqBg", -54342495);
        Ke = nL.h("vlX2k25JF9J3NMlajL0DRCDbGIyluVXVXIpKQHOtP6CN0UYZDwj6Ok5ywgd0oXJNlrbrXNSZag==", 716891531);
        Kf = nL.h("ZsXIx8cY5IFcLwyqjt1NGw==", -1138008961);
        Kg = nL.h("LWJCfZif9yUy+0cSki58w978/epS8alveqX6a+pR9wivMblnEfZ5CZU+oS0eQI6dQO6oVWBL7FQd58ay", -1847758392);
        Kh = nL.h("gkHxfc/DWqQ2CshkfNr2+NxkesX3B3HFetBmblgcf7SvGrcXAG1nH+00", 703946873);
        Ki = nL.h("Zdo=", 351608659);
        Kj = nL.h("ZsxkkL0n/R3Aqh2EHf4fafi/C+Q934HNhq9f/GXi8g==", -285740465);
        Kk = nL.h("frfkl+WxZb8a5icxG3I0+nMZyqcCPQ==", -1822153571);
        Kl = nL.h("jS+QL6dC8MtOpqXKMn7mwE97r3fRlA==", 1542712088);
        Km = nL.h("cKy7o0SWp2Eh", -94731344);
        Kn = nL.h("FyqOANg8vEnwRQXbpxaEaPntrnyMCTNMZEh1+i1lBeX17RhbYJg+extEg6kxF94iRxXfAC5s", -963866329);
        Ko = nL.h("Fuq/Aqt9oL0kj/AVuKaqU6CzMWxMsPU=", -1338978164);
        Kp = nL.h("gSCcn08Xc8sP//WBzA==", -596183662);
        Kq = nL.h("x3mz49CibmjpE5/97yB9wL0n9oZSPzLMOllDa6E01N5VlUEWzWo=", -733161128);
        Kr = nL.h("rNoOwB5xXkxzHEXhUS/3cuGDIIeqLRDkq5EhL4wujV2fTTybCZ5IZawCcqVSFh0c+o4lkg==", -1068160751);
        Ks = nL.h("MT77gJCmFhHBejQp", -195865375);
        Kt = nL.h("5cQIOkxIi15UeeXJ1zbZSa1GEctN2eOgBv35ZTdTC/K8QxsWINUJ9ZJDp8WOW0M=", -1969349258);
        Ku = nL.h("WRL5NDMBjq+/K4hDLDRpOeA1icmGzSX2Q0jZQKDIhWDByJ5jxDCjmIR7Qn6ld5A=", 1202429908);
        Kv = nL.h("WbqZfXDEr3Hxn2YTIu/5rTdNQOAvTdanah6ODy4U0a6Mb5fRanAW", 380068804);
        Kw = nL.h("iHPmcth71IKqo7F9ROjUsaLqYrIDCAg=", 1803665607);
        Kx = nL.h("pQ5zvr7FvUHTB5ZJZw==", 1349272380);
        Ky = nL.h("X9nOQ0kHSa0KcPLwpbbWncfrTLI=", 2089477433);
        Kz = nL.h("lODoI2jYqmw=", 1367407254);
        KA = nL.h("eBIfaGzI05exwUpMk6U4bE9DDfg=", -533643459);
        KB = nL.h("sCsuBrOnEg==", 48499448);
        KC = nL.h("Odsvz6ucM8HQl0Wc", -2017003683);
        KD = nL.h("5Z8+d2eyt1wi5zA=", 1881681685);
        KE = nL.h("rR6nvwyJK6Me272MxXVsvWIwTVCtxXQsqg1R+2ovTM7mpDE=", -915687260);
        KF = nL.h("bivU0uYnYcLtJmj6hnFojTA=", -327739489);
        KG = nL.h("+yVwRVcGcmgNCRoZnC4=", -1041404926);
        KH = nL.h("vY9AwMJIN4Pk07hLxhX/grCCvx7dD1H5IOTC3/NOkYuQ", -740150643);
        KI = nL.h("MXCf5+h8xyG+FkXZ", 1430394298);
        KJ = nL.h("3Vr278zcma6BruLTfpfRXgL/ZpVR6jlZOWUphLvMwoDsCjNsnVKij0HPvsoW5Lo=", 1185343716);
        KK = nL.h("CTVKqtuc+Roz22bbM6ucmkb97C4DZDe6qglWIwZjI9YvHPZ6pe1zUrLEceE29WoJHnld", -2029002410);
        KL = nL.h("PtBkqKhl5eEZYO4pP2z1uD3EWgyQMJgDBdyA", 1868193031);
        KM = nL.h("pLignfm4BQWc3HGEkcRUQF/qUO0CxyiSdYV9XMKbNurm4e8=", 809054767);
        KN = nL.h("3ayfWVwc5pVU7qnAOvFsIrK9070NcNnTkA==", 1690684366);
        KO = nL.h("Bgg8+vtsQ10GcH+Mg0H/P2hK0NhgbQDkvQ==", -1239509804);
        KP = nL.h("ovOTCqdYyqtQ8QxJyQQVuE4xavE=", 717831551);
        KQ = nL.h("WDmiElgmJiLi", 1638636);
        KR = nL.h("qnhdw1AqzbPSDHn+lT7AmyKWxDlbCnPimvzb+twh", 1602952172);
        KS = nL.h("fKc8678WzX2HhH6sP0yR55BmXpC2jf4PG1aKpXK016Dq/rGsLlFvug==", -222083263);
        KT = nL.h("D+ZcKSurMl09TEPNgELILt9haZJhMio=", 1312629664);
        KU = nL.h("cQCOwTllMA==", 898712191);
        KV = nL.h("BeH8DwatL+EIGw==", 1055659124);
        KW = nL.h("liX2cRov0eU=", -996039718);
        KX = nL.h("7NQabxdOwmDG2gpoqtlg98Y1N960X9Lz/EEKPFEi", 2063599796);
        KY = nL.h("RMr3t3wvGIe01AQ3mgna+YR6HfHwFg6H6ZEMew==", 771494705);
        KZ = nL.h("TZLA7NyJXi34O4Hild0NVvmoJRwFj5T5cSoo0DHH", -1835153621);
        La = nL.h("IYYEGhd/5TAnT10bZj3VX2h5yDzN6rtKYVvADw==", -884641309);
        Lb = nL.h("PIKgvCQMPmy8j9RMDJcCcnJXzavlUOpi8aww", -2110080883);
        Lc = nL.h("j9+1VFxTWnQaOya3JvgTUAxGm9tF", -1034476479);
        Ld = nL.h("4spY4RjJgqyhlh9q+aJ9IFp9yJeTjeo=", 636505801);
        Le = nL.h("+fhmYx/lp3gLFgI+Lrn06E8lK41F5liia6REjJkCgRtRQow=", 1209748528);
        Lf = nL.h("bG1rmKeDvpBnUypEP0IZzsXiw47srqoYePA=", 1422571001);
        Lg = nL.h("Bdz7FsS4bnPLpdk=", 1643594834);
        Lh = nL.h("0waArQ==", -1567230531);
        Li = nL.h("sNBvA3dtOGBHvkdh36fCjOEqrQWPm6fnOgb4zHpqNC+b8/qywsWSGeNvbZbnRA==", 1897113903);
        Lj = nL.h("VJ2CYnRSO6LywvQ0BeydQY74jSu0mXqtSp3OSR8=", -86903849);
        Lk = nL.h("hUYtPadf1cZQuB4ZJrb95CLvJmmZHvU7YMH/37J+d1i5Wus1H89j65GcrXi0CI6vPe1JN/G/9RBTjK8Bjw==", -1249872068);
        Ll = nL.h("feepiSIVeDTM1be4nLJ4rTCGIp4uDcN2NOO6OZpkQxV72ESss6peljAFN7Tc3aZiSubd8zeE", 32828951);
        Lm = nL.h("kek5SqubllhPMcLCjsLQGhy5wPbydQiOr1g=", 1613921287);
        Ln = nL.h("q9fYtGopwuurfBI2w6v7I0VrFB5oen/T63MR6J0=", 1001994307);
        Lo = nL.h("syk1mDo/CfBfzrcgr0ebHqihgmtyccpaoPcqPg==", 750212484);
        Lp = nL.h("nqNnocbLrtVimItKRWhgpb+VDhg=", 1934683594);
        Lq = nL.h("VYdmQwnCICXvYGzT0SrurMxjLh5kGVrxTUu2ug==", -220548624);
        Lr = nL.h("JlYLazAB7RjkUdpgULuIFGi3i0k=", 284080608);
        Ls = nL.h("3E4wm7oGj4Rkc2NJ0rPX48gonyrt8Om+", 310629568);
        Lt = nL.h("n17LCwbSrE/ebMfQdg==", 1027417350);
        Lu = nL.h("0hUST+zS7S0J6dq1U5VKIGws14VWOBua2QInz0jlseKc+A==", -1975137880);
        Lv = nL.h("1Ty7FKzkf6ri2fQ=", -1607540280);
        Lw = nL.h("J7SVYw==", 389269807);
        Lx = nL.h("SgN4EvS26/YQ0k6Qfdnykce+7HllAldYewKUfpx4yEwlIujUxTymnix+8vGxCA==", -124111824);
        Ly = nL.h("oJC1qi87", 2095355284);
        Lz = nL.h("zGCTZCbbM290e8LTqmYux3hvFQ==", 715565686);
        LA = nL.h("ZQXDK18FfVURouNVFvcybmXlPzJhZGYq3N3CucDPgcR1sFv4a7tNEji4GPRiINOAd7qAT7wt", 1777197812);
        LB = nL.h("B88wjrVgCtiuRZqGJfxcuE9i/PXTZmxUexK3nCyQyQ9unGnhyF0dJhoW1eFYtmN0Tp+H", -259358616);
        LC = nL.h("RqtGEFIXGZtKnV63", -306977832);
        LD = nL.h("VlBLqEEEB1sy8syaqmMFIhY=", -1924338594);
        LE = nL.h("l7AXarhf3Plk8vMW", 1613197823);
        LF = nL.h("rya/Yf23lmBygrNXXcLNpIbD5HCJb4ToiihudKcoxGpxFgKvhwXo8IOJwG9LEaGCyQ==", 27786472);
        LG = nL.h("sGowC6B9MHDO/w==", -69113861);
        LH = nL.h("7tT65bkykoEXvkXJMpPJkkFqbxoyMXULxCGNW2/S9OPEtQbm2TluLg==", 636087194);
        LI = nL.h("2kugBw4j9Rk=", -1600759461);
        LJ = nL.h("vsnVV+OgZuLXIVZVkNKsNArI4iqkuXecFp32wj4y9iF+yjo2AUCId4ud", -161183083);
        LK = nL.h("GIEROARZVxoD0CgCmI8fZYZnDpx9rOTK6A==", -1882695493);
        LL = nL.h("fH+T/YFXHwUmzhkWlzYbtXQdmfz7nFUyBNuQCgbkEOM+6g9KgUg649ypKKDwx3HWVuViaQ==", -198377313);
        LM = nL.h("nb0teuCJkWIhiaq7xaZZBk/uywrvrpaNeK+OBXAmwkDoYg==", -1392230377);
        LN = nL.h("UG5OU+xcmllGvKumSiJ1hWm8OcYnIps=", 2138239144);
        LO = nL.h("SHgPZIAz78i2GOXYl6I/27uj6Wx9Cg==", 1783678279);
        uw = new DecimalFormat(Az);
        ux = Pattern.compile(LN, 2);
        uy = Pattern.compile(LO);
        uz = Collections.unmodifiableList(Arrays.asList(zC, xQ, HP, HS));
    }
}

