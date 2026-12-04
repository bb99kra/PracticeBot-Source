/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.EntityTarget;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

public class hM {
    private static final /* synthetic */ String bkI;
    private static final /* synthetic */ String bkJ;
    private static final /* synthetic */ String bkK;
    private static final /* synthetic */ String bkL;
    private static final /* synthetic */ String bkM;
    private static final /* synthetic */ String bkN;
    private static final /* synthetic */ String bkO;
    private static final /* synthetic */ String bkP;
    private static final /* synthetic */ String bkQ;
    private static final /* synthetic */ String bkR;
    private static final /* synthetic */ String bkS;
    private static final /* synthetic */ String bkT;
    private static final /* synthetic */ String bkU;
    private static final /* synthetic */ String bkV;
    private static final /* synthetic */ String bkW;
    private static final /* synthetic */ String bkX;
    private static final /* synthetic */ String bkY;
    private static final /* synthetic */ String bkZ;
    private static final /* synthetic */ String bla;
    private static final /* synthetic */ String blb;
    private static final /* synthetic */ String blc;
    private static final /* synthetic */ String bld;
    private static final /* synthetic */ String ble;
    private static final /* synthetic */ String blf;
    private static final /* synthetic */ String blg;
    private static final /* synthetic */ String blh;
    private static final /* synthetic */ String bli;

    public static ExpressionScope av(NPC nPC) {
        ExpressionScope expressionScope = new ExpressionScope();
        expressionScope.a(bkI, nPC::mY);
        expressionScope.a(bkJ, nPC::mX);
        expressionScope.a(bkK, () -> nPC.iE().toString());
        expressionScope.a(bkL, nPC::nv);
        expressionScope.a(bkM, nPC::nt);
        expressionScope.a(bkN, nPC::ns);
        expressionScope.a(bkO, () -> {
            Location location = nPC.nr();
            return location != null ? location.getX() : 0.0;
        });
        expressionScope.a(bkP, () -> {
            Location location = nPC.nr();
            return location != null ? location.getY() : 0.0;
        });
        expressionScope.a(bkQ, () -> {
            Location location = nPC.nr();
            return location != null ? location.getZ() : 0.0;
        });
        expressionScope.a(bkR, () -> {
            Location location = nPC.nr();
            return Float.valueOf(location != null ? location.getYaw() : 0.0f);
        });
        expressionScope.a(bkS, () -> {
            Location location = nPC.nr();
            return Float.valueOf(location != null ? location.getPitch() : 0.0f);
        });
        expressionScope.a(bkT, () -> {
            Entity entity = nPC.jw();
            if (entity instanceof LivingEntity) {
                return ((LivingEntity)entity).getHealth();
            }
            return 0;
        });
        expressionScope.a(bkU, () -> {
            Entity entity = nPC.jw();
            if (entity instanceof LivingEntity) {
                return ((LivingEntity)entity).getMaxHealth();
            }
            return 0;
        });
        expressionScope.a(bkV, () -> {
            Entity entity = nPC.jw();
            return entity != null ? entity.getVelocity().getX() : 0.0;
        });
        expressionScope.a(bkW, () -> {
            Entity entity = nPC.jw();
            return entity != null ? entity.getVelocity().getY() : 0.0;
        });
        expressionScope.a(bkX, () -> {
            Entity entity = nPC.jw();
            return entity != null ? entity.getVelocity().getZ() : 0.0;
        });
        expressionScope.a(bkY, () -> {
            EntityTarget entityTarget = nPC.jn().iJ();
            return entityTarget != null && entityTarget.getTarget() != null && entityTarget.getTarget().isValid();
        });
        expressionScope.a(bkZ, () -> {
            EntityTarget entityTarget = nPC.jn().iJ();
            if (entityTarget != null && entityTarget.getTarget() != null) {
                return entityTarget.getTarget().getLocation().getX();
            }
            return 0;
        });
        expressionScope.a(bla, () -> {
            EntityTarget entityTarget = nPC.jn().iJ();
            if (entityTarget != null && entityTarget.getTarget() != null) {
                return entityTarget.getTarget().getLocation().getY();
            }
            return 0;
        });
        expressionScope.a(blb, () -> {
            EntityTarget entityTarget = nPC.jn().iJ();
            if (entityTarget != null && entityTarget.getTarget() != null) {
                return entityTarget.getTarget().getLocation().getZ();
            }
            return 0;
        });
        expressionScope.a(blc, () -> {
            Location location;
            EntityTarget entityTarget = nPC.jn().iJ();
            if (entityTarget != null && entityTarget.getTarget() != null && (location = nPC.nr()) != null) {
                return location.distance(entityTarget.getTarget().getLocation());
            }
            return Double.MAX_VALUE;
        });
        expressionScope.a(bld, () -> {
            EntityTarget entityTarget = nPC.jn().iJ();
            if (entityTarget != null && entityTarget.getTarget() instanceof LivingEntity) {
                return ((LivingEntity)entityTarget.getTarget()).getHealth();
            }
            return 0;
        });
        expressionScope.a(ble, nPC.jn()::isNavigating);
        expressionScope.a(blf, nPC.jn()::iH);
        expressionScope.a(blg, () -> {
            if (nPC.nv()) {
                return nPC.jw().getNearbyEntities(10.0, 10.0, 10.0).size();
            }
            return 0;
        });
        expressionScope.a(blh, () -> NexusCoreAPI.ii().b(nPC.nr(), 20.0).iterator().hasNext());
        expressionScope.a(bli, () -> {
            Location location = nPC.nr();
            double d2 = Double.MAX_VALUE;
            for (Entity entity : NexusCoreAPI.ii().b(location, 20.0)) {
                double d3 = location.distance(entity.getLocation());
                if (!(d3 < d2)) continue;
                d2 = d3;
            }
            return d2 < Double.MAX_VALUE ? d2 : 0.0;
        });
        return expressionScope;
    }

