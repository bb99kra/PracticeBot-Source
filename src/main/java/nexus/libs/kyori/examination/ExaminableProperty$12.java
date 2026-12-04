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

class ExaminableProperty$12
extends ExaminableProperty {
    final /* synthetic */ String val$name;
    final /* synthetic */ float[] val$value;

    ExaminableProperty$12(String string, float[] fArray) {
        this.val$name = string;
        this.val$value = fArray;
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

