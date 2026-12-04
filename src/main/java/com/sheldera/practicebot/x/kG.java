/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.ConversationContext
 *  org.bukkit.conversations.Prompt
 *  org.bukkit.conversations.StringPrompt
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.kF;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.kO;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;

public class kG
extends StringPrompt
implements kO {
    private static final /* synthetic */ String bxU;
    private static final /* synthetic */ String bxV;
    private static final /* synthetic */ String bxW;

    public Prompt acceptInput(ConversationContext conversationContext, String string) {
        int n2 = Math.max(0, SpigotUtil.d1(string));
        conversationContext.setSessionData((Object)bxU, (Object)new kF(n2));
        return (Prompt)conversationContext.getSessionData((Object)bxV);
    }

    @Override
    public kN a(ConversationContext conversationContext, String string) {
        return new kF(Math.max(0, SpigotUtil.d1(string)));
    }

    public String getPromptText(ConversationContext conversationContext) {
        Messaging.b((CommandSender)conversationContext.getForWhom(), bxW, new Object[0]);
        return "";
    }

    static {
        bxU = nL.h("HWNTdA/NT6AAAOodV+Ge", -2048732645);
        bxV = nL.h("ffbTPZcRxHCl", 1945875258);
        bxW = nL.h("DtSWvCzzjV5rznHVZ60do9tAeVV5RRpZhFAFbZRxS+DMqu3nZbKnNc9qIwS+S35t", 611734794);
    }
}

