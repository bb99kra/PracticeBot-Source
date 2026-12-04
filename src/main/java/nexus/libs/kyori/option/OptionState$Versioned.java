/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 */
package nexus.libs.kyori.option;

import java.util.Map;
import nexus.libs.kyori.option.OptionState;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface OptionState$Versioned
extends OptionState {
    public Map<Integer, OptionState> childStates();

    public OptionState$Versioned at(int var1);
}

