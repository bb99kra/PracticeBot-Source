/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.practicebot.x.jc;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class je {
    @Persist(value="$key")
    int index;
    @Persist(nF=Integer.class, nG=true)
    final Map<Integer, jc> items = new HashMap<Integer, jc>();
    @Persist
    String title;

    private je() {
    }

    public je(int n2) {
        this.index = n2;
    }

    public jc aF(int n2) {
        return this.items.get(n2);
    }

    public Collection<jc> qW() {
        return this.items.values();
    }

    public String getTitle() {
        return this.title == null ? "" : this.title;
    }

    public ItemStack b(Player player, int n2) {
        return this.items.containsKey(n2) ? this.items.get(n2).ad(player) : new ItemStack(Material.FEATHER, 1);
    }

    public ItemStack c(Player player, int n2) {
        return this.items.containsKey(n2) ? this.items.get(n2).ad(player) : new ItemStack(Material.FEATHER, 1);
    }

    public void aG(int n2) {
        this.items.remove(n2);
    }

    public void a(int n2, jc jc2) {
        this.items.put(n2, jc2);
    }
}

