/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.util.Locale;

final class fs
extends Enum<fs> {
    public static final /* enum */ fs LEGACY_NPC;
    public static final /* enum */ fs LEGACY_YAML;
    public static final /* enum */ fs LEGACY_FLATFILE;
    private static final /* synthetic */ fs[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;

    public static fs[] values() {
        return (fs[])$VALUES.clone();
    }

    public static fs valueOf(String string) {
        return Enum.valueOf(fs.class, string);
    }

    static fs parse(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.toLowerCase(Locale.ROOT).replace($e$0, "").replace($e$1, "");
        if (string2.equals($e$2)) {
            return LEGACY_NPC;
        }
        if (string2.equals($e$3)) {
            return LEGACY_YAML;
        }
        if (string2.equals($e$4)) {
            return LEGACY_FLATFILE;
        }
        return null;
    }

    private static /* synthetic */ fs[] $values() {
        return new fs[]{LEGACY_NPC, LEGACY_YAML, LEGACY_FLATFILE};
    }

    static {
        $e$0 = nL.h("Lw==", 270297968);
        $e$1 = nL.h("9A==", 1257467098);
        $e$2 = nL.h("tDx/zk6vaquG", 809596754);
        $e$3 = nL.h("3Dgh1hT67kvm2g==", -942122315);
        $e$4 = nL.h("G6weeEUnTbccdXnSFIk=", 1563841216);
        $e$5 = nL.h("JODA+oIy9lKaEA==", -1595806691);
        $e$6 = nL.h("69LHGCATAtK8o7k=", -1197057356);
        $e$7 = nL.h("UOr6fupg6zRfMuSH9sha", 1152062757);
        LEGACY_NPC = new fs();
        LEGACY_YAML = new fs();
        LEGACY_FLATFILE = new fs();
        $VALUES = fs.$values();
    }
}

