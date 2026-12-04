/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Collections2
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.command;

import com.google.common.collect.Collections2;
import com.sheldera.nexusnpc.api.command.Arg;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.CommandManager;
import com.sheldera.nexusnpc.api.command.CommandManager$CommandHandler;
import com.sheldera.nexusnpc.api.command.CommandManager$InjectedCommandArgument;
import com.sheldera.nexusnpc.api.command.Flag;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.bukkit.command.CommandSender;

public class CommandManager$CommandInfo {
    List<Annotation> axA = new ArrayList<Annotation>();
    final Command axB;
    final CommandManager$CommandHandler axC;
    public Object axD;
    final Map<Integer, CommandManager$InjectedCommandArgument> axE = new HashMap<Integer, CommandManager$InjectedCommandArgument>();
    public boolean axF;
    private Collection<String> axG;
    final /* synthetic */ CommandManager axH;

    public CommandManager$CommandInfo(CommandManager commandManager, Command command, CommandManager$CommandHandler commandManager$CommandHandler) {
        this.axH = commandManager;
        this.axB = command;
        this.axC = commandManager$CommandHandler;
    }

    public void a(int n2, Class<?> clazz, Arg arg) {
        this.axE.put(n2, new CommandManager$InjectedCommandArgument(this.axH.awM, clazz, arg));
    }

    public void a(int n2, Class<?> clazz, Flag flag) {
        this.axE.put(n2, new CommandManager$InjectedCommandArgument(this.axH.awM, clazz, flag));
    }

    private Collection<String> kH() {
        this.axG = new HashSet<String>();
        for (CommandManager$InjectedCommandArgument commandManager$InjectedCommandArgument : this.axE.values()) {
            commandManager$InjectedCommandArgument.kK().ifPresent(string -> this.axG.add((String)string));
        }
        this.axG.addAll(Arrays.asList(this.axB.kw()));
        return this.axG;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        CommandManager$CommandInfo commandManager$CommandInfo = (CommandManager$CommandInfo)object;
        return Objects.equals(this.axB, commandManager$CommandInfo.axB);
    }

    public Collection<? extends String> a(CommandContext commandContext, CommandSender commandSender, int n2) {
        ArrayList arrayList = new ArrayList();
        for (CommandManager$InjectedCommandArgument commandManager$InjectedCommandArgument : this.axE.values()) {
            if (!commandManager$InjectedCommandArgument.H(n2)) continue;
            String string = n2 < commandContext.ky() ? commandContext.getString(n2) : "";
            arrayList.addAll(Collections2.filter(commandManager$InjectedCommandArgument.a(commandContext, commandSender), string2 -> string.isEmpty() || string2.toLowerCase().startsWith(string.toLowerCase())));
        }
        return arrayList;
    }

    public Command kI() {
        return this.axB;
    }

    public Collection<String> a(CommandContext commandContext, CommandSender commandSender, String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (CommandManager$InjectedCommandArgument commandManager$InjectedCommandArgument : this.axE.values()) {
            if (!commandManager$InjectedCommandArgument.c0(string)) continue;
            String string3 = commandContext.k(string, "");
            arrayList.addAll(Collections2.filter(commandManager$InjectedCommandArgument.a(commandContext, commandSender), string2 -> string3.isEmpty() || string2.toLowerCase().startsWith(string3.toLowerCase())));
        }
        return arrayList;
    }

    public int hashCode() {
        return 31 + (this.axB == null ? 0 : this.axB.hashCode());
    }

    public Collection<String> kJ() {
        return this.axG == null ? this.kH() : this.axG;
    }
}

