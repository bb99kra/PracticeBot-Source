/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;

public final class uw {
    public static final int dpc = 324508639;
    public static final int dpd = 610839777;
    public static final int dpe = 1779033703;
    public static final int dpf = -1150833019;
    public static final int dpg = 1013904242;
    public static final int dph = -1521486534;
    public static final int dpi = 1359893119;
    public static final int dpj = -1694144372;
    private static final int[] dpk;
    private static final int dpl;
    private final SecureRandom dpm = new SecureRandom();
    private byte[] dpn = new byte[0];
    private byte[] dpo = new byte[0];
    private byte[][] dpp = new byte[0][];
    private volatile int dpq;
    private static final /* synthetic */ String dpr;

    public synchronized void a(String string, String string2, String string3, String string4) {
        this.clear();
        if (string == null || string.isBlank() || string3 == null || string3.isBlank()) {
            return;
        }
        this.dpo = new byte[32];
        this.dpm.nextBytes(this.dpo);
        this.dpn = uw.f((string + "|" + string2 + "|" + string3 + "|" + string4).getBytes(StandardCharsets.UTF_8));
        this.dpp = new byte[dpk.length][];
        for (int i2 = 0; i2 < dpk.length; ++i2) {
            this.dpp[i2] = this.dl(dpk[i2]);
        }
        if (this.Om()) {
            this.dpq = dpl;
        }
    }

    public boolean cj(int n2) {
        int n3 = uw.dm(n2);
        return n3 >= 0 && (this.dpq & 1 << n3) != 0;
    }

    public synchronized boolean Ol() {
        if (!this.Om()) {
            this.dpq = 0;
            return false;
        }
        this.dpq = dpl;
        return true;
    }

    public synchronized void clear() {
        this.dpq = 0;
        Arrays.fill(this.dpn, (byte)0);
        Arrays.fill(this.dpo, (byte)0);
        for (byte[] byArray : this.dpp) {
            if (byArray == null) continue;
            Arrays.fill(byArray, (byte)0);
        }
        this.dpn = new byte[0];
        this.dpo = new byte[0];
        this.dpp = new byte[0][];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean Om() {
        if (this.dpn.length == 0 || this.dpo.length == 0 || this.dpp.length != dpk.length) {
            return false;
        }
        for (int i2 = 0; i2 < dpk.length; ++i2) {
            byte[] byArray = this.dpp[i2];
            if (byArray == null) {
                return false;
            }
            byte[] byArray2 = this.dl(dpk[i2]);
            try {
                if (MessageDigest.isEqual(byArray2, byArray)) continue;
                boolean bl2 = false;
                return bl2;
            }
            finally {
                Arrays.fill(byArray2, (byte)0);
            }
        }
        return true;
    }

    private byte[] dl(int n2) {
        ByteBuffer byteBuffer = ByteBuffer.allocate(this.dpn.length + this.dpo.length + 8);
        byteBuffer.put(this.dpn);
        byteBuffer.put(this.dpo);
        byteBuffer.putInt(n2);
        byteBuffer.putInt(Integer.rotateLeft(n2 ^ 0xC3D2E1F0, n2 & 0xF));
        return uw.f(byteBuffer.array());
    }

    private static int dm(int n2) {
        if (n2 == 324508639) {
            return 0;
        }
        if (n2 == 610839777) {
            return 1;
        }
        if (n2 == 1779033703) {
            return 2;
        }
        if (n2 == -1150833019) {
            return 3;
        }
        if (n2 == 1013904242) {
            return 4;
        }
        if (n2 == -1521486534) {
            return 5;
        }
        if (n2 == 1359893119) {
            return 6;
        }
        if (n2 == -1694144372) {
            return 7;
        }
        return -1;
    }

    private static byte[] f(byte[] byArray) {
        try {
            return MessageDigest.getInstance(dpr).digest(byArray);
        }
        catch (Exception exception) {
            return new byte[0];
        }
    }

    static {
        dpr = nL.h("j0yzDGT0FQ==", -671877761);
        dpk = new int[]{324508639, 610839777, 1779033703, -1150833019, 1013904242, -1521486534, 1359893119, -1694144372};
        dpl = (1 << dpk.length) - 1;
    }
}

