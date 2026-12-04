/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Color
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import org.bukkit.Color;

public class ColorPersister
implements Persister<Color> {
    public Color g(DataKey dataKey) {
        return dataKey.A("") ? Color.fromARGB((int)dataKey.getInt("")) : null;
    }

    @Override
    public void a(Color color, DataKey dataKey) {
        dataKey.setInt("", color.asARGB());
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.g(dataKey);
    }
}

