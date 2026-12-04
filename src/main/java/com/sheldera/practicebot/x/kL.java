/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.ConversationContext
 *  org.bukkit.conversations.Prompt
 *  org.bukkit.conversations.StringPrompt
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.kO;
import com.sheldera.practicebot.x.kP;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;

public class kL
extends StringPrompt {
    private static final /* synthetic */ String byl;
    private static final /* synthetic */ String bym;
    private static final /* synthetic */ String byn;
    private static final /* synthetic */ String byo;
    private static final /* synthetic */ String byp;
    private static final /* synthetic */ String byq;
    private static final /* synthetic */ String byr;
    private static final /* synthetic */ String bys;

    public Prompt acceptInput(ConversationContext conversationContext, String string) {
        kN kN2;
        if ((string = string.toLowerCase().trim()).equalsIgnoreCase(byl)) {
            conversationContext.setSessionData((Object)bym, (Object)false);
            return (Prompt)conversationContext.getSessionData((Object)byn);
        }
        Object[] objectArray = string.split(byo);
        string = objectArray[0];
        objectArray[0] = null;
        Prompt prompt = kP.bH(string);
        String string2 = Joiner.on((char)' ').skipNulls().join(objectArray);
        conversationContext.setSessionData((Object)bym, (Object)false);
        if (prompt == null) {
            Messaging.a((CommandSender)conversationContext.getForWhom(), byp, string);
            return this;
        }
        if (string2.length() > 0 && (kN2 = ((kO)prompt).a(conversationContext, string2)) != null) {
            conversationContext.setSessionData((Object)byq, (Object)kN2);
            conversationContext.setSessionData((Object)bym, (Object)false);
            return (Prompt)conversationContext.getSessionData((Object)byn);
        }
        return prompt;
    }

    public String getPromptText(ConversationContext conversationContext) {
        if (conversationContext.getSessionData((Object)bym) == Boolean.TRUE) {
            return "";
        }
        conversationContext.setSessionData((Object)bym, (Object)true);
        conversationContext.setSessionData((Object)byr, conversationContext.getSessionData((Object)byn));
        Messaging.b((CommandSender)conversationContext.getForWhom(), bys, kP.sx());
        return "";
    }

    static {
        byl = nL.h("bDZ6xw==", 91737087);
        bym = nL.h("wCRM5A==", 1597982855);
        byn = nL.h("OO7sKMZUwbo=", 1818669274);
        byo = nL.h("NA==", 1375308941);
        byp = nL.h("QoVJuRhU/hPVcRsDcXwDL8AZ3EwkiZ8wtDZkKB+Ln1eq43z6JUPMTflkTLZQESWMyOdq3Dbcrg==", 1578172286);
        byq = nL.h("crBGXmU6tXel07e3P/8P", -861058784);
        byr = nL.h("rmlEae5euFhA", -963745536);
        bys = nL.h("2RsXlcICE4rsLrmR5WYnwSIbzVrSPEDTeXWBAxhOYzkP0QC8RxS7AYwG9o9yig==", -915288170);
    }
}

