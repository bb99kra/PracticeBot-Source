/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 */
package nexus.libs.kyori.option;

import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.OptionSchema;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface OptionSchema$Mutable
extends OptionSchema {
    public Option<String> stringOption(String var1, String var2);

    public Option<Boolean> booleanOption(String var1, boolean var2);

    public Option<Integer> intOption(String var1, int var2);

    public Option<Double> doubleOption(String var1, double var2);

    public <E extends Enum<E>> Option<E> enumOption(String var1, Class<E> var2, E var3);

    public OptionSchema frozenView();
}

