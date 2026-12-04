/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.BaseEncoding
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.google.common.io.BaseEncoding;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.im;
import com.sheldera.practicebot.x.lp;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class io {
    public String bnr;
    public int bns;
    public double cost = -1.0;
    public int delay;
    public int experienceCost = -1;
    public int bnt;
    public int bnu;
    public im bnv;
    public int aEs;
    public List<ItemStack> bnw;
    String key;
    public int aPp;
    boolean bnx;
    public boolean op;
    List<String> bny;
    public boolean bnz;

    public io(int n2, String string, im im2, boolean bl2, boolean bl3, int n3, List<String> list, int n4, int n5, int n6, int n7, double d2, int n8, List<ItemStack> list2, boolean bl4) {
        this.aEs = n2;
        this.bnr = string;
        this.bnv = im2;
        this.bnz = bl2;
        this.op = bl3;
        this.bns = n3;
        this.bny = list;
        this.bnu = n5;
        this.aPp = n4;
        this.delay = n6;
        this.bnt = n7;
        this.cost = d2;
        this.experienceCost = n8;
        this.bnw = list2;
        this.bnx = bl4;
    }

    public String qq() {
        if (this.key != null) {
            return this.key;
        }
        this.key = BaseEncoding.base64().encode(this.bnr.getBytes());
        return this.key;
    }

    public void b(NPC nPC, Player player) {
        if (this.bnx && nPC.jw() instanceof Player) {
            player = (Player)nPC.jw();
        }
        lp.a(nPC, player, this.bnr, this.op, this.bnz);
    }
}

