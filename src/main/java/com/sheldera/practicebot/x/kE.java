/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.ConversationContext
 *  org.bukkit.conversations.Prompt
 *  org.bukkit.conversations.StringPrompt
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kD;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.kO;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;

public class kE
extends StringPrompt
implements kO {
    private final List<String> bxL = new ArrayList<String>();
    private static final /* synthetic */ String bxM;
    private static final /* synthetic */ String bxN;
    private static final /* synthetic */ String bxO;
    private static final /* synthetic */ String bxP;
    private static final /* synthetic */ String bxQ;
    private static final /* synthetic */ String bxR;
    private static final /* synthetic */ String bxS;

    public Prompt acceptInput(ConversationContext conversationContext, String string) {
        if (string.equalsIgnoreCase(bxM)) {
            return (Prompt)conversationContext.getSessionData((Object)bxN);
        }
        if (string.equalsIgnoreCase(bxO)) {
            conversationContext.setSessionData((Object)bxP, (Object)new kD(this.bxL));
            return (Prompt)conversationContext.getSessionData((Object)bxQ);
        }
        this.bxL.add(string);
        Messaging.b((CommandSender)conversationContext.getForWhom(), bxR, string);
        return this;
    }

    @Override
    public kN a(ConversationContext conversationContext, String string) {
        return new kD(Lists.newArrayList((Object[])new String[]{string}));
    }

    public String getPromptText(ConversationContext conversationContext) {
        Messaging.b((CommandSender)conversationContext.getForWhom(), bxS, new Object[0]);
        return "";
    }

    static {
        bxM = nL.h("ct/q3w==", -830735083);
        bxN = nL.h("qFGl1iH53SM=", 1871948735);
        bxO = nL.h("rm6ohkkJ", 1619127733);
        bxP = nL.h("R06kVmM+yIrQCXs9bqqC", -1253455271);
        bxQ = nL.h("JWqxjfdJhaMh", -1270239824);
        bxR = nL.h("RarMXjBc4zeA2Ujbm5f28B7T35plfOJ0fZ5eTMYEz3+ZpjvSz5gicQLFLiWeqLIJuQ==", 637229218);
        bxS = nL.h("UxM0MhFJGLEQlO7tdxekFRV+Sj0DWKndJzZGJO07cC5T6sTdziC5ukPQRFj1Bhdtrqs=", -2130497667);
    }
}

