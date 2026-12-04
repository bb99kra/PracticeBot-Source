/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Boat
 *  org.bukkit.entity.Boat$Type
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.ka;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Boat;

@TraitName(value="boattrait")
public class BoatTrait
extends Trait {
    @Persist
    private Boat.Type type;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public BoatTrait() {
        super($e$0);
    }

    @Command(km={"npc"}, kv="boat --type [type]", kn="", ks={"boat"}, kr=1, kq=1, fO="nexusnpc.npc.boat")
    public void boat(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"type"}, kj=ka.class) String string) {
        if (string == null) {
            throw new CommandUsageException();
        }
        Boat.Type type = Boat.Type.valueOf((String)string);
        nPC.l(BoatTrait.class).setType(type);
        Messaging.b(commandSender, $e$1, type);
    }

    public Boat.Type getType() {
        return this.type;
    }

    @Override
    public void onSpawn() {
        int[] nArray = SpigotUtil.oE();
        if (nArray[1] >= 21) {
            return;
        }
        if (this.npc.getCosmeticEntity() instanceof Boat && this.type != null) {
            ((Boat)this.npc.getCosmeticEntity()).setBoatType(this.type);
        }
    }

    public void setType(Boat.Type type) {
        this.type = type;
        this.onSpawn();
    }

    static {
        $e$0 = nL.h("UIQbwzhYTd7l", -394142864);
        $e$1 = nL.h("TuinLEtqgXXWkeCF4zD6xz/CdURqkd5NWL+9K6fT4pgSuwc=", -822271720);
    }
}

