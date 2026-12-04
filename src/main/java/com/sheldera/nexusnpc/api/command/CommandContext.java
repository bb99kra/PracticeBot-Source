/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.CharMatcher
 *  com.google.common.base.Joiner
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.command.BlockCommandSender
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.EulerAngle
 *  org.bukkit.util.Vector
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 */
package com.sheldera.nexusnpc.api.command;

import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.practicebot.x.nL;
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
    protected final Set<Character> awk = new HashSet<Character>();
    private Location location = null;
    private final String[] awl;
    private final CommandSender awm;
    protected final Map<String, String> awn = new HashMap<String, String>();
    private static final Pattern awo;
    private static final Pattern awp;
    private static final Splitter awq;
    private static final Pattern awr;
    private static final /* synthetic */ String aws;
    private static final /* synthetic */ String awt;
    private static final /* synthetic */ String awu;
    private static final /* synthetic */ String awv;
    private static final /* synthetic */ String aww;
    private static final /* synthetic */ String awx;
    private static final /* synthetic */ String awy;
    private static final /* synthetic */ String awz;
    private static final /* synthetic */ String awA;
    private static final /* synthetic */ String awB;
    private static final /* synthetic */ String awC;
    private static final /* synthetic */ String awD;
    private static final /* synthetic */ String awE;
    private static final /* synthetic */ String awF;
    private static final /* synthetic */ String awG;
    private static final /* synthetic */ String awH;
    private static final /* synthetic */ String awI;

    public CommandContext(boolean bl2, CommandSender commandSender, String[] stringArray) {
        int n2;
        int n3;
        this.awm = commandSender;
        this.awl = new String[stringArray.length];
        System.arraycopy(stringArray, 0, this.awl, 0, stringArray.length);
        boolean[] blArray = new boolean[stringArray.length];
        block0: for (n3 = 1; n3 < stringArray.length; ++n3) {
            stringArray[n3] = stringArray[n3].trim();
            if (stringArray[n3].length() == 0) continue;
            if (stringArray[n3].charAt(0) == '{') {
                String string = stringArray[n3];
                for (n2 = n3 + 1; n2 < stringArray.length && CharMatcher.is((char)'{').countIn((CharSequence)string) - CharMatcher.is((char)'}').countIn((CharSequence)string) != 0; ++n2) {
                    string = string + aws + stringArray[n2];
                    stringArray[n2] = "";
                }
                stringArray[n3] = string;
                continue;
            }
            if (stringArray[n3].charAt(0) != '\'' && stringArray[n3].charAt(0) != '\"' && stringArray[n3].charAt(0) != '`') continue;
            char c2 = stringArray[n3].charAt(0);
            String string = stringArray[n3].substring(1);
            if (string.length() > 0 && string.charAt(string.length() - 1) == c2) {
                stringArray[n3] = string.substring(0, string.length() - 1);
                blArray[n3] = true;
                continue;
            }
            for (int i2 = n3 + 1; i2 < stringArray.length; ++i2) {
                if (stringArray[i2].isEmpty()) continue;
                String string2 = stringArray[i2].trim();
                string = string + aws + string2;
                if (string2.charAt(string2.length() - 1) != c2) continue;
                stringArray[n3] = string.substring(0, string.length() - 1);
                blArray[n3] = true;
                for (int i3 = n3 + 1; i3 <= i2; ++i3) {
                    stringArray[i3] = "";
                }
                continue block0;
            }
        }
        for (n3 = 1; n3 < stringArray.length; ++n3) {
            int n4 = stringArray[n3].length();
            if (n4 == 0 || blArray[n3]) continue;
            if (n3 + 1 < stringArray.length && n4 > 2 && awr.matcher(stringArray[n3]).matches()) {
                n2 = n3 + 1;
                while (stringArray[n2].length() == 0) {
                    if (++n2 < stringArray.length) continue;
                    n2 = -1;
                    break;
                }
                if (n2 == -1) continue;
                this.awn.put(stringArray[n3].toLowerCase().substring(2), stringArray[n2]);
                if (!bl2) continue;
                stringArray[n3] = "";
                stringArray[n2] = "";
                continue;
            }
            if (!awo.matcher(stringArray[n3]).matches()) continue;
            for (n2 = 1; n2 < stringArray[n3].length(); ++n2) {
                this.awk.add(Character.valueOf(stringArray[n3].charAt(n2)));
            }
            stringArray[n3] = "";
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : stringArray) {
            if ((string = string.trim()) == null || string.isEmpty()) continue;
            arrayList.add(string.trim());
        }
        this.arS = arrayList.toArray(new String[0]);
    }

    public CommandContext(CommandSender commandSender, String[] stringArray) {
        this(true, commandSender, stringArray);
    }

    public CommandContext(String[] stringArray) {
        this(null, stringArray);
    }

    public int ky() {
        return this.arS.length - 1;
    }

    public String kz() {
        return this.arS[0];
    }

    public double getDouble(int n2) {
        return Double.parseDouble(this.arS[n2 + 1]);
    }

    public double getDouble(int n2, double d2) {
        return n2 + 1 < this.arS.length ? Double.parseDouble(this.arS[n2 + 1]) : d2;
    }

    public String bv(String string) {
        return this.awn.get(string);
    }

    public String k(String string, String string2) {
        String string3 = this.awn.get(string);
        if (string3 == null) {
            return string2;
        }
        return string3;
    }

    public double bw(String string) {
        return Double.parseDouble(this.awn.get(string));
    }

    public double b(String string, double d2) {
        String string2 = this.awn.get(string);
        if (string2 == null) {
            return d2;
        }
        return Double.parseDouble(string2);
    }

    public int bx(String string) {
        return Integer.parseInt(this.awn.get(string));
    }

    public int b(String string, int n2) {
        String string2 = this.awn.get(string);
        if (string2 == null) {
            return n2;
        }
        return Integer.parseInt(string2);
    }

    public Set<Character> kA() {
        return this.awk;
    }

    public int by(String string) {
        return this.d1(this.awn.get(string));
    }

    public int c(String string, int n2) {
        String string2 = this.awn.get(string);
        if (string2 == null) {
            return n2;
        }
        return this.d1(string2);
    }

    public int D(int n2) {
        return Integer.parseInt(this.arS[n2 + 1]);
    }

    public int z(int n2, int n3) {
        if (n2 + 1 < this.arS.length) {
            try {
                return Integer.parseInt(this.arS[n2 + 1]);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        return n3;
    }

    public String E(int n2) {
        return this.a(n2, ' ');
    }

    public String a(int n2, char c2) {
        StringBuilder stringBuilder = new StringBuilder(this.arS[++n2]);
        for (int i2 = n2 + 1; i2 < this.arS.length; ++i2) {
            stringBuilder.append(c2).append(this.arS[i2]);
        }
        return stringBuilder.toString().trim();
    }

    public String[] aa(int n2, int n3) {
        String[] stringArray = new String[this.arS.length - n2 + n3];
        System.arraycopy(this.arS, n2, stringArray, n3, this.arS.length - n2);
        return stringArray;
    }

    public String kB() {
        return Joiner.on((char)' ').join((Object[])this.awl);
    }

    public Location kC() {
        if (this.location != null) {
            return this.location;
        }
        if (this.bz(awt)) {
            Entity entity = Bukkit.getEntity((UUID)UUID.fromString(this.bv(awt)));
            this.location = entity.getLocation();
            return this.location;
        }
        if (this.bz(awu)) {
            this.location = this.d0(this.bv(awu));
            return this.location;
        }
        Location location = null;
        if (this.awm instanceof Player) {
            location = ((Player)this.awm).getLocation();
        } else if (this.awm instanceof BlockCommandSender) {
            location = ((BlockCommandSender)this.awm).getBlock().getLocation();
        }
        this.location = location;
        return this.location;
    }

    public Location kD() {
        if (this.location != null) {
            return this.location;
        }
        Location location = null;
        if (this.awm instanceof Player) {
            location = ((Player)this.awm).getTargetBlock((Set)null, 64).getLocation();
        } else if (this.awm instanceof BlockCommandSender) {
            location = ((BlockCommandSender)this.awm).getBlock().getLocation();
        }
        if (this.bz(awu)) {
            this.location = this.d0(this.bv(awu));
            return this.location;
        }
        this.location = location;
        return this.location;
    }

    public String[] F(int n2) {
        String[] stringArray = new String[this.arS.length - n2 - 1];
        System.arraycopy(this.arS, n2 + 1, stringArray, 0, this.arS.length - n2 - 1);
        return stringArray;
    }

    public String getString(int n2) {
        return this.arS[n2 + 1];
    }

    public String getString(int n2, String string) {
        return n2 + 1 < this.arS.length ? this.arS[n2 + 1] : string;
    }

    public int G(int n2) {
        return this.d1(this.arS[n2 + 1]);
    }

    public Map<String, String> kE() {
        return this.awn;
    }

    public boolean kF() {
        return this.awn.size() > 0 || this.awk.size() > 0;
    }

    public boolean c(String ... stringArray) {
        for (String string : stringArray) {
            if (!this.bz(string)) continue;
            return true;
        }
        return false;
    }

    public boolean a(char c2) {
        return this.awk.contains(Character.valueOf(c2));
    }

    public boolean bz(String string) {
        return this.awn.containsKey(string);
    }

    public int kG() {
        return this.arS.length;
    }

    public boolean c0(String string) {
        return this.arS[0].equalsIgnoreCase(string);
    }

    public EulerAngle c1(String string2) {
        Iterator iterator = Splitter.on((char)',').splitToStream((CharSequence)string2).map(string -> {
            if (string.endsWith(awE)) {
                return Math.toRadians(Double.parseDouble(string.substring(0, string.length() - 1)));
            }
            if (string.endsWith(awF)) {
                string = string.substring(0, string.length() - 1);
            }
            return Double.parseDouble(string);
        }).iterator();
        return new EulerAngle(((Double)iterator.next()).doubleValue(), ((Double)iterator.next()).doubleValue(), ((Double)iterator.next()).doubleValue());
    }

    public Location d0(String string) {
        Location location = null;
        if (this.awm instanceof Player) {
            location = ((Player)this.awm).getLocation();
        } else if (this.awm instanceof BlockCommandSender) {
            location = ((BlockCommandSender)this.awm).getBlock().getLocation();
        }
        if (awp.asPredicate().test(string)) {
            return CommandContext.a(location != null ? location.getWorld() : null, string);
        }
        if (string.equals(awv) || string.equals(aww)) {
            return location;
        }
        if (string.equals(awx)) {
            if (this.awm instanceof Player) {
                return ((Player)this.awm).getTargetBlock((Set)null, 64).getLocation();
            }
            throw new CommandException(awy);
        }
        Player player = Bukkit.getPlayerExact((String)string);
        if (player == null) {
            throw new CommandException(awz);
        }
        return player.getLocation();
    }

    public int d1(String string) {
        char c2 = Character.toLowerCase((string = string.trim()).charAt(string.length() - 1));
        if (Character.isDigit(c2)) {
            return Integer.parseInt(string);
        }
        int n2 = 1;
        if (c2 == 's') {
            n2 = 20;
        }
        if (c2 == 'm') {
            n2 = 1200;
        }
        if (c2 == 'h') {
            n2 = 72000;
        }
        if (c2 == 'd') {
            n2 = 1728000;
        }
        return (int)Math.ceil(Double.parseDouble(string.substring(0, string.length() - 1)) * (double)n2);
    }

    public static Location a(World world, String string) {
        boolean bl2 = string.startsWith(awA);
        String[] stringArray = (String[])Iterables.toArray((Iterable)awq.split((CharSequence)string.replaceFirst(awA, "")), String.class);
        String string2 = world != null ? world.getName() : "";
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        switch (stringArray.length) {
            case 6: {
                if (bl2) {
                    string2 = stringArray[5].replaceFirst(awB, "");
                } else {
                    f3 = Float.parseFloat(stringArray[5]);
                }
            }
            case 5: {
                if (bl2) {
                    f3 = Float.parseFloat(stringArray[4]);
                } else {
                    f2 = Float.parseFloat(stringArray[4]);
                }
            }
            case 4: {
                if (bl2 && stringArray.length > 4) {
                    f2 = Float.parseFloat(stringArray[3]);
                } else {
                    string2 = stringArray[3].replaceFirst(awB, "");
                }
            }
            case 3: {
                d2 = Double.parseDouble(stringArray[0]);
                d3 = Double.parseDouble(stringArray[1]);
                d4 = Double.parseDouble(stringArray[2]);
                break;
            }
            default: {
                throw new CommandException(awC);
            }
        }
        World world2 = Bukkit.getWorld((String)string2);
        if (world2 == null) {
            throw new CommandException(awC);
        }
        return new Location(world2, d2, d3, d4, f2, f3);
    }

    public static Quaternionf e0(String string) {
        String[] stringArray = string.split(awD);
        return new Quaternionf(Double.parseDouble(stringArray[0]), Double.parseDouble(stringArray[1]), Double.parseDouble(stringArray[2]), Double.parseDouble(stringArray[3]));
    }

    public static Vector e1(String string) {
        String[] stringArray = string.split(awD);
        return new Vector(Double.parseDouble(stringArray[0]), Double.parseDouble(stringArray[1]), Double.parseDouble(stringArray[2]));
    }

    public static Vector3f f0(String string) {
        String[] stringArray = string.split(awD);
        return new Vector3f().set(Double.parseDouble(stringArray[0]), Double.parseDouble(stringArray[1]), Double.parseDouble(stringArray[2]));
    }

    static {
        aws = nL.h("aw==", -156712843);
        awt = nL.h("uT/D7S3IMVETQ1qlh7w=", -557004149);
        awu = nL.h("iNGSuoZ3qRo=", 1243175724);
        awv = nL.h("KNU=", 1459210365);
        aww = nL.h("B8s3sg==", 325803453);
        awx = nL.h("WLtBvBmU", -1583827430);
        awy = nL.h("fKOaqVKY/XO/2hetns360Tra3DRWJzwyo0e5Fk3RmnAM/ktHw5Sb6p/Ip8Mx", 717385919);
        awz = nL.h("XM4UN+Ypv1GqU0n0mLKOb2cPctlTYiixEJyArRKGOae+TnhC/CEXHLdd/jQxjfS1", 42157836);
        awA = nL.h("wds=", -86724589);
        awB = nL.h("5OA=", -131155119);
        awC = nL.h("aZ/VoWI0d/o+CQbJSed/vlNvE+n16ap68drZeZMReRd5rg==", -1219523384);
        awD = nL.h("mw==", 1555402162);
        awE = nL.h("lw==", -2138630512);
        awF = nL.h("/g==", -1927374875);
        awG = nL.h("Lgc7WzOorCumiEC4", 45633151);
        awH = nL.h("hZe6Bg==", 633233653);
        awI = nL.h("kt6Z8Auo545GjGHmRExzfMUC", 362084614);
        awo = Pattern.compile(awG);
        awp = Pattern.compile(awH);
        awq = Splitter.on((Pattern)Pattern.compile(awH)).omitEmptyStrings();
        awr = Pattern.compile(awI);
    }
}

