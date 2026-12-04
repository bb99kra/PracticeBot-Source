/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 */
package nexus.libs.kyori.option;

import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.value.ValueSource;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface OptionState$Builder {
    public <V> OptionState$Builder value(Option<V> var1, V var2);

    public OptionState$Builder values(OptionState var1);

    public OptionState$Builder values(ValueSource var1);

    public OptionState build();
}

