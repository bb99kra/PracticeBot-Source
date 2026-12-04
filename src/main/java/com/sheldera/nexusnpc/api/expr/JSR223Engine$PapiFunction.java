/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.api.expr;

import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.practicebot.x.nL;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

class JSR223Engine$PapiFunction {
    private final Player aBl;
    private static final /* synthetic */ String aBm;

    JSR223Engine$PapiFunction(Player player) {
        this.aBl = player;
    }

    public Object n1(String string) {
        return this.o0(string);
    }

    public Object o0(String string) {
        if (string == null) {
            return "";
        }
        return Placeholders.a(string, (OfflinePlayer)this.aBl);
    }

    public String toString() {
        return aBm;
    }

    static {
        aBm = nL.h("VnTClEBLPEwGyvWmOXtG3Etf5lv3nG4nPA==", 2091629873);
    }
}

