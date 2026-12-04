/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.NamespacedKey
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Mannequin
 *  org.bukkit.inventory.MainHand
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.practicebot.x.ib;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Mannequin;
import org.bukkit.inventory.MainHand;

@TraitName(value="mannequintrait")
public class MannequinTrait
extends Trait {
    @Persist
    private String description;
    @Persist
    private boolean hideDescription = true;
    @Persist
    private boolean immovable;
    @Persist
    private MainHand mainHand;
    private static final /* synthetic */ String $e$0;

    public MannequinTrait() {
        super($e$0);
    }

    @Override
    public void run() {
        if (this.npc.getCosmeticEntity() instanceof Mannequin) {
            Mannequin mannequin = (Mannequin)this.npc.getCosmeticEntity();
            if (this.mainHand != null) {
                mannequin.setMainHand(this.mainHand);
            }
            if (!this.hideDescription && this.npc.a(NPC$NPCUpdate.PACKET)) {
                lc.setMannequinDescription((Entity)mannequin, this.description == null ? null : Messaging.G(this.description));
            }
            mannequin.setImmovable(this.immovable);
            mannequin.setHideDescription(this.hideDescription);
        }
    }

    public void setDescription(String string) {
        this.description = string;
    }

    public void setHideDescription(boolean bl2) {
        this.hideDescription = bl2;
    }

    public void setImmovable(boolean bl2) {
        this.immovable = bl2;
    }

    public void setMainHand(MainHand mainHand) {
        this.mainHand = mainHand;
    }

    @Command(km={"npc"}, kv="mannequin --hide_description [true|false] --immovable [true|false] --description [description] --main_hand [LEFT|RIGHT] --skin_patch_type [type] --skin_patch_body [location] --skin_patch_cape [location] --skin_patch_elytra [location]", kn="", ks={"mannequin"}, kr=1, kq=1, fO="nexusnpc.npc.mannequin")
    @Requirements(kQ=true, kP=true, kM={EntityType.MANNEQUIN})
    public static void mannequin(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"description"}) String string, @Flag(kL={"immovable"}) Boolean bl2, @Flag(kL={"hide_description"}) Boolean bl3, @Flag(kL={"main_hand"}) MainHand mainHand, @Flag(kL={"show_part"}) Object object, @Flag(kL={"hide_part"}) Object object2, @Flag(kL={"skin_patch_type"}) ib ib2, @Flag(kL={"skin_patch_body"}) NamespacedKey namespacedKey, @Flag(kL={"skin_patch_cape"}) NamespacedKey namespacedKey2, @Flag(kL={"skin_patch_elytra"}) NamespacedKey namespacedKey3) {
        MannequinTrait mannequinTrait = nPC.l(MannequinTrait.class);
        String string2 = "";
        if (string != null) {
            mannequinTrait.setDescription(string);
        }
        if (bl3 != null) {
            mannequinTrait.setHideDescription(bl3);
        }
        if (bl2 != null) {
            mannequinTrait.setImmovable(bl2);
        }
        if (mainHand != null) {
            mannequinTrait.setMainHand(mainHand);
        }
        if (namespacedKey != null || namespacedKey2 != null || ib2 != null || namespacedKey3 != null) {
            nPC.l(SkinTrait.class).setSkinPatch(ib2, namespacedKey, namespacedKey2, namespacedKey3);
        }
        if (!string2.isEmpty()) {
            Messaging.a(commandSender, string2);
        }
    }

    static {
        $e$0 = nL.h("6H0JTVCT+16qeZuqQ+c=", 891998925);
    }
}

