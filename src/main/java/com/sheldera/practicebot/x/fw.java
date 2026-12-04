/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.fD;
import com.sheldera.practicebot.x.gh;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

public final class fw
extends gh {
    private fD ajV;

    @Override
    public void onEnable() {
        super.onEnable();
        if (!this.isEnabled()) {
            return;
        }
        this.ajV = new fD(this);
        this.ajV.fR();
    }

    @Override
    public void onDisable() {
        if (this.ajV != null) {
            this.ajV.fQ();
            this.ajV = null;
        }
        super.onDisable();
    }

    @Override
    protected int hw() {
        return this.ajV == null ? 0 : this.ajV.hz();
    }

    void hx() {
        if (this.ajV != null) {
            this.ajV.hx();
        }
    }

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        Boolean bl2;
        if (this.ajV != null && (bl2 = this.ajV.b(commandSender, command, string, stringArray)) != null) {
            return bl2;
        }
        return super.onCommand(commandSender, command, string, stringArray);
    }
}

