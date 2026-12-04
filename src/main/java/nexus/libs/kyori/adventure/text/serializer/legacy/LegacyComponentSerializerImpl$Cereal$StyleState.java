/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.EnumSet;
import java.util.Set;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal;
import nexus.libs.kyori.adventure.text.serializer.legacy.Reset;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LegacyComponentSerializerImpl$Cereal$StyleState {
    @Nullable
    private TextColor color;
    private final Set<TextDecoration> decorations = EnumSet.noneOf(TextDecoration.class);
    private boolean needsReset;
    final /* synthetic */ LegacyComponentSerializerImpl$Cereal this$1;

    LegacyComponentSerializerImpl$Cereal$StyleState(LegacyComponentSerializerImpl$Cereal cereal) {
        this.this$1 = cereal;
    }

    void set(@NotNull LegacyComponentSerializerImpl$Cereal$StyleState legacyComponentSerializerImpl$Cereal$StyleState) {
        this.color = legacyComponentSerializerImpl$Cereal$StyleState.color;
        this.decorations.clear();
        this.decorations.addAll(legacyComponentSerializerImpl$Cereal$StyleState.decorations);
    }

    public void clear() {
        this.color = null;
        this.decorations.clear();
    }

    void apply(@NotNull Style style) {
        TextColor textColor = style.color();
        if (textColor != null) {
            this.color = textColor;
        }
        int n2 = LegacyComponentSerializerImpl.access$500().length;
        block4: for (int i2 = 0; i2 < n2; ++i2) {
            TextDecoration textDecoration = LegacyComponentSerializerImpl.access$500()[i2];
            switch (style.decoration(textDecoration)) {
                case TRUE: {
                    this.decorations.add(textDecoration);
                    continue block4;
                }
                case FALSE: {
                    if (!this.decorations.remove(textDecoration)) continue block4;
                    this.needsReset = true;
                    continue block4;
                }
            }
        }
    }

    void applyFormat() {
        boolean bl2;
        boolean bl3 = bl2 = this.color != LegacyComponentSerializerImpl$Cereal.access$600((LegacyComponentSerializerImpl$Cereal)this.this$1).color;
        if (this.needsReset) {
            if (!bl2) {
                this.this$1.append(Reset.INSTANCE);
            }
            this.needsReset = false;
        }
        if (bl2 || LegacyComponentSerializerImpl$Cereal.access$700(this.this$1) == Reset.INSTANCE) {
            this.applyFullFormat();
            return;
        }
        if (!this.decorations.containsAll(LegacyComponentSerializerImpl$Cereal.access$600((LegacyComponentSerializerImpl$Cereal)this.this$1).decorations)) {
            this.applyFullFormat();
            return;
        }
        for (TextDecoration textDecoration : this.decorations) {
            if (!LegacyComponentSerializerImpl$Cereal.access$600((LegacyComponentSerializerImpl$Cereal)this.this$1).decorations.add(textDecoration)) continue;
            this.this$1.append(textDecoration);
        }
    }

    private void applyFullFormat() {
        if (this.color != null) {
            this.this$1.append(this.color);
        } else {
            this.this$1.append(Reset.INSTANCE);
        }
        LegacyComponentSerializerImpl$Cereal.access$600((LegacyComponentSerializerImpl$Cereal)this.this$1).color = this.color;
        for (TextDecoration textDecoration : this.decorations) {
            this.this$1.append(textDecoration);
        }
        LegacyComponentSerializerImpl$Cereal.access$600((LegacyComponentSerializerImpl$Cereal)this.this$1).decorations.clear();
        LegacyComponentSerializerImpl$Cereal.access$600((LegacyComponentSerializerImpl$Cereal)this.this$1).decorations.addAll(this.decorations);
    }
}

