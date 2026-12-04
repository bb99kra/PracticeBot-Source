/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.Arrays;
import nexus.libs.kyori.adventure.nbt.TagStringIO;
import org.jetbrains.annotations.NotNull;

public class TagStringIO$Builder {
    private boolean acceptLegacy = true;
    private boolean emitLegacy = false;
    private boolean acceptHeterogeneousLists = false;
    private boolean emitHeterogeneousLists = false;
    private String indent = "";

    TagStringIO$Builder() {
    }

    @NotNull
    public TagStringIO$Builder indent(int n2) {
        if (n2 == 0) {
            this.indent = "";
        } else if (!this.indent.isEmpty() && this.indent.charAt(0) != ' ' || n2 != this.indent.length()) {
            char[] cArray = new char[n2];
            Arrays.fill(cArray, ' ');
            this.indent = String.copyValueOf(cArray);
        }
        return this;
    }

    @NotNull
    public TagStringIO$Builder indentTab(int n2) {
        if (n2 == 0) {
            this.indent = "";
        } else if (!this.indent.isEmpty() && this.indent.charAt(0) != '\t' || n2 != this.indent.length()) {
            char[] cArray = new char[n2];
            Arrays.fill(cArray, '\t');
            this.indent = String.copyValueOf(cArray);
        }
        return this;
    }

    @NotNull
    public TagStringIO$Builder acceptLegacy(boolean bl2) {
        this.acceptLegacy = bl2;
        return this;
    }

    @NotNull
    public TagStringIO$Builder emitLegacy(boolean bl2) {
        this.emitLegacy = bl2;
        return this;
    }

    @NotNull
    public TagStringIO$Builder acceptHeterogeneousLists(boolean bl2) {
        this.acceptHeterogeneousLists = bl2;
        return this;
    }

    @NotNull
    public TagStringIO$Builder emitHeterogeneousLists(boolean bl2) {
        this.emitHeterogeneousLists = bl2;
        return this;
    }

    @NotNull
    public TagStringIO build() {
        return new TagStringIO(this, null);
    }

    static /* synthetic */ boolean access$000(TagStringIO$Builder tagStringIO$Builder) {
        return tagStringIO$Builder.acceptLegacy;
    }

    static /* synthetic */ boolean access$100(TagStringIO$Builder tagStringIO$Builder) {
        return tagStringIO$Builder.emitLegacy;
    }

    static /* synthetic */ boolean access$200(TagStringIO$Builder tagStringIO$Builder) {
        return tagStringIO$Builder.acceptHeterogeneousLists;
    }

    static /* synthetic */ boolean access$300(TagStringIO$Builder tagStringIO$Builder) {
        return tagStringIO$Builder.emitHeterogeneousLists;
    }

    static /* synthetic */ String access$400(TagStringIO$Builder tagStringIO$Builder) {
        return tagStringIO$Builder.indent;
    }
}

