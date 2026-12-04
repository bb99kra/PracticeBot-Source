/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.ConversationContext
 *  org.bukkit.conversations.Prompt
 *  org.bukkit.conversations.RegexPrompt
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kJ;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.kO;
import com.sheldera.practicebot.x.nL;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.RegexPrompt;
import org.bukkit.entity.Player;

public class kK
extends RegexPrompt
implements kO {
    private static Pattern byc;
    private static final /* synthetic */ String byd;
    private static final /* synthetic */ String bye;
    private static final /* synthetic */ String byf;
    private static final /* synthetic */ String byg;
    private static final /* synthetic */ String byh;
    private static final /* synthetic */ String byi;
    private static final /* synthetic */ String byj;
    private static final /* synthetic */ String byk;

    public kK() {
        super(byc);
    }

    protected Prompt acceptValidatedInput(ConversationContext conversationContext, String string) {
        if ((string = string.trim()).equalsIgnoreCase(byd)) {
            return (Prompt)conversationContext.getSessionData((Object)bye);
        }
        if (string.equalsIgnoreCase(byf)) {
            Player player = (Player)conversationContext.getForWhom();
            conversationContext.setSessionData((Object)byg, (Object)new kJ(player.getLocation()));
            return (Prompt)conversationContext.getSessionData((Object)byh);
        }
        String[] stringArray = (String[])Iterables.toArray((Iterable)Splitter.on((char)':').omitEmptyStrings().split((CharSequence)string), String.class);
        String string2 = stringArray[0];
        World world = Bukkit.getWorld((String)string2);
        if (world == null) {
            Messaging.a((CommandSender)conversationContext.getForWhom(), byi, new Object[0]);
            return this;
        }
        int n2 = Integer.parseInt(stringArray[1]);
        int n3 = Integer.parseInt(stringArray[2]);
        int n4 = Integer.parseInt(stringArray[3]);
        conversationContext.setSessionData((Object)byg, (Object)new Location(world, (double)n2, (double)n3, (double)n4));
        return (Prompt)conversationContext.getSessionData((Object)byh);
    }

    @Override
    public kN a(ConversationContext conversationContext, String string) {
        return null;
    }

    public String getPromptText(ConversationContext conversationContext) {
        Messaging.b((CommandSender)conversationContext.getForWhom(), byj, new Object[0]);
        return "";
    }

    static {
        byd = nL.h("yNN2Sg==", 1307542068);
        bye = nL.h("MSMelnh+/So=", 1058357766);
        byf = nL.h("GPX5Rw==", -1494006598);
        byg = nL.h("lpwl7ku3QE2k03ZRFDdE", 567879466);
        byh = nL.h("My2+4GfKCVY5", 302234248);
        byi = nL.h("q7VraYIXdz9EAM53UkfuHCJXmgtDq3aFygSDxxS5Eu1+BFpXJ1o=", 985129934);
        byj = nL.h("VEZhwz1KWPpRXX2FKhAw67E7PXf2D99Q9vxszNCcE19t1EoC66Ctn6v2VIyhdlywbv7x", -612737113);
        byk = nL.h("29s1XvgOrRiFQ35p+la1UHP4Cmf9wpQpro/icDjuPRgmTf5cs0jCqb7V+A==", -1699779814);
        byc = Pattern.compile(byk, 66);
    }
}

