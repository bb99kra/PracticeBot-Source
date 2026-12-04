/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Collections2
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.api.util;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.collect.Collections2;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging$DebugFormatter;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.Translator;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitAudiences;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftComponentSerializer;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser$TagProvider;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$Single;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.StandardTags;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Messaging {
    private static BukkitAudiences aJj;
    private static final Pattern aJk;
    private static final Splitter aJl;
    private static final Map<String, String> aJm;
    private static boolean g1;
    private static Logger aJn;
    private static TagResolver aJo;
    private static String aJp;
    private static final Pattern aJq;
    private static final Pattern aJr;
    private static final Pattern aJs;
    private static String aJt;
    private static final Pattern aJu;
    private static final Pattern aJv;
    private static Logger aJw;
    private static String aJx;
    private static BiConsumer<Player, Object> aJy;
    private static MiniMessage aJz;
    private static Pattern aJA;
    private static boolean aJB;
    private static final Joiner aJC;
    private static final Pattern aJD;
    private static final /* synthetic */ String aJE;
    private static final /* synthetic */ String aJF;
    private static final /* synthetic */ String aJG;
    private static final /* synthetic */ String aJH;
    private static final /* synthetic */ String aJI;
    private static final /* synthetic */ String aJJ;
    private static final /* synthetic */ String aJK;
    private static final /* synthetic */ String aJL;
    private static final /* synthetic */ String aJM;
    private static final /* synthetic */ String aJN;
    private static final /* synthetic */ String aJO;
    private static final /* synthetic */ String aJP;
    private static final /* synthetic */ String aJQ;
    private static final /* synthetic */ String aJR;
    private static final /* synthetic */ String aJS;
    private static final /* synthetic */ String aJT;
    private static final /* synthetic */ String aJU;
    private static final /* synthetic */ String aJV;
    private static final /* synthetic */ String aJW;
    private static final /* synthetic */ String aJX;
    private static final /* synthetic */ String aJY;
    private static final /* synthetic */ String aJZ;
    private static final /* synthetic */ String aKa;
    private static final /* synthetic */ String aKb;
    private static final /* synthetic */ String aKc;
    private static final /* synthetic */ String aKd;
    private static final /* synthetic */ String aKe;
    private static final /* synthetic */ String aKf;
    private static final /* synthetic */ String aKg;
    private static final /* synthetic */ String aKh;
    private static final /* synthetic */ String aKi;
    private static final /* synthetic */ String aKj;
    private static final /* synthetic */ String aKk;
    private static final /* synthetic */ String aKl;
    private static final /* synthetic */ String aKm;
    private static final /* synthetic */ String aKn;
    private static final /* synthetic */ String aKo;
    private static final /* synthetic */ String aKp;
    private static final /* synthetic */ String aKq;
    private static final /* synthetic */ String aKr;
    private static final /* synthetic */ String aKs;
    private static final /* synthetic */ String aKt;
    private static final /* synthetic */ String aKu;
    private static final /* synthetic */ String aKv;
    private static final /* synthetic */ String aKw;
    private static final /* synthetic */ String aKx;
    private static final /* synthetic */ String aKy;
    private static final /* synthetic */ String aKz;
    private static final /* synthetic */ String aKA;
    private static final /* synthetic */ String aKB;
    private static final /* synthetic */ String aKC;
    private static final /* synthetic */ String aKD;
    private static final /* synthetic */ String aKE;
    private static final /* synthetic */ String aKF;
    private static final /* synthetic */ String aKG;
    private static final /* synthetic */ String aKH;
    private static final /* synthetic */ String aKI;
    private static final /* synthetic */ String aKJ;
    private static final /* synthetic */ String aKK;
    private static final /* synthetic */ String aKL;
    private static final /* synthetic */ String aKM;
    private static final /* synthetic */ String aKN;
    private static final /* synthetic */ String aKO;
    private static final /* synthetic */ String aKP;
    private static final /* synthetic */ String aKQ;
    private static final /* synthetic */ String aKR;
    private static final /* synthetic */ String aKS;
    private static final /* synthetic */ String aKT;
    private static final /* synthetic */ String aKU;
    private static final /* synthetic */ String aKV;

    public static void a(File file, boolean bl2, boolean bl3, String string, String string2, String string3, BiConsumer<Player, Object> biConsumer) {
        aJB = bl3;
        g1 = bl2;
        aJx = string.replace(aJE, aJF);
        aJt = string2.replace(aJG, aJH);
        if (aJt.equals(aJI)) {
            aJt = aJH;
        }
        aJp = string3.replace(aJJ, aJK);
        if (Bukkit.getLogger() != null) {
            aJn = aJw = Bukkit.getLogger();
        }
        if (NexusCoreAPI.im() != null) {
            aJy = biConsumer;
            try {
                if (MinecraftComponentSerializer.isSupported()) {
                    aJj = BukkitAudiences.create(NexusCoreAPI.im());
                } else {
                    Messaging.f(aJL);
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        if (file != null) {
            aJn = Logger.getLogger(aJM);
            try {
                FileHandler fileHandler = new FileHandler(file.getAbsolutePath(), true);
                fileHandler.setFormatter(new Messaging$DebugFormatter());
                aJn.setUseParentHandlers(false);
                aJn.addHandler(fileHandler);
            }
            catch (SecurityException securityException) {
                securityException.printStackTrace();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
    }

    public static String F(String string) {
        if (string == null) {
            return null;
        }
        string = ChatColor.translateAlternateColorCodes((char)'&', (String)string);
        Matcher matcher = aJs.matcher(string);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, aJN);
        }
        matcher.appendTail(stringBuffer);
        matcher = aJr.matcher(stringBuffer.toString());
        stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, aJO);
        }
        matcher.appendTail(stringBuffer);
        matcher = aJv.matcher(stringBuffer.toString());
        stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, aJm.get(matcher.group(1) == null ? matcher.group(2).toLowerCase(Locale.ROOT) : matcher.group(1).toLowerCase(Locale.ROOT)));
        }
        matcher.appendTail(stringBuffer);
        if (!aJB || aJA == null) {
            return stringBuffer.toString();
        }
        return aJA.matcher(stringBuffer.toString()).replaceAll(aJP);
    }

    public static void d(Object ... objectArray) {
        if (Messaging.ow()) {
            aJn.log(Level.INFO, aJQ + aJC.join(objectArray));
        }
    }

    public static void m(Supplier<String> supplier) {
        Messaging.d(supplier.get());
    }

    public static boolean ow() {
        return g1;
    }

    private static void a(Level level, Object ... objectArray) {
        aJw.log(level, aJQ + aJC.join(objectArray));
    }

    public static void e(Object ... objectArray) {
        Messaging.a(Level.INFO, objectArray);
    }

    public static void a(String string, Object ... objectArray) {
        Messaging.a(Level.INFO, Translator.e(string, objectArray));
    }

    public static Object G(String string) {
        if (aJj != null && aJz != null) {
            return MinecraftComponentSerializer.get().serialize((Component)aJz.deserialize(Messaging.F(string)));
        }
        return null;
    }

    public static String H(String string) {
        if (aJj != null && aJz != null) {
            return BukkitComponentSerializer.legacy().serialize((Component)aJz.deserialize(Messaging.F(string)));
        }
        return Messaging.F(string);
    }

    public static List<String> I(String string2) {
        return aJl.splitToStream((CharSequence)string2).map(string -> Messaging.H(string)).collect(Collectors.toList());
    }

    private static String J(String string) {
        String string2 = string.trim();
        String string3 = aJx;
        String string4 = Messaging.F(string2);
        if (!string4.isEmpty()) {
            if (string4.charAt(0) == '\u00a7') {
                ChatColor chatColor = ChatColor.getByChar((String)string4.substring(1, 2));
                if (chatColor == null) {
                    string = string3 + string;
                } else {
                    string3 = chatColor.toString();
                }
            } else {
                string = string3 + string;
            }
        }
        string = aJk.matcher(string).replaceAll(aJR);
        string = aJu.matcher(string).replaceAll(aJt);
        string = aJq.matcher(string).replaceAll(aJp);
        return string.replace(aJS, aJx);
    }

    public static void a(CommandSender commandSender, Object ... objectArray) {
        Messaging.a(commandSender, aJC.join(objectArray), true);
    }

    public static void b(CommandSender commandSender, Object ... objectArray) {
        Messaging.a(commandSender, aJC.join(objectArray), false);
    }

    public static void c(CommandSender commandSender, Object ... objectArray) {
        Messaging.a(commandSender, aJp + aJC.join(objectArray));
    }

    public static void a(CommandSender commandSender, String string, Object ... objectArray) {
        Messaging.a(commandSender, aJp + Translator.e(string, objectArray));
    }

    private static void a(CommandSender commandSender, String string, boolean bl2) {
        Player player = commandSender instanceof Player ? (Player)commandSender : null;
        for (String string2 : aJl.split((CharSequence)string)) {
            if (bl2) {
                string2 = Messaging.J(string2);
            }
            string2 = Messaging.F(string2);
            if (aJy != null && player != null) {
                aJy.accept(player, Messaging.G(string2));
                continue;
            }
            if (aJj != null) {
                aJj.sender(commandSender).sendMessage((Component)aJz.deserialize(string2));
                continue;
            }
            commandSender.sendMessage(string2);
        }
    }

    public static void b(CommandSender commandSender, String string, Object ... objectArray) {
        Messaging.a(commandSender, Translator.e(string, objectArray), true);
    }

    public static void c(CommandSender commandSender, String string, Object ... objectArray) {
        Messaging.a(commandSender, Translator.e(string, objectArray), false);
    }

    public static void a(CommandSender commandSender, Object object, NPC nPC) {
        Messaging.a(commandSender, Placeholders.a(object.toString(), commandSender, nPC), true);
    }

    public static void b(CommandSender commandSender, Object object, NPC nPC) {
        Messaging.a(commandSender, Placeholders.a(object.toString(), commandSender, nPC), false);
    }

    public static void f(Object ... objectArray) {
        Messaging.a(Level.SEVERE, objectArray);
    }

    public static void b(String string, Object ... objectArray) {
        Messaging.a(Level.SEVERE, Translator.e(string, objectArray));
    }

    public static String K(String string) {
        String string2 = Messaging.F(string);
        if (aJo != null) {
            string2 = Messaging.stripTags(string2, aJo);
        }
        return ChatColor.stripColor((String)string2).replace(aJT, "");
    }

    private static String stripTags(String string, TagResolver tagResolver) {
        StringBuilder stringBuilder = new StringBuilder();
        List<Token> list = TokenParser.tokenize(string, true);
        block4: for (Token token : list) {
            switch (token.type()) {
                case TEXT: {
                    stringBuilder.append(string, token.startIndex(), token.endIndex());
                    continue block4;
                }
                case OPEN_TAG: 
                case CLOSE_TAG: 
                case OPEN_CLOSE_TAG: {
                    if (token.childTokens().isEmpty()) {
                        stringBuilder.append(string, token.startIndex(), token.endIndex());
                        continue block4;
                    }
                    if (tagResolver.has(TokenParser$TagProvider.sanitizePlaceholderName(token.childTokens().get(0).get(string).toString()))) continue block4;
                    stringBuilder.append(string, token.startIndex(), token.endIndex());
                    continue block4;
                }
            }
            throw new IllegalArgumentException(aJU + (Object)((Object)token.type()));
        }
        return stringBuilder.toString();
    }

    public static Object L(String string) {
        if (aJj != null && aJz != null) {
            return aJz.deserialize(Messaging.F(string));
        }
        return null;
    }

    public static String c(String string, Object ... objectArray) {
        return Messaging.J(Translator.e(string, objectArray));
    }

    public static String ab(Object object) {
        if (object == null) {
            return "";
        }
        String string = object.toString();
        return aJD.matcher(string).find() ? Messaging.c(string, new Object[0]) : string;
    }

    public static void g(Object ... objectArray) {
        Messaging.a(Level.WARNING, objectArray);
    }

    static {
        aJE = nL.h("3shY", 1058144375);
        aJF = nL.h("/J9Su/uR2w==", 844877210);
        aJG = nL.h("n1Ol", -100586452);
        aJH = nL.h("BXNDasQv7Cc=", -1224465991);
        aJI = nL.h("P3j32jN4", -1585977176);
        aJJ = nL.h("Eq9u", 506564849);
        aJK = nL.h("fmNHyJ4=", -1422026761);
        aJL = nL.h("MpOnh6jpFSXqhHKuJuFakyesBRtTHRzG7XW8PKaH+r/+YIWTF8M6LGdy/mHUDeSa9BI75NWJGS4liHWc9mjnRj5LsG1Zqj3nKCutLQDTTm6pGJ1LRphTWUqN0isNeb9KYqGyINbzm0ZF31rhjQpDjLKpxQ+8njKzHzrIDETTi7fJJYzVXqOLmW+WVl12AP+aLP0+", -1601671465);
        aJM = nL.h("J9oenSWizqu93g==", 143690922);
        aJN = nL.h("/r3bpT1Rp623ryJXiQSK", 1144801149);
        aJO = nL.h("XIhPvQ==", -125117105);
        aJP = nL.h("VEvBXWCMMQ==", -1007140364);
        aJQ = nL.h("R+2wzJVLUxolPeQ=", -190703409);
        aJR = nL.h("tENkL8GwTx84tOmt7w==", -362549608);
        aJS = nL.h("n8o=", -2144936925);
        aJT = nL.h("K+K7MMQ=", -494050981);
        aJU = nL.h("Pb1qcU4nxjo31lp2J1q+7QrC4ZU9+Hk=", -992757753);
        aJV = nL.h("3Ei+uXa4dQ==", 890153515);
        aJW = nL.h("Ico=", -609050680);
        aJX = nL.h("8E5+157eNrl8LzASVvoowTVwxTwCV/+n1btkgWBgCvGtfDnGhM+4XFjkDuwjjDLqOLEKIg==", 1628140079);
        aJY = nL.h("R/VakbMcQg4XyJmAREHMQEE08IP6dJllBBuUaPsIv0qFWDmo+C0minmWVjQSqaFEWQDhfKaajHJw5Et88IyISw3CnQ8=", -120501169);
        aJZ = nL.h("5W0=", 1253775929);
        aKa = nL.h("gnbF8PVSXpQDZe2w3bqCoxZXhePBUSElOg==", 942205209);
        aKb = nL.h("OpsIddrvG9g=", 1675350160);
        aKc = nL.h("GQ==", -1632922009);
        aKd = nL.h("gcDMkg==", -2031961626);
        aKe = nL.h("WocpY0lvabCu8lX5CCvxjhzYHEsgcRG9Jo2nS5ELA9VQ2ErzIY1pL/ze", 1957420042);
        aKf = nL.h("rA==", 1891532496);
        aKg = nL.h("2xYL7Vsgag==", 1369980112);
        aKh = nL.h("Tw==", -820143529);
        aKi = nL.h("EQUim+iJeA97+as=", 357598543);
        aKj = nL.h("nQ==", -1301383267);
        aKk = nL.h("zPfA8vvCxDq582kP", 1569841333);
        aKl = nL.h("4g==", 1649615974);
        aKm = nL.h("/aq1jQrbiU37Axg=", -1940448609);
        aKn = nL.h("gQ==", -666704892);
        aKo = nL.h("WMfiEbRJL2IYvQ==", 1280141304);
        aKp = nL.h("jA==", -1189100400);
        aKq = nL.h("BKAxseTRNj+M06ewVg==", 234696696);
        aKr = nL.h("Qw==", 721608226);
        aKs = nL.h("WmRO0tWK", 1696987836);
        aKt = nL.h("tA==", 1941115009);
        aKu = nL.h("AaU6QE2V", 1718208266);
        aKv = nL.h("3g==", -1479100236);
        aKw = nL.h("jgD3ofeH3l1eyf4=", -2049027355);
        aKx = nL.h("og==", -262822953);
        aKy = nL.h("oFrDdGmg", -611534542);
        aKz = nL.h("oQ==", -1520867119);
        aKA = nL.h("cg==", 775795294);
        aKB = nL.h("LDyHYvav", -1125755859);
        aKC = nL.h("Eg==", -1372159568);
        aKD = nL.h("2w==", 1775342137);
        aKE = nL.h("b7g/byxfGziTYnTjRB0=", -278661292);
        aKF = nL.h("fA==", 1477601700);
        aKG = nL.h("qw==", 1261668932);
        aKH = nL.h("kFtBCTavvA==", -1106389361);
        aKI = nL.h("9g==", -1711066093);
        aKJ = nL.h("KM7ulw==", -1100501149);
        aKK = nL.h("+w==", -197271716);
        aKL = nL.h("i5i8", 467233975);
        aKM = nL.h("YA==", 305387269);
        aKN = nL.h("8oE9aHs=", -220610109);
        aKO = nL.h("iw==", 2073806218);
        aKP = nL.h("6E7f", -1315011896);
        aKQ = nL.h("fg==", 518096144);
        aKR = nL.h("A57i", -2033643339);
        aKS = nL.h("NA==", -2082789637);
        aKT = nL.h("HtvWs248dg==", -1433795903);
        aKU = nL.h("Am8Yn4+lfkEUioohVXs=", -1719223985);
        aKV = nL.h("jBZ9", 2011097583);
        aJk = Pattern.compile(aJV, 8);
        aJl = Splitter.on((Pattern)aJk);
        aJm = new HashMap<String, String>();
        g1 = false;
        aJp = aJK;
        aJq = Pattern.compile(aJW, 16);
        aJr = Pattern.compile(aJX, 2);
        aJs = Pattern.compile(aJY.replace('&', '\u00a7'), 2);
        aJt = aJH;
        aJu = Pattern.compile(aJZ, 16);
        aJv = Pattern.compile(aKa, 2);
        aJw = Logger.getLogger(aKb);
        aJx = aJF;
        aJB = true;
        aJC = Joiner.on((String)aKc).useForNull(aKd);
        aJD = Pattern.compile(aKe);
        aJm.put(aKf, aKg);
        aJm.put(aKh, aKi);
        aJm.put(aKj, aKk);
        aJm.put(aKl, aKm);
        aJm.put(aKn, aKo);
        aJm.put(aKp, aKq);
        aJm.put(aKr, aKs);
        aJm.put(aKt, aKu);
        aJm.put(aKv, aKw);
        aJm.put(aKx, aKy);
        aJm.put(aKz, aJF);
        aJm.put(aKA, aKB);
        aJm.put(aKC, aJK);
        aJm.put(aKD, aKE);
        aJm.put(aKF, aJH);
        aJm.put(aKG, aKH);
        aJm.put(aKI, aKJ);
        aJm.put(aKK, aKL);
        aJm.put(aKM, aKN);
        aJm.put(aKO, aKP);
        aJm.put(aKQ, aKR);
        aJm.put(aKS, aKT);
        try {
            aJA = Pattern.compile(Joiner.on((char)'|').join((Iterable)Collections2.transform(NamedTextColor.NAMES.values(), namedTextColor -> '<' + namedTextColor.toString() + '>')) + aKU, 2);
            TagResolver$Single tagResolver$Single = TagResolver.resolver(aKV, Tag.styling(style$Builder -> Arrays.stream(TextDecoration.values()).forEach(textDecoration -> style$Builder.decoration((TextDecoration)textDecoration, false))));
            aJz = MiniMessage.builder().editTags(tagResolver$Builder -> tagResolver$Builder.resolver(tagResolver$Single)).build();
            aJo = TagResolver.builder().resolvers(tagResolver$Single, StandardTags.clickEvent(), StandardTags.color(), StandardTags.rainbow(), StandardTags.reset(), StandardTags.gradient(), StandardTags.transition(), StandardTags.decorations(), StandardTags.font()).build();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

