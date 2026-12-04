/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.Arrays;
import nexus.libs.kyori.adventure.text.flattener.FlattenerListener;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.TextFormat;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$1;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal$StyleState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LegacyComponentSerializerImpl$Cereal
implements FlattenerListener {
    private final StringBuilder sb = new StringBuilder();
    private final LegacyComponentSerializerImpl$Cereal$StyleState style = new LegacyComponentSerializerImpl$Cereal$StyleState(this);
    @Nullable
    private TextFormat lastWritten;
    private LegacyComponentSerializerImpl$Cereal$StyleState[] styles = new LegacyComponentSerializerImpl$Cereal$StyleState[8];
    private int head = -1;
    final /* synthetic */ LegacyComponentSerializerImpl this$0;

    private LegacyComponentSerializerImpl$Cereal(LegacyComponentSerializerImpl legacyComponentSerializerImpl) {
        this.this$0 = legacyComponentSerializerImpl;
    }

    @Override
    public void pushStyle(@NotNull Style style) {
        LegacyComponentSerializerImpl$Cereal$StyleState legacyComponentSerializerImpl$Cereal$StyleState;
        int n2;
        if ((n2 = ++this.head) >= this.styles.length) {
            this.styles = Arrays.copyOf(this.styles, this.styles.length * 2);
        }
        if ((legacyComponentSerializerImpl$Cereal$StyleState = this.styles[n2]) == null) {
            this.styles[n2] = legacyComponentSerializerImpl$Cereal$StyleState = new LegacyComponentSerializerImpl$Cereal$StyleState(this);
        }
        if (n2 > 0) {
            legacyComponentSerializerImpl$Cereal$StyleState.set(this.styles[n2 - 1]);
        } else {
            legacyComponentSerializerImpl$Cereal$StyleState.clear();
        }
        legacyComponentSerializerImpl$Cereal$StyleState.apply(style);
    }

    @Override
    public void component(@NotNull String string) {
        if (!string.isEmpty()) {
            if (this.head < 0) {
                throw new IllegalStateException("No style has been pushed!");
            }
            this.styles[this.head].applyFormat();
            this.sb.append(string);
        }
    }

    @Override
    public void popStyle(@NotNull Style style) {
        if (this.head-- < 0) {
            throw new IllegalStateException("Tried to pop beyond what was pushed!");
        }
    }

    void append(@NotNull TextFormat textFormat) {
        if (this.lastWritten != textFormat) {
            String string = LegacyComponentSerializerImpl.access$300(this.this$0, textFormat);
            if (string == null) {
                return;
            }
            this.sb.append(LegacyComponentSerializerImpl.access$400(this.this$0)).append(string);
        }
        this.lastWritten = textFormat;
    }

    public String toString() {
        return this.sb.toString();
    }

    /* synthetic */ LegacyComponentSerializerImpl$Cereal(LegacyComponentSerializerImpl legacyComponentSerializerImpl, LegacyComponentSerializerImpl$1 legacyComponentSerializerImpl$1) {
        this(legacyComponentSerializerImpl);
    }

    static /* synthetic */ LegacyComponentSerializerImpl$Cereal$StyleState access$600(LegacyComponentSerializerImpl$Cereal legacyComponentSerializerImpl$Cereal) {
        return legacyComponentSerializerImpl$Cereal.style;
    }

    static /* synthetic */ TextFormat access$700(LegacyComponentSerializerImpl$Cereal legacyComponentSerializerImpl$Cereal) {
        return legacyComponentSerializerImpl$Cereal.lastWritten;
    }
}

