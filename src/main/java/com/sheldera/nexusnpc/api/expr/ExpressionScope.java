package com.sheldera.nexusnpc.api.expr;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Supplier;
import org.bukkit.entity.Player;

public class ExpressionScope {
   private final Map<String, Object> aAO = new HashMap<>();
   private final Map<String, Object> aAP = new HashMap<>();
   private final Map<String, Supplier<?>> aAQ = new HashMap<>();
   private Memory memory;
   private NPC npc;
   private final ExpressionScope aAR;
   private Player OM;

   public ExpressionScope() {
      this.aAR = null;
   }

   public ExpressionScope(ExpressionScope var1) {
      this.aAR = var1;
   }

   public void a(String var1, Supplier<?> var2) {
      this.aAQ.put(var1, var2);
   }

   public ExpressionScope lQ() {
      return new ExpressionScope(this);
   }

   public Object l1(String var1) {
      Object var2 = this.aAP.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         var2 = this.aAO.get(var1);
         if (var2 != null) {
            return var2;
         } else {
            Supplier var3 = this.aAQ.get(var1);
            if (var3 != null) {
               var2 = var3.get();
               this.aAO.put(var1, var2);
               return var2;
            } else {
               return this.aAR != null ? this.aAR.l1(var1) : null;
            }
         }
      }
   }

   public Memory getMemory() {
      if (this.memory != null) {
         return this.memory;
      } else {
         return this.aAR != null ? this.aAR.getMemory() : null;
      }
   }

   public NPC getNPC() {
      if (this.npc != null) {
         return this.npc;
      } else {
         return this.aAR != null ? this.aAR.getNPC() : null;
      }
   }

   public Player le() {
      if (this.OM != null) {
         return this.OM;
      } else {
         return this.aAR != null ? this.aAR.le() : null;
      }
   }

   public Supplier<?> m0(String var1) {
      Supplier var2 = this.aAQ.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         return this.aAR != null ? this.aAR.m0(var1) : null;
      }
   }

   public Iterable<String> lR() {
      HashSet var1 = Sets.newHashSet(this.aAP.keySet());
      var1.addAll(this.aAQ.keySet());
      return var1;
   }

   public boolean has(String var1) {
      return !this.aAP.containsKey(var1) && !this.aAQ.containsKey(var1) ? this.aAR != null && this.aAR.has(var1) : true;
   }

   public boolean m1(String var1) {
      return !this.aAQ.containsKey(var1) ? true : this.aAR != null && this.aAR.m1(var1);
   }

   public void n0(String var1) {
      this.aAP.remove(var1);
      this.aAQ.remove(var1);
      this.aAO.remove(var1);
   }

   public void lS() {
      this.aAO.clear();
   }

   public void a(String var1, Object var2) {
      this.aAP.put(var1, var2);
   }

   public void a(Memory var1) {
      this.memory = var1;
   }

   public void ag(NPC var1) {
      this.npc = var1;
   }

   public void o(Player var1) {
      this.OM = var1;
   }

   public static ExpressionScope p(Player var0) {
      ExpressionScope var1 = new ExpressionScope();
      var1.o(var0);
      return var1;
   }
}
