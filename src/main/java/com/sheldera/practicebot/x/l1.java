package com.sheldera.practicebot.x;

public class l1 {
   static final int co = 5;
   static final int cp = 32;
   private static final int cq = 31;
   private static final long cr = 4294967295L;
   private static final long cs = -4294967296L;
   private static final int ct = 4;
   static int cu = 0;
   static int cv = 0;
   static int cw = 0;
   static int cx = 0;
   static long cy = 0L;

   public static long a(int[] var0, int var1, int var2) {
      int var3 = var1 >>> 5;
      long var4 = var0[var3] & 4294967295L;
      int var6 = (var1 & 31) + var2;
      if (var6 <= 32) {
         var4 >>>= 32 - var6;
      } else {
         var6 -= 32;
         var4 <<= 32;
         var4 |= var0[var3 + 1] & 4294967295L;
         if (var6 <= 32) {
            var4 >>>= 32 - var6;
         } else {
            var6 -= 32;
            int var7 = var0[var3 + 2] >>> 32 - var6;
            var4 <<= var6;
            var4 |= var7 & 4294967295L;
         }
      }

      return var4 & ~(-1L << var2);
   }

   public static void a(int[] var0, int var1, int var2, long var3) {
      int var5 = var1 >>> 5;
      int var6 = 32 - (var1 & 31);

      for (int var7 = 0; var7 < var2; var5++) {
         long var8 = (1L << var6) - 1L;
         int var10 = var6;
         if (var7 + var6 > var2) {
            int var11 = var7 + var6 - var2;
            long var12 = (1L << var11) - 1L;
            var8 &= ~var12;
            var10 = var6 - var11;
         }

         var0[var5] &= (int)(~var8);
         int var16 = var2 - (var7 + var6);
         long var17 = var16 > 0 ? var3 >>> var16 : var3 << -var16;
         long var14 = (1L << var6) - 1L;
         var17 &= var14;
         var0[var5] |= (int)var17;
         var7 += var10;
         var6 = 32;
      }
   }

   public static void b(int[] var0, int var1, int var2) {
      if (var2 != 0) {
         cx++;
         long var3 = System.currentTimeMillis();
         int var5 = var0.length * 32 - var1 - var2;

         for (int var6 = 0; var6 < var5; var6++) {
            int var7 = var0.length * 32 - var2 - var6 - 1;
            int var8 = var0.length * 32 - var6 - 1;
            a(var0, var8, a(var0, var7));
         }

         long var9 = System.currentTimeMillis();
         cy += var9 - var3;
      }
   }

   public static void c(int[] var0, int var1, int var2) {
      if (var2 != 0 && var1 + var2 < var0.length * 32) {
         int var3 = var1 >>> 5;
         int var4 = var1 & 31;
         int var5 = var1 + var2 >>> 5;
         int var6 = var1 + var2 & 31;
         int var7 = var2 & 31;
         int var8 = var2 >>> 5;
         if (var7 > 0) {
            for (int var9 = var0.length - 1; var9 > var5; var9--) {
               var0[var9] = var0[var9 - var8] >>> var7 | var0[var9 - var8 - 1] << -var7;
            }
         } else {
            for (int var12 = var0.length - 1; var12 > var5; var12--) {
               var0[var12] = var0[var12 - var8];
            }
         }

         int var13 = (int)(4294967295L >>> var6);
         if (var6 < var4) {
            int var10 = var0[var3 + 1];
            var0[var5] = var0[var5] & ~var13 | Integer.rotateRight(var0[var3], var7) & var13;
            int var11 = var13 >>> -var4;
            var0[var5] = var0[var5] & ~var11 | var10 >>> var7 & var11;
         } else {
            var0[var5] = var0[var5] & ~var13 | Integer.rotateRight(var0[var3], var7) & var13;
         }
      }
   }

