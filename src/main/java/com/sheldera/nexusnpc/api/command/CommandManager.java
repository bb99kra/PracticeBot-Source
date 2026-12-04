package com.sheldera.nexusnpc.api.command;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.command.exception.NoPermissionsException;
import com.sheldera.nexusnpc.api.command.exception.ServerCommandException;
import com.sheldera.nexusnpc.api.command.exception.UnhandledCommandException;
import com.sheldera.nexusnpc.api.command.exception.WrappedCommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Paginator;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;
import org.joml.Quaternionfc;
import org.joml.Vector3fc;

public class CommandManager implements TabCompleter {
   private final Map<Class<? extends Annotation>, CommandAnnotationProcessor> awJ = Maps.newIdentityHashMap();
   private final Map<String, CommandManager$CommandInfo> awK = new HashMap<>();
   private TimeUnit awL;
   Injector awM;
   private Function<Command, String> awN;
   private static final String awO = nL.h("p/0UKXFu5UL1OrrCGUVRq+V6vPvFmQon3oGdIw==", 1316403647);
   private static final Logger awP = Logger.getLogger(CommandManager.class.getCanonicalName());
   private static boolean awQ = false;

   public CommandManager() {
      this.a(new RequirementsProcessor());
   }

   public void a(org.bukkit.command.Command var1, String[] var2, CommandSender var3, Object... var4) {
      String[] var5 = new String[var2.length + 1];
      System.arraycopy(var2, 0, var5, 1, var2.length);
      var5[0] = var1.getName().toLowerCase(Locale.ROOT);
      Object[] var6 = new Object[var4.length + 1];
      System.arraycopy(var4, 0, var6, 1, var4.length);
      this.a(var5, var3, var6);
   }

