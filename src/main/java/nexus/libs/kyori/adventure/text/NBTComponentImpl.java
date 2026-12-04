/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.AbstractComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.NBTComponent;
import nexus.libs.kyori.adventure.text.NBTComponentBuilder;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

abstract class NBTComponentImpl<C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>>
extends AbstractComponent
implements NBTComponent<C, B> {
    static final boolean INTERPRET_DEFAULT = false;
    final String nbtPath;
    final boolean interpret;
    @Nullable
    final Component separator;

    NBTComponentImpl(@NotNull List<Component> list, @NotNull Style style, String string, boolean bl2, @Nullable Component component) {
        super(list, style);
        this.nbtPath = string;
        this.interpret = bl2;
        this.separator = component;
    }

    @Override
    @NotNull
    public String nbtPath() {
        return this.nbtPath;
    }

    @Override
    public boolean interpret() {
        return this.interpret;
    }

    @Override
    @NotNull
    public abstract B toBuilder();

    @Override
    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof NBTComponent)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        NBTComponent nBTComponent = (NBTComponent)object;
        return Objects.equals(this.nbtPath, nBTComponent.nbtPath()) && this.interpret == nBTComponent.interpret() && Objects.equals(this.separator, nBTComponent.separator());
    }

    @Override
    public int hashCode() {
        int n2 = super.hashCode();
        n2 = 31 * n2 + this.nbtPath.hashCode();
        n2 = 31 * n2 + Boolean.hashCode(this.interpret);
        n2 = 31 * n2 + Objects.hashCode(this.separator);
        return n2;
    }
}

