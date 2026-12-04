package com.sheldera.practicebot.x;

public class l0 {
   public static final int cj = 3;
   public static final int ck = 8;
   public static final int cl = 7;
   public static final int cm = 255;
   public static final int cn = 65280;

   public static long a(byte[] var0, int var1, int var2) {
      int var3 = var1 >>> 3;
      int var4 = 8 - (var1 & 7);
      long var5 = 0L;

      for (int var7 = 0; var7 < var2; var3++) {
         int var8 = (1 << var4) - 1;
         if (var7 + var4 > var2) {
            int var9 = var7 + var4 - var2;
            int var10 = (1 << var9) - 1;
            var8 &= ~var10;
            var7 += 100000;
            var5 <<= 8 - var9;
            var5 |= (var0[var3] & var8) >>> var9;
         } else {
            var7 += var4;
            var5 <<= 8;
            var5 |= var0[var3] & var8;
         }

         var4 = 8;
      }

      return var5;
   }

   public static void a(byte[] var0, int var1, int var2, long var3) {
      int var5 = var1 >>> 3;
      int var6 = 8 - (var1 & 7);

      for (int var7 = 0; var7 < var2; var5++) {
         int var8 = (1 << var6) - 1;
         int var9 = var6;
         if (var7 + var6 > var2) {
            int var10 = var7 + var6 - var2;
            int var11 = (1 << var10) - 1;
            var8 &= ~var11;
            var9 = var6 - var10;
         }

         var0[var5] &= (byte)(~var8);
         int var15 = var2 - (var7 + var6);
         long var16 = var15 > 0 ? var3 >>> var15 : var3 << -var15;
         long var13 = (1L << var6) - 1L;
         var16 &= var13;
         var0[var5] |= (byte)var16;
         var7 += var9;
         var6 = 8;
      }
   }

   public static void b(byte[] var0, int var1, int var2) {
      if (var2 != 0) {
         if (var2 < 0) {
            throw new IllegalArgumentException();
         } else {
            int var3 = var0.length * 8 - var1 - var2;

            for (int var4 = 0; var4 < var3; var4++) {
               int var5 = var0.length * 8 - var2 - var4 - 1;
               int var6 = var0.length * 8 - var4 - 1;
               a(var0, var6, a(var0, var5));
            }
         }
      }
   }

   public static void c(byte[] var0, int var1, int var2) {
      if (var2 != 0) {
         if (var2 < 0) {
            throw new IllegalArgumentException();
         } else {
            a(var0, var1 + var2, var0, var1, var0.length * 8 - var1 - var2);
         }
      }
   }

   public static void a(byte[] var0, int var1, byte[] var2, int var3) {
      int var4 = var0.length * 8 - var1;
      a(var0, var1, var2, var3, var4);
   }

