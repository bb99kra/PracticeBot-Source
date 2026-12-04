package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import team.unnamed.mocha.MochaEngine;
import team.unnamed.mocha.runtime.value.Function;
import team.unnamed.mocha.runtime.value.MutableObjectBinding;
import team.unnamed.mocha.runtime.value.NumberValue;
import team.unnamed.mocha.runtime.value.ObjectValue;
import team.unnamed.mocha.runtime.value.StringValue;
import team.unnamed.mocha.runtime.value.Value;

public class hH implements ExpressionEngine {
   private final MochaEngine<?> bjX = MochaEngine.createStandard();

   @Override
   public CompiledExpression i1(String var1) {
      try {
         return new hK(this.bjX.prepareEval(var1), this.bjX);
      } catch (Exception var3) {
         throw new ExpressionEngine$ExpressionCompileException(bjY + var1, var3);
      }
   }

   @Override
   public String jx() {
      return bjZ;
   }

   static ObjectValue au(NPC var0) {
      MutableObjectBinding var1 = new MutableObjectBinding();
      var1.set(bka, (Function)(var1x, var2) -> {
         if (var0 != null && var0.nv() && var2.length() >= 1) {
            ItemStack var3 = a(var2.next().eval(), 1);
            if (var3 == null) {
               return NumberValue.zero();
            } else {
               Inventory var4 = var0.l(Inventory.class);

               for (ItemStack var8 : var4.getContents()) {
                  if (var8 != null && var8.getType() == var3.getType()) {
                     return NumberValue.of(1.0);
                  }
               }

               return NumberValue.zero();
            }
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkb, (Function)(var1x, var2) -> {
         if (var0 != null && var0.nv() && var2.length() >= 1) {
            ItemStack var3 = a(var2.next().eval(), 1);
            if (var3 == null) {
               return NumberValue.zero();
            } else {
               int var4 = 0;
               Inventory var5 = var0.l(Inventory.class);

               for (ItemStack var9 : var5.getContents()) {
                  if (var9 != null && var9.getType() == var3.getType()) {
                     var4 += var9.getAmount();
                  }
               }

               return NumberValue.of(var4);
            }
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkc, (Function)(var1x, var2) -> {
         if (var0 != null && var0.nv() && var2.length() >= 1) {
            int var3 = var2.length() > 1 ? (int)var2.next().eval().getAsNumber() : 1;
            ItemStack var4 = a(var2.next().eval(), var3);
            if (var4 == null) {
               return NumberValue.zero();
            } else {
               Inventory var5 = var0.l(Inventory.class);
               ItemStack[] var6 = var5.getContents();

               for (int var7 = 0; var7 < var6.length; var7++) {
                  if (var6[var7] == null || var6[var7].getType() == Material.AIR) {
                     var6[var7] = var4;
                     var5.setContents(var6);
                     return NumberValue.of(1.0);
                  }
               }

               return NumberValue.zero();
            }
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkd, (Function)(var1x, var2) -> {
         if (var0 != null && var0.nv() && var2.length() >= 1) {
            int var3 = var2.length() > 1 ? (int)var2.next().eval().getAsNumber() : 1;
            ItemStack var4 = a(var2.next().eval(), var3);
            if (var4 == null) {
               return NumberValue.zero();
            } else {
               int var5 = var3;
               Inventory var6 = var0.l(Inventory.class);
               ItemStack[] var7 = var6.getContents();

               for (int var8 = 0; var8 < var7.length && var5 > 0; var8++) {
                  if (var7[var8] != null && var7[var8].getType() == var4.getType()) {
                     int var9 = var7[var8].getAmount();
                     if (var9 <= var5) {
                        var7[var8] = null;
                        var5 -= var9;
                     } else {
                        var7[var8].setAmount(var9 - var5);
                        var5 = 0;
                     }
                  }
               }

               var6.setContents(var7);
               return var5 == 0 ? NumberValue.of(1.0) : NumberValue.zero();
            }
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bke, (Function)(var1x, var2) -> {
         if (var0 != null && var0.nv()) {
            Inventory var3 = var0.l(Inventory.class);
            var3.setContents(new ItemStack[var3.getContents().length]);
            return NumberValue.of(1.0);
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkf, (Function)(var1x, var2) -> {
         if (var0 != null && var0.nv() && var2.length() >= 1) {
            ItemStack var3 = a(var2.next().eval(), 1);
            if (var3 == null) {
               return NumberValue.zero();
            } else if (var0.jw() instanceof Player) {
               ((Player)var0.jw()).getInventory().setItemInMainHand(var3);
               return NumberValue.of(1.0);
            } else {
               EntityEquipment var4 = var0.jw() instanceof LivingEntity ? ((LivingEntity)var0.jw()).getEquipment() : null;
               if (var4 != null) {
                  var4.setItemInMainHand(var3);
                  return NumberValue.of(1.0);
               } else {
                  return NumberValue.zero();
               }
            }
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkg, (Function)(var1x, var2) -> {
         if (var0 != null && var0.nv() && var2.length() >= 1) {
            ItemStack var3 = a(var2.next().eval(), 1);
            if (var3 == null) {
               return NumberValue.zero();
            } else if (var0.jw() instanceof Player) {
               ((Player)var0.jw()).getInventory().setItemInOffHand(var3);
               return NumberValue.of(1.0);
            } else {
               EntityEquipment var4 = var0.jw() instanceof LivingEntity ? ((LivingEntity)var0.jw()).getEquipment() : null;
               if (var4 != null) {
                  var4.setItemInOffHand(var3);
                  return NumberValue.of(1.0);
               } else {
                  return NumberValue.zero();
               }
            }
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkh, (Function)(var1x, var2) -> {
         if (var0 != null && var0.nv() && var2.length() >= 1) {
            ItemStack var3 = a(var2.next().eval(), 1);
            if (var3 == null) {
               return NumberValue.zero();
            } else {
               EntityEquipment var4 = var0.jw() instanceof LivingEntity ? ((LivingEntity)var0.jw()).getEquipment() : null;
               if (var4 == null) {
                  return NumberValue.zero();
               } else {
                  ItemStack var5 = var4.getItemInMainHand();
                  return var5 != null && var5.getType() == var3.getType() ? NumberValue.of(1.0) : NumberValue.zero();
               }
            }
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bki, (Function)(var1x, var2) -> {
         if (var0 != null && var0.nv() && var2.length() >= 2) {
            String var3 = var2.next().eval().getAsString();
            ItemStack var4 = a(var2.next().eval(), 1);
            if (var4 == null) {
               return NumberValue.zero();
            } else {
               EntityEquipment var5 = var0.jw() instanceof LivingEntity ? ((LivingEntity)var0.jw()).getEquipment() : null;
               if (var5 == null) {
                  return NumberValue.zero();
               } else {
                  try {
                     EquipmentSlot var6 = EquipmentSlot.valueOf(var3.toUpperCase());
                     var5.setItem(var6, var4);
                     return NumberValue.of(1.0);
                  } catch (IllegalArgumentException var7) {
                     return NumberValue.zero();
                  }
               }
            }
         } else {
            return NumberValue.zero();
         }
      });
      return var1;
   }

   static ObjectValue pX() {
      MutableObjectBinding var0 = new MutableObjectBinding();
      var0.set(bkj, (Function)(var0x, var1) -> {
         if (var1.length() < 1) {
            return NumberValue.zero();
         } else {
            String var2 = var1.next().eval().getAsString();
            int var3 = var1.length() > 1 ? (int)var1.next().eval().getAsNumber() : 1;
            ItemStack var4 = SpigotUtil.b(null, var2);
            if (var3 > 1) {
               var4.setAmount(var3);
            }

            return new hI(var4);
         }
      });
      return var0;
   }

   static ObjectValue b(Memory var0) {
      MutableObjectBinding var1 = new MutableObjectBinding();
      var1.set(bkc, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 2) {
            String var3 = var2.next().eval().getAsString();
            double var4 = var2.next().eval().getAsNumber();
            var0.c(var3, Double.valueOf(var4));
            return NumberValue.of(1.0);
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkd, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 2) {
            String var3 = var2.next().eval().getAsString();
            double var4 = var2.next().eval().getAsNumber();
            return var0.e(var3, var4) ? NumberValue.of(1.0) : NumberValue.zero();
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkk, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 2) {
            String var3 = var2.next().eval().getAsString();
            int var4 = (int)var2.next().eval().getAsNumber();
            return var0.e(var3, var4) != null ? NumberValue.of(1.0) : NumberValue.zero();
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bke, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 1) {
            String var3 = var2.next().eval().getAsString();
            var0.p1(var3);
            return NumberValue.of(1.0);
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkl, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 1) {
            String var3 = var2.next().eval().getAsString();
            return NumberValue.of(var0.q0(var3));
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkm, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 2) {
            String var3 = var2.next().eval().getAsString();
            int var4 = (int)var2.next().eval().getAsNumber();
            Object var5 = var0.d(var3, var4);
            return var5 instanceof Number ? NumberValue.of(((Number)var5).doubleValue()) : NumberValue.zero();
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkn, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 2) {
            String var3 = var2.next().eval().getAsString();
            double var4 = var2.next().eval().getAsNumber();
            return var0.d(var3, var4) ? NumberValue.of(1.0) : NumberValue.zero();
         } else {
            return NumberValue.zero();
         }
      });
      return var1;
   }

   static ObjectValue c(Memory var0) {
      MutableObjectBinding var1 = new MutableObjectBinding();
      var1.set(bko, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 2) {
            String var3 = var2.next().eval().getAsString();
            double var4 = var2.next().eval().getAsNumber();
            var0.a(var3, var4);
            return NumberValue.of(var4);
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkm, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 1) {
            String var3 = var2.next().eval().getAsString();
            double var4 = var2.length() > 1 ? var2.next().eval().getAsNumber() : 0.0;
            return NumberValue.of(var0.c(var3, var4));
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bka, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 1) {
            String var3 = var2.next().eval().getAsString();
            return var0.has(var3) ? NumberValue.of(1.0) : NumberValue.zero();
         } else {
            return NumberValue.zero();
         }
      });
      var1.set(bkd, (Function)(var1x, var2) -> {
         if (var0 != null && var2.length() >= 1) {
            String var3 = var2.next().eval().getAsString();
            var0.n0(var3);
            return NumberValue.of(1.0);
         } else {
            return NumberValue.zero();
         }
      });
      return var1;
   }

   private static ItemStack a(Value var0, int var1) {
      if (var0 instanceof hI) {
         ItemStack var4 = ((hI)var0).getItemStack();
         if (var1 != var4.getAmount()) {
            var4 = var4.clone();
            var4.setAmount(var1);
         }

         return var4;
      } else {
         String var2 = var0.getAsString();
         if (var2 != null && !var2.isEmpty()) {
            Material var3 = Material.matchMaterial(var2);
            if (var3 != null) {
               return new ItemStack(var3, var1);
            }
         }

         return null;
      }
   }

   static Value am(Object var0) {
      if (var0 == null) {
         return NumberValue.zero();
      } else if (var0 instanceof Value) {
         return (Value)var0;
      } else if (var0 instanceof Number) {
         return NumberValue.of(((Number)var0).doubleValue());
      } else if (var0 instanceof Boolean) {
         return NumberValue.of((Boolean)var0 ? 1.0 : 0.0);
      } else if (var0 instanceof String) {
         return StringValue.of(var0.toString());
      } else {
         return (Value)(var0 instanceof ItemStack ? new hI((ItemStack)var0) : NumberValue.zero());
      }
   }
}
