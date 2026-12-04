/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.npc.templates;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry$TemplateErrorReporter;
import com.sheldera.nexusnpc.api.npc.templates.TemplateWorkspace;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$ShortTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$TemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$TraitParserContext;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

public class TraitLoaderAction
implements Consumer<NPC> {
    private final List<Function<NPC, Trait>> aGF = new ArrayList<Function<NPC, Trait>>();
    private static final /* synthetic */ String aGG;
    private static final /* synthetic */ String aGH;
    private static final /* synthetic */ String aGI;
    private static final /* synthetic */ String aGJ;

    public TraitLoaderAction(TemplateRegistry$TemplateErrorReporter templateRegistry$TemplateErrorReporter, TemplateWorkspace templateWorkspace, DataKey dataKey) {
        for (DataKey dataKey2 : dataKey.ok()) {
            Object object;
            Object object2;
            String string;
            if (dataKey2.oo()) {
                if (!dataKey2.A(aGG)) {
                    templateRegistry$TemplateErrorReporter.u1(dataKey2.ol() + aGH);
                    continue;
                }
                string = dataKey2.getString(aGG);
                object2 = NexusCoreAPI.iq().v1(string);
                if (object2 == null) {
                    templateRegistry$TemplateErrorReporter.u1(dataKey2.ol() + aGI + string);
                    continue;
                }
                object = object2.od();
                if (object == null) continue;
                this.aGF.add(arg_0 -> TraitLoaderAction.a((TraitTemplateParser$TemplateParser)object, templateWorkspace, dataKey2, arg_0));
                continue;
            }
            string = dataKey2.getString("").trim();
            object2 = string.split(aGJ);
            object = object2[0];
            TraitTemplateParser traitTemplateParser = NexusCoreAPI.iq().v1((String)object);
            if (traitTemplateParser == null) {
                templateRegistry$TemplateErrorReporter.u1(dataKey2.ol() + aGI + (String)object);
                continue;
            }
            TraitTemplateParser$ShortTemplateParser traitTemplateParser$ShortTemplateParser = traitTemplateParser.oc();
            if (traitTemplateParser$ShortTemplateParser == null) continue;
            CommandContext commandContext = new CommandContext((CommandSender)Bukkit.getConsoleSender(), (String[])object2);
            this.aGF.add(nPC -> (Trait)traitTemplateParser$ShortTemplateParser.apply(new TraitTemplateParser$TraitParserContext((NPC)nPC, templateWorkspace), commandContext));
        }
    }

    public void ak(NPC nPC) {
        for (Function<NPC, Trait> function : this.aGF) {
            Trait trait = function.apply(nPC);
            if (trait == null) continue;
            nPC.a(trait);
        }
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.ak((NPC)object);
    }

    private static /* synthetic */ Trait a(TraitTemplateParser$TemplateParser traitTemplateParser$TemplateParser, TemplateWorkspace templateWorkspace, DataKey dataKey, NPC nPC) {
        return (Trait)traitTemplateParser$TemplateParser.apply(new TraitTemplateParser$TraitParserContext(nPC, templateWorkspace), dataKey);
    }

    static {
        aGG = nL.h("M80rVQ==", -733552088);
        aGH = nL.h("lNTJ5A2kYML/2z2OZZQfyyhB9xM=", 895094680);
        aGI = nL.h("/WkGSXp5+YZblczTnpUWiQ==", 1979961226);
        aGJ = nL.h("jA==", -1003849133);
    }
}

