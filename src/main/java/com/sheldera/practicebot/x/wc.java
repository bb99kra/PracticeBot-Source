/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 */
package com.sheldera.practicebot.x;

import java.awt.Color;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.ChatColor;

public final class wc {
    private static final Pattern dJQ = Pattern.compile("&#([A-Fa-f0-9]{6})");
    private static final Pattern dJR = Pattern.compile("&x&([A-Fa-f0-9])&([A-Fa-f0-9])&([A-Fa-f0-9])&([A-Fa-f0-9])&([A-Fa-f0-9])&([A-Fa-f0-9])");
    private static final Pattern dJS = Pattern.compile("rgb:(\\d{1,3}),(\\d{1,3}),(\\d{1,3})");
    private static final Pattern dJT = Pattern.compile("<gradient:#([A-Fa-f0-9]{6}):#([A-Fa-f0-9]{6})>(.*?)</gradient>");

    private wc() {
    }

    public static String cO(String string) {
        if (string == null || string.isEmpty()) {
            return "";
        }
        string = wc.fz(string);
        string = wc.fw(string);
        string = wc.fx(string);
        string = wc.fy(string);
        string = wc.fA(string);
        return string;
    }

    public static String K(String string) {
        if (string == null) {
            return "";
        }
        return ChatColor.stripColor((String)wc.cO(string));
    }

    public static String eg(String string) {
        if (string == null) {
            return "";
        }
        Pattern pattern = Pattern.compile("\u00a7x\u00a7([A-Fa-f0-9])\u00a7([A-Fa-f0-9])\u00a7([A-Fa-f0-9])\u00a7([A-Fa-f0-9])\u00a7([A-Fa-f0-9])\u00a7([A-Fa-f0-9])");
        Matcher matcher = pattern.matcher(string);
        StringBuilder stringBuilder = new StringBuilder();
        while (matcher.find()) {
            String string2 = matcher.group(1) + matcher.group(2) + matcher.group(3) + matcher.group(4) + matcher.group(5) + matcher.group(6);
            matcher.appendReplacement(stringBuilder, "&#" + string2);
        }
        matcher.appendTail(stringBuilder);
        string = stringBuilder.toString();
        string = string.replace('\u00a7', '&');
        return string;
    }

    private static String fw(String string) {
        Matcher matcher = dJQ.matcher(string);
        StringBuilder stringBuilder = new StringBuilder();
        while (matcher.find()) {
            String string2 = matcher.group(1);
            matcher.appendReplacement(stringBuilder, wc.fB(string2));
        }
        matcher.appendTail(stringBuilder);
        return stringBuilder.toString();
    }

    private static String fx(String string) {
        Matcher matcher = dJR.matcher(string);
        StringBuilder stringBuilder = new StringBuilder();
        while (matcher.find()) {
            String string2 = matcher.group(1) + matcher.group(2) + matcher.group(3) + matcher.group(4) + matcher.group(5) + matcher.group(6);
            matcher.appendReplacement(stringBuilder, wc.fB(string2));
        }
        matcher.appendTail(stringBuilder);
        return stringBuilder.toString();
    }

    private static String fy(String string) {
        Matcher matcher = dJS.matcher(string);
        StringBuilder stringBuilder = new StringBuilder();
        while (matcher.find()) {
            int n2 = wc.dL(Integer.parseInt(matcher.group(1)));
            int n3 = wc.dL(Integer.parseInt(matcher.group(2)));
            int n4 = wc.dL(Integer.parseInt(matcher.group(3)));
            String string2 = String.format("%02X%02X%02X", n2, n3, n4);
            matcher.appendReplacement(stringBuilder, wc.fB(string2));
        }
        matcher.appendTail(stringBuilder);
        return stringBuilder.toString();
    }

    private static String fz(String string) {
        Matcher matcher = dJT.matcher(string);
        StringBuilder stringBuilder = new StringBuilder();
        while (matcher.find()) {
            Color color = Color.decode("#" + matcher.group(1));
            Color color2 = Color.decode("#" + matcher.group(2));
            String string2 = matcher.group(3);
            StringBuilder stringBuilder2 = new StringBuilder();
            int n2 = string2.length();
            for (int i2 = 0; i2 < n2; ++i2) {
                char c2;
                char c3 = string2.charAt(i2);
                if (c3 == '&' && i2 + 1 < n2 && "0123456789AaBbCcDdEeFfKkLlMmNnOoRr".indexOf(c2 = string2.charAt(i2 + 1)) != -1) {
                    stringBuilder2.append(c3).append(c2);
                    ++i2;
                    continue;
                }
                float f2 = n2 > 1 ? (float)i2 / (float)(n2 - 1) : 0.0f;
                int n3 = (int)((float)color.getRed() + f2 * (float)(color2.getRed() - color.getRed()));
                int n4 = (int)((float)color.getGreen() + f2 * (float)(color2.getGreen() - color.getGreen()));
                int n5 = (int)((float)color.getBlue() + f2 * (float)(color2.getBlue() - color.getBlue()));
                String string3 = String.format("%02X%02X%02X", wc.dL(n3), wc.dL(n4), wc.dL(n5));
                stringBuilder2.append(wc.fB(string3)).append(c3);
            }
            matcher.appendReplacement(stringBuilder, Matcher.quoteReplacement(stringBuilder2.toString()));
        }
        matcher.appendTail(stringBuilder);
        return stringBuilder.toString();
    }

    private static String fA(String string) {
        return ChatColor.translateAlternateColorCodes((char)'&', (String)string);
    }

    private static String fB(String string) {
        StringBuilder stringBuilder = new StringBuilder("\u00a7x");
        for (char c2 : string.toCharArray()) {
            stringBuilder.append('\u00a7').append(Character.toLowerCase(c2));
        }
        return stringBuilder.toString();
    }

    private static int dL(int n2) {
        return Math.max(0, Math.min(255, n2));
    }
}

