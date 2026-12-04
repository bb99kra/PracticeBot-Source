/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wD;
import com.sheldera.practicebot.x.wE;
import com.sheldera.practicebot.x.wG;
import com.sheldera.practicebot.x.wP;
import com.sheldera.practicebot.x.wx;
import com.sheldera.practicebot.x.wy;
import java.util.Arrays;

public class wQ {
    public static void l(String[] stringArray) {
        wQ.Sl();
        wQ.Sm();
        wQ.Sn();
        wQ.So();
    }

    private static void Sl() {
        wQ.fX("Testing 1D 32 bit tree");
        wQ.fX("======================");
        wG<String> wG2 = wy.dM(32);
        long[] lArray = new long[]{1234L};
        wG2.a(lArray, "hello 32");
        wQ.fX("contains() --> " + wG2.c(lArray));
        wQ.fX("get() --> " + (String)wG2.d(lArray));
        long[] lArray2 = new long[]{123L};
        long[] lArray3 = new long[]{12345L};
        wD wD2 = wG2.al(lArray2, lArray3);
        wQ.fX("iterator val: " + (String)wD2.next());
        wD wD3 = wG2.al(lArray2, lArray3);
        wQ.fX("iterator key: " + wD3.ai()[0]);
        wQ.fX("remove: " + (String)wG2.e(lArray));
    }

    private static void Sm() {
        wQ.fX("Testing 1D float tree");
        wQ.fX("=====================");
        wG<String> wG2 = wy.dM(64);
        long[] lArray = new long[]{wx.e(12.34)};
        wG2.a(lArray, "hello float");
        wQ.fX("contains() --> " + wG2.c(lArray));
        wQ.fX("get() --> " + (String)wG2.d(lArray));
        long[] lArray2 = new long[]{wx.e(1.0)};
        long[] lArray3 = new long[]{wx.e(15.0)};
        wD wD2 = wG2.al(lArray2, lArray3);
        wQ.fX("iterator val: " + (String)wD2.next());
        wD wD3 = wG2.al(lArray2, lArray3);
        wQ.fX("iterator key: " + wx.g(wD3.ai()[0]));
        wQ.fX("remove: " + (String)wG2.e(lArray));
    }

    private static void Sn() {
        wQ.fX("Testing 1D 256 bit tree");
        wQ.fX("=======================");
        wG<String> wG2 = wy.dM(256);
        long[] lArray = new long[]{123456789012L, 3456L, 4567L, 12345678901234L};
        wG2.a(lArray, "hello 256");
        wQ.fX("contains() --> " + wG2.c(lArray));
        wQ.fX("get() --> " + (String)wG2.d(lArray));
        long[] lArray2 = new long[]{0L, 0L, 0L, 0L};
        long[] lArray3 = new long[]{Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE};
        wD wD2 = wG2.al(lArray2, lArray3);
        wQ.fX("iterator val: " + (String)wD2.next());
        wD wD3 = wG2.al(lArray2, lArray3);
        wQ.fX("iterator key: " + wD3.ai()[0]);
        wQ.fX("remove: " + (String)wG2.e(lArray));
    }

    private static void So() {
        wQ.fX("Testing 4D tree");
        wQ.fX("===============");
        wP<String> wP2 = wy.ap(64, 4);
        long[] lArray = new long[]{123456789012L, 3456L, wx.e(1234.5678), 12345678901234L};
        wP2.l(lArray, "hello 4D");
        wQ.fX("contains() --> " + wP2.al(lArray));
        wQ.fX("get() --> " + (String)wP2.am(lArray));
        long[] lArray2 = new long[]{0L, 0L, wx.e(1.0), 0L};
        long[] lArray3 = new long[]{Long.MAX_VALUE, Long.MAX_VALUE, wx.e(Double.MAX_VALUE), Long.MAX_VALUE};
        wE wE2 = wP2.am(lArray2, lArray3);
        wQ.fX("iterator val: " + (String)wE2.next());
        wE wE3 = wP2.am(lArray2, lArray3);
        wQ.fX("iterator key: " + Arrays.toString(wE3.ai()));
        wQ.fX("remove: " + (String)wP2.an(lArray));
    }

    private static void fX(String string) {
        System.out.println(string);
    }
}

