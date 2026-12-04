/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Spellcaster
 *  org.bukkit.entity.Spellcaster$Spell
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Spellcaster;

@TraitName(value="spellcastertrait")
public class SpellcasterTrait
extends Trait {
    @Persist
    private Spellcaster.Spell spell;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public SpellcasterTrait() {
        super($e$0);
    }

    public Spellcaster.Spell getSpell() {
        return this.spell;
    }

    @Override
    public void run() {
        if (!this.npc.nv() || !(this.npc.getCosmeticEntity() instanceof Spellcaster)) {
            return;
        }
        if (this.spell != null) {
            ((Spellcaster)this.npc.getCosmeticEntity()).setSpell(this.spell);
        }
    }

    public void setSpell(Spellcaster.Spell spell) {
        this.spell = spell;
    }

    @Command(km={"npc"}, kv="spellcaster (--spell spell)", kn="", ks={"spellcaster"}, kr=1, kq=1, ko="d", fO="nexusnpc.npc.spellcaster")
    @Requirements(kQ=true, kP=true, kM={EntityType.EVOKER, EntityType.ILLUSIONER})
    public static void Spellcaster(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"spell"}) Spellcaster.Spell spell) {
        SpellcasterTrait spellcasterTrait = nPC.l(SpellcasterTrait.class);
        String string = "";
        if (spell != null) {
            spellcasterTrait.setSpell(spell);
            string = string + Messaging.c($e$1, spell);
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    static {
        $e$0 = nL.h("yhvIeGq1i7v4gruvaW/G+A==", 1358556252);
        $e$1 = nL.h("Vm34Rj4YqFm13MJZgaJYw7sZoHoZOdMxOonKo86T8kki1yU6zpUP2MQChA==", -1728077389);
    }
}

