/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Sound
 *  org.bukkit.command.CommandSender
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.ClickType
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryDragEvent
 *  org.bukkit.event.player.AsyncPlayerChatEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.persistence.PersistentDataType
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.Template;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.practicebot.x.eD;
import com.sheldera.practicebot.x.eG;
import com.sheldera.practicebot.x.eK;
import com.sheldera.practicebot.x.eM;
import com.sheldera.practicebot.x.eN;
import com.sheldera.practicebot.x.eO;
import com.sheldera.practicebot.x.eQ;
import com.sheldera.practicebot.x.eY;
import com.sheldera.practicebot.x.eZ;
import com.sheldera.practicebot.x.fB;
import com.sheldera.practicebot.x.fH;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fK;
import com.sheldera.practicebot.x.fb;
import com.sheldera.practicebot.x.fc;
import com.sheldera.practicebot.x.ff;
import com.sheldera.practicebot.x.fg;
import com.sheldera.practicebot.x.fh;
import com.sheldera.practicebot.x.fi;
import com.sheldera.practicebot.x.fj;
import com.sheldera.practicebot.x.fk;
import com.sheldera.practicebot.x.fl;
import com.sheldera.practicebot.x.fu;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

final class fd
implements Listener {
    private static final int[] QK;
    private static final int[] QL;
    private static final int[] QM;
    private static final Map<Integer, Equipment$EquipmentSlot> QN;
    private final eD QO;
    private final eZ QP;
    private final Map<UUID, Long> QQ = new ConcurrentHashMap<UUID, Long>();
    private final eY QR;
    private final NamespacedKey QS;
    private final eK QT;
    private final Map<UUID, ff> QU = new ConcurrentHashMap<UUID, ff>();
    private final fl QV;
    private final fu QW;
    private final fI QX;
    private final Map<UUID, fi> QY = new ConcurrentHashMap<UUID, fi>();
    private final Map<UUID, fj> QZ = new ConcurrentHashMap<UUID, fj>();
    private final fw Ra;
    private final fk Rb;
    private final Set<UUID> Rc = ConcurrentHashMap.newKeySet();
    private final fH Rd;
    private static final /* synthetic */ String Re;
    private static final /* synthetic */ String Rf;
    private static final /* synthetic */ String Rg;
    private static final /* synthetic */ String Rh;
    private static final /* synthetic */ String Ri;
    private static final /* synthetic */ String Rj;
    private static final /* synthetic */ String Rk;
    private static final /* synthetic */ String Rl;
    private static final /* synthetic */ String Rm;
    private static final /* synthetic */ String Rn;
    private static final /* synthetic */ String Ro;
    private static final /* synthetic */ String Rp;
    private static final /* synthetic */ String Rq;
    private static final /* synthetic */ String Rr;
    private static final /* synthetic */ String Rs;
    private static final /* synthetic */ String Rt;
    private static final /* synthetic */ String Ru;
    private static final /* synthetic */ String Rv;
    private static final /* synthetic */ String Rw;
    private static final /* synthetic */ String Rx;
    private static final /* synthetic */ String Ry;
    private static final /* synthetic */ String Rz;
    private static final /* synthetic */ String RA;
    private static final /* synthetic */ String RB;
    private static final /* synthetic */ String RC;
    private static final /* synthetic */ String RD;
    private static final /* synthetic */ String RE;
    private static final /* synthetic */ String RF;
    private static final /* synthetic */ String RG;
    private static final /* synthetic */ String RH;
    private static final /* synthetic */ String RI;
    private static final /* synthetic */ String RJ;
    private static final /* synthetic */ String RK;
    private static final /* synthetic */ String RL;
    private static final /* synthetic */ String RM;
    private static final /* synthetic */ String RN;
    private static final /* synthetic */ String RO;
    private static final /* synthetic */ String RP;
    private static final /* synthetic */ String RQ;
    private static final /* synthetic */ String RR;
    private static final /* synthetic */ String RS;
    private static final /* synthetic */ String RT;
    private static final /* synthetic */ String RU;
    private static final /* synthetic */ String RV;
    private static final /* synthetic */ String RW;
    private static final /* synthetic */ String RX;
    private static final /* synthetic */ String RY;
    private static final /* synthetic */ String RZ;
    private static final /* synthetic */ String Sa;
    private static final /* synthetic */ String Sb;
    private static final /* synthetic */ String Sc;
    private static final /* synthetic */ String Sd;
    private static final /* synthetic */ String Se;
    private static final /* synthetic */ String Sf;
    private static final /* synthetic */ String Sg;
    private static final /* synthetic */ String Sh;
    private static final /* synthetic */ String Si;
    private static final /* synthetic */ String Sj;
    private static final /* synthetic */ String Sk;
    private static final /* synthetic */ String Sl;
    private static final /* synthetic */ String Sm;
    private static final /* synthetic */ String Sn;
    private static final /* synthetic */ String So;
    private static final /* synthetic */ String Sp;
    private static final /* synthetic */ String Sq;
    private static final /* synthetic */ String Sr;
    private static final /* synthetic */ String Ss;
    private static final /* synthetic */ String St;
    private static final /* synthetic */ String Su;
    private static final /* synthetic */ String Sv;
    private static final /* synthetic */ String Sw;
    private static final /* synthetic */ String Sx;
    private static final /* synthetic */ String Sy;
    private static final /* synthetic */ String Sz;
    private static final /* synthetic */ String SA;
    private static final /* synthetic */ String SB;
    private static final /* synthetic */ String SC;
    private static final /* synthetic */ String SD;
    private static final /* synthetic */ String SE;
    private static final /* synthetic */ String SF;
    private static final /* synthetic */ String SG;
    private static final /* synthetic */ String SH;
    private static final /* synthetic */ String SI;
    private static final /* synthetic */ String SJ;
    private static final /* synthetic */ String SK;
    private static final /* synthetic */ String SL;
    private static final /* synthetic */ String SM;
    private static final /* synthetic */ String SN;
    private static final /* synthetic */ String SO;
    private static final /* synthetic */ String SP;
    private static final /* synthetic */ String SQ;
    private static final /* synthetic */ String SR;
    private static final /* synthetic */ String SS;
    private static final /* synthetic */ String SU;
    private static final /* synthetic */ String SV;
    private static final /* synthetic */ String SW;
    private static final /* synthetic */ String SX;
    private static final /* synthetic */ String SY;
    private static final /* synthetic */ String SZ;
    private static final /* synthetic */ String Ta;
    private static final /* synthetic */ String Tb;
    private static final /* synthetic */ String Tc;
    private static final /* synthetic */ String Td;
    private static final /* synthetic */ String Te;
    private static final /* synthetic */ String Tf;
    private static final /* synthetic */ String Tg;
    private static final /* synthetic */ String Th;
    private static final /* synthetic */ String Ti;
    private static final /* synthetic */ String Tj;
    private static final /* synthetic */ String Tk;
    private static final /* synthetic */ String Tl;
    private static final /* synthetic */ String Tm;
    private static final /* synthetic */ String Tn;
    private static final /* synthetic */ String To;
    private static final /* synthetic */ String Tp;
    private static final /* synthetic */ String Tq;
    private static final /* synthetic */ String Tr;
    private static final /* synthetic */ String Ts;
    private static final /* synthetic */ String Tt;
    private static final /* synthetic */ String Tu;
    private static final /* synthetic */ String Tv;
    private static final /* synthetic */ String Tw;
    private static final /* synthetic */ String Tx;
    private static final /* synthetic */ String Ty;
    private static final /* synthetic */ String Tz;
    private static final /* synthetic */ String TA;
    private static final /* synthetic */ String TB;
    private static final /* synthetic */ String TC;
    private static final /* synthetic */ String TD;
    private static final /* synthetic */ String TE;
    private static final /* synthetic */ String TF;
    private static final /* synthetic */ String TG;
    private static final /* synthetic */ String TH;
    private static final /* synthetic */ String TI;
    private static final /* synthetic */ String TJ;
    private static final /* synthetic */ String TK;
    private static final /* synthetic */ String TL;
    private static final /* synthetic */ String TM;
    private static final /* synthetic */ String TN;
    private static final /* synthetic */ String TO;
    private static final /* synthetic */ String TP;
    private static final /* synthetic */ String TQ;
    private static final /* synthetic */ String TS;
    private static final /* synthetic */ String TT;
    private static final /* synthetic */ String TU;
    private static final /* synthetic */ String TV;
    private static final /* synthetic */ String TW;
    private static final /* synthetic */ String TX;
    private static final /* synthetic */ String TY;
    private static final /* synthetic */ String TZ;
    private static final /* synthetic */ String Ua;
    private static final /* synthetic */ String Ub;
    private static final /* synthetic */ String Uc;
    private static final /* synthetic */ String Ud;
    private static final /* synthetic */ String Ue;
    private static final /* synthetic */ String Uf;
    private static final /* synthetic */ String Ug;
    private static final /* synthetic */ String Uh;
    private static final /* synthetic */ String Ui;
    private static final /* synthetic */ String Uj;
    private static final /* synthetic */ String Uk;
    private static final /* synthetic */ String Ul;
    private static final /* synthetic */ String Um;
    private static final /* synthetic */ String Un;
    private static final /* synthetic */ String Uo;
    private static final /* synthetic */ String Up;
    private static final /* synthetic */ String Uq;
    private static final /* synthetic */ String Ur;
    private static final /* synthetic */ String Us;
    private static final /* synthetic */ String Ut;
    private static final /* synthetic */ String Uu;
    private static final /* synthetic */ String Uv;
    private static final /* synthetic */ String Uw;
    private static final /* synthetic */ String Ux;
    private static final /* synthetic */ String Uy;
    private static final /* synthetic */ String Uz;
    private static final /* synthetic */ String UA;
    private static final /* synthetic */ String UB;
    private static final /* synthetic */ String UC;
    private static final /* synthetic */ String UD;
    private static final /* synthetic */ String UE;
    private static final /* synthetic */ String UF;
    private static final /* synthetic */ String UG;
    private static final /* synthetic */ String UH;
    private static final /* synthetic */ String UJ;
    private static final /* synthetic */ String UK;
    private static final /* synthetic */ String UL;
    private static final /* synthetic */ String UM;
    private static final /* synthetic */ String UN;
    private static final /* synthetic */ String UO;
    private static final /* synthetic */ String UQ;
    private static final /* synthetic */ String UR;
    private static final /* synthetic */ String US;
    private static final /* synthetic */ String UT;
    private static final /* synthetic */ String UU;
    private static final /* synthetic */ String UV;
    private static final /* synthetic */ String UW;
    private static final /* synthetic */ String UX;
    private static final /* synthetic */ String UY;
    private static final /* synthetic */ String UZ;
    private static final /* synthetic */ String Va;
    private static final /* synthetic */ String Vb;
    private static final /* synthetic */ String Vc;
    private static final /* synthetic */ String Vd;
    private static final /* synthetic */ String Ve;
    private static final /* synthetic */ String Vf;
    private static final /* synthetic */ String Vg;
    private static final /* synthetic */ String Vh;
    private static final /* synthetic */ String Vi;
    private static final /* synthetic */ String Vj;
    private static final /* synthetic */ String Vk;
    private static final /* synthetic */ String Vl;
    private static final /* synthetic */ String Vm;
    private static final /* synthetic */ String Vn;
    private static final /* synthetic */ String Vo;
    private static final /* synthetic */ String Vp;
    private static final /* synthetic */ String Vq;
    private static final /* synthetic */ String Vr;
    private static final /* synthetic */ String Vs;
    private static final /* synthetic */ String Vt;
    private static final /* synthetic */ String Vu;
    private static final /* synthetic */ String Vv;
    private static final /* synthetic */ String Vw;
    private static final /* synthetic */ String Vx;
    private static final /* synthetic */ String Vy;
    private static final /* synthetic */ String Vz;
    private static final /* synthetic */ String VA;
    private static final /* synthetic */ String VB;
    private static final /* synthetic */ String VC;
    private static final /* synthetic */ String VD;
    private static final /* synthetic */ String VE;
    private static final /* synthetic */ String VF;
    private static final /* synthetic */ String VG;
    private static final /* synthetic */ String VH;
    private static final /* synthetic */ String VI;
    private static final /* synthetic */ String VJ;
    private static final /* synthetic */ String VK;
    private static final /* synthetic */ String VL;
    private static final /* synthetic */ String VM;
    private static final /* synthetic */ String VN;
    private static final /* synthetic */ String VO;
    private static final /* synthetic */ String VP;
    private static final /* synthetic */ String VQ;
    private static final /* synthetic */ String VR;
    private static final /* synthetic */ String VS;
    private static final /* synthetic */ String VT;
    private static final /* synthetic */ String VU;
    private static final /* synthetic */ String VV;
    private static final /* synthetic */ String VW;
    private static final /* synthetic */ String VX;
    private static final /* synthetic */ String VY;
    private static final /* synthetic */ String VZ;
    private static final /* synthetic */ String Wa;
    private static final /* synthetic */ String Wb;
    private static final /* synthetic */ String Wc;
    private static final /* synthetic */ String Wd;
    private static final /* synthetic */ String We;
    private static final /* synthetic */ String Wf;
    private static final /* synthetic */ String Wg;
    private static final /* synthetic */ String Wh;
    private static final /* synthetic */ String Wi;
    private static final /* synthetic */ String Wj;
    private static final /* synthetic */ String Wk;
    private static final /* synthetic */ String Wl;
    private static final /* synthetic */ String Wm;
    private static final /* synthetic */ String Wn;
    private static final /* synthetic */ String Wo;
    private static final /* synthetic */ String Wp;
    private static final /* synthetic */ String Wq;
    private static final /* synthetic */ String Wr;
    private static final /* synthetic */ String Ws;
    private static final /* synthetic */ String Wt;
    private static final /* synthetic */ String Wu;
    private static final /* synthetic */ String Wv;
    private static final /* synthetic */ String Ww;
    private static final /* synthetic */ String Wx;
    private static final /* synthetic */ String Wy;
    private static final /* synthetic */ String Wz;
    private static final /* synthetic */ String WA;
    private static final /* synthetic */ String WB;
    private static final /* synthetic */ String WC;
    private static final /* synthetic */ String WD;
    private static final /* synthetic */ String WE;
    private static final /* synthetic */ String WF;
    private static final /* synthetic */ String WG;
    private static final /* synthetic */ String WH;
    private static final /* synthetic */ String WI;
    private static final /* synthetic */ String WJ;
    private static final /* synthetic */ String WK;
    private static final /* synthetic */ String WL;
    private static final /* synthetic */ String WM;
    private static final /* synthetic */ String WN;
    private static final /* synthetic */ String WO;
    private static final /* synthetic */ String WP;
    private static final /* synthetic */ String WQ;
    private static final /* synthetic */ String WR;
    private static final /* synthetic */ String WS;
    private static final /* synthetic */ String WT;
    private static final /* synthetic */ String WU;
    private static final /* synthetic */ String WV;
    private static final /* synthetic */ String WW;
    private static final /* synthetic */ String WX;
    private static final /* synthetic */ String WY;
    private static final /* synthetic */ String WZ;
    private static final /* synthetic */ String Xa;
    private static final /* synthetic */ String Xb;
    private static final /* synthetic */ String Xc;
    private static final /* synthetic */ String Xd;
    private static final /* synthetic */ String Xe;
    private static final /* synthetic */ String Xf;
    private static final /* synthetic */ String Xg;
    private static final /* synthetic */ String Xh;
    private static final /* synthetic */ String Xi;
    private static final /* synthetic */ String Xj;
    private static final /* synthetic */ String Xk;
    private static final /* synthetic */ String Xl;
    private static final /* synthetic */ String Xm;
    private static final /* synthetic */ String Xn;
    private static final /* synthetic */ String Xo;
    private static final /* synthetic */ String Xp;
    private static final /* synthetic */ String Xq;
    private static final /* synthetic */ String Xr;
    private static final /* synthetic */ String Xs;
    private static final /* synthetic */ String Xt;
    private static final /* synthetic */ String Xu;
    private static final /* synthetic */ String Xv;
    private static final /* synthetic */ String Xw;
    private static final /* synthetic */ String Xx;
    private static final /* synthetic */ String Xy;
    private static final /* synthetic */ String Xz;
    private static final /* synthetic */ String XA;
    private static final /* synthetic */ String XB;
    private static final /* synthetic */ String XC;
    private static final /* synthetic */ String XD;
    private static final /* synthetic */ String XE;
    private static final /* synthetic */ String XF;
    private static final /* synthetic */ String XG;
    private static final /* synthetic */ String XH;
    private static final /* synthetic */ String XI;
    private static final /* synthetic */ String XJ;
    private static final /* synthetic */ String XK;
    private static final /* synthetic */ String XL;
    private static final /* synthetic */ String XM;
    private static final /* synthetic */ String XN;
    private static final /* synthetic */ String XO;
    private static final /* synthetic */ String XP;
    private static final /* synthetic */ String XQ;
    private static final /* synthetic */ String XR;
    private static final /* synthetic */ String XS;
    private static final /* synthetic */ String XT;
    private static final /* synthetic */ String XU;
    private static final /* synthetic */ String XV;
    private static final /* synthetic */ String XW;
    private static final /* synthetic */ String XX;
    private static final /* synthetic */ String XY;
    private static final /* synthetic */ String XZ;
    private static final /* synthetic */ String Ya;
    private static final /* synthetic */ String Yb;
    private static final /* synthetic */ String Yc;
    private static final /* synthetic */ String Yd;
    private static final /* synthetic */ String Ye;
    private static final /* synthetic */ String Yf;
    private static final /* synthetic */ String Yg;
    private static final /* synthetic */ String Yh;
    private static final /* synthetic */ String Yi;
    private static final /* synthetic */ String Yj;
    private static final /* synthetic */ String Yk;
    private static final /* synthetic */ String Yl;
    private static final /* synthetic */ String Ym;
    private static final /* synthetic */ String Yn;
    private static final /* synthetic */ String Yo;
    private static final /* synthetic */ String Yp;
    private static final /* synthetic */ String Yq;
    private static final /* synthetic */ String Yr;
    private static final /* synthetic */ String Ys;
    private static final /* synthetic */ String Yt;
    private static final /* synthetic */ String Yu;
    private static final /* synthetic */ String Yv;
    private static final /* synthetic */ String Yw;
    private static final /* synthetic */ String Yx;
    private static final /* synthetic */ String Yy;
    private static final /* synthetic */ String Yz;
    private static final /* synthetic */ String YA;
    private static final /* synthetic */ String YB;
    private static final /* synthetic */ String YC;
    private static final /* synthetic */ String YD;
    private static final /* synthetic */ String YE;
    private static final /* synthetic */ String YF;
    private static final /* synthetic */ String YG;
    private static final /* synthetic */ String YH;
    private static final /* synthetic */ String YI;
    private static final /* synthetic */ String YJ;
    private static final /* synthetic */ String YK;
    private static final /* synthetic */ String YL;
    private static final /* synthetic */ String YM;
    private static final /* synthetic */ String YN;
    private static final /* synthetic */ String YO;
    private static final /* synthetic */ String YP;
    private static final /* synthetic */ String YQ;
    private static final /* synthetic */ String YR;
    private static final /* synthetic */ String YS;
    private static final /* synthetic */ String YT;
    private static final /* synthetic */ String YU;
    private static final /* synthetic */ String YV;
    private static final /* synthetic */ String YW;
    private static final /* synthetic */ String YX;
    private static final /* synthetic */ String YY;
    private static final /* synthetic */ String YZ;
    private static final /* synthetic */ String Za;
    private static final /* synthetic */ String Zb;
    private static final /* synthetic */ String Zc;
    private static final /* synthetic */ String Zd;
    private static final /* synthetic */ String Ze;
    private static final /* synthetic */ String Zf;
    private static final /* synthetic */ String Zg;
    private static final /* synthetic */ String Zh;
    private static final /* synthetic */ String Zi;
    private static final /* synthetic */ String Zj;
    private static final /* synthetic */ String Zk;
    private static final /* synthetic */ String Zl;
    private static final /* synthetic */ String Zm;
    private static final /* synthetic */ String Zn;
    private static final /* synthetic */ String Zo;
    private static final /* synthetic */ String Zp;
    private static final /* synthetic */ String Zq;
    private static final /* synthetic */ String Zr;
    private static final /* synthetic */ String Zs;
    private static final /* synthetic */ String Zt;
    private static final /* synthetic */ String Zu;
    private static final /* synthetic */ String Zv;
    private static final /* synthetic */ String Zw;
    private static final /* synthetic */ String Zx;
    private static final /* synthetic */ String Zy;
    private static final /* synthetic */ String Zz;
    private static final /* synthetic */ String ZA;
    private static final /* synthetic */ String ZB;
    private static final /* synthetic */ String ZC;
    private static final /* synthetic */ String ZD;
    private static final /* synthetic */ String ZE;
    private static final /* synthetic */ String ZF;
    private static final /* synthetic */ String ZG;
    private static final /* synthetic */ String ZH;
    private static final /* synthetic */ String ZI;
    private static final /* synthetic */ String ZJ;
    private static final /* synthetic */ String ZK;
    private static final /* synthetic */ String ZL;
    private static final /* synthetic */ String ZM;
    private static final /* synthetic */ String ZN;
    private static final /* synthetic */ String ZO;
    private static final /* synthetic */ String ZP;
    private static final /* synthetic */ String ZQ;
    private static final /* synthetic */ String ZR;
    private static final /* synthetic */ String ZS;
    private static final /* synthetic */ String ZT;
    private static final /* synthetic */ String ZU;
    private static final /* synthetic */ String ZV;
    private static final /* synthetic */ String ZW;
    private static final /* synthetic */ String ZX;
    private static final /* synthetic */ String ZY;
    private static final /* synthetic */ String ZZ;
    private static final /* synthetic */ String aaa;
    private static final /* synthetic */ String aab;
    private static final /* synthetic */ String aac;
    private static final /* synthetic */ String aad;
    private static final /* synthetic */ String aae;
    private static final /* synthetic */ String aaf;
    private static final /* synthetic */ String aag;
    private static final /* synthetic */ String aah;
    private static final /* synthetic */ String aai;
    private static final /* synthetic */ String aaj;
    private static final /* synthetic */ String aak;
    private static final /* synthetic */ String aal;
    private static final /* synthetic */ String aam;
    private static final /* synthetic */ String aan;
    private static final /* synthetic */ String aao;
    private static final /* synthetic */ String aap;
    private static final /* synthetic */ String aaq;
    private static final /* synthetic */ String aar;
    private static final /* synthetic */ String aas;
    private static final /* synthetic */ String aat;
    private static final /* synthetic */ String aau;
    private static final /* synthetic */ String aav;
    private static final /* synthetic */ String aaw;
    private static final /* synthetic */ String aax;
    private static final /* synthetic */ String aay;
    private static final /* synthetic */ String aaz;
    private static final /* synthetic */ String aaA;
    private static final /* synthetic */ String aaB;
    private static final /* synthetic */ String aaC;
    private static final /* synthetic */ String aaD;
    private static final /* synthetic */ String aaE;
    private static final /* synthetic */ String aaF;
    private static final /* synthetic */ String aaG;
    private static final /* synthetic */ String aaH;
    private static final /* synthetic */ String aaI;
    private static final /* synthetic */ String aaJ;
    private static final /* synthetic */ String aaK;
    private static final /* synthetic */ String aaL;
    private static final /* synthetic */ String aaM;
    private static final /* synthetic */ String aaN;
    private static final /* synthetic */ String aaO;
    private static final /* synthetic */ String aaP;
    private static final /* synthetic */ String aaQ;
    private static final /* synthetic */ String aaR;
    private static final /* synthetic */ String aaS;
    private static final /* synthetic */ String aaT;
    private static final /* synthetic */ String aaU;
    private static final /* synthetic */ String aaV;
    private static final /* synthetic */ String aaW;
    private static final /* synthetic */ String aaX;
    private static final /* synthetic */ String aaY;
    private static final /* synthetic */ String aaZ;
    private static final /* synthetic */ String aba;
    private static final /* synthetic */ String abb;
    private static final /* synthetic */ String abc;
    private static final /* synthetic */ String abd;
    private static final /* synthetic */ String abe;
    private static final /* synthetic */ String abf;
    private static final /* synthetic */ String abg;
    private static final /* synthetic */ String abh;
    private static final /* synthetic */ String abi;
    private static final /* synthetic */ String abj;
    private static final /* synthetic */ String abk;
    private static final /* synthetic */ String abl;
    private static final /* synthetic */ String abm;
    private static final /* synthetic */ String abn;
    private static final /* synthetic */ String abo;
    private static final /* synthetic */ String abp;
    private static final /* synthetic */ String abq;
    private static final /* synthetic */ String abr;
    private static final /* synthetic */ String abs;
    private static final /* synthetic */ String abt;
    private static final /* synthetic */ String abu;
    private static final /* synthetic */ String abv;
    private static final /* synthetic */ String abw;
    private static final /* synthetic */ String abx;
    private static final /* synthetic */ String aby;
    private static final /* synthetic */ String abz;
    private static final /* synthetic */ String abA;
    private static final /* synthetic */ String abB;
    private static final /* synthetic */ String abC;
    private static final /* synthetic */ String abD;
    private static final /* synthetic */ String abE;
    private static final /* synthetic */ String abF;
    private static final /* synthetic */ String abG;
    private static final /* synthetic */ String abH;

    fd(fw fw2, fI fI2, eD eD2, eY eY2, fk fk2, eK eK2, fl fl2, fH fH2, fu fu2) {
        this.Ra = fw2;
        this.QX = fI2;
        this.QO = eD2;
        this.QR = eY2;
        this.QT = eK2;
        this.QV = fl2;
        this.Rd = fH2;
        this.Rb = fk2;
        this.QW = fu2;
        this.QS = new NamespacedKey((Plugin)fw2, Re);
        this.QP = new eZ(fk2);
    }

    void fQ() {
        this.QP.fQ();
        this.QQ.clear();
        this.QU.clear();
        this.QZ.clear();
        this.QY.clear();
        this.Rc.clear();
    }

    eZ gF() {
        return this.QP;
    }

    void b(CommandSender commandSender, int n2) {
        if (!(commandSender instanceof Player)) {
            this.QW.g(commandSender, Rf);
            return;
        }
        Player player = (Player)commandSender;
        this.a(player, () -> this.a(player, n2, true));
    }

    void b(CommandSender commandSender, NPC nPC) {
        if (!(commandSender instanceof Player)) {
            this.QW.g(commandSender, Rg);
            return;
        }
        this.a((Player)commandSender, nPC, fc.EDITOR, 0, true);
    }

    void c(CommandSender commandSender, NPC nPC) {
        if (!(commandSender instanceof Player)) {
            this.QW.g(commandSender, Rh);
            return;
        }
        this.a((Player)commandSender, nPC, fc.EQUIPMENT, 0, true);
    }

    void a(CommandSender commandSender, NPC nPC, eG eG2) {
        if (!(commandSender instanceof Player)) {
            this.QW.g(commandSender, Ri);
            return;
        }
        Player player = (Player)commandSender;
        this.QU.put(player.getUniqueId(), new ff(eG2));
        this.a(player, () -> this.a(player, nPC, eG2, true));
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onChatInput(AsyncPlayerChatEvent asyncPlayerChatEvent) {
        fj fj2 = this.QZ.remove(asyncPlayerChatEvent.getPlayer().getUniqueId());
        if (fj2 == null) {
            return;
        }
        asyncPlayerChatEvent.setCancelled(true);
        String string = asyncPlayerChatEvent.getMessage() == null ? "" : asyncPlayerChatEvent.getMessage().trim();
        this.a(asyncPlayerChatEvent.getPlayer(), () -> this.a(asyncPlayerChatEvent.getPlayer(), fj2, string));
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onInventoryClick(InventoryClickEvent inventoryClickEvent) {
        Inventory inventory = inventoryClickEvent.getView().getTopInventory();
        if (!(inventory.getHolder() instanceof fb)) {
            return;
        }
        fb fb2 = (fb)inventory.getHolder();
        if (!(inventoryClickEvent.getWhoClicked() instanceof Player) || !fb2.gE().equals(inventoryClickEvent.getWhoClicked().getUniqueId())) {
            inventoryClickEvent.setCancelled(true);
            return;
        }
        Player player = (Player)inventoryClickEvent.getWhoClicked();
        if (inventoryClickEvent.getRawSlot() >= inventory.getSize()) {
            if (inventoryClickEvent.isShiftClick() || fb2.gC() != fc.EQUIPMENT) {
                inventoryClickEvent.setCancelled(true);
            }
            return;
        }
        inventoryClickEvent.setCancelled(true);
        if (inventoryClickEvent.getRawSlot() < 0 || this.QP.a(player, inventory)) {
            return;
        }
        if (fb2.gC() == fc.GRAPH || fb2.gC() == fc.GRAPH_PALETTE) {
            boolean bl2 = this.b(player);
            if (!bl2 || this.a(inventoryClickEvent.getCurrentItem())) {
                return;
            }
            this.a(player, fb2, inventoryClickEvent);
            return;
        }
        boolean bl3 = this.b(player);
        if (!bl3 || this.a(inventoryClickEvent.getCurrentItem())) {
            return;
        }
        this.a(player, fb2, inventoryClickEvent.getRawSlot(), inventoryClickEvent.getClick(), inventoryClickEvent.getCursor());
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onInventoryDrag(InventoryDragEvent inventoryDragEvent) {
        if (!(inventoryDragEvent.getView().getTopInventory().getHolder() instanceof fb)) {
            return;
        }
        fb fb2 = (fb)inventoryDragEvent.getView().getTopInventory().getHolder();
        if (fb2.gC() == fc.GRAPH) {
            inventoryDragEvent.setCancelled(true);
            this.a(inventoryDragEvent, fb2);
            return;
        }
        for (Integer n2 : inventoryDragEvent.getRawSlots()) {
            if (n2 >= inventoryDragEvent.getView().getTopInventory().getSize()) continue;
            inventoryDragEvent.setCancelled(true);
            return;
        }
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onInventoryClose(InventoryCloseEvent inventoryCloseEvent) {
        if (!(inventoryCloseEvent.getInventory().getHolder() instanceof fb) || !(inventoryCloseEvent.getPlayer() instanceof Player)) {
            return;
        }
        Player player = (Player)inventoryCloseEvent.getPlayer();
        this.c(player);
        this.QP.a(player.getUniqueId(), inventoryCloseEvent.getInventory());
        if (!this.Rc.remove(player.getUniqueId())) {
            this.QP.a(player);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent playerQuitEvent) {
        UUID uUID = playerQuitEvent.getPlayer().getUniqueId();
        this.QQ.remove(uUID);
        this.QU.remove(uUID);
        this.QZ.remove(uUID);
        this.QY.remove(uUID);
        this.Rc.remove(uUID);
        this.QP.a(uUID, null);
    }

    private void a(Player player, NPC nPC, fc fc2, fg fg2, String string) {
        this.QZ.put(player.getUniqueId(), new fj(nPC == null ? null : nPC.iE(), fc2, fg2));
        this.Rc.add(player.getUniqueId());
        player.closeInventory();
        this.QW.g((CommandSender)player, Rj);
        this.QW.g((CommandSender)player, Rk + string);
        this.QW.g((CommandSender)player, Rl);
    }

    private void a(Player player, NPC nPC, eG eG2, eO eO2, String string, String string2) {
        this.QY.put(player.getUniqueId(), new fi(eG2, eO2, string));
        this.a(player, nPC, fc.GRAPH, fg.GRAPH_NODE_VALUE, string2);
    }

    private void a(NPC nPC, Consumer<fh> consumer) {
        if (nPC == null) {
            return;
        }
        Runnable runnable = () -> {
            if (this.QX.h(nPC.iE()) != nPC) {
                return;
            }
            consumer.accept(fh.a(nPC, this.QO, this.QR, this.Rd));
        };
        Entity entity = nPC.jw();
        if (entity != null) {
            NexusCoreAPI.in().b(entity, runnable);
        } else {
            NexusCoreAPI.in().i(runnable);
        }
    }

    private void a(Player player, fj fj2, String string) {
        NPC nPC;
        NPC nPC2 = nPC = fj2.adH == null ? null : this.QX.h(fj2.adH);
        if (Rm.equalsIgnoreCase(string)) {
            if (fj2.adJ == fg.GRAPH_NODE_VALUE && nPC != null) {
                fi fi2 = this.QY.remove(player.getUniqueId());
                eG eG2 = fi2 == null ? eG.RIGHT_CLICK : fi2.adG;
                this.a(player, nPC, eG2, true);
                return;
            }
            if (nPC == null) {
                this.a(player, 0, true);
            } else {
                this.a(player, nPC, fj2.adI, 0, true);
            }
            return;
        }
        if (string.isEmpty() || string.indexOf(10) >= 0 || string.indexOf(13) >= 0) {
            this.QW.g((CommandSender)player, Rn);
            this.a(player, nPC, fj2.adI);
            return;
        }
        if (fj2.adJ == fg.CREATE_ID) {
            if (!string.matches(Ro)) {
                this.QW.g((CommandSender)player, Rp);
                this.a(player, 0, true);
                return;
            }
            this.c(player, Rq + string);
            NexusCoreAPI.in().a((Entity)player, () -> {
                NPC nPC = this.QX.bj(string);
                if (nPC == null) {
                    this.a(player, 0, true);
                } else {
                    this.a(player, nPC, fc.EDITOR, 0, true);
                }
            }, 8L);
            return;
        }
        if (nPC == null) {
            this.QW.g((CommandSender)player, Rr);
            this.a(player, 0, true);
            return;
        }
        if (fj2.adJ == fg.GRAPH_NODE_VALUE) {
            fi fi3 = this.QY.remove(player.getUniqueId());
            if (fi3 == null) {
                this.QW.g((CommandSender)player, Rs);
                this.a((CommandSender)player, nPC, eG.RIGHT_CLICK);
                return;
            }
            try {
                if (fi3.adE == null) {
                    this.QT.a(nPC, fi3.adG, fi3.adF, string);
                } else {
                    this.QT.a(nPC, fi3.adG, fi3.adE, string);
                }
                this.QU.put(player.getUniqueId(), new ff(fi3.adG));
                this.a(player, nPC, fi3.adG, true);
            }
            catch (IllegalArgumentException | IllegalStateException runtimeException) {
                this.QW.g((CommandSender)player, Rt + runtimeException.getMessage());
                this.a(player, nPC, fi3.adG, true);
            }
            return;
        }
        if (fj2.adJ == fg.VISUAL_MODEL || this.a(fj2.adJ) != null) {
            Equipment$EquipmentSlot equipment$EquipmentSlot = this.a(fj2.adJ);
            this.c(nPC, () -> {
                int n2;
                int n3;
                this.QV.a(nPC, (CommandSender)player, equipment$EquipmentSlot == null ? abE : abF + equipment$EquipmentSlot.name().toLowerCase(Locale.ROOT));
                if (equipment$EquipmentSlot == null) {
                    if (abG.equalsIgnoreCase(string)) {
                        this.Rd.n(nPC);
                        n3 = 1;
                    } else {
                        n3 = this.Rd.f(nPC, string);
                    }
                } else if (abG.equalsIgnoreCase(string)) {
                    this.Rd.a(nPC, equipment$EquipmentSlot);
                    n3 = 1;
                } else {
                    n2 = string.indexOf(58);
                    n3 = n2 > 0 && n2 + 1 < string.length() && this.Rd.a(nPC, equipment$EquipmentSlot, string.substring(0, n2), string.substring(n2 + 1)) ? 1 : 0;
                }
                n2 = n3;
                this.a(player, () -> this.a(n2 != 0, player, nPC));
            });
            return;
        }
        String string2 = fI.s(nPC);
        String string3 = fj2.adJ.command(string2, string);
        if (string3 == null) {
            this.QW.g((CommandSender)player, Ru);
            this.a(player, nPC, fj2.adI);
            return;
        }
        this.c(player, string3);
        this.a(player, nPC, fj2.adI);
    }

    private void c(Player player, String string) {
        Bukkit.dispatchCommand((CommandSender)player, (String)string);
    }

    private void a(Player player, NPC nPC, fc fc2, String string) {
        this.c(player, string);
        NexusCoreAPI.in().a((Entity)player, () -> this.a(player, nPC, fc2, 0, false), 3L);
    }

    private ItemStack a(Equipment$EquipmentSlot equipment$EquipmentSlot, ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir()) {
            return this.a(Material.WHITE_STAINED_GLASS_PANE, Rv + this.b(equipment$EquipmentSlot), Rw, "", Rx, Ry);
        }
        ItemStack itemStack2 = itemStack.clone();
        ItemMeta itemMeta = itemStack2.getItemMeta();
        if (itemMeta != null) {
            ArrayList<String> arrayList = itemMeta.hasLore() && itemMeta.getLore() != null ? new ArrayList<String>(itemMeta.getLore()) : new ArrayList<String>();
            arrayList.add("");
            arrayList.add(this.an(Rz + this.b(equipment$EquipmentSlot)));
            arrayList.add(this.an(RA));
            arrayList.add(this.an(Ry));
            itemMeta.setLore(arrayList);
            itemStack2.setItemMeta(itemMeta);
        }
        return itemStack2;
    }

    private String b(Equipment$EquipmentSlot equipment$EquipmentSlot) {
        return this.ao(equipment$EquipmentSlot.name());
    }

    private void b(Inventory inventory) {
        ItemStack itemStack = this.a(Material.BLACK_STAINED_GLASS_PANE, RB, new String[0]);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setHideTooltip(true);
            itemStack.setItemMeta(itemMeta);
        }
        for (int i2 = 0; i2 < inventory.getSize(); ++i2) {
            inventory.setItem(i2, itemStack);
        }
    }

    private boolean b(Player player) {
        long l2 = System.nanoTime();
        Long l3 = this.QQ.put(player.getUniqueId(), l2);
        return l3 == null || l2 - l3 >= 125000000L;
    }

    private boolean a(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir()) {
            return true;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        return itemMeta != null && itemMeta.isHideTooltip();
    }

    private void c(Player player) {
        ItemStack itemStack = player.getOpenInventory().getCursor();
        if (this.b(itemStack) != null) {
            player.getOpenInventory().setCursor(new ItemStack(Material.AIR));
        }
    }

    private String b(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir()) {
            return null;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        return itemMeta == null ? null : (String)itemMeta.getPersistentDataContainer().get(this.QS, PersistentDataType.STRING);
    }

    private ItemStack a(eN eN2, boolean bl2) {
        ItemStack itemStack = this.a(switch (eN2.gp()) {
            case eO.MESSAGE -> Material.WRITABLE_BOOK;
            case eO.PLAYER_COMMAND -> Material.COMMAND_BLOCK;
            case eO.CONSOLE_COMMAND -> Material.REPEATING_COMMAND_BLOCK;
            case eO.TELEPORT -> Material.ENDER_PEARL;
            case eO.WAIT -> Material.CLOCK;
            case eO.SET_STATE, eO.ADD_STATE, eO.CLEAR_STATE -> Material.COMPARATOR;
            case eO.CONDITION_PERMISSION, eO.CONDITION_ITEM, eO.CONDITION_STATE_EQUALS, eO.CONDITION_STATE_AT_LEAST, eO.CONDITION_CHANCE -> Material.OBSERVER;
            case eO.LOOP -> Material.RECOVERY_COMPASS;
            case eO.OPEN_SHOP -> Material.EMERALD;
            case eO.END -> Material.BARRIER;
            default -> Material.REDSTONE_TORCH;
        }, (bl2 ? RC : RD) + RE + eN2.id() + RB + this.ao(eN2.gp().name()), eN2.value().isEmpty() ? RF : Rk + eN2.value(), RG + (eN2.I().isEmpty() ? RH : RE + eN2.I()), eN2.gm().isEmpty() ? RI : RJ + eN2.gm(), "", RK, RL, RM, RN, RO, RP);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.getPersistentDataContainer().set(this.QS, PersistentDataType.STRING, (Object)eN2.id());
            if (bl2) {
                itemMeta.addEnchant(Enchantment.UNBREAKING, 1, true);
            }
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private void a(InventoryDragEvent inventoryDragEvent, fb fb2) {
        if (!(inventoryDragEvent.getWhoClicked() instanceof Player)) {
            return;
        }
        Player player = (Player)inventoryDragEvent.getWhoClicked();
        String string = this.b(inventoryDragEvent.getOldCursor());
        ff ff2 = this.QU.get(player.getUniqueId());
        NPC nPC = this.QX.h(fb2.gA());
        if (string == null || ff2 == null || nPC == null) {
            return;
        }
        Integer n2 = null;
        for (Integer n3 : inventoryDragEvent.getRawSlots()) {
            if (n3 < 0 || n3 >= 45) continue;
            n2 = n3;
            break;
        }
        if (n2 == null) {
            return;
        }
        int n4 = n2;
        inventoryDragEvent.getView().setCursor(new ItemStack(Material.AIR));
        ff2.abL = null;
        this.a(player, nPC, ff2.abN, string, n4);
    }

    private void a(Player player, fb fb2, InventoryClickEvent inventoryClickEvent) {
        NPC nPC = this.QX.h(fb2.gA());
        if (nPC == null) {
            player.closeInventory();
            return;
        }
        if (fb2.gC() == fc.GRAPH_PALETTE) {
            this.a(player, nPC, inventoryClickEvent.getRawSlot());
            return;
        }
        ff ff2 = this.QU.computeIfAbsent(player.getUniqueId(), uUID -> new ff(eG.RIGHT_CLICK));
        int n2 = inventoryClickEvent.getRawSlot();
        if (n2 >= 45) {
            this.c(player);
            ff2.abL = null;
            ff2.abK = null;
            if (n2 == 45 || n2 == 46 || n2 == 47) {
                ff2.abN = n2 == 45 ? eG.ANY_CLICK : (n2 == 46 ? eG.LEFT_CLICK : eG.RIGHT_CLICK);
                this.a(player, nPC, ff2.abN, true);
            } else if (n2 == 48) {
                this.b(player, nPC, ff2.abN, true);
            } else if (n2 == 49) {
                this.a(player, nPC, ff2.abN);
            } else if (n2 == 51) {
                this.a(player, nPC, fc.ACTIONS, 0, true);
            } else if (n2 == 52) {
                this.c(nPC, () -> {
                    this.QV.a(nPC, (CommandSender)player, abD);
                    this.QT.a(nPC, ff2.abN);
                    this.a(player, () -> this.a(player, nPC, ff2.abN, false));
                });
            } else if (n2 == 53) {
                player.closeInventory();
            }
            return;
        }
        String string = this.b(inventoryClickEvent.getCurrentItem());
        String string2 = this.b(inventoryClickEvent.getCursor());
        if (string2 != null && n2 < 45) {
            inventoryClickEvent.getView().setCursor(new ItemStack(Material.AIR));
            ff2.abL = null;
            this.a(player, nPC, ff2.abN, string2, n2);
            return;
        }
        if (string == null) {
            return;
        }
        if (ff2.abK != null) {
            String string3 = ff2.abK;
            boolean bl2 = ff2.abM;
            ff2.abK = null;
            this.c(nPC, () -> {
                this.QV.a(nPC, (CommandSender)player, abC);
                try {
                    this.QT.a(nPC, ff2.abN, string3, string, bl2);
                    this.a(player, () -> this.a(player, nPC, ff2.abN, false));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    this.a(player, () -> {
                        this.QW.g((CommandSender)player, Rt + illegalArgumentException.getMessage());
                        this.a(player, nPC, ff2.abN, false);
                    });
                }
            });
            return;
        }
        ClickType clickType = inventoryClickEvent.getClick();
        if (clickType == ClickType.RIGHT || clickType == ClickType.SHIFT_RIGHT) {
            ff2.abK = string;
            ff2.abM = clickType == ClickType.SHIFT_RIGHT;
            this.QW.g((CommandSender)player, RQ + (ff2.abM ? RR : RS) + RT);
        } else if (clickType == ClickType.MIDDLE) {
            this.c(nPC, () -> {
                this.QV.a(nPC, (CommandSender)player, abB);
                this.QT.b(nPC, ff2.abN, string);
                this.a(player, () -> this.a(player, nPC, ff2.abN, false));
            });
        } else if (clickType == ClickType.DROP || clickType == ClickType.CONTROL_DROP) {
            this.c(nPC, () -> {
                this.QV.a(nPC, (CommandSender)player, abA);
                this.QT.a(nPC, ff2.abN, string);
                this.a(player, () -> this.a(player, nPC, ff2.abN, false));
            });
        } else if (clickType == ClickType.DOUBLE_CLICK) {
            this.a(player, nPC, ff2.abN, string);
        } else if (clickType == ClickType.LEFT) {
            if (inventoryClickEvent.getCursor() != null && !inventoryClickEvent.getCursor().getType().isAir()) {
                this.QW.g((CommandSender)player, RU);
                return;
            }
            ff2.abL = string;
            inventoryClickEvent.getView().setCursor(inventoryClickEvent.getCurrentItem().clone());
            this.QW.g((CommandSender)player, RV);
        }
    }

    private void a(Player player, NPC nPC, int n2) {
        ff ff2 = this.QU.computeIfAbsent(player.getUniqueId(), uUID -> new ff(eG.RIGHT_CLICK));
        if (n2 == 45) {
            this.a(player, nPC, ff2.abN, true);
            return;
        }
        if (n2 == 49) {
            player.closeInventory();
            return;
        }
        int n3 = n2 - 9;
        eO[] eOArray = eO.values();
        if (n3 < 0 || n3 >= eOArray.length) {
            return;
        }
        eO eO2 = eOArray[n3];
        if (eO2 == eO.END || eO2 == eO.OPEN_SHOP || eO2 == eO.LOOP) {
            this.c(nPC, () -> {
                this.QV.a(nPC, (CommandSender)player, abz);
                this.QT.a(nPC, ff2.abN, eO2, "");
                this.a(player, () -> this.a(player, nPC, ff2.abN, true));
            });
            return;
        }
        this.a(player, nPC, ff2.abN, eO2, null, this.a(eO2));
    }

    private void a(Player player, NPC nPC, eG eG2, String string) {
        this.c(nPC, () -> {
            eN eN2 = null;
            Iterator<eN> iterator = this.QT.d(nPC, eG2).gk().iterator();
            while (iterator.hasNext()) {
                eN eN3 = iterator.next();
                if (!eN3.id().equals(string)) continue;
                eN2 = eN3;
                break;
            }
            if ((iterator = eN2) == null || ((eN)((Object)iterator)).gp() == eO.END || ((eN)((Object)iterator)).gp() == eO.OPEN_SHOP) {
                return;
            }
            this.a(player, () -> this.a(player, nPC, eG2, iterator.gp(), iterator.id(), this.a(iterator.gp()) + aby + iterator.value()));
        });
    }

    private String a(eO eO2) {
        switch (eO2) {
            case MESSAGE: {
                return RW;
            }
            case PLAYER_COMMAND: 
            case CONSOLE_COMMAND: {
                return RX;
            }
            case TELEPORT: {
                return RY;
            }
            case WAIT: {
                return RZ;
            }
            case SET_STATE: 
            case ADD_STATE: 
            case CONDITION_STATE_EQUALS: 
            case CONDITION_STATE_AT_LEAST: {
                return Sa;
            }
            case CLEAR_STATE: {
                return Sb;
            }
            case CONDITION_PERMISSION: {
                return Sc;
            }
            case CONDITION_ITEM: {
                return Sd;
            }
            case CONDITION_CHANCE: {
                return Se;
            }
            case PLAY_SOUND: {
                return Sf;
            }
            case SEND_TO_SERVER: {
                return Sg;
            }
        }
        return Sh;
    }

    private void a(Player player, NPC nPC, eG eG2, String string, int n2) {
        this.c(nPC, () -> {
            this.QV.a(nPC, (CommandSender)player, abx);
            try {
                this.QT.a(nPC, eG2, string, n2 % 9, n2 / 9);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.a(player, () -> this.QW.g((CommandSender)player, Rt + illegalArgumentException.getMessage()));
            }
            this.a(player, () -> this.a(player, nPC, eG2, false));
        });
    }

    private void c(NPC nPC, Runnable runnable) {
        Entity entity = nPC.jw();
        if (entity == null) {
            NexusCoreAPI.in().i(runnable);
        } else {
            NexusCoreAPI.in().b(entity, runnable);
        }
    }

    private void a(Player player, NPC nPC, eG eG2) {
        this.c(nPC, () -> {
            eQ eQ2 = this.QT.a(this.QT.d(nPC, eG2));
            this.a(player, () -> {
                if (eQ2.gq().isEmpty() && eQ2.gr().isEmpty()) {
                    this.QW.g((CommandSender)player, abu);
                } else {
                    for (String string : eQ2.gq()) {
                        this.QW.g((CommandSender)player, abv + string);
                    }
                    for (String string : eQ2.gr()) {
                        this.QW.g((CommandSender)player, abw + string);
                    }
                }
                this.a(player, nPC, eG2, false);
            });
        });
    }

    private void b(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(player, nPC, fc.ACTIONS, fg.ACTION_MESSAGE, Si);
        } else if (n2 == 22) {
            this.a(player, nPC, fc.ACTIONS, fg.ACTION_PLAYER_COMMAND, Sj);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.ACTIONS, fg.ACTION_CONSOLE_COMMAND, Sk);
        } else if (n2 == 30) {
            this.a(player, nPC, fc.ACTIONS, fg.ACTION_TELEPORT, Sl);
        } else if (n2 == 32) {
            this.a(player, nPC, fc.ACTIONS, fg.COOLDOWN, Sm);
        } else if (n2 == 31) {
            this.a((CommandSender)player, nPC, eG.RIGHT_CLICK);
        } else if (n2 == 40) {
            this.a(player, nPC, fc.ACTIONS, Sn + string + So);
            this.c(player, Sn + string + Sp);
            this.c(player, Sn + string + Sq);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void c(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(player, nPC, fc.APPEARANCE, fg.DISPLAY_NAME, Sr);
        } else if (n2 == 22) {
            this.a(player, nPC, fc.APPEARANCE, fg.SKIN, Ss);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.TYPES, 0, true);
        } else if (n2 == 29) {
            this.a(player, nPC, fc.POSES, 0, true);
        } else if (n2 == 31) {
            this.a(player, nPC, fc.APPEARANCE, fg.ROTATION, St);
        } else if (n2 == 33) {
            this.a(player, nPC, fc.APPEARANCE, Su + string);
        } else if (n2 == 38) {
            this.a(player, nPC, fc.SKIN_LAYERS, 0, true);
        } else if (n2 == 40) {
            this.a(player, nPC, fc.APPEARANCE, fg.SCALE, Sv);
        } else if (n2 == 42) {
            this.a(player, nPC, fc.APPEARANCE, Sw + string);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void d(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(player, nPC, fc.BEHAVIOR, Sx + string);
        } else if (n2 == 22) {
            this.a(player, nPC, fc.BEHAVIOR, fg.LOOK_DISTANCE, Sy);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.BEHAVIOR, Sz + string);
        } else if (n2 == 29) {
            this.a(player, nPC, fc.BEHAVIOR, SA + string + SB);
        } else if (n2 == 31) {
            this.a(player, nPC, fc.BEHAVIOR, SA + string + SC);
        } else if (n2 == 33) {
            this.a(player, nPC, fc.BEHAVIOR, SD + string + SE);
        } else if (n2 == 40) {
            this.a(player, nPC, fc.BEHAVIOR, fg.COOLDOWN, SF);
        } else if (n2 == 42) {
            this.a(player, nPC, fc.BEHAVIOR, SG + string + SH);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void e(Player player, NPC nPC, int n2) {
        if (n2 == 20) {
            this.a(player, nPC, fc.BLUEPRINTS, fg.BLUEPRINT_SAVE, SI);
            return;
        }
        int n3 = this.g(QL, n2);
        List<Template> list = this.gG();
        if (n3 >= 0 && n3 < list.size()) {
            String string = list.get(n3).nC().getKey();
            this.a(player, nPC, fc.BLUEPRINTS, SJ + fI.s(nPC) + SK + string);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void f(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(player, nPC, fc.DIALOGUE, fg.DIALOGUE_ADD, SL);
        } else if (n2 == 22) {
            this.a(player, nPC, fc.DIALOGUE, fg.DIALOGUE_COOLDOWN, SM);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.DIALOGUE, SN + string + SO);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void g(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(player, nPC, fc.HOLOGRAM, fg.HOLOGRAM_ADD, SP);
        } else if (n2 == 22) {
            this.a(player, nPC, fc.HOLOGRAM, fg.HOLOGRAM_HEIGHT, SQ);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.HOLOGRAM, fg.HOLOGRAM_DISTANCE, SR);
        } else if (n2 == 30) {
            this.a(player, nPC, fc.HOLOGRAM, SS + string + SO);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void h(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        String string2 = null;
        if (n2 == 10) {
            string2 = SU;
        } else if (n2 == 12) {
            string2 = SV;
        } else if (n2 == 14) {
            string2 = SW;
        } else if (n2 == 16) {
            string2 = SX;
        } else if (n2 == 28) {
            string2 = SY;
        } else if (n2 == 30) {
            string2 = SZ;
        } else if (n2 == 32) {
            string2 = Ta;
        } else if (n2 == 34) {
            string2 = Tb;
        }
        if (string2 != null) {
            this.a(player, nPC, fc.MECHANICS, Tc + string + RB + string2);
        } else if (n2 == 19) {
            this.a(player, nPC, fc.MECHANICS, Tc + string + Td);
        } else if (n2 == 21) {
            this.a(player, nPC, fc.MECHANICS, Tc + string + Te);
        } else if (n2 == 23) {
            this.a(player, nPC, fc.MECHANICS, Tc + string + Tf);
        } else if (n2 == 25) {
            this.a(player, nPC, fc.MECHANICS, Tc + string + Tg);
        } else if (n2 == 38) {
            this.a(player, nPC, fc.MECHANICS, Tc + string + Th);
        } else if (n2 == 40) {
            this.a(player, nPC, fc.MECHANICS, fg.ACTIVATION_RANGE, Ti);
        } else if (n2 == 42) {
            this.a(player, nPC, fc.FORCEFIELD, 0, true);
        } else if (n2 == 44) {
            this.a(player, nPC, fc.HITBOX, 0, true);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void i(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(player, nPC, fc.OWNERSHIP, fg.OWNER, Tj);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.OWNERSHIP, Tk + string + Tl);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void j(Player player, NPC nPC, int n2) {
        String string = null;
        if (n2 == 20) {
            string = Tm;
        } else if (n2 == 22) {
            string = Tn;
        } else if (n2 == 24) {
            string = To;
        } else if (n2 == 30) {
            string = Tp;
        } else if (n2 == 32) {
            string = Tq;
        } else {
            if (n2 == 40) {
                this.a(player, nPC, fc.SKIN_LAYERS, Tr + fI.s(nPC) + Ts);
                return;
            }
            if (n2 == 42) {
                this.a(player, nPC, fc.SKIN_LAYERS, Tr + fI.s(nPC) + Tt);
                return;
            }
        }
        if (string != null) {
            this.a(player, nPC, fc.SKIN_LAYERS, Tr + fI.s(nPC) + Tu + string);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.APPEARANCE, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void k(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(player, nPC, fc.SOUND, Tv + string + Th);
        } else if (n2 == 22) {
            this.a(player, nPC, fc.SOUND, fg.SOUND_AMBIENT, Tw);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.SOUND, fg.SOUND_HURT, Tw);
        } else if (n2 == 31) {
            this.a(player, nPC, fc.SOUND, fg.SOUND_DEATH, Tw);
        } else if (n2 == 40) {
            this.a(player, nPC, fc.SOUND, Tv + string + Tx);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void a(Player player, fb fb2, int n2) {
        int n3 = this.g(QK, n2);
        List<fK> list = this.QX.hH();
        if (n3 >= 0) {
            NPC nPC;
            int n4 = fb2.gB() * QK.length + n3;
            if (n4 < list.size() && (nPC = this.QX.h(list.get(n4).hQ())) != null) {
                this.a(player, nPC, fc.EDITOR, 0, true);
            }
            return;
        }
        int n5 = Math.max(0, (list.size() - 1) / QK.length);
        if (n2 == 45 && fb2.gB() > 0) {
            this.a(player, fb2.gB() - 1, true);
        } else if (n2 == 53 && fb2.gB() < n5) {
            this.a(player, fb2.gB() + 1, true);
        } else if (n2 == 48) {
            this.a(player, null, fc.BROWSER, fg.CREATE_ID, Ty);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void a(Player player, fb fb2, int n2, ClickType clickType, ItemStack itemStack) {
        if (fb2.gC() == fc.BROWSER) {
            this.a(player, fb2, n2);
            return;
        }
        NPC nPC = this.QX.h(fb2.gA());
        if (nPC == null) {
            player.closeInventory();
            this.QW.g((CommandSender)player, Rr);
            return;
        }
        switch (fb2.gC()) {
            case ACTIONS: {
                this.b(player, nPC, n2);
                break;
            }
            case APPEARANCE: {
                this.c(player, nPC, n2);
                break;
            }
            case BEHAVIOR: {
                this.d(player, nPC, n2);
                break;
            }
            case BLUEPRINTS: {
                this.e(player, nPC, n2);
                break;
            }
            case CONFIRM_DELETE: {
                this.l(player, nPC, n2);
                break;
            }
            case EDITOR: {
                this.m(player, nPC, n2);
                break;
            }
            case DIALOGUE: {
                this.f(player, nPC, n2);
                break;
            }
            case EQUIPMENT: {
                this.a(player, nPC, n2, clickType, itemStack);
                break;
            }
            case FOLLOW: {
                this.p(player, nPC, n2);
                break;
            }
            case FORCEFIELD: {
                this.q(player, nPC, n2);
                break;
            }
            case HOLOGRAM: {
                this.g(player, nPC, n2);
                break;
            }
            case HITBOX: {
                this.r(player, nPC, n2);
                break;
            }
            case MECHANICS: {
                this.h(player, nPC, n2);
                break;
            }
            case OWNERSHIP: {
                this.i(player, nPC, n2);
                break;
            }
            case POSES: {
                this.n(player, nPC, n2);
                break;
            }
            case SKIN_LAYERS: {
                this.j(player, nPC, n2);
                break;
            }
            case SOUND: {
                this.k(player, nPC, n2);
                break;
            }
            case TYPES: {
                this.a(player, fb2, nPC, n2);
                break;
            }
            case VISUALS: {
                this.a(player, nPC, n2, clickType);
                break;
            }
            case VISIBILITY: {
                this.o(player, nPC, n2);
                break;
            }
            case WAYPOINTS: {
                this.s(player, nPC, n2);
                break;
            }
        }
    }

    private void l(Player player, NPC nPC, int n2) {
        if (n2 == 22) {
            String string = fI.s(nPC);
            this.Rc.add(player.getUniqueId());
            player.closeInventory();
            this.c(player, Tz + string);
            NexusCoreAPI.in().a((Entity)player, () -> this.a(player, 0, true), 4L);
        } else if (n2 == 30 || n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        }
    }

    private void m(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 10) {
            this.a(player, nPC, fc.APPEARANCE, 0, true);
        } else if (n2 == 12) {
            this.a(player, nPC, fc.BEHAVIOR, 0, true);
        } else if (n2 == 14) {
            this.a(player, nPC, fc.VISIBILITY, 0, true);
        } else if (n2 == 16) {
            this.a(player, nPC, fc.MECHANICS, 0, true);
        } else if (n2 == 20) {
            this.a(player, nPC, fc.ACTIONS, 0, true);
        } else if (n2 == 22) {
            this.a(player, nPC, fc.DIALOGUE, 0, true);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.HOLOGRAM, 0, true);
        } else if (n2 == 26) {
            this.a(player, nPC, fc.SOUND, 0, true);
        } else if (n2 == 29) {
            this.a(player, nPC, fc.EQUIPMENT, 0, true);
        } else if (n2 == 31) {
            this.a(player, nPC, fc.WAYPOINTS, 0, true);
        } else if (n2 == 33) {
            this.a(player, nPC, fc.BLUEPRINTS, 0, true);
        } else if (n2 == 35) {
            this.a(player, nPC, fc.VISUALS, 0, true);
        } else if (n2 == 36) {
            this.a(player, nPC, fc.OWNERSHIP, 0, true);
        } else if (n2 == 38) {
            this.a(player, nPC, fc.EDITOR, TA + string);
        } else if (n2 == 40) {
            this.a(player, nPC, fc.EDITOR, TB + string);
        } else if (n2 == 42) {
            this.a(player, nPC, fc.EDITOR, TC + string);
        } else if (n2 == 47) {
            this.c(player, TD + string + TE);
        } else if (n2 == 45) {
            this.a(player, 0, true);
        } else if (n2 == 49) {
            this.a(player, nPC, fc.CONFIRM_DELETE, 0, true);
        } else if (n2 == 53) {
            player.closeInventory();
        }
    }

    private void a(Player player, NPC nPC, int n2, ClickType clickType) {
        if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
            return;
        }
        if (n2 == 49) {
            player.closeInventory();
            return;
        }
        if (n2 == 48) {
            this.c(nPC, () -> {
                this.QV.a(nPC, (CommandSender)player, abt);
                this.Rd.n(nPC);
                for (Equipment$EquipmentSlot equipment$EquipmentSlot : Equipment$EquipmentSlot.values()) {
                    if (this.Rd.b(nPC, equipment$EquipmentSlot).isEmpty()) continue;
                    this.Rd.a(nPC, equipment$EquipmentSlot);
                }
                this.a(player, () -> this.a(player, nPC, fc.VISUALS, 0, false));
            });
            return;
        }
        fg fg2 = this.w1(n2);
        if (fg2 == null) {
            return;
        }
        if (clickType == ClickType.RIGHT) {
            Equipment$EquipmentSlot equipment$EquipmentSlot = this.a(fg2);
            this.c(nPC, () -> {
                this.QV.a(nPC, (CommandSender)player, equipment$EquipmentSlot == null ? abr : abs);
                if (equipment$EquipmentSlot == null) {
                    this.Rd.n(nPC);
                } else {
                    this.Rd.a(nPC, equipment$EquipmentSlot);
                }
                this.a(player, () -> this.a(player, nPC, fc.VISUALS, 0, false));
            });
            return;
        }
        String string = fg2 == fg.VISUAL_MODEL ? TF : TG;
        this.a(player, nPC, fc.VISUALS, fg2, string);
    }

    private fg w1(int n2) {
        switch (n2) {
            case 10: {
                return fg.VISUAL_MODEL;
            }
            case 20: {
                return fg.VISUAL_HELMET;
            }
            case 21: {
                return fg.VISUAL_CHESTPLATE;
            }
            case 22: {
                return fg.VISUAL_LEGGINGS;
            }
            case 23: {
                return fg.VISUAL_BOOTS;
            }
            case 30: {
                return fg.VISUAL_HAND;
            }
            case 32: {
                return fg.VISUAL_OFF_HAND;
            }
            case 40: {
                return fg.VISUAL_BODY;
            }
            case 41: {
                return fg.VISUAL_SADDLE;
            }
        }
        return null;
    }

    private Equipment$EquipmentSlot a(fg fg2) {
        switch (fg2.ordinal()) {
            case 41: {
                return Equipment$EquipmentSlot.HELMET;
            }
            case 39: {
                return Equipment$EquipmentSlot.CHESTPLATE;
            }
            case 42: {
                return Equipment$EquipmentSlot.LEGGINGS;
            }
            case 38: {
                return Equipment$EquipmentSlot.BOOTS;
            }
            case 40: {
                return Equipment$EquipmentSlot.HAND;
            }
            case 44: {
                return Equipment$EquipmentSlot.OFF_HAND;
            }
            case 37: {
                return Equipment$EquipmentSlot.BODY;
            }
            case 45: {
                return Equipment$EquipmentSlot.SADDLE;
            }
        }
        return null;
    }

    private void a(Player player, NPC nPC, int n2, ClickType clickType, ItemStack itemStack) {
        ItemStack itemStack2;
        Equipment$EquipmentSlot equipment$EquipmentSlot = QN.get(n2);
        if (equipment$EquipmentSlot == null) {
            if (n2 == 45) {
                this.a(player, nPC, fc.EDITOR, 0, true);
            } else if (n2 == 48) {
                this.a(player, nPC);
            } else if (n2 == 49) {
                player.closeInventory();
            }
            return;
        }
        if (clickType != ClickType.RIGHT && (itemStack == null || itemStack.getType().isAir())) {
            return;
        }
        if (clickType != ClickType.RIGHT && clickType != ClickType.LEFT) {
            return;
        }
        ItemStack itemStack3 = itemStack2 = clickType == ClickType.RIGHT ? null : itemStack.clone();
        if (itemStack2 != null) {
            itemStack2.setAmount(1);
        }
        ItemStack itemStack4 = itemStack2;
        boolean bl2 = player.hasPermission(TH) || player.hasPermission(TI) || player.hasPermission(TJ);
        boolean bl3 = player.hasPermission(TK);
        UUID uUID = player.getUniqueId();
        Runnable runnable = () -> {
            boolean bl4;
            Owner owner = nPC.n(Owner.class);
            boolean bl5 = bl4 = owner == null || owner.isOwnedBy(uUID) || bl3;
            if (!bl2 || !bl4) {
                this.a(player, () -> this.QW.g((CommandSender)player, abo));
                return;
            }
            this.QV.a(nPC, (CommandSender)player, abp + equipment$EquipmentSlot.name().toLowerCase(Locale.ROOT));
            try {
                nPC.l(Equipment.class).set(equipment$EquipmentSlot, itemStack4);
            }
            catch (RuntimeException runtimeException) {
                this.a(player, () -> this.QW.g((CommandSender)player, abq));
                return;
            }
            if (itemStack4 != null && this.c(equipment$EquipmentSlot)) {
                this.a(player, () -> player.playSound(player.getLocation(), Sound.ITEM_ARMOR_EQUIP_CHAIN, 0.8f, 1.0f));
            }
            NexusCoreAPI.in().a((Entity)player, () -> this.a(player, nPC, fc.EQUIPMENT, 0, false), 2L);
        };
        Entity entity = nPC.jw();
        if (entity == null) {
            NexusCoreAPI.in().i(runnable);
        } else {
            NexusCoreAPI.in().b(entity, runnable);
        }
    }

    private boolean c(Equipment$EquipmentSlot equipment$EquipmentSlot) {
        return equipment$EquipmentSlot == Equipment$EquipmentSlot.HELMET || equipment$EquipmentSlot == Equipment$EquipmentSlot.CHESTPLATE || equipment$EquipmentSlot == Equipment$EquipmentSlot.LEGGINGS || equipment$EquipmentSlot == Equipment$EquipmentSlot.BOOTS;
    }

    private void a(Player player, NPC nPC) {
        boolean bl2 = player.hasPermission(TH) || player.hasPermission(TI) || player.hasPermission(TJ);
        boolean bl3 = player.hasPermission(TK);
        UUID uUID = player.getUniqueId();
        Runnable runnable = () -> {
            boolean bl4;
            Owner owner = nPC.n(Owner.class);
            boolean bl5 = bl4 = owner == null || owner.isOwnedBy(uUID) || bl3;
            if (!bl2 || !bl4) {
                this.a(player, () -> this.QW.g((CommandSender)player, abo));
                return;
            }
            Equipment equipment = nPC.l(Equipment.class);
            this.QV.a(nPC, (CommandSender)player, abm);
            for (Equipment$EquipmentSlot equipment$EquipmentSlot : Equipment$EquipmentSlot.values()) {
                try {
                    equipment.set(equipment$EquipmentSlot, null);
                }
                catch (RuntimeException runtimeException) {
                    // empty catch block
                }
            }
            this.a(player, () -> {
                this.QW.g((CommandSender)player, abn);
                this.a(player, nPC, fc.EQUIPMENT, 0, false);
            });
        };
        Entity entity = nPC.jw();
        if (entity == null) {
            NexusCoreAPI.in().i(runnable);
        } else {
            NexusCoreAPI.in().b(entity, runnable);
        }
    }

    private void n(Player player, NPC nPC, int n2) {
        if (n2 == 45) {
            this.a(player, nPC, fc.APPEARANCE, 0, true);
            return;
        }
        List<String> list = fB.b(nPC.l(MobType.class).getType());
        int n3 = this.g(QM, n2);
        if (n3 >= 0 && n3 < list.size()) {
            this.a(player, nPC, fc.APPEARANCE, TL + fI.s(nPC) + RB + list.get(n3));
        }
    }

    private void a(Player player, fb fb2, NPC nPC, int n2) {
        List<EntityType> list = this.gH();
        int n3 = Math.max(0, (list.size() - 1) / QM.length);
        int n4 = this.g(QM, n2);
        if (n4 >= 0) {
            int n5 = fb2.gB() * QM.length + n4;
            if (n5 < list.size()) {
                this.c(player, TM + fI.s(nPC) + RB + list.get(n5).name());
                NexusCoreAPI.in().a((Entity)player, () -> this.a(player, nPC, fc.APPEARANCE, 0, true), 5L);
            }
        } else if (n2 == 45 && fb2.gB() > 0) {
            this.a(player, nPC, fc.TYPES, fb2.gB() - 1, true);
        } else if (n2 == 53 && fb2.gB() < n3) {
            this.a(player, nPC, fc.TYPES, fb2.gB() + 1, true);
        } else if (n2 == 49) {
            this.a(player, nPC, fc.APPEARANCE, 0, true);
        }
    }

    private void o(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(player, nPC, fc.VISIBILITY, TN + string + TO);
        } else if (n2 == 22) {
            this.a(player, nPC, fc.VISIBILITY, TN + string + TP);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.VISIBILITY, TN + string + TQ);
        } else if (n2 == 30) {
            this.a(player, nPC, fc.VISIBILITY, fg.VISIBILITY_DISTANCE, TS);
        } else if (n2 == 32) {
            this.a(player, nPC, fc.VISIBILITY, Sw + string);
        } else if (n2 == 39) {
            this.a(player, nPC, fc.VISIBILITY, fg.VISIBILITY_ADD, TT);
        } else if (n2 == 41) {
            this.a(player, nPC, fc.VISIBILITY, fg.VISIBILITY_REMOVE, TU);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void p(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(player, nPC, fc.FOLLOW, TV + string + TW);
        } else if (n2 == 22) {
            this.a(player, nPC, fc.FOLLOW, TV + string + SC);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.FOLLOW, TV + string + TX);
        } else if (n2 == 31) {
            this.a(player, nPC, fc.FOLLOW, fg.FOLLOW_DISTANCE, TY);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.WAYPOINTS, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void q(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(nPC, (fh fh2) -> this.a(player, () -> this.a(player, nPC, fc.FORCEFIELD, abl + string + RB + (fh2.acd ? abg : abh))));
        } else if (n2 == 22) {
            this.a(player, nPC, fc.FORCEFIELD, fg.FORCEFIELD_WIDTH, TZ);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.FORCEFIELD, fg.FORCEFIELD_HEIGHT, Ua);
        } else if (n2 == 30) {
            this.a(player, nPC, fc.FORCEFIELD, fg.FORCEFIELD_STRENGTH, Ub);
        } else if (n2 == 32) {
            this.a(player, nPC, fc.FORCEFIELD, fg.FORCEFIELD_VERTICAL_STRENGTH, Uc);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.MECHANICS, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void r(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 20) {
            this.a(nPC, (fh fh2) -> this.a(player, () -> this.a(player, nPC, fc.HITBOX, Uf + string + RB + (fh2.acs ? abg : abh))));
        } else if (n2 == 22) {
            this.a(player, nPC, fc.HITBOX, fg.HITBOX_SCALE, Ud);
        } else if (n2 == 24) {
            this.a(player, nPC, fc.HITBOX, fg.HITBOX_WIDTH, TZ);
        } else if (n2 == 30) {
            this.a(player, nPC, fc.HITBOX, fg.HITBOX_HEIGHT, Ua);
        } else if (n2 == 32) {
            this.a(player, nPC, fc.HITBOX, fg.HITBOX_OFFSET, Ue);
        } else if (n2 == 40) {
            this.a(player, nPC, fc.HITBOX, Uf + string + Tx);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.MECHANICS, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private void s(Player player, NPC nPC, int n2) {
        String string = fI.s(nPC);
        if (n2 == 19) {
            this.a(player, nPC, fc.WAYPOINTS, SA + string + SB);
        } else if (n2 == 20) {
            this.a(player, nPC, fc.WAYPOINTS, SA + string + SC);
        } else if (n2 == 21) {
            this.a(player, nPC, fc.WAYPOINTS, SG + string + SH);
        } else if (n2 == 22) {
            this.a(player, nPC, fc.WAYPOINTS, SG + string + Ug);
        } else if (n2 == 23) {
            this.a(player, nPC, fc.WAYPOINTS, SG + string + SO);
        } else if (n2 == 28) {
            this.a(player, nPC, fc.WAYPOINTS, Uh + string + Ui);
        } else if (n2 == 29) {
            this.a(player, nPC, fc.WAYPOINTS, Uh + string + Uj);
        } else if (n2 == 30) {
            this.a(nPC, (fh fh2) -> this.a(player, () -> this.a(player, nPC, fc.WAYPOINTS, Uh + string + abi + (fh2.acr.equals(abj) ? abk : abj))));
        } else if (n2 == 31) {
            this.a(player, nPC, fc.WAYPOINTS, fg.HOME_DISTANCE, Uk);
        } else if (n2 == 32) {
            this.a(player, nPC, fc.WAYPOINTS, fg.HOME_DELAY, Ul);
        } else if (n2 == 37) {
            this.a(nPC, (fh fh2) -> this.a(player, () -> this.a(player, nPC, fc.WAYPOINTS, Um + string + RB + (fh2.adc ? abg : abh))));
        } else if (n2 == 38) {
            this.a(player, nPC, fc.WAYPOINTS, Um + string + Ug);
        } else if (n2 == 39) {
            this.a(player, nPC, fc.WAYPOINTS, Um + string + Un);
        } else if (n2 == 40) {
            this.a(player, nPC, fc.WAYPOINTS, fg.WANDER_RANGE, Uo);
        } else if (n2 == 41) {
            this.a(player, nPC, fc.WAYPOINTS, fg.WANDER_DELAY, Up);
        } else if (n2 == 42) {
            this.a(player, nPC, fc.WAYPOINTS, Um + string + Uq);
        } else if (n2 == 43) {
            this.a(player, nPC, fc.WAYPOINTS, Um + string + Ur);
        } else if (n2 == 46) {
            this.a(player, nPC, fc.FOLLOW, 0, true);
        } else if (n2 == 45) {
            this.a(player, nPC, fc.EDITOR, 0, true);
        } else if (n2 == 49) {
            player.closeInventory();
        }
    }

    private int g(int[] nArray, int n2) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] != n2) continue;
            return i2;
        }
        return -1;
    }

    private ItemStack a(Material material, String string, String ... stringArray) {
        ItemStack itemStack = new ItemStack(this.Rb.b(material));
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(this.an(this.QW.ba(string)));
            ArrayList<String> arrayList = new ArrayList<String>();
            for (String string2 : stringArray) {
                arrayList.add(this.an(this.QW.ba(string2)));
            }
            itemMeta.setLore(arrayList);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ADDITIONAL_TOOLTIP});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack a(fK fK2) {
        Material material = this.a(fK2.hP());
        String string = fK2.displayName().isEmpty() ? fK2.hO() : fK2.displayName();
        return this.a(material, RD + string, Us + fK2.hO(), Ut + this.ao(fK2.hP().name()), "", Uu);
    }

    private void a(Player player, fb fb2, Inventory inventory, boolean bl2) {
        fb2.a(inventory);
        if (player.getOpenInventory().getTopInventory().getHolder() instanceof fb) {
            this.Rc.add(player.getUniqueId());
            NexusCoreAPI.in().a((Entity)player, () -> this.Rc.remove(player.getUniqueId()), 1L);
        }
        this.QP.a(player, inventory, bl2);
    }

    private void a(Player player, NPC nPC, fc fc2, int n2, boolean bl2) {
        this.a(nPC, (fh fh2) -> this.a(player, () -> {
            if (!player.isOnline()) {
                return;
            }
            this.a(player, nPC, (fh)fh2, fc2, n2, bl2);
        }));
    }

    private void a(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.ACTIONS, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Uv + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.TRIPWIRE_HOOK, Uw, Ux + fh2.abQ, Uy + fh2.acB, Uz + fh2.acL, UA + fh2.abS + UB));
        inventory.setItem(20, this.a(Material.WRITABLE_BOOK, UC, new String[]{UD}));
        inventory.setItem(22, this.a(Material.COMMAND_BLOCK, UE, new String[]{UF}));
        inventory.setItem(24, this.a(Material.REDSTONE_BLOCK, UG, new String[]{UH}));
        inventory.setItem(30, this.a(Material.ENDER_PEARL, UJ, new String[]{UK}));
        inventory.setItem(31, this.a(Material.RECOVERY_COMPASS, UL, new String[]{UM, UN}));
        inventory.setItem(32, this.a(Material.CLOCK, UO, new String[]{UQ + fh2.abS + UB}));
        inventory.setItem(40, this.a(Material.BARRIER, UR, new String[]{US}));
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void a(Player player, NPC nPC, eG eG2, boolean bl2) {
        this.c(nPC, () -> {
            eM eM2 = this.QT.d(nPC, eG2);
            eQ eQ2 = this.QT.a(eM2);
            this.a(player, () -> this.a(player, nPC, eG2, eM2, eQ2, bl2));
        });
    }

    private void b(Player player, NPC nPC, eG eG2, boolean bl2) {
        ff ff2 = this.QU.computeIfAbsent(player.getUniqueId(), uUID -> new ff(eG2));
        ff2.abN = eG2;
        fb fb2 = this.a(player, fc.GRAPH_PALETTE, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(UU + eG2.name().toLowerCase(Locale.ROOT)));
        this.b(inventory);
        eO[] eOArray = eO.values();
        for (int i2 = 0; i2 < eOArray.length && i2 + 9 < 45; ++i2) {
            eO eO2 = eOArray[i2];
            inventory.setItem(i2 + 9, this.a(this.c(eO2), RD + this.ao(eO2.name()), new String[]{this.b(eO2), UV}));
        }
        inventory.setItem(45, this.a(Material.ARROW, UW, new String[0]));
        inventory.setItem(49, this.a(Material.BARRIER, UX, new String[0]));
        this.a(player, fb2, inventory, bl2);
    }

    private void a(Player player, NPC nPC, eG eG2, eM eM2, eQ eQ2, boolean bl2) {
        ff ff2 = this.QU.computeIfAbsent(player.getUniqueId(), uUID -> new ff(eG2));
        ff2.abN = eG2;
        fb fb2 = this.a(player, fc.GRAPH, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(UY + eG2.name().toLowerCase(Locale.ROOT)));
        ItemStack itemStack = this.a(Material.GRAY_STAINED_GLASS_PANE, RB, new String[0]);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setHideTooltip(true);
            itemStack.setItemMeta(itemMeta);
        }
        for (int i2 = 0; i2 < 45; ++i2) {
            inventory.setItem(i2, itemStack);
        }
        for (eN eN2 : eM2.gk()) {
            int n2 = Math.max(0, Math.min(44, eN2.go() * 9 + eN2.gl()));
            inventory.setItem(n2, this.a(eN2, eM2.gj().equals(eN2.id())));
        }
        inventory.setItem(45, this.a(Material.COMPARATOR, UZ, Va, eG2.name()));
        inventory.setItem(46, this.a(Material.IRON_SWORD, Vb, Vc, eG2.name()));
        inventory.setItem(47, this.a(Material.TRIPWIRE_HOOK, Vd, Ve, eG2.name()));
        inventory.setItem(48, this.a(Material.LIME_DYE, Vf, new String[]{Vg}));
        inventory.setItem(49, this.a(eQ2.gq().isEmpty() ? Material.LIME_CONCRETE : Material.RED_CONCRETE, eQ2.gq().isEmpty() ? Vh : Vi, new String[]{Vj + eQ2.gq().size(), Vk + eQ2.gr().size()}));
        inventory.setItem(50, this.a(Material.BOOK, Vl, Vm, Vn, Vo, Vp, Vq));
        inventory.setItem(51, this.a(Material.ARROW, Vr, new String[0]));
        inventory.setItem(52, this.a(Material.LAVA_BUCKET, Vs, new String[]{Vt}));
        inventory.setItem(53, this.a(Material.BARRIER, UX, new String[0]));
        this.a(player, fb2, inventory, bl2);
    }

    private String b(eO eO2) {
        if (eO2.isCondition()) {
            return Vu;
        }
        if (eO2 == eO.LOOP) {
            return Vv;
        }
        if (eO2 == eO.END) {
            return Vw;
        }
        return Vx;
    }

    private Material c(eO eO2) {
        switch (eO2) {
            case MESSAGE: {
                return Material.WRITABLE_BOOK;
            }
            case PLAYER_COMMAND: {
                return Material.COMMAND_BLOCK;
            }
            case CONSOLE_COMMAND: {
                return Material.REPEATING_COMMAND_BLOCK;
            }
            case TELEPORT: {
                return Material.ENDER_PEARL;
            }
            case WAIT: {
                return Material.CLOCK;
            }
            case LOOP: {
                return Material.RECOVERY_COMPASS;
            }
            case END: {
                return Material.BARRIER;
            }
            case OPEN_SHOP: {
                return Material.EMERALD;
            }
        }
        return eO2.isCondition() ? Material.OBSERVER : Material.COMPARATOR;
    }

    private void b(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.APPEARANCE, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Vy + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(this.a(fh2.acX), RD + fh2.abW, new String[]{Vz + this.ao(fh2.acX.name()), VA + this.ao(fh2.acJ)}));
        inventory.setItem(20, this.a(Material.NAME_TAG, VB, new String[]{UQ + fh2.abW, VC}));
        inventory.setItem(22, this.a(Material.PLAYER_HEAD, VD, new String[]{VE}));
        inventory.setItem(24, this.a(this.a(fh2.acX), VF, new String[]{UQ + this.ao(fh2.acX.name()), VG}));
        inventory.setItem(29, this.a(Material.ARMOR_STAND, VH, new String[]{UQ + this.ao(fh2.acJ)}));
        inventory.setItem(31, this.a(Material.COMPASS, VI, new String[]{VJ}));
        inventory.setItem(33, this.a(Material.GLOWSTONE, VK, fh2.aci));
        inventory.setItem(38, this.a(Material.LEATHER_CHESTPLATE, VL, new String[]{VM}));
        inventory.setItem(40, this.a(Material.SLIME_BALL, VN, new String[]{VO}));
        inventory.setItem(42, this.a(Material.PLAYER_HEAD, VP, fh2.acV));
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void c(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.BEHAVIOR, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(VQ + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.RECOVERY_COMPASS, VR, new String[]{VS + this.o(fh2.acF), VT + fh2.adh}));
        inventory.setItem(20, this.a(Material.ENDER_EYE, VU, fh2.acD));
        inventory.setItem(22, this.a(Material.SPYGLASS, VV, new String[]{UQ + fh2.acC}));
        inventory.setItem(24, this.a(Material.SLIME_BALL, VW, fh2.abR));
        inventory.setItem(29, this.a(Material.COMPASS, VX, new String[]{VY}));
        inventory.setItem(31, this.a(Material.BARRIER, VZ, new String[]{Wa}));
        inventory.setItem(33, this.a(Material.TOTEM_OF_UNDYING, Wb, new String[]{UQ + (fh2.acK < 0 ? Wc : fh2.acK + Wd), We}));
        inventory.setItem(40, this.a(Material.CLOCK, Wf, new String[]{UQ + fh2.abS + UB}));
        inventory.setItem(42, this.a(Material.FILLED_MAP, Wg, new String[]{Wh}));
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void d(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.BLUEPRINTS, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Wi + fh2.acM));
        this.b(inventory);
        List<Template> list = this.gG();
        inventory.setItem(4, this.a(Material.KNOWLEDGE_BOOK, Wj, Wk, Wl + list.size(), Wm));
        inventory.setItem(20, this.a(Material.LIME_DYE, Wn, new String[]{Wo}));
        for (int i2 = 0; i2 < list.size() && i2 < QL.length; ++i2) {
            Template template = list.get(i2);
            inventory.setItem(QL[i2], this.a(Material.PAPER, RD + template.nC().getKey(), new String[]{Wp + fh2.acM}));
        }
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void e(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.DIALOGUE, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Wq + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.WRITABLE_BOOK, Wr, Ws + fh2.abV.size(), UA + fh2.abU + UB, Wt));
        inventory.setItem(20, this.a(Material.LIME_DYE, Wu, new String[0]));
        inventory.setItem(22, this.a(Material.CLOCK, Wv, new String[]{UQ + fh2.abU + UB}));
        inventory.setItem(24, this.a(Material.RED_DYE, Ww, new String[0]));
        for (int i2 = 0; i2 < fh2.abV.size() && i2 < 7; ++i2) {
            inventory.setItem(28 + i2, this.a(Material.PAPER, Wx + (i2 + 1), new String[]{Rv + fh2.abV.get(i2)}));
        }
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void f(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.HOLOGRAM, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Wy + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.ARMOR_STAND, Wz, Ws + fh2.acl.size(), WA + fh2.ack, WB + fh2.acm));
        inventory.setItem(20, this.a(Material.LIME_DYE, WC, new String[0]));
        inventory.setItem(22, this.a(Material.REPEATER, WD, new String[]{UQ + fh2.ack}));
        inventory.setItem(24, this.a(Material.SPYGLASS, WE, new String[]{UQ + fh2.acm}));
        inventory.setItem(30, this.a(Material.RED_DYE, WF, new String[0]));
        for (int i2 = 0; i2 < fh2.acl.size() && i2 < 7; ++i2) {
            inventory.setItem(37 + i2, this.a(Material.PAPER, Wx + (i2 + 1), new String[]{Rv + fh2.acl.get(i2)}));
        }
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void g(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.MECHANICS, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(WG + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.PISTON, WH, new String[]{WI}));
        inventory.setItem(10, this.a(Material.COMPARATOR, WJ, fh2.acE));
        inventory.setItem(12, this.a(Material.ANVIL, WK, fh2.gravity));
        inventory.setItem(14, this.a(Material.ELYTRA, WL, fh2.abY));
        inventory.setItem(16, this.a(Material.TOTEM_OF_UNDYING, WM, fh2.acx));
        inventory.setItem(19, this.a(Material.PISTON, WN, fh2.acz));
        inventory.setItem(21, this.a(Material.LEAD, WO, fh2.acA));
        inventory.setItem(23, this.a(Material.LODESTONE, WP, fh2.acy));
        inventory.setItem(25, this.a(Material.ENDER_EYE, WQ, fh2.acH));
        inventory.setItem(28, this.a(Material.TARGET, WR, fh2.acW));
        inventory.setItem(30, this.a(Material.IRON_SWORD, WS, fh2.abT));
        inventory.setItem(32, this.a(Material.HOPPER, WT, fh2.acI));
        inventory.setItem(34, this.a(Material.HEART_OF_THE_SEA, WU, fh2.acU));
        inventory.setItem(38, this.a(Material.NOTE_BLOCK, WV, fh2.acN));
        inventory.setItem(40, this.a(Material.REPEATER, WW, new String[]{UQ + fh2.abO, WX}));
        inventory.setItem(42, this.a(Material.WIND_CHARGE, WY, new String[]{WZ, Xa + this.o(fh2.acd)}));
        inventory.setItem(44, this.a(Material.STRUCTURE_VOID, Xb, new String[]{Xc, Xa + this.o(fh2.acs)}));
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void h(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.OWNERSHIP, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Xd + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.NAME_TAG, Xe, new String[]{UQ + fh2.acG}));
        inventory.setItem(20, this.a(Material.PLAYER_HEAD, Xf, new String[]{Xg}));
        inventory.setItem(24, this.a(Material.COMMAND_BLOCK, Xh, new String[]{Xi}));
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void i(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.SKIN_LAYERS, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Xj + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.LEATHER_CHESTPLATE, Xk, new String[]{Xl}));
        inventory.setItem(20, this.a(Material.ELYTRA, Xm, fh2.acO));
        inventory.setItem(22, this.a(Material.LEATHER_HELMET, Xn, fh2.acP));
        inventory.setItem(24, this.a(Material.LEATHER_CHESTPLATE, Xo, fh2.acQ));
        inventory.setItem(30, this.a(Material.LEATHER_CHESTPLATE, Xp, fh2.acS));
        inventory.setItem(32, this.a(Material.LEATHER_LEGGINGS, Xq, fh2.acR));
        inventory.setItem(40, this.a(Material.LIME_DYE, Xr, new String[0]));
        inventory.setItem(42, this.a(Material.GRAY_DYE, Xs, new String[0]));
        this.a(inventory, Xt);
        this.a(player, fb2, inventory, bl2);
    }

    private void j(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.SOUND, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Xu + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.JUKEBOX, Xv, new String[]{Xw}));
        inventory.setItem(20, this.a(Material.NOTE_BLOCK, WV, fh2.acN));
        inventory.setItem(22, this.a(Material.MUSIC_DISC_CAT, Xx, new String[]{UQ + fh2.abP}));
        inventory.setItem(24, this.a(Material.MUSIC_DISC_11, Xy, new String[]{UQ + fh2.acT}));
        inventory.setItem(31, this.a(Material.MUSIC_DISC_13, Xz, new String[]{UQ + fh2.acj}));
        inventory.setItem(40, this.a(Material.RED_DYE, XA, new String[]{XB}));
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void a(Player player, int n2, boolean bl2) {
        int n3;
        List<fK> list = this.QX.hH();
        int n4 = Math.max(0, (list.size() - 1) / QK.length);
        int n5 = Math.max(0, Math.min(n4, n2));
        fb fb2 = new fb(player.getUniqueId(), fc.BROWSER, null, n5);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(XC + (n5 + 1) + XD + (n4 + 1)));
        this.b(inventory);
        int n6 = n5 * QK.length;
        for (int i2 = 0; i2 < QK.length && (n3 = n6 + i2) < list.size(); ++i2) {
            inventory.setItem(QK[i2], this.a(list.get(n3)));
        }
        inventory.setItem(4, this.a(Material.NETHER_STAR, XE, new String[]{XF, XG + list.size()}));
        inventory.setItem(45, this.a(n5 > 0 ? Material.ARROW : Material.GRAY_DYE, n5 > 0 ? XH : XI, new String[0]));
        inventory.setItem(48, this.a(Material.LIME_DYE, XJ, new String[]{XK}));
        inventory.setItem(49, this.a(Material.BARRIER, UX, new String[0]));
        inventory.setItem(53, this.a(n5 < n4 ? Material.ARROW : Material.GRAY_DYE, n5 < n4 ? XL : XM, new String[0]));
        this.a(player, fb2, inventory, bl2);
    }

    private void k(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.CONFIRM_DELETE, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)45, (String)this.am(XN + fh2.acM));
        this.b(inventory);
        inventory.setItem(13, this.a(Material.TNT, XO, new String[]{XP, XQ + fh2.acM}));
        inventory.setItem(22, this.a(Material.RED_CONCRETE, XR, new String[]{XS}));
        inventory.setItem(30, this.a(Material.LIME_CONCRETE, XT, new String[0]));
        this.a(player, fb2, inventory, bl2);
    }

    private void l(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.EDITOR, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(XU + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(this.a(fh2.acX), XV + fh2.abW, XW + fh2.acM, Ut + this.ao(fh2.acX.name()), XX + (fh2.spawned ? XY : XZ)));
        inventory.setItem(10, this.a(Material.AMETHYST_SHARD, Ya, new String[]{Yb}));
        inventory.setItem(12, this.a(Material.RECOVERY_COMPASS, VR, new String[]{Yc}));
        inventory.setItem(14, this.a(Material.ENDER_EYE, Yd, new String[]{Ye}));
        inventory.setItem(16, this.a(Material.PISTON, Yf, new String[]{Yg}));
        inventory.setItem(20, this.a(Material.TRIPWIRE_HOOK, Yh, new String[]{Yi}));
        inventory.setItem(22, this.a(Material.WRITABLE_BOOK, Yj, new String[]{Yk}));
        inventory.setItem(24, this.a(Material.ARMOR_STAND, Yl, new String[]{Ym}));
        inventory.setItem(26, this.a(Material.JUKEBOX, Yn, new String[]{Yo}));
        inventory.setItem(29, this.a(Material.NETHERITE_CHESTPLATE, Yp, new String[]{Yq}));
        inventory.setItem(31, this.a(Material.FILLED_MAP, Yr, new String[]{Ys}));
        inventory.setItem(33, this.a(Material.KNOWLEDGE_BOOK, Yt, new String[]{Yu}));
        inventory.setItem(35, this.a(Material.ITEM_FRAME, Yv, new String[]{Yw}));
        inventory.setItem(36, this.a(Material.NAME_TAG, Yx, new String[]{Yy}));
        inventory.setItem(38, this.a(Material.ENDER_PEARL, Yz, new String[0]));
        inventory.setItem(40, this.a(Material.LODESTONE, YA, new String[0]));
        inventory.setItem(42, this.a(Material.ANVIL, YB, new String[]{YC}));
        inventory.setItem(47, this.a(Material.EMERALD, YD, new String[]{YE}));
        inventory.setItem(45, this.a(Material.ARROW, YF, new String[0]));
        inventory.setItem(49, this.a(Material.RED_CONCRETE, YG, new String[0]));
        inventory.setItem(53, this.a(Material.BARRIER, UX, new String[0]));
        this.a(player, fb2, inventory, bl2);
    }

    private void m(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.VISUALS, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(YH + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.PAINTING, YI, new String[]{YJ, YK}));
        inventory.setItem(10, this.a(Material.ARMOR_STAND, YL, UQ + this.al(fh2.adl), YM, Ry));
        for (Map.Entry<Integer, Equipment$EquipmentSlot> entry : QN.entrySet()) {
            int n2 = entry.getKey();
            Equipment$EquipmentSlot equipment$EquipmentSlot = entry.getValue();
            inventory.setItem(n2, this.a(fh2.abX.get((Object)equipment$EquipmentSlot) == null ? Material.ITEM_FRAME : fh2.abX.get((Object)equipment$EquipmentSlot).getType(), RD + this.b(equipment$EquipmentSlot), YN + this.al(fh2.adk.get((Object)equipment$EquipmentSlot)), YO, Ry));
        }
        inventory.setItem(37, this.a(Material.PAPER, YP, YQ));
        inventory.setItem(39, this.a(Material.ORANGE_DYE, YR, YS));
        inventory.setItem(43, this.a(Material.NETHER_STAR, YT, YU));
        inventory.setItem(48, this.a(Material.LAVA_BUCKET, YV, new String[]{YW}));
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private String al(String string) {
        return string == null || string.isEmpty() ? YX : string;
    }

    private ItemStack a(Material material, String string, String string2) {
        boolean bl2 = this.Rd.bg(string2);
        return this.a(material, (bl2 ? RC : YY) + string, new String[]{bl2 ? YZ : Za});
    }

    private void n(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.EQUIPMENT, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Zb + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.NETHERITE_CHESTPLATE, Zc, Zd, Ze, Zf));
        for (Map.Entry<Integer, Equipment$EquipmentSlot> entry : QN.entrySet()) {
            inventory.setItem(entry.getKey().intValue(), this.a(entry.getValue(), fh2.abX.get((Object)entry.getValue())));
        }
        inventory.setItem(48, this.a(Material.LAVA_BUCKET, Zg, new String[]{Zh}));
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void o(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.FOLLOW, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Zi + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.LEAD, Zj, Zk + this.o(fh2.aca), Zl + fh2.acc, Zm + fh2.abZ, Zn + this.o(fh2.acb)));
        inventory.setItem(20, this.a(Material.PLAYER_HEAD, Zo, new String[]{Zp}));
        inventory.setItem(22, this.a(Material.BARRIER, Zq, new String[0]));
        inventory.setItem(24, this.a(Material.IRON_SWORD, Zr, fh2.acb));
        inventory.setItem(31, this.a(Material.SPYGLASS, Zs, new String[]{UQ + fh2.abZ}));
        this.a(inventory, Zt);
        this.a(player, fb2, inventory, bl2);
    }

    private void p(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.FORCEFIELD, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(Zu + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.WIND_CHARGE, Zv, new String[]{Zw, Xa + this.o(fh2.acd)}));
        inventory.setItem(20, this.a(Material.LEVER, Zx, fh2.acd));
        inventory.setItem(22, this.a(Material.PISTON, Zy, new String[]{UQ + fh2.ach}));
        inventory.setItem(24, this.a(Material.LIGHTNING_ROD, Zz, new String[]{UQ + fh2.ace}));
        inventory.setItem(30, this.a(Material.SLIME_BALL, ZA, new String[]{UQ + fh2.acf}));
        inventory.setItem(32, this.a(Material.FIREWORK_ROCKET, ZB, new String[]{UQ + fh2.acg}));
        this.a(inventory, ZC);
        this.a(player, fb2, inventory, bl2);
    }

    private void q(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.HITBOX, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(ZD + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.STRUCTURE_VOID, Xb, new String[]{ZE, Xa + this.o(fh2.acs)}));
        inventory.setItem(20, this.a(Material.LEVER, ZF, fh2.acs));
        inventory.setItem(22, this.a(Material.SPYGLASS, VN, new String[]{UQ + fh2.acv}));
        inventory.setItem(24, this.a(Material.PISTON, Zy, new String[]{UQ + fh2.acw}));
        inventory.setItem(30, this.a(Material.LIGHTNING_ROD, Zz, new String[]{UQ + fh2.act}));
        inventory.setItem(32, this.a(Material.RECOVERY_COMPASS, ZG, new String[]{UQ + fh2.acu}));
        inventory.setItem(40, this.a(Material.BRUSH, ZH, new String[]{ZI}));
        this.a(inventory, ZC);
        this.a(player, fb2, inventory, bl2);
    }

    private void a(Player player, NPC nPC, fh fh2, fc fc2, int n2, boolean bl2) {
        switch (fc2) {
            case ACTIONS: {
                this.a(player, nPC, fh2, bl2);
                break;
            }
            case APPEARANCE: {
                this.b(player, nPC, fh2, bl2);
                break;
            }
            case BEHAVIOR: {
                this.c(player, nPC, fh2, bl2);
                break;
            }
            case BLUEPRINTS: {
                this.d(player, nPC, fh2, bl2);
                break;
            }
            case CONFIRM_DELETE: {
                this.k(player, nPC, fh2, bl2);
                break;
            }
            case EQUIPMENT: {
                this.n(player, nPC, fh2, bl2);
                break;
            }
            case FOLLOW: {
                this.o(player, nPC, fh2, bl2);
                break;
            }
            case FORCEFIELD: {
                this.p(player, nPC, fh2, bl2);
                break;
            }
            case GRAPH: {
                ff ff2 = this.QU.get(player.getUniqueId());
                this.a(player, nPC, ff2 == null ? eG.RIGHT_CLICK : ff2.abN, bl2);
                break;
            }
            case GRAPH_PALETTE: {
                ff ff3 = this.QU.get(player.getUniqueId());
                this.b(player, nPC, ff3 == null ? eG.RIGHT_CLICK : ff3.abN, bl2);
                break;
            }
            case DIALOGUE: {
                this.e(player, nPC, fh2, bl2);
                break;
            }
            case HOLOGRAM: {
                this.f(player, nPC, fh2, bl2);
                break;
            }
            case HITBOX: {
                this.q(player, nPC, fh2, bl2);
                break;
            }
            case MECHANICS: {
                this.g(player, nPC, fh2, bl2);
                break;
            }
            case OWNERSHIP: {
                this.h(player, nPC, fh2, bl2);
                break;
            }
            case POSES: {
                this.r(player, nPC, fh2, bl2);
                break;
            }
            case SKIN_LAYERS: {
                this.i(player, nPC, fh2, bl2);
                break;
            }
            case SOUND: {
                this.j(player, nPC, fh2, bl2);
                break;
            }
            case TYPES: {
                this.a(player, nPC, fh2, n2, bl2);
                break;
            }
            case VISUALS: {
                this.m(player, nPC, fh2, bl2);
                break;
            }
            case VISIBILITY: {
                this.s(player, nPC, fh2, bl2);
                break;
            }
            case WAYPOINTS: {
                this.t(player, nPC, fh2, bl2);
                break;
            }
            default: {
                this.l(player, nPC, fh2, bl2);
            }
        }
    }

    private void r(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.POSES, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(ZJ + fh2.acM));
        this.b(inventory);
        List<String> list = fB.b(fh2.acX);
        for (int i2 = 0; i2 < list.size() && i2 < QM.length; ++i2) {
            String string = list.get(i2);
            inventory.setItem(QM[i2], this.a(Material.ARMOR_STAND, (string.equalsIgnoreCase(fh2.acJ) ? RC : RD) + this.ao(string), new String[]{string.equalsIgnoreCase(fh2.acJ) ? ZK : ZL}));
        }
        inventory.setItem(45, this.a(Material.ARROW, ZM, new String[0]));
        inventory.setItem(49, this.a(Material.BARRIER, UX, new String[0]));
        this.a(player, fb2, inventory, bl2);
    }

    private void a(Player player, NPC nPC, fh fh2, int n2, boolean bl2) {
        int n3;
        List<EntityType> list = this.gH();
        int n4 = Math.max(0, (list.size() - 1) / QM.length);
        int n5 = Math.max(0, Math.min(n4, n2));
        fb fb2 = this.a(player, fc.TYPES, nPC, n5);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(ZN + (n5 + 1) + XD + (n4 + 1)));
        this.b(inventory);
        int n6 = n5 * QM.length;
        for (int i2 = 0; i2 < QM.length && (n3 = n6 + i2) < list.size(); ++i2) {
            EntityType entityType = list.get(n3);
            inventory.setItem(QM[i2], this.a(this.a(entityType), (entityType == fh2.acX ? RC : RD) + this.ao(entityType.name()), new String[]{entityType == fh2.acX ? ZO : ZP}));
        }
        inventory.setItem(45, this.a(n5 > 0 ? Material.ARROW : Material.GRAY_DYE, n5 > 0 ? XH : XI, new String[0]));
        inventory.setItem(49, this.a(Material.ARROW, ZM, new String[0]));
        inventory.setItem(53, this.a(n5 < n4 ? Material.ARROW : Material.GRAY_DYE, n5 < n4 ? XL : XM, new String[0]));
        this.a(player, fb2, inventory, bl2);
    }

    private void s(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.VISIBILITY, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(ZQ + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.ENDER_EYE, ZR, ZS + this.ao(fh2.acY), ZT + fh2.acZ, ZU + this.o(fh2.acV)));
        inventory.setItem(20, this.a(Material.LIME_DYE, ZV, ZW, fh2.acY));
        inventory.setItem(22, this.a(Material.PLAYER_HEAD, ZX, ZY, fh2.acY));
        inventory.setItem(24, this.a(Material.WRITABLE_BOOK, ZZ, aaa, fh2.acY));
        inventory.setItem(30, this.a(Material.SPYGLASS, aab, new String[]{UQ + fh2.acZ}));
        inventory.setItem(32, this.a(Material.ENDER_EYE, VP, fh2.acV));
        inventory.setItem(39, this.a(Material.LIME_DYE, aac, new String[0]));
        inventory.setItem(41, this.a(Material.RED_DYE, aad, new String[0]));
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void t(Player player, NPC nPC, fh fh2, boolean bl2) {
        fb fb2 = this.a(player, fc.WAYPOINTS, nPC, 0);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)fb2, (int)54, (String)this.am(aae + fh2.acM));
        this.b(inventory);
        inventory.setItem(4, this.a(Material.RECOVERY_COMPASS, Yr, aaf + this.ao(fh2.adj), aag + this.o(fh2.acF), aah + fh2.adh, aai + (fh2.acn ? fh2.acq : aaj)));
        inventory.setItem(19, this.a(Material.COMPASS, VX, new String[]{aak}));
        inventory.setItem(20, this.a(Material.BARRIER, aal, new String[0]));
        inventory.setItem(21, this.a(Material.LIME_DYE, aam, new String[]{aan}));
        inventory.setItem(22, this.a(Material.CLOCK, aao, fh2.adi));
        inventory.setItem(23, this.a(Material.RED_DYE, aap, new String[]{aaq}));
        inventory.setItem(28, this.a(Material.LODESTONE, aar, new String[]{aas}));
        inventory.setItem(29, this.a(Material.ENDER_PEARL, aat, new String[]{aau + (fh2.acn ? fh2.acq : aaj)}));
        inventory.setItem(30, this.a(Material.RAIL, aav, new String[]{UQ + this.ao(fh2.acr), aaw}));
        inventory.setItem(31, this.a(Material.SPYGLASS, aax, new String[]{UQ + fh2.acp}));
        inventory.setItem(32, this.a(Material.CLOCK, aay, new String[]{UQ + fh2.aco}));
        inventory.setItem(37, this.a(Material.ALLAY_SPAWN_EGG, aaz, fh2.adc));
        inventory.setItem(38, this.a(Material.CLOCK, aaA, fh2.ade));
        inventory.setItem(39, this.a(Material.COMPASS, aaB, fh2.add));
        inventory.setItem(40, this.a(Material.FILLED_MAP, aaC, new String[]{aaD + fh2.adf, aaE + fh2.adg}));
        inventory.setItem(41, this.a(Material.REPEATER, aaF, new String[]{UQ + fh2.adb}));
        inventory.setItem(42, this.a(Material.LIME_DYE, aaG, new String[]{aaH + fh2.ada}));
        inventory.setItem(43, this.a(Material.RED_DYE, aaI, new String[0]));
        inventory.setItem(46, this.a(Material.LEAD, aaJ, new String[]{Zl + fh2.acc, WX}));
        this.a(inventory, UT);
        this.a(player, fb2, inventory, bl2);
    }

    private void a(Player player, NPC nPC, fc fc2) {
        NexusCoreAPI.in().a((Entity)player, () -> {
            if (nPC == null || this.QX.h(nPC.iE()) == null) {
                this.a(player, 0, true);
            } else {
                this.a(player, nPC, fc2, 0, true);
            }
        }, 4L);
    }

    private void a(Player player, Runnable runnable) {
        if (player == null || !player.isOnline()) {
            return;
        }
        NexusCoreAPI.in().b((Entity)player, runnable);
    }

    private fb a(Player player, fc fc2, NPC nPC, int n2) {
        return new fb(player.getUniqueId(), fc2, nPC == null ? null : nPC.iE(), n2);
    }

    private ItemStack a(Material material, String string, String string2, String string3) {
        boolean bl2 = string2.equalsIgnoreCase(string3);
        return this.a(material, (bl2 ? RC : RD) + string, new String[]{bl2 ? aaK : aaL});
    }

    private void a(Inventory inventory, String string) {
        inventory.setItem(45, this.a(Material.ARROW, RD + string, new String[0]));
        inventory.setItem(49, this.a(Material.BARRIER, UX, new String[0]));
    }

    private Material a(EntityType entityType) {
        if (entityType != null) {
            Material material = Material.matchMaterial((String)(entityType.name() + aaM));
            if (material != null) {
                return material;
            }
            if (entityType == EntityType.PLAYER) {
                return Material.PLAYER_HEAD;
            }
        }
        return Material.NAME_TAG;
    }

    private ItemStack a(Material material, String string, boolean bl2) {
        ItemMeta itemMeta;
        ItemStack itemStack = this.a(material, string, new String[]{Xa + (bl2 ? aaN : aaO), aaP});
        if (bl2 && (itemMeta = itemStack.getItemMeta()) != null) {
            itemMeta.addEnchant(Enchantment.UNBREAKING, 1, true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private List<Template> gG() {
        ArrayList<Template> arrayList = new ArrayList<Template>(this.Ra.io().nD());
        Collections.sort(arrayList, (template, template2) -> template.nC().toString().compareToIgnoreCase(template2.nC().toString()));
        return arrayList;
    }

    private List<EntityType> gH() {
        ArrayList<EntityType> arrayList = new ArrayList<EntityType>();
        for (EntityType entityType3 : EntityType.values()) {
            if (entityType3 == EntityType.UNKNOWN || entityType3 != EntityType.PLAYER && !entityType3.isSpawnable()) continue;
            arrayList.add(entityType3);
        }
        Collections.sort(arrayList, (entityType, entityType2) -> entityType.name().compareToIgnoreCase(entityType2.name()));
        return arrayList;
    }

    private String am(String string) {
        return this.QW.az(string);
    }

    private String an(String string) {
        return ChatColor.translateAlternateColorCodes((char)'&', (String)string.replace(XV, RD).replace(aaQ, "").replace(RD, aaR).replace(Rv, aaS).replace(Rk, aaT).replace(aaU, aaV).replace(RC, aaW).replace(Rt, aaX).replace(YY, aaY).replace(aaZ, aba).replace(abb, abc));
    }

    private String o(boolean bl2) {
        return bl2 ? abd : Wc;
    }

    private String ao(String string) {
        if (string == null || string.isEmpty()) {
            return abe;
        }
        String[] stringArray = string.toLowerCase(Locale.ROOT).split(abf);
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : stringArray) {
            if (string2.isEmpty()) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(Character.toUpperCase(string2.charAt(0))).append(string2.substring(1));
        }
        return stringBuilder.toString();
    }

    private /* synthetic */ void a(boolean bl2, Player player, NPC nPC) {
        if (!bl2) {
            this.QW.g((CommandSender)player, abH);
        }
        this.a(player, nPC, fc.VISUALS, 0, true);
    }

    static {
        Re = nL.h("RiOXRRJPCEtavw==", -1752603326);
        Rf = nL.h("wdUs4QXL/9bazrIR7zolsYczm1qWiiMo51oOHc3ut0bafBzZaewQip6lF+sn7737Detk", 5460953);
        Rg = nL.h("bibboZog+HXTQVvUZaTvdSnc12Cnrg8x0yuR878zPQto8WowqPx9UT7aucKMYw0F6lhe", 1863602945);
        Rh = nL.h("EI6bkISWQUn6gQim++NrgWV5J6f8gd/IJNftLMivyAXXIW/AtU6FQ6XV3AU+EwyM8W1KT9kSLdhS", -1598362549);
        Ri = nL.h("n3xCfwkWibbbEKEhihkVYqhXkPaoMRpTzl88/dDR/lHqKhgcCN2fwTBuSt5ugRRfiaXaxOQ=", 1690808970);
        Rj = nL.h("h+reiL9BV125i7iGpCE8XsriqchfVqBk6ivldTN2QVLgaur5aKKTUTdEJAF/ZsByg+J+LZ06KJcubidahNM=", -1297613242);
        Rk = nL.h("Ll8arzX1", 1394854682);
        Rl = nL.h("/TFyBCUZylXqaIYFj4eksAE/kgVrVOTKTz4eK8IlmLqrKv8lhK1Ax9C9ZFKEpmerS0XwAtrdCWPKZyyV/K6cQXW5c3qRxx8=", 1699480253);
        Rm = nL.h("rOGixAy8", -218013609);
        Rn = nL.h("rZtqT6NIEkOLJTC3rcuZSuDsNXPAnAc1r8RO3LxlSuDJNjy6", 46402899);
        Ro = nL.h("xZe4H2M4x7LR+iZjq3c9KidOJdQ=", -214761696);
        Rp = nL.h("cnWAJ4UzWxtunsKcu6u4KjRxIbHRz4QlJPKkfGkvfl+IlgGxv7yhjlcO7bqwgdHdPwXd8hc9C0w=", -353612935);
        Rq = nL.h("MNRZTqCJayQHxOg=", -1769347785);
        Rr = nL.h("6XI8CMTrxJnF4JVMClqt7tBsDlUvQWDRW6EWqIoQ+Q==", -1538179952);
        Rs = nL.h("14PiUt0C3J4e/ege5z6StgX0pQCEN0dib96BJ01U4+AHOe3YZFV6/TPwfz3n7ow0h77BpS9R2yW98w==", 183022006);
        Rt = nL.h("lZS/FxE=", 948374212);
        Ru = nL.h("kBgTIDeAM/9FyUwd26ITPD3IoqXTGhK0nhAieygqg4M9FUvSjA==", 1300873101);
        Rv = nL.h("5yMr7iEQHQ==", 422346909);
        Rw = nL.h("1VA/36iPJvYLqNbmvPtW8A==", -1113398695);
        Rx = nL.h("8XjU0zT25iQ7Ff0+LsiQuh9WJEwRTWiSxlPEhABfEg==", -1473513305);
        Ry = nL.h("QnmD7KebAWUvY5Ktrlcyw/FQpDCiU08=", 1339534235);
        Rz = nL.h("TW1+lwoRO0NW20I6n23RyrA87w==", -1878711076);
        RA = nL.h("zAu15zxM52TXhGt6RYS9wzzxAmeWzVv8Z2RpabnzULIm6VY=", -415496828);
        RB = nL.h("/g==", 481272713);
        RC = nL.h("Gxbmn8AYPw==", -1515142553);
        RD = nL.h("8sMuuqFt", -636575286);
        RE = nL.h("0A==", -593709353);
        RF = nL.h("BBOlFFgazKhW67dcclEkb2fJCQ==", 1216817936);
        RG = nL.h("i1cYth+EUqqB4Ml33vcEmgLxFsnXVNlI", -1020199865);
        RH = nL.h("9f4d", -230069659);
        RI = nL.h("76X1y1Nz5apn//mwL3t0EPX0wcX+hreVP3JNNw==", -2032173053);
        RJ = nL.h("y0pnfFH1aQeip6kbWj6b81LNkhtJbA60bBY=", -1541862615);
        RK = nL.h("NoJGDcOhm6Opd15ewa5E0m9LQKXk/kDtSt3scgw=", -558061553);
        RL = nL.h("3q2DCgv0TAChCz1ZChvpE2UH7JkHH898rbQBFq21oCwh", 1706092758);
        RM = nL.h("rDLUvGND1w0absO5SMEsmfaPTICpYfYt7TDucqgLnakFRg==", -724499089);
        RN = nL.h("MtybgfYhrmNXBW4EJuUzwG+E4Pq5VSoEFCpph2nMUoc=", 1883542264);
        RO = nL.h("hc7YmRHDUcEChIeUT4fmkN6bo2zdQ8mDccYcj83rsA==", 697538774);
        RP = nL.h("1T19QyqRQ5fQJsVLhfPmaARdOBQs", 1918653681);
        RQ = nL.h("KP9CjDVJJYDYQB0mky1hXBu/BFxC2I8svIkpV3r8M6FWCUlactUYt/oySBV8", -1791338136);
        RR = nL.h("F6MdD5BMDu34UTx6", -2060426856);
        RS = nL.h("tmeUDrujxtNz", -1516484784);
        RT = nL.h("Rw==", 340202295);
        RU = nL.h("Eislc4cmmenRYRZGZOSeZrqRZGVtQ4+EwrxtA2q4iDnekuxCdfVCL/pmt+9aWB47uNth7A==", 2128422474);
        RV = nL.h("ynsJiGQ+s7UyIrqfM7KfoDTbYcMLNm2KyBfkFY7eu8g5OTQCtlPw6FPd", -1165382800);
        RW = nL.h("ZvMP7M+//O8EFaFYAM95Y0aqfgQbfO9dnB8xpP0XF4V9TAlLpOCUcVOgotk9pWgURI+jLJmpBa0PFrOMVjB+Vw==", -1739414670);
        RX = nL.h("ZKU9uOik4Jw+stdiK2nydgU07/FoegeYi5qeGCzT6brf+h7Ri83KWrqX", 1791211758);
        RY = nL.h("Ld7n3RfwxPzw6422CionFod5ieg9bvOKp8OiCQ==", -1843782241);
        RZ = nL.h("FJE0S3g/WPW2es7ZrYDWrIDPqQseRJddqpBDGxzCSm9mlbC3E61EIg==", 1781590259);
        Sa = nL.h("C7drdx9PgAH0hD20jISLdd+9fHwkjMzjrzAEhL4YGNnzYJjp4+NRx42S0Q==", -1081599662);
        Sb = nL.h("Jj6FO6yHJKif0cWSYIv6NErVESmxLND1Dv4PAg1/1fVtOvU=", -564253827);
        Sc = nL.h("yhx073QRhG8uK5Sq1Uibj0c2dmp3E3Tvp5s/ok5/Z7ZSOF1JPa3mz014vq3FIbE=", -1620196842);
        Sd = nL.h("21snLWTHGn71+wi7wZs9zo4ZRvdzkPscpzw9UZDyelvOszal4+1bZDmR9QbT", 1025605628);
        Se = nL.h("dw7jf+pAtOAH5vlsOharF4Zg9vNsps0ODFj3Oz/nB1Jy", 483014538);
        Sf = nL.h("mAQR+9WarUaG5oj+gibwNuH/QDcKLGPbd1zliVAH4vGcYcI=", -983935041);
        Sg = nL.h("p2rL7GSH14B5mboAKB4orvEnQ+hiUJZRTvfFMQ==", -136641100);
        Sh = nL.h("WtFxaf4+b8HuB6KS/Ge2b67b+BwM", 435807996);
        Si = nL.h("0ulKfRuenqNaM3MHEzl454awr9UepnOL9akfPsk2k76FxMGJLJJhC282pD9Y8M9iPsAwRv5eFG+C", -1623936212);
        Sj = nL.h("jobzOmMkBFz6irRCOLOfzxvlzPOKaMPM5G9wxhQwEOFjkMqSgBnFWl5C/fc5uc8ub6yotHI=", -1995368750);
        Sk = nL.h("T1VFr/kKgQjsxULtgrzh1jWhxABhwgObqzUnKxiftwzkq9Iu", -827477683);
        Sl = nL.h("Igpb2nLjutPM0/arJtAgfv8ww87L59vfD6FpKcg=", -1170994273);
        Sm = nL.h("nHw2AKg/Q0rdIU2bUZ3bSb8B2fpiSopM7ofMESvYEp8rL+eazunlRl5NN9ctm56/f7QMMw==", 516882499);
        Sn = nL.h("rhZyrKfmYYMrwHE=", -1443419745);
        So = nL.h("xLBMgFl73qBMx17X6mtKYQ==", -1893723493);
        Sp = nL.h("wNO45zoKz+FwPudYjKNsDW0=", -2005811117);
        Sq = nL.h("xpGuXPHe8j6QiUE/JZq1RWKe", -1469005773);
        Sr = nL.h("nlEcVvagwOPuX6p1Y/fFZEFAOJslyIedQLnwkrAdk+DW0sXeUI0MeBSOmzHTBRMhIQ==", -1142740931);
        Ss = nL.h("KqBzzn+fm4VFMphkNOxsBtiTJaTV1F+rgC3WhOYexdLIhxYASGb1DMEGQbSKIUDbe0M=", -1947450702);
        St = nL.h("pKfwdmKCB5AlQDX5FoOvImdcpiXV+PDBUMgrleyx2ufCJxr3b4Q=", -883407163);
        Su = nL.h("od/KDTUjnrGWjhfX", 586468436);
        Sv = nL.h("nbMsNkTO1l5lTLLtYJq6dVkQFZxAPjIGYCExoFNs6Q==", 269327479);
        Sw = nL.h("sonYbw+u3H0UKM+X+U1kow==", 758145747);
        Sx = nL.h("QqBNd4RRBBOXnxKxMpBLl/FuIg==", -1645263528);
        Sy = nL.h("dEAD/2d24CN1bXQgbGH4z+pFNKiBLhvbFnoKYEQymo6pJBXcDxAa+Baqb3jM", 979302526);
        Sz = nL.h("TlAOyrog/ZomudqBNwNy", -1184811754);
        SA = nL.h("//jlKoYMSYyT", 788122895);
        SB = nL.h("ByTlhv0=", -248265000);
        SC = nL.h("Ujos+eo=", 1571411968);
        SD = nL.h("cnTarLCD04OS91utIB4=", 805858510);
        SE = nL.h("iDSY2VSub/UDcGQflLGw7w==", -348096835);
        SF = nL.h("4nAa/edV4rqVWO+dkoMCdSOWYIBUxUjXnSCDRzBBRLzHbxZ0u4pZsyHNCoOKT7Y694TbJwM4", 921297800);
        SG = nL.h("7sIqOwovNrVIwPRoGg==", 1652583908);
        SH = nL.h("2ZuW1jkyo2lI", -1753858118);
        SI = nL.h("+XNZccUDHA+sZHUqxgc1lFD5c5Gpxu/LPbg+2Zp7dVpP0JtKAJ28qthoGgEpP55TiMe3iWHt", 903584599);
        SJ = nL.h("EmiZqU1e4Ks/nN/fGSw=", -1364901927);
        SK = nL.h("WjwA3MhspQ==", 2067449128);
        SL = nL.h("CK4UctT/GnZUNHmNbrDuZu8fztdYV84pBh/C8jPz0tinx30/2kE2isXhAAJ6U5aaGwgynJBwMX5UNyMpfpLwggXdtwBGu2OdnmAGMEeo", -1222558686);
        SM = nL.h("AS8eHQbKGsaHHUTu0w2ZdXu6wluiBJCF0ppOg1kLsHIgZ2fq5Xs2kY/lBPNkyTJN92UzVeE=", -1044509395);
        SN = nL.h("Yk5dqMTHO1OgvR+mpw==", 1852023913);
        SO = nL.h("76vVl5dG", 904853910);
        SP = nL.h("1GcsYW8dVVgPe57SQffg+GMkltj42fAJ29jon2sr037o", -1313694947);
        SQ = nL.h("8/rLXydifZd22aoylnFQB5nOjGqfQ/clbg+/60QQLGGu/IQHjMIY", -151725588);
        SR = nL.h("EV9pdXynY5TuC674T6KToVIA9fC4LDoDRVSMk9hcb8LFVVUZHkg3lQ==", 90455821);
        SS = nL.h("PXdhjuiqGXj8dRo17w==", -946176157);
        SU = nL.h("odkEGYplNddlmCFr", -1399491271);
        SV = nL.h("8kcQzldY3A==", 1033968072);
        SW = nL.h("FA3i65w3dA==", 1324758037);
        SX = nL.h("2xXg0XU88MfnZiam", 1430831970);
        SY = nL.h("MO5Ef4OtJDWhjg==", -1529091981);
        SZ = nL.h("UdN6KkR+bzv7YQ+j3A==", -583232496);
        Ta = nL.h("WjCPIuqDClt1EFJy", -2126422014);
        Tb = nL.h("O3h+1w==", 499652804);
        Tc = nL.h("OxF44WesVVzrhd2Dr6g=", -356418208);
        Td = nL.h("qWvmK6QEnWoKbw==", 2083646540);
        Te = nL.h("QUHwqI7f40NGcw==", -1283689997);
        Tf = nL.h("84amUHJZYxiKhJnM", -652136048);
        Tg = nL.h("K1II7s4dBg==", 1268151879);
        Th = nL.h("f1fIkORFQQ==", -758529753);
        Ti = nL.h("J64rCk96kEx1nA/GWnuxoQ87U4kX2D968mfF+LL+szwZBILvjKFYrZoNHPj4ruNG4cde4q+wfI8=", 1884974604);
        Tj = nL.h("eBune5wBNLathLzrIhEAcz2mRzER1xCaV07DavxUY03ggXFROKjIA4kbKA==", -1619642986);
        Tk = nL.h("5fdzU9zZ28gD1w==", -2100691784);
        Tl = nL.h("5kU/8xHipg==", -295361797);
        Tm = nL.h("jpyeIw==", 1383879653);
        Tn = nL.h("en/W", 1056144321);
        To = nL.h("jlvbNYEg", -134563684);
        Tp = nL.h("wbc4u+r5vw==", 1543255575);
        Tq = nL.h("hgimElI=", 1011894323);
        Tr = nL.h("fmXDNuSrzu2j", 975758989);
        Ts = nL.h("Holy62FIZDgAgh1e3YVMGQ==", 752996907);
        Tt = nL.h("jYGc/uLBoqXec83Mfdh2AUw=", -1060284408);
        Tu = nL.h("TFOGwOnr3x8=", -2064101507);
        Tv = nL.h("UdugQsWR5pPrng==", 1678690375);
        Tw = nL.h("VHhW7m/GbVrOH0SYX1HwdL6bsw5h0W5kA64HPHG6xwkxv6xUm1dn1dawUQ==", 1835807529);
        Tx = nL.h("ei8+R1gQ", 1420392419);
        Ty = nL.h("pZsLidZtupZdSVcMeY4uH1cyOdGyXq8VLqqEK+Z9iK5oxeirqYN3XF4=", -1607278801);
        Tz = nL.h("vzr9xQjRHThDsts=", -1437854499);
        TA = nL.h("QGNUy2S97qfEFNENIQ==", 886133398);
        TB = nL.h("nQDSxvxr/hn9clvt7UU=", 2045783904);
        TC = nL.h("UXkRfuckKnY=", 1612196237);
        TD = nL.h("2JZoX2OMc2h5", 96747449);
        TE = nL.h("rl6pw+c=", 34559363);
        TF = nL.h("B476vJCbc/EaT7x1/RNnIETwOn7tlTJGFYxx5gN3Olv7zUe6Vpb8", -1589249611);
        TG = nL.h("e+vIoXVnTkVmUEcUCjBFc5nJzILEkNRODjkSP/XPeG6vyL4sNKU6SU3jdL+YOXjgr2xh+f566EldjK2jBuVq", 264172716);
        TH = nL.h("Y7sg6Looq0B8UJAVXtY=", -1978121277);
        TI = nL.h("YZQc8jr0a6MyHv1fGNDFvrjGXXrLRw==", 1154320727);
        TJ = nL.h("HDPw2KHOnj/+OdBejvO7EMP5Y0oaDpSYB8nXAiVM", 587476995);
        TK = nL.h("hmU/QvIlHamfj4VdgG3wSEVi0IjK", -339959623);
        TL = nL.h("AMPEpnwcEJUX", -973696475);
        TM = nL.h("hoTME+mMXcuP", -1010432642);
        TN = nL.h("zJEQTl9wgiCjciTQ830X", -1989007900);
        TO = nL.h("+OQn+w==", 1795299318);
        TP = nL.h("u8REE6cBdw==", 1048579891);
        TQ = nL.h("I8EY8GFPU2sl1gw+Ny3qbkQrL6o=", 19362706);
        TS = nL.h("FIFFOqNIdYvwJDcuv0LZDcn6Uuuj0uCzUCfESTUscOu9iQRRpCuKkh4biYoljwxfhdXv6Vv/V9sTlg==", 592939845);
        TT = nL.h("z6VSnUYDO38Wca9/uWa0+DYrLsTlI+BvUNry416nUUKZS7JkEyVmLC857suIotc+7pQU/FZ+9PlqvQ==", 879971545);
        TU = nL.h("HsQbQHdd+SNHGtD/iv0YCGo8GBjIDLZwx/+6ODclzxhDErke8hVJnNu3Eub0FR4ppIbM0V6HVHUsAq0xWosl", -1277918518);
        TV = nL.h("nHNpZiFzho7yBm0=", -445116190);
        TW = nL.h("LGMLsfoARGEl2Q==", -1259491114);
        TX = nL.h("YWhHP6wcvXU=", -522635672);
        TY = nL.h("3IGeajkUcFYejF9D9rWOJ89jif45uX5HvpY6WLZcdTAHiVHZMFsPPvAIlGBVbU4DM+IbjCFU", 1355667625);
        TZ = nL.h("M/C8EMsE4Lb5AWGRweL8IKlh9BPHcACtgF/phn+EEgJgmzu6lBHcOnQASThn", -957687874);
        Ua = nL.h("F/snPHqxDgkffyoNfSN+LX7we3tloNW+xL0rH+QYmplarlrur40Cor9lyIhT5Q==", 578536279);
        Ub = nL.h("Bl+91vVlbBTHO2doqfEaj8vSlowd371XNVUg7UZ/9o3DccdrSlxPyXpriW+xE9/E+z06sBjCeYxh", 1830466573);
        Uc = nL.h("k0/5Sf71ovzE/DCqy60YJcLDmc3c/rdSn0WlkG78UzwZn/5TlvfmZC9Zt8ztGjg+Z1zcfU3bzHcl", -1722992685);
        Ud = nL.h("S1pgJA7ugqKzFAb4SFMLL7MsYIiwoEL9uzrAlhkEm5N4uKFCEfSlFii+H9w4", 164642046);
        Ue = nL.h("CNOPgED/X7AUse2dFN+EVHNNm1l7vgCZ3TX+VlcdhWE1wkEeEjZ1xKR859ro5oNtfQ==", -1338682407);
        Uf = nL.h("zMdpUnNyWfT9H6s=", -767782934);
        Ug = nL.h("/d3K+8l4", 1377990465);
        Uh = nL.h("14+PRk63wsfj", -76537554);
        Ui = nL.h("Z4B78lVblfAs", 2128899752);
        Uj = nL.h("yW7+rjJ9Cg==", -870835253);
        Uk = nL.h("Ji9ho6zimtEgiiTLax+VskpTNivm8sWpOlYwtAS0LVVOm/1dRidhaZs=", 2079306966);
        Ul = nL.h("iN6E/vqQYOmBGYU9cDBGQAF2CLf3Tv/JDXfoV6VZCBmfOhgb1DnaYNL82XxZWg5B", -855381966);
        Um = nL.h("dr5RjA8dQcf+Sq8=", 657001067);
        Un = nL.h("d80drgkYTgh4", 1647680683);
        Uo = nL.h("urPApxgWRJT36Sj63fFAuafGjjfdteSjNW8NHOatYLnjTdy1+jOeF2FGCYYOBDnwdTPLI71b", -453565551);
        Up = nL.h("HFGSMm2Sp5F3ZS3wzy+6j+Yx/dAlepDoBCoB6knBFO/3CQ8dXUbsHOWpg2we", 1045226950);
        Uq = nL.h("DklQ2UHyxVyXFTP8x5EjPg==", 135261643);
        Ur = nL.h("NKMOH2V8PBwEpQSwqg==", 1033035074);
        Us = nL.h("TRu7sdWKwlZJACXFRJgOOGH3h8vpvA==", 647330090);
        Ut = nL.h("6aDLHb41jDvBEvvQETu8PfBPpEf0DUQ1", 339715922);
        Uu = nL.h("3MysiG3LozBynuWvm9kG4QcNOySEIztXvePjLl6siG8=", -782664622);
        Uv = nL.h("o1mPuOcsm0/8Ggb2", 511628915);
        Uw = nL.h("tvo6LYG251iaINr4gzo1gdPw22bUYOnUnQ==", 63349081);
        Ux = nL.h("WPlHJ+XUcMpkRaOBYdkwQ+bK", -824616805);
        Uy = nL.h("xzQ2SmbrJRYu/I7exojobT0b9Q==", -1069846936);
        Uz = nL.h("8hcPvtdJmLaTRH+p8ERBFUyhtZw=", -1440879609);
        UA = nL.h("PQmrBXnXJWTHfvCCUS2ysec2jBwtn7Y=", 455503328);
        UB = nL.h("Or4=", -31829693);
        UC = nL.h("XKvJ2vUugTTVFDhqYHkJSa4=", -1924883794);
        UD = nL.h("3YMx87vF87cVBKrDPkiYeosR+rPuC1m7MJ/gDVWg8adtpvJlMQ+2VdTQ+agy/A==", 75776519);
        UE = nL.h("cFV0I7Kvtk1PzA9Yan+knIDIvknVLqWs", -224356091);
        UF = nL.h("p4BCxS5xZniN1j0lHz/Lv+1W+5Mjjrnu1sZuJYC7x1DvjAqr5CHLNY5/tw==", 1316102311);
        UG = nL.h("DJj8g3nVXJg8h1Iiu4mrAhG8b8VUnNq4", 1073578167);
        UH = nL.h("DwdZDfraBZU9+mFf7FZ5RX078Jy93sSwKC/yY6ZWTAr+ZJiGKDbs9WrD", 1894774888);
        UJ = nL.h("MUKuJODTO2ACD0M8gCbkR48N", -1246877383);
        UK = nL.h("7+i1+LmbSsGzqh3Smy3fzoKJiZ9WEFISlaHwrfbp0IPZVhB895kXwn6S/8MbWOxv", 1384960859);
        UL = nL.h("6/zsxAAPzsZ1d9TdH8s2c/UKxCAsrl3JHEzWDK7ZQkoJffNo7Os7Pg==", 1301955634);
        UM = nL.h("cbxzaF85VB9VXmH2VVC3tIE/yg4mK8xsifptY0OQqV2W1LqJKNW9KCzF+KSk2zZVKPTopHA=", -1436183157);
        UN = nL.h("ZyYLd3RcDaIe93lLtzLfpBJF5abvAv80siclJNsEyHFgMN00BsU=", -1973205531);
        UO = nL.h("+igQ9iQyDpRnHQycgPAFKEC+45Vsp+ADj+g=", -2074460511);
        UQ = nL.h("zKIlTTSin/33RuTLIqF04nYkIbO1uw==", 1572090334);
        UR = nL.h("n1nFOHb2qB2wfqNaV0v3n4C/MVqn8w==", 1795961478);
        US = nL.h("BkEZkhxgflCotdcj8YeIucrq54ag5F7Jm8effomBvqB4+pekK8VBvRrQ+1MGwA==", 1991680672);
        UT = nL.h("CDQvYvatX13CqM6ZAic=", -156023032);
        UU = nL.h("qjHOVnH+fF+/dA/uNmZ+qFFQ6w==", -267465445);
        UV = nL.h("dLypPst4mqs7v7s2mNG3w9w2VIw=", 79377070);
        UW = nL.h("Y7Thqhwkn+5JElcVmtR0eBocCw==", -1763424658);
        UX = nL.h("JsDBcNEkhk8CQQ==", -556037572);
        UY = nL.h("OC1xRrGmg0lJ8GWB/JxRjIiZgQ==", -1051872101);
        UZ = nL.h("GMrNcsoDtQy8", 1265206548);
        Va = nL.h("Epp8x0h3q5Md", -2006646152);
        Vb = nL.h("D3LoXN0FP9QMrA==", -412688980);
        Vc = nL.h("WQO6VajYJexeiQ==", 827317813);
        Vd = nL.h("KWlxVojvxTmpEt4=", -2072813048);
        Ve = nL.h("dZfm3jOssN4j0qU=", 1227840818);
        Vf = nL.h("q4wRq05TRAhiJXHNjKJM", -1255469189);
        Vg = nL.h("/6sDfGr4LFxcYTxgWDsGczbpba35vFVKO2GfR/au+iXweTqFag==", 1358677052);
        Vh = nL.h("6jiGLzKMM0mPawSrx936zJnqLL9I", -1508010671);
        Vi = nL.h("1EWed2l6xbu7wxM/6sTkctxgfdK5", 332669054);
        Vj = nL.h("Cj82DQxHBYXTLI2zYum2pF2dPr9Y", -1210224033);
        Vk = nL.h("d8uC8/nAc9rf6C8fOPRv5WqVeXIGzkU=", -1021019656);
        Vl = nL.h("e9M9kOAFIMNmfEqf9TTeuBMu2v8N", 861790615);
        Vm = nL.h("7OKxV0er9ci0inxjcH38Q7+Kw2hoQGQsUGl4i7lcHEoq", -33686640);
        Vn = nL.h("NDvvO8lJxmDUq8CKoOBGkkP3BTyIOAA4Q0iG+MHAtq/r5sJq/LpbNhz7OaAJFpA=", -1214196988);
        Vo = nL.h("QivU5Wy9sBTpySh4wDf1fc5sLrJh9ZFNbX46tKSMeYmBG3qp4jgQzAM=", -399418424);
        Vp = nL.h("V3gK8gAfglz4CAdmIrs+u6GTudVy8Ei6gbQB3ntLHzNyuz4ljV2cSA==", 272357252);
        Vq = nL.h("4QEhqp8xJQacpHESWW0gGjWFqpb25y05CS0RkqqcM2a9K/9aGGf9pQ==", -569372054);
        Vr = nL.h("Q8s9t4WlWcjRXY4MmmzX/abfrpmN", 945668633);
        Vs = nL.h("7vASwtXICYLcBSEu9HuD9XXQuMpT", 1327370145);
        Vt = nL.h("ZTpXLtDbiVnSsH1hDkGAG+eRIXsvc1E/o6MJefFnNbwEyPfJiHvDa9zzt0JxNw==", 1857774803);
        Vu = nL.h("xL3NCfOK90goSWMsGh4pntQGd9jb7K3skVmom07HC35Py47lb80RUI9M6Iu/rDjOesjE", -1369136286);
        Vv = nL.h("pnA3KP+uBiue6qxacBSQNeUFVxnCGepho9pawJHkdoIxYH1nzWEEe8OmXNHdSe0=", -612968131);
        Vw = nL.h("gQzw6C/FQoA8UDUjcEuwTAvnrpC0tH7isJJbJTPen2Dx", -1038847816);
        Vx = nL.h("WjDLRY/OrOSDE+doTFIDIwpjBrNU5e1zA4tjvYRX38y5jfonCEZIBMv0wPA2y/GRCK3KePY=", 395536378);
        Vy = nL.h("hAysPe+kao1VoHXn8KvE", 1464302559);
        Vz = nL.h("7Aw+wnnxkYj1svbwU/gNvL2H3g==", -887507676);
        VA = nL.h("CFrZhLb62Q9ZrKQpR1IyyK85Wg==", -630923618);
        VB = nL.h("+UcpIAE3o7QnJkpIjt9gSCDR", -2009438516);
        VC = nL.h("8ZImXrGgPiPXj+gTgi1rpRzJ8wBo", -1852042411);
        VD = nL.h("MA9rMit4Xxcdqw==", 643015510);
        VE = nL.h("FdEMo8TMf8fGFNQ+j4zMyiiaLmdHOhSzt5phgaEbmRPHJpmXAJg3D4hIe4cgA0I=", -492291712);
        VF = nL.h("JUqUabQIyPE6ch+qloGMxv0=", 457783788);
        VG = nL.h("Uk4EmFGg1VydoZYCRYNg86JFRvd+NlhkmQ9QlwuuStwhG6KsDtV8Kq+ujw==", -1422189695);
        VH = nL.h("kPSlb2M9Eg2ytg==", -2046278587);
        VI = nL.h("4aaoX4ZVCY1viZVi2Ts=", -806665469);
        VJ = nL.h("69B52VaWgKHcrnQhn+vQBG0XeNNX9jUknufp8znN", 2047845964);
        VK = nL.h("gKPsdnWAqd1nCw==", -1728134072);
        VL = nL.h("q0WTJaZ1Ge2CVgd6Zfhs7Fg=", 1677865448);
        VM = nL.h("oCqOLhk2UMFRkTMJUlJScM5d0I9YFKZSal83NiXQpHgJ7EHHijlGnipxKg==", 153831140);
        VN = nL.h("2mHwh/Bm6x8qOVc=", 2069956397);
        VO = nL.h("Kxfm4ApbgVcC8NkHniEDLb22hiazzTbsozUgw73HahFSm1bMuYbJ0rDBaQ==", 1821283406);
        VP = nL.h("fnC+S3KKukB4vDZKXxD0hOUzLvwTtP/fGy2cBh8spN4=", -190545126);
        VQ = nL.h("yfRC19onlNLOXlmbCQ==", 576329487);
        VR = nL.h("qoUyieSwIsV2bVzQgyM=", 1810268990);
        VS = nL.h("Vl9zXSswq9rdop04rkiQwvru1jedYWCiWA==", 1768686116);
        VT = nL.h("WnvjA3z0oPPFkJGbF0jvS0wFZMGEBH6I", -809901252);
        VU = nL.h("OUXfNA7uEDukNBFp8DtnBCLD9R69", 963016212);
        VV = nL.h("nghfytrF4gFC7QzsjhdIQA0bHA==", 865017743);
        VW = nL.h("VgakDLgGYtGeYPrVItP0", 143888711);
        VX = nL.h("znTN44Zsgl9wgrQJ1Hi5hg==", 1757067512);
        VY = nL.h("i19eZTmiVw6jxe5GFB6zJiXK+yb58F8kN2sj1x2/uE3ZBCO6tvvmSryCBJNIhLguXlj1Ew==", 647405873);
        VZ = nL.h("mThGr+n3TuQsdc2Eub8=", -500122625);
        Wa = nL.h("AAF+VAh9e6Au2uRraM2IDovsCo2QvIKnm63ktCSHUMRr3vqrIxq+81xqbQ==", 1795146746);
        Wb = nL.h("JEPL+TWNHoFh0ADnCe+o3koa", -611752156);
        Wc = nL.h("s7VLdtqaxTU=", 1377515942);
        Wd = nL.h("oxKjY7Iz", -260578745);
        We = nL.h("vv+KxjTVp+7ORnsDYUrr4/5GxuCXi5IFtmw6iLr1KQNXoYo2xEw++yU0NoLLKA==", -1895419786);
        Wf = nL.h("We66RT3pRynJobbR55u+yJ2UKpc=", -685536257);
        Wg = nL.h("pUj/PdaeLuv/Xs/ZkZDtd3oJVALyg0Q=", 1511844144);
        Wh = nL.h("c9MgWZZgXfS7waj5i1AAv4IulZuVHRMTVomvrRscKUr8UecVjIp73zKihYGrc+hw", -1907667084);
        Wi = nL.h("zr5zUQLlfmxPDkIk9/NG", 2031685201);
        Wj = nL.h("Dw9q/8PBnbi4i2hpnC4df4UNMLH33ZNrCQ==", -80888691);
        Wk = nL.h("FgIjKW/X9F3OkSxWH0jypGDQu3Rw1tihEaI+ABD8qpDYJpQpnfny6fRvOEVNvmOSyXBQ7yp5CEVaWw==", 1957509076);
        Wl = nL.h("yK3a13MGRq4yIEoyJnNCJy0dlDo=", -827316732);
        Wm = nL.h("TLR1s6GTnE5Kx2bgrvWPty936drpnd2f0BNYrH6O8hAi9hzjJQUg5ptk/ks=", -1247797214);
        Wn = nL.h("XblEI5ODpAWJ7mIyjezSVGwtjVnkiNFdUQ==", 2065063785);
        Wo = nL.h("q3IRTJtPdI1nQkrbqpIguVAk9lMhS1UnQd7Utpy07+zWjZ4FMNLaP6e+USrLaXo=", -27443886);
        Wp = nL.h("AiMX0IXvLZQW9FlO08wWwe2yL+VrRKDqAGY=", -1530396841);
        Wq = nL.h("m48d55lhaIB297CKxA==", -2029040248);
        Wr = nL.h("qtPOTyLdN9cgrCA0/+KVnZMLAyIljDQS2uZp", 1307961030);
        Ws = nL.h("qQRYB9YcUEXKtfJzPAVAPc/XWR4=", -695159336);
        Wt = nL.h("Ef/GWdAL4SQJbvQ9DP/McGVQvkhF0Nb5eSy55e+FC9ZLrBworl7za4k=", 1480862275);
        Wu = nL.h("omxKMXvDlcFqEKtpheEXFk7U/LoAmlFo", 774201335);
        Wv = nL.h("rTkG3ZT4Ca8NlCXkjTQeF2CjoA==", 113239526);
        Ww = nL.h("RNdl0HV+R8QIQ3lcTtYP1Ru47Q==", -2003432231);
        Wx = nL.h("cSRRZ3vYFzcZWc0=", 1108194087);
        Wy = nL.h("jVC5/8q/TqqxFgHlmQ==", -610927549);
        Wz = nL.h("c8aHLFsYSkLYLqtZ3iy07P16AooY6Sc3JA==", -406228676);
        WA = nL.h("Df5pWnd34Obc8kk8+Gu8LlUOSlVb38M27HY=", -1799858969);
        WB = nL.h("m+z1V0D6IvDpNenWTqt1vxCpYxvophkvyIZe0A==", 1659635535);
        WC = nL.h("rDZjVBhAazE/HiSDqbA2g8jd50ybC9gx", -1367406127);
        WD = nL.h("p2mNX7RF4wWk3JNU8DNR2IM=", 1555146266);
        WE = nL.h("3rBd8J0GXJQGfepfl30xsPA1PQ==", 1120539368);
        WF = nL.h("47AE5wu3id09a+vX94w5342PNg==", 1879305879);
        WG = nL.h("dmtSWZSaLgbL9rAXR2g=", -674427973);
        WH = nL.h("H6osENs2x4yYxcEtkvnNBbVKK/M=", 2084585817);
        WI = nL.h("8cPBR4uxgT3QRubKcXnxngOVbfjs5eJMOnAahWTqn5Yd2iAy71PxzQFgYHplTg==", -1480470212);
        WJ = nL.h("wwu+I4gECrz+wsMEyQiI5ye5", -1162238231);
        WK = nL.h("VcklWA707QAtEVS2jA==", -41926291);
        WL = nL.h("N8ydS8PClU+chc3gFA==", -2091604464);
        WM = nL.h("h1WeRC2aXuYWNw+ZCwcY8mRd", -1536733806);
        WN = nL.h("EJRlhVdFiJ8belcYtCpR", 1647259271);
        WO = nL.h("ZyiECBWJO67fn215UpFl", -1264487685);
        WP = nL.h("PrRuAdht0mp9l7spGbpoIZtRWlVG8e8=", -1494422580);
        WQ = nL.h("xV0sqwKyMIBtgW1VIeCAcsE=", -2124518666);
        WR = nL.h("aF88XCP7db6y5ZwpneyBYQ==", 1077057332);
        WS = nL.h("nH2rxKcGjIFu8BLsX1hsM8zLfIP9ibw=", -399866080);
        WT = nL.h("tEqYy24M6t30risGCsd5pFoV", 62776478);
        WU = nL.h("vPiMBZXeOBhiair5RkE=", 1445306981);
        WV = nL.h("2Za7Na/K5z2rYTRX", -841955743);
        WW = nL.h("5MCftvViCH0lOngr3wTZ865Y/HkblA==", 1325782805);
        WX = nL.h("Sk2FevLCwmBvaG7ZPV6y3B+5lxcstD05V1A=", 517263270);
        WY = nL.h("fWz05W/Y9IT438TJumVwFA==", 1375698131);
        WZ = nL.h("AFk3SSUkjnscp+uGwUVSuBXVUAupmX8q2dAHlx0gwEhoATN3Zzc8c8qr", 310894356);
        Xa = nL.h("ppSleo6OgK5qIi2jO+4=", 81318561);
        Xb = nL.h("AU/PK4w3sRIYMncG2wEYiMbYs8130PLZ", 381031009);
        Xc = nL.h("n4FfrbyNAySh8r08EU/ttsvolViAshHfYOfpUUwhUAp163XNUQxiUGo=", 1801061070);
        Xd = nL.h("hKSWBrmzqEzSJA3EnsM=", 1158533577);
        Xe = nL.h("Fx4tkngz+R71jS2oAPR16j2uJg==", 1229515099);
        Xf = nL.h("+gHgWLqEYAVfvlh4UEmtgH6KKmxczw2Z", 1115722281);
        Xg = nL.h("92SUcVz73J4GFFAHrK7hUR3RUwiXgsrXQ7HLVPohNgwFTjJekKKrxA==", -1517216824);
        Xh = nL.h("GXswhJ9sCIgI1Kx839ieskViD1VVBQ==", 151622342);
        Xi = nL.h("IQk09taZkEu3A3/AAsOSjLasNzlp1PCna42hVbBiAK+0b+U=", -1719190359);
        Xj = nL.h("jqEcwv+bEAbM7D8a3QszNQ==", -1980840696);
        Xk = nL.h("/yle8n8eNHqC4a95Dm6vsWr9LE3KCJJb", 1973119598);
        Xl = nL.h("zhBV9r3HDegbxh6EKXd1Ento/5hOCCZ9Uyu/VJUVv1Y2tHG+4hfZ5SW6zl0wMvFgdlE=", -566204328);
        Xm = nL.h("rBSDnHX0HIo6ew==", 1330752288);
        Xn = nL.h("1nZ4kkwkwqTj", -1528300795);
        Xo = nL.h("arEOi6X0gNx7AelS", 457242631);
        Xp = nL.h("OuEMu2F0cNcBIHUdfA==", -172507655);
        Xq = nL.h("nzVNF5j3WnpK8Fc=", -1915213156);
        Xr = nL.h("GSNdoBJN92amYwzlNm87XXXvROKu7g==", 1074651595);
        Xs = nL.h("qHJfL1L4QxS2TjPk6amN57bI4xKB", -1591665642);
        Xt = nL.h("uROswjFxmbF7jli02vxpdB+w", 1544700957);
        Xu = nL.h("aQn6x2A1MxzuiA==", -1281986174);
        Xv = nL.h("exCv0CTTn6eEab4YObZKylhR9w==", 1974977430);
        Xw = nL.h("uN5cn0HgRH2TU+t8aofITLHxrEGJ77v0VW0Q7g95lBwVsfq1OI4n8G1wBOG0Lg==", 783771324);
        Xx = nL.h("/DUGve3Msu0CwJUFszipz0LQGQ==", -1817592713);
        Xy = nL.h("TTv3MXjVzH3Br2PbX1AzXA==", 1076558588);
        Xz = nL.h("adgLmRpMekVBK6XfdSKALiw=", -603695697);
        XA = nL.h("moCKknL+XAgjPMgKoJWa+JcnLvxBhb/H", -404563870);
        XB = nL.h("6ykHtW0HuGM8LudTth5kiby89tMVGpcc+fm1YlAivXRTBxN9S/IX4UXKKw==", -1212791273);
        XC = nL.h("GfAC37+u0aXyrfC5sum3", -511550744);
        XD = nL.h("aQ==", 199863893);
        XE = nL.h("VjYFAeDo33j1v8825J8rcKgtcWTg50q4unWq87mklKM6OeVh", 654218609);
        XF = nL.h("SOXYLASh3DQcpMDDm9MyHlSbCNnnXTV9LKF51Z2SkImEXONnOrnzIdu+TuJiU3BP4lYz", 977917663);
        XG = nL.h("XjI21g1qyqRby/19d0RHpdbrMieWSIG+tg==", 1163843398);
        XH = nL.h("N6ho0Kk9oHuMXAu+Gwrr4g1D+w==", 13482478);
        XI = nL.h("e2oOgdBbTh6oStn9a3v0TLqHZCvF3N+D", 941092325);
        XJ = nL.h("4h5F0AmriSlJ3zrlk9oyTpg=", 1093088657);
        XK = nL.h("UCi1L4e7Gdrw0j1TBdqduJIddxkSJPOCbmFTYjtEsEDoE/3jGkI9bhc5Uw==", -119403614);
        XL = nL.h("PzJiSXK6elvIHeDu1P4V", -164697765);
        XM = nL.h("XT5RyyAiH7vKX8uk3M5zYlv4qsI=", -481293832);
        XN = nL.h("QDliCshcBH9SDXQ=", -689140571);
        XO = nL.h("cnHTh515vszfgnNWZMkbTxZUjFzDCno=", 477060093);
        XP = nL.h("rUimGCW93+gfr1YQh6yr0R+muPCGcZu+sSXzmQTtAKTiKnopTiYNNqJ+mACPOg==", -404225937);
        XQ = nL.h("dq/GepE7X4Ajhw90dgcy8GQ=", -1105374369);
        XR = nL.h("98oEx45bzB+bFX9AtXWc0hkFtA==", -1358698586);
        XS = nL.h("Cu/YKFVJSjaO3zaFxZGJwL+Qnr5YN9i1Pc/2bF/gX6hYISA=", 1754255119);
        XT = nL.h("zthUbnqSucEcka3/2w==", -1327515304);
        XU = nL.h("TF7IRfnTYl7mVXw=", -1164292959);
        XV = nL.h("gx8Ple/jVTSNuxnaPDMeoKgC/LtBMG68RXM=", -2134594805);
        XW = nL.h("AXVzwE4Sp8k87ueg0PU1U1mcW6bGH9/GlfpV9vc=", -1620646499);
        XX = nL.h("+w74lcBFuQEgEgq1SHpXMRkrYw==", -398739746);
        XY = nL.h("zaCVSqlKLmRalmueJA4=", -309140945);
        XZ = nL.h("1YJOT62tnJnMsj783ow=", 436228061);
        Ya = nL.h("e7A1GmEiVmb2R6cPFu2uyQ==", 1948371640);
        Yb = nL.h("luTi+cZr5aYn3iAv7Y7zXFiIQptbEbPOVBFCcKpkSlVFe7FAsn3oJP/PNUH2hgxhgQ==", -743453746);
        Yc = nL.h("Bpx89V1Z8ekkg7w2HtLllJ+mAmHLqjkYOyMh1E+zfVWywxnF7wLt+ll8Z02dKxivKMeRQw==", -1104708483);
        Yd = nL.h("U2KjVbje1TyL8ltlEs87Mw==", 1263494557);
        Ye = nL.h("t/mtad9+kNZ03XS/pDCvpbszwsEhD5CnOuP521RYWpKe3U7gVbSgS2NM6bbX", 65105764);
        Yf = nL.h("mSoDh3+gBG+z8MZ6Vn1b", 1816356235);
        Yg = nL.h("oyYm5wg5jqfcZEK/846nOEaZ7YiEJVCCRnfwH2zVW+zZfh0EUAn45DZAj5MkXCVXzk0l7w==", 1579819603);
        Yh = nL.h("ssxgAPbdqK/jLcJqgQ==", 35656539);
        Yi = nL.h("4HnEA2wqz9oHcyijYiUMVe55IyXV/I+bz37ippw75C9F9suJGlGvMt80rozVdls2AKWNk1PC", -825467549);
        Yj = nL.h("iECifUvtBsL8K6t5SNk=", -203270779);
        Yk = nL.h("Yy7Wd1tUnI1JXYEGp6j3XWk4LDD0IhPOeo1bEq/jldSgpIHTEWaNE6kxRohg0zBaHhIC", -1340013849);
        Yl = nL.h("rxWAvAKqNZjEbeqJ1lQ=", 1082406914);
        Ym = nL.h("Kv64EEdqCyDeGAvqmBiK7WEkZ/bdBprPWT0extIbiuVr+tErlD2B1y3wpdy1Z/mvapfd37ewCw==", -514884860);
        Yn = nL.h("CSlC4aYY8FSaRjA=", -1281331781);
        Yo = nL.h("1IuMgYLcz/S7GxcSYGXnWCmnffqIJ/+2xzcG7E7N9FhrqcchiYCzV5O4mWULQB4=", -1448573209);
        Yp = nL.h("RzxYmYOhE4zrAy78V0gI", -415342472);
        Yq = nL.h("x2uQv0QC75f/nyxtIeTEoFS/eXsdSzLAwCbAOFS1AI97JlKR4TDnMTBk1QXiYIM=", -1104608213);
        Yr = nL.h("4gVOuYR4x8W1H62UTDhSiXGlO58F", -1095905757);
        Ys = nL.h("Me6yyufp4JDbZPEoi5X10shl8NW90/4vmrsxCd3xGYjrXPPrtfOnDFbKVB9vkQsNcYumjw==", -2072496282);
        Yt = nL.h("KTDL4JMvMdjSDqcDzGUOrw==", -238192606);
        Yu = nL.h("dYK1Vaj0soYJFG6Wi1AnM3XX0Txc/OI9OAiM5uywN6VitvajXmbDd3HrUmtwNF/Ttg==", 1923293348);
        Yv = nL.h("sBT2C3yGNoH2StPRqJoIjN8SNozZq6flWQ==", 478750470);
        Yw = nL.h("GhAt8/GiEzNEZouVVRxHnS+qpZiXDX4wT50zm9ZBd5iN2BEZ4YBhgiUvcsisI+0=", -1127190714);
        Yx = nL.h("gizXpPi9xhOhbh++RWxV", 1225179363);
        Yy = nL.h("MMUokeoiMEVUSgo4P3mMgCBdWQu3vHC3XmDIbnjotEFTbsgcqXfiAzyA", 1260357070);
        Yz = nL.h("l3LctJ9W4Ja1rCfUsohTQ2ZSqtrb", -28099474);
        YA = nL.h("22S4OnbZDfLd3J6v2zJKuSJz8A==", -1323306252);
        YB = nL.h("qUflMWCsF+JMyMGFzte42a5nwA==", -234300504);
        YC = nL.h("XaZ6T2owcE6iDCZRSnqgs77Gv2EB9qiOc+mBBuwepA/FaWzpnKjnDkoZEx32AYEB", -153790059);
        YD = nL.h("p6kQxcMlUjMKF798YuEKmnE=", 1124774448);
        YE = nL.h("5eAD5tBoNsgqUKIUvaK3kbRY6i5cMh0G86XdnHaeVl1WOu4WD0k/8O4aOKa7iKI9rH5Naw==", 837305058);
        YF = nL.h("exCqsCWToYQoM4N61ZU=", 1748739078);
        YG = nL.h("7SMbrLiQ1IWdeRVss40H", -264836993);
        YH = nL.h("h2g67FvH5lnrMAld", -818866692);
        YI = nL.h("a61KQsAxcuHT38lQkanl0TYN8GnIUag+tQqITVHoB0nC36R4K4ett9RAsDc3", -883172966);
        YJ = nL.h("W/QBdEZZgH4g0RRjffvsLsEkvgZMq6S69zdjnFu4bd7p5S4hFEGgFL0MsIOqYhKFb0Y3yL/5xl8B9KCV", 905271859);
        YK = nL.h("bucPxvQnTYu0DCn1VW3gOZnOV0M8bQHgm8xuBtuurEp308NFE739y5zPQD+EBkI=", 1810746921);
        YL = nL.h("1VAj1Mz/diwpiAcklp73lmnJJl8rGRA=", 1896071360);
        YM = nL.h("YA/tKwjQ7JjOITBqYgZELTqhCVgiQOlasVs=", -120356737);
        YN = nL.h("3S+/fBRc6hrU82CtjfZOajhcrxKxHvKj", -1186377994);
        YO = nL.h("D9X0qkxBJ8bjM7PMBcGza2GByPCiZqyHFysNwoi+bkbIwGcPWjSO7g==", 893201910);
        YP = nL.h("FYkqDeXF+Apyeg==", -488197626);
        YQ = nL.h("hfOLXJjM1NqTAw==", -1881592940);
        YR = nL.h("aZZO6aba", -716444741);
        YS = nL.h("zhHlpQeP", -472319436);
        YT = nL.h("d3Puuw==", 571593153);
        YU = nL.h("NvgDPA==", -1802316651);
        YV = nL.h("xOtoy/wWGKVLUXhUgUEtAnzzRyfiZ0YnOD03", -786369418);
        YW = nL.h("bNWJGfjJm7mbY3sRVAkHNAsdjwOsGmYb4c7TeQcDg37DBLPvbceOLO41/Ps593ee2Gddp+nGZw==", -1576858966);
        YX = nL.h("AoxOkQ==", 1967999478);
        YY = nL.h("W9NmlxM9+7c=", 809392796);
        YZ = nL.h("2dSaXL5ABmunyPLI24l/j15bXNtWYDslwO6kfI8u7WhJNg==", 2115406925);
        Za = nL.h("Ss0InHnlSjMzWNHlMtqP6DXcYg3kSjxiXJgmtXaWcD4=", 1764623766);
        Zb = nL.h("Z8hsSZytbvkI8se863U=", -1428639269);
        Zc = nL.h("d9ZACsZylBtEOyLqIv9BoVMfEnKqH1H8jdc=", 704504646);
        Zd = nL.h("RcO5rC4oyMG7zKz2OW0t94lf84T5txSV9D7NbfyCd2G0mlOhHX39L9cuHUEbevru38E/yy5PCLz5AA==", 1417917137);
        Ze = nL.h("RQ4qYwjvUx3X//I2+R4dithITMB9W4hdBUuuoUJdEZOA4AukzTgcbGIT6YxoKRngTN3O/HsctKrahA==", -512123770);
        Zf = nL.h("pGUcSJxJtTdf2S+18t/Z7UX6LRGIed5mKIYbUpjPSDfz+G7l", 2132945252);
        Zg = nL.h("CGAXM4LUJHIxnrW5cjnI3Slhz+zvHqZ6", -1188949272);
        Zh = nL.h("5WEFR9BlW6p67YGIsHbdV4BTnv5FmOK+6bOx5DwYKgZz63vUq1eKLFkSLtt8Ag==", 660931162);
        Zi = nL.h("hqQbPPJP8oKso9Q=", -1716693267);
        Zj = nL.h("Rk1R+DQDDjSmhlZzqZC/mKitZIeuBeXu", 561291504);
        Zk = nL.h("nraUuSCyr1PPkZzsr9TL+3WMCKdH", 1184299505);
        Zl = nL.h("6umw/xP9ZSFUF7uGuZZnj8GVFE8H", 1393492545);
        Zm = nL.h("62AFwPhV0oA/tNxWUbRZcmz55opKAac=", -1661234450);
        Zn = nL.h("xHIu39YILKSMSxymIFopLfjsqJOAGQ==", -846840651);
        Zo = nL.h("R1ao8yKcEeNVhIHW3XJLxw==", 1567853396);
        Zp = nL.h("lQVGGtfnXNMlh2fi1wm8p+kg8XiOrwp3S5W73XAh7JfbZEvxCGjEKkpfv+M6Y7+k1g==", -680691719);
        Zq = nL.h("K+4evh0bDO/mFN2qFoPjQqaspw==", 2093354956);
        Zr = nL.h("NqWbBlDxM0WRAuseN1yu48zsJUg=", -264030137);
        Zs = nL.h("QQ3cPJpwUi86jjJdkvC2FV97yL+D", 2080477571);
        Zt = nL.h("rmhEuODp66HJWLUOk/bVFg==", -1014829125);
        Zu = nL.h("96HxuY//xc0uA8FdnfoW", -1329757388);
        Zv = nL.h("+7UsazVOuEA6ZdKdL+qQipghW/Un4FcF", -880641268);
        Zw = nL.h("NNj9qrlrk2chfCtFkPAwjfKVDxEyVRFCN3Ss3r7lUpXFpvT+Uerdj6+A+x7a9Y8ZLH6ntYnFunG4AQ==", 410865268);
        Zx = nL.h("HWwipt6A2BcgLhFp3w==", 1147794260);
        Zy = nL.h("McCRlr/Ve5+ZscU=", 2052503123);
        Zz = nL.h("Brw3cnUWgX0mPn3y", 1812932016);
        ZA = nL.h("qBeJBdqOki5mkQfyaASc6ZeaKeTCgcB01w==", 2137740491);
        ZB = nL.h("3rvP2+JtbrjXAzpnEuXcXceQTEOtf3E=", 813953824);
        ZC = nL.h("T5frdotpCu0cRUsgEXbdzqU=", -1918978555);
        ZD = nL.h("gX+7VXBDvPlUdIQ=", -508089943);
        ZE = nL.h("rHrR2RgDYW1dItr0fno07YUWdnOgsyZ+8K720nrbJ2Mou+ZsP5vja2DlLe7gmgQbtWKmhbkTiH7ap5J/uw4=", 1263596718);
        ZF = nL.h("68cx/9sm4zqkr7FAcLMLlg==", 354438231);
        ZG = nL.h("p8iXxQH/d/cCaNkU", 1965816228);
        ZH = nL.h("0rVa30CibwiVbTWx+oiF19df9RIyuPtq", -911695336);
        ZI = nL.h("NK5d5k02KRUWgQ4RAqXvrXHildJoRBFMb2h/F0KSQA8LZQJn3HjHg+kAFX8gaWH8wOA/+A==", -794612777);
        ZJ = nL.h("iHjWdilTouXS", -245687775);
        ZK = nL.h("2NjUaBDd4ggc93PlRU/T+By2Zwg6+h4=", -2099176514);
        ZL = nL.h("Fb4wh7Jpx2bDmRQsP29fPjGz6i55Fw==", -178137966);
        ZM = nL.h("rQkHk9EtYyQj0kikYQ4f9I/4Y8GZWMPX", 947308200);
        ZN = nL.h("AF463yPhagd4", 1475140861);
        ZO = nL.h("JOlivSNfgkJLwSqtIiQb0lBvXQ==", -2097029844);
        ZP = nL.h("tAxiJ3iKTbbXQ09nHh9AWpcqOin8THZfIrbRpToLxgUW", 1644333184);
        ZQ = nL.h("5icjFXUlG/HywKlsjds3", -1141246238);
        ZR = nL.h("svur3pdO3F07+Fh7uvUoXxUkNoI=", -720057198);
        ZS = nL.h("wavsKNJZ2g+Fq6mk0deOZLMR4w==", -2079125010);
        ZT = nL.h("fRE8aPGN21MNkUuXq239Bgnw56A=", -1400238432);
        ZU = nL.h("7i/+rMdvHXjeCsactgSecc5QDVkNsawtor3+", 1470731010);
        ZV = nL.h("n77/gsGRzlf2q/8+RgYCGOX9EA==", -2010780165);
        ZW = nL.h("dwMC", 900025165);
        ZX = nL.h("7ERVErtBka1AM1VgwH3HcP6G", 1300362622);
        ZY = nL.h("mDdAERu2", 1329881873);
        ZZ = nL.h("IqBIh1cIGrBlKR5SycCUpHs2Pw==", 1674386105);
        aaa = nL.h("wsWhJXYi8Y1uxgBuhO1VarEn8Q==", 1923847620);
        aab = nL.h("A/1zlMvOBEn87ktA+efWMFQodFnV/w6I4g==", 1232663651);
        aac = nL.h("YPd3z9bKmX5/HdnwrNvnOOh1eOlRp4Q+QA==", -1716394261);
        aad = nL.h("VnLM/YV7b74cAlCDkY+h5Dr844pofwq0Ym0=", -2074197124);
        aae = nL.h("D+NqwsqB9fqebqaYbA==", 1592774843);
        aaf = nL.h("JPvUcVqD74LVbN/l24YGtzYLu7jKRRbqbYM=", -411135516);
        aag = nL.h("nxhasS2McHcNDgp1zEnzhSjK3Y4Z5lWEZQ==", 650883593);
        aah = nL.h("UVp8ZGVtjv1rDP9/YVpOZv1P3gBcOFP2ZYN/", -1464988538);
        aai = nL.h("B9BaHaE1O1JIMet1B9NJbmwwWQ==", 1449447179);
        aaj = nL.h("UHqYEwNQoFmhiXJiy3w=", 922410695);
        aak = nL.h("9UFKJyTIUyCkpJFJO5GKhGIPcjcQMlq0RigVaJ1VkIBu", -507802786);
        aal = nL.h("Rxe1xYgP0WaGof1GsFQc745jvjw=", 1524243480);
        aam = nL.h("JsjovwYY3xgoeZnXf/Bw0gqajCkVag==", -593070125);
        aan = nL.h("NCUgJp2koRZYZrm67B9OJ8b/PokHacumdtkK0BWvcvg=", -241455552);
        aao = nL.h("gw/k3qZ4NtmfffXEQP9DDFk=", -2046519208);
        aap = nL.h("nBLW5uMYpU5a0rP0OfX9mA==", -373721169);
        aaq = nL.h("UctBFonQfH3mh/QLtxshITbjTfdb2Ogy9y0pUvLatv8+vec=", 1849325025);
        aar = nL.h("I45iywwaKTcMNX5u+HeBkowJ2w==", -992629048);
        aas = nL.h("dP+iQV8s93XbCp5jmishYSzKqAOL69QkUWmGR4cpTPHPPA9QBZKlT7Xq", 1468585681);
        aat = nL.h("PGOsgCfd49XcbUsnS9y7Bo0=", -1099142428);
        aau = nL.h("uuHqHFAD/AlmEc/hnFxJotrBiLM8AB0=", -1203122882);
        aav = nL.h("ZHxmAoI+KKJQKT73dR1JhajD5g==", -526507870);
        aaw = nL.h("V5zSzxJ9n9969tNEYlUsAyzXhoihgAxfHCWdOz36rc+A7KxUGf0qu40=", -1362540289);
        aax = nL.h("BLeVeNG5BjqKieMEw13fmi4Algl6", 1350353558);
        aay = nL.h("uKLm1uZi7WR93MdP8Lj5dPxg", 1116999867);
        aaz = nL.h("ufNhzaVQ7Z1kVofLq4B2jl6KVR2ZUsY=", 2054800960);
        aaA = nL.h("/VLX/VWWKcC3CwD+H+i4fcuI", -1888592787);
        aaB = nL.h("i4Qhl5EHVz/lYPZb56WnfYmNOZ6O", -1684501856);
        aaC = nL.h("rtZrHmd9jQV0qZv1zahKAXCN", -1429718690);
        aaD = nL.h("b6J1vqMgAPW+Qlju/3UX9Ib4z1MiG5McCg==", 154799113);
        aaE = nL.h("H72tT3wU95V/9VTXVqJDB0X9v8NMPMc=", 1720074283);
        aaF = nL.h("f/Zp1+Dyrgr79ZIxwRtPgl7n", 1139672706);
        aaG = nL.h("ZTy7XVKG2K8VvaqGgXjS+TS01vdQHydn", 1738593414);
        aaH = nL.h("aoOYKzMrdOsKL14nxHah+i5m0KG55w==", -552515581);
        aaI = nL.h("RN12AfVeFOYveXOjE1WsrLreNcd9CreSGA==", -1481337529);
        aaJ = nL.h("pGCIPKpc7fIVejAZOTeTHUUKxnOg1YM=", 703578609);
        aaK = nL.h("g6wBXFaxqowDGUhKvfwcRRAKSpY45CviXQ==", -1250171904);
        aaL = nL.h("RjdrEMcyLg+9cjFspuknkvJ1kdQqaPA=", 593897408);
        aaM = nL.h("VUaeg+YBNdb9Yg==", 658548827);
        aaN = nL.h("FgrZ7tCjrwTQNhHNKM8=", 1475087261);
        aaO = nL.h("rql2YX43VUKt41hEYQ==", 1202598753);
        aaP = nL.h("+L3Ihnwb3DPu8+0xC3CWzJ2YC1rELJc=", -2314301);
        aaQ = nL.h("BNZf6msFeT0mJZI=", -1493993471);
        aaR = nL.h("eTg=", -2135209159);
        aaS = nL.h("W4Y=", 1414400828);
        aaT = nL.h("/gc=", -1106078634);
        aaU = nL.h("99OtiREddssiE9M=", 1101486033);
        aaV = nL.h("W0A=", 1924984871);
        aaW = nL.h("6R0=", -2091348564);
        aaX = nL.h("le8=", -1454399771);
        aaY = nL.h("Muc=", -1591981997);
        aaZ = nL.h("OdkEMp4B", 726290266);
        aba = nL.h("Wd4=", -682173059);
        abb = nL.h("As/4tzcswQ==", 949346185);
        abc = nL.h("oiI=", 1161762227);
        abd = nL.h("dB/kkbaA2Q==", -685694037);
        abe = nL.h("GFpbfQ==", 84224965);
        abf = nL.h("gA==", 1593264097);
        abg = nL.h("WDt436k9RQ==", 1473982610);
        abh = nL.h("LWVSEk7g", 1854232826);
        abi = nL.h("0iUPphROS05QFQ==", 718816606);
        abj = nL.h("vcNsTOy5jBo=", 1564155300);
        abk = nL.h("KpPKGM+tyvk=", -448925283);
        abl = nL.h("QhDhdM+l2SzcTOerZfOE", -1556717386);
        abm = nL.h("64lhbu2+AX1K5OG3Hhqj", 653309946);
        abn = nL.h("w++ywfIpxiDpiGA9J0QYS5Id7XNA3D/14tOvRwCY+FaFDcg3", -648037452);
        abo = nL.h("Uci1EM/eB0h+Y55ngKeHnrDyOP5eCeLgwzNvo9no0cRjMDuEsGWmUtjd", -617244265);
        abp = nL.h("iBmLBbgKnF8n3lpkd4Q=", -1728914712);
        abq = nL.h("l4LHaf/Eyhvnboudw5pdKRTm/oCOVgt0262j3NTtHRoz/QrZu7KyMv5z+scU8eCb7xlIQd94amA/ZKg=", -1578599746);
        abr = nL.h("Y7p1/PGMcOaubyHYoZGe6ahj", -1289074538);
        abs = nL.h("xwiuSNwOKkx+NeFWobtP0ZM=", -186025030);
        abt = nL.h("BOkmc+ClpFQPYlHSxecYfw==", -1748196121);
        abu = nL.h("xm1p8d13751rCB+KjGkBx7ggB1fJdOc/GAoq86fW/Q==", 1006017756);
        abv = nL.h("LEOY+1XHLCiWjw0IG1fj5QN+", -1763854833);
        abw = nL.h("PeH/E0MDsDhZ9xqEXpDuEHs22iN3PwQ=", 362985660);
        abx = nL.h("E6HlrjJ6AtsY6A==", 1728631175);
        aby = nL.h("F68R42Qt2b8FxjB58oJGYw==", 126914384);
        abz = nL.h("Sw3vWeotnMhi", 1849558242);
        abA = nL.h("100Uc1kuAnxyQ/fi", -245577676);
        abB = nL.h("PUFREWVfwtFF5Ec=", -981214687);
        abC = nL.h("MFhthC36KJ5TWtLXYQ==", 413134120);
        abD = nL.h("bLnlQaUpF7ztUIU=", 1593691281);
        abE = nL.h("cSvNOuX0NGk10pG8", 1796067176);
        abF = nL.h("NcQno4e1V91ClQid", 63628737);
        abG = nL.h("YAGvPpY=", -190446760);
        abH = nL.h("NbF0FApkWs+PzsHRzf0nc8+ZdH3RwAP/KkRZaJ2aPvUeJM8aS+BtysV8yG4JaWrRCKEopgE5NNkL9lBCBpdD7Q==", -814379510);
        QK = new int[]{10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};
        QL = new int[]{28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};
        QM = new int[]{10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};
        HashMap<Integer, Equipment$EquipmentSlot> hashMap = new HashMap<Integer, Equipment$EquipmentSlot>();
        hashMap.put(20, Equipment$EquipmentSlot.HELMET);
        hashMap.put(21, Equipment$EquipmentSlot.CHESTPLATE);
        hashMap.put(22, Equipment$EquipmentSlot.LEGGINGS);
        hashMap.put(23, Equipment$EquipmentSlot.BOOTS);
        hashMap.put(30, Equipment$EquipmentSlot.HAND);
        hashMap.put(32, Equipment$EquipmentSlot.OFF_HAND);
        hashMap.put(40, Equipment$EquipmentSlot.BODY);
        hashMap.put(41, Equipment$EquipmentSlot.SADDLE);
        QN = Collections.unmodifiableMap(hashMap);
    }
}

