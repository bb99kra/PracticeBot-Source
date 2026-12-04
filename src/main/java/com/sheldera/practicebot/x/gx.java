/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.gw;
import org.bukkit.configuration.file.YamlConfiguration;

final class gx
extends gw {
    gx(String string2, Object object) {
    }

    @Override
    public void loadFromKey(YamlConfiguration yamlConfiguration) {
        this.value = yamlConfiguration.get(this.path);
    }

    @Override
    protected void setAtKey(YamlConfiguration yamlConfiguration) {
        yamlConfiguration.set(this.path, this.value);
        this.setComments(yamlConfiguration);
    }
}

