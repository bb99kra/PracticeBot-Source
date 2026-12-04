package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.HashMap;
import java.util.Map;

public class BehaviorRegistry$BehaviorContext {
   private String[] arS;
   private final ExpressionRegistry arT;
   private final Memory memory;
   private final NPC arU;
   private final ExpressionScope arV;

   public BehaviorRegistry$BehaviorContext(NPC var1, ExpressionScope var2, ExpressionRegistry var3, Memory var4) {
      this.arU = var1;
      this.arV = var2;
      this.arT = var3;
      this.memory = var4;
   }

   public String a(int var1, String var2, DataKey var3, String var4) {
      if (this.arS != null && var1 < this.arS.length) {
         return this.arS[var1];
      } else {
         return var3 != null ? var3.getString(var2, var4) : var4;
      }
   }

   public String[] jE() {
      return this.arS;
   }

   public ExpressionRegistry ig() {
      return this.arT;
   }

   public String a(Map<String, String> var1, String... var2) {
      for (String var6 : var2) {
         String var7 = (String)var1.get(var6);
         if (var7 != null) {
            return var7;
         }
      }

      return null;
   }

   public Memory getMemory() {
      return this.memory;
   }

   public NPC getNPC() {
      return this.arU;
   }

   public ExpressionScope jF() {
      return this.arV;
   }

   public Map<String, String> a(int var1, DataKey var2) {
      HashMap var3 = new HashMap();
      if (this.arS != null && this.arS.length >= var1) {
         for (int var7 = 0; var7 < var1 && var7 < this.arS.length; var7++) {
            var3.put(String.valueOf(var7), this.arS[var7]);
         }

         for (int var8 = var1; var8 < this.arS.length; var8++) {
            String var9 = this.arS[var8];
            if (var9.contains(arW)) {
               String[] var6 = var9.split(arW, 2);
               var3.put(var6[0].toLowerCase(), var6[1]);
            }
         }
      } else if (var2 != null) {
         for (DataKey var5 : var2.om()) {
            var3.put(var5.name(), var2.getString(var5.name()));
         }
      }

      return var3;
   }

   public void b(String[] var1) {
      this.arS = var1;
   }
}
