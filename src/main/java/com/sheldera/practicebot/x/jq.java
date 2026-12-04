/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.jr;
import com.sheldera.practicebot.x.js;
import com.sheldera.practicebot.x.jt;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public interface jq {
    public void aY(String var1);

    public jr rh();

    public ChatColor getColor();

    public Object ri();

    public String jx();

    public js rj();

    public int getSize();

    public boolean aZ(String var1);

    public void bA(String var1);

    default public void refresh() {
    }

    public void a(Player var1, jt var2);

    public void a(jr var1);

    public void setColor(ChatColor var1);

    public void a(js var1);
}

