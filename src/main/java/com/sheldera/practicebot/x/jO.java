/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.persistence.PersisterRegistry;
import com.sheldera.practicebot.x.jP;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public abstract class jO
implements Cloneable {
    private static final List<jP> btB = new ArrayList<jP>();
    private static final PersisterRegistry<jO> btC = PersistenceLoader.r(jO.class);

    public jO rv() {
        try {
            return (jO)super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new Error(cloneNotSupportedException);
        }
    }

    public abstract String qF();

    public abstract int a(Entity var1, kZ var2);

    public abstract jQ a(jj var1, Entity var2, kZ var3, int var4);

    public jQ i(Player player, int n2) {
        return this.a(new jj(), (Entity)player, new kZ(new Inventory[]{player.getInventory()}), n2);
    }

    public abstract jQ b(jj var1, Entity var2, kZ var3, int var4);

    public jQ j(Player player, int n2) {
        return this.b(new jj(), (Entity)player, new kZ(new Inventory[]{player.getInventory()}), n2);
    }

    public static Iterable<jP> rw() {
        return btB;
    }

    public static void a(Class<? extends jO> clazz, String string, jP jP2) {
        btC.a(string, clazz);
        btB.add(jP2);
    }

    public /* synthetic */ Object clone() {
        return this.rv();
    }
}

