/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wH;
import com.sheldera.practicebot.x.wI;
import com.sheldera.practicebot.x.wL;
import com.sheldera.practicebot.x.wx;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class wO<V>
extends wH<V>
implements Iterable<V> {
    private final Lock dML = new ReentrantLock();

    private wO() {
    }

    public static <V> wO<V> Sj() {
        return new wO<V>();
    }

    public wO<V> Sk() {
        wO<V> wO2 = wO.Sj();
        wO2.dMg = this.dMg.Sh();
        return wO2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public V a(long l2, V v2) {
        try {
            this.dML.lock();
            wI wI2 = this.dMg.Sh();
            V v3 = this.a(l2, v2, wI2);
            this.dMg = wI2;
            V v4 = v3;
            return v4;
        }
        finally {
            this.dML.unlock();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private V a(long l2, V v2, wI<V> wI2) {
        wI wI3 = this.dMg;
        int n2 = wI3.size;
        if (n2 == 0) {
            wI2.dMi = l2;
            wI2.dKO = v2;
            ++wI2.size;
            return null;
        }
        if (n2 == 1) {
            wL<V> wL2 = this.a(l2, v2, this.dMg.dMi, this.dMg.dKO);
            if (wL2 == null) {
                Object v3 = wI3.dKO;
                wI2.dKO = v2;
                return v3;
            }
            wI2.dMh = wL2;
            wI2.dMi = wO.t(l2, wL2.dMw - 1);
            wI2.dKO = null;
            ++wI2.size;
            return null;
        }
        wL wL3 = wI2.dMh;
        int n3 = -1;
        long l3 = wI2.dMi;
        wL wL4 = null;
        boolean bl2 = false;
        while (true) {
            block23: {
                int n4;
                wL3 = new wL(wL3);
                if (wL4 != null) {
                    if (bl2) {
                        wL4.dMs = wL3;
                    } else {
                        wL4.dMt = wL3;
                    }
                } else {
                    wI2.dMh = wL3;
                }
                if (n3 + 1 != wL3.dMw && (n4 = wO.ak(l2, l3)) < wL3.dMw && n4 != -1) {
                    wL<Object> wL5;
                    long l4 = wO.t(l3, n4 - 1);
                    if (wx.q(l2, n4)) {
                        wL5 = new wL<Object>(l3, null, l2, v2, n4);
                        wL5.dMs = wL3;
                    } else {
                        wL5 = new wL<Object>(l2, v2, l3, null, n4);
                        wL5.dMt = wL3;
                    }
                    if (wL4 == null) {
                        wI2.dMi = l4;
                        wI2.dMh = wL5;
                    } else if (bl2) {
                        wL4.dMu = l4;
                        wL4.dMs = wL5;
                    } else {
                        wL4.dMv = l4;
                        wL4.dMt = wL5;
                    }
                    ++wI2.size;
                    return null;
                }
                if (wx.q(l2, wL3.dMw)) {
                    if (wL3.dMt != null) {
                        l3 = wL3.dMv;
                        wL4 = wL3;
                        wL3 = wL3.dMt;
                        bl2 = false;
                        break block23;
                    } else {
                        wL<V> wL6 = this.a(l2, v2, wL3.dMv, wL3.dLs);
                        if (wL6 == null) {
                            Object v4 = wL3.dLs;
                            wL3.dLs = v2;
                            return v4;
                        }
                        wL3.dMt = wL6;
                        wL3.dMv = wO.t(l2, wL6.dMw - 1);
                        wL3.dLs = null;
                        ++wI2.size;
                        return null;
                    }
                }
                if (wL3.dMs != null) {
                    l3 = wL3.dMu;
                    wL4 = wL3;
                    wL3 = wL3.dMs;
                    bl2 = true;
                } else {
                    wL<V> wL7 = this.a(l2, v2, wL3.dMu, wL3.dLr);
                    if (wL7 == null) {
                        Object v5 = wL3.dLr;
                        wL3.dLr = v2;
                        return v5;
                    }
                    wL3.dMs = wL7;
                    wL3.dMu = wO.t(l2, wL7.dMw - 1);
                    wL3.dLr = null;
                    ++wI2.size;
                    return null;
                }
            }
            n3 = wL3.dMw;
        }
    }

    @Override
    public void Sb() {
        System.out.println("Tree: \n" + this.toString());
    }

    @Override
    public String toString() {
        wI wI2 = this.dMg;
        if (wI2.size == 0) {
            return "- -";
        }
        if (wI2.dMh == null) {
            return "-" + wx.b(wI2.dMi, 64) + " v=" + wI2.dKO;
        }
        wL wL2 = wI2.dMh;
        StringBuilder stringBuilder = new StringBuilder();
        this.a(wL2, stringBuilder, "", 0, wI2.dMi);
        return stringBuilder.toString();
    }

    private void a(wL<V> wL2, StringBuilder stringBuilder, String string, int n2, long l2) {
        char c2 = '\n';
        if (n2 != wL2.dMw) {
            stringBuilder.append(string + "n: " + n2 + "/" + wL2.dMw + " " + wx.b(l2, 64) + c2);
        } else {
            stringBuilder.append(string + "n: " + n2 + "/" + wL2.dMw + " i=0" + c2);
        }
        if (wL2.dMs != null) {
            this.a(wL2.dMs, stringBuilder, string + "-", wL2.dMw + 1, wL2.dMu);
        } else {
            stringBuilder.append(string + " " + wx.b(wL2.dMu, 64) + " v=" + wL2.dLr + c2);
        }
        if (wL2.dMt != null) {
            this.a(wL2.dMt, stringBuilder, string + "-", wL2.dMw + 1, wL2.dMv);
        } else {
            stringBuilder.append(string + " " + wx.b(wL2.dMv, 64) + " v=" + wL2.dLs + c2);
        }
    }

    @Override
    public boolean ad() {
        wI wI2 = this.dMg;
        if (wI2.dMh == null) {
            if (wI2.size > 1) {
                System.err.println("root node = null AND size = " + wI2.size);
                return false;
            }
            return true;
        }
        return this.a(wI2.dMh, 0, wI2.dMi);
    }

    private boolean a(wL<V> wL2, int n2, long l2) {
        if (wL2.dMw < n2) {
            System.err.println("prefix with len=0 detected!");
            return false;
        }
        if (wL2.dMs != null) {
            if (!this.e(wL2.dMw - 1, wL2.dMu, l2)) {
                System.err.println("lo: prefix mismatch");
                return false;
            }
            this.a(wL2.dMs, wL2.dMw + 1, wL2.dMu);
        }
        if (wL2.dMt != null) {
            if (!this.e(wL2.dMw - 1, wL2.dMv, l2)) {
                System.err.println("hi: prefix mismatch");
                return false;
            }
            this.a(wL2.dMt, wL2.dMw + 1, wL2.dMv);
        }
        return true;
    }

    private wL<V> a(long l2, V v2, long l3, V v3) {
        int n2 = wO.ak(l2, l3);
        if (n2 == -1) {
            return null;
        }
        if (wx.q(l3, n2)) {
            return new wL<V>(l2, v2, l3, v3, n2);
        }
        return new wL<V>(l3, v3, l2, v2, n2);
    }

    private static long t(long l2, int n2) {
        long l3 = l2;
        if (n2 < 63) {
            l3 &= -1L >>> 1 + n2 ^ 0xFFFFFFFFFFFFFFFFL;
        }
        return l3;
    }

    private boolean e(int n2, long l2, long l3) {
        if (n2 > 0) {
            return (l2 ^ l3) >>> 64 - n2 == 0L;
        }
        return true;
    }

    private static int ak(long l2, long l3) {
        return l2 == l3 ? -1 : Long.numberOfLeadingZeros(l2 ^ l3);
    }

    @Override
    public int size() {
        return this.dMg.size;
    }

    @Override
    public boolean a(long l2) {
        wI wI2 = this.dMg;
        int n2 = wI2.size;
        if (n2 == 0) {
            return false;
        }
        if (n2 == 1) {
            return l2 == wI2.dMi;
        }
        wL wL2 = wI2.dMh;
        long l3 = wI2.dMi;
        while (this.e(wL2.dMw, l2, l3)) {
            if (wx.q(l2, wL2.dMw)) {
                if (wL2.dMt != null) {
                    l3 = wL2.dMv;
                    wL2 = wL2.dMt;
                    continue;
                }
                return l2 == wL2.dMv;
            }
            if (wL2.dMs != null) {
                l3 = wL2.dMu;
                wL2 = wL2.dMs;
                continue;
            }
            return l2 == wL2.dMu;
        }
        return false;
    }

    @Override
    public V b(long l2) {
        wI wI2 = this.dMg;
        if (wI2.size == 0) {
            return null;
        }
        if (wI2.size == 1) {
            return l2 == wI2.dMi ? (V)wI2.dKO : null;
        }
        wL wL2 = wI2.dMh;
        long l3 = wI2.dMi;
        while (this.e(wL2.dMw, l2, l3)) {
            if (wx.q(l2, wL2.dMw)) {
                if (wL2.dMt != null) {
                    l3 = wL2.dMv;
                    wL2 = wL2.dMt;
                    continue;
                }
                return l2 == wL2.dMv ? (V)wL2.dLs : null;
            }
            if (wL2.dMs != null) {
                l3 = wL2.dMu;
                wL2 = wL2.dMs;
                continue;
            }
            return l2 == wL2.dMu ? (V)wL2.dLr : null;
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public V c(long l2) {
        try {
            this.dML.lock();
            if (this.a(l2)) {
                wI wI2 = this.dMg.Sh();
                Object v2 = this.a(l2, wI2);
                this.dMg = wI2;
                Object v3 = v2;
                return v3;
            }
            V v4 = null;
            return v4;
        }
        finally {
            this.dML.unlock();
        }
    }

    @Override
    private V a(long l2, wI<V> wI2) {
        wI wI3 = this.dMg;
        if (wI3.size == 0) {
            return null;
        }
        if (wI3.size == 1) {
            if (l2 == wI3.dMi) {
                --wI2.size;
                wI2.dMi = 0L;
                Object v2 = wI3.dKO;
                wI3.dKO = null;
                return v2;
            }
            return null;
        }
        wL wL2 = wI3.dMh;
        wL wL3 = null;
        boolean bl2 = false;
        long l3 = wI3.dMi;
        while (this.e(wL2.dMw, l2, l3)) {
            wL2 = new wL(wL2);
            if (wL3 != null) {
                if (!bl2) {
                    wL3.dMs = wL2;
                } else {
                    wL3.dMt = wL2;
                }
            } else {
                wI2.dMh = wL2;
            }
            if (wx.q(l2, wL2.dMw)) {
                if (wL2.dMt != null) {
                    bl2 = true;
                    l3 = wL2.dMv;
                    wL3 = wL2;
                    wL2 = wL2.dMt;
                    continue;
                }
                if (l2 != wL2.dMv) {
                    return null;
                }
                this.a(wI2, wL3, wL2.dMu, wL2.dLr, wL2.dMs, bl2);
                return wL2.dLs;
            }
            if (wL2.dMs != null) {
                bl2 = false;
                l3 = wL2.dMu;
                wL3 = wL2;
                wL2 = wL2.dMs;
                continue;
            }
            if (l2 != wL2.dMu) {
                return null;
            }
            this.a(wI2, wL3, wL2.dMv, wL2.dLs, wL2.dMt, bl2);
            return wL2.dLr;
        }
        return null;
    }

    private void a(wI<V> wI2, wL<V> wL2, long l2, V v2, wL<V> wL3, boolean bl2) {
        long l3 = l2 = wL3 == null ? l2 : wO.t(l2, wL3.dMw - 1);
        if (wL2 == null) {
            wI2.dMi = l2;
            wI2.dKO = v2;
            wI2.dMh = wL3;
        } else if (bl2) {
            wL2.dMv = l2;
            wL2.dLs = v2;
            wL2.dMt = wL3;
        } else {
            wL2.dMu = l2;
            wL2.dLr = v2;
            wL2.dMs = wL3;
        }
        --wI2.size;
    }
}

