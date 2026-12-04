/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Ageable
 *  org.bukkit.entity.Tadpole
 *  org.bukkit.entity.Zombie
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Tadpole;
import org.bukkit.entity.Zombie;

@TraitName(value="age")
public class Age
extends Trait {
    @Persist
    private int age = 0;
    private Ageable ageable;
    @Persist
    private boolean locked = true;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;

    public Age() {
        super($e$0);
    }

    public void describe(CommandSender commandSender) {
        Messaging.b(commandSender, $e$1, this.npc.jx(), this.age, this.locked);
    }

    public int getAge() {
        return this.age;
    }

    private boolean isAgeable() {
        return this.ageable != null;
    }

    @Override
    public void onSpawn() {
        if (this.npc.jw() instanceof Ageable) {
            Ageable ageable = (Ageable)this.npc.jw();
            ageable.setAge(this.age);
            ageable.setAgeLock(this.locked);
            this.ageable = ageable;
        } else {
            if (this.npc.jw() instanceof Zombie) {
                ((Zombie)this.npc.jw()).setBaby(this.age < 0);
            } else if (this.npc.nv() && this.npc.jw().getType().name().equals($e$2)) {
                ((Tadpole)this.npc.jw()).setAge(this.age);
            }
            this.ageable = null;
        }
    }

    @Override
    public void run() {
        if (!this.locked && this.isAgeable()) {
            this.age = this.ageable.getAge();
        }
    }

    public void setAge(int n2) {
        this.age = n2;
        this.onSpawn();
    }

    public void setLocked(boolean bl2) {
        this.locked = bl2;
        if (this.isAgeable()) {
            this.ageable.setAgeLock(bl2);
        }
    }

    public boolean toggle() {
        boolean bl2 = this.locked = !this.locked;
        if (this.isAgeable()) {
            this.ageable.setAgeLock(this.locked);
        }
        return this.locked;
    }

    public String toString() {
        return $e$3 + this.age + $e$4 + this.locked + $e$5;
    }

    static {
        $e$0 = nL.h("ZqkR", -1189907484);
        $e$1 = nL.h("76T+ZaNVqB6kX0D/ZeSKYRmjLxrtonyggUl+vJ+KsA==", -1842913933);
        $e$2 = nL.h("435ublSUDA==", 436381933);
        $e$3 = nL.h("BlECuIoslyY=", -1684292065);
        $e$4 = nL.h("7WoOj9U4Ylg=", 1652445027);
        $e$5 = nL.h("PQ==", 1773102853);
    }
}

