/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.TemplateWorkspace;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$ShortTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$TemplateParser;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.BehaviorTrait;
import com.sheldera.practicebot.x.nL;
import java.io.File;

public class ih
implements TraitTemplateParser {
    private static final /* synthetic */ String bnd;
    private static final /* synthetic */ String bne;
    private static final /* synthetic */ String bnf;
    private static final /* synthetic */ String bng;

    @Override
    public TraitTemplateParser$ShortTemplateParser oc() {
        return (traitTemplateParser$TraitParserContext, commandContext) -> {
            if (commandContext.ky() < 2) {
                return null;
            }
            String string = commandContext.E(1);
            return this.a(traitTemplateParser$TraitParserContext.aIi, traitTemplateParser$TraitParserContext.aIj, string);
        };
    }

    @Override
    public TraitTemplateParser$TemplateParser od() {
        return (traitTemplateParser$TraitParserContext, dataKey) -> {
            BehaviorTrait behaviorTrait = traitTemplateParser$TraitParserContext.aIi.l(BehaviorTrait.class);
            behaviorTrait.applyBehaviorsFromKey(dataKey.z1(bng));
            return null;
        };
    }

    private BehaviorTrait a(NPC nPC, TemplateWorkspace templateWorkspace, String string) {
        File file;
        File file2 = file = templateWorkspace != null ? templateWorkspace.v0(string) : null;
        if (file == null) {
            file = new File(NexusCoreAPI.ie(), bnd + string);
        }
        if (!file.exists()) {
            Messaging.f(bne, string);
            return null;
        }
        BehaviorTrait behaviorTrait = nPC.l(BehaviorTrait.class);
        if (!behaviorTrait.applyBehaviorsFromFile(file)) {
            Messaging.f(bnf, string);
        }
        return null;
    }

    static {
        bnd = nL.h("khx0R7CLWywAkA==", 617924781);
        bne = nL.h("mxu34L2HzLmuDxUCGvVbGqOX0ELDzL0=", 1884157434);
        bnf = nL.h("ZOw7WN7y/ndrDuFtOD24gdp3hyDl3jYya+vD2pKm+DtW", 443639189);
        bng = nL.h("YvGqDA==", -943067663);
    }
}

