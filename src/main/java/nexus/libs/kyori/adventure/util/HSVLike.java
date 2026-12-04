/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.util;

import java.util.stream.Stream;
import nexus.libs.kyori.adventure.util.HSVLikeImpl;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

public interface HSVLike
extends Examinable {
    @NotNull
    public static HSVLike hsvLike(float f2, float f3, float f4) {
        return new HSVLikeImpl(f2, f3, f4);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static HSVLike of(float f2, float f3, float f4) {
        return new HSVLikeImpl(f2, f3, f4);
    }

    @NotNull
    public static HSVLike fromRGB(int n2, int n3, int n4) {
        float f2 = (float)n2 / 255.0f;
        float f3 = (float)n3 / 255.0f;
        float f4 = (float)n4 / 255.0f;
        float f5 = Math.min(f2, Math.min(f3, f4));
        float f6 = Math.max(f2, Math.max(f3, f4));
        float f7 = f6 - f5;
        float f8 = f6 != 0.0f ? f7 / f6 : 0.0f;
        if (f8 == 0.0f) {
            return new HSVLikeImpl(0.0f, f8, f6);
        }
        float f9 = f2 == f6 ? (f3 - f4) / f7 : (f3 == f6 ? 2.0f + (f4 - f2) / f7 : 4.0f + (f2 - f3) / f7);
        if ((f9 *= 60.0f) < 0.0f) {
            f9 += 360.0f;
        }
        return new HSVLikeImpl(f9 / 360.0f, f8, f6);
    }

    public float h();

    public float s();

    public float v();

    @Override
    @NotNull
    default public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("h", this.h()), ExaminableProperty.of("s", this.s()), ExaminableProperty.of("v", this.v()));
    }
}

