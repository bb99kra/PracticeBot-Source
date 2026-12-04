/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.ItemStorage;
import org.bukkit.inventory.ItemStack;

public class ItemStackPersister
implements Persister<ItemStack> {
    public ItemStack j(DataKey dataKey) {
        return ItemStorage.u(dataKey);
    }

    @Override
    public void a(ItemStack itemStack, DataKey dataKey) {
        ItemStorage.a(dataKey, itemStack);
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.j(dataKey);
    }
}

