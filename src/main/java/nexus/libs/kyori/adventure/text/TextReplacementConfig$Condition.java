/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.regex.MatchResult;
import nexus.libs.kyori.adventure.text.PatternReplacementResult;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface TextReplacementConfig$Condition {
    @NotNull
    public PatternReplacementResult shouldReplace(@NotNull MatchResult var1, int var2, int var3);
}

