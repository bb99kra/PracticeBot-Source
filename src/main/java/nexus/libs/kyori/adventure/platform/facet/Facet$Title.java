/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.time.Duration;
import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Facet$Title<V, M, C, T>
extends Facet$Message<V, M> {
    public static final int PROTOCOL_ACTION_BAR = 310;
    public static final long MAX_SECONDS = 0x666666666666666L;

    @NotNull
    public C createTitleCollection();

    public void contributeTitle(@NotNull C var1, @NotNull M var2);

    public void contributeSubtitle(@NotNull C var1, @NotNull M var2);

    public void contributeTimes(@NotNull C var1, int var2, int var3, int var4);

    @Nullable
    public T completeTitle(@NotNull C var1);

    public void showTitle(@NotNull V var1, @NotNull T var2);

    public void clearTitle(@NotNull V var1);

    public void resetTitle(@NotNull V var1);

    default public int toTicks(@Nullable Duration duration) {
        if (duration == null || duration.isNegative()) {
            return -1;
        }
        if (duration.getSeconds() > 0x666666666666666L) {
            return Integer.MAX_VALUE;
        }
        return (int)(duration.getSeconds() * 20L + (long)(duration.getNano() / 50000000));
    }
}

