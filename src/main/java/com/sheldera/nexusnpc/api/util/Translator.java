/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.json.simple.JSONObject
 *  org.json.simple.parser.JSONParser
 *  org.json.simple.parser.ParseException
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.Translator$SaveResource;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Translator {
    private static final String aNi = nL.h("8Maay0B0T097eYkc9uALsjxV6KMI/Jo=", -1383511730);
    private final Map<String, String> aNj = Translator.oL();
    private final Locale defaultLocale;
    private final Map<String, MessageFormat> aNk = new HashMap<String, MessageFormat>();
    private final Map<String, String> aNl;
    private static Translator aNm;
    private static final Pattern aNn;
    private static final /* synthetic */ String aNo;
    private static final /* synthetic */ String aNp;
    private static final /* synthetic */ String aNq;
    private static final /* synthetic */ String aNr;
    private static final /* synthetic */ String aNs;
    private static final /* synthetic */ String aNt;
    private static final /* synthetic */ String aNu;
    private static final /* synthetic */ String aNv;
    private static final /* synthetic */ String aNw;
    private static final /* synthetic */ String aNx;
    private static final /* synthetic */ String aNy;
    private static final /* synthetic */ String aNz;
    private static final /* synthetic */ String aNA;
    private static final /* synthetic */ String aNB;
    private static final /* synthetic */ String aNC;
    private static final /* synthetic */ String aND;
    private static final /* synthetic */ String aNE;
    private static final /* synthetic */ String aNF;
    private static final /* synthetic */ String aNG;
    private static final /* synthetic */ String aNH;
    private static final /* synthetic */ String aNI;
    private static final /* synthetic */ String aNJ;
    private static final /* synthetic */ String aNK;
    private static final /* synthetic */ String aNL;

    private Translator(File file, Locale locale) {
        this.defaultLocale = locale;
        this.aNl = Translator.a(file, locale);
    }

    private String a(String string, Locale locale, Object ... objectArray) {
        String string2 = Translator.b(string, locale, new Object[0]);
        MessageFormat messageFormat = this.Z(string2);
        return messageFormat.format(objectArray);
    }

    private MessageFormat Z(String string) {
        MessageFormat messageFormat = this.aNk.get(string);
        if (messageFormat == null) {
            messageFormat = new MessageFormat(string);
            this.aNk.put(string, messageFormat);
        }
        return messageFormat;
    }

    private String aA(String string) {
        String string3 = this.aNl.computeIfAbsent(string, string2 -> this.aNj.get(string));
        return string3 == null ? aNo + string + aNo : string3;
    }

    public static String d(String string, Object ... objectArray) {
        MessageFormat messageFormat = aNm.Z(string);
        return messageFormat.format(objectArray);
    }

    private static Map<String, String> oL() {
        JSONObject jSONObject;
        JSONParser jSONParser = new JSONParser();
        InputStreamReader inputStreamReader = new InputStreamReader(nL.a(Translator.f(aNp, aNq)), StandardCharsets.UTF_8);
        try {
            jSONObject = (JSONObject)jSONParser.parse((Reader)inputStreamReader);
        }
        catch (Throwable throwable) {
            try {
                try {
                    ((Reader)inputStreamReader).close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (IOException | ParseException throwable3) {
                throwable3.printStackTrace();
                return null;
            }
        }
        ((Reader)inputStreamReader).close();
        return jSONObject;
    }

    private static Charset aB(String string) {
        Charset charset = aNn.matcher(string).find() && Charset.isSupported(aNr) ? Charset.forName(aNr) : StandardCharsets.UTF_8;
        return charset;
    }

    private static Map<String, String> a(File file, Locale locale) {
        Object object;
        Object object2;
        JSONParser jSONParser = new JSONParser();
        InputStream inputStream = null;
        Charset charset = Translator.aB(locale.toString() + aNs);
        if (new File(file, locale.toString() + aNs).exists()) {
            try {
                inputStream = new FileInputStream(new File(file, locale.toString() + aNs));
            }
            catch (FileNotFoundException fileNotFoundException) {
                fileNotFoundException.printStackTrace();
            }
        } else if (new File(file, locale.getLanguage() + aNs).exists()) {
            try {
                inputStream = new FileInputStream(new File(file, locale.getLanguage() + aNs));
            }
            catch (FileNotFoundException fileNotFoundException) {
                fileNotFoundException.printStackTrace();
            }
        } else {
            object2 = Translator.b(locale);
            inputStream = Translator.class.getResourceAsStream((String)object2);
            if (inputStream != null) {
                if (!locale.getLanguage().equals(aNt)) {
                    new Thread(new Translator$SaveResource(file, Translator.c(locale), (String)object2)).start();
                }
            } else {
                object = Translator.a(locale);
                inputStream = Translator.class.getResourceAsStream((String)object);
                if (inputStream != null && !locale.getLanguage().equals(aNt)) {
                    new Thread(new Translator$SaveResource(file, locale.getLanguage() + aNs, (String)object)).start();
                } else if (inputStream == null) {
                    inputStream = Translator.d(locale);
                }
            }
        }
        object2 = new InputStreamReader(nL.a(inputStream), charset);
        try {
            object = (JSONObject)jSONParser.parse((Reader)object2);
        }
        catch (Throwable throwable) {
            try {
                try {
                    ((Reader)object2).close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (IOException | NullPointerException | ParseException throwable3) {
                return new HashMap<String, String>();
            }
        }
        ((Reader)object2).close();
        return object;
    }

    public static void b(File file, Locale locale) {
        aNm = new Translator(file, locale);
    }

    private static String a(Locale locale) {
        return aNu + Translator.T(locale.getLanguage().toLowerCase(Locale.ROOT).hashCode());
    }

    private static String b(Locale locale) {
        String string = locale.getLanguage().toLowerCase(Locale.ROOT);
        String string2 = locale.getCountry().toLowerCase(Locale.ROOT);
        String string3 = string + (string2.isEmpty() ? "" : aNv + string2);
        return aNu + Translator.T(string3.hashCode());
    }

    private static String T(int n2) {
        return switch (n2) {
            case 3201 -> aNw;
            case 3239 -> aNx;
            case 3241 -> aNy;
            case 3246 -> aNz;
            case 3276 -> aNA;
            case 3325 -> aNB;
            case 102218274 -> aNC;
            case 3518 -> aND;
            case 3580 -> aNE;
            case 106984555 -> aNF;
            case 3886 -> aNG;
            case 115862836 -> aNH;
            default -> aNI;
        };
    }

    private static String c(Locale locale) {
        String string = locale.toString();
        return (string.isEmpty() ? locale.getLanguage() : string) + aNs;
    }

    private static InputStream d(Locale locale) {
        String string = locale.getLanguage();
        String string2 = locale.getCountry();
        if (string2.isEmpty()) {
            return Translator.f(aNJ + string + aNs);
        }
        return Translator.f(aNJ + string + aNK + string2 + aNs, aNJ + string + aNK + string2.toLowerCase(Locale.ROOT) + aNs, aNJ + locale.toString() + aNs, aNJ + string + aNs);
    }

    private static InputStream f(String ... stringArray) {
        for (String string : stringArray) {
            InputStream inputStream = Translator.class.getResourceAsStream(string);
            if (inputStream == null) continue;
            return inputStream;
        }
        return null;
    }

    private static String b(String string, Locale locale, Object ... objectArray) {
        return objectArray.length == 0 ? aNm.aA(string) : aNm.a(string, locale, objectArray);
    }

    public static String e(String string, Object ... objectArray) {
        return Translator.b(string, Translator.aNm.defaultLocale, objectArray);
    }

    static {
        aNo = nL.h("dg==", -1204547567);
        aNp = nL.h("G8O5q3PiRuuxXWmgUufFOgE33Nw2Bmgg3epcI7C8DRKQFx2I+HJQ", -2023798366);
        aNq = nL.h("qplEwsZWMXg=", 2139465897);
        aNr = nL.h("g4teK7F4Znfs", 806499012);
        aNs = nL.h("gkMQ86Y=", -1447519537);
        aNt = nL.h("Hu0=", -1464432231);
        aNu = nL.h("lSfGbKCSIV1QaIE2cTkiK2lWTRuWrR4=", 263646803);
        aNv = nL.h("5A==", 1059385004);
        aNw = nL.h("eZm274bJUlW633CEpqBV", -253276451);
        aNx = nL.h("TackOMDx50d8lqaqw+tWwA==", -1030717611);
        aNy = nL.h("mfoDBOVjKKcQGVRheH9QWA==", 409363649);
        aNz = nL.h("gw4k6aWf2VjPzY0zjQ==", 810939750);
        aNA = nL.h("sJi2wan4CYDHMoIKdt6Niw==", -1639266487);
        aNB = nL.h("cPpSfvm6XOqQSRIKKijO", 1209870776);
        aNC = nL.h("Rfd/OzdGJsBt4XPIGLcw", 683153764);
        aND = nL.h("sFo/6U31aDJev/ZiygY=", -375056507);
        aNE = nL.h("FsmMrXnrcxkEjzEFj8vX", 601589620);
        aNF = nL.h("Xu/dgX4FbRP5/mKpMVIdEIg=", -1620865873);
        aNG = nL.h("iJIquzqLsMzW/cvI/a8=", -923097442);
        aNH = nL.h("DZMj2YxjMQymyKriB/Uf8amfdg==", 448990276);
        aNI = nL.h("641TsGIVyf84lV+zJWDvHcAz", -352495286);
        aNJ = nL.h("fA==", 1379409174);
        aNK = nL.h("kg==", -1563818726);
        aNL = nL.h("PnJANzUOOxnO29dJ4adpfDc=", -310051790);
        aNn = Pattern.compile(aNL, 2);
    }
}

