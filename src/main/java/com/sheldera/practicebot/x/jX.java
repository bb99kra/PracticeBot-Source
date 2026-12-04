/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.Conversation
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.text.Text;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Conversation;
import org.bukkit.entity.Player;

public class jX
extends gR {
    final /* synthetic */ Player btU;
    final /* synthetic */ Conversation btV;
    private static final /* synthetic */ String btW;
    private static final /* synthetic */ String btX;

    public jX(Text text, Player player, Conversation conversation) {
        this.btU = player;
        this.btV = conversation;
    }

    @Override
    public void pw() {
        Messaging.b((CommandSender)this.btU, btW, new Object[0]);
        this.btV.begin();
    }

    @Override
    public void px() {
        Messaging.b((CommandSender)this.btU, btX, new Object[0]);
        this.btV.abandon();
    }

    static {
        btW = nL.h("B0FXLzy+AW3zYDhhRZs8DMZVIG2TTFkYXQBW", -18746897);
        btX = nL.h("6enaI3joS4frUEReOgFfXkaDgzV9RRK0+Q==", 1735451570);
    }
}