   public static void d(int[] var0, int var1, int var2) {
      if (var2 != 0) {
         cx++;
         long var3 = System.currentTimeMillis();
         int var5 = (int)Math.ceil(var2 / 32.0);
         int var6 = var1 >> 5;
         int var7 = var0.length - (var6 + var5);
         int var8 = var0[var0.length - var5];
         if (var7 != 0) {
            System.arraycopy(var0, var6, var0, var6 + var5, var7);
            int var9 = var5 * 32 - var2;
            f(var0, var1 + var2, var9);
            int var10 = 32 - var9;
            b(new int[]{var8}, 0, var0, (var0.length - 1) * 32 + var10, var9);
         } else {
            int var12 = var1 & 31;
            if (var1 + var2 < var0.length * 32) {
               int var14 = var1 + var2 & 31;
               int var11 = 32 - var14;
               b(new int[]{var8}, var12, var0, (var0.length - 1) * 32 + var14, var11);
            }
         }

         long var13 = System.currentTimeMillis();
         cy += var13 - var3;
      }
   }

   public static void e(int[] var0, int var1, int var2) {
      if (var2 != 0) {
         b(var0, var1 + var2, var0, var1, var0.length * 32 - var1 - var2);
      }
   }

   public static void f(int[] var0, int var1, int var2) {
      if (var2 != 0 && var1 + var2 < var0.length * 32) {
         int var3 = var1 + var2 >>> 5;
         int var4 = var1 + var2 & 31;
         int var5 = var1 >>> 5;
         int var6 = var1 & 31;
         int var7 = var2 & 31;
         int var8 = (int)(4294967295L >>> var6);
         if (var6 <= var4) {
            var0[var5] = (var0[var5] & ~var8 | Integer.rotateLeft(var0[var3], var7) & var8) & (int)(4294967295L << var7);
         } else {
            var0[var5] = var0[var5] & ~var8 | Integer.rotateLeft(var0[var3], var7) & var8;
            var0[++var5] = var0[var3] << var7;
            var0[var5] &= (int)(4294967295L << 32 - var6);
         }

         if (var7 > 0) {
            for (int var9 = var3 + 1; var9 < var0.length; var9++) {
               var0[var5] |= var0[var9] >>> -var7;
               var0[++var5] = var0[var9] << var7;
            }
         } else {
            for (int var10 = var3 + 1; var10 < var0.length; var10++) {
               var0[++var5] = var0[var10] << var7;
            }
         }
      }
   }

   public static void a(int[] var0, int var1, int[] var2, int var3, int var4) {
      if (var4 != 0) {
         if (var1 < var3) {
            a(var0, var1, var2, var3, var4);
         } else {
            int var5 = var1 >>> 5;
            int var6 = var1 + var4 - 1 >>> 5;
            int var7 = var1 & 31;
            int var8 = var3 >>> 5;
            int var9 = var3 & 31;
            int var10 = var1 - var3 & 31;
            int var11 = (int)(4294967295L >>> var9);
            int var12 = var0[var5];
            if (var9 <= var7) {
               if (var9 + var4 < 32) {
                  throw new UnsupportedOperationException();
               }

               var2[var8] &= ~var11;
               var2[var8] |= Integer.rotateLeft(var12, var10) & var11;
               var2[var8] &= (int)(4294967295L << var10);
            } else {
               var2[var8] &= ~var11;
               var2[var8] |= Integer.rotateLeft(var12, var10) & var11;
               var2[++var8] = var12 << var10;
               var2[var8] &= (int)(4294967295L << 32 - var9);
            }

            if (var6 > var5) {
               int var13 = (int)(4294967295L << var10);

               for (int var14 = var5 + 1; var14 < var6; var14++) {
                  var2[var8] |= Integer.rotateLeft(var0[var14], var10) & ~var13;
                  var2[++var8] = var0[var14] << var10 & var13;
               }

               int var21 = var7 + var4 & 31;
               int var15 = var9 + var4 & 31;
               int var16 = var0[var6];
               if (var21 <= var15) {
                  int var17 = (int)(var15 == 0 ? 4294967295L : ~(4294967295L >>> var15));
                  int var18 = (int)(4294967295L >>> var15 - var21);
                  int var19 = var17 & var18;
                  if (var10 == 0) {
                     var8++;
                  }

                  var2[var8] &= ~var19;
                  var2[var8] |= Integer.rotateLeft(var16, var10) & var19;
                  var2[var8] &= (int)(4294967295L << var10);
               } else {
                  int var22 = (int)(~(4294967295L >>> var15));
                  int var23 = (int)(4294967295L >>> var15 - var21 + 32);
                  int var24 = Integer.rotateLeft(var16, var10);
                  var2[var8] &= ~var23;
                  var2[var8] |= var24 & var23;
                  var2[++var8] = var2[var8] & ~var22;
                  var2[var8] |= var24 & var22;
               }
            }
         }
      }
   }

