/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.Bukkit
 *  org.bukkit.Keyed
 *  org.bukkit.NamespacedKey
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.command;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.Arg;
import com.sheldera.nexusnpc.api.command.Arg$CompletionsProvider;
import com.sheldera.nexusnpc.api.command.Arg$CompletionsProvider$Identity;
import com.sheldera.nexusnpc.api.command.Arg$FlagValidator;
import com.sheldera.nexusnpc.api.command.Arg$FlagValidator$Identity;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Injector;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;

class CommandManager$InjectedCommandArgument {
    private final String[] axI;
    private Arg$CompletionsProvider axJ;
    private final String axK;
    private int index = -1;
    private final String[] axL;
    final Class<?> axM;
    private String tY;
    Arg$FlagValidator<?> axN;
    private static final /* synthetic */ String axO;
    private static final /* synthetic */ String axP;

    public CommandManager$InjectedCommandArgument(Injector injector, Class<?> clazz, Arg arg) {
        this.axM = clazz;
        this.axL = new String[0];
        this.index = arg.value();
        this.axI = arg.ki();
        String string = this.axK = arg.kk().isEmpty() ? null : arg.kk();
        if (arg.kl() != Arg$FlagValidator$Identity.class) {
            this.axN = (Arg$FlagValidator)injector.a(arg.kl());
        }
        if (arg.kj() != Arg$CompletionsProvider$Identity.class) {
            this.axJ = (Arg$CompletionsProvider)injector.a(arg.kj());
        }
    }

    public CommandManager$InjectedCommandArgument(Injector injector, Class<?> clazz, Flag flag) {
        this.axM = clazz;
        this.axL = flag.kL();
        for (int i2 = 0; i2 < this.axL.length; ++i2) {
            this.axL[i2] = this.axL[i2].toLowerCase(Locale.ROOT);
        }
        this.tY = flag.fO().isEmpty() ? null : flag.fO();
        this.axI = flag.ki();
        String string = this.axK = flag.kk().isEmpty() ? null : flag.kk();
        if (flag.kl() != Arg$FlagValidator$Identity.class) {
            this.axN = (Arg$FlagValidator)injector.a(flag.kl());
        }
        if (flag.kj() != Arg$CompletionsProvider$Identity.class) {
            this.axJ = (Arg$CompletionsProvider)injector.a(flag.kj());
        }
    }

    public Object a(CommandContext commandContext) {
        if (this.axL.length > 0) {
            String string = this.axL[0];
            String string2 = commandContext.k(string, this.axK);
            if (string2 == null && this.axL.length > 1 && !this.axL[1].isEmpty()) {
                string2 = commandContext.k(this.axL[1], this.axK);
            }
            return string2;
        }
        return commandContext.getString(this.index, this.axK);
    }

    Collection<String> a(CommandContext commandContext, CommandSender commandSender) {
        if (this.tY != null && !commandSender.hasPermission(this.tY)) {
            return Collections.emptyList();
        }
        if (this.axJ != null) {
            return this.axJ.a(commandContext, commandSender, NexusCoreAPI.if().l(commandSender));
        }
        if (this.axI.length > 0) {
            return Arrays.asList(this.axI);
        }
        if (SpigotUtil.z(this.axM)) {
            return Bukkit.getRegistry(this.axM).stream().map(Keyed::getKey).map(NamespacedKey::getKey).collect(Collectors.toList());
        }
        if (Enum.class.isAssignableFrom(this.axM)) {
            Enum[] enumArray = (Enum[])this.axM.getEnumConstants();
            return Lists.transform(Arrays.asList(enumArray), Enum::name);
        }
        if (this.axM == Boolean.TYPE || this.axM == Boolean.class) {
            return Arrays.asList(axO, axP);
        }
        return Collections.emptyList();
    }

    public Optional<String> kK() {
        return this.axL.length == 0 ? Optional.empty() : Optional.of(this.axL[0]);
    }

    public boolean H(int n2) {
        return this.index == n2;
    }

    public boolean c0(String string) {
        return this.axL.length > 0 && (this.axL[0].equalsIgnoreCase(string) || this.axL.length > 1 && this.axL[1].equalsIgnoreCase(string));
    }

    static {
        axO = nL.h("toZGTQ==", 898185622);
        axP = nL.h("/4DKaAM=", 393359997);
    }
}

