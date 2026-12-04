package com.sheldera.nexusnpc.api.npc.templates;

import com.google.common.base.Joiner;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.YamlStorage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.bukkit.NamespacedKey;

public class TemplateRegistry {
   private final Path aGd;
   private final Map<NamespacedKey, Template> aGe = new HashMap<>();
   private final Multimap<String, Template> aGf = HashMultimap.create();

   public TemplateRegistry(Path var1) {
      this.aGd = var1;
      this.b(this.aGd);
   }

   public void a(NamespacedKey var1, NPC var2) {
      String var3 = var1.getNamespace();
      String var4 = aGg;
      File var5 = new File(this.aGd.toFile(), var3);
      var5.mkdirs();
      File var6 = new File(var5, var4);
      YamlStorage var7 = new YamlStorage(var6);
      if (!var7.oJ()) {
         throw new IllegalStateException();
      } else {
         DataKey var8 = var7.Y(var1.getKey()).z1(aGh);
         var2.save(var8.z1(aGi));
         var8.setBoolean(aGj, true);
         var8.B(aGk);
         var7.save();

         try {
            this.aGe.remove(var1);
            this.a(var3, var6);
         } catch (TemplateRegistry$TemplateLoadException var10) {
            var10.printStackTrace();
         }
      }
   }

   public Collection<Template> nD() {
      return this.aGe.values();
   }

   public Template a(NamespacedKey var1) {
      return this.aGe.get(var1);
   }

   public Collection<Template> t1(String var1) {
      return this.aGf.get(var1);
   }

   public boolean u0(String var1) {
      return this.aGe.keySet().stream().anyMatch(var1x -> var1x.getNamespace().equals(var1));
   }

   private void a(File var1, String var2, DataKey var3) {
      NamespacedKey var4 = new NamespacedKey(var2, var3.name().toLowerCase(Locale.ROOT));
      if (this.aGe.containsKey(var4)) {
         throw new TemplateRegistry$TemplateLoadException(aGl + var4);
      } else {
         TemplateRegistry$TemplateErrorReporter var5 = new TemplateRegistry$TemplateErrorReporter();

         Template var6;
         try {
            var6 = Template.a(var5, new TemplateWorkspace(var1), var4, var3);
         } catch (Exception var8) {
            var8.printStackTrace();
            throw new TemplateRegistry$TemplateLoadException(var8.getMessage());
         }

         if (var5.aGA.size() > 0) {
            throw new TemplateRegistry$TemplateLoadException(Joiner.on('\n').join(var5.aGA));
         } else {
            this.aGe.put(var4, var6);
            this.aGf.put(var4.getKey(), var6);
         }
      }
   }

   private void b(Path var1) {
      try {
         Files.walk(var1, 1).forEach(var2 -> {
            File var3x = var2.toFile();
            if (var3x.isFile() && var3x.getName().endsWith(aGt)) {
               try {
                  this.a(var1.toFile(), var3x);
               } catch (TemplateRegistry$TemplateLoadException var5) {
                  Messaging.f(aGz + var3x.getName() + aGy + var5.getMessage());
               }
            }
         });
         Files.walk(var1, 1).forEach(var1x -> {
            File var2 = var1x.toFile();
            if (var2.isDirectory() && !var2.getName().contains(aGw)) {
               try {
                  Files.walk(var1x, 1).forEach(var2x -> {
                     File var3x = var2x.toFile();
                     if (var3x.isFile() && var3x.getName().endsWith(aGt)) {
                        try {
                           this.a(var2.getName(), var3x);
                        } catch (TemplateRegistry$TemplateLoadException var5) {
                           Messaging.f(aGx + var3x.getName() + aGy + var5.getMessage());
                        }
                     }
                  });
               } catch (IOException var4) {
                  var4.printStackTrace();
               }
            }
         });
         Messaging.e(aGm, this.aGe.size(), aGn);
      } catch (IOException var3) {
         var3.printStackTrace();
      }
   }

   private void a(String var1, File var2) {
      YamlStorage var3 = new YamlStorage(var2);
      if (!var3.oJ()) {
         throw new TemplateRegistry$TemplateLoadException(aGo + var2.getName());
      } else {
         DataKey var4 = var3.Y("");

         for (DataKey var6 : var4.om()) {
            this.a(var2.getParentFile(), var1, var6);
         }
      }
   }

   private void a(File var1, File var2) {
      Messaging.e(aGp, var2.getName());
      YamlStorage var3 = new YamlStorage(var2);
      if (!var3.oJ()) {
         throw new TemplateRegistry$TemplateLoadException(aGq + var2.getName());
      } else {
         File var4 = new File(var1, aGr);
         if (!var4.exists() && !var4.mkdir()) {
            throw new TemplateRegistry$TemplateLoadException(aGs + var2.getName());
         } else {
            String var5 = var2.getName().replace(aGt, "");
            YamlStorage var6 = new YamlStorage(new File(var4, var2.getName()));
            DataKey var7 = var3.Y("");
            DataKey var8 = var6.Y(var5 + aGu);
            var8.setBoolean(aGj, var7.getBoolean(aGj));
            var8.g(aGi, var7.z1(aGi).on());
            var6.save();
            var2.renameTo(new File(var1, var2.getName() + aGv));
         }
      }
   }
}
