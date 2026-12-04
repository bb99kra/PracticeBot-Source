/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.PluginCommand
 *  org.bukkit.command.TabCompleter
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.eD;
import com.sheldera.practicebot.x.eH;
import com.sheldera.practicebot.x.eK;
import com.sheldera.practicebot.x.eR;
import com.sheldera.practicebot.x.eY;
import com.sheldera.practicebot.x.ev;
import com.sheldera.practicebot.x.ew;
import com.sheldera.practicebot.x.ey;
import com.sheldera.practicebot.x.fA;
import com.sheldera.practicebot.x.fH;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fJ;
import com.sheldera.practicebot.x.fd;
import com.sheldera.practicebot.x.fl;
import com.sheldera.practicebot.x.fn;
import com.sheldera.practicebot.x.fu;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.fx;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;

final class ex
implements TabCompleter {
    private final eD ua;
    private PluginCommand ub;
    private final ev uc = new ev();
    private final ey ud;
    private final fI ue;
    private final fu uf;
    private final fw ug;
    private PluginCommand uh;
    private static final /* synthetic */ String ui;
    private static final /* synthetic */ String uj;
    private static final /* synthetic */ String uk;
    private static final /* synthetic */ String ul;
    private static final /* synthetic */ String um;
    private static final /* synthetic */ String un;
    private static final /* synthetic */ String uo;
    private static final /* synthetic */ String uq;
    private static final /* synthetic */ String ur;
    private static final /* synthetic */ String us;
    private static final /* synthetic */ String ut;
    private static final /* synthetic */ String uu;
    private static final /* synthetic */ String uv;

    ex(fw fw2, fI fI2, eD eD2, fx fx2, fd fd2, eY eY2, eK eK2, fA fA2, fl fl2, eH eH2, eR eR2, fH fH2, fn fn2, fu fu2) {
        this.ug = fw2;
        this.ue = fI2;
        this.ua = eD2;
        this.uf = fu2;
        this.ud = new ey(fw2, fI2, eD2, fx2, this.uc, fd2, eY2, eK2, fA2, fl2, eH2, fH2, fn2, fu2);
        this.ud.a(eR2);
    }

    void fQ() {
        if (this.uh != null && this.uh.getTabCompleter() == this) {
            this.uh.setTabCompleter(null);
        }
        if (this.ub != null && this.ub.getTabCompleter() == this) {
            this.ub.setTabCompleter(null);
        }
        this.uh = null;
        this.ub = null;
    }

    void fR() {
        this.uh = this.ug.getCommand(ui);
        if (this.uh == null) {
            this.ug.getLogger().warning(uj);
        } else {
            this.uh.setTabCompleter((TabCompleter)this);
        }
        this.ub = this.ug.getCommand(uk);
        if (this.ub != null) {
            this.ub.setTabCompleter((TabCompleter)this);
        }
    }

    Boolean a(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (command.getName().equalsIgnoreCase(uk)) {
            return this.ud.b(commandSender, stringArray);
        }
        if (!command.getName().equalsIgnoreCase(ui)) {
            return null;
        }
        if (stringArray.length == 0) {
            this.ud.a(commandSender, 1);
            return Boolean.TRUE;
        }
        ew ew2 = this.uc.g(stringArray[0]);
        if (ew2 == null) {
            if (this.ud.h(stringArray[0])) {
                this.ud.a(commandSender, this.uf.a(ul, um, null));
            } else {
                this.ud.a(commandSender, this.uf.a(un, uo, this.a(uq, this.ud.i(stringArray[0]))));
            }
            return Boolean.TRUE;
        }
        if (!this.ud.a(commandSender, ew2)) {
            this.ud.a(commandSender, this.uf.a(ur, us, null));
            return Boolean.TRUE;
        }
        if (this.ud.a(ew2)) {
            this.ud.a(commandSender, ew2, stringArray);
            return Boolean.TRUE;
        }
        if (stringArray.length < 2) {
            this.ud.b(commandSender, ew2);
            return Boolean.TRUE;
        }
        fJ fJ2 = this.ue.bi(stringArray[1]);
        if (fJ2.hL()) {
            this.ud.a(commandSender, this.uf.a(ut, uu, this.a(uv, this.ud.i(stringArray[1]))));
            return Boolean.TRUE;
        }
        if (fJ2.hK()) {
            this.ud.a(commandSender, stringArray[1], fJ2.hM());
            return Boolean.TRUE;
        }
        this.ud.a(commandSender, ew2, fJ2.hN(), stringArray);
        return Boolean.TRUE;
    }

    public List<String> onTabComplete(CommandSender commandSender, Command command, String string, String[] stringArray) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        if (command.getName().equalsIgnoreCase(uk)) {
            if (stringArray.length == 1) {
                this.a(linkedHashSet, this.ud.a(commandSender), stringArray[0]);
            } else {
                this.a(linkedHashSet, this.ud.a(commandSender, stringArray), stringArray[stringArray.length - 1]);
            }
            return this.a(linkedHashSet);
        }
        if (!command.getName().equalsIgnoreCase(ui)) {
            return this.a(linkedHashSet);
        }
        if (stringArray.length == 1) {
            for (ew ew2 : this.uc.fJ()) {
                if (!this.ud.a(commandSender, ew2)) continue;
                this.a(linkedHashSet, Collections.singletonList(ew2.name()), stringArray[0]);
            }
            return this.a(linkedHashSet);
        }
        ew ew3 = this.uc.g(stringArray[0]);
        if (ew3 == null || !this.ud.a(commandSender, ew3)) {
            return this.a(linkedHashSet);
        }
        if (!this.ud.a(ew3) && stringArray.length == 2) {
            linkedHashSet.addAll(this.ue.a(stringArray[1], 100));
        } else {
            this.a(linkedHashSet, this.ud.b(commandSender, ew3, stringArray), stringArray[stringArray.length - 1]);
        }
        return this.a(linkedHashSet);
    }

    private void a(Set<String> set, Iterable<String> iterable, String string) {
        String string2 = string == null ? "" : string.toLowerCase(Locale.ROOT);
        for (String string3 : iterable) {
            if (string3 == null || !string3.toLowerCase(Locale.ROOT).startsWith(string2)) continue;
            set.add(string3);
        }
    }

    private Map<String, String> a(String string, String string2) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put(string, string2);
        return linkedHashMap;
    }

    private List<String> a(Set<String> set) {
        ArrayList<String> arrayList = new ArrayList<String>(set);
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        return arrayList;
    }

    static {
        ui = nL.h("X/8g", -1567713931);
        uj = nL.h("wtHgbi9ogQqSHU+AbUlI6lV8uUSrmzkRsX/Wp3Ci6E1fuuoY3B70RWeXYOG4YBA=", -1978605887);
        uk = nL.h("cR6ndOxLGrI=", 1168313868);
        ul = nL.h("rIuBOKqMXrQSPBQB2bf1WjQ9bShVXFvS", 1838298654);
        um = nL.h("iAVHYV4II6gdBD8AIDU4eNFIbIOqLxxzqzFNSQVPw0mMIpIeecl22RsnC6RoavN4Nvw9RVlErNZZQviaqPj1nLxH8Yhcaw==", -511227478);
        un = nL.h("TFdEICzewjc5gtowmC0j", -314491449);
        uo = nL.h("LWgUVK8///Nf8gv4zTu/i4az0DoVhZ8kF9Z0zceEsxKaHqBX8jRM29qKBg==", 495136715);
        uq = nL.h("fygZ76B0ww==", 1987775292);
        ur = nL.h("iBSnA590IB5+D0bWEnjt30rnaIsE", -1336265105);
        us = nL.h("brKtQ82NDav8wNX2IbEqKz1sk9e447Qzm7rSR/RJ+OycVoM/hGS8AcAjnBhqHKg=", 1277967861);
        ut = nL.h("4e96FwmW0elXNyELIFEURznoaqe0", -587479436);
        uu = nL.h("Ey8ve35DQFTJhB4kCKwkXy1B6Fy9F1jFpSMq11vSolPjbLrkEu5FsjfAU3jr6gM/JOWZooLe9nsuLcw=", -924541445);
        uv = nL.h("n8sYoLmo", -6107299);
    }
}

