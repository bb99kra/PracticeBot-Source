/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.BaseEncoding
 */
package com.sheldera.nexusnpc.api.persistence;

import com.google.common.io.BaseEncoding;
import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;

public class ComponentPersister
implements Persister<Component> {
    public Component h(DataKey dataKey) {
        String string = dataKey.getString("");
        return GsonComponentSerializer.gson().deserialize(new String(BaseEncoding.base64().decode((CharSequence)string)));
    }

    @Override
    public void a(Component component, DataKey dataKey) {
        String string = (String)GsonComponentSerializer.gson().serialize(component);
        dataKey.setString("", BaseEncoding.base64().encode(string.getBytes()));
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.h(dataKey);
    }
}

