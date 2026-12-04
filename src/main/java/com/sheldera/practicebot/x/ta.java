/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.tb;
import java.util.UUID;

class ta {
    private final UUID die;
    private tb dif;
    private String dig;
    private String dih;
    private int dii = -1;

    public ta(UUID uUID) {
        this.die = uUID;
        this.dif = tb.SELECTING_GUI;
    }

    public tb Mj() {
        return this.dif;
    }

    public void a(tb tb2) {
        this.dif = tb2;
    }

    public String Mk() {
        return this.dig;
    }

    public void er(String string) {
        this.dig = string;
    }

    public String Ml() {
        return this.dih;
    }

    public void es(String string) {
        this.dih = string;
    }

    public int Mm() {
        return this.dii;
    }

    public void dc(int n2) {
        this.dii = n2;
    }

    public void Mn() {
        this.dih = null;
        this.dii = -1;
    }
}

