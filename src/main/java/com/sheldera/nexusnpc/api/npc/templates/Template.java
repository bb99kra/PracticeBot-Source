/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  org.bukkit.NamespacedKey
 */
package com.sheldera.nexusnpc.api.npc.templates;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCDamageEvent;
import com.sheldera.nexusnpc.api.event.NPCDeathEvent;
import com.sheldera.nexusnpc.api.event.NPCLeftClickEvent;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.CommandEventAction;
import com.sheldera.nexusnpc.api.npc.templates.CommandListExecutor;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry$TemplateErrorReporter;
import com.sheldera.nexusnpc.api.npc.templates.TemplateWorkspace;
import com.sheldera.nexusnpc.api.npc.templates.TraitLoaderAction;
import com.sheldera.nexusnpc.api.npc.templates.YamlReplacementAction;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.bukkit.NamespacedKey;

public class Template {
    private final List<Consumer<NPC>> aFS = new ArrayList<Consumer<NPC>>();
    private final NamespacedKey aFT;
    private static final /* synthetic */ String aFU;
    private static final /* synthetic */ String aFV;
    private static final /* synthetic */ String aFW;
    private static final /* synthetic */ String aFX;
    private static final /* synthetic */ String aFY;
    private static final /* synthetic */ String aFZ;
    private static final /* synthetic */ String aGa;
    private static final /* synthetic */ String aGb;
    private static final /* synthetic */ String aGc;

    private Template(NamespacedKey namespacedKey) {
        this.aFT = namespacedKey;
    }

    private void c(Consumer<NPC> consumer) {
        this.aFS.add(consumer);
    }

    public void al(NPC nPC) {
        boolean bl2 = nPC.nv();
        if (bl2) {
            nPC.a(DespawnReason.PENDING_RESPAWN);
        }
        for (Consumer<NPC> consumer : this.aFS) {
            consumer.accept(nPC);
        }
        if (bl2) {
            nPC.i(nPC.nr());
        }
    }

    public NamespacedKey nC() {
        return this.aFT;
    }

    public static Template a(TemplateRegistry.TemplateErrorReporter templateErrorReporter, TemplateWorkspace templateWorkspace, NamespacedKey namespacedKey, DataKey dataKey) {
        Template template = new Template(namespacedKey);
        if (dataKey.A(aFU)) {
            template.c(PersistenceLoader.a(YamlReplacementAction.class, dataKey.z1(aFU)));
        }
        if (dataKey.A(aFV)) {
            template.c(new TraitLoaderAction(templateErrorReporter, templateWorkspace, dataKey.z1(aFV)));
        }
        if (dataKey.A(aFW)) {
            Template.a(template, templateWorkspace, dataKey.z1(aFW));
        }
        return template;
    }

    private static void a(Template template, TemplateWorkspace templateWorkspace, DataKey dataKey2) {
        for (DataKey dataKey3 : dataKey2.om()) {
            ArrayList arrayList = Lists.newArrayList((Iterable)Iterables.transform(dataKey3.ok(), dataKey -> dataKey.getString("")));
            if (dataKey3.name().equals(aFX)) {
                template.c(new CommandEventAction(NPCSpawnEvent.class, new CommandListExecutor(arrayList)));
                continue;
            }
            if (dataKey3.name().equals(aFY)) {
                template.c(new CommandEventAction(NPCDeathEvent.class, new CommandListExecutor(arrayList)));
                continue;
            }
            if (dataKey3.name().equals(aFZ)) {
                template.c(new CommandEventAction(NPCDamageEvent.class, new CommandListExecutor(arrayList)));
                continue;
            }
            if (dataKey3.name().equals(aGa)) {
                template.c(new CommandEventAction(NPCLeftClickEvent.class, new CommandListExecutor(arrayList)));
                continue;
            }
            if (dataKey3.name().equals(aGb)) {
                template.c(new CommandEventAction(NPCRightClickEvent.class, new CommandListExecutor(arrayList)));
                continue;
            }
            if (!dataKey3.name().equals(aGc)) continue;
            CommandListExecutor commandListExecutor = new CommandListExecutor(arrayList);
            template.c(nPC -> commandListExecutor.ak((NPC)nPC));
        }
    }

    static {
        aFU = nL.h("QEDY5BQlOuHt/faJ", -1508401465);
        aFV = nL.h("uhljjsb0", 695275435);
        aFW = nL.h("3D1GabYStLk=", 428410428);
        aFX = nL.h("2VFhjNmkvoU=", -794729476);
        aFY = nL.h("mklgOvrRF4U=", -190737681);
        aFZ = nL.h("Z5qDFcA+aIk4", -40923370);
        aGa = nL.h("dSPpWqqQE/VWCgzZQQ==", 143737483);
        aGb = nL.h("/9sR685lKIN3mJC4XWQ=", -848029528);
        aGc = nL.h("+2l/5bfwP/v7/RpL2qzXeB4=", -231190969);
    }
}