   private void a(String[] var1, CommandSender var2, Object[] var3) {
      String var4 = var1[0].toLowerCase(Locale.ROOT);
      String var5 = var1.length > 1 ? var1[1] : "";
      boolean var6 = var5.equalsIgnoreCase(awR);
      CommandManager$CommandInfo var7 = this.d(var4, var5);
      if (var7 == null || var7.axC == null) {
         if (var6) {
            this.a(var1, var2);
            return;
         }

         var7 = this.awK.get(var4 + awS);
      }

      if (var7 == null && var1.length > 2) {
         var7 = this.d(var4, var1[1], var1[2]);
      }

      if (var7 == null) {
         throw new UnhandledCommandException();
      } else if (!var7.axF && var2 instanceof ConsoleCommandSender) {
         throw new ServerCommandException();
      } else if (!this.a(var7, var2)) {
         throw new NoPermissionsException();
      } else {
         Command var8 = var7.axB;
         if (var8.kt()) {
            NPC var9 = var3.length > 2 && var3[2] instanceof NPC ? (NPC)var3[2] : null;

            for (int var10 = 1; var10 < var1.length; var10++) {
               var1[var10] = Placeholders.a(var1[var10], var2, var9);
            }
         }

         CommandContext var19 = new CommandContext(var2, var1);
         if (var8.ku() && !var19.kF()) {
            throw new CommandUsageException("", this.a(var1, var8));
         } else if (var19.ky() < var8.kr()) {
            throw new CommandUsageException(awT, this.a(var1, var8));
         } else if (var8.kq() != -1 && var19.ky() > var8.kq()) {
            throw new CommandUsageException(awU, this.a(var1, var8));
         } else {
            if (!var8.ko().contains(awV)) {
               for (char var11 : var19.kA()) {
                  if (var8.ko().indexOf(String.valueOf(var11)) == -1) {
                     throw new CommandUsageException(awW + var11, this.a(var1, var8));
                  }
               }
            }

            var3[0] = var19;

            for (Annotation var23 : var7.axA) {
               CommandAnnotationProcessor var12 = this.awJ.get(var23.annotationType());
               var12.a(var2, var19, var23, var3);
            }

            if (var7.axE.size() > 0) {
               var3 = Arrays.copyOf(var3, var3.length + var7.axE.size());

               for (Entry var24 : var7.axE.entrySet()) {
                  Class var25 = ((CommandManager$InjectedCommandArgument)var24.getValue()).axM;
                  Object var13 = ((CommandManager$InjectedCommandArgument)var24.getValue()).a(var19);
                  if (var13 != null) {
                     if (((CommandManager$InjectedCommandArgument)var24.getValue()).axN != null) {
                        var13 = ((CommandManager$InjectedCommandArgument)var24.getValue())
                           .axN
                           .a(var19, var2, var3.length > 2 && var3[2] instanceof NPC ? (NPC)var3[2] : null, var13.toString());
                     } else if (var25 == Player.class) {
                        try {
                           var13 = Bukkit.getPlayer(UUID.fromString(var13.toString()));
                        } catch (IllegalArgumentException var15) {
                           var13 = Bukkit.getPlayerExact(var13.toString());
                        }
                     } else if (var25 == Color.class) {
                        var13 = SpigotUtil.V(var13.toString());
                     } else if (SpigotUtil.z(var25) && SpigotUtil.U(var13.toString()) != null) {
                        var13 = Bukkit.getRegistry(var25).get(SpigotUtil.U(var13.toString()));
                     } else if (var25 == Material.class) {
                        var13 = SpigotUtil.oG() ? Material.matchMaterial(var13.toString(), false) : Material.matchMaterial(var13.toString());
                     } else if (Enum.class.isAssignableFrom(var25)) {
                        var13 = a((Enum[])var25.getEnumConstants(), var13.toString().toUpperCase(Locale.ROOT));
                     } else if (var25 == double.class || var25 == Double.class) {
                        var13 = Double.parseDouble(var13.toString());
                     } else if (var25 == int.class || var25 == Integer.class) {
                        var13 = Integer.parseInt(var13.toString());
                     } else if (var25 == boolean.class || var25 == Boolean.class) {
                        var13 = Boolean.parseBoolean(var13.toString());
                     } else if (var25 == float.class || var25 == Float.class) {
                        var13 = Float.parseFloat(var13.toString());
                     } else if (var25 == NamespacedKey.class) {
                        var13 = SpigotUtil.q(var13.toString(), awX);
                     } else if (var25 == Location.class) {
                        var13 = var19.d0(var13.toString());
                     } else if (var25 == ItemStack.class) {
                        var13 = SpigotUtil.b(null, var13.toString());
                     } else if (var25 == UUID.class) {
                        var13 = UUID.fromString(var13.toString());
                     } else if (var25 == Duration.class) {
                        var13 = SpigotUtil.a(var13.toString(), this.awL);
                     } else if (var25 == Vector.class) {
                        var13 = CommandContext.e1(var13.toString());
                     } else if (Quaternionfc.class.isAssignableFrom(var25)) {
                        var13 = CommandContext.e0(var13.toString());
                     } else if (Vector3fc.class.isAssignableFrom(var25)) {
                        var13 = CommandContext.f0(var13.toString());
                     }
                  }

                  var3[var24.getKey()] = var13;
               }
            }

            try {
               var7.axC.handle(var7.axD, var3);
            } catch (IllegalArgumentException var16) {
               awP.log(Level.SEVERE, awY, (Throwable)var16);
            } catch (IllegalAccessException var17) {
               awP.log(Level.SEVERE, awY, (Throwable)var17);
            } catch (InvocationTargetException var18) {
               if (var18.getCause() instanceof CommandException) {
                  if (var18.getCause() instanceof CommandUsageException && ((CommandUsageException)var18.getCause()).kT() == null) {
                     ((CommandUsageException)var18.getCause()).h0(this.a(var1, var8));
                  }

                  throw (CommandException)var18.getCause();
               }

               throw new WrappedCommandException(var18.getCause());
            }
         }
      }
   }

   private void a(String[] var1, CommandSender var2) {
      if (!var2.hasPermission(awZ + var1[0] + axa)) {
         throw new NoPermissionsException();
      } else {
         int var3 = 1;

         try {
            var3 = var1.length == 3 ? Integer.parseInt(var1[2]) : var3;
         } catch (NumberFormatException var5) {
            this.e(var2, var1[0], var1[2]);
            return;
         }

         this.a(var2, var1[0], var3);
      }
   }

