/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.ConversationContext
 *  org.bukkit.conversations.NumericPrompt
 *  org.bukkit.conversations.Prompt
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kH;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.kO;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.NumericPrompt;
import org.bukkit.conversations.Prompt;

public class kI
extends NumericPrompt
implements kO {
    private static final /* synthetic */ String bxY;
    private static final /* synthetic */ String bxZ;
    private static final /* synthetic */ String bya;

    protected Prompt acceptValidatedInput(ConversationContext conversationContext, Number number) {
        float f2 = (float)Math.max(number.doubleValue(), 0.0);
        conversationContext.setSessionData((Object)bxY, (Object)new kH(f2));
        return (Prompt)conversationContext.getSessionData((Object)bxZ);
    }

    @Override
    public kN a(ConversationContext conversationContext, String string) {
        try {
            float f2 = (float)Math.max(Double.parseDouble(string), 0.0);
            return new kH(f2);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    public String getPromptText(ConversationContext conversationContext) {
        Messaging.b((CommandSender)conversationContext.getForWhom(), bya, new Object[0]);
        return "";
    }

    static {
        bxY = nL.h("ZNTn3r3dZOfIOnzatrPu", 1208328089);
        bxZ = nL.h("AGTrIqETeWRg", 1748120328);
        bya = nL.h("HoUTchOotLgg4MuN+9E0HDC1xgGY4OH+Hw2Le+oMdDsHpylSXywJPt/cEbf/Fn40", 1624703024);
    }
}

