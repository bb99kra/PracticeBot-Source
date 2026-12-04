package com.sheldera.practicebot.x;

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
   private static final int[] dpk = new int[]{324508639, 610839777, 1779033703, -1150833019, 1013904242, -1521486534, 1359893119, -1694144372};
   private static final int dpl = (1 << dpk.length) - 1;
   private final SecureRandom dpm = new SecureRandom();
   private byte[] dpn = new byte[0];
   private byte[] dpo = new byte[0];
   private byte[][] dpp = new byte[0][];
   private volatile int dpq;

   public synchronized void a(String var1, String var2, String var3, String var4) {
      this.clear();
      if (var1 != null && !var1.isBlank() && var3 != null && !var3.isBlank()) {
         this.dpo = new byte[32];
         this.dpm.nextBytes(this.dpo);
         this.dpn = f((var1 + "|" + var2 + "|" + var3 + "|" + var4).getBytes(StandardCharsets.UTF_8));
         this.dpp = new byte[dpk.length][];

         for (int var5 = 0; var5 < dpk.length; var5++) {
            this.dpp[var5] = this.dl(dpk[var5]);
         }

         if (this.Om()) {
            this.dpq = dpl;
         }
      }
   }

   public boolean cj(int var1) {
      int var2 = dm(var1);
      return var2 >= 0 && (this.dpq & 1 << var2) != 0;
   }

   public synchronized boolean Ol() {
      if (!this.Om()) {
         this.dpq = 0;
         return false;
      } else {
         this.dpq = dpl;
         return true;
      }
   }

   public synchronized void clear() {
      this.dpq = 0;
      Arrays.fill(this.dpn, (byte)0);
      Arrays.fill(this.dpo, (byte)0);

      for (byte[] var4 : this.dpp) {
         if (var4 != null) {
            Arrays.fill(var4, (byte)0);
         }
      }

      this.dpn = new byte[0];
      this.dpo = new byte[0];
      this.dpp = new byte[0][];
   }

   private boolean Om() {
      if (this.dpn.length != 0 && this.dpo.length != 0 && this.dpp.length == dpk.length) {
         for (int var1 = 0; var1 < dpk.length; var1++) {
            byte[] var2 = this.dpp[var1];
            if (var2 == null) {
               return false;
            }

            byte[] var3 = this.dl(dpk[var1]);

            try {
               if (!MessageDigest.isEqual(var3, var2)) {
                  return false;
               }
            } finally {
               Arrays.fill(var3, (byte)0);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private byte[] dl(int var1) {
      ByteBuffer var2 = ByteBuffer.allocate(this.dpn.length + this.dpo.length + 8);
      var2.put(this.dpn);
      var2.put(this.dpo);
      var2.putInt(var1);
      var2.putInt(Integer.rotateLeft(var1 ^ -1009589776, var1 & 15));
      return f(var2.array());
   }

   private static int dm(int var0) {
      if (var0 == 324508639) {
         return 0;
      } else if (var0 == 610839777) {
         return 1;
      } else if (var0 == 1779033703) {
         return 2;
      } else if (var0 == -1150833019) {
         return 3;
      } else if (var0 == 1013904242) {
         return 4;
      } else if (var0 == -1521486534) {
         return 5;
      } else if (var0 == 1359893119) {
         return 6;
      } else {
         return var0 == -1694144372 ? 7 : -1;
      }
   }

   private static byte[] f(byte[] var0) {
      try {
         return MessageDigest.getInstance(dpr).digest(var0);
      } catch (Exception var2) {
         return new byte[0];
      }
   }
}