   public static void a(byte[] param0, int param1, byte[] param2, int param3, int param4) {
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
      // 006: bipush 0
      // 007: istore 5
      // 009: iload 1
      // 00a: iflt 011
      // 00d: iload 3
      // 00e: ifge 035
      // 011: new java/lang/IllegalArgumentException
      // 014: dup
      // 015: new java/lang/StringBuilder
      // 018: dup
      // 019: invokespecial java/lang/StringBuilder.<init> ()V
      // 01c: ldc "s="
      // 01e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 021: iload 1
      // 022: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 025: ldc " t="
      // 027: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02a: iload 3
      // 02b: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 02e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 031: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 034: athrow
      // 035: iload 1
      // 036: iload 4
      // 038: iadd
      // 039: aload 0
      // 03a: arraylength
      // 03b: bipush 8
      // 03d: imul
      // 03e: if_icmpgt 04d
      // 041: iload 3
      // 042: iload 4
      // 044: iadd
      // 045: aload 2
      // 046: arraylength
      // 047: bipush 8
      // 049: imul
      // 04a: if_icmple 07b
      // 04d: new java/lang/IllegalArgumentException
      // 050: dup
      // 051: new java/lang/StringBuilder
      // 054: dup
      // 055: invokespecial java/lang/StringBuilder.<init> ()V
      // 058: ldc "s="
      // 05a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 05d: iload 1
      // 05e: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 061: ldc " t="
      // 063: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 066: iload 3
      // 067: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 06a: ldc " len="
      // 06c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 06f: iload 4
      // 071: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 074: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 077: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 07a: athrow
      // 07b: lconst_0
      // 07c: lstore 6
      // 07e: iload 1
      // 07f: bipush 3
      // 080: iushr
      // 081: istore 8
      // 083: bipush 8
      // 085: iload 1
      // 086: bipush 7
      // 088: iand
      // 089: isub
      // 08a: istore 9
      // 08c: iload 3
      // 08d: bipush 3
      // 08e: iushr
      // 08f: istore 10
      // 091: iload 3
      // 092: bipush 7
      // 094: iand
      // 095: istore 11
      // 097: bipush 8
      // 099: iload 3
      // 09a: bipush 7
      // 09c: iand
      // 09d: isub
      // 09e: istore 12
      // 0a0: bipush 0
      // 0a1: istore 13
      // 0a3: iload 4
      // 0a5: istore 14
      // 0a7: bipush 0
      // 0a8: istore 15
      // 0aa: bipush 0
      // 0ab: istore 16
      // 0ad: iload 9
      // 0af: bipush 8
      // 0b1: if_icmpeq 0ed
      // 0b4: bipush 1
      // 0b5: iload 9
      // 0b7: ishl
      // 0b8: bipush 1
      // 0b9: isub
      // 0ba: istore 17
      // 0bc: lload 6
      // 0be: aload 0
      // 0bf: iload 8
      // 0c1: baload
      // 0c2: iload 17
      // 0c4: iand
      // 0c5: i2l
      // 0c6: lor
      // 0c7: lstore 6
      // 0c9: iload 9
      // 0cb: istore 13
      // 0cd: iload 9
      // 0cf: istore 15
      // 0d1: iinc 8 1
      // 0d4: iload 15
      // 0d6: iload 14
      // 0d8: if_icmple 0ed
      // 0db: lload 6
      // 0dd: iload 15
      // 0df: iload 14
      // 0e1: isub
      // 0e2: lushr
      // 0e3: lstore 6
      // 0e5: iload 14
      // 0e7: istore 15
      // 0e9: iload 14
      // 0eb: istore 13
      // 0ed: bipush 1
      // 0ee: iload 12
      // 0f0: ishl
      // 0f1: bipush 1
      // 0f2: isub
      // 0f3: istore 17
      // 0f5: iload 17
      // 0f7: bipush -1
      // 0f8: ixor
      // 0f9: istore 17
      // 0fb: iload 12
      // 0fd: iload 4
      // 0ff: if_icmpge 107
      // 102: iload 12
      // 104: goto 109
      // 107: iload 4
      // 109: istore 18
      // 10b: bipush 0
      // 10c: istore 19
      // 10e: bipush 0
      // 10f: istore 20
      // 111: iload 19
      // 113: ifeq 11b
      // 116: iload 20
      // 118: ifne 1d9
      // 11b: iload 15
      // 11d: iload 14
      // 11f: if_icmpge 16d
      // 122: lload 6
      // 124: bipush 8
      // 126: lshl
      // 127: lstore 6
      // 129: lload 6
      // 12b: aload 0
      // 12c: iload 8
      // 12e: baload
      // 12f: sipush 255
      // 132: iand
      // 133: i2l
      // 134: lor
      // 135: lstore 6
      // 137: iinc 15 8
      // 13a: iinc 13 8
      // 13d: iload 15
      // 13f: iload 14
      // 141: if_icmplt 170
      // 144: bipush 1
      // 145: istore 19
      // 147: iload 15
      // 149: iload 14
      // 14b: if_icmple 170
      // 14e: iload 15
      // 150: iload 14
      // 152: isub
      // 153: istore 21
      // 155: lload 6
      // 157: iload 21
      // 159: lushr
      // 15a: lstore 6
      // 15c: iload 15
      // 15e: iload 21
      // 160: isub
      // 161: istore 15
      // 163: iload 13
      // 165: iload 21
      // 167: isub
      // 168: istore 13
      // 16a: goto 170
      // 16d: bipush 1
      // 16e: istore 19
      // 170: iload 11
      // 172: iload 13
      // 174: iadd
      // 175: bipush 8
      // 177: if_icmpge 17d
      // 17a: goto 1d9
      // 17d: lload 6
      // 17f: lstore 21
      // 181: lload 21
      // 183: iload 13
      // 185: iload 18
      // 187: isub
      // 188: lushr
      // 189: lstore 21
      // 18b: aload 2
      // 18c: iload 10
      // 18e: dup2
      // 18f: baload
      // 190: iload 17
      // 192: i2b
      // 193: iand
      // 194: i2b
      // 195: bastore
      // 196: lload 21
      // 198: ldc2_w 255
      // 19b: land
      // 19c: lstore 21
      // 19e: bipush 8
      // 1a0: istore 12
      // 1a2: aload 2
      // 1a3: iload 10
      // 1a5: dup2
      // 1a6: baload
      // 1a7: lload 21
      // 1a9: l2i
      // 1aa: i2b
      // 1ab: ior
      // 1ac: i2b
      // 1ad: bastore
      // 1ae: bipush 0
      // 1af: istore 17
      // 1b1: iload 16
      // 1b3: iload 18
      // 1b5: iadd
      // 1b6: istore 16
      // 1b8: iload 13
      // 1ba: iload 18
      // 1bc: isub
      // 1bd: istore 13
      // 1bf: bipush 8
      // 1c1: istore 18
      // 1c3: iinc 8 1
      // 1c6: iinc 10 1
      // 1c9: iload 14
      // 1cb: iload 16
      // 1cd: isub
      // 1ce: bipush 8
      // 1d0: if_icmpgt 1d6
      // 1d3: bipush 1
      // 1d4: istore 20
      // 1d6: goto 111
      // 1d9: iload 16
      // 1db: iload 14
      // 1dd: if_icmpge 237
      // 1e0: iload 14
      // 1e2: iload 16
      // 1e4: isub
      // 1e5: istore 21
      // 1e7: iload 16
      // 1e9: ifne 20e
      // 1ec: sipush 255
      // 1ef: iload 21
      // 1f1: iushr
      // 1f2: ldc 65280
      // 1f4: ior
      // 1f5: istore 17
      // 1f7: iload 17
      // 1f9: bipush 8
      // 1fb: iload 12
      // 1fd: isub
      // 1fe: iushr
      // 1ff: istore 17
      // 201: lload 6
      // 203: iload 12
      // 205: iload 21
      // 207: isub
      // 208: lshl
      // 209: lstore 6
      // 20b: goto 220
      // 20e: sipush 255
      // 211: iload 21
      // 213: iushr
      // 214: istore 17
      // 216: lload 6
      // 218: bipush 8
      // 21a: iload 21
      // 21c: isub
      // 21d: lshl
      // 21e: lstore 6
      // 220: aload 2
      // 221: iload 10
      // 223: dup2
      // 224: baload
      // 225: iload 17
      // 227: i2b
      // 228: iand
      // 229: i2b
      // 22a: bastore
      // 22b: aload 2
      // 22c: iload 10
      // 22e: dup2
      // 22f: baload
      // 230: lload 6
      // 232: l2i
      // 233: i2b
      // 234: ior
      // 235: i2b
      // 236: bastore
      // 237: return
   }