   public boolean b(org.bukkit.command.Command var1, String[] var2, CommandSender var3, Object... var4) {
      try {
         try {
            this.a(var1, var2, var3, var4);
         } catch (ServerCommandException var6) {
            Messaging.b(var3, axb);
         } catch (CommandUsageException var7) {
            if (var7.getMessage() != null && !var7.getMessage().isEmpty()) {
               Messaging.c(var3, var7.getMessage());
            }

            Messaging.c(var3, var7.kT());
         } catch (UnhandledCommandException var8) {
            Messaging.a(var3, axc);
            return false;
         } catch (WrappedCommandException var9) {
            if (!(var9.getCause() instanceof NumberFormatException)) {
               throw var9.getCause();
            }

            if (Messaging.ow()) {
               var9.printStackTrace();
            }

            Messaging.a(var3, axd);
         } catch (CommandException var10) {
            Messaging.c(var3, var10.getMessage());
         }
      } catch (Throwable var11) {
         var11.printStackTrace();
         if (var3 instanceof Player) {
            Messaging.a(var3, axe);
            Messaging.c(var3, var11.getClass().getName() + axf + var11.getMessage());
         }
      }

      return true;
   }

   private String a(Command var1, String var2) {
      String var3 = var1.kn();
      if (this.awN != null && var3.isEmpty()) {
         var3 = this.awN.apply(var1) + axg;
      }

      return String.format(axh, var2, var1.kv().isEmpty() ? "" : axi + var1.kv(), Messaging.ab(var3));
   }

   public String l(String var1, String var2) {
      int var3 = Integer.MAX_VALUE;
      var1 = var1.toLowerCase();
      String var4 = "";

      for (String var6 : this.awK.keySet()) {
         String[] var7 = var6.split(axi);
         if (var7.length > 1 && var7[0].equals(var1)) {
            int var8 = m(var2, var7[1]);
            if (var3 > var8) {
               var3 = var8;
               var4 = var7[1];
            }
         }
      }

      return var4;
   }

   public CommandManager$CommandInfo d(String... var1) {
      return this.awK.get(Joiner.on(' ').join(var1).toLowerCase(Locale.ROOT));
   }

   public List<CommandManager$CommandInfo> g0(String var1) {
      var1 = var1.toLowerCase(Locale.ROOT);
      ArrayList var2 = new ArrayList();

      for (Entry var4 : this.awK.entrySet()) {
         if (((String)var4.getKey()).startsWith(var1) && var4.getValue() != null) {
            var2.add((CommandManager$CommandInfo)var4.getValue());
         }
      }

      return var2;
   }

   private List<String> h(CommandSender var1, String var2) {
      HashSet var3 = Sets.newHashSet();
      ArrayList var4 = new ArrayList();

      for (CommandManager$CommandInfo var6 : this.g0(var2)) {
         Command var7 = var6.kI();
         if (!var3.contains(var6) && (var1.hasPermission(axj) || var1.hasPermission(var7.fO()))) {
            var4.add(this.a(var7, var2));
            if (var7.ks().length > 0) {
               var3.add(var6);
            }
         }
      }

      Collections.sort(var4);
      return var4;
   }

   private String a(String[] var1, Command var2) {
      return axk + var1[0] + axi + var2.kv();
   }

   public boolean a(org.bukkit.command.Command var1, String... var2) {
      String var3 = var1.getName().toLowerCase(Locale.ROOT);
      String[] var4 = new String[var2.length + 1];
      System.arraycopy(var2, 0, var4, 1, var2.length);
      var4[0] = var3;
      return this.e(var4);
   }

   public boolean e(String... var1) {
      if (var1 != null && var1.length != 0) {
         return this.awK.containsKey(Joiner.on(' ').join(var1)) || this.awK.containsKey(var1[0] + awS);
      } else {
         throw new IllegalArgumentException(axl);
      }
   }

   private boolean a(CommandManager$CommandInfo var1, CommandSender var2) {
      Command var3 = var1.axB;
      return var3.fO().isEmpty() || var2.hasPermission(var3.fO()) || var2.hasPermission(axj);
   }

