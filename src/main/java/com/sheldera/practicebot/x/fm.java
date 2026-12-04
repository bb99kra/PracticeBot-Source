/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.util.LinkedHashMap;
import java.util.Map;

final class fm {
    private final String aeV;
    private final long aeW;
    final Map<String, Object> aeX;
    final String aeY;
    final long aeZ;
    private static final /* synthetic */ String afa;
    private static final /* synthetic */ String afb;
    private static final /* synthetic */ String afc;
    private static final /* synthetic */ String afd;
    private static final /* synthetic */ String afe;

    fm(long l2, long l3, String string, String string2, Map<String, Object> map) {
        this.aeZ = l2;
        this.aeW = l3;
        this.aeV = string;
        this.aeY = string2;
        this.aeX = map;
    }

    String hi() {
        return this.aeV;
    }

    long hj() {
        return this.aeW;
    }

    String hk() {
        return this.aeY;
    }

    long hl() {
        return this.aeZ;
    }

    Map<String, Object> hm() {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        linkedHashMap.put(afa, this.aeZ);
        linkedHashMap.put(afb, this.aeW);
        linkedHashMap.put(afc, this.aeV);
        linkedHashMap.put(afd, this.aeY);
        linkedHashMap.put(afe, this.aeX);
        return linkedHashMap;
    }

    static {
        afa = nL.h("quAUh5/53Dw=", -2058315403);
        afb = nL.h("OQM3ZieeSKcjDA==", 175550969);
        afc = nL.h("VptUTRw=", -639502218);
        afd = nL.h("DQ+iVrYZ", -1056497874);
        afe = nL.h("P7+v/w==", -118107759);
    }
}

