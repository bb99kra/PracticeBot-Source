/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.joml.Vector3d
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.lc;
import java.util.Collection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.joml.Vector3d;

public interface iI {
    default public iI qr() {
        try {
            return (iI)this.getClass().getConstructor(new Class[0]).newInstance(new Object[0]);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void mV();

    public Collection<Entity> qt();

    public String c(NPC var1, Player var2);

    default public NPC qu() {
        return null;
    }

    default public boolean d(NPC nPC, Player player) {
        return lc.isSneaking(nPC.jw());
    }

    default public void e(NPC nPC, Player player) {
    }

    public void b(NPC var1, Vector3d var2);

    public void k(NPC var1, String var2);
}

