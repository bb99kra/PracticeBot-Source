/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  com.google.common.primitives.Ints
 *  com.google.common.primitives.Longs
 *  org.bukkit.Bukkit
 *  org.bukkit.Color
 *  org.bukkit.Keyed
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Registry
 *  org.bukkit.World
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.api.util;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import com.sheldera.nexusnpc.api.util.PermissionUtil;
import com.sheldera.practicebot.x.nL;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Keyed;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.World;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;

public class SpigotUtil {
    private static boolean aMm;
    private static int[] aMn;
    private static final Pattern aMo;
    private static boolean aMp;
    private static final Map<Class<?>, Boolean> aMq;
    private static final Pattern aMr;
    private static boolean aMs;
    private static boolean awQ;
    private static Boolean aMt;
    private static final /* synthetic */ String aMu;
    private static final /* synthetic */ String aMv;
    private static final /* synthetic */ String aMw;
    private static final /* synthetic */ String aMx;
    private static final /* synthetic */ String aMy;
    private static final /* synthetic */ String aMz;
    private static final /* synthetic */ String aMA;
    private static final /* synthetic */ String aMB;
    private static final /* synthetic */ String aMC;
    private static final /* synthetic */ String aMD;
    private static final /* synthetic */ String aME;
    private static final /* synthetic */ String aMF;
    private static final /* synthetic */ String aMG;
    private static final /* synthetic */ String aMH;
    private static final /* synthetic */ String aMI;
    private static final /* synthetic */ String aMJ;
    private static final /* synthetic */ String aMK;
    private static final /* synthetic */ String aML;
    private static final /* synthetic */ String aMM;
    private static final /* synthetic */ String aMN;
    private static final /* synthetic */ String aMO;
    private static final /* synthetic */ String aMP;
    private static final /* synthetic */ String aMQ;
    private static final /* synthetic */ String aMR;
    private static final /* synthetic */ String aMS;
    private static final /* synthetic */ String aMT;
    private static final /* synthetic */ String aMU;
    private static final /* synthetic */ String aMV;

    public static boolean a(double d2, World world) {
        if (!aMs || world == null) {
            return d2 >= 0.0 && d2 <= 255.0;
        }
        try {
            return d2 >= (double)world.getMinHeight() && d2 <= (double)world.getMaxHeight();
        }
        catch (Throwable throwable) {
            aMs = false;
            return d2 >= 0.0 && d2 <= 255.0;
        }
    }

    public static <T extends Keyed> T a(Class<T> clazz, String ... stringArray) {
        if (SpigotUtil.z(clazz)) {
            return SpigotUtil.a(Bukkit.getRegistry(clazz), stringArray);
        }
        for (String string : stringArray) {
            try {
                return (T)((Keyed)Enum.valueOf(clazz, string));
            }
            catch (IllegalArgumentException illegalArgumentException) {
            }
        }
        return null;
    }

    public static NamespacedKey U(String string) {
        return SpigotUtil.q(string, aMu);
    }

    public static NamespacedKey q(String string, String string2) {
        int n2 = string.indexOf(58);
        string = n2 == -1 ? string2 + aMv + string.toLowerCase(Locale.ROOT) : string.substring(0, n2) + string.substring(n2).toLowerCase(Locale.ROOT);
        return NamespacedKey.fromString((String)string);
    }

    public static int d(EntityType entityType) {
        return SpigotUtil.oG() ? 256 : 64;
    }

    public static <T extends Keyed> T a(Registry<T> registry, String ... stringArray) {
        for (String string : stringArray) {
            NamespacedKey namespacedKey = SpigotUtil.U(string);
            Keyed keyed = registry.get(namespacedKey);
            if (keyed == null) continue;
            return (T)keyed;
        }
        return null;
    }

