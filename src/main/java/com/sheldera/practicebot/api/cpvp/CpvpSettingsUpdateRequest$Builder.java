/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.cpvp;

import com.sheldera.practicebot.api.cpvp.CpvpSettingsUpdateRequest;

public final class CpvpSettingsUpdateRequest$Builder {
    Boolean anchoringMode;
    Boolean breakBlocks;
    Double lowHpCrystalLethalReserve;

    CpvpSettingsUpdateRequest$Builder() {
    }

    public CpvpSettingsUpdateRequest$Builder anchoringMode(boolean bl2) {
        this.anchoringMode = bl2;
        return this;
    }

    public CpvpSettingsUpdateRequest$Builder breakBlocks(boolean bl2) {
        this.breakBlocks = bl2;
        return this;
    }

    public CpvpSettingsUpdateRequest$Builder lowHpCrystalLethalReserve(double d2) {
        this.lowHpCrystalLethalReserve = d2;
        return this;
    }

    public CpvpSettingsUpdateRequest build() {
        return new CpvpSettingsUpdateRequest(this);
    }
}

