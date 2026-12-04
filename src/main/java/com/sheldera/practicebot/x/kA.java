/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Lists
 *  org.bukkit.Location
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.ConversationContext
 *  org.bukkit.conversations.Prompt
 *  org.bukkit.conversations.StringPrompt
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.kO;
import com.sheldera.practicebot.x.kz;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;
import org.bukkit.entity.Player;

public class kA
extends StringPrompt
implements kO {
    private final List<lh> bxc = new ArrayList<lh>();
    private Location at;
    private static final /* synthetic */ String bxd;
    private static final /* synthetic */ String bxe;
    private static final /* synthetic */ String bxf;
    private static final /* synthetic */ String bxg;
    private static final /* synthetic */ String bxh;
    private static final /* synthetic */ String bxi;
    private static final /* synthetic */ String bxj;
    private static final /* synthetic */ String bxk;
    private static final /* synthetic */ String bxl;
    private static final /* synthetic */ String bxm;
    private static final /* synthetic */ String bxn;
    private static final /* synthetic */ String bxo;
    private static final /* synthetic */ String bxp;
    private static final /* synthetic */ String bxq;

    public Prompt acceptInput(ConversationContext conversationContext, String string) {
        if (string.equalsIgnoreCase(bxd)) {
            return (Prompt)conversationContext.getSessionData((Object)bxe);
        }
        if (string.startsWith(bxf)) {
            try {
                this.at = CommandContext.a(conversationContext.getForWhom() instanceof Player ? ((Player)conversationContext.getForWhom()).getLocation().getWorld() : null, string.replaceFirst(bxf, ""));
                Messaging.a((CommandSender)conversationContext.getForWhom(), new Object[]{bxg, lp.x(this.at)});
            }
            catch (CommandException commandException) {
                Messaging.a((CommandSender)conversationContext.getForWhom(), commandException.getMessage());
            }
            return this;
        }
        if (string.equalsIgnoreCase(bxh)) {
            conversationContext.setSessionData((Object)bxi, (Object)new kz(this.bxc, this.at));
            return (Prompt)conversationContext.getSessionData((Object)bxj);
        }
        lh lh2 = (lh)lp.a((Enum[])lh.values(), (String)string);
        if (lh2 == null) {
            Messaging.a((CommandSender)conversationContext.getForWhom(), bxk, string, this.sv());
            return this;
        }
        this.bxc.add(lh2);
        Messaging.b((CommandSender)conversationContext.getForWhom(), bxl, string);
        return this;
    }

    @Override
    public kN a(ConversationContext conversationContext, String string) {
        lh lh2 = (lh)lp.a((Enum[])lh.values(), (String)string);
        if (lh2 == null) {
            return null;
        }
        return new kz(Lists.newArrayList((Object[])new lh[]{lh2}), this.at);
    }

    public String getPromptText(ConversationContext conversationContext) {
        if (conversationContext.getSessionData((Object)bxm) == Boolean.TRUE) {
            Messaging.a((CommandSender)conversationContext.getForWhom(), bxn + Joiner.on((String)bxo).join(this.bxc));
        } else {
            Messaging.b((CommandSender)conversationContext.getForWhom(), bxp, this.sv());
            conversationContext.setSessionData((Object)bxm, (Object)true);
        }
        return "";
    }

    private String sv() {
        return Joiner.on((String)bxq).join((Object[])lh.values());
    }

    static {
        bxd = nL.h("kV90hA==", 1481686251);
        bxe = nL.h("87Pfa1gz/SI=", -475758455);
        bxf = nL.h("HC8g", 1435180347);
        bxg = nL.h("FoSq7cTRPCiRZGsMCU6vIcTBgLFrYbAbxJcR8ANTa7VVilaUJ32FpA3/Adlr2By/Fkuy6A==", 400502695);
        bxh = nL.h("wFrATEBq", -935612541);
        bxi = nL.h("50HuWKiGe2NrjL5/KKMk", 914286442);
        bxj = nL.h("chg2nSvYB2y4", 1762796088);
        bxk = nL.h("Yz8RJ1BTVscWqSHQcIf9ugslBtMWPirpyOYt3k0Q7FlsnLXOnkeyqTpJ047eLr6GLqvT0w6BDOZ5o4OfT24R", -1531780492);
        bxl = nL.h("cySuLK957G8FpIEy6Jaz6UBmPsNuxim3cZBSI1JH/Hs9PD5PkkRQ8sUSYHWQhk8ulVlh", 1575953675);
        bxm = nL.h("FmUIvA==", 1521153800);
        bxn = nL.h("UCmaHdgYdsl7io8M8fslCuugeGRdNmqdrfhN", 872079811);
        bxo = nL.h("4u1jXNBysrM=", 21072086);
        bxp = nL.h("+G9A8o+Vdr21FmZMQF/8HFAIG4QspBJH/dApV8rjDR0I3synm+CE++zOw4KUbTSyN4TnAw==", 1039685357);
        bxq = nL.h("lS0=", 2136417840);
    }
}

