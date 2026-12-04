/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.text.TextReplacementConfig$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementConfigImpl$Builder;
import nexus.libs.kyori.adventure.util.Buildable;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;

public interface TextReplacementConfig
extends Buildable<TextReplacementConfig, TextReplacementConfig$Builder>,
Examinable {
    @NotNull
    public static TextReplacementConfig$Builder builder() {
        return new TextReplacementConfigImpl$Builder();
    }

    @NotNull
    public Pattern matchPattern();
}