   @Override
   public List<String> onTabComplete(CommandSender var1, org.bukkit.command.Command var2, String var3, String[] var4) {
      ArrayList var5 = new ArrayList();
      if (var4.length <= 2 && var4[0].equalsIgnoreCase(awR)) {
         return this.g0(var2.getName().toLowerCase(Locale.ROOT))
            .stream()
            .map(var0 -> var0.axB.ks().length > 0 ? var0.axB.ks()[0] : null)
            .collect(Collectors.toList());
      } else if (var4.length <= 1) {
         String var15 = var4.length == 1 ? var4[0] : "";

         for (String var17 : this.awK.keySet()) {
            String[] var19 = var17.split(axi);
            String var21 = var19[0];
            if (var21.equalsIgnoreCase(var2.getName()) && var19.length >= 2) {
               String var22 = var19[1];
               if (var22.startsWith(var15)) {
                  var5.add(var22);
               }
            }
         }

         return var5;
      } else {
         CommandManager$CommandInfo var6 = this.d(var2.getName(), var4[0]);
         if (var6 == null && var4.length > 1) {
            var6 = this.d(var2.getName(), var4[0], var4[1]);
         }

         if (var6 == null) {
            return var5;
         } else {
            String[] var7 = new String[var4.length + 1];
            System.arraycopy(var4, 0, var7, 1, var4.length);
            var7[0] = var2.getName().toLowerCase(Locale.ROOT);
            CommandContext var8 = new CommandContext(false, var1, var7);
            var5.addAll(var6.a(var8, var1, var4.length - 1));
            String var9 = (var7.length >= 2 ? var7[var7.length - 2] : var7[var7.length - 1]).toLowerCase(Locale.ROOT);
            String var10 = var9.replaceFirst(axm, "");
            if (var9.startsWith(axm) && var6.kJ().contains(var10)) {
               var5.addAll(var6.a(var8, var1, var10));
            } else {
               var9 = var7[var7.length - 1];
               var10 = var9.replaceFirst(axm, "");
               boolean var11 = var9.isEmpty() || ImmutableSet.of(axn, axm).contains(var9);

               for (String var13 : var6.kJ()) {
                  if (var9.startsWith(axm) && var13.startsWith(var10) || var11 && !var8.bz(var13)) {
                     var5.add(axm + var13);
                  }
               }

               String var23 = var6.axB.ko();

               for (int var24 = 0; var24 < var23.length(); var24++) {
                  char var14 = var23.charAt(var24);
                  if (var9.isEmpty() && !var8.a(var14)) {
                     var5.add(axn + var14);
                  }
               }
            }

            return var5;
         }
      }
   }

   public void d(Class<?> var1) {
      this.a(var1, null);
   }

   public void a(CommandAnnotationProcessor var1) {
      this.awJ.put(var1.kx(), var1);
   }

   private void a(Class<?> var1, Method var2) {
      Object var3 = this.awM != null ? this.awM.a(var1) : null;
      this.a(var1, var2, var3);
   }

   private void a(Class<?> var1, Method var2, Object var3) {
      for (Method var7 : var1.getMethods()) {
         if (var7.isAnnotationPresent(Command.class) && (Modifier.isStatic(var7.getModifiers()) || var3 != null)) {
            Command var8 = var7.getAnnotation(Command.class);
            CommandManager$CommandInfo var9 = new CommandManager$CommandInfo(this, var8, (var1x, var2x) -> var7.invoke(var1x, var2x));
            var9.axD = var3;
            ArrayList var10 = new ArrayList();

            for (Annotation var14 : var7.getDeclaringClass().getAnnotations()) {
               Class var15 = var14.annotationType();
               if (this.awJ.containsKey(var15)) {
                  var10.add(var14);
               }
            }

            for (Annotation var28 : var7.getAnnotations()) {
               Class var31 = var28.annotationType();
               if (this.awJ.containsKey(var31)) {
                  Iterator var16 = var10.iterator();

                  while (var16.hasNext()) {
                     Annotation var17 = (Annotation)var16.next();
                     if (var17.annotationType() == var31) {
                        var16.remove();
                     }
                  }

                  var10.add(var28);
               }
            }

            if (var10.size() > 0) {
               var9.axA = var10;
            }

            Class[] var22 = var7.getParameterTypes();
            if (var22.length <= 1 || var22[1] == CommandSender.class) {
               var9.axF = true;
            }

            Parameter[] var24 = var7.getParameters();

            for (int var26 = 0; var26 < var24.length; var26++) {
               for (Annotation var36 : var24[var26].getAnnotations()) {
                  if (var36 instanceof Flag) {
                     var9.a(var26, var22[var26], (Flag)var36);
                  } else if (var36 instanceof Arg) {
                     var9.a(var26, var22[var26], (Arg)var36);
                  }
               }
            }

            for (String var35 : var8.km()) {
               for (String var20 : var8.ks()) {
                  this.awK.put(var35 + axi + var20, var9);
               }

               if (!this.awK.containsKey(var35 + axo)) {
                  this.awK.put(var35 + axo, null);
               }
            }
         }
      }
   }

