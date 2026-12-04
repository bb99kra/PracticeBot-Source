/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.practicebot.x.gw;
import org.bukkit.configuration.file.YamlConfiguration;

final class gy
extends gw {
    gy(String string2, Object object) {
    }

    @Override
    public void loadFromKey(YamlConfiguration yamlConfiguration) {
        this.value = yamlConfiguration.getStringList(this.path);
    }

    @Override
    protected void setAtKey(YamlConfiguration yamlConfiguration) {
        yamlConfiguration.set(this.path, (Object)Lists.newArrayList((Object[])new Object[]{this.value}));
        this.setComments(yamlConfiguration);
    }
}

