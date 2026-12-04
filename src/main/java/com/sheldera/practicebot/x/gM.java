/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ArrayListMultimap
 *  com.google.common.collect.ListMultimap
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;
import com.sheldera.practicebot.x.gN;
import com.sheldera.practicebot.x.hd;
import java.util.List;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;

public class gM {
    private final ListMultimap<UUID, gN> beV = ArrayListMultimap.create();
    private final hd beW;

    public gM(hd hd2) {
        this.beW = hd2;
    }

    public void a(CommandSender commandSender, gN gN2) {
        this.beV.put((Object)(commandSender instanceof Entity ? ((Entity)commandSender).getUniqueId() : null), (Object)gN2);
    }

    public boolean m(CommandSender commandSender) {
        UUID uUID = commandSender instanceof Entity ? ((Entity)commandSender).getUniqueId() : null;
        List list = this.beV.get((Object)uUID);
        if (list.size() == 0) {
            return false;
        }
        gN gN2 = (gN)list.remove(list.size() - 1);
        gN2.a(commandSender, this.beW);
        return true;
    }
}