   public static void b(int[] param0, int param1, int[] param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: No common supertype for ternary expression
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.getExprType(FunctionExprent.java:223)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.checkExprTypeBounds(FunctionExprent.java:371)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:140)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:121)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:302)
      //
      // Bytecode:
      // 000: iload 4
      // 002: ifne 006
      // 005: return
      // 006: lconst_0
      // 007: lstore 5
      // 009: iload 1
      // 00a: bipush 5
      // 00b: iushr
      // 00c: istore 7
      // 00e: bipush 32
      // 010: iload 1
      // 011: bipush 31
      // 013: iand
      // 014: isub
      // 015: istore 8
      // 017: iload 3
      // 018: bipush 5
      // 019: iushr
      // 01a: istore 9
      // 01c: iload 3
      // 01d: bipush 31
      // 01f: iand
      // 020: istore 10
      // 022: bipush 32
      // 024: iload 3
      // 025: bipush 31
      // 027: iand
      // 028: isub
      // 029: istore 11
      // 02b: bipush 0
      // 02c: istore 12
      // 02e: iload 4
      // 030: istore 13
      // 032: bipush 0
      // 033: istore 14
      // 035: bipush 0
      // 036: istore 15
      // 038: iload 8
      // 03a: bipush 32
      // 03c: if_icmpeq 078
      // 03f: lconst_1
      // 040: iload 8
      // 042: lshl
      // 043: lconst_1
      // 044: lsub
      // 045: lstore 16
      // 047: lload 5
      // 049: aload 0
      // 04a: iload 7
      // 04c: iaload
      // 04d: i2l
      // 04e: lload 16
      // 050: land
      // 051: lor
      // 052: lstore 5
      // 054: iload 8
      // 056: istore 12
      // 058: iload 8
      // 05a: istore 14
      // 05c: iinc 7 1
      // 05f: iload 14
      // 061: iload 13
      // 063: if_icmple 078
      // 066: lload 5
      // 068: iload 14
      // 06a: iload 13
      // 06c: isub
      // 06d: lushr
      // 06e: lstore 5
      // 070: iload 13
      // 072: istore 14
      // 074: iload 13
      // 076: istore 12
      // 078: lconst_1
      // 079: iload 11
      // 07b: lshl
      // 07c: lconst_1
      // 07d: lsub
      // 07e: lstore 16
      // 080: lload 16
      // 082: ldc2_w -1
      // 085: lxor
      // 086: lstore 16
      // 088: iload 11
      // 08a: iload 4
      // 08c: if_icmpge 094
      // 08f: iload 11
      // 091: goto 096
      // 094: iload 4
      // 096: istore 18
      // 098: bipush 0
      // 099: istore 19
      // 09b: bipush 0
      // 09c: istore 20
      // 09e: iload 19
      // 0a0: ifeq 0a8
      // 0a3: iload 20
      // 0a5: ifne 1c5
      // 0a8: iload 14
      // 0aa: iload 13
      // 0ac: if_icmpge 0fa
      // 0af: lload 5
      // 0b1: bipush 32
      // 0b3: lshl
      // 0b4: lstore 5
      // 0b6: lload 5
      // 0b8: aload 0
      // 0b9: iload 7
      // 0bb: iaload
      // 0bc: i2l
      // 0bd: ldc2_w 4294967295
      // 0c0: land
      // 0c1: lor
      // 0c2: lstore 5
      // 0c4: iinc 14 32
      // 0c7: iinc 12 32
      // 0ca: iload 14
      // 0cc: iload 13
      // 0ce: if_icmplt 0fd
      // 0d1: bipush 1
      // 0d2: istore 19
      // 0d4: iload 14
      // 0d6: iload 13
      // 0d8: if_icmple 0fd
      // 0db: iload 14
      // 0dd: iload 13
      // 0df: isub
      // 0e0: istore 21
      // 0e2: lload 5
      // 0e4: iload 21
      // 0e6: lushr
      // 0e7: lstore 5
      // 0e9: iload 14
      // 0eb: iload 21
      // 0ed: isub
      // 0ee: istore 14
      // 0f0: iload 12
      // 0f2: iload 21
      // 0f4: isub
      // 0f5: istore 12
      // 0f7: goto 0fd
      // 0fa: bipush 1
      // 0fb: istore 19
      // 0fd: iload 10
      // 0ff: iload 12
      // 101: iadd
      // 102: bipush 32
      // 104: if_icmpge 10a
      // 107: goto 1c5
      // 10a: lload 5
      // 10c: lstore 21
      // 10e: lload 21
      // 110: iload 12
      // 112: iload 18
      // 114: isub
      // 115: lushr
      // 116: lstore 21
      // 118: iload 18
      // 11a: iload 12
      // 11c: if_icmple 138
      // 11f: lload 5
      // 121: iload 18
      // 123: iload 12
      // 125: isub
      // 126: lshl
      // 127: lstore 21
      // 129: ldc2_w -1
      // 12c: iload 18
      // 12e: iload 12
      // 130: isub
      // 131: lshl
      // 132: ldc2_w -1
      // 135: lxor
      // 136: lstore 16
      // 138: aload 2
      // 139: iload 9
      // 13b: dup2
      // 13c: iaload
      // 13d: lload 16
      // 13f: l2i
      // 140: iand
      // 141: iastore
      // 142: lload 21
      // 144: ldc2_w 4294967295
      // 147: land
      // 148: lstore 21
      // 14a: bipush 32
      // 14c: istore 11
      // 14e: aload 2
      // 14f: iload 9
      // 151: dup2
      // 152: iaload
      // 153: lload 21
      // 155: l2i
      // 156: ior
      // 157: iastore
      // 158: lconst_0
      // 159: lstore 16
      // 15b: iload 15
      // 15d: iload 18
      // 15f: iadd
      // 160: istore 15
      // 162: iload 12
      // 164: iload 18
      // 166: isub
      // 167: istore 12
      // 169: bipush 32
      // 16b: istore 18
      // 16d: iload 12
      // 16f: bipush 32
      // 171: if_icmple 1af
      // 174: iinc 9 1
      // 177: lload 5
      // 179: lstore 21
      // 17b: lload 21
      // 17d: iload 12
      // 17f: iload 18
      // 181: isub
      // 182: lushr
      // 183: lstore 21
      // 185: aload 2
      // 186: iload 9
      // 188: dup2
      // 189: iaload
      // 18a: lload 16
      // 18c: l2i
      // 18d: iand
      // 18e: iastore
      // 18f: lload 21
      // 191: ldc2_w 4294967295
      // 194: land
      // 195: lstore 21
      // 197: aload 2
      // 198: iload 9
      // 19a: dup2
      // 19b: iaload
      // 19c: lload 21
      // 19e: l2i
      // 19f: ior
      // 1a0: iastore
      // 1a1: iload 15
      // 1a3: iload 18
      // 1a5: iadd
      // 1a6: istore 15
      // 1a8: iload 12
      // 1aa: iload 18
      // 1ac: isub
      // 1ad: istore 12
      // 1af: iinc 7 1
      // 1b2: iinc 9 1
      // 1b5: iload 13
      // 1b7: iload 15
      // 1b9: isub
      // 1ba: bipush 32
      // 1bc: if_icmpgt 1c2
      // 1bf: bipush 1
      // 1c0: istore 20
      // 1c2: goto 09e
      // 1c5: iload 15
      // 1c7: iload 13
      // 1c9: if_icmpge 221
      // 1cc: iload 13
      // 1ce: iload 15
      // 1d0: isub
      // 1d1: istore 21
      // 1d3: iload 15
      // 1d5: ifne 1fb
      // 1d8: ldc2_w 4294967295
      // 1db: iload 21
      // 1dd: lushr
      // 1de: ldc2_w -4294967296
      // 1e1: lor
      // 1e2: lstore 16
      // 1e4: lload 16
      // 1e6: bipush 32
      // 1e8: iload 11
      // 1ea: isub
      // 1eb: lushr
      // 1ec: lstore 16
      // 1ee: lload 5
      // 1f0: iload 11
      // 1f2: iload 21
      // 1f4: isub
      // 1f5: lshl
      // 1f6: lstore 5
      // 1f8: goto 20d
      // 1fb: ldc2_w 4294967295
      // 1fe: iload 21
      // 200: lushr
      // 201: lstore 16
      // 203: lload 5
      // 205: bipush 32
      // 207: iload 21
      // 209: isub
      // 20a: lshl
      // 20b: lstore 5
      // 20d: aload 2
      // 20e: iload 9
      // 210: dup2
      // 211: iaload
      // 212: lload 16
      // 214: l2i
      // 215: iand
      // 216: iastore
      // 217: aload 2
      // 218: iload 9
      // 21a: dup2
      // 21b: iaload
      // 21c: lload 5
      // 21e: l2i
      // 21f: ior
      // 220: iastore
      // 221: return
   }

   public static boolean a(int[] var0, int var1) {
      int var2 = var1 >>> 5;
      var1 &= 31;
      return (var0[var2] & 1L << 31 - var1) != 0L;
   }

   public static void a(int[] var0, int var1, boolean var2) {
      int var3 = var1 >>> 5;
      var1 &= 31;
      if (var2) {
         var0[var3] |= (int)(1L << 31 - var1);
      } else {
         var0[var3] &= (int)(~(1L << 31 - var1));
      }
   }

   public static int a(int[] var0, int var1, int var2, long var3, int var5, int var6) {
      int var7 = var5 + var6;
      int var8 = 0;
      int var9 = var2 - 1;

      while (var8 <= var9) {
         int var10 = var8 + var9 >>> 1;
         long var11 = a(var0, var10 * var7 + var1, var5);
         if (var11 < var3) {
            var8 = var10 + 1;
         } else {
            if (var11 <= var3) {
               return var10;
            }

            var9 = var10 - 1;
         }
      }

      return -(var8 + 1);
   }

   public static int s(int var0) {
      int var1 = var0 + 63 >>> 6;
      return var1 << 1;
   }

   public static int[] b(int[] var0, int var1) {
      int[] var2 = new int[s(var1)];
      System.arraycopy(var0, 0, var2, 0, var0.length);
      return var2;
   }

   public static int[] t(int var0) {
      return new int[s(var0)];
   }

   public static int[] c(int[] var0, int var1) {
      return d(var0, var1) ? var0 : b(var0, var1);
   }

   public static boolean d(int[] var0, int var1) {
      return var0.length * 32 >= var1;
   }

   public static int[] e(int[] var0, int var1) {
      int var2 = s(var1);
      if (var0.length == var2) {
         return var0;
      } else {
         int[] var3 = new int[var2];
         System.arraycopy(var0, 0, var3, 0, var2);
         return var3;
      }
   }

   public static int a(int[] var0) {
      return var0.length * 4;
   }

   public static int u(int var0) {
      return var0 * 4;
   }

   public static String i(long var0) {
      return b(var0, 32);
   }

   public static String b(long var0, int var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var2; var4++) {
         long var5 = 1L << (int)(var2 - var4 - 1);
         if ((var0 & var5) != 0L) {
            var3.append("1");
         } else {
            var3.append("0");
         }

         if ((var4 + 1) % 8 == 0 && var4 + 1 < var2) {
            var3.append('.');
         }
      }

      return var3.toString();
   }

   public static String l(long[] var0) {
      return e(var0, 64);
   }

   public static String e(long[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (long var6 : var0) {
         var2.append(b(var6, var1));
         var2.append(", ");
      }

      return var2.toString();
   }

   public static String f(int[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      int[] var3 = var0;
      int var4 = var0.length;

      for (int var5 = 0; var5 < var4; var5++) {
         long var6 = var3[var5];
         var2.append(b(var6, var1));
         var2.append(", ");
      }

      return var2.toString();
   }

   public static String b(int[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var5 : var0) {
         var1.append(b(var5, 32));
         var1.append(", ");
      }

      return var1.toString();
   }

   public static String F() {
      return "Array create: " + k1.cu + "  exp:" + k1.cv + "  trm:" + k1.cw + "  oldRS:" + k1.cx + " / " + k1.cG;
   }
}
