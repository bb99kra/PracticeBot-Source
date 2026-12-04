/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Throwables
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.ProfileLookupCallback
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Throwables;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.ic;
import com.sheldera.practicebot.x.id;
import com.sheldera.practicebot.x.ig;
import com.sheldera.practicebot.x.kY;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.Collection;
import java.util.UUID;

class ie
implements ProfileLookupCallback {
    final /* synthetic */ Collection bmQ;
    private static final /* synthetic */ String bmR;
    private static final /* synthetic */ String bmS;
    private static final /* synthetic */ String bmT;
    private static final /* synthetic */ String bmU;
    private static final /* synthetic */ String bmV;
    private static final /* synthetic */ String bmW;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    ie(id id2, Collection collection) {
        this.bmQ = collection;
    }

    public void a(GameProfile gameProfile, Exception exception) {
        kY kY2 = kY.aq(gameProfile);
        this.onProfileLookupFailed(kY2.bzt, exception);
    }

    public void onProfileLookupFailed(String string, Exception exception) {
        ig ig2;
        if (Messaging.ow()) {
            Messaging.d(bmR + string + bmS + id.b(exception));
            Messaging.d(Throwables.getStackTraceAsString((Throwable)exception));
        }
        if ((ig2 = id.a(string, this.bmQ)) == null) {
            return;
        }
        if (id.a(exception)) {
            ig2.a(null, ic.NOT_FOUND);
        } else if (id.c(exception)) {
            ig2.a(null, ic.TOO_MANY_REQUESTS);
        } else {
            ig2.a(null, ic.FAILED);
        }
    }

    public void b(GameProfile gameProfile) {
        kY kY2 = kY.aq(gameProfile);
        this.onProfileLookupSucceeded(kY2.bzt, kY2.bzv);
    }

    public void onProfileLookupSucceeded(String string, UUID uUID) {
        Messaging.m(() -> bmV + uUID + bmW + string);
        ig ig2 = id.a(string, this.bmQ);
        if (ig2 == null) {
            return;
        }
        try {
            ig2.a(lc.fillProfileProperties(new GameProfile(uUID, string), true), ic.SUCCESS);
        }
        catch (Throwable throwable) {
            if (Messaging.ow()) {
                Messaging.d(bmT + string + bmS + id.b(throwable) + bmU + id.c(throwable));
                Messaging.d(Throwables.getStackTraceAsString((Throwable)throwable));
            }
            if (id.c(throwable)) {
                ig2.a(null, ic.TOO_MANY_REQUESTS);
            }
            ig2.a(null, ic.FAILED);
        }
    }

    static {
        bmR = nL.h("CN2RLLNpxIqD8TU2CbmAlqXp2v5XZgMH5CxH", 1007173192);
        bmS = nL.h("Mz/3rOkH40C+zw==", 862613404);
        bmT = nL.h("R/RR5DSJzaDUF3934nlv6fWX8pKtjB8+c0Kc2KOBJcPHAnQ=", -843098099);
        bmU = nL.h("yg==", 639286796);
        bmV = nL.h("35OfWaPeF00vHUMVkOwQRQ==", -1606437540);
        bmW = nL.h("7s7Gm5e5gixpxO0w", -1881240028);
    }
}

