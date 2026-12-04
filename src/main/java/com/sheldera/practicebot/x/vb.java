/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

enum vb {
    MAIN("template_editor_main", 54, "\u00a78\u00a7lTemplate Editor"),
    BEHAVIOR("template_editor_behavior", 45, "\u00a78\u00a7lTemplate Behavior"),
    COMBAT("template_editor_combat", 45, "\u00a78\u00a7lTemplate Combat"),
    INVENTORY("template_editor_inventory", 54, "\u00a78\u00a7lTemplate Inventory"),
    CPVP("template_editor_cpvp", 45, "\u00a78\u00a7lTemplate CPvP"),
    MACE("template_editor_mace", 54, "\u00a78\u00a7lTemplate Mace"),
    CART("template_editor_cart", 54, "\u00a78\u00a7lTemplate Cart"),
    UHC("template_editor_uhc", 54, "\u00a78\u00a7lTemplate UHC");

    final String guiId;
    final int defaultSize;
    final String defaultTitle;

    private vb(String string2, int n3, String string3) {
        this.guiId = string2;
        this.defaultSize = n3;
        this.defaultTitle = string3;
    }
}

