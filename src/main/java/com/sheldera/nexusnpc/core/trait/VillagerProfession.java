/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Villager
 *  org.bukkit.entity.Villager$Profession
 *  org.bukkit.entity.ZombieVillager
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.exception.NPCLoadException;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.OldEnumCompat$VillagerProfessionEnum;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Villager;
import org.bukkit.entity.ZombieVillager;

@TraitName(value="profession")
public class VillagerProfession
extends Trait {
    private Villager.Profession profession = Villager.Profession.FARMER;
    private static boolean SUPPORT_ZOMBIE_VILLAGER;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;

    public VillagerProfession() {
        super($e$0);
    }

    public Villager.Profession getProfession() {
        return this.profession;
    }

    @Override
    public void load(DataKey dataKey) {
        try {
            OldEnumCompat$VillagerProfessionEnum oldEnumCompat$VillagerProfessionEnum = OldEnumCompat$VillagerProfessionEnum.P(dataKey.getString(""));
            this.profession = (Villager.Profession)oldEnumCompat$VillagerProfessionEnum.oy();
            if ($e$1.equals(oldEnumCompat$VillagerProfessionEnum.name())) {
                this.profession = Villager.Profession.FARMER;
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new NPCLoadException($e$2);
        }
    }

    @Override
    public void onSpawn() {
        if (!this.npc.nv()) {
            return;
        }
        if (this.npc.jw() instanceof Villager) {
            ((Villager)this.npc.jw()).setProfession(this.profession);
            return;
        }
        if (SUPPORT_ZOMBIE_VILLAGER && this.npc.jw() instanceof ZombieVillager) {
            ((ZombieVillager)this.npc.jw()).setVillagerProfession(this.profession);
        }
    }

    @Override
    public void save(DataKey dataKey) {
        dataKey.setString("", new OldEnumCompat$VillagerProfessionEnum(this.profession).name());
    }

    public void setProfession(Villager.Profession profession) {
        if ($e$1.equals(new OldEnumCompat$VillagerProfessionEnum(profession).name())) {
            profession = Villager.Profession.FARMER;
        }
        this.profession = profession;
        this.onSpawn();
    }

    public String toString() {
        return $e$3 + this.profession + $e$4;
    }

    static {
        $e$0 = nL.h("DCcX2A94bCROZg==", -232264145);
        $e$1 = nL.h("TUSIozbZ", -904272208);
        $e$2 = nL.h("xMMx9T884rP8tON4fCGnA9k6yg==", 1203158345);
        $e$3 = nL.h("JXYQ3lf+vXya71U=", 1919664449);
        $e$4 = nL.h("hw==", 1341211077);
        $e$5 = nL.h("3z93A3/WUY0WkAnbIaMO89w/DHyPZ3flIP0VwDyBTZg=", -939702806);
        $e$6 = nL.h("XWlUv+7brFPrnlkdH7v0rSyetTNl", -1880365694);
        SUPPORT_ZOMBIE_VILLAGER = false;
        try {
            Class.forName($e$5).getMethod($e$6, Villager.Profession.class);
            SUPPORT_ZOMBIE_VILLAGER = true;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

