/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bukkit.command.CommandSender;

public class Paginator {
    private boolean aLu;
    private String ajt;
    private final List<String> lines = new ArrayList<String>();
    private String aLv;
    private boolean aLw;
    private static final int aLx = 9;
    private static final /* synthetic */ String aLy;
    private static final /* synthetic */ String aLz;
    private static final /* synthetic */ String aLA;
    private static final /* synthetic */ String aLB;
    private static final /* synthetic */ String aLC;
    private static final /* synthetic */ String aLD;
    private static final /* synthetic */ String aLE;
    private static final /* synthetic */ String aLF;
    private static final /* synthetic */ String aLG;
    private static final /* synthetic */ String aLH;
    private static final /* synthetic */ String aLI;
    private static final /* synthetic */ String aLJ;

    public Paginator() {
    }

    public Paginator(Collection<String> collection) {
        this.lines.addAll(collection);
    }

    public Paginator(int n2) {
        for (int i2 = 0; i2 < n2; ++i2) {
            this.lines.add("");
        }
    }

    public void addLine(String string) {
        this.lines.add(string);
    }

    public Paginator ae(boolean bl2) {
        this.aLu = bl2;
        return this;
    }

    public Paginator oC() {
        this.aLw = true;
        this.aLv = aLy;
        return this;
    }

    public Paginator R(String string) {
        this.aLw = true;
        this.aLv = string;
        return this;
    }

    public String getPageText(int n2) {
        String string;
        int n3 = this.aLu ? 200 : 9;
        int n4 = (int)(Math.ceil((double)this.lines.size() / (double)n3) == 0.0 ? 1.0 : Math.ceil((double)this.lines.size() / (double)n3));
        if (n2 <= 0 || n2 > n4) {
            return null;
        }
        int n5 = n3 * n2 - n3;
        int n6 = n2 * n3;
        String string2 = n2 + aLz + n4;
        if (this.aLw) {
            if (n2 > 1) {
                string2 = aLA + this.aLv.replace(aLB, "" + (n2 - 1)) + aLC + string2;
            }
            if (n4 > 1 && n2 != n4) {
                string2 = string2 + aLD + this.aLv.replace(aLB, "" + (n2 + 1)) + aLE;
            }
        }
        String string3 = string = this.ajt == null ? "" : Paginator.ak(aLF + this.ajt + aLG + string2);
        if (this.lines.size() < n6) {
            n6 = this.lines.size();
        }
        for (String string4 : this.lines.subList(n5, n6)) {
            string = string + aLH + string4;
        }
        return string;
    }

    public boolean hasPage(int n2) {
        int n3 = this.aLu ? 200 : 9;
        int n4 = (int)(Math.ceil((double)this.lines.size() / (double)n3) == 0.0 ? 1.0 : Math.ceil((double)this.lines.size() / (double)n3));
        return n2 > 0 && n2 <= n4;
    }

    public Paginator S(String string) {
        this.ajt = string;
        return this;
    }

    public boolean sendPage(CommandSender commandSender, int n2) {
        String string = this.getPageText(n2);
        if (string != null) {
            Messaging.a(commandSender, string);
            return true;
        }
        return false;
    }

    public static String ak(Object object) {
        return aLI + object.toString() + aLJ;
    }

    static {
        aLy = nL.h("71rD+Z/4Vgi22Q==", 56597562);
        aLz = nL.h("yw==", 1092454974);
        aLA = nL.h("OyvSLKnRySVNlvKWEPoOzzPUJA==", -659333548);
        aLB = nL.h("T6eLEQs=", 1176070225);
        aLC = nL.h("On0iawVXq9yF4491BnvWmTz9sAjqfhj+KXay91gg79TivgOi2Cte3zKaPX6zw+Ae7Oft77U/NHEg", -1171886856);
        aLD = nL.h("1BkcxfpwpfqhEtC4P/HG+AJD6WU=", 2097189865);
        aLE = nL.h("CY7X4aWrMZ4igpHSIxbvwbK7lZehpBpTZVkuEsjB8q5j+4skq57eIn13r/9JOPOJsinG8Q==", -1834483764);
        aLF = nL.h("q0w=", -1573209951);
        aLG = nL.h("pEgVlxkzOFs=", 1622025161);
        aLH = nL.h("vA==", -1622417323);
        aLI = nL.h("SO6mS6D95fhy", 771639203);
        aLJ = nL.h("KyStfBZ2EsGU", -2070028716);
    }
}

