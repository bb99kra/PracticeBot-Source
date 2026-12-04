/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.RegisteredListener
 */
package com.sheldera.nexusnpc.api.npc.templates;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.CommandEventAction$1;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.RegisteredListener;

public class CommandEventAction
implements Consumer<NPC> {
    private final Set<UUID> aFE = Sets.newHashSet();
    private static MethodHandle aFF;
    private static final /* synthetic */ String aFG;
    private static final /* synthetic */ String aFH;
    private static final /* synthetic */ String aFI;

    public CommandEventAction(Class<? extends NPCEvent> clazz, Consumer<NPC> consumer) {
        try {
            HandlerList handlerList = (HandlerList)clazz.getMethod(aFG, new Class[0]).invoke(null, new Object[0]);
            handlerList.register(new RegisteredListener((Listener)new CommandEventAction$1(this), (listener, event) -> {
                try {
                    if (event.getClass() != clazz) {
                        return;
                    }
                    NPC nPC = aFF.invoke(event);
                    if (this.aFE.contains(nPC.iE())) {
                        consumer.accept(nPC);
                    }
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }, EventPriority.NORMAL, NexusCoreAPI.im(), true));
        }
        catch (Throwable throwable) {
            Messaging.f(aFH);
            throwable.printStackTrace();
        }
    }

    public void ak(NPC nPC) {
        this.aFE.add(nPC.iE());
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.ak((NPC)object);
    }

    static {
        aFG = nL.h("uPpvGsTcMZ0Jvv5PYnM=", -931737026);
        aFH = nL.h("Mz/2g43V1r6fi3THmE5YnqvY7H6OAZRxkIrtT1wG98o4KPN+ocSpAeo=", 620864875);
        aFI = nL.h("P9uYsLOb", 2144804657);
        aFF = null;
        try {
            aFF = MethodHandles.publicLookup().findVirtual(NPCEvent.class, aFI, MethodType.methodType(NPC.class));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

