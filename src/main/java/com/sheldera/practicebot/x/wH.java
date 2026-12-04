/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wI;
import com.sheldera.practicebot.x.wJ;
import com.sheldera.practicebot.x.wL;
import com.sheldera.practicebot.x.wM;
import com.sheldera.practicebot.x.wN;
import com.sheldera.practicebot.x.wx;
import java.util.Iterator;

public class wH<V>
implements Iterable<V> {
    protected static final int dMf = 64;
    protected wI<V> dMg = new wI();

    protected wH() {
    }

    public static <V> wH<V> Sf() {
        return new wH<V>();
    }

    /*
     * Enabled aggressive block sorting
     */
    public V a(long l2, V v2) {
        if (this.dMg.size == 0) {
            this.dMg.dMi = l2;
            this.dMg.dKO = v2;
            ++this.dMg.size;
            return null;
        }
        if (this.dMg.size == 1) {
            wL<V> wL2 = this.a(l2, v2, this.dMg.dMi, this.dMg.dKO);
            if (wL2 == null) {
                Object v3 = this.dMg.dKO;
                this.dMg.dKO = v2;
                return v3;
            }
            this.dMg.dMh = wL2;
            this.dMg.dMi = wH.t(l2, wL2.dMw - 1);
            this.dMg.dKO = null;
            ++this.dMg.size;
            return null;
        }
        wL wL3 = this.dMg.dMh;
        int n2 = -1;
        long l3 = this.dMg.dMi;
        wL wL4 = null;
        boolean bl2 = false;
        while (true) {
            block18: {
                int n3;
                if (n2 + 1 != wL3.dMw && (n3 = wH.ak(l2, l3)) < wL3.dMw && n3 != -1) {
                    wL<Object> wL5;
                    long l4 = wH.t(l3, n3 - 1);
                    if (wx.q(l2, n3)) {
                        wL5 = new wL<Object>(l3, null, l2, v2, n3);
                        wL5.dMs = wL3;
                    } else {
                        wL5 = new wL<Object>(l2, v2, l3, null, n3);
                        wL5.dMt = wL3;
                    }
                    if (wL4 == null) {
                        this.dMg.dMi = l4;
                        this.dMg.dMh = wL5;
                    } else if (bl2) {
                        wL4.dMu = l4;
                        wL4.dMs = wL5;
                    } else {
                        wL4.dMv = l4;
                        wL4.dMt = wL5;
                    }
                    ++this.dMg.size;
                    return null;
                }
                if (wx.q(l2, wL3.dMw)) {
                    if (wL3.dMt != null) {
                        l3 = wL3.dMv;
                        wL4 = wL3;
                        wL3 = wL3.dMt;
                        bl2 = false;
                        break block18;
                    } else {
                        wL<V> wL6 = this.a(l2, v2, wL3.dMv, wL3.dLs);
                        if (wL6 == null) {
                            Object v4 = wL3.dLs;
                            wL3.dLs = v2;
                            return v4;
                        }
                        wL3.dMt = wL6;
                        wL3.dMv = wH.t(l2, wL6.dMw - 1);
                        wL3.dLs = null;
                        ++this.dMg.size;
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
                    wL3.dMu = wH.t(l2, wL7.dMw - 1);
                    wL3.dLr = null;
                    ++this.dMg.size;
                    return null;
                }
            }
            n2 = wL3.dMw;
        }
    }

    public void Sb() {
        System.out.println("Tree: \n" + this.toString());
    }

    public String toString() {
        if (this.dMg.size == 0) {
            return "- -";
        }
        if (this.dMg.dMh == null) {
            return "-" + wx.b(this.dMg.dMi, 64) + " v=" + this.dMg.dKO;
        }
        wL wL2 = this.dMg.dMh;
        StringBuilder stringBuilder = new StringBuilder();
        this.a(wL2, stringBuilder, "", 0, this.dMg.dMi);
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

    public boolean ad() {
        if (this.dMg.dMh == null) {
            if (this.dMg.size > 1) {
                System.err.println("root node = null AND size = " + this.dMg.size);
                return false;
            }
            return true;
        }
        return this.a(this.dMg.dMh, 0, this.dMg.dMi);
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
        int n2 = wH.ak(l2, l3);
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

    public int size() {
        return this.dMg.size;
    }

    public boolean a(long l2) {
        if (this.dMg.size == 0) {
            return false;
        }
        if (this.dMg.size == 1) {
            return l2 == this.dMg.dMi;
        }
        wL wL2 = this.dMg.dMh;
        long l3 = this.dMg.dMi;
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

    public V b(long l2) {
        if (this.dMg.size == 0) {
            return null;
        }
        if (this.dMg.size == 1) {
            return l2 == this.dMg.dMi ? (V)this.dMg.dKO : null;
        }
        wL wL2 = this.dMg.dMh;
        long l3 = this.dMg.dMi;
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

    public V c(long l2) {
        if (this.dMg.size == 0) {
            return null;
        }
        if (this.dMg.size == 1) {
            if (l2 == this.dMg.dMi) {
                --this.dMg.size;
                this.dMg.dMi = 0L;
                Object v2 = this.dMg.dKO;
                this.dMg.dKO = null;
                return v2;
            }
            return null;
        }
        wL wL2 = this.dMg.dMh;
        wL wL3 = null;
        boolean bl2 = false;
        long l3 = this.dMg.dMi;
        while (this.e(wL2.dMw, l2, l3)) {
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
                this.a(wL3, wL2.dMu, wL2.dLr, wL2.dMs, bl2);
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
            this.a(wL3, wL2.dMv, wL2.dLs, wL2.dMt, bl2);
            return wL2.dLr;
        }
        return null;
    }

    private void a(wL<V> wL2, long l2, V v2, wL<V> wL3, boolean bl2) {
        long l3 = l2 = wL3 == null ? l2 : wH.t(l2, wL3.dMw - 1);
        if (wL2 == null) {
            this.dMg.dMi = l2;
            this.dMg.dKO = v2;
            this.dMg.dMh = wL3;
        } else if (bl2) {
            wL2.dMv = l2;
            wL2.dLs = v2;
            wL2.dMt = wL3;
        } else {
            wL2.dMu = l2;
            wL2.dLr = v2;
            wL2.dMs = wL3;
        }
        --this.dMg.size;
    }

    public wJ<V> Sg() {
        return new wJ().a(this);
    }

    public wM<V> al(long l2, long l3) {
        return new wM().a(this, l2, l3);
    }

    public wN<V> am(long l2, long l3) {
        return new wN().b(this, l2, l3);
    }

    @Override
    public /* synthetic */ Iterator iterator() {
        return this.Sg();
    }
}

