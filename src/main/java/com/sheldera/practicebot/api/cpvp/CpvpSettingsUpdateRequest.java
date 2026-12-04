/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.cpvp;

import com.sheldera.practicebot.api.cpvp.CpvpSettingsUpdateRequest$Builder;
import java.util.Optional;

public final class CpvpSettingsUpdateRequest {
    private final Boolean anchoringMode;
    private final Boolean breakBlocks;
    private final Double lowHpCrystalLethalReserve;

    CpvpSettingsUpdateRequest(CpvpSettingsUpdateRequest$Builder cpvpSettingsUpdateRequest$Builder) {
        this.anchoringMode = cpvpSettingsUpdateRequest$Builder.anchoringMode;
        this.breakBlocks = cpvpSettingsUpdateRequest$Builder.breakBlocks;
        this.lowHpCrystalLethalReserve = cpvpSettingsUpdateRequest$Builder.lowHpCrystalLethalReserve;
    }

    public static CpvpSettingsUpdateRequest$Builder builder() {
        return new CpvpSettingsUpdateRequest$Builder();
    }

    public Optional<Boolean> anchoringModeOptional() {
        return Optional.ofNullable(this.anchoringMode);
    }

    public Optional<Boolean> breakBlocksOptional() {
        return Optional.ofNullable(this.breakBlocks);
    }

    public Optional<Double> lowHpCrystalLethalReserveOptional() {
        return Optional.ofNullable(this.lowHpCrystalLethalReserve);
    }

    public boolean hasChanges() {
        return this.anchoringMode != null || this.breakBlocks != null || this.lowHpCrystalLethalReserve != null;
    }
}

