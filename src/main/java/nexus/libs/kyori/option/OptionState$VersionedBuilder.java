/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 */
package nexus.libs.kyori.option;

import java.util.function.Consumer;
import nexus.libs.kyori.option.OptionState$Builder;
import nexus.libs.kyori.option.OptionState$Versioned;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface OptionState$VersionedBuilder {
    public OptionState$VersionedBuilder version(int var1, Consumer<OptionState$Builder> var2);

    public OptionState$Versioned build();
}

