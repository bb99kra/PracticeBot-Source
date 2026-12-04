/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jF
extends jO {
    @Persist
    String condition;
    private CompiledExpression aAM;

    public jF() {
    }

    public jF(String string) {
        this.condition = string;
    }

    private void rr() {
        try {
            this.aAM = NexusCoreAPI.ig().i1(this.condition);
        }
        catch (ExpressionEngine$ExpressionCompileException expressionEngine$ExpressionCompileException) {
            expressionEngine$ExpressionCompileException.printStackTrace();
        }
    }

    @Override
    public String qF() {
        return this.condition;
    }

    @Override
    public int a(Entity entity, kZ kZ2) {
        return -1;
    }

    @Override
    public jQ a(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (this.condition == null) {
            return jQ.rA();
        }
        if (this.aAM == null) {
            this.rr();
        }
        return jQ.a(() -> this.aAM.b(ExpressionScope.p(entity instanceof Player ? (Player)entity : null)), () -> {}, () -> {});
    }

    public void bB(String string) {
        this.condition = NexusCoreAPI.ig().j0(string);
        this.aAM = null;
    }

    @Override
    public jQ b(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (this.condition == null) {
            return jQ.rA();
        }
        if (this.aAM == null) {
            this.rr();
        }
        return jQ.a(() -> this.aAM.b(ExpressionScope.p(entity instanceof Player ? (Player)entity : null)), () -> {}, () -> {});
    }
}

