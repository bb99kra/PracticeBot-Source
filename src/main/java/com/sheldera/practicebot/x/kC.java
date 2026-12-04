/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Lists
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.ConversationContext
 *  org.bukkit.conversations.Prompt
 *  org.bukkit.conversations.StringPrompt
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kB;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.kO;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;

public class kC
extends StringPrompt
implements kO {
    private final List<String> bxt = new ArrayList<String>();
    private double radius = -1.0;
    private static final /* synthetic */ String bxu;
    private static final /* synthetic */ String bxv;
    private static final /* synthetic */ String bxw;
    private static final /* synthetic */ String bxx;
    private static final /* synthetic */ String bxy;
    private static final /* synthetic */ String bxz;
    private static final /* synthetic */ String bxA;
    private static final /* synthetic */ String bxB;
    private static final /* synthetic */ String bxC;
    private static final /* synthetic */ String bxD;
    private static final /* synthetic */ String bxE;
    private static final /* synthetic */ String bxF;
    private static final /* synthetic */ String bxG;
    private static final /* synthetic */ String bxH;
    private static final /* synthetic */ String bxI;

    public Prompt acceptInput(ConversationContext conversationContext, String string) {
        if (string.equalsIgnoreCase(bxu)) {
            return (Prompt)conversationContext.getSessionData((Object)bxv);
        }
        if (string.startsWith(bxw)) {
            try {
                this.radius = Double.parseDouble(string.split(bxx)[1]);
                Messaging.b((CommandSender)conversationContext.getForWhom(), bxy, this.radius);
            }
            catch (NumberFormatException numberFormatException) {
                Messaging.a((CommandSender)conversationContext.getForWhom(), bxz, new Object[0]);
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                Messaging.a((CommandSender)conversationContext.getForWhom(), bxA, new Object[0]);
            }
            return this;
        }
        if (string.equalsIgnoreCase(bxB)) {
            conversationContext.setSessionData((Object)bxC, (Object)new kB(this.radius, this.bxt));
            return (Prompt)conversationContext.getSessionData((Object)bxD);
        }
        this.bxt.add(string);
        Messaging.b((CommandSender)conversationContext.getForWhom(), bxE, string);
        return this;
    }

    @Override
    public kN a(ConversationContext conversationContext, String string) {
        return new kB(this.radius, Lists.newArrayList((Object[])new String[]{string}));
    }

    public String getPromptText(ConversationContext conversationContext) {
        if (conversationContext.getSessionData((Object)bxF) == Boolean.TRUE) {
            Messaging.a((CommandSender)conversationContext.getForWhom(), bxG + Joiner.on((String)bxH).join(this.bxt));
        } else {
            Messaging.b((CommandSender)conversationContext.getForWhom(), bxI, new Object[0]);
            conversationContext.setSessionData((Object)bxF, (Object)true);
        }
        return "";
    }

    static {
        bxu = nL.h("63vgSw==", 719743171);
        bxv = nL.h("IdnwGzG91K0=", 1422098218);
        bxw = nL.h("PQrqm088", 636771654);
        bxx = nL.h("CA==", 1693206448);
        bxy = nL.h("Y1VpB7HkNnGjXcRff1l5b0Hq0k4BEr969k+5cCh17akU3dINsnIF4x4sIWa5x8nVVOmE", -938704203);
        bxz = nL.h("y3NYrW1FlAvVqg/nKh0wVSoOxDFV4RIhgCS3d+9AHMWweIzQkOwgO6PLhNKhSolHoJ1r51hFbg==", 1153859083);
        bxA = nL.h("6EGX5WdOYAtj7ez1Sr471XCRe3c0uPm6Ul24AIQaFUL1WSwFoQ1EyMG+H7f9F9g8YpWHF3yepQ==", -196759240);
        bxB = nL.h("prhGC1Yc", -549288934);
        bxC = nL.h("EwOwyvcoRlrOesYQsmfz", 981153083);
        bxD = nL.h("hc9guNwUV+9J", -797907679);
        bxE = nL.h("ZVqEJm+WpxC+/CpJbqb1yoEMxtQZPTzWPCUGyde1tFZUApC8UygdSBUlEZV2CEnJEvfVovq9", -1078988479);
        bxF = nL.h("eggoDQ==", 1261935976);
        bxG = nL.h("b3evXMIfPon7hsyq4fVImu6D5XD+jg==", 1266909297);
        bxH = nL.h("/f2mHJikqdM=", 997688836);
        bxI = nL.h("nfa2KtQcrBIvVRiq5uj9GB4ScB1poEZYhV2AJminZzxYO4GZQ0OHa9rVWOI8KWo=", -379253093);
    }
}

