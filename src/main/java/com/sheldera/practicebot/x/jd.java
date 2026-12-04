/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.gui.ClickHandler;
import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPattern;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuPattern;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jP;
import com.sheldera.practicebot.x.jc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

@Menu(mm="NPC Shop Item Editor", mn=InventoryType.CHEST, mk={6, 9})
public class jd
extends InventoryMenuPage {
    @MenuPattern(mr={0, 6}, ms={@MenuSlot(mz=120, my=Material.AIR)}, value="xxx\nxxx\nxxx")
    private InventoryMenuPattern bqs;
    private jc bqt;
    private final Consumer<jc> bqu;
    @MenuPattern(mr={0, 0}, ms={@MenuSlot(mz=120, my=Material.AIR)}, value="xxx\nxxx\nxxx")
    private InventoryMenuPattern bqv;
    private MenuContext aBH;
    private final jc bqw;
    private static final /* synthetic */ String bqx;
    private static final /* synthetic */ String bqy;
    private static final /* synthetic */ String bqz;
    private static final /* synthetic */ String bqA;
    private static final /* synthetic */ String bqB;
    private static final /* synthetic */ String bqC;
    private static final /* synthetic */ String bqD;
    private static final /* synthetic */ String bqE;
    private static final /* synthetic */ String bqF;
    private static final /* synthetic */ String bqG;
    private static final /* synthetic */ String bqH;
    private static final /* synthetic */ String bqI;
    private static final /* synthetic */ String bqJ;
    private static final /* synthetic */ String bqK;
    private static final /* synthetic */ String bqL;
    private static final /* synthetic */ String bqM;
    private static final /* synthetic */ String bqN;
    private static final /* synthetic */ String bqO;
    private static final /* synthetic */ String bqP;
    private static final /* synthetic */ String bqQ;
    private static final /* synthetic */ String bqR;
    private static final /* synthetic */ String bqS;
    private static final /* synthetic */ String bqT;
    private static final /* synthetic */ String bqU;
    private static final /* synthetic */ String bqV;
    private static final /* synthetic */ String bqW;
    private static final /* synthetic */ String bqX;
    private static final /* synthetic */ String bqY;
    private static final /* synthetic */ String bqZ;
    private static final /* synthetic */ String bra;
    private static final /* synthetic */ String brb;
    private static final /* synthetic */ String brc;
    private static final /* synthetic */ String brd;
    private static final /* synthetic */ String bre;

    public jd(jc jc2, Consumer<jc> consumer) {
        this.bqt = jc2;
        this.bqw = this.bqt.qO();
        this.bqu = consumer;
    }

    private ItemStack a(ItemStack itemStack, Function<String, String> function) {
        ItemMeta itemMeta;
        itemMeta.setDisplayName(function.apply((itemMeta = itemStack.getItemMeta()).hasDisplayName() ? itemMeta.getDisplayName() : ""));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    @Override
    public void a(MenuContext menuContext) {
        this.aBH = menuContext;
        if (this.bqw.display != null) {
            menuContext.K(40).c(this.bqw.ad(null));
        }
        menuContext.K(43).a(new ItemStack(Material.APPLE), bqx, this.bqw.purchases.size() + bqy);
        menuContext.K(43).b(nexusInventoryClickEvent -> {
            this.bqw.qT();
            menuContext.K(43).setDescription(this.bqw.purchases.size() + bqy);
        });
        menuContext.K(33).a(new ItemStack(Material.EGG), bqz, bqA + this.bqw.timesPurchasable + (this.bqw.timesPurchasable == 0 ? bqB : ""));
        menuContext.K(33).b(nexusInventoryClickEvent -> menuContext.mq().a(InputMenus.a(() -> String.valueOf(this.bqw.timesPurchasable), string -> {
            this.bqw.timesPurchasable = Integer.parseInt(string);
            menuContext.K(38).setDescription(bqA + this.bqw.timesPurchasable + (this.bqw.timesPurchasable == 0 ? bqB : ""));
        })));
        menuContext.K(42).a(new ItemStack(Material.EGG), bqC, bqA + this.bqw.globalTimesPurchasable + (this.bqw.globalTimesPurchasable == 0 ? bqB : ""));
        menuContext.K(42).b(nexusInventoryClickEvent -> menuContext.mq().a(InputMenus.a(() -> String.valueOf(this.bqw.globalTimesPurchasable), string -> {
            this.bqw.globalTimesPurchasable = Integer.parseInt(string);
            menuContext.K(38).setDescription(bqA + this.bqw.globalTimesPurchasable + (this.bqw.globalTimesPurchasable == 0 ? bqB : ""));
        })));
        menuContext.K(38).a(new ItemStack(lp.c(bqD, bqE)), bqF, this.bqw.alreadyPurchasedMessage == null ? bqG : this.bqw.alreadyPurchasedMessage);
        menuContext.K(38).b(nexusInventoryClickEvent -> InputMenus.a(menuContext.mq(), nexusInventoryClickEvent, bre + this.bqw.alreadyPurchasedMessage, string -> {
            this.bqw.alreadyPurchasedMessage = string;
            menuContext.K(38).setDescription(this.bqw.alreadyPurchasedMessage);
        }));
        menuContext.K(30).a(new ItemStack(lp.c(bqH, bqI, bqD, bqE)), bqJ, this.bqw.resultMessage == null ? bqG : this.bqw.resultMessage);
        menuContext.K(30).b(nexusInventoryClickEvent -> InputMenus.a(menuContext.mq(), nexusInventoryClickEvent, brd + this.bqw.resultMessage, string -> {
            this.bqw.resultMessage = string;
            menuContext.K(30).setDescription(this.bqw.resultMessage);
        }));
        menuContext.K(29).a(new ItemStack(lp.c(bqK, bqD, bqE)), bqL, this.bqw.costMessage == null ? bqG : this.bqw.costMessage);
        menuContext.K(29).b(nexusInventoryClickEvent -> InputMenus.a(menuContext.mq(), nexusInventoryClickEvent, brc + this.bqw.costMessage, string -> {
            this.bqw.costMessage = string;
            menuContext.K(33).setDescription(this.bqw.costMessage);
        }));
        menuContext.K(32).a(new ItemStack(lp.c(bqM, bqD, bqE)), bqN, bqO + (this.bqw.clickToConfirmMessage == null ? bqG : this.bqw.clickToConfirmMessage));
        menuContext.K(32).b(nexusInventoryClickEvent -> InputMenus.a(menuContext.mq(), nexusInventoryClickEvent, brb + this.bqw.clickToConfirmMessage, string -> {
            this.bqw.clickToConfirmMessage = string;
            menuContext.K(32).setDescription(this.bqw.clickToConfirmMessage);
        }));
        menuContext.K(31).a(new ItemStack(Material.REDSTONE), bqP, bqQ + this.bqw.maxRepeatsOnShiftClick);
        menuContext.K(31).b(InputMenus.a(bl2 -> {
            this.bqw.maxRepeatsOnShiftClick = bl2;
        }, this.bqw.maxRepeatsOnShiftClick));
        menuContext.K(29).a(new ItemStack(Material.BEACON), bqR, bqQ + this.bqw.isVisibleExpression);
        menuContext.K(29).b(nexusInventoryClickEvent -> InputMenus.a(menuContext.mq(), nexusInventoryClickEvent, bra + this.bqw.isVisibleExpression, string -> {
            this.bqw.isVisibleExpression = string;
            menuContext.K(29).setDescription(this.bqw.isVisibleExpression);
        }));
        menuContext.K(38).a(new ItemStack(Material.ANVIL), bqS, bqQ + this.bqw.isClickableExpression);
        menuContext.K(38).b(nexusInventoryClickEvent -> InputMenus.a(menuContext.mq(), nexusInventoryClickEvent, bqZ + this.bqw.isClickableExpression, string -> {
            this.bqw.isClickableExpression = string;
            menuContext.K(38).setDescription(this.bqw.isClickableExpression);
        }));
        int n2 = 0;
        for (jP jP2 : jO.rw()) {
            if (jP2.a(null) == null) continue;
            jO jO2 = this.bqw.cost.stream().filter(jP2::b).findFirst().orElse(null);
            this.bqv.mf().get(n2).c(this.a(jP2.a(jO2), (String string) -> string + bqY));
            this.bqv.mf().get(n2).b(nexusInventoryClickEvent -> {
                if (!nexusInventoryClickEvent.getWhoClicked().hasPermission(bqV) && !jP2.f(nexusInventoryClickEvent.getWhoClicked())) {
                    nexusInventoryClickEvent.setCancelled(true);
                    Messaging.b((CommandSender)nexusInventoryClickEvent.getWhoClicked(), bqW, new Object[0]);
                    return;
                }
                menuContext.mq().a(jP2.a(jO2, (jO jO2) -> this.bqw.a(jP2::b, (jO)jO2)));
            });
            jO jO3 = this.bqw.result.stream().filter(jP2::b).findFirst().orElse(null);
            this.bqs.mf().get(n2).c(this.a(jP2.a(jO3), (String string) -> string + bqX));
            this.bqs.mf().get(n2).b(nexusInventoryClickEvent -> {
                if (!nexusInventoryClickEvent.getWhoClicked().hasPermission(bqV) && !jP2.f(nexusInventoryClickEvent.getWhoClicked())) {
                    nexusInventoryClickEvent.setCancelled(true);
                    Messaging.b((CommandSender)nexusInventoryClickEvent.getWhoClicked(), bqW, new Object[0]);
                    return;
                }
                menuContext.mq().a(jP2.a(jO3, (jO jO2) -> this.bqw.b(jP2::b, (jO)jO2)));
            });
            ++n2;
        }
    }

    @MenuSlot(lX={5, 3}, my=Material.REDSTONE_BLOCK, mv=1, mm="<7>Cancel")
    public void e(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.aBH.mq().mb();
    }

    @Override
    public void a(HumanEntity humanEntity) {
        if (this.bqt != null && this.bqt.display == null) {
            this.bqt = null;
        }
        this.bqu.accept(this.bqt);
    }

    @MenuSlot(lX={4, 5}, my=Material.BOOK, mv=1, mm="<f>Set description")
    public void f(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        nexusInventoryClickEvent.setCancelled(true);
        if (this.bqw.display == null) {
            return;
        }
        InputMenus.a(this.aBH.mq(), nexusInventoryClickEvent, bqT + (this.bqw.display.getItemMeta().hasLore() ? Joiner.on((String)bqU).skipNulls().join((Iterable)this.bqw.display.getItemMeta().getLore()) : bqG), string -> {
            ItemMeta itemMeta = this.bqw.display.getItemMeta();
            if (string.isEmpty()) {
                itemMeta.setLore(new ArrayList());
            } else {
                itemMeta.setLore(Messaging.I(string));
            }
            this.bqw.display.setItemMeta(itemMeta);
        });
    }

    @MenuSlot(lX={4, 3}, my=Material.NAME_TAG, mv=1, mm="<f>Set name")
    public void g(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        nexusInventoryClickEvent.setCancelled(true);
        if (this.bqw.display == null) {
            return;
        }
        this.aBH.mq().a(InputMenus.a(() -> ((ItemMeta)this.bqw.display.getItemMeta()).getDisplayName(), string -> {
            ItemMeta itemMeta = this.bqw.display.getItemMeta();
            itemMeta.setDisplayName(ChatColor.RESET + Messaging.H(string));
            this.bqw.display.setItemMeta(itemMeta);
        }));
    }

    @ClickHandler(lX={4, 4})
    public void h(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        nexusInventoryClickEvent.setCancelled(true);
        if (nexusInventoryClickEvent.getCursor() != null) {
            nexusInventoryClickEvent.setCurrentItem(nexusInventoryClickEvent.getCursor());
            this.bqw.j(nexusInventoryClickEvent.getCursor());
        } else {
            nexusInventoryClickEvent.setCurrentItem(null);
            this.bqw.j(null);
        }
    }

    @MenuSlot(lX={5, 4}, my=Material.TNT, mv=1, mm="<c>Remove")
    public void i(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.bqt = null;
        this.aBH.mq().mb();
    }

    @MenuSlot(lX={5, 5}, my=Material.EMERALD_BLOCK, mv=1, mm="<a>Save")
    public void j(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.bqt = this.bqw;
        this.aBH.mq().mb();
    }

    static {
        bqx = nL.h("HfAdsMWP0W2E+Tvdk05QbFbMHp2XWg==", 1246989974);
        bqy = nL.h("ERBTZyevmMYXDA==", -840868260);
        bqz = nL.h("3sWTiuD9deJipY6BNlJtzD9XRQA+8SOmFDkxA4ufBcVnyX50", 500895207);
        bqA = nL.h("AiSp6i7e4WvRj5C3mxHGgViPrA==", -160942476);
        bqB = nL.h("bhQPMDjDW661Ldw=", -1025884139);
        bqC = nL.h("C9Ti2LCtEKCOnk/KQJxerlAOmCDOGa/MdjEb16P1VaY=", 1843547069);
        bqD = nL.h("isXcuakvrow=", 1960024665);
        bqE = nL.h("khylsw==", 763602587);
        bqF = nL.h("UePDNC2qKtLgiEdXKh/GVVdL7SOqnW0+PZ92lETWpcTA30gV6hc2Qa3h", 1380524295);
        bqG = nL.h("m2SUUdY=", 1581563400);
        bqH = nL.h("QZheW/1vwxX1lw==", 1598027166);
        bqI = nL.h("44SnrNAfKg==", 276655416);
        bqJ = nL.h("BcluXVNzCjq+aXFrFGvvt10/257jearPpdSFhGGnGYmANZ/0GGyuo0c=", -2132659375);
        bqK = nL.h("JUzqwXItV0g=", 754135013);
        bqL = nL.h("kx/suFVn7dFwZ4I+dliRaa38aAn+I7+46LbfbqLSUED26llisp0Bgk/KKQ==", -137159055);
        bqM = nL.h("s/i4Xfv60g==", -1552876318);
        bqN = nL.h("5drAomo8ar/jjO4k3gpQjHvFN4OlxkxXLDd13v8=", -1270945783);
        bqO = nL.h("sjB8ytGERiz18CHQzJc6Qcu60FNiqGE3hbDgXmEGngvGpYXoEbjDdy65RHKun32fj9rqpkTQK72MMMsaS5pHUnYcch4FuLaPWs1isLcje3B2nu5ZQGwonymtMHzqFVaDIDCZzw==", -781011385);
        bqP = nL.h("SEVeI1hOJbYJBEx4vcORtLFTqJH6zLofTXC4fS8W+M1abv+Wl5+AQ5gwB2cvVw==", 1636187770);
        bqQ = nL.h("2Uun3Kw6LqQnzPs=", -2049414316);
        bqR = nL.h("yhS7XmWMOkQtYZKamZTqIYnHyzdy9KF5ATY=", -1242959462);
        bqS = nL.h("3/OpRG6tjIuyJkTt1xoMZF26Utljh+AFTQ==", 1313242475);
        bqT = nL.h("2L1u5SYafy5LQeomT1UAU7Wv93OyNGCuSzsQ732kU5sfnVTBqDD+DVJbxyHq2E0=", -1846591513);
        bqU = nL.h("F5UN9Q==", 1016425231);
        bqV = nL.h("yZKplor2pQi82rk9iHE=", 149061220);
        bqW = nL.h("3SxqLF270iIU5P3MXBm2CMQr8BOpA8HBcoSKN+R1/cQUwIujzW+H+FBMdYKyUBnoyA==", 322243923);
        bqX = nL.h("pfXyzngEkg==", 1998965461);
        bqY = nL.h("Pr9Rbfo=", 1605884498);
        bqZ = nL.h("ajmYd+xjlULlhQmimLy79naA8sj1fPDdW450gCCofGtIinvK2aDla3A5EpP36RO5", 821746051);
        bra = nL.h("U57eTkZCuVei9HYazwaCvL9605gizvUknFdtKajAsiPmyDobwWyviJmTMwmHG6JA0w==", -1155312790);
        brb = nL.h("vrfYh4bzOK9M/U9+iP2aZngc0arJXOxbsPUXcHYHPtI9JXPB3KIP/KXnWta+R3frFBRtZBiSVLY=", -210346407);
        brc = nL.h("nHAlIxmSuaRPQHRYYgS2CDG3EUp2eYISenLeXhAeDNVxMhZj431mmlSI5PJ0YxnouCVVV/cT4qclZA==", -2031696982);
        brd = nL.h("917+o5u+cqaoVcNstLiaCHAqsSDeSqFJvrDjKAg4Tm9/nERirNazddqKx41a9e6UohJzWgjMxyg=", -1823075705);
        bre = nL.h("/HaTcruopt6Q8V9nR/BN4rbAOSiyVz81oWrJJ8eKEp94V/0Y/zLIP+Y9wjGLJO+bOxTOwnFRzoxg", -1508025241);
    }
}

