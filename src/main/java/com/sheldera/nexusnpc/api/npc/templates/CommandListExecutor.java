/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.npc.templates;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.practicebot.x.nL;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

public class CommandListExecutor
implements Consumer<NPC> {
    private final List<String> aFJ;
    private static final /* synthetic */ String aFK;
    private static final /* synthetic */ String aFL;
    private static final /* synthetic */ String aFM;
    private static final /* synthetic */ String aFN;
    private static final /* synthetic */ String aFO;
    private static final /* synthetic */ String aFP;
    private static final /* synthetic */ String aFQ;
    private static final /* synthetic */ String aFR;

    public CommandListExecutor(List<String> list) {
        this.aFJ = list;
    }

    public void ak(NPC nPC) {
        Iterator<String> iterator = this.aFJ.iterator();
        while (iterator.hasNext()) {
            String string;
            String string2 = string = iterator.next();
            if (string.startsWith(aFK)) {
                string2 = aFL + string.replaceFirst(aFK, "").trim() + aFM;
            }
            if ((string2.startsWith(aFN) || string2.startsWith(aFO) || string2.startsWith(aFP)) && !string2.contains(aFQ)) {
                string2 = string2 + aFR;
            }
            Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getConsoleSender(), Placeholders.a(string2, null, nPC));
        }
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.ak((NPC)object);
    }

    static {
        aFK = nL.h("YwZn", -523998416);
        aFL = nL.h("U6kTfAVO58YwuA==", -1664633685);
        aFM = nL.h("YicLEghaIe0/Et/xqQ==", 1013684308);
        aFN = nL.h("flgPQA==", -977606051);
        aFO = nL.h("p7CL4PoTtIYX+w==", 685431194);
        aFP = nL.h("O61q", 1921194004);
        aFQ = nL.h("/EwYBT4=", 140978053);
        aFR = nL.h("tt0SVVtk9Mmvbg==", -1721341721);
    }
}

