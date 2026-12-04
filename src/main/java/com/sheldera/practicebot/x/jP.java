/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.practicebot.x.jO;
import java.util.function.Consumer;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public interface jP {
    public boolean f(HumanEntity var1);

    public InventoryMenuPage a(jO var1, Consumer<jO> var2);

    public ItemStack a(jO var1);

    public boolean b(jO var1);
}

