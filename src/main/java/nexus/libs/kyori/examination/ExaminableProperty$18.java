/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.examination;

import nexus.libs.kyori.examination.ExaminableProperty;
import nexus.libs.kyori.examination.Examiner;
import org.jetbrains.annotations.NotNull;

class ExaminableProperty$18
extends ExaminableProperty {
    final /* synthetic */ String val$name;
    final /* synthetic */ short[] val$value;

    ExaminableProperty$18(String string, short[] sArray) {
        this.val$name = string;
        this.val$value = sArray;
        super(null);
    }

    @Override
    @NotNull
    public String name() {
        return this.val$name;
    }

    @Override
    @NotNull
    public <R> R examine(@NotNull Examiner<? extends R> examiner) {
        return examiner.examine(this.val$value);
    }
}

