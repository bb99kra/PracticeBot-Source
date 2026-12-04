/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Slime
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Slime;

@TraitName(value="slimesize")
public class SlimeSize
extends Trait {
    @Persist
    private int size = 3;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public SlimeSize() {
        super($e$0);
    }

    public void describe(CommandSender commandSender) {
        Messaging.b(commandSender, $e$1, this.npc.jx(), this.size);
    }

    public int getSize() {
        return this.size;
    }

    @Override
    public void onSpawn() {
        if (this.npc.getCosmeticEntity() instanceof Slime) {
            ((Slime)this.npc.getCosmeticEntity()).setSize(this.size);
        }
    }

    public void setSize(int n2) {
        this.size = n2;
    }

    static {
        $e$0 = nL.h("5mzWxFdW3gWr", 1107619114);
        $e$1 = nL.h("F7gRr3w3y+KHr9lReSN2CqTnhCvgoZ6bM1bWMPrRTQxlYc8=", -1569372567);
    }
}

