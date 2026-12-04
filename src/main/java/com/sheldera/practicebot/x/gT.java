/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event$Result
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryDragEvent
 *  org.bukkit.event.player.PlayerInteractEntityEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.InventoryMenu;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.gS;
import com.sheldera.practicebot.x.gU;
import com.sheldera.practicebot.x.gV;
import com.sheldera.practicebot.x.gX;
import com.sheldera.practicebot.x.gY;
import com.sheldera.practicebot.x.gZ;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class gT
extends gR {
    private InventoryMenu aCH;
    private final NPC bfm;
    private final Player bfn;
    private static final Map<EntityType, Class<? extends InventoryMenuPage>> bfo;
    private static final Map<EntityType, gU> bfp;
    private static final /* synthetic */ String bfq;
    private static final /* synthetic */ String bfr;
    private static final /* synthetic */ String bfs;
    private static final /* synthetic */ String bft;
    private static final /* synthetic */ String bfu;
    private static final /* synthetic */ String bfv;
    private static final /* synthetic */ String bfw;
    private static final /* synthetic */ String bfx;
    private static final /* synthetic */ String bfy;
    private static final /* synthetic */ String bfz;
    private static final /* synthetic */ String bfA;

    public gT(Player player, NPC nPC) {
        this.bfn = player;
        this.bfm = nPC;
    }

    @Override
    public void pw() {
        if (bfo.containsKey(this.bfm.jw().getType()) || !bfp.containsKey(this.bfm.jw().getType())) {
            HashMap<String, Object> hashMap = new HashMap<String, Object>();
            hashMap.put(bfq, this.bfm);
            this.aCH = InventoryMenu.b(bfo.getOrDefault(this.bfm.jw().getType(), gV.class), hashMap);
            this.aCH.c((HumanEntity)this.bfn);
            return;
        }
        Messaging.b((CommandSender)this.bfn, bfr, new Object[0]);
    }

    @Override
    public void px() {
        if (this.aCH != null) {
            this.aCH.close();
            this.aCH = null;
            return;
        }
        Messaging.b((CommandSender)this.bfn, bfs, new Object[0]);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent inventoryClickEvent) {
        if (this.aCH != null && inventoryClickEvent.getWhoClicked().equals((Object)this.bfn)) {
            this.aCH.onInventoryClick(inventoryClickEvent);
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryDragEvent inventoryDragEvent) {
        if (this.aCH != null && inventoryDragEvent.getWhoClicked().equals((Object)this.bfn)) {
            this.aCH.onInventoryDrag(inventoryDragEvent);
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent inventoryCloseEvent) {
        if (this.aCH != null && inventoryCloseEvent.getPlayer().equals((Object)this.bfn)) {
            this.aCH.onInventoryClose(inventoryCloseEvent);
            gR.s((Player)inventoryCloseEvent.getPlayer());
        }
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent playerInteractEvent) {
        if (playerInteractEvent.getAction() == Action.RIGHT_CLICK_AIR && playerInteractEvent.getPlayer().equals((Object)this.bfn)) {
            playerInteractEvent.setUseItemInHand(Event.Result.DENY);
        }
    }

    @EventHandler
    public void onPlayerInteractEntity(PlayerInteractEntityEvent playerInteractEntityEvent) {
        if (!this.bfm.nv() || this.aCH != null || !playerInteractEntityEvent.getPlayer().equals((Object)this.bfn) || lp.a(playerInteractEntityEvent) || !this.bfm.equals(NexusCoreAPI.il().e(playerInteractEntityEvent.getRightClicked()))) {
            return;
        }
        gU gU2 = bfp.get(this.bfm.jw().getType());
        gU2.k(playerInteractEntityEvent.getPlayer(), this.bfm);
        playerInteractEntityEvent.setCancelled(true);
    }

    static {
        bfq = nL.h("d970", -382813105);
        bfr = nL.h("9Eyx7zNSikpNmYOqfsARPYr/Z9RaKhnwfnexrwUot7s=", 1839795766);
        bfs = nL.h("ha3wGKCWO8OsER+8anqdWLyUVFz4RmL7ZClBuT6t", 1832855689);
        bft = nL.h("yl3PGBNkdA==", 274860004);
        bfu = nL.h("aEvwAcLPcTE4mAKS", 784075154);
        bfv = nL.h("v7PO/sU=", -1011715055);
        bfw = nL.h("B3kC3aw6Kf+u0wli", 1549927551);
        bfx = nL.h("Ju/FEixO", -883560990);
        bfy = nL.h("O6gQ5A==", -100975801);
        bfz = nL.h("MZfsRJprKW6d6nDUg1I=", -1863932146);
        bfA = nL.h("/k9hLO0=", -1491392656);
        bfo = Maps.newEnumMap(EntityType.class);
        bfp = Maps.newEnumMap(EntityType.class);
        bfo.put(EntityType.PIG, gY.class);
        try {
            bfo.put(EntityType.valueOf((String)bft), gY.class);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        bfo.put(EntityType.ENDERMAN, gS.class);
        bfp.put(EntityType.SHEEP, new gZ());
        bfp.put(EntityType.HORSE, new gX());
        for (EntityType entityType : lp.g(bfu, bfv, bfw, bfx, bfy, bfz, bfA)) {
            bfp.put(entityType, new gX());
        }
    }
}

