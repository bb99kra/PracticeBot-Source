/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class oi
extends Enum<oi> {
    public static final /* enum */ oi MANUAL;
    public static final /* enum */ oi BOT_DEATH;
    public static final /* enum */ oi OWNER_QUIT;
    public static final /* enum */ oi OWNER_DEATH;
    public static final /* enum */ oi OWNER_WORLD_CHANGE;
    public static final /* enum */ oi TARGET_QUIT;
    public static final /* enum */ oi TARGET_KILLED;
    public static final /* enum */ oi TEMPLATE_DESPAWN;
    public static final /* enum */ oi WORLD_UNLOAD;
    public static final /* enum */ oi PLUGIN_DISABLE;
    public static final /* enum */ oi REPLACED;
    public static final /* enum */ oi STARTUP_CLEANUP;
    private static final /* synthetic */ oi[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;
    private static final /* synthetic */ String $e$9;
    private static final /* synthetic */ String $e$a;
    private static final /* synthetic */ String $e$b;

    public static oi[] values() {
        return (oi[])$VALUES.clone();
    }

    public static oi valueOf(String string) {
        return Enum.valueOf(oi.class, string);
    }

    private static /* synthetic */ oi[] $values() {
        return new oi[]{MANUAL, BOT_DEATH, OWNER_QUIT, OWNER_DEATH, OWNER_WORLD_CHANGE, TARGET_QUIT, TARGET_KILLED, TEMPLATE_DESPAWN, WORLD_UNLOAD, PLUGIN_DISABLE, REPLACED, STARTUP_CLEANUP};
    }

    static {
        $e$0 = nL.h("qVHI/XMn", -23762839);
        $e$1 = nL.h("yv+08yfDPRv8", -632946881);
        $e$2 = nL.h("d0AGbWBv7GJoow==", -84843712);
        $e$3 = nL.h("TKTO3uk+aSx6nfg=", -454333387);
        $e$4 = nL.h("NWZXeCebj3uDXOBi7GHbkov+", -1014278856);
        $e$5 = nL.h("dr6JmGvGeyEe5w0=", 1288874150);
        $e$6 = nL.h("9udZkprJfCvlkJqpow==", -132552474);
        $e$7 = nL.h("pqN6n23Dh6dW2BgiriZ4QQ==", 240938742);
        $e$8 = nL.h("l7/8WDj5Eza6sIr+", 2071747424);
        $e$9 = nL.h("LjJSIgyOBMC/gAChzQM=", -1301253638);
        $e$a = nL.h("E2WvWhoUGZY=", -958635577);
        $e$b = nL.h("NucpsR1QvkoD/DGdMe7u", -860333246);
        MANUAL = new oi();
        BOT_DEATH = new oi();
        OWNER_QUIT = new oi();
        OWNER_DEATH = new oi();
        OWNER_WORLD_CHANGE = new oi();
        TARGET_QUIT = new oi();
        TARGET_KILLED = new oi();
        TEMPLATE_DESPAWN = new oi();
        WORLD_UNLOAD = new oi();
        PLUGIN_DISABLE = new oi();
        REPLACED = new oi();
        STARTUP_CLEANUP = new oi();
        $VALUES = oi.$values();
    }
}