    public static int[] oE() {
        if (aMn == null) {
            String string = Bukkit.getBukkitVersion();
            if (string == null || string.isEmpty()) {
                aMn = new int[]{1, 8, 8};
                return aMn;
            }
            String[] stringArray = string.split(aMw);
            if (stringArray[1].contains(aMx)) {
                stringArray[1] = stringArray[1].split(aMx)[0];
            }
            if (stringArray[2].contains(aMx)) {
                stringArray[2] = stringArray[2].split(aMx)[0];
            }
            if (stringArray[2].contains(aMy) || stringArray[2].contains(aMz)) {
                stringArray[2] = aMA;
            }
            if (stringArray.length >= 3) {
                aMn = new int[]{Integer.parseInt(stringArray[0]), Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2])};
                return aMn;
            }
            aMn = new int[]{Integer.parseInt(stringArray[0]), Integer.parseInt(stringArray[1])};
            return aMn;
        }
        return aMn;
    }

    public static boolean oF() {
        return aMp;
    }

    public static boolean z(Class<?> clazz) {
        if (aMq.containsKey(clazz)) {
            return false;
        }
        try {
            return awQ && Keyed.class.isAssignableFrom(clazz) && Bukkit.getRegistry(clazz) != null;
        }
        catch (Exception exception) {
            aMq.put(clazz, true);
            return false;
        }
    }

    public static boolean oG() {
        if (aMt == null) {
            try {
                Enchantment.getByKey((NamespacedKey)Enchantment.getByName((String)aMB).getKey());
                aMt = true;
            }
            catch (Exception exception) {
                aMt = false;
            }
            catch (NoSuchMethodError noSuchMethodError) {
                aMt = false;
            }
        }
        return aMt;
    }

    public static Color V(String string) {
        if (!string.contains(aMC)) {
            return Color.fromRGB((int)Integer.decode(string));
        }
        List list = Splitter.on((char)',').splitToStream((CharSequence)string).map(Integer::parseInt).collect(Collectors.toList());
        if (list.size() == 3) {
            return Color.fromRGB((int)((Integer)list.get(0)), (int)((Integer)list.get(1)), (int)((Integer)list.get(2)));
        }
        if (list.size() == 4) {
            return Color.fromARGB((int)((Integer)list.get(3)), (int)((Integer)list.get(0)), (int)((Integer)list.get(1)), (int)((Integer)list.get(2)));
        }
        throw new NumberFormatException();
    }

    public static Duration a(String string, TimeUnit timeUnit) {
        if (timeUnit == null) {
            Integer n2 = Ints.tryParse((String)string);
            if (n2 != null) {
                return Duration.ofMillis(n2 * 50);
            }
        } else if (aMr.matcher(string).matches()) {
            return Duration.of(Longs.tryParse((String)string), SpigotUtil.b(timeUnit));
        }
        if (string.endsWith(aMD)) {
            return Duration.ofMillis(Integer.parseInt(string.substring(0, string.length() - 1)) * 50);
        }
        if ((string = aMo.matcher(string).replaceFirst(aME).replace(aMF, aMG).replace(aMH, aMI)).charAt(0) != 'P') {
            string = aMJ + string;
        }
        return Duration.parse(string);
    }

    /*
     * Exception decompiling
     */
    public static Predicate<Entity> W(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter$TooOptimisticMatchException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.getString(SwitchStringRewriter.java:404)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.access$600(SwitchStringRewriter.java:53)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter$SwitchStringMatchResultCollector.collectMatches(SwitchStringRewriter.java:368)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.ResetAfterTest.match(ResetAfterTest.java:24)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.KleeneN.match(KleeneN.java:24)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.MatchSequence.match(MatchSequence.java:26)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.ResetAfterTest.match(ResetAfterTest.java:23)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.rewriteComplex(SwitchStringRewriter.java:201)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.rewrite(SwitchStringRewriter.java:73)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:881)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static ItemStack b(ItemStack itemStack, String string) {
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            itemStack = new ItemStack(Material.STONE, 1);
        }
        if (string.contains(aMQ)) {
            return Bukkit.getItemFactory().createItemStack(string);
        }
        String[] stringArray = (String[])Iterables.toArray((Iterable)Splitter.on((char)',').split((CharSequence)string), String.class);
        if (stringArray.length == 0) {
            return itemStack;
        }
        Material material = Material.matchMaterial((String)stringArray[0]);
        if (material != null) {
            itemStack.setType(material);
        }
        if (stringArray.length > 1) {
            itemStack.setAmount(Ints.tryParse((String)stringArray[1]).intValue());
        }
        if (stringArray.length > 2) {
            Integer n2 = Ints.tryParse((String)stringArray[2]);
            itemStack.setDurability(n2.shortValue());
        }
        return itemStack;
    }

    public static int d1(String string) {
        try {
            Duration duration = SpigotUtil.a(string, null);
            return duration == null ? -1 : SpigotUtil.toTicks(duration);
        }
        catch (Exception exception) {
            return -1;
        }
    }

    public static CompletableFuture<Boolean> a(Entity entity, Location location) {
        return aMm ? entity.teleportAsync(location) : CompletableFuture.completedFuture(entity.teleport(location));
    }

    public static CompletableFuture<Boolean> b(Entity entity, Location location, PlayerTeleportEvent.TeleportCause teleportCause) {
        return aMm ? entity.teleportAsync(location, teleportCause) : CompletableFuture.completedFuture(entity.teleport(location, teleportCause));
    }

    private static ChronoUnit b(TimeUnit timeUnit) {
        switch (timeUnit) {
            case NANOSECONDS: {
                return ChronoUnit.NANOS;
            }
            case MICROSECONDS: {
                return ChronoUnit.MICROS;
            }
            case MILLISECONDS: {
                return ChronoUnit.MILLIS;
            }
            case SECONDS: {
                return ChronoUnit.SECONDS;
            }
            case MINUTES: {
                return ChronoUnit.MINUTES;
            }
            case HOURS: {
                return ChronoUnit.HOURS;
            }
            case DAYS: {
                return ChronoUnit.DAYS;
            }
        }
        throw new AssertionError();
    }

    public static int toTicks(Duration duration) {
        return (int)(TimeUnit.MILLISECONDS.convert(duration.getSeconds(), TimeUnit.SECONDS) + TimeUnit.MILLISECONDS.convert(duration.getNano(), TimeUnit.NANOSECONDS)) / 50;
    }

    private static /* synthetic */ boolean a(Collection collection, Entity entity) {
        return entity instanceof Player && PermissionUtil.a(collection, (Player)entity) != false;
    }

    private static /* synthetic */ boolean b(Collection collection, Entity entity) {
        return collection.stream().allMatch(string -> entity.hasPermission(string));
    }

    private static /* synthetic */ boolean c(Set set, Entity entity) {
        return set.contains(entity.getType());
    }

    private static /* synthetic */ EntityType X(String string) {
        return SpigotUtil.a(EntityType.class, string);
    }

    private static /* synthetic */ boolean h(Entity entity) {
        return true;
    }

    static {
        aMu = nL.h("7Nb29oHwgqsp", -2013721954);
        aMv = nL.h("Tw==", 1948269553);
        aMw = nL.h("w48=", -2095877595);
        aMx = nL.h("7w==", 196293185);
        aMy = nL.h("TJ7JiTM=", -1219423930);
        aMz = nL.h("kmmZ8f8=", -990860235);
        aMA = nL.h("ww==", 673045982);
        aMB = nL.h("k4dx54qlMXxkJOkL", 1567318660);
        aMC = nL.h("ZA==", -1074639024);
        aMD = nL.h("cw==", -1212991302);
        aME = nL.h("J2bo", -223952205);
        aMF = nL.h("DAtp", -679188564);
        aMG = nL.h("vw==", -605929266);
        aMH = nL.h("kFs=", 754238370);
        aMI = nL.h("og==", 2052686960);
        aMJ = nL.h("GQ0=", 133492708);
        aMK = nL.h("+A==", -1942897670);
        aML = nL.h("aw==", 2117134441);
        aMM = nL.h("dr7IrQ==", 2112051932);
        aMN = nL.h("FMDUGPXX5u1CpA==", -196087083);
        aMO = nL.h("iB7T8A==", -1089754222);
        aMP = nL.h("rOAbcl0=", 1337771979);
        aMQ = nL.h("PA==", -2059434446);
        aMR = nL.h("J/1PEokr", -1197659957);
        aMS = nL.h("++sLnXU=", -148630156);
        aMT = nL.h("S2SPwJxP3PE3PqhevdC32A==", -342876621);
        aMU = nL.h("txESsVALnK7CXsjq6YXIUveZ+h6/8+EQJB/g4Ea/+Gni3IyU+s0tjvW07qnx4ckaag==", -1039464632);
        aMV = nL.h("lkmSfkWZv9j3cNQaCA==", 1416032206);
        aMn = null;
        aMo = Pattern.compile(aMR);
        aMq = new WeakHashMap();
        aMr = Pattern.compile(aMS);
        aMs = true;
        try {
            awQ = Class.forName(aMT) != null;
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        try {
            aMp = Class.forName(aMU) != null;
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        try {
            aMm = Entity.class.getMethod(aMV, Location.class, PlayerTeleportEvent.TeleportCause.class) != null;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            // empty catch block
        }
    }
}

