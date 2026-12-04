/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  org.bukkit.Bukkit
 *  org.bukkit.Color
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 *  org.bukkit.command.PluginCommand
 *  org.bukkit.command.TabCompleter
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.java.JavaPlugin
 *  org.bukkit.util.Vector
 *  org.joml.Quaternionfc
 *  org.joml.Vector3fc
 */
package com.sheldera.nexusnpc.api.command;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.command.Arg;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandAnnotationProcessor;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.CommandManager$CommandInfo;
import com.sheldera.nexusnpc.api.command.CommandManager$InjectedCommandArgument;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Injector;
import com.sheldera.nexusnpc.api.command.RequirementsProcessor;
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

public class CommandManager
implements TabCompleter {
    private final Map<Class<? extends Annotation>, CommandAnnotationProcessor> awJ = Maps.newIdentityHashMap();
    private final Map<String, CommandManager$CommandInfo> awK = new HashMap<String, CommandManager$CommandInfo>();
    private TimeUnit awL;
    Injector awM;
    private Function<Command, String> awN;
    private static final String awO = nL.h("p/0UKXFu5UL1OrrCGUVRq+V6vPvFmQon3oGdIw==", 1316403647);
    private static final Logger awP;
    private static boolean awQ;
    private static final /* synthetic */ String awR;
    private static final /* synthetic */ String awS;
    private static final /* synthetic */ String awT;
    private static final /* synthetic */ String awU;
    private static final /* synthetic */ String awV;
    private static final /* synthetic */ String awW;
    private static final /* synthetic */ String awX;
    private static final /* synthetic */ String awY;
    private static final /* synthetic */ String awZ;
    private static final /* synthetic */ String axa;
    private static final /* synthetic */ String axb;
    private static final /* synthetic */ String axc;
    private static final /* synthetic */ String axd;
    private static final /* synthetic */ String axe;
    private static final /* synthetic */ String axf;
    private static final /* synthetic */ String axg;
    private static final /* synthetic */ String axh;
    private static final /* synthetic */ String axi;
    private static final /* synthetic */ String axj;
    private static final /* synthetic */ String axk;
    private static final /* synthetic */ String axl;
    private static final /* synthetic */ String axm;
    private static final /* synthetic */ String axn;
    private static final /* synthetic */ String axo;
    private static final /* synthetic */ String axp;
    private static final /* synthetic */ String axq;
    private static final /* synthetic */ String axr;
    private static final /* synthetic */ String axs;
    private static final /* synthetic */ String axt;
    private static final /* synthetic */ String axu;
    private static final /* synthetic */ String axv;
    private static final /* synthetic */ String axw;
    private static final /* synthetic */ String axx;
    private static final /* synthetic */ String axy;
    private static final /* synthetic */ String axz;

    public CommandManager() {
        this.a(new RequirementsProcessor());
    }

    public void a(org.bukkit.command.Command command, String[] stringArray, CommandSender commandSender, Object ... objectArray) {
        String[] stringArray2 = new String[stringArray.length + 1];
        System.arraycopy(stringArray, 0, stringArray2, 1, stringArray.length);
        stringArray2[0] = command.getName().toLowerCase(Locale.ROOT);
        Object[] objectArray2 = new Object[objectArray.length + 1];
        System.arraycopy(objectArray, 0, objectArray2, 1, objectArray.length);
        this.a(stringArray2, commandSender, objectArray2);
    }

    private void a(String[] stringArray, CommandSender commandSender, Object[] objectArray) {
        Object object;
        CommandContext commandContext;
        String string = stringArray[0].toLowerCase(Locale.ROOT);
        String string2 = stringArray.length > 1 ? stringArray[1] : "";
        boolean bl2 = string2.equalsIgnoreCase(awR);
        CommandManager$CommandInfo commandManager$CommandInfo = this.d(string, string2);
        if (commandManager$CommandInfo == null || commandManager$CommandInfo.axC == null) {
            if (bl2) {
                this.a(stringArray, commandSender);
                return;
            }
            commandManager$CommandInfo = this.awK.get(string + awS);
        }
        if (commandManager$CommandInfo == null && stringArray.length > 2) {
            commandManager$CommandInfo = this.d(string, stringArray[1], stringArray[2]);
        }
        if (commandManager$CommandInfo == null) {
            throw new UnhandledCommandException();
        }
        if (!commandManager$CommandInfo.axF && commandSender instanceof ConsoleCommandSender) {
            throw new ServerCommandException();
        }
        if (!this.a(commandManager$CommandInfo, commandSender)) {
            throw new NoPermissionsException();
        }
        Command command = commandManager$CommandInfo.axB;
        if (command.kt()) {
            commandContext = objectArray.length > 2 && objectArray[2] instanceof NPC ? (NPC)objectArray[2] : null;
            for (int i2 = 1; i2 < stringArray.length; ++i2) {
                stringArray[i2] = Placeholders.a(stringArray[i2], commandSender, (NPC)((Object)commandContext));
            }
        }
        commandContext = new CommandContext(commandSender, stringArray);
        if (command.ku() && !commandContext.kF()) {
            throw new CommandUsageException("", this.a(stringArray, command));
        }
        if (commandContext.ky() < command.kr()) {
            throw new CommandUsageException(awT, this.a(stringArray, command));
        }
        if (command.kq() != -1 && commandContext.ky() > command.kq()) {
            throw new CommandUsageException(awU, this.a(stringArray, command));
        }
        if (!command.ko().contains(awV)) {
            for (char c2 : commandContext.kA()) {
                if (command.ko().indexOf(String.valueOf(c2)) != -1) continue;
                throw new CommandUsageException(awW + c2, this.a(stringArray, command));
            }
        }
        objectArray[0] = commandContext;
        for (Annotation annotation : commandManager$CommandInfo.axA) {
            object = this.awJ.get(annotation.annotationType());
            object.a(commandSender, commandContext, annotation, objectArray);
        }
        if (commandManager$CommandInfo.axE.size() > 0) {
            objectArray = Arrays.copyOf(objectArray, objectArray.length + commandManager$CommandInfo.axE.size());
            for (Map.Entry entry : commandManager$CommandInfo.axE.entrySet()) {
                object = ((CommandManager$InjectedCommandArgument)entry.getValue()).axM;
                Object object2 = ((CommandManager$InjectedCommandArgument)entry.getValue()).a(commandContext);
                if (object2 != null) {
                    if (((CommandManager$InjectedCommandArgument)entry.getValue()).axN != null) {
                        object2 = ((CommandManager$InjectedCommandArgument)entry.getValue()).axN.a(commandContext, commandSender, objectArray.length > 2 && objectArray[2] instanceof NPC ? (NPC)objectArray[2] : null, object2.toString());
                    } else if (object == Player.class) {
                        try {
                            object2 = Bukkit.getPlayer((UUID)UUID.fromString(object2.toString()));
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            object2 = Bukkit.getPlayerExact((String)object2.toString());
                        }
                    } else if (object == Color.class) {
                        object2 = SpigotUtil.V(object2.toString());
                    } else if (SpigotUtil.z(object) && SpigotUtil.U(object2.toString()) != null) {
                        object2 = Bukkit.getRegistry((Class)object).get(SpigotUtil.U(object2.toString()));
                    } else if (object == Material.class) {
                        object2 = SpigotUtil.oG() ? Material.matchMaterial((String)object2.toString(), (boolean)false) : Material.matchMaterial((String)object2.toString());
                    } else if (Enum.class.isAssignableFrom((Class<?>)object)) {
                        object2 = CommandManager.a((Enum[])((Enum[])((Class)object).getEnumConstants()), (String)object2.toString().toUpperCase(Locale.ROOT));
                    } else if (object == Double.TYPE || object == Double.class) {
                        object2 = Double.parseDouble(object2.toString());
                    } else if (object == Integer.TYPE || object == Integer.class) {
                        object2 = Integer.parseInt(object2.toString());
                    } else if (object == Boolean.TYPE || object == Boolean.class) {
                        object2 = Boolean.parseBoolean(object2.toString());
                    } else if (object == Float.TYPE || object == Float.class) {
                        object2 = Float.valueOf(Float.parseFloat(object2.toString()));
                    } else if (object == NamespacedKey.class) {
                        object2 = SpigotUtil.q(object2.toString(), awX);
                    } else if (object == Location.class) {
                        object2 = commandContext.d0(object2.toString());
                    } else if (object == ItemStack.class) {
                        object2 = SpigotUtil.b(null, object2.toString());
                    } else if (object == UUID.class) {
                        object2 = UUID.fromString(object2.toString());
                    } else if (object == Duration.class) {
                        object2 = SpigotUtil.a(object2.toString(), this.awL);
                    } else if (object == Vector.class) {
                        object2 = CommandContext.e1(object2.toString());
                    } else if (Quaternionfc.class.isAssignableFrom((Class<?>)object)) {
                        object2 = CommandContext.e0(object2.toString());
                    } else if (Vector3fc.class.isAssignableFrom((Class<?>)object)) {
                        object2 = CommandContext.f0(object2.toString());
                    }
                }
                objectArray[((Integer)entry.getKey()).intValue()] = object2;
            }
        }
        try {
            commandManager$CommandInfo.axC.handle(commandManager$CommandInfo.axD, objectArray);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            awP.log(Level.SEVERE, awY, illegalArgumentException);
        }
        catch (IllegalAccessException illegalAccessException) {
            awP.log(Level.SEVERE, awY, illegalAccessException);
        }
        catch (InvocationTargetException invocationTargetException) {
            if (invocationTargetException.getCause() instanceof CommandException) {
                if (invocationTargetException.getCause() instanceof CommandUsageException && ((CommandUsageException)invocationTargetException.getCause()).kT() == null) {
                    ((CommandUsageException)invocationTargetException.getCause()).h0(this.a(stringArray, command));
                }
                throw (CommandException)invocationTargetException.getCause();
            }
            throw new WrappedCommandException(invocationTargetException.getCause());
        }
    }

    private void a(String[] stringArray, CommandSender commandSender) {
        if (!commandSender.hasPermission(awZ + stringArray[0] + axa)) {
            throw new NoPermissionsException();
        }
        int n2 = 1;
        try {
            n2 = stringArray.length == 3 ? Integer.parseInt(stringArray[2]) : n2;
        }
        catch (NumberFormatException numberFormatException) {
            this.e(commandSender, stringArray[0], stringArray[2]);
            return;
        }
        this.a(commandSender, stringArray[0], n2);
    }

    public boolean b(org.bukkit.command.Command command, String[] stringArray, CommandSender commandSender, Object ... objectArray) {
        block11: {
            try {
                try {
                    this.a(command, stringArray, commandSender, objectArray);
                }
                catch (ServerCommandException serverCommandException) {
                    Messaging.b(commandSender, axb, new Object[0]);
                }
                catch (CommandUsageException commandUsageException) {
                    if (commandUsageException.getMessage() != null && !commandUsageException.getMessage().isEmpty()) {
                        Messaging.c(commandSender, commandUsageException.getMessage());
                    }
                    Messaging.c(commandSender, commandUsageException.kT());
                }
                catch (UnhandledCommandException unhandledCommandException) {
                    Messaging.a(commandSender, axc, new Object[0]);
                    return false;
                }
                catch (WrappedCommandException wrappedCommandException) {
                    if (wrappedCommandException.getCause() instanceof NumberFormatException) {
                        if (Messaging.ow()) {
                            wrappedCommandException.printStackTrace();
                        }
                        Messaging.a(commandSender, axd, new Object[0]);
                        break block11;
                    }
                    throw wrappedCommandException.getCause();
                }
                catch (CommandException commandException) {
                    Messaging.c(commandSender, commandException.getMessage());
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                if (!(commandSender instanceof Player)) break block11;
                Messaging.a(commandSender, axe, new Object[0]);
                Messaging.c(commandSender, throwable.getClass().getName() + axf + throwable.getMessage());
            }
        }
        return true;
    }

    private String a(Command command, String string) {
        String string2 = command.kn();
        if (this.awN != null && string2.isEmpty()) {
            string2 = this.awN.apply(command) + axg;
        }
        return String.format(axh, string, command.kv().isEmpty() ? "" : axi + command.kv(), Messaging.ab(string2));
    }

    public String l(String string, String string2) {
        int n2 = Integer.MAX_VALUE;
        string = string.toLowerCase();
        String string3 = "";
        for (String string4 : this.awK.keySet()) {
            int n3;
            String[] stringArray = string4.split(axi);
            if (stringArray.length <= 1 || !stringArray[0].equals(string) || n2 <= (n3 = CommandManager.m(string2, stringArray[1]))) continue;
            n2 = n3;
            string3 = stringArray[1];
        }
        return string3;
    }

    public CommandManager$CommandInfo d(String ... stringArray) {
        return this.awK.get(Joiner.on((char)' ').join((Object[])stringArray).toLowerCase(Locale.ROOT));
    }

    public List<CommandManager$CommandInfo> g0(String string) {
        string = string.toLowerCase(Locale.ROOT);
        ArrayList<CommandManager$CommandInfo> arrayList = new ArrayList<CommandManager$CommandInfo>();
        for (Map.Entry<String, CommandManager$CommandInfo> entry : this.awK.entrySet()) {
            if (!entry.getKey().startsWith(string) || entry.getValue() == null) continue;
            arrayList.add(entry.getValue());
        }
        return arrayList;
    }

    private List<String> h(CommandSender commandSender, String string) {
        HashSet hashSet = Sets.newHashSet();
        ArrayList<String> arrayList = new ArrayList<String>();
        for (CommandManager$CommandInfo commandManager$CommandInfo : this.g0(string)) {
            Command command = commandManager$CommandInfo.kI();
            if (hashSet.contains(commandManager$CommandInfo) || !commandSender.hasPermission(axj) && !commandSender.hasPermission(command.fO())) continue;
            arrayList.add(this.a(command, string));
            if (command.ks().length <= 0) continue;
            hashSet.add(commandManager$CommandInfo);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private String a(String[] stringArray, Command command) {
        return axk + (stringArray[0] + axi) + command.kv();
    }

    public boolean a(org.bukkit.command.Command command, String ... stringArray) {
        String string = command.getName().toLowerCase(Locale.ROOT);
        String[] stringArray2 = new String[stringArray.length + 1];
        System.arraycopy(stringArray, 0, stringArray2, 1, stringArray.length);
        stringArray2[0] = string;
        return this.e(stringArray2);
    }

    public boolean e(String ... stringArray) {
        if (stringArray == null || stringArray.length == 0) {
            throw new IllegalArgumentException(axl);
        }
        return this.awK.containsKey(Joiner.on((char)' ').join((Object[])stringArray)) || this.awK.containsKey(stringArray[0] + awS);
    }

    private boolean a(CommandManager$CommandInfo commandManager$CommandInfo, CommandSender commandSender) {
        Command command = commandManager$CommandInfo.axB;
        return command.fO().isEmpty() || commandSender.hasPermission(command.fO()) || commandSender.hasPermission(axj);
    }

    public List<String> onTabComplete(CommandSender commandSender, org.bukkit.command.Command command, String string, String[] stringArray) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (stringArray.length <= 2 && stringArray[0].equalsIgnoreCase(awR)) {
            return this.g0(command.getName().toLowerCase(Locale.ROOT)).stream().map(commandManager$CommandInfo -> commandManager$CommandInfo.axB.ks().length > 0 ? commandManager$CommandInfo.axB.ks()[0] : null).collect(Collectors.toList());
        }
        if (stringArray.length <= 1) {
            String string2 = stringArray.length == 1 ? stringArray[0] : "";
            for (String string3 : this.awK.keySet()) {
                String string4;
                String[] stringArray2 = string3.split(axi);
                String string5 = stringArray2[0];
                if (!string5.equalsIgnoreCase(command.getName()) || stringArray2.length < 2 || !(string4 = stringArray2[1]).startsWith(string2)) continue;
                arrayList.add(string4);
            }
            return arrayList;
        }
        CommandManager$CommandInfo commandManager$CommandInfo2 = this.d(command.getName(), stringArray[0]);
        if (commandManager$CommandInfo2 == null && stringArray.length > 1) {
            commandManager$CommandInfo2 = this.d(command.getName(), stringArray[0], stringArray[1]);
        }
        if (commandManager$CommandInfo2 == null) {
            return arrayList;
        }
        String[] stringArray3 = new String[stringArray.length + 1];
        System.arraycopy(stringArray, 0, stringArray3, 1, stringArray.length);
        stringArray3[0] = command.getName().toLowerCase(Locale.ROOT);
        CommandContext commandContext = new CommandContext(false, commandSender, stringArray3);
        arrayList.addAll(commandManager$CommandInfo2.a(commandContext, commandSender, stringArray.length - 1));
        String string6 = (stringArray3.length >= 2 ? stringArray3[stringArray3.length - 2] : stringArray3[stringArray3.length - 1]).toLowerCase(Locale.ROOT);
        String string7 = string6.replaceFirst(axm, "");
        if (string6.startsWith(axm) && commandManager$CommandInfo2.kJ().contains(string7)) {
            arrayList.addAll(commandManager$CommandInfo2.a(commandContext, commandSender, string7));
        } else {
            string6 = stringArray3[stringArray3.length - 1];
            string7 = string6.replaceFirst(axm, "");
            boolean bl2 = string6.isEmpty() || ImmutableSet.of((Object)axn, (Object)axm).contains((Object)string6);
            for (String string8 : commandManager$CommandInfo2.kJ()) {
                if ((!string6.startsWith(axm) || !string8.startsWith(string7)) && (!bl2 || commandContext.bz(string8))) continue;
                arrayList.add(axm + string8);
            }
            String string9 = commandManager$CommandInfo2.axB.ko();
            for (int i2 = 0; i2 < string9.length(); ++i2) {
                char c2 = string9.charAt(i2);
                if (!string6.isEmpty() || commandContext.a(c2)) continue;
                arrayList.add(axn + c2);
            }
        }
        return arrayList;
    }

    public void d(Class<?> clazz) {
        this.a(clazz, null);
    }

    public void a(CommandAnnotationProcessor commandAnnotationProcessor) {
        this.awJ.put(commandAnnotationProcessor.kx(), commandAnnotationProcessor);
    }

    private void a(Class<?> clazz, Method method) {
        Object object = this.awM != null ? this.awM.a(clazz) : null;
        this.a(clazz, method, object);
    }

    private void a(Class<?> clazz, Method method, Object object2) {
        for (Method method2 : clazz.getMethods()) {
            int n2;
            Class<? extends Annotation> clazz2;
            if (!method2.isAnnotationPresent(Command.class) || !Modifier.isStatic(method2.getModifiers()) && object2 == null) continue;
            Command command = method2.getAnnotation(Command.class);
            CommandManager$CommandInfo commandManager$CommandInfo = new CommandManager$CommandInfo(this, command, (object, objectArray) -> method2.invoke(object, objectArray));
            commandManager$CommandInfo.axD = object2;
            ArrayList<Annotation> arrayList = new ArrayList<Annotation>();
            for (Annotation object42 : method2.getDeclaringClass().getAnnotations()) {
                clazz2 = object42.annotationType();
                if (!this.awJ.containsKey(clazz2)) continue;
                arrayList.add(object42);
            }
            Object[] objectArray2 = method2.getAnnotations();
            int n3 = objectArray2.length;
            for (n2 = 0; n2 < n3; ++n2) {
                Annotation annotation = objectArray2[n2];
                clazz2 = annotation.annotationType();
                if (!this.awJ.containsKey(clazz2)) continue;
                Iterator iterator = arrayList.iterator();
                while (iterator.hasNext()) {
                    Annotation annotation2 = (Annotation)iterator.next();
                    if (annotation2.annotationType() != clazz2) continue;
                    iterator.remove();
                }
                arrayList.add(annotation);
            }
            if (arrayList.size() > 0) {
                commandManager$CommandInfo.axA = arrayList;
            }
            if ((objectArray2 = method2.getParameterTypes()).length <= 1 || objectArray2[1] == CommandSender.class) {
                commandManager$CommandInfo.axF = true;
            }
            Parameter[] parameterArray = method2.getParameters();
            for (n2 = 0; n2 < parameterArray.length; ++n2) {
                for (Annotation annotation : parameterArray[n2].getAnnotations()) {
                    if (annotation instanceof Flag) {
                        commandManager$CommandInfo.a(n2, (Class<?>)objectArray2[n2], (Flag)annotation);
                        continue;
                    }
                    if (!(annotation instanceof Arg)) continue;
                    commandManager$CommandInfo.a(n2, (Class<?>)objectArray2[n2], (Arg)annotation);
                }
            }
            for (String string : command.km()) {
                for (String string2 : command.ks()) {
                    this.awK.put(string + axi + string2, commandManager$CommandInfo);
                }
                if (this.awK.containsKey(string + axo)) continue;
                this.awK.put(string + axo, null);
            }
        }
    }

    public void a(JavaPlugin javaPlugin) {
        for (String string : this.awK.keySet()) {
            PluginCommand pluginCommand = javaPlugin.getCommand(string.split(axi)[0]);
            if (pluginCommand == null) continue;
            pluginCommand.setTabCompleter((TabCompleter)this);
        }
    }

    private void a(CommandSender commandSender, String string, int n2) {
        if (string.equalsIgnoreCase(axp)) {
            string = axq;
        }
        Paginator paginator = new Paginator().S(CommandManager.v(string) + axi + Messaging.c(axr, new Object[0])).ae(commandSender instanceof ConsoleCommandSender);
        for (String string2 : this.h(commandSender, string.toLowerCase(Locale.ROOT))) {
            paginator.addLine(string2);
        }
        if (!paginator.sendPage(commandSender, n2)) {
            throw new CommandException(axs, n2);
        }
    }

    private void e(CommandSender commandSender, String string, String string2) {
        String string3;
        String string4;
        CommandManager$CommandInfo commandManager$CommandInfo = this.d(string, string2);
        if (commandManager$CommandInfo == null) {
            throw new CommandException(axt, string + axi + string2);
        }
        Messaging.a(commandSender, this.a(commandManager$CommandInfo.kI(), string));
        String string5 = Messaging.ab(commandManager$CommandInfo.kI().kp());
        if (this.awN != null && !(string4 = this.awN.apply(commandManager$CommandInfo.kI()) + axa).equals(string3 = Messaging.ab(string4)) && !string3.isEmpty()) {
            string5 = string3;
        }
        if (string5.isEmpty()) {
            return;
        }
        Messaging.a(commandSender, axu + string5);
    }

    public void a(TimeUnit timeUnit) {
        this.awL = timeUnit;
    }

    public void a(Injector injector) {
        this.awM = injector;
    }

    public void i(Function<Command, String> function) {
        this.awN = function;
    }

    private static String v(Object object) {
        String string = object.toString();
        return string.length() == 0 ? "" : Character.toUpperCase(string.charAt(0)) + string.substring(1);
    }

    private static int m(String string, String string2) {
        int n2;
        if (string == null || string2 == null) {
            throw new IllegalArgumentException(axv);
        }
        int n3 = string.length();
        int n4 = string2.length();
        if (n3 == 0) {
            return n4;
        }
        if (n4 == 0) {
            return n3;
        }
        int[] nArray = new int[n3 + 1];
        int[] nArray2 = new int[n3 + 1];
        for (n2 = 0; n2 <= n3; ++n2) {
            nArray[n2] = n2;
        }
        for (int i2 = 1; i2 <= n4; ++i2) {
            char c2 = string2.charAt(i2 - 1);
            nArray2[0] = i2;
            for (n2 = 1; n2 <= n3; ++n2) {
                int n5 = string.charAt(n2 - 1) == c2 ? 0 : 1;
                nArray2[n2] = Math.min(Math.min(nArray2[n2 - 1] + 1, nArray[n2] + 1), nArray[n2 - 1] + n5);
            }
            int[] nArray3 = nArray;
            nArray = nArray2;
            nArray2 = nArray3;
        }
        return nArray[n3];
    }

    private static <T extends Enum<?>> T a(T[] TArray, String string) {
        string = string.toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
        for (T t2 : TArray) {
            if (!string.equals(((Enum)t2).name().toLowerCase(Locale.ROOT)) && (!string.equals(axw) || !((Enum)t2).name().equals(axx))) continue;
            return t2;
        }
        for (T t2 : TArray) {
            String string2 = ((Enum)t2).name().toLowerCase(Locale.ROOT);
            if (!string2.replace(axy, "").equals(string) && !string2.startsWith(string)) continue;
            return t2;
        }
        return null;
    }

    static {
        awR = nL.h("wg81yA==", -288197843);
        awS = nL.h("knw=", -1562399253);
        awT = nL.h("tOF/9Ax+WQr6X/EJvnCmsIuYCQ6GmW+PKH87qZqj8UYBPV9oza0jI5Y8M7m5mPrh", -66421491);
        awU = nL.h("lP/dp7Fd44uILehG2eHFlKYM0gfuVyWZ3I0YyO44mfNOjIpkuqN65gODSb45ootUYQ==", 1821504156);
        awV = nL.h("SQ==", -1526424171);
        awW = nL.h("+nxN5H8f5aU3YVWtC+Q=", -876947119);
        awX = nL.h("LnLdA8YUKhnB", -2102332528);
        awY = nL.h("bHSBAeCMyg3mjBUrGuzMEn8AXEiFHNGamA==", -637939662);
        awZ = nL.h("EbD4kbnWf6+m", -954012687);
        axa = nL.h("wjDKuMc=", 1102546103);
        axb = nL.h("9eFO/qJJvST5AGcEhFE1vzNXWTdM7zeY3f7te2Yur+pno4TV9wgpPm71DAA5", 930876193);
        axc = nL.h("cfT72CU/JoKnBYxWQ1tw9hHM19oUAkQEktnJT7jK6cAg", -225735092);
        axd = nL.h("YGIN8lxdnVBrpTRz8xZHe/5DzbxL3pSChh9itYXy8gE=", 1992505469);
        axe = nL.h("TxH7OIBfYsbDnimGgiJVnxXWxth0azTdUNPQBuCRjA==", 502441380);
        axf = nL.h("jS8=", -685030130);
        axg = nL.h("l2YXIct0a5w2zy/I", -1696732542);
        axh = nL.h("v8O0SbPWzHKKKbP/F5zXSIyT+QSOYkNEkD976Q==", -1482165843);
        axi = nL.h("QA==", -1583054393);
        axj = nL.h("ONXc5h3zJYvNUnKz448=", -1145799780);
        axk = nL.h("IQ==", -365200791);
        axl = nL.h("mB+PQWhgHAeczoamQ8UIPwq8NSdG7GI=", -2057985936);
        axm = nL.h("viM=", -246351011);
        axn = nL.h("hw==", 1610324669);
        axo = nL.h("Cf0WSB0=", 1857474513);
        axp = nL.h("S5p2", -257003676);
        axq = nL.h("nYQv", 1933057042);
        axr = nL.h("YrfmVA1dSTneYUdEfw2fi4WkFVa5V8M5RITEHTE=", 1895493330);
        axs = nL.h("XIdCroG9PkKBjs9n2abmZwn83YlqYNVCohE6qlaR", -1101460601);
        axt = nL.h("F+n3BpvUjhdNm/IokKwWzZskZNpyEal6EOm0e6SipTgBHGaHYf0=", 1002076813);
        axu = nL.h("Ujb2PgOO", -176743926);
        axv = nL.h("jkt44V3DgVC71DO+TdEpHYyDvS4mIkoy", -1835274848);
        axw = nL.h("HSgDxg==", -674486508);
        axx = nL.h("86MV4cRCMWEfZBbw", -1626830175);
        axy = nL.h("UQ==", 736654715);
        axz = nL.h("1GFpmQ2F2uII2h67wxqobA==", 1883138632);
        awP = Logger.getLogger(CommandManager.class.getCanonicalName());
        awQ = false;
        try {
            Class.forName(axz);
            awQ = true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
    }
}

