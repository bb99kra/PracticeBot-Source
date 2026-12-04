/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableSet;
import com.sheldera.nexusnpc.api.command.Arg$CompletionsProvider;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.practicebot.x.nL;
import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.bukkit.command.CommandSender;

public class iO
implements Arg$CompletionsProvider {
    private static final Set<String> boV;
    private static final /* synthetic */ String boW;
    private static final /* synthetic */ String boX;
    private static final /* synthetic */ String boY;
    private static final /* synthetic */ String boZ;

    @Override
    public Collection<String> a(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        if (commandContext.kG() > 1 && nPC != null && boV.contains(commandContext.getString(1).toLowerCase(Locale.ROOT))) {
            HologramTrait hologramTrait = nPC.l(HologramTrait.class);
            return IntStream.range(0, hologramTrait.getLines().size()).mapToObj(Integer::toString).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    static {
        boW = nL.h("ozXj", -860717453);
        boX = nL.h("cc9AaysS", 1682023050);
        boY = nL.h("Q9Wv4zJ5qvDV", -254191931);
        boZ = nL.h("h/XUevdRPSzXrjKQ", 1434486429);
        boV = ImmutableSet.of((Object)boW, (Object)boX, (Object)boY, (Object)boZ);
    }
}

