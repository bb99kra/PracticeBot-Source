/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Throwables
 *  javax.annotation.Nullable
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Throwables;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.ic;
import com.sheldera.practicebot.x.ie;
import com.sheldera.practicebot.x.ig;
import com.sheldera.practicebot.x.lb;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import javax.annotation.Nullable;

class id
implements Runnable {
    private final List<ig> bmJ = new ArrayList<ig>();
    private final Map<String, ig> bmK = new HashMap<String, ig>(40);
    private final Object bmL = new Object();
    private static final /* synthetic */ String bmM;
    private static final /* synthetic */ String bmN;
    private static final /* synthetic */ String bmO;
    private static final /* synthetic */ String bmP;

    id() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void a(String string, @Nullable Consumer<ig> consumer) {
        ig ig2;
        Objects.requireNonNull(string);
        string = string.toLowerCase(Locale.ROOT);
        Object object = this.bmL;
        synchronized (object) {
            ig2 = this.bmK.get(string);
            if (ig2 == null) {
                ig2 = new ig(string, consumer);
                this.bmJ.add(ig2);
                this.bmK.put(string, ig2);
                return;
            }
            if (ig2.qp() == ic.TOO_MANY_REQUESTS) {
                this.bmJ.add(ig2);
            }
        }
        if (consumer != null) {
            if (ig2.qp() == ic.PENDING || ig2.qp() == ic.TOO_MANY_REQUESTS) {
                id.a(ig2, consumer);
            } else {
                id.a(consumer, ig2);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b(String string, Consumer<ig> consumer) {
        ig ig2;
        Objects.requireNonNull(string);
        string = string.toLowerCase(Locale.ROOT);
        Object object = this.bmL;
        synchronized (object) {
            ig2 = this.bmK.get(string);
            if (ig2 != null) {
                if (ig2.qp() == ic.TOO_MANY_REQUESTS) {
                    this.bmJ.add(ig2);
                } else {
                    this.bmK.remove(string);
                    this.bmJ.remove(ig2);
                    ig2 = null;
                }
            }
            if (ig2 == null) {
                ig2 = new ig(string, consumer);
                this.bmJ.add(ig2);
                this.bmK.put(string, ig2);
                return;
            }
        }
        if (consumer != null) {
            if (ig2.qp() == ic.PENDING || ig2.qp() == ic.TOO_MANY_REQUESTS) {
                id.a(ig2, consumer);
            } else {
                id.a(consumer, ig2);
            }
        }
    }

    private void e(Collection<ig> collection) {
        Objects.requireNonNull(collection);
        ArrayList<String> arrayList = new ArrayList<String>(collection.size());
        ArrayList<String> arrayList2 = new ArrayList<String>(0);
        for (ig object : collection) {
            if (lp.bK(object.qn())) {
                arrayList2.add(object.qn());
                continue;
            }
            arrayList.add(object.qn());
        }
        lc.a(arrayList.toArray(new String[0]), new ie(this, collection));
        for (String string : arrayList2) {
            String string2 = lp.bM(string);
            ig ig2 = id.a(string, collection);
            try {
                Long l2 = lb.bI(string2);
                if (l2 == null) {
                    ig2.a(null, ic.NOT_FOUND);
                    continue;
                }
                ig2.a(lb.c(string, l2), ic.SUCCESS);
            }
            catch (Exception exception) {
                ig2.a(null, ic.FAILED);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        ArrayList<ig> arrayList;
        Object object = this.bmL;
        synchronized (object) {
            if (this.bmJ.isEmpty()) {
                return;
            }
            arrayList = new ArrayList<ig>(10);
            for (int i2 = 0; i2 < 30 && !this.bmJ.isEmpty(); ++i2) {
                arrayList.add(this.bmJ.remove(this.bmJ.size() - 1));
            }
        }
        try {
            this.e(arrayList);
        }
        catch (Exception exception) {
            Messaging.f(bmM + exception.getMessage());
            for (ig ig2 : arrayList) {
                ig2.a(null, ic.FAILED);
            }
        }
    }

    private static void a(ig ig2, Consumer<ig> consumer) {
        NexusCoreAPI.in().a(() -> ig2.d(consumer), 1L);
    }

    @Nullable
    static ig a(String string, Collection<ig> collection) {
        string = string.toLowerCase(Locale.ROOT);
        for (ig ig2 : collection) {
            if (!ig2.qn().equals(string)) continue;
            return ig2;
        }
        return null;
    }

    static String b(Throwable throwable) {
        return Throwables.getRootCause((Throwable)throwable).getMessage();
    }

    static boolean a(Exception exception) {
        String string = exception.getMessage();
        String string2 = exception.getCause() != null ? exception.getCause().getMessage() : null;
        return string != null && string.contains(bmN) || string2 != null && string2.contains(bmN);
    }

    static boolean c(Throwable throwable) {
        String string = throwable.getMessage();
        String string2 = throwable.getCause() != null ? throwable.getCause().getMessage() : null;
        return string != null && (string.contains(bmO) || string.contains(bmP)) || string2 != null && (string2.contains(bmO) || string2.contains(bmP));
    }

    private static void a(Consumer<ig> consumer, ig ig2) {
        NexusCoreAPI.in().a(() -> consumer.accept(ig2), 1L);
    }

    static {
        bmM = nL.h("bLG0U+NX0zBqtrL6fo4Ha/58JbEP7A==", -373106085);
        bmN = nL.h("YtDCsr1U29LefXsj", 1164429220);
        bmO = nL.h("pwnwGIa5wmyBr+oHRw==", -1015762628);
        bmP = nL.h("2PzSeaKtjXMVkHt9E4UGE1c=", 621796342);
    }
}

