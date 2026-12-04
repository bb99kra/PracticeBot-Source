/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class nL {
    private static final byte[] caq = new byte[]{45, 113, 6, 74, 85, 25, 99, 15, 52, 108, 34, 94, 122, 19, 72, 1};
    private static final byte[] car = new byte[]{-45, 78, 88, 82, 1};
    private static final int cas = 12;

    private nL() {
    }

    public static String h(String string, int n2) {
        byte[] byArray = Base64.getDecoder().decode(string);
        nL.b(byArray, n2);
        return new String(byArray, StandardCharsets.UTF_8);
    }

    public static InputStream a(InputStream inputStream) {
        byte[] byArray;
        if (inputStream == null) {
            return null;
        }
        try (Object object = inputStream;){
            byArray = inputStream.readAllBytes();
        }
        if (!nL.d(byArray)) {
            return new ByteArrayInputStream(byArray);
        }
        try {
            object = Arrays.copyOfRange(byArray, car.length, car.length + 12);
            byte[] byArray2 = Arrays.copyOfRange(byArray, car.length + 12, byArray.length);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, (Key)new SecretKeySpec(caq, "AES"), new GCMParameterSpec(128, (byte[])object));
            return new ByteArrayInputStream(cipher.doFinal(byArray2));
        }
        catch (GeneralSecurityException generalSecurityException) {
            throw new IOException("Invalid protected resource", generalSecurityException);
        }
    }

    private static void b(byte[] byArray, int n2) {
        int n3 = n2;
        int n4 = 0;
        while (n4 < byArray.length) {
            n3 ^= n3 << 13;
            n3 ^= n3 >>> 17;
            n3 ^= n3 << 5;
            int n5 = n4++;
            byArray[n5] = (byte)(byArray[n5] ^ (byte)(n3 ^ n3 >>> 8 ^ n3 >>> 16 ^ n3 >>> 24));
        }
    }

    private static boolean d(byte[] byArray) {
        if (byArray.length < car.length + 12 + 16) {
            return false;
        }
        for (int i2 = 0; i2 < car.length; ++i2) {
            if (byArray[i2] == car[i2]) continue;
            return false;
        }
        return true;
    }
}

