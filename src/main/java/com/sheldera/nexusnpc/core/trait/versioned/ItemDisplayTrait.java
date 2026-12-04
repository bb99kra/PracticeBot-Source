/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.ItemDisplay
 *  org.bukkit.entity.ItemDisplay$ItemDisplayTransform
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;

@TraitName(value="itemdisplaytrait")
public class ItemDisplayTrait
extends Trait
implements Cloneable {
    @Persist
    private ItemDisplay.ItemDisplayTransform transform;
    private static final /* synthetic */ String $e$0;

    public ItemDisplayTrait() {
        super($e$0);
    }

    public ItemDisplay.ItemDisplayTransform getTransform() {
        return this.transform;
    }

    @Override
    public void onSpawn() {
        if (!(this.npc.getCosmeticEntity() instanceof ItemDisplay)) {
            return;
        }
        ItemDisplay itemDisplay = (ItemDisplay)this.npc.getCosmeticEntity();
        if (this.transform != null) {
            itemDisplay.setItemDisplayTransform(this.transform);
        }
    }

    public void setTransform(ItemDisplay.ItemDisplayTransform itemDisplayTransform) {
        this.transform = itemDisplayTransform;
    }

    @Command(km={"npc"}, kv="itemdisplay --transform [transform]", kn="", ks={"itemdisplay"}, kr=1, kq=1, fO="nexusnpc.npc.itemdisplay")
    @Requirements(kQ=true, kP=true, kM={EntityType.ITEM_DISPLAY})
    public static void itemdisplay(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"transform"}) ItemDisplay.ItemDisplayTransform itemDisplayTransform) {
        ItemDisplayTrait itemDisplayTrait = nPC.l(ItemDisplayTrait.class);
        String string = "";
        if (itemDisplayTransform != null) {
            itemDisplayTrait.setTransform(itemDisplayTransform);
        }
        if (nPC.nv()) {
            itemDisplayTrait.onSpawn();
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string.trim());
        }
    }

    static {
        $e$0 = nL.h("9XOWfSiA7Ca+kZr/xDt5zg==", 1366829969);
    }
}

