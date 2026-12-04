/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.command;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.command.Arg$CompletionsProvider;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

public class Arg$CompletionsProvider$OptionalKeyedCompletions
implements Arg$CompletionsProvider {
    private Collection<String> awj = Collections.emptyList();

    public Arg$CompletionsProvider$OptionalKeyedCompletions(String string) {
        try {
            Class<?> clazz = Class.forName(string);
            if (SpigotUtil.z(clazz)) {
                Class<?> clazz2 = clazz;
                this.awj = Bukkit.getRegistry(clazz2).stream().map(keyed -> keyed.getKey().getKey()).collect(Collectors.toList());
            } else {
                Class<?> clazz3 = clazz;
                if (clazz3.getEnumConstants() != null) {
                    this.awj = Lists.transform(Arrays.asList((Enum[])clazz3.getEnumConstants()), Enum::name);
                }
            }
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
    }

    @Override
    public Collection<String> a(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        return this.awj;
    }
}

