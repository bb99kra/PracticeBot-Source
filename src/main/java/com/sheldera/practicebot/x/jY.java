/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  org.bukkit.ChatColor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.ConversationContext
 *  org.bukkit.conversations.Prompt
 *  org.bukkit.conversations.StringPrompt
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.text.Text;
import com.sheldera.practicebot.x.nL;
import java.time.DateTimeException;
import java.time.Duration;
import java.util.Arrays;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;
import org.bukkit.entity.Player;

public class jY
extends StringPrompt {
    private final Text btY;
    private static final /* synthetic */ String btZ;
    private static final /* synthetic */ String bua;
    private static final /* synthetic */ String bub;
    private static final /* synthetic */ String buc;
    private static final /* synthetic */ String bud;
    private static final /* synthetic */ String bue;
    private static final /* synthetic */ String buf;
    private static final /* synthetic */ String bug;
    private static final /* synthetic */ String buh;
    private static final /* synthetic */ String bui;
    private static final /* synthetic */ String buj;
    private static final /* synthetic */ String buk;
    private static final /* synthetic */ String bul;
    private static final /* synthetic */ String bum;
    private static final /* synthetic */ String bun;
    private static final /* synthetic */ String buo;
    private static final /* synthetic */ String bup;
    private static final /* synthetic */ String buq;
    private static final /* synthetic */ String bur;
    private static final /* synthetic */ String bus;
    private static final /* synthetic */ String but;
    private static final /* synthetic */ String buu;
    private static final /* synthetic */ String buv;
    private static final /* synthetic */ String buw;
    private static final /* synthetic */ String bux;
    private static final /* synthetic */ String buy;
    private static final /* synthetic */ String buz;
    private static final /* synthetic */ String buA;
    private static final /* synthetic */ String buB;
    private static final /* synthetic */ String buC;

    public jY(Text text) {
        this.btY = text;
    }

    public Prompt acceptInput(ConversationContext conversationContext, String string) {
        String[] stringArray = ChatColor.stripColor((String)string.trim()).split(btZ);
        String string2 = stringArray[0];
        CommandSender commandSender = (CommandSender)conversationContext.getForWhom();
        Messaging.a(commandSender, this.getPromptText(conversationContext));
        if (string2.equalsIgnoreCase(bua)) {
            this.btY.add(Joiner.on((char)' ').join((Object[])Arrays.copyOfRange(stringArray, 1, stringArray.length)));
            return this;
        }
        if (string2.equalsIgnoreCase(bub)) {
            if (stringArray.length < 2) {
                Messaging.a(commandSender, buc, bud);
            } else {
                int n2 = Integer.parseInt(stringArray[1]);
                if (!this.btY.hasIndex(n2)) {
                    Messaging.a(commandSender, buc, n2);
                } else {
                    this.btY.edit(n2, Joiner.on((char)' ').join((Object[])Arrays.copyOfRange(stringArray, 2, stringArray.length)));
                }
            }
        } else if (string2.equalsIgnoreCase(bue)) {
            int n3 = Integer.parseInt(stringArray[1]);
            if (!this.btY.hasIndex(n3)) {
                Messaging.a(commandSender, buc, new Object[0]);
            } else {
                this.btY.remove(n3);
            }
        } else if (string2.equalsIgnoreCase(buf)) {
            try {
                int n4 = Integer.parseInt(stringArray[1]);
                if (!this.btY.hasPage(n4)) {
                    Messaging.a(commandSender, bug, new Object[0]);
                }
                conversationContext.setSessionData((Object)buf, (Object)n4);
            }
            catch (NumberFormatException numberFormatException) {
                Messaging.a(commandSender, bug, new Object[0]);
            }
        } else if (string2.equalsIgnoreCase(buh)) {
            try {
                int n5 = Integer.parseInt(stringArray[1]);
                this.btY.setDelay(n5);
                Messaging.b(commandSender, bui, n5);
            }
            catch (NumberFormatException numberFormatException) {
                Messaging.a(commandSender, buj, new Object[0]);
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                Messaging.a(commandSender, buj, new Object[0]);
            }
        } else if (string2.equalsIgnoreCase(buk)) {
            this.btY.toggleRandomTalker();
        } else if (string.trim().equalsIgnoreCase(bul)) {
            this.btY.toggleSendTextToChat();
        } else if (string.trim().equalsIgnoreCase(bum)) {
            this.btY.toggleRealisticLooking();
        } else if (string.trim().equalsIgnoreCase(bun)) {
            this.btY.toggleSpeechBubbles();
        } else if (string.trim().startsWith(buo)) {
            try {
                Duration duration = SpigotUtil.a(string.replace(buo, "").trim(), null);
                this.btY.setSpeechBubbleDuration(duration);
                Messaging.a(commandSender, bup, duration);
            }
            catch (DateTimeException dateTimeException) {
                Messaging.a(commandSender, buq, new Object[0]);
            }
        } else if (string2.equalsIgnoreCase(bur) || string.trim().equalsIgnoreCase(bus)) {
            this.btY.toggleTalkClose();
        } else if (string2.equalsIgnoreCase(but)) {
            try {
                double d2 = Math.max(0.0, Double.parseDouble(stringArray[1]));
                this.btY.setRange(d2);
                Messaging.b(commandSender, buu, d2);
            }
            catch (ArrayIndexOutOfBoundsException | NumberFormatException runtimeException) {
                Messaging.a(commandSender, buv, new Object[0]);
            }
        } else if (string2.equalsIgnoreCase(buw)) {
            if (stringArray.length > 1) {
                this.btY.setItemInHandPattern(stringArray[1]);
                Messaging.b(commandSender, bux, stringArray[1]);
            } else {
                Messaging.a(commandSender, buy, new Object[0]);
            }
        } else {
            Messaging.a(commandSender, buz, new Object[0]);
        }
        return this;
    }

    private String ar(boolean bl2) {
        return (bl2 ? buA : buB).toString();
    }

    public String getPromptText(ConversationContext conversationContext) {
        Messaging.a((CommandSender)((Player)conversationContext.getForWhom()), Messaging.c(buC, this.ar(this.btY.shouldTalkClose()), this.ar(this.btY.isRandomTalker()), this.ar(this.btY.useSpeechBubbles()), this.ar(this.btY.useRealisticLooking()), this.ar(this.btY.sendTextToChat())));
        int n2 = conversationContext.getSessionData((Object)buf) == null ? 1 : (Integer)conversationContext.getSessionData((Object)buf);
        this.btY.sendPage((CommandSender)((Player)conversationContext.getForWhom()), n2);
        return "";
    }

    static {
        btZ = nL.h("NQ==", -637831703);
        bua = nL.h("jyYn", -1027314988);
        bub = nL.h("eG8UUQ==", 2026027772);
        buc = nL.h("3lWY0rGVV9eqF/mvCMYSkfIKFLAzgFBdnebGGEmegcEtK1M=", 1311390490);
        bud = nL.h("MwdsUNhC9TeYvMCnBg==", -1119455792);
        bue = nL.h("BjsKm5Yc", 1857733336);
        buf = nL.h("czhrYA==", 482970239);
        bug = nL.h("lzVX3Kru4vc0VzqNuX2HzAXvXYc7uTuh7MMOclvqU3fwJg==", -1694878713);
        buh = nL.h("8kHZ36o=", -1623605034);
        bui = nL.h("WW5ppzRRPo7Fdv+ezNuJ7w9C7T5qOYf9EN6vPtmiLA==", 921452367);
        buj = nL.h("eV5AV1S/4oByvhUoRmJAVHarNX0GJMCoA3/qiHfTd9HVM8k=", 1721959264);
        buk = nL.h("k6Kyb22c", -2102364362);
        bul = nL.h("pRPitr1grJdKQ5qsxjBX/gU=", -511849167);
        bum = nL.h("NRo5ZTXNW5IG3ojWV0FXTKA=", -350865351);
        bun = nL.h("SYjf/V4f/f5JeRqajRg=", 534064560);
        buo = nL.h("1nEXrwBxlzxsvmg9CwyORHc314Bw5vA=", -272322929);
        bup = nL.h("FBUpAfd9B7T3nod413Rdg3Qv7La5Aa6ToJt3Dh7euRv86ebEawlWKKq2dugOC6NyakH+uDZl", -513598571);
        buq = nL.h("PV+e8RtN5K1M0vLolT4htMRRT25X7nNc8pifgbWWo2I0pjCgfU8rZop+L0yRWUqByC4HDQniQb9B7A==", -568456112);
        bur = nL.h("WugkWtM=", 1365309188);
        bus = nL.h("CqnBA333HZjbkw==", -1518161938);
        but = nL.h("GYPXyLA=", -191245401);
        buu = nL.h("jGCgyjQ8ME2X9YBiGRHZrv2vq7cxmvvQt+58gLjDjg==", 621303109);
        buv = nL.h("/fgH9A5jABbC2qUtU4Hw9WpSzV9Q3p7aTufiDib/4o1LIGA=", 2136042220);
        buw = nL.h("rYj5pg==", -257916713);
        bux = nL.h("qHjmCCQvj8xHPvzxcI11PowZ7gJh4AH0rJ4s0cGV/0Uc/5U=", -2002575227);
        buy = nL.h("KJXSWNarBS4szyc5YCjRnicL7zl2fzKy+YtQZWASISJVsDVIqM5pOsmqIJ9D0A==", -981438751);
        buz = nL.h("+ztHrxktHBBw+vulunlnx6GOxRTA0Lx8k1djWCbJ/CHSrhTNvCnG", 864309680);
        buA = nL.h("GcEWB3oY7Q==", -219033954);
        buB = nL.h("LxVgxxw=", -525028000);
        buC = nL.h("c4xxAMyQ3ZnyJ4XI9U6CibffMwYRFaTz0n5tzCSVrNRVRA==", 451330057);
    }
}

