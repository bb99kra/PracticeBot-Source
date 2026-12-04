/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jC
extends jO {
    @Persist
    public List<String> commands = new ArrayList<String>();
    @Persist
    public boolean op = false;
    @Persist
    public boolean server = false;
    private static final /* synthetic */ String bsv;
    private static final /* synthetic */ String bsw;
    private static final /* synthetic */ String bsx;

    public jC() {
    }

    public jC(List<String> list) {
        this.commands = list;
    }

    @Override
    public String qF() {
        String string = this.commands.size() + bsv;
        for (int i2 = 0; i2 < this.commands.size(); ++i2) {
            string = string + bsw + this.commands.get(i2);
            if (i2 != 3) continue;
            string = string + bsx;
            break;
        }
        return string;
    }

    @Override
    public int a(Entity entity, kZ kZ2) {
        return -1;
    }

    @Override
    public jQ a(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (!(entity instanceof Player)) {
            return jQ.rz();
        }
        Player player = (Player)entity;
        return jQ.a(() -> true, () -> {
            for (int i2 = 0; i2 < n2; ++i2) {
                for (String string : this.commands) {
                    lp.a(null, player, string, this.op, !this.server);
                }
            }
            kZ2.refresh();
        }, () -> {});
    }

    @Override
    public jQ b(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (!(entity instanceof Player)) {
            return jQ.rz();
        }
        Player player = (Player)entity;
        return jQ.a(() -> true, () -> {
            for (int i2 = 0; i2 < n2; ++i2) {
                for (String string : this.commands) {
                    lp.a(null, player, string, this.op, !this.server);
                }
            }
            kZ2.refresh();
        }, () -> {});
    }

    static {
        bsv = nL.h("veLHvYOAUT4=", 1791251838);
        bsw = nL.h("hA==", 2030132306);
        bsx = nL.h("h3DF", 1016146809);
    }
}

