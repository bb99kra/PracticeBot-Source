package com.sheldera.nexusnpc.api.command;

import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class CommandContext {
   protected String[] arS;
   protected final Set<Character> awk = new HashSet<>();
   private Location location = null;
   private final String[] awl;
   private final CommandSender awm;
   protected final Map<String, String> awn = new HashMap<>();
   private static final Pattern awo = Pattern.compile(CommandContext.awG);
   private static final Pattern awp = Pattern.compile(CommandContext.awH);
   private static final Splitter awq = Splitter.on(Pattern.compile(CommandContext.awH)).omitEmptyStrings();
   private static final Pattern awr = Pattern.compile(CommandContext.awI);

   public CommandContext(boolean var1, CommandSender var2, String[] var3) {
      this.awm = var2;
      this.awl = new String[var3.length];
      System.arraycopy(var3, 0, this.awl, 0, var3.length);
      boolean[] var4 = new boolean[var3.length];

      for (int var5 = 1; var5 < var3.length; var5++) {
         var3[var5] = var3[var5].trim();
         if (var3[var5].length() != 0) {
            if (var3[var5].charAt(0) != '{') {
               if (var3[var5].charAt(0) == '\'' || var3[var5].charAt(0) == '"' || var3[var5].charAt(0) == '`') {
                  char var12 = var3[var5].charAt(0);
                  String var15 = var3[var5].substring(1);
                  if (var15.length() > 0 && var15.charAt(var15.length() - 1) == var12) {
                     var3[var5] = var15.substring(0, var15.length() - 1);
                     var4[var5] = true;
                  } else {
                     for (int var8 = var5 + 1; var8 < var3.length; var8++) {
                        if (!var3[var8].isEmpty()) {
                           String var9 = var3[var8].trim();
                           var15 = var15 + aws + var9;
                           if (var9.charAt(var9.length() - 1) == var12) {
                              var3[var5] = var15.substring(0, var15.length() - 1);
                              var4[var5] = true;

                              for (int var10 = var5 + 1; var10 <= var8; var10++) {
                                 var3[var10] = "";
                              }
                              break;
                           }
                        }
                     }
                  }
               }
            } else {
               String var6 = var3[var5];

               for (int var7 = var5 + 1; var7 < var3.length && CharMatcher.is('{').countIn(var6) - CharMatcher.is('}').countIn(var6) != 0; var7++) {
                  var6 = var6 + aws + var3[var7];
                  var3[var7] = "";
               }

               var3[var5] = var6;
            }
         }
      }

      for (int var11 = 1; var11 < var3.length; var11++) {
         int var13 = var3[var11].length();
         if (var13 != 0 && !var4[var11]) {
            if (var11 + 1 < var3.length && var13 > 2 && awr.matcher(var3[var11]).matches()) {
               int var17 = var11 + 1;

               while (var3[var17].length() == 0) {
                  if (++var17 >= var3.length) {
                     var17 = -1;
                     break;
                  }
               }

               if (var17 != -1) {
                  this.awn.put(var3[var11].toLowerCase().substring(2), var3[var17]);
                  if (var1) {
                     var3[var11] = "";
                     var3[var17] = "";
                  }
               }
            } else if (awo.matcher(var3[var11]).matches()) {
               for (int var16 = 1; var16 < var3[var11].length(); var16++) {
                  this.awk.add(var3[var11].charAt(var16));
               }

               var3[var11] = "";
            }
         }
      }

      ArrayList var14 = new ArrayList();

      for (String var21 : var3) {
         var21 = var21.trim();
         if (var21 != null && !var21.isEmpty()) {
            var14.add(var21.trim());
         }
      }

      this.arS = var14.toArray(new String[0]);
   }

   public CommandContext(CommandSender var1, String[] var2) {
      this(true, var1, var2);
   }

   public CommandContext(String[] var1) {
      this(null, var1);
   }

   public int ky() {
      return this.arS.length - 1;
   }

   public String kz() {
      return this.arS[0];
   }

   public double getDouble(int var1) {
      return Double.parseDouble(this.arS[var1 + 1]);
   }

   public double getDouble(int var1, double var2) {
      return var1 + 1 < this.arS.length ? Double.parseDouble(this.arS[var1 + 1]) : var2;
   }

   public String bv(String var1) {
      return this.awn.get(var1);
   }

   public String k(String var1, String var2) {
      String var3 = this.awn.get(var1);
      return var3 == null ? var2 : var3;
   }

   public double bw(String var1) {
      return Double.parseDouble(this.awn.get(var1));
   }

   public double b(String var1, double var2) {
      String var4 = this.awn.get(var1);
      return var4 == null ? var2 : Double.parseDouble(var4);
   }

   public int bx(String var1) {
      return Integer.parseInt(this.awn.get(var1));
   }

   public int b(String var1, int var2) {
      String var3 = this.awn.get(var1);
      return var3 == null ? var2 : Integer.parseInt(var3);
   }

   public Set<Character> kA() {
      return this.awk;
   }

   public int by(String var1) {
      return this.d1(this.awn.get(var1));
   }

   public int c(String var1, int var2) {
      String var3 = this.awn.get(var1);
      return var3 == null ? var2 : this.d1(var3);
   }

   public int D(int var1) {
      return Integer.parseInt(this.arS[var1 + 1]);
   }

   public int z(int var1, int var2) {
      if (var1 + 1 < this.arS.length) {
         try {
            return Integer.parseInt(this.arS[var1 + 1]);
         } catch (NumberFormatException var4) {
         }
      }

      return var2;
   }

   public String E(int var1) {
      return this.a(var1, ' ');
   }

   public String a(int var1, char var2) {
      StringBuilder var3 = new StringBuilder(this.arS[++var1]);

      for (int var4 = var1 + 1; var4 < this.arS.length; var4++) {
         var3.append(var2).append(this.arS[var4]);
      }

      return var3.toString().trim();
   }

   public String[] aa(int var1, int var2) {
      String[] var3 = new String[this.arS.length - var1 + var2];
      System.arraycopy(this.arS, var1, var3, var2, this.arS.length - var1);
      return var3;
   }

   public String kB() {
      return Joiner.on(' ').join(this.awl);
   }

   public Location kC() {
      if (this.location != null) {
         return this.location;
      } else if (this.bz(awt)) {
         Entity var2 = Bukkit.getEntity(UUID.fromString(this.bv(awt)));
         return this.location = var2.getLocation();
      } else if (this.bz(awu)) {
         return this.location = this.d0(this.bv(awu));
      } else {
         Location var1 = null;
         if (this.awm instanceof Player) {
            var1 = ((Player)this.awm).getLocation();
         } else if (this.awm instanceof BlockCommandSender) {
            var1 = ((BlockCommandSender)this.awm).getBlock().getLocation();
         }

         return this.location = var1;
      }
   }

   public Location kD() {
      if (this.location != null) {
         return this.location;
      } else {
         Location var1 = null;
         if (this.awm instanceof Player) {
            var1 = ((Player)this.awm).getTargetBlock((Set<Material>)null, 64).getLocation();
         } else if (this.awm instanceof BlockCommandSender) {
            var1 = ((BlockCommandSender)this.awm).getBlock().getLocation();
         }

         return this.bz(awu) ? (this.location = this.d0(this.bv(awu))) : (this.location = var1);
      }
   }

   public String[] F(int var1) {
      String[] var2 = new String[this.arS.length - var1 - 1];
      System.arraycopy(this.arS, var1 + 1, var2, 0, this.arS.length - var1 - 1);
      return var2;
   }

   public String getString(int var1) {
      return this.arS[var1 + 1];
   }

   public String getString(int var1, String var2) {
      return var1 + 1 < this.arS.length ? this.arS[var1 + 1] : var2;
   }

   public int G(int var1) {
      return this.d1(this.arS[var1 + 1]);
   }

   public Map<String, String> kE() {
      return this.awn;
   }

   public boolean kF() {
      return this.awn.size() > 0 || this.awk.size() > 0;
   }

   public boolean c(String... var1) {
      for (String var5 : var1) {
         if (this.bz(var5)) {
            return true;
         }
      }

      return false;
   }

   public boolean a(char var1) {
      return this.awk.contains(var1);
   }

   public boolean bz(String var1) {
      return this.awn.containsKey(var1);
   }

   public int kG() {
      return this.arS.length;
   }

   public boolean c0(String var1) {
      return this.arS[0].equalsIgnoreCase(var1);
   }

   public EulerAngle c1(String var1) {
      Iterator var2 = Splitter.on(',').splitToStream(var1).map(var0 -> {
         if (var0.endsWith(awE)) {
            return Math.toRadians(Double.parseDouble(var0.substring(0, var0.length() - 1)));
         } else {
            if (var0.endsWith(awF)) {
               var0 = var0.substring(0, var0.length() - 1);
            }

            return Double.parseDouble(var0);
         }
      }).iterator();
      return new EulerAngle((Double)var2.next(), (Double)var2.next(), (Double)var2.next());
   }

   public Location d0(String var1) {
      Location var2 = null;
      if (this.awm instanceof Player) {
         var2 = ((Player)this.awm).getLocation();
      } else if (this.awm instanceof BlockCommandSender) {
         var2 = ((BlockCommandSender)this.awm).getBlock().getLocation();
      }

      if (awp.asPredicate().test(var1)) {
         return a(var2 != null ? var2.getWorld() : null, var1);
      } else if (var1.equals(awv) || var1.equals(aww)) {
         return var2;
      } else if (!var1.equals(awx)) {
         Player var3 = Bukkit.getPlayerExact(var1);
         if (var3 == null) {
            throw new CommandException(awz);
         } else {
            return var3.getLocation();
         }
      } else if (this.awm instanceof Player) {
         return ((Player)this.awm).getTargetBlock((Set<Material>)null, 64).getLocation();
      } else {
         throw new CommandException(awy);
      }
   }

   public int d1(String var1) {
      var1 = var1.trim();
      char var2 = Character.toLowerCase(var1.charAt(var1.length() - 1));
      if (Character.isDigit(var2)) {
         return Integer.parseInt(var1);
      } else {
         int var3 = 1;
         if (var2 == 's') {
            var3 = 20;
         }

         if (var2 == 'm') {
            var3 = 1200;
         }

         if (var2 == 'h') {
            var3 = 72000;
         }

         if (var2 == 'd') {
            var3 = 1728000;
         }

         return (int)Math.ceil(Double.parseDouble(var1.substring(0, var1.length() - 1)) * var3);
      }
   }

   public static Location a(World var0, String var1) {
      boolean var2 = var1.startsWith(awA);
      String[] var3 = (String[])Iterables.toArray(awq.split(var1.replaceFirst(awA, "")), String.class);
      String var4 = var0 != null ? var0.getName() : "";
      double var5 = 0.0;
      double var7 = 0.0;
      double var9 = 0.0;
      float var11 = 0.0F;
      float var12 = 0.0F;
      switch (var3.length) {
         case 6:
            if (var2) {
               var4 = var3[5].replaceFirst(awB, "");
            } else {
               var12 = Float.parseFloat(var3[5]);
            }
         case 5:
            if (var2) {
               var12 = Float.parseFloat(var3[4]);
            } else {
               var11 = Float.parseFloat(var3[4]);
            }
         case 4:
            if (var2 && var3.length > 4) {
               var11 = Float.parseFloat(var3[3]);
            } else {
               var4 = var3[3].replaceFirst(awB, "");
            }
         case 3:
            var5 = Double.parseDouble(var3[0]);
            var7 = Double.parseDouble(var3[1]);
            var9 = Double.parseDouble(var3[2]);
            World var13 = Bukkit.getWorld(var4);
            if (var13 == null) {
               throw new CommandException(awC);
            }

            return new Location(var13, var5, var7, var9, var11, var12);
         default:
            throw new CommandException(awC);
      }
   }

   public static Quaternionf e0(String var0) {
      String[] var1 = var0.split(awD);
      return new Quaternionf(Double.parseDouble(var1[0]), Double.parseDouble(var1[1]), Double.parseDouble(var1[2]), Double.parseDouble(var1[3]));
   }

   public static Vector e1(String var0) {
      String[] var1 = var0.split(awD);
      return new Vector(Double.parseDouble(var1[0]), Double.parseDouble(var1[1]), Double.parseDouble(var1[2]));
   }

   public static Vector3f f0(String var0) {
      String[] var1 = var0.split(awD);
      return new Vector3f().set(Double.parseDouble(var1[0]), Double.parseDouble(var1[1]), Double.parseDouble(var1[2]));
   }
}
