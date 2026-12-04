/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.parser.node;

import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.ElementNode;
import nexus.libs.kyori.adventure.text.minimessage.tree.Node$Root;
import org.jetbrains.annotations.NotNull;

public final class RootNode
extends ElementNode
implements Node$Root {
    private final String beforePreprocessing;

    public RootNode(@NotNull String string, @NotNull String string2) {
        super(null, null, string);
        this.beforePreprocessing = string2;
    }

    @Override
    @NotNull
    public String input() {
        return this.beforePreprocessing;
    }
}

