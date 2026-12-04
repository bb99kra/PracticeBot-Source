/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Lists
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;

public class kD
implements kN {
    @Persist
    private List<String> commands = new ArrayList<String>();
    private static final /* synthetic */ String bxJ;
    private static final /* synthetic */ String bxK;

    public kD() {
    }

    public kD(Collection<String> collection) {
        this.commands = Lists.newArrayList(collection);
    }

    @Override
    public String fM() {
        return String.format(bxJ, Joiner.on((String)bxK).join(this.commands));
    }

    @Override
    public void g(NPC nPC, Location location) {
        for (String string : this.commands) {
            lp.a(nPC, null, string, false, false);
        }
    }

    static {
        bxJ = nL.h("2aiU+EdRRRPxWcx/HD1pNDSBbYHogw==", -1976595860);
        bxK = nL.h("nVU=", 639009110);
    }
}

