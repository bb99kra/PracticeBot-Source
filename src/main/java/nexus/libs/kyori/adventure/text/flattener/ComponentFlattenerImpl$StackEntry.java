/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.flattener;

import nexus.libs.kyori.adventure.text.Component;

final class ComponentFlattenerImpl$StackEntry {
    final Component component;
    final int depth;
    final int stylesToPop;

    ComponentFlattenerImpl$StackEntry(Component component, int n2, int n3) {
        this.component = component;
        this.depth = n2;
        this.stylesToPop = n3;
    }
}

