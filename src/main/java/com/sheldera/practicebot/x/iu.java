/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.iA;
import com.sheldera.practicebot.x.iw;
import com.sheldera.practicebot.x.ix;
import com.sheldera.practicebot.x.iy;
import com.sheldera.practicebot.x.iz;
import com.sheldera.practicebot.x.nL;
import java.util.function.Function;

public final class iu
extends Enum<iu> {
    public static final /* enum */ iu AIR;
    public static final /* enum */ iu GROUND;
    public static final /* enum */ iu GROUND_JUMPLESS;
    public static final /* enum */ iu LOOK_AIR;
    public final Function<NPC, iz> factory;
    private static final /* synthetic */ iu[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public static iu[] values() {
        return (iu[])$VALUES.clone();
    }

    public static iu valueOf(String string) {
        return Enum.valueOf(iu.class, string);
    }

    private iu(Function<NPC, iz> function) {
        this.factory = function;
    }

    private static /* synthetic */ iu[] $values() {
        return new iu[]{AIR, GROUND, GROUND_JUMPLESS, LOOK_AIR};
    }

    static {
        $e$0 = nL.h("Okek", -2021512775);
        $e$1 = nL.h("4Q/D4dD5", 1600675661);
        $e$2 = nL.h("uJ/7SctKSomcZa4/yWsS", 117369464);
        $e$3 = nL.h("61N0t2whUbg=", 987726067);
        AIR = new iu(iA::new);
        GROUND = new iu(iw::new);
        GROUND_JUMPLESS = new iu(ix::new);
        LOOK_AIR = new iu(iy::new);
        $VALUES = iu.$values();
    }
}

