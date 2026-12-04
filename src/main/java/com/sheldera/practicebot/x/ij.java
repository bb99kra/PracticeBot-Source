/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.permissions.PermissionAttachment
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.core.trait.CommandTrait;
import com.sheldera.practicebot.x.ik;
import com.sheldera.practicebot.x.il;
import com.sheldera.practicebot.x.im;
import com.sheldera.practicebot.x.io;
import com.sheldera.practicebot.x.ir;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.lp;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachment;

public class ij
implements Runnable {
    boolean bnm;
    final /* synthetic */ im bnn;
    final /* synthetic */ Player bno;
    final /* synthetic */ CommandTrait bnp;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ij(CommandTrait commandTrait, im im2, Player player) {
        this.bnn = im2;
        this.bno = player;
        this.bnp = commandTrait;
    }

    @Override
    public void run() {
        ArrayList arrayList = Lists.newArrayList((Iterable)Iterables.filter(this.bnp.commands.values(), io2 -> io2.bnv == this.bnn || io2.bnv == im.BOTH));
        if (this.bnp.executionMode == il.RANDOM) {
            if (arrayList.size() > 0) {
                this.a(this.bno, this.bnn, (io)arrayList.get(lp.sW().nextInt(arrayList.size())));
            }
            return;
        }
        int n2 = -1;
        if (this.bnp.executionMode == il.SEQUENTIAL || this.bnp.executionMode == il.CYCLE) {
            arrayList.sort(Comparator.comparing(io2 -> io2.aEs));
            int n3 = n2 = arrayList.size() > 0 ? ((io)arrayList.get((int)(arrayList.size() - 1))).aEs : -1;
        }
        if (this.bnp.executionMode == il.LINEAR) {
            this.bnp.executionErrors.put(this.bno.getUniqueId().toString(), EnumSet.noneOf(ik.class));
        }
        for (io io3 : arrayList) {
            ir ir2 = null;
            if (this.bnp.executionMode == il.CYCLE && io3.aEs <= this.bnp.lastUsedId) {
                if (this.bnp.lastUsedId != n2) continue;
                this.bnp.lastUsedId = -1;
            }
            if (this.bnp.executionMode == il.SEQUENTIAL && (ir2 = this.bnp.playerTracking.get(this.bno.getUniqueId())) != null) {
                if (ir2.lastUsedHand != this.bnn) {
                    ir2.lastUsedHand = this.bnn;
                    ir2.lastUsedId = -1;
                }
                if (io3.aEs <= ir2.lastUsedId) {
                    if (ir2.lastUsedId != n2) continue;
                    ir2.lastUsedId = -1;
                }
            }
            this.a(this.bno, this.bnn, io3);
            if (this.bnp.executionMode != il.SEQUENTIAL && this.bnp.executionMode != il.CYCLE && !this.bnm) continue;
            break;
        }
    }

    private void a(Player player, im im2, io io2) {
        Runnable runnable = () -> {
            PermissionAttachment permissionAttachment;
            ir ir2 = this.bnp.playerTracking.get(player.getUniqueId());
            if (ir2 == null && (this.bnp.executionMode == il.SEQUENTIAL || ir.b(io2))) {
                ir2 = new ir();
                this.bnp.playerTracking.put(player.getUniqueId(), ir2);
            }
            jQ jQ2 = null;
            if (!this.bnm && !(jQ2 = this.bnp.chargeCommandCosts(player, im2, io2)).rx()) {
                this.bnm = true;
                return;
            }
            if (ir2 != null && !ir2.a(this.bnp, player, im2, io2)) {
                return;
            }
            if (!this.bnm) {
                jQ2.run();
            }
            if (this.bnp.temporaryPermissions.size() > 0 && (permissionAttachment = player.addAttachment(NexusCoreAPI.im())) != null) {
                for (String string : this.bnp.temporaryPermissions) {
                    permissionAttachment.setPermission(string, true);
                }
                io2.b(CommandTrait.access$000(this.bnp), player);
                if (this.bnp.temporaryPermissionsDuration <= 0) {
                    permissionAttachment.remove();
                } else {
                    NexusCoreAPI.in().a((Entity)player, () -> ((PermissionAttachment)permissionAttachment).remove(), (long)this.bnp.temporaryPermissionsDuration);
                }
                return;
            }
            io2.b(CommandTrait.access$100(this.bnp), player);
        };
        if (io2.delay <= 0) {
            runnable.run();
        } else {
            NexusCoreAPI.in().a((Entity)player, runnable, (long)io2.delay);
        }
    }
}

