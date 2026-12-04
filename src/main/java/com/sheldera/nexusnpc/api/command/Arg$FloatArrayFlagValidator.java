/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.command;

import com.google.common.base.Splitter;
import com.sheldera.nexusnpc.api.command.Arg$FlagValidator;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.command.CommandSender;

public class Arg$FloatArrayFlagValidator
implements Arg$FlagValidator<float[]> {
    public float[] c(CommandContext commandContext, CommandSender commandSender, NPC nPC, String string2) {
        List list = Splitter.on((char)',').splitToStream((CharSequence)string2).map(string -> Float.valueOf(Float.parseFloat(string))).collect(Collectors.toList());
        float[] fArray = new float[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            fArray[i2] = ((Float)list.get(i2)).floatValue();
        }
        return fArray;
    }

    @Override
    public /* synthetic */ Object a(CommandContext commandContext, CommandSender commandSender, NPC nPC, String string) {
        return this.c(commandContext, commandSender, nPC, string);
    }
}

