/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wi;
import com.sheldera.practicebot.x.wk;
import com.sheldera.practicebot.x.wn;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.Objects;
import org.bukkit.plugin.Plugin;

public class we
extends wi {
    private final wk dJU;

    public we(Plugin plugin) {
        this(plugin, "lib");
    }

    public we(Plugin plugin, String string) {
        super(new wn(Objects.requireNonNull(plugin, "plugin").getLogger()), plugin.getDataFolder().toPath(), string);
        this.dJU = new wk((URLClassLoader)plugin.getClass().getClassLoader(), this);
    }

    @Override
    protected void e(Path path) {
        this.dJU.e(path);
    }
}

