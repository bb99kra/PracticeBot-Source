/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Ints
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.Conversable
 *  org.bukkit.conversations.Conversation
 *  org.bukkit.conversations.ConversationContext
 *  org.bukkit.conversations.ConversationFactory
 *  org.bukkit.conversations.Prompt
 *  org.bukkit.conversations.StringPrompt
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.primitives.Ints;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kL;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.kw;
import com.sheldera.practicebot.x.nL;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Conversable;
import org.bukkit.conversations.Conversation;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.ConversationFactory;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;
import org.bukkit.entity.Player;

public class kM
extends StringPrompt {
    private final kw byt;
    private static final /* synthetic */ String byu;
    private static final /* synthetic */ String byv;
    private static final /* synthetic */ String byw;
    private static final /* synthetic */ String byx;
    private static final /* synthetic */ String byy;
    private static final /* synthetic */ String byz;
    private static final /* synthetic */ String byA;
    private static final /* synthetic */ String byB;
    private static final /* synthetic */ String byC;
    private static final /* synthetic */ String byD;
    private static final /* synthetic */ String byE;
    private static final /* synthetic */ String byF;
    private static final /* synthetic */ String byG;

    public kM(kw kw2) {
        this.byt = kw2;
    }

    public Prompt acceptInput(ConversationContext conversationContext, String string) {
        if ((string = string.toLowerCase().trim()).startsWith(byu)) {
            kv kv2 = this.byt.rQ();
            List<kN> list = kv2.su();
            int n2 = Ints.tryParse((String)string.replaceFirst(byv, ""));
            if (n2 < list.size()) {
                list.remove(n2);
            }
            return this;
        }
        if (string.contains(byw)) {
            conversationContext.setSessionData((Object)byx, (Object)false);
            return new kL();
        }
        return this;
    }

    public String getPromptText(ConversationContext conversationContext) {
        kN kN2 = (kN)conversationContext.getSessionData((Object)byy);
        if (kN2 != null) {
            if (this.byt.rQ() != null) {
                this.byt.rQ().a(kN2);
                Messaging.b((CommandSender)conversationContext.getForWhom(), byz, kN2.fM());
            } else {
                Messaging.a((CommandSender)conversationContext.getForWhom(), byA, new Object[0]);
            }
            conversationContext.setSessionData((Object)byy, null);
        }
        conversationContext.setSessionData((Object)byx, (Object)false);
        conversationContext.setSessionData((Object)byB, (Object)this);
        Messaging.b((CommandSender)conversationContext.getForWhom(), byC, new Object[0]);
        if (this.byt.rQ() != null) {
            this.byt.rQ().q((CommandSender)conversationContext.getForWhom());
        }
        return "";
    }

    public static Conversation a(Player player, kw kw2) {
        Conversation conversation = new ConversationFactory(NexusCoreAPI.im()).withLocalEcho(false).addConversationAbandonedListener(conversationAbandonedEvent -> Messaging.b((CommandSender)conversationAbandonedEvent.getContext().getForWhom(), byG, new Object[0])).withEscapeSequence(byD).withEscapeSequence(byE).withEscapeSequence(byF).withModality(false).withFirstPrompt((Prompt)new kM(kw2)).buildConversation((Conversable)player);
        conversation.begin();
        return conversation;
    }

    static {
        byu = nL.h("mTRW2/d4aYJ+on3G6E4=", 1223620770);
        byv = nL.h("ubQtur740grjQOvAqxFEFYc=", -927986544);
        byw = nL.h("9Z/c", -1027140454);
        byx = nL.h("uG80Ig==", -668555960);
        byy = nL.h("+0QiMd6L3tbf87xdf4f/", 991385751);
        byz = nL.h("gr8WefxTdOdA25wbh0TnKJz63H8TLxGE0ukmPlsJ2hbo3YlIaH1/XBTG22Om", 1523872132);
        byA = nL.h("Tg457lKTkdtCMs/utknO9r+uB9IRNtj82XVqhLoC61XmWiEp3aF6XhV9vpBEKk6/uP+lDqMife8O", 1130136128);
        byB = nL.h("9vzA9uKIfzQ=", 147330526);
        byC = nL.h("+MNQK7b3qAibkLMb4IvECu5KaFP/76kajWE8Zp2bqv0APfBnZ9TMZauo/ID/fV4=", -1387122566);
        byD = nL.h("rGKecA==", 1755641541);
        byE = nL.h("ZWir0hfgDTE=", 786889460);
        byF = nL.h("AlObLusOlg3o", 1980942117);
        byG = nL.h("0L2WzeefjESusAvDaZTDFRplTuPSUjbuMD9FRf0Ot40dxUtnMg+jOSxfUv6z", 478781418);
    }
}

