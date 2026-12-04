/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.joml.Vector3d
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ClickRedirectTrait;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.lc;
import java.util.Collection;
import java.util.Collections;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.joml.Vector3d;

public abstract class iN
implements iI {
    protected NPC boT;
    private NPCRegistry aEw;
    private int boU;
    protected String text;
    private int viewRange = -1;

    protected abstract NPC a(NPC var1, String var2, Vector3d var3);

    protected void bv(NPC nPC) {
    }

    @Override
    public void mV() {
        NPC nPC = this.boT;
        this.boT = null;
        iN.d(nPC, () -> this.bv(nPC));
    }

    protected static void d(NPC nPC, Runnable runnable) {
        if (nPC == null) {
            return;
        }
        Runnable runnable2 = () -> {
            runnable.run();
            nPC.mV();
        };
        Entity entity = nPC.jw();
        if (SpigotUtil.oF() && entity != null && !NexusCoreAPI.in().i(entity)) {
            NexusCoreAPI.in().b(entity, runnable2);
        } else {
            runnable2.run();
        }
    }

    @Override
    public Collection<Entity> qt() {
        return this.boT != null && this.boT.jw() != null ? ImmutableList.of((Object)this.boT.jw()) : Collections.emptyList();
    }

    @Override
    public String c(NPC nPC, Player player) {
        return this.text == null ? null : Placeholders.a(this.text, (CommandSender)player, nPC);
    }

    @Override
    public NPC qu() {
        return this.boT != null ? this.boT : this.a(null, "", new Vector3d(0.0, 0.0, 0.0));
    }

    protected NPCRegistry qy() {
        return this.aEw == null ? (this.aEw = NexusCoreAPI.ip()) : this.aEw;
    }

    @Override
    public void b(NPC nPC, Vector3d vector3d) {
        if (this.qt().isEmpty() && this.boU-- <= 0) {
            this.mV();
            this.c(nPC, vector3d);
            this.boU = 5;
        }
        if (this.boT == null || !this.boT.nv()) {
            return;
        }
        this.a(nPC, vector3d);
    }

    protected abstract void a(NPC var1, Vector3d var2);

    public void d(NPCRegistry nPCRegistry) {
        this.aEw = nPCRegistry;
    }

    public void setViewRange(int n2) {
        this.viewRange = n2;
    }

    protected void c(NPC nPC, Vector3d vector3d) {
        this.boT = this.a(nPC, Placeholders.a(this.text, null, nPC), vector3d);
        if (!this.boT.o(ClickRedirectTrait.class)) {
            this.boT.a(new ClickRedirectTrait(nPC));
        }
        this.boT.mU().b(NPC$Metadata.HOLOGRAM_RENDERER, this);
        if (gw.PACKET_HOLOGRAMS.asBoolean()) {
            this.boT.k(PacketNPC.class);
        }
        if (this.viewRange != -1) {
            this.boT.mU().b(NPC$Metadata.TRACKING_RANGE, (Object)this.viewRange);
        } else if (nPC.mU().b(NPC$Metadata.TRACKING_RANGE)) {
            this.boT.mU().b(NPC$Metadata.TRACKING_RANGE, nPC.mU().a(NPC$Metadata.TRACKING_RANGE));
        }
        this.boT.i(nPC.jw().getLocation().add(vector3d.x, vector3d.y + lc.p(nPC.jw()), vector3d.z));
    }

    @Override
    public void k(NPC nPC, String string) {
        if (this.text != null && this.text.equals(string)) {
            return;
        }
        this.text = string;
        if (this.boT == null) {
            return;
        }
        String string2 = Placeholders.a(this.text, null, nPC);
        if (this.boT.nv()) {
            this.boT.jw().setCustomName(null);
        }
        this.boT.s0(string2);
        if (!Placeholders.T(this.text)) {
            this.boT.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, (Object)(Messaging.K(this.text).length() > 0 ? 1 : 0));
        }
    }
}

