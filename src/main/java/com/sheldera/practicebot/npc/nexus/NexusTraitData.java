/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.uq;

final class NexusTraitData
implements uq {
    private final DataKey delegate;

    NexusTraitData(DataKey dataKey) {
        this.delegate = dataKey;
    }

    @Override
    public boolean getBoolean(String string, boolean bl2) {
        return this.delegate.getBoolean(string, bl2);
    }

    @Override
    public double getDouble(String string, double d2) {
        return this.delegate.getDouble(string, d2);
    }

    @Override
    public int getInt(String string, int n2) {
        return this.delegate.getInt(string, n2);
    }

    @Override
    public long getLong(String string, long l2) {
        return this.delegate.getLong(string, l2);
    }

    @Override
    public String getString(String string) {
        return this.delegate.getString(string);
    }

    @Override
    public String getString(String string, String string2) {
        return this.delegate.getString(string, string2);
    }

    @Override
    public void setBoolean(String string, boolean bl2) {
        this.delegate.setBoolean(string, bl2);
    }

    @Override
    public void setDouble(String string, double d2) {
        this.delegate.setDouble(string, d2);
    }

    @Override
    public void setInt(String string, int n2) {
        this.delegate.setInt(string, n2);
    }

    @Override
    public void setLong(String string, long l2) {
        this.delegate.setLong(string, l2);
    }

    @Override
    public void setString(String string, String string2) {
        this.delegate.setString(string, string2);
    }
}

