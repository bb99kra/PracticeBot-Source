/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.core.trait.CommandTrait;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.ik;
import com.sheldera.practicebot.x.im;
import com.sheldera.practicebot.x.io;
import com.sheldera.practicebot.x.is;
import com.sheldera.practicebot.x.nL;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.bukkit.entity.Player;

public class ir {
    @Persist(nH=Long.class)
    public Map<String, Long> lastUsed = new HashMap<String, Long>();
    @Persist
    im lastUsedHand;
    @Persist
    public int lastUsedId = -1;
    @Persist
    public Map<String, Integer> nUsed = new HashMap<String, Integer>();
    private static final /* synthetic */ String bnQ;
    private static final /* synthetic */ String bnR;
    private static final /* synthetic */ String bnS;

    public boolean a(CommandTrait commandTrait, Player player, im im2, io io2) {
        long l2;
        for (String string : io2.bny) {
            if (player.hasPermission(string)) continue;
            commandTrait.sendErrorMessage(player, ik.NO_PERMISSION, null, new Object[0]);
            return false;
        }
        long l3 = gw.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds();
        long l4 = System.currentTimeMillis() / 1000L;
        String string = io2.qq();
        if (!player.hasPermission(bnQ) && this.lastUsed.containsKey(string)) {
            l2 = this.lastUsed.get(string) + (io2.bns != 0 ? (long)io2.bns : l3);
            if (l4 < l2) {
                long l5 = l2 - l4;
                commandTrait.sendErrorMessage(player, ik.ON_COOLDOWN, new is(l5, TimeUnit.SECONDS), l5);
                return false;
            }
            this.lastUsed.remove(string);
        }
        if (!player.hasPermission(bnR) && io2.bnt > 0 && commandTrait.globalCooldowns.containsKey(string)) {
            l2 = commandTrait.globalCooldowns.get(string) + (long)io2.bnt;
            if (l4 < l2) {
                long l6 = l2 - l4;
                commandTrait.sendErrorMessage(player, ik.ON_GLOBAL_COOLDOWN, new is(l6, TimeUnit.SECONDS), l6);
                return false;
            }
            commandTrait.globalCooldowns.remove(string);
        }
        int n2 = this.nUsed.getOrDefault(string, 0);
        if (!player.hasPermission(bnS) && io2.aPp > 0 && io2.aPp <= n2) {
            commandTrait.sendErrorMessage(player, ik.MAXIMUM_TIMES_USED, null, io2.aPp);
            return false;
        }
        if (io2.bns > 0 || l3 > 0L) {
            this.lastUsed.put(string, l4);
        }
        if (io2.bnt > 0) {
            commandTrait.globalCooldowns.put(string, l4);
        }
        if (io2.aPp > 0) {
            this.nUsed.put(string, n2 + 1);
        }
        if (io2.bnu > 0) {
            commandTrait.globalUses.put(string, commandTrait.globalUses.getOrDefault(string, 0) + 1);
        }
        this.lastUsedId = io2.aEs;
        this.lastUsedHand = im2;
        return true;
    }

    public void a(Map<String, Long> map, Collection<io> collection) {
        String string;
        long l2 = System.currentTimeMillis() / 1000L;
        HashSet hashSet = Sets.newHashSet();
        for (io object2 : collection) {
            string = object2.qq();
            hashSet.add(string);
            Number number = this.lastUsed.get(string);
            if (number != null && number.longValue() + (long)(object2.bns != 0 ? object2.bns : gw.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds()) < l2) {
                this.lastUsed.remove(string);
            }
            if (map == null || (number = (Number)map.get(string)) == null || number.longValue() + (long)object2.bnt >= l2) continue;
            map.remove(string);
        }
        HashSet hashSet2 = Sets.newHashSet(this.lastUsed.keySet());
        hashSet2.removeAll(hashSet);
        Iterator iterator = hashSet2.iterator();
        while (iterator.hasNext()) {
            string = (String)iterator.next();
            this.lastUsed.remove(string);
            this.nUsed.remove(string);
        }
    }

    public static boolean b(io io2) {
        return io2.bnt > 0 || io2.bns > 0 || io2.aPp > 0 || io2.bnu > 0 || io2.bny != null && io2.bny.size() > 0 || gw.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds() > 0;
    }

    static {
        bnQ = nL.h("qV/qgr/5jYXBdSW+EOHcMa0smtZTmA1uYiS7Iw7jRxY6mxrv8rW07y+N", -1451943586);
        bnR = nL.h("JhtV64PYIx/kkfHRjGPznXQsNoDJEfTQN+iewGjunr6V9DBQNe3dZBf3z0gl8a/e", -1628087276);
        bnS = nL.h("wWojdNwLCLcqM/wk0bscXaXWeuBCv24bkf+F9Bzc954noktNwTMe", 1315360861);
    }
}

