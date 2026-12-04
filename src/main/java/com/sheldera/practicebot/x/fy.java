/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.fz;
import com.sheldera.practicebot.x.ls;
import com.sheldera.practicebot.x.nL;
import java.util.HashSet;
import java.util.UUID;
import org.bukkit.configuration.file.YamlConfiguration;

final class fy {
    private final fw ajW;
    private SchedulerTask ajX;
    private volatile fz ajY;
    private static final /* synthetic */ String ajZ;
    private static final /* synthetic */ String aka;
    private static final /* synthetic */ String akb;
    private static final /* synthetic */ String akc;
    private static final /* synthetic */ String akd;
    private static final /* synthetic */ String ake;
    private static final /* synthetic */ String akf;

    fy(fw fw2, YamlConfiguration yamlConfiguration) {
        this.ajW = fw2;
        this.b(yamlConfiguration);
    }

    void fQ() {
        if (this.ajX != null) {
            this.ajX.cancel();
            this.ajX = null;
        }
        ls.reset();
    }

    void fR() {
        this.refresh();
        this.ajX = NexusCoreAPI.in().a(this::refresh, 20L, 20L);
    }

    void b(YamlConfiguration yamlConfiguration) {
        this.ajY = new fz(yamlConfiguration.getBoolean(ajZ, true), yamlConfiguration.getInt(aka, 24), yamlConfiguration.getInt(akb, 64), yamlConfiguration.getInt(akc, 128), yamlConfiguration.getInt(akd, 3), yamlConfiguration.getInt(ake, 8), yamlConfiguration.getInt(akf, 256));
        this.refresh();
    }

    private void refresh() {
        if (!this.ajW.isEnabled()) {
            return;
        }
        HashSet<UUID> hashSet = new HashSet<UUID>();
        for (NPC nPC : NexusCoreAPI.il()) {
            hashSet.add(nPC.iE());
        }
        fz fz2 = this.ajY;
        ls.a(fz2.akg, fz2.akm, fz2.akk, fz2.akh, fz2.akl, fz2.aki, fz2.akj, hashSet);
    }

    static {
        ajZ = nL.h("Q+7vhqvhQ6rMHXmSGgF9YRjU9A7T22jmk4zSQUZb", 304526547);
        aka = nL.h("WzLwty3LzUH4pXvI+ORmrsKUAnACleQWCv/4Wv5JkAGjAOR0", -1474878625);
        akb = nL.h("9H0/WEDfL78AisipwsitmOH+AOhRllbwaaJZLXxvicyOdWaJPCQ=", 1722588105);
        akc = nL.h("gGcXdhTUaZvRqZfhq76PnmBgZLVMkkJOvHqy0ABJpcsYsCk=", -105156592);
        akd = nL.h("QlSVcc5Kc60joB2Cl4vethGGHKk53MeHLuurDp+cXXYTutog2dNw+B0jcj4=", 886755874);
        ake = nL.h("h3CX5vOEWK1DL2qKhh7DW6kexERjXcXAnuXzkfnpvKb2VPYTRURNH2I=", -506352346);
        akf = nL.h("N7vGDqV85dxRVoqo+DT4JZ/t7WFACykscdD8UxX08yVewUjqSWwtJLgZ2w==", 1126392365);
    }
}

