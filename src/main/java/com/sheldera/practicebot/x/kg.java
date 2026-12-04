/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.Conversation
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.player.AsyncPlayerChatEvent
 *  org.bukkit.event.player.PlayerInteractEntityEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kM;
import com.sheldera.practicebot.x.ke;
import com.sheldera.practicebot.x.kf;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.kw;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.Iterator;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Conversation;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;

class kg
extends kw {
    private Conversation buX;
    private final ke<kv> buY = new ke();
    private kv buZ;
    private boolean bva = true;
    final /* synthetic */ Player bvb;
    final /* synthetic */ CommandSender bvc;
    final /* synthetic */ kf bvd;
    private static final /* synthetic */ String bve;
    private static final /* synthetic */ String bvf;
    private static final /* synthetic */ String bvg;
    private static final /* synthetic */ String bvh;
    private static final /* synthetic */ String bvi;
    private static final /* synthetic */ String bvj;
    private static final /* synthetic */ String bvk;
    private static final /* synthetic */ String bvl;
    private static final /* synthetic */ String bvm;
    private static final /* synthetic */ String bvn;
    private static final /* synthetic */ String bvo;
    private static final /* synthetic */ String bvp;
    private static final /* synthetic */ String bvq;
    private static final /* synthetic */ String bvr;

    kg(kf kf2, Player player, CommandSender commandSender) {
        this.bvb = player;
        this.bvc = commandSender;
        this.bvd = kf2;
    }

    @Override
    public void pw() {
        Messaging.b((CommandSender)this.bvb, bve, new Object[0]);
        if (this.bva) {
            this.rP();
        }
    }

    private void c(kv kv2) {
        NPC nPC = this.d(kv2);
        if (nPC != null) {
            nPC.mU().b(NPC$Metadata.GLOWING, (Object)true);
        }
    }

    private NPC d(kv kv2) {
        Entity entity = this.buY.a(kv2, kv2.getLocation().clone().add(0.0, 1.0, 0.0));
        if (entity == null) {
            return null;
        }
        NPC nPC = NexusCoreAPI.il().e(entity);
        nPC.mU().f(bvf, kv2.hashCode());
        return nPC;
    }

    private void rP() {
        for (kv kv2 : this.bvd.buN) {
            this.d(kv2);
        }
        for (kv kv2 : this.bvd.buL) {
            this.c(kv2);
        }
    }

    @Override
    public void px() {
        Messaging.b((CommandSender)this.bvb, bvg, new Object[0]);
        this.buY.rM();
        if (this.buX != null) {
            this.buX.abandon();
            this.buX = null;
        }
        this.buZ = null;
    }

    @Override
    public kv rQ() {
        return this.buZ;
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerChat(AsyncPlayerChatEvent asyncPlayerChatEvent) {
        if (!asyncPlayerChatEvent.getPlayer().equals((Object)this.bvc)) {
            return;
        }
        if (asyncPlayerChatEvent.getMessage().equalsIgnoreCase(bvh)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().b((Entity)this.bvb, () -> {
                this.buX = kM.a(this.bvb, this);
                this.buX.addConversationAbandonedListener(conversationAbandonedEvent -> {
                    this.bvd.q(false);
                    this.buX = null;
                });
                this.bvd.q(true);
            });
        } else if (asyncPlayerChatEvent.getMessage().equalsIgnoreCase(bvi)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().i(this::rR);
        } else if (asyncPlayerChatEvent.getMessage().equalsIgnoreCase(bvj)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().i(() -> {
                this.bvd.buL.clear();
                this.bvd.buN.clear();
                if (this.bva) {
                    this.buY.rM();
                }
            });
        } else if (asyncPlayerChatEvent.getMessage().startsWith(bvk)) {
            asyncPlayerChatEvent.setCancelled(true);
            double d2 = Double.parseDouble(asyncPlayerChatEvent.getMessage().replace(bvk, "").trim());
            if (d2 <= 0.0) {
                return;
            }
            NexusCoreAPI.in().i(() -> {
                this.bvd.buM = (float)d2;
                Messaging.b(this.bvc, bvr, d2);
            });
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerInteract(PlayerInteractEvent playerInteractEvent) {
        if (!playerInteractEvent.getPlayer().equals((Object)this.bvb) || playerInteractEvent.getAction() == Action.PHYSICAL || playerInteractEvent.getAction() == Action.RIGHT_CLICK_AIR || playerInteractEvent.getAction() == Action.RIGHT_CLICK_BLOCK || playerInteractEvent.getClickedBlock() == null || lp.c(playerInteractEvent)) {
            return;
        }
        if (playerInteractEvent.getPlayer().getWorld() != this.bvd.npc.jw().getWorld()) {
            return;
        }
        playerInteractEvent.setCancelled(true);
        for (kv kv2 : this.bvd.rO()) {
            if (!kv2.getLocation().getBlock().equals((Object)playerInteractEvent.getClickedBlock())) continue;
            Messaging.b((CommandSender)this.bvb, bvl, new Object[0]);
            return;
        }
        kv kv3 = new kv(playerInteractEvent.getClickedBlock().getLocation());
        if (this.bvb.isSneaking()) {
            this.bvd.buL.add(kv3);
            Messaging.b((CommandSender)this.bvb, bvm, new Object[0]);
        } else {
            this.bvd.buN.add(kv3);
            Messaging.b((CommandSender)this.bvb, bvn, new Object[0]);
        }
        if (this.bva) {
            if (this.bvb.isSneaking()) {
                this.c(kv3);
            } else {
                this.d(kv3);
            }
        }
        this.buZ = kv3;
        this.bvd.rN();
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerInteractEntity(PlayerInteractEntityEvent playerInteractEntityEvent) {
        NPC nPC = NexusCoreAPI.il().e(playerInteractEntityEvent.getRightClicked());
        if (nPC == null || lp.a(playerInteractEntityEvent)) {
            return;
        }
        Integer n2 = (Integer)nPC.mU().l1(bvf);
        if (n2 == null) {
            return;
        }
        Iterator<kv> iterator = this.bvd.rO().iterator();
        while (iterator.hasNext()) {
            kv kv2 = iterator.next();
            if (kv2.hashCode() != n2.intValue()) continue;
            if (this.buZ != kv2) {
                this.buZ = kv2;
                Messaging.b((CommandSender)this.bvb, bvo, this.buZ.getLocation());
                return;
            }
            this.buY.an(kv2);
            iterator.remove();
            break;
        }
    }

    private void rR() {
        boolean bl2 = this.bva = !this.bva;
        if (this.bva) {
            this.rP();
            Messaging.b((CommandSender)this.bvb, bvp, new Object[0]);
        } else {
            this.buY.rM();
            Messaging.b((CommandSender)this.bvb, bvq, new Object[0]);
        }
    }

    static {
        bve = nL.h("gRHXPIScK++3AbTfHtD/hbChAtF9sycO+wP9ohsfgCIDOv3nOQfx", 1471427137);
        bvf = nL.h("flEGm1yigte0glj0syLQ+w==", 1828412005);
        bvg = nL.h("vmYKmaKwnvn5tyCGIISfxtbPViCivEveHfL3f+ER+QQH86Vx3Q==", 1133321031);
        bvh = nL.h("RnsQ+a3ne9o=", -1831441431);
        bvi = nL.h("ELPde6z0GLeQYdk=", 1474719089);
        bvj = nL.h("tw1gtDs=", -1125111414);
        bvk = nL.h("M0gU18kvYBrI", -837884288);
        bvl = nL.h("L5DSWWqNSGa5CGDrmQfzcZtyyrW5yTtDw22oNw/wqlb+N7LJENCLTT6I7jO6FC4=", -701121297);
        bvm = nL.h("BjpCgW2zqbDGLxx2AxyxYE36TmwCnCHTigzDeDriDLB5WSOFzJqWaXsdiH9pirbwDw==", -405185902);
        bvn = nL.h("KhMPhrXdi/dRWPSiou3hj+ReA2udzKa9uraJKxLkQTyemwGrdMHIGnrv8GUn", -309650553);
        bvo = nL.h("54ceH0H27/mWIF2jsEpWRq/y10GsSCDOl5gJaTYDmEbA50lMCjF8UW4MSHLa7FUAeMd+", -959176867);
        bvp = nL.h("EuWPq6jqaG5cyIYWGXhxXLWBtHb/KmB7pkE4guhyEVNx7D1RIuX0Oquszpvs3OVZ/w==", 837310310);
        bvq = nL.h("jNVtQ2jM/VOMoW/RrpzAc4KusVhBnK8EEYQDx5je4paB/FtFq4aY1zos5yb5BwwhJnFQxzE=", -1535311397);
        bvr = nL.h("MYYPffzhZsh0Xf8FAhVUQxiDi+ZSnv439ciRnGRx45JRymWtbUfFgNOVp4H1TA==", -428323014);
    }
}

