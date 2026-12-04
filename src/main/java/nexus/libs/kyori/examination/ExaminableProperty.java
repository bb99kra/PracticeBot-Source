/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.examination;

import nexus.libs.kyori.examination.ExaminableProperty$1;
import nexus.libs.kyori.examination.ExaminableProperty$10;
import nexus.libs.kyori.examination.ExaminableProperty$11;
import nexus.libs.kyori.examination.ExaminableProperty$12;
import nexus.libs.kyori.examination.ExaminableProperty$13;
import nexus.libs.kyori.examination.ExaminableProperty$14;
import nexus.libs.kyori.examination.ExaminableProperty$15;
import nexus.libs.kyori.examination.ExaminableProperty$16;
import nexus.libs.kyori.examination.ExaminableProperty$17;
import nexus.libs.kyori.examination.ExaminableProperty$18;
import nexus.libs.kyori.examination.ExaminableProperty$2;
import nexus.libs.kyori.examination.ExaminableProperty$3;
import nexus.libs.kyori.examination.ExaminableProperty$4;
import nexus.libs.kyori.examination.ExaminableProperty$5;
import nexus.libs.kyori.examination.ExaminableProperty$6;
import nexus.libs.kyori.examination.ExaminableProperty$7;
import nexus.libs.kyori.examination.ExaminableProperty$8;
import nexus.libs.kyori.examination.ExaminableProperty$9;
import nexus.libs.kyori.examination.Examiner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ExaminableProperty {
    private ExaminableProperty() {
    }

    @NotNull
    public abstract String name();

    @NotNull
    public abstract <R> R examine(@NotNull Examiner<? extends R> var1);

    public String toString() {
        return "ExaminableProperty{" + this.name() + "}";
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, @Nullable Object object) {
        return new ExaminableProperty$1(string, object);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, @Nullable String string2) {
        return new ExaminableProperty$2(string, string2);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, boolean bl2) {
        return new ExaminableProperty$3(string, bl2);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, boolean[] blArray) {
        return new ExaminableProperty$4(string, blArray);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, byte by2) {
        return new ExaminableProperty$5(string, by2);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, byte[] byArray) {
        return new ExaminableProperty$6(string, byArray);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, char c2) {
        return new ExaminableProperty$7(string, c2);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, char[] cArray) {
        return new ExaminableProperty$8(string, cArray);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, double d2) {
        return new ExaminableProperty$9(string, d2);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, double[] dArray) {
        return new ExaminableProperty$10(string, dArray);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, float f2) {
        return new ExaminableProperty$11(string, f2);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, float[] fArray) {
        return new ExaminableProperty$12(string, fArray);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, int n2) {
        return new ExaminableProperty$13(string, n2);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, int[] nArray) {
        return new ExaminableProperty$14(string, nArray);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, long l2) {
        return new ExaminableProperty$15(string, l2);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, long[] lArray) {
        return new ExaminableProperty$16(string, lArray);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, short s2) {
        return new ExaminableProperty$17(string, s2);
    }

    @NotNull
    public static ExaminableProperty of(@NotNull String string, short[] sArray) {
        return new ExaminableProperty$18(string, sArray);
    }

    /* synthetic */ ExaminableProperty(ExaminableProperty$1 examinableProperty$1) {
        this();
    }
}