   public void a(JavaPlugin var1) {
      for (String var3 : this.awK.keySet()) {
         PluginCommand var4 = var1.getCommand(var3.split(axi)[0]);
         if (var4 != null) {
            var4.setTabCompleter(this);
         }
      }
   }

   private void a(CommandSender var1, String var2, int var3) {
      if (var2.equalsIgnoreCase(axp)) {
         var2 = axq;
      }

      Paginator var4 = new Paginator().S(v(var2) + axi + Messaging.c(axr)).ae(var1 instanceof ConsoleCommandSender);

      for (String var6 : this.h(var1, var2.toLowerCase(Locale.ROOT))) {
         var4.addLine(var6);
      }

      if (!var4.sendPage(var1, var3)) {
         throw new CommandException(axs, var3);
      }
   }

   private void e(CommandSender var1, String var2, String var3) {
      CommandManager$CommandInfo var4 = this.d(var2, var3);
      if (var4 == null) {
         throw new CommandException(axt, var2 + axi + var3);
      } else {
         Messaging.a(var1, this.a(var4.kI(), var2));
         String var5 = Messaging.ab(var4.kI().kp());
         if (this.awN != null) {
            String var6 = this.awN.apply(var4.kI()) + axa;
            String var7 = Messaging.ab(var6);
            if (!var6.equals(var7) && !var7.isEmpty()) {
               var5 = var7;
            }
         }

         if (!var5.isEmpty()) {
            Messaging.a(var1, axu + var5);
         }
      }
   }

   public void a(TimeUnit var1) {
      this.awL = var1;
   }

   public void a(Injector var1) {
      this.awM = var1;
   }

   public void i(Function<Command, String> var1) {
      this.awN = var1;
   }

   private static String v(Object var0) {
      String var1 = var0.toString();
      return var1.length() == 0 ? "" : Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
   }

   private static int m(String var0, String var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length();
         int var3 = var1.length();
         if (var2 == 0) {
            return var3;
         } else if (var3 == 0) {
            return var2;
         } else {
            int[] var4 = new int[var2 + 1];
            int[] var5 = new int[var2 + 1];
            int var7 = 0;

            while (var7 <= var2) {
               var4[var7] = var7++;
            }

            for (int var8 = 1; var8 <= var3; var8++) {
               char var9 = var1.charAt(var8 - 1);
               var5[0] = var8;

               for (int var11 = 1; var11 <= var2; var11++) {
                  int var10 = var0.charAt(var11 - 1) == var9 ? 0 : 1;
                  var5[var11] = Math.min(Math.min(var5[var11 - 1] + 1, var4[var11] + 1), var4[var11 - 1] + var10);
               }

               int[] var6 = var4;
               var4 = var5;
               var5 = var6;
            }

            return var4[var2];
         }
      } else {
         throw new IllegalArgumentException(axv);
      }
   }

   private static <T extends Enum<?>> T a(T[] var0, String var1) {
      var1 = var1.toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_');

      for (Enum var5 : var0) {
         if (var1.equals(var5.name().toLowerCase(Locale.ROOT)) || var1.equals(axw) && var5.name().equals(axx)) {
            return (T)var5;
         }
      }

      for (Enum var11 : var0) {
         String var6 = var11.name().toLowerCase(Locale.ROOT);
         if (var6.replace(axy, "").equals(var1) || var6.startsWith(var1)) {
            return (T)var11;
         }
      }

      return null;
   }

   static {
      try {
         Class.forName(axz);
         awQ = true;
      } catch (ClassNotFoundException var1) {
      }
   }
}
