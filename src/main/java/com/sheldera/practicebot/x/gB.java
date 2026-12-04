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
 *  org.bukkit.conversations.NumericPrompt
 *  org.bukkit.conversations.Prompt
 */
package com.sheldera.practicebot.x;

import com.google.common.primitives.Ints;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.command.exception.ServerCommandException;
import com.sheldera.nexusnpc.api.command.exception.UnhandledCommandException;
import com.sheldera.nexusnpc.api.command.exception.WrappedCommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gC;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Conversable;
import org.bukkit.conversations.Conversation;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.ConversationFactory;
import org.bukkit.conversations.NumericPrompt;
import org.bukkit.conversations.Prompt;

public class gB
extends NumericPrompt {
    private final gC aUz;
    private final List<NPC> aUA;
    private static final /* synthetic */ String aUB;
    private static final /* synthetic */ String aUC;
    private static final /* synthetic */ String aUD;
    private static final /* synthetic */ String aUE;
    private static final /* synthetic */ String aUF;
    private static final /* synthetic */ String aUG;
    private static final /* synthetic */ String aUH;

    public gB(gC gC2, List<NPC> list) {
        this.aUz = gC2;
        this.aUA = list;
    }

    protected Prompt acceptValidatedInput(ConversationContext conversationContext, Number number) {
        NPC nPC2;
        boolean bl2 = false;
        for (NPC nPC2 : this.aUA) {
            if (number.intValue() != nPC2.mY()) continue;
            bl2 = true;
            break;
        }
        CommandSender commandSender = (CommandSender)conversationContext.getForWhom();
        if (!bl2) {
            Messaging.a(commandSender, aUB, number);
            return this;
        }
        nPC2 = NexusCoreAPI.il().N(number.intValue());
        try {
            this.aUz.run(nPC2);
        }
        catch (ServerCommandException serverCommandException) {
            Messaging.b(commandSender, aUC, new Object[0]);
        }
        catch (CommandUsageException commandUsageException) {
            Messaging.c(commandSender, commandUsageException.getMessage());
            Messaging.c(commandSender, commandUsageException.kT());
        }
        catch (UnhandledCommandException unhandledCommandException) {
            unhandledCommandException.printStackTrace();
        }
        catch (WrappedCommandException wrappedCommandException) {
            wrappedCommandException.getCause().printStackTrace();
        }
        catch (CommandException commandException) {
            Messaging.c(commandSender, Messaging.ab(commandException.getMessage()));
        }
        catch (NumberFormatException numberFormatException) {
            Messaging.a(commandSender, aUD, new Object[0]);
        }
        return null;
    }

    public String getPromptText(ConversationContext conversationContext) {
        String string = Messaging.c(aUE, new Object[0]);
        for (NPC nPC : this.aUA) {
            string = string + aUF + nPC.mY();
        }
        Messaging.a((CommandSender)conversationContext.getForWhom(), string);
        return "";
    }

    public static void a(gC gC2, Conversable conversable, List<NPC> list) {
        Conversation conversation = new ConversationFactory(NexusCoreAPI.im()).withLocalEcho(false).withEscapeSequence(aUG).withModality(false).withFirstPrompt((Prompt)new gB(gC2, list)).buildConversation(conversable);
        conversation.begin();
    }

    public static void a(gC gC2, NPCRegistry nPCRegistry, CommandSender commandSender, CommandContext commandContext, String string) {
        try {
            UUID uUID = UUID.fromString(string);
            gC2.run(nPCRegistry.o(uUID));
            return;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            Integer n2 = Ints.tryParse((String)string);
            if (n2 != null) {
                gC2.run(nPCRegistry.N(n2));
                return;
            }
            String string2 = commandContext.getString(1);
            ArrayList<NPC> arrayList = new ArrayList<NPC>();
            double d2 = -1.0;
            if (commandContext.bz(aUH)) {
                d2 = Math.abs(commandContext.bw(aUH));
            }
            for (NPC nPC : nPCRegistry) {
                if (!nPC.jx().equalsIgnoreCase(string2) || d2 > 0.0 && nPC.nv() && commandContext.kC().distance(nPC.jw().getLocation()) > d2) continue;
                arrayList.add(nPC);
            }
            if (arrayList.size() == 1) {
                gC2.run((NPC)arrayList.get(0));
            } else if (arrayList.size() > 1) {
                gB.a(gC2, (Conversable)commandSender, arrayList);
            }
            return;
        }
    }

    static {
        aUB = nL.h("whtIqZlQFqjtG2ZkTxgYq5JFGdo3oR/v6KbBgUlahHlRgcYBApD4/poBcO7shps=", -781446387);
        aUC = nL.h("Jat4pyZ8IswUxWn8ojioKNMsgrYxcEa6JYIm1hgJ+xUksQyGBrglLXXNuPjg", 1268638523);
        aUD = nL.h("4iso8LOP1QnZ/2t3+bKoSBeeFJQR8x86v9AE/1lipQY=", 572695265);
        aUE = nL.h("I9zcXHVyXbSG/jkO4/GtLMNdaYrl7/ViXNMji1/Wniaelrrdyrvt", -1491258746);
        aUF = nL.h("SbqY66dIGEbNgQ==", 4854517);
        aUG = nL.h("EAuRfg==", -1841774764);
        aUH = nL.h("JGfh9sA=", 727144071);
    }
}

