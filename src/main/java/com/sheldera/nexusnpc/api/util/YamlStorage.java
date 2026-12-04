package com.sheldera.nexusnpc.api.util;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.ForkJoinPool;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.DumperOptions.FlowStyle;

public class YamlStorage implements Storage {
   private final Map<String, Object> aNP = new LinkedHashMap<>();
   private final File aNQ;
   private final String aNR;
   private final boolean aNS;

   public YamlStorage(File var1) {
      this(var1, null);
   }

   public YamlStorage(File var1, String var2) {
      this(var1, var2, true);
   }

   public YamlStorage(File var1, String var2, boolean var3) {
      this.aNQ = var1;
      this.aNR = var2;
      this.aNS = var3;
      if (!var1.exists()) {
         try {
            var1.getParentFile().mkdirs();
            var1.createNewFile();
         } catch (IOException var5) {
            Messaging.f(aNT + var1.getName());
         }

         this.save();
      }
   }

   private Object al(Object var1) {
      if (var1 instanceof Map) {
         LinkedHashMap var5 = new LinkedHashMap();

         for (Entry var7 : ((Map)var1).entrySet()) {
            var5.put((String)var7.getKey(), this.al(var7.getValue()));
         }

         return var5;
      } else if (!(var1 instanceof List)) {
         return var1;
      } else {
         ArrayList var2 = new ArrayList();

         for (Object var4 : (List)var1) {
            var2.add(this.al(var4));
         }

         return var2;
      }
   }

   private void af(boolean var1) {
      Map var2 = (Map)this.al(this.aNP);
      if (this.aNS) {
         this.e(var2);
      }

      DumperOptions var3 = new DumperOptions();
      var3.setDefaultFlowStyle(FlowStyle.BLOCK);
      var3.setPrettyFlow(true);
      Yaml var4 = new Yaml(var3);
      Runnable var5 = () -> {
         try (FileWriter var3x = new FileWriter(this.aNQ)) {
            if (this.aNR != null && !this.aNR.isEmpty()) {
               var3x.write(aNW + this.aNR + aNX);
            }

            var4.dump(var2, var3x);
         } catch (IOException var8) {
            var8.printStackTrace();
         }
      };
      if (var1) {
         ForkJoinPool.commonPool().submit(var5);
      } else {
         var5.run();
      }
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof YamlStorage && Objects.equals(this.aNQ, ((YamlStorage)var1).aNQ);
   }

   @Override
   public DataKey Y(String var1) {
      return new MemoryDataKey(this.aNP).C(var1);
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.aNQ);
   }

   private boolean c(Map<String, ?> var1) {
      if (var1.isEmpty()) {
         return false;
      } else {
         int var2 = 0;

         while (var1.containsKey(String.valueOf(var2))) {
            var2++;
         }

         return var2 == var1.size();
      }
   }

   @Override
   public boolean oJ() {
      try {
         boolean var4;
         try (FileReader var1 = new FileReader(this.aNQ)) {
            LoaderOptions var2 = new LoaderOptions();
            var2.setCodePointLimit(67108864);
            Object var3 = new Yaml(var2).load(var1);
            this.aNP.clear();
            if (var3 instanceof Map) {
               this.aNP.putAll((Map<? extends String, ? extends Object>)this.al(var3));
            }

            if (this.aNS) {
               this.d(this.aNP);
            }

            var4 = true;
         }

         return var4;
      } catch (Exception var7) {
         var7.printStackTrace();
         return false;
      }
   }

   @Override
   public void save() {
      this.af(false);
   }

   @Override
   public void oK() {
      this.af(true);
   }

   @Override
   public String toString() {
      return aNU + this.aNQ + aNV;
   }

   private void d(Map<String, Object> var1) {
      for (Entry var3 : var1.entrySet()) {
         Object var4 = var3.getValue();
         if (var4 instanceof Collection) {
            LinkedHashMap var10 = new LinkedHashMap();
            int var6 = 0;

            for (Object var8 : (Collection)var4) {
               Object var9 = this.al(var8);
               var10.put(String.valueOf(var6++), var9);
               if (var9 instanceof Map) {
                  this.d((Map<String, Object>)var9);
               }
            }

            var3.setValue(var10);
         } else if (var4 instanceof Map) {
            LinkedHashMap var5 = new LinkedHashMap((Map)var4);
            var3.setValue(var5);
            this.d(var5);
         }
      }
   }

   private void e(Map<String, Object> var1) {
      for (Entry var3 : new ArrayList(var1.entrySet())) {
         if (var3.getValue() instanceof Map) {
            Map var4 = (Map)var3.getValue();
            this.e(var4);
            if (this.c(var4)) {
               ArrayList var5 = new ArrayList(var4.size());

               for (int var6 = 0; var6 < var4.size(); var6++) {
                  var5.add(var4.get(String.valueOf(var6)));
               }

               var3.setValue(var5);
            }
         }
      }
   }
}