    static {
        bkI = nL.h("NxIrzsWL", -1102405626);
        bkJ = nL.h("OV1sfyQNSIk=", 278207181);
        bkK = nL.h("Is1ppX/WJHk=", 1603334107);
        bkL = nL.h("sIq4p++uls7SUa8=", 1171819573);
        bkM = nL.h("WsERBzNb7CB7+HJHtQ==", -526975031);
        bkN = nL.h("oKw1wsyxeuzEY/w=", -1605138269);
        bkO = nL.h("FId7wv4=", -21722357);
        bkP = nL.h("/L0Qecw=", 330976477);
        bkQ = nL.h("D5a1MXU=", 1766859933);
        bkR = nL.h("8jfwZAGohw==", -934060148);
        bkS = nL.h("L+IwSFHw2H3F", 1939138349);
        bkT = nL.h("tFyP1RXL74L77g==", -671166991);
        bkU = nL.h("d2ZqOtyFLkmW6quUHA==", -1344014029);
        bkV = nL.h("Nenzj1Z4hjSj3UO4hBg=", 1868327162);
        bkW = nL.h("uJwQGs+LLstluEhGFEU=", 988626086);
        bkX = nL.h("RN18cQLQWHB9X+nywi0=", 1063740407);
        bkY = nL.h("khpO5ptk8UOu6p/prw==", 1535167132);
        bkZ = nL.h("NOuMUCZsODw=", 1336821269);
        bla = nL.h("Cs4akRtMbu4=", -515772086);
        blb = nL.h("hmU2I02nfFw=", -1712150655);
        blc = nL.h("6DbuUIfxXSEBVnoJlr1S", 1323611143);
        bld = nL.h("ZM+WmNlJXbtlSQ28uw==", -1027408445);
        ble = nL.h("tbcxVCHJ8KUtYPCgJvY=", 1496884833);
        blf = nL.h("mG3btNr92D6YUg==", -591099411);
        blg = nL.h("KGAATLJOWYPiu4wM", -15447443);
        blh = nL.h("jimkM1q/XpM1x6yg2A==", 1839174798);
        bli = nL.h("rUc7huKfZENvNHCcz7aU/gAPzDF9VQ==", 1473554282);
    }
}

