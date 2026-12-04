/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.api.command;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.CommandAnnotationProcessor;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.RequirementMissingException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;

public class RequirementsProcessor
implements CommandAnnotationProcessor {
    private static final /* synthetic */ String aym;
    private static final /* synthetic */ String ayn;
    private static final /* synthetic */ String ayo;
    private static final /* synthetic */ String ayp;
    private static final /* synthetic */ String ayq;
    private static final /* synthetic */ String ayr;
    private static final /* synthetic */ String ays;
    private static final /* synthetic */ String ayt;
    private static final /* synthetic */ String ayu;
    private static final /* synthetic */ String ayv;

    @Override
    public Class<? extends Annotation> kx() {
        return Requirements.class;
    }

    @Override
    public void a(CommandSender commandSender, CommandContext commandContext, Annotation annotation, Object[] objectArray) {
        Requirements requirements = (Requirements)annotation;
        NPC nPC = objectArray.length >= 3 && objectArray[2] instanceof NPC ? (NPC)objectArray[2] : null;
        boolean bl2 = (commandContext.bz(aym) || commandContext.bz(ayn)) && commandSender.hasPermission(ayo);
        String string = Messaging.c(ayp, new Object[0]);
        if (bl2) {
            nPC = commandContext.bz(aym) ? NexusCoreAPI.il().o(UUID.fromString(commandContext.bv(aym))) : NexusCoreAPI.il().N(commandContext.bx(ayn));
            if (objectArray.length >= 3) {
                objectArray[2] = nPC;
            }
            if (nPC == null) {
                string = string + ' ' + Messaging.c(ayq, commandContext.k(ayn, commandContext.bv(aym)));
            }
        }
        if (requirements.kQ() && nPC == null) {
            throw new RequirementMissingException(string);
        }
        if (requirements.kP() && nPC != null && !commandSender.hasPermission(ayr) && !nPC.l(Owner.class).isOwnedBy(commandSender)) {
            throw new RequirementMissingException(Messaging.c(ays, new Object[0]));
        }
        if (nPC == null) {
            return;
        }
        for (Class<? extends Trait> clazz : requirements.kR()) {
            if (nPC.o(clazz)) continue;
            throw new RequirementMissingException(Messaging.c(ayt, clazz.getSimpleName()));
        }
        Object object = Sets.newEnumSet(Arrays.asList(requirements.kS()), EntityType.class);
        if (object.contains(EntityType.UNKNOWN)) {
            object = EnumSet.allOf(EntityType.class);
        }
        object.removeAll(Sets.newHashSet((Object[])requirements.kN()));
        EnumSet<EntityType> enumSet = Sets.newEnumSet(Arrays.asList(requirements.kM()), EntityType.class);
        if (enumSet.contains(EntityType.UNKNOWN)) {
            enumSet = EnumSet.allOf(EntityType.class);
        }
        enumSet.removeAll(Sets.newHashSet((Object[])requirements.kN()));
        if (!enumSet.contains(nPC.nq())) {
            throw new RequirementMissingException(Messaging.c(ayu, nPC.nq().name().toLowerCase(Locale.ROOT).replace('_', ' ')));
        }
        EntityType entityType = nPC.l(MobType.class).getType();
        if (!object.contains(entityType)) {
            throw new RequirementMissingException(Messaging.c(ayu, entityType.name().toLowerCase(Locale.ROOT).replace('_', ' ')));
        }
        if (requirements.kO() && !entityType.isAlive()) {
            throw new RequirementMissingException(Messaging.c(ayv, objectArray));
        }
    }

    static {
        aym = nL.h("gu64hw==", -1110598335);
        ayn = nL.h("TQg=", -1727982800);
        ayo = nL.h("tO/qocu3O5c7NQ==", -1555567986);
        ayp = nL.h("rq4lqBbhxDZanrQ9ioyIR0ca4b4LVBcXhrsk22RjX+keTJbufJb5Z7I9JHt1zXyE8A==", 562312144);
        ayq = nL.h("iR1R+UOPiPL2rmpWUVEN7Fhg2RC/uheZ8cCsS7GT", 236645136);
        ayr = nL.h("dFWD1ENl7LrxQBvKXbE=", 2124875987);
        ays = nL.h("BlWUNch1BpmlSi8yuT691gwTriJ0ExWjlqq/RGwgM7LmsIdMovNLc8OtihI=", 752704180);
        ayt = nL.h("DuVHJJNeUG67Ic4ewBI2fK82kTKIaJESBYoHAJiuM29jM0Uw6q+3UvLomFqlWLMpy9lpIiE=", -310504828);
        ayu = nL.h("CbtpZRscmFLMdtjjc24xnsCviPpp/pE0WGiziuMaNdshbJwc1BukBi+UcLmlYeMs0Q==", 1578583101);
        ayv = nL.h("AmUNDSNITrvSIHqiFtrwu33LAQuz3ohIY/yEfgPjhZCo/xgMY1vKWK8HNpA=", -56195608);
    }
}