   public static void b(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      if (var4 != 0) {
         boolean var5 = false;
         if (var1 >= 0 && var3 >= 0) {
            if (var1 + var4 <= var0.length * 8 && var3 + var4 <= var2.length * 8) {
               long var6 = 0L;
               int var8 = 8 - (var1 & 7);
               int var9 = var3 & 7;
               int var10 = 8 - (var3 & 7);
               boolean var11 = false;
               boolean var13 = false;
               boolean var14 = false;
               int var15 = var1 + var4 - 1 >>> 3;
               int var16 = var3 + var4 - 1 >>> 3;
               int var17 = var1 + var4 - 1 & 7;
               int var18 = var3 + var4 - 1 & 7;
               if (var17 != 7 && var17 + 1 - var4 >= 0) {
                  var6 = var0[var15] & 255;
                  long var19 = 255 >>> var4 | 0xFF00;
                  var19 >>>= var18 + 1 - var4;
                  var6 >>>= var18 - var17;
                  var6 &= ~var19;
                  var2[var16] &= (byte)var19;
                  var2[var16] |= (byte)var6;
               } else {
                  throw new RuntimeException();
               }
            } else {
               throw new IllegalArgumentException("s=" + var1 + " t=" + var3 + " len=" + var4);
            }
         } else {
            throw new IllegalArgumentException("s=" + var1 + " t=" + var3);
         }
      }
   }

   public static boolean a(byte[] var0, int var1) {
      int var2 = var1 >>> 3;
      var1 &= 7;
      return (var0[var2] & 1L << 7 - var1) != 0L;
   }

   public static void a(byte[] var0, int var1, boolean var2) {
      int var3 = var1 >>> 3;
      var1 &= 7;
      if (var2) {
         var0[var3] |= (byte)(1L << 7 - var1);
      } else {
         var0[var3] &= (byte)(~(1L << 7 - var1));
      }
   }

   public static int a(byte[] var0, int var1, int var2, int var3, int var4) {
      int var5 = 0;
      int var6 = var2 - 1;

      while (var5 <= var6) {
         int var7 = var5 + var6 >>> 1;
         long var8 = a(var0, var7 * var4 + var1, var4);
         if (var8 < var3) {
            var5 = var7 + 1;
         } else {
            if (var8 <= var3) {
               return var7;
            }

            var6 = var7 - 1;
         }
      }

      return -(var5 + 1);
   }

   public static String a(byte[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (byte var5 : var0) {
         for (int var6 = 0; var6 < 8; var6++) {
            long var7 = 1L << (int)(8 - var6 - 1);
            if ((var5 & var7) != 0L) {
               var1.append("1");
            } else {
               var1.append("0");
            }
         }

         var1.append(", ");
      }

      return var1.toString();
   }

   public static String i(long var0) {
      byte var2 = 32;
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < 32; var4++) {
         long var5 = 1L << 32 - var4 - 1;
         if ((var0 & var5) != 0L) {
            var3.append("1");
         } else {
            var3.append("0");
         }

         if (var4 % 8 == 0) {
            var3.append('.');
         }
      }

      return var3.toString();
   }
}
