/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.monster.Slime
 *  org.bukkit.Bukkit
 *  org.bukkit.craftbukkit.CraftServer
 *  org.bukkit.craftbukkit.entity.CraftSlime
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.mC;
import com.sheldera.practicebot.x.mm;
import net.minecraft.world.entity.monster.Slime;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.craftbukkit.entity.CraftSlime;

public class mn
extends CraftSlime
implements mC {
    public mn(mm mm2) {
        super((CraftServer)Bukkit.getServer(), (Slime)mm2);
    }
}

