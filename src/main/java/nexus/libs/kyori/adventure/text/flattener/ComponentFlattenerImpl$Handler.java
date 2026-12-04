/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.flattener;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl;
import nexus.libs.kyori.adventure.text.flattener.FlattenerListener;

@FunctionalInterface
interface ComponentFlattenerImpl$Handler {
    public void handle(ComponentFlattenerImpl var1, Component var2, FlattenerListener var3, int var4, int var5);
}

