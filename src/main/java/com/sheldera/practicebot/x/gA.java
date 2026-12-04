/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.text.Text;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import com.sheldera.practicebot.x.gQ;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.gT;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Requirements(kQ=true, kP=true)
public class gA {
    private static final /* synthetic */ String aUy;

    @Command(km={"npc"}, kv="copier", kn="", ks={"copier"}, kr=1, kq=1, fO="nexusnpc.npc.edit.copier")
    public void a(CommandContext commandContext, Player player, NPC nPC) {
        gR.b(player, new gQ(player, nPC));
    }

    @Command(km={"npc"}, kv="equip", kn="", ks={"equip"}, kr=1, kq=1, fO="nexusnpc.npc.edit.equip")
    public void b(CommandContext commandContext, Player player, NPC nPC) {
        if (!nPC.nv()) {
            throw new CommandException(aUy);
        }
        gR.b(player, new gT(player, nPC));
    }

    @Command(km={"npc"}, kv="path", kn="", ks={"path"}, kr=1, ko="*", fO="nexusnpc.npc.edit.path")
    @Requirements(kQ=true, kP=true)
    public void c(CommandContext commandContext, Player player, NPC nPC) {
        gR gR2 = nPC.l(Waypoints.class).getEditor((CommandSender)player, commandContext);
        if (gR2 == null) {
            return;
        }
        if (player.isConversing() && commandContext.ky() > 1) {
            player.acceptConversationInput(commandContext.E(1));
            return;
        }
        gR.b(player, gR2);
    }

    @Command(km={"npc"}, kv="text", kn="", ks={"text"}, kr=1, fO="nexusnpc.npc.edit.text")
    public void d(CommandContext commandContext, Player player, NPC nPC) {
        if (player.isConversing() && gR.r(player) && commandContext.ky() > 1) {
            player.acceptConversationInput(commandContext.E(1));
            return;
        }
        gR.b(player, nPC.l(Text.class).getEditor(player));
    }

    static {
        aUy = nL.h("tcJwMDdE5f7V+/PfZz9aO451vQ==", 1587593396);
    }
}

