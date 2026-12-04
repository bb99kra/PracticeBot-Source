package com.sheldera.nexusnpc.api.util;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.collect.Collections2;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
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
   private static final Pattern aJk = Pattern.compile(Messaging.aJV, 8);
   private static final Splitter aJl = Splitter.on(aJk);
   private static final Map<String, String> aJm = new HashMap<>();
   private static boolean g1 = false;
   private static Logger aJn;
   private static TagResolver aJo;
   private static String aJp = Messaging.aJK;
   private static final Pattern aJq = Pattern.compile(Messaging.aJW, 16);
   private static final Pattern aJr = Pattern.compile(Messaging.aJX, 2);
   private static final Pattern aJs = Pattern.compile(Messaging.aJY.replace('&', '§'), 2);
   private static String aJt = Messaging.aJH;
   private static final Pattern aJu = Pattern.compile(Messaging.aJZ, 16);
   private static final Pattern aJv = Pattern.compile(Messaging.aKa, 2);
   private static Logger aJw = Logger.getLogger(Messaging.aKb);
   private static String aJx = Messaging.aJF;
   private static BiConsumer<Player, Object> aJy;
   private static MiniMessage aJz;
   private static Pattern aJA;
   private static boolean aJB = true;
   private static final Joiner aJC = Joiner.on(Messaging.aKc).useForNull(Messaging.aKd);
   private static final Pattern aJD = Pattern.compile(Messaging.aKe);

   public static void a(File var0, boolean var1, boolean var2, String var3, String var4, String var5, BiConsumer<Player, Object> var6) {
      aJB = var2;
      g1 = var1;
      aJx = var3.replace(aJE, aJF);
      aJt = var4.replace(aJG, aJH);
      if (aJt.equals(aJI)) {
         aJt = aJH;
      }

      aJp = var5.replace(aJJ, aJK);
      if (Bukkit.getLogger() != null) {
         aJw = Bukkit.getLogger();
         aJn = aJw;
      }

      if (NexusCoreAPI.im() != null) {
         aJy = var6;

         try {
            if (MinecraftComponentSerializer.isSupported()) {
               aJj = BukkitAudiences.create(NexusCoreAPI.im());
            } else {
               f(aJL);
            }
         } catch (Throwable var10) {
            var10.printStackTrace();
         }
      }

      if (var0 != null) {
         aJn = Logger.getLogger(aJM);

         try {
            FileHandler var7 = new FileHandler(var0.getAbsolutePath(), true);
            var7.setFormatter(new Messaging$DebugFormatter());
            aJn.setUseParentHandlers(false);
            aJn.addHandler(var7);
         } catch (SecurityException var8) {
            var8.printStackTrace();
         } catch (IOException var9) {
            var9.printStackTrace();
         }
      }
   }

   public static String F(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = ChatColor.translateAlternateColorCodes('&', var0);
         Matcher var1 = aJs.matcher(var0);
         StringBuffer var2 = new StringBuffer();

         while (var1.find()) {
            var1.appendReplacement(var2, aJN);
         }

         var1.appendTail(var2);
         var1 = aJr.matcher(var2.toString());
         var2 = new StringBuffer();

         while (var1.find()) {
            var1.appendReplacement(var2, aJO);
         }

         var1.appendTail(var2);
         var1 = aJv.matcher(var2.toString());
         var2 = new StringBuffer();

         while (var1.find()) {
            var1.appendReplacement(var2, aJm.get(var1.group(1) == null ? var1.group(2).toLowerCase(Locale.ROOT) : var1.group(1).toLowerCase(Locale.ROOT)));
         }

         var1.appendTail(var2);
         return aJB && aJA != null ? aJA.matcher(var2.toString()).replaceAll(aJP) : var2.toString();
      }
   }

   public static void d(Object... var0) {
      if (ow()) {
         aJn.log(Level.INFO, aJQ + aJC.join(var0));
      }
   }

   public static void m(Supplier<String> var0) {
      d(var0.get());
   }

   public static boolean ow() {
      return g1;
   }

   private static void a(Level var0, Object... var1) {
      aJw.log(var0, aJQ + aJC.join(var1));
   }

   public static void e(Object... var0) {
      a(Level.INFO, var0);
   }

   public static void a(String var0, Object... var1) {
      a(Level.INFO, Translator.e(var0, var1));
   }

   public static Object G(String var0) {
      return aJj != null && aJz != null ? MinecraftComponentSerializer.get().serialize(aJz.deserialize(F(var0))) : null;
   }

   public static String H(String var0) {
      return aJj != null && aJz != null ? BukkitComponentSerializer.legacy().serialize(aJz.deserialize(F(var0))) : F(var0);
   }

   public static List<String> I(String var0) {
      return aJl.splitToStream(var0).map(var0x -> H(var0x)).collect(Collectors.toList());
   }

   private static String J(String var0) {
      String var1 = var0.trim();
      String var2 = aJx;
      String var3 = F(var1);
      if (!var3.isEmpty()) {
         if (var3.charAt(0) == 167) {
            ChatColor var4 = ChatColor.getByChar(var3.substring(1, 2));
            if (var4 == null) {
               var0 = var2 + var0;
            } else {
               var2 = var4.toString();
            }
         } else {
            var0 = var2 + var0;
         }
      }

      var0 = aJk.matcher(var0).replaceAll(aJR);
      var0 = aJu.matcher(var0).replaceAll(aJt);
      var0 = aJq.matcher(var0).replaceAll(aJp);
      return var0.replace(aJS, aJx);
   }

   public static void a(CommandSender var0, Object... var1) {
      a(var0, aJC.join(var1), true);
   }

   public static void b(CommandSender var0, Object... var1) {
      a(var0, aJC.join(var1), false);
   }

   public static void c(CommandSender var0, Object... var1) {
      a(var0, aJp + aJC.join(var1));
   }

   public static void a(CommandSender var0, String var1, Object... var2) {
      a(var0, aJp + Translator.e(var1, var2));
   }

   private static void a(CommandSender var0, String var1, boolean var2) {
      Player var3 = var0 instanceof Player ? (Player)var0 : null;

      for (String var5 : aJl.split(var1)) {
         if (var2) {
            var5 = J(var5);
         }

         var5 = F(var5);
         if (aJy != null && var3 != null) {
            aJy.accept(var3, G(var5));
         } else if (aJj != null) {
            aJj.sender(var0).sendMessage(aJz.deserialize(var5));
         } else {
            var0.sendMessage(var5);
         }
      }
   }

   public static void b(CommandSender var0, String var1, Object... var2) {
      a(var0, Translator.e(var1, var2), true);
   }

   public static void c(CommandSender var0, String var1, Object... var2) {
      a(var0, Translator.e(var1, var2), false);
   }

   public static void a(CommandSender var0, Object var1, NPC var2) {
      a(var0, Placeholders.a(var1.toString(), var0, var2), true);
   }

   public static void b(CommandSender var0, Object var1, NPC var2) {
      a(var0, Placeholders.a(var1.toString(), var0, var2), false);
   }

   public static void f(Object... var0) {
      a(Level.SEVERE, var0);
   }

   public static void b(String var0, Object... var1) {
      a(Level.SEVERE, Translator.e(var0, var1));
   }

   public static String K(String var0) {
      String var1 = F(var0);
      if (aJo != null) {
         var1 = stripTags(var1, aJo);
      }

      return ChatColor.stripColor(var1).replace(aJT, "");
   }

   private static String stripTags(String var0, TagResolver var1) {
      StringBuilder var2 = new StringBuilder();

      for (Token var5 : TokenParser.tokenize(var0, true)) {
         switch (var5.type()) {
            case TEXT:
               var2.append(var0, var5.startIndex(), var5.endIndex());
               break;
            case OPEN_TAG:
            case CLOSE_TAG:
            case OPEN_CLOSE_TAG:
               if (var5.childTokens().isEmpty()) {
                  var2.append(var0, var5.startIndex(), var5.endIndex());
               } else if (!var1.has(TokenParser$TagProvider.sanitizePlaceholderName(var5.childTokens().get(0).get(var0).toString()))) {
                  var2.append(var0, var5.startIndex(), var5.endIndex());
               }
               break;
            default:
               throw new IllegalArgumentException(aJU + var5.type());
         }
      }

      return var2.toString();
   }

   public static Object L(String var0) {
      return aJj != null && aJz != null ? aJz.deserialize(F(var0)) : null;
   }

   public static String c(String var0, Object... var1) {
      return J(Translator.e(var0, var1));
   }

   public static String ab(Object var0) {
      if (var0 == null) {
         return "";
      } else {
         String var1 = var0.toString();
         return aJD.matcher(var1).find() ? c(var1) : var1;
      }
   }

   public static void g(Object... var0) {
      a(Level.WARNING, var0);
   }

   static {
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
         aJA = Pattern.compile(Joiner.on('|').join(Collections2.transform(NamedTextColor.NAMES.values(), var0x -> '<' + var0x.toString() + '>')) + aKU, 2);
         TagResolver$Single var0 = TagResolver.resolver(
            aKV, Tag.styling(var0x -> Arrays.stream(TextDecoration.values()).forEach(var1x -> var0x.decoration(var1x, false)))
         );
         aJz = MiniMessage.builder().editTags(var1x -> var1x.resolver(var0)).build();
         aJo = TagResolver.builder()
            .resolvers(
               var0,
               StandardTags.clickEvent(),
               StandardTags.color(),
               StandardTags.rainbow(),
               StandardTags.reset(),
               StandardTags.gradient(),
               StandardTags.transition(),
               StandardTags.decorations(),
               StandardTags.font()
            )
            .build();
      } catch (Throwable var1) {
         var1.printStackTrace();
      }
   }
}
