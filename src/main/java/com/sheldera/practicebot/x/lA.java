/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.monster.EntitySlime
 *  org.bukkit.Bukkit
 *  org.bukkit.craftbukkit.v1_21_R7.CraftServer
 *  org.bukkit.craftbukkit.v1_21_R7.entity.CraftSlime
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.lP;
import com.sheldera.practicebot.x.lz;
import net.minecraft.world.entity.monster.EntitySlime;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_21_R7.CraftServer;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftSlime;

public class lA
extends CraftSlime
implements lP {
    public lA(lz lz2) {
        super((CraftServer)Bukkit.getServer(), (EntitySlime)lz2);
    }
}

