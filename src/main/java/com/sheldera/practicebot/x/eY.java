/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.fA;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.nL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class eY
implements Listener {
    private static final String Qh = nL.h("QSL59QojZieZk5FQffgp8YXRBAkpSVrKT9Kc/+s=", 930508347);
    private static final String Qi = nL.h("eIXAQG2GVYrvBcabQZ9UKvqBB5M7ccA=", 1848845866);
    private static final Base64.Decoder Qj;
    private static final Base64.Encoder Qk;
    private final Map<String, Long> Ql = new ConcurrentHashMap<String, Long>();
    private final fA Qm;
    private static final /* synthetic */ String Qn;
    private static final /* synthetic */ String Qo;
    private static final /* synthetic */ String Qp;
    private static final /* synthetic */ String Qq;
    private static final /* synthetic */ String Qr;
    private static final /* synthetic */ String Qs;
    private static final /* synthetic */ String Qt;
    private static final /* synthetic */ String Qu;

    eY(fA fA2) {
        this.Qm = fA2;
    }

    void d(NPC nPC) {
        nPC.mU().n0(Qn);
        this.e(nPC);
    }

    void e(NPC nPC) {
        String string = nPC.iE().toString() + Qo;
        this.Ql.keySet().removeIf(string2 -> string2.startsWith(string));
    }

    void fQ() {
        this.Ql.clear();
    }

    long b(NPC nPC) {
        Number number = nPC.mU().b(Qp, 1000L);
        return Math.max(0L, number.longValue());
    }

    List<String> f(NPC nPC) {
        String string = nPC.mU().b(Qn, "");
        ArrayList<String> arrayList = new ArrayList<String>();
        if (string.isEmpty()) {
            return arrayList;
        }
        for (String string2 : string.split(Qq, -1)) {
            if (string2.isEmpty()) continue;
            try {
                arrayList.add(new String(Qj.decode(string2), StandardCharsets.UTF_8));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
        }
        return arrayList;
    }

    @EventHandler(priority=EventPriority.NORMAL, ignoreCancelled=true)
    public void onRightClick(NPCRightClickEvent nPCRightClickEvent) {
        NPC nPC = nPCRightClickEvent.getNPC();
        List<String> list = this.f(nPC);
        if (list.isEmpty()) {
            return;
        }
        Player player = nPCRightClickEvent.kY();
        String string = nPC.iE() + Qo + player.getUniqueId();
        long l2 = System.currentTimeMillis();
        Long l3 = this.Ql.get(string);
        if (l3 != null && l3 > l2) {
            return;
        }
        int n2 = this.Qm.a(player.getUniqueId(), nPC, Qr, 0);
        String string2 = list.get(Math.floorMod(n2, list.size()));
        this.Qm.b(player.getUniqueId(), nPC, Qr, Integer.toString((n2 + 1) % list.size()));
        long l4 = this.b(nPC);
        if (l4 > 0L) {
            this.Ql.put(string, l2 + l4);
        }
        Messaging.a((CommandSender)player, this.a(string2, nPC, player));
    }

    void a(NPC nPC, long l2) {
        nPC.mU().f(Qp, Math.max(0L, l2));
    }

    void a(NPC nPC, List<String> list) {
        if (list == null || list.isEmpty()) {
            this.d(nPC);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : list) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append('\n');
            }
            stringBuilder.append(Qk.encodeToString((string == null ? "" : string).getBytes(StandardCharsets.UTF_8)));
        }
        nPC.mU().f(Qn, stringBuilder.toString());
        this.e(nPC);
    }

    private String a(String string, NPC nPC, Player player) {
        return this.Qm.a(string, player, nPC).replace(Qs, player.getName()).replace(Qt, fI.s(nPC)).replace(Qu, String.valueOf(nPC.mY()));
    }

    static {
        Qn = nL.h("4TBdHwKQAMNg/o16qqRxiNeJBioixPg=", -466467989);
        Qo = nL.h("WA==", 958852966);
        Qp = nL.h("A02al747y3fKmiTpL7UIacjNH/4UmCOUCfzDf9I=", -1574488563);
        Qq = nL.h("ERQ=", 321953087);
        Qr = nL.h("D6cGcX0ZN7fgxJil0B7u", 484816897);
        Qs = nL.h("WNhf89BWY74=", -938599475);
        Qt = nL.h("TgPjG2I=", 725302161);
        Qu = nL.h("e7oWiicD6tA=", 706217918);
        Qj = Base64.getUrlDecoder();
        Qk = Base64.getUrlEncoder().withoutPadding();
    }
}

