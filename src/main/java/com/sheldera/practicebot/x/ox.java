package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;

public final class ox {
   private final PracticeBotPlugin cwY;
   private final nO cwZ;
   private final Map<Integer, oy> cxa = new ConcurrentHashMap<>();
   private final Set<Integer> cxb = ConcurrentHashMap.newKeySet();
   private final Set<Integer> cxc = ConcurrentHashMap.newKeySet();

   public ox(PracticeBotPlugin var1) {
      this.cwY = var1;
      this.cwZ = var1.Bs();
   }

   public void cs(int var1) {
      if (var1 >= 0) {
         this.cxa.remove(var1);
         this.cxb.add(var1);
      }
   }

   public void k(Player var1, int var2) {
      if (var1 != null && var2 >= 0) {
         this.cxb.remove(var2);
         ud var3 = uk.Oa().getById(var2);
         if (var3 != null && var3.jw() instanceof Player var4) {
            UUID var6 = var1.getUniqueId();
            this.cxa.put(var2, new oy(Long.MAX_VALUE, var6, Integer.MIN_VALUE));
            this.cwY.BD().b(var4, () -> this.a(var6, var3), () -> this.ct(var2));
         } else {
            this.ct(var2);
         }
      }
   }

   private void a(UUID var1, ud var2) {
      int var3 = var2.mY();
      if (this.cxb.contains(var3)) {
         this.cxa.remove(var3);
      } else if (var2.nv() && var2.o(nM.class)) {
         nM var4 = var2.ah(nM.class);
         if (var4 == null || !this.k(var4)) {
            this.cxa.remove(var3);
         } else if (!this.cwZ.xX()) {
            this.cxc.add(var3);
            this.cxa.remove(var3);
         } else {
            boolean var5 = !this.cxc.contains(var3);
            int var6 = var5 ? this.cwZ.xY() : this.cwZ.xZ();
            if (var6 <= 0) {
               this.cxc.add(var3);
               this.cxa.remove(var3);
               this.b(var1, this::bd);
            } else {
               long var7 = System.currentTimeMillis();
               this.cxa.put(var3, new oy(var7 + var6 * 1000L, var1, Integer.MIN_VALUE));
            }
         }
      } else {
         this.ct(var3);
      }
   }

   public void c(ud var1, long var2) {
      int var4 = var1.mY();
      oy var5 = this.cxa.get(var4);
      if (var5 != null) {
         if (var1.nv() && var1.o(nM.class)) {
            nM var6 = var1.ah(nM.class);
            if (var6 != null && this.k(var6)) {
               long var7 = var5.Df() - var2;
               if (var7 <= 0L) {
                  if (this.cxa.remove(var4, var5)) {
                     this.cxc.add(var4);
                     this.b(var5.gE(), this::bd);
                  }
               } else {
                  int var9 = Math.max(1, (int)((var7 + 999L) / 1000L));
                  if (var9 != var5.Dg()) {
                     oy var10 = var5.cv(var9);
                     if (this.cxa.replace(var4, var5, var10)) {
                        this.b(var5.gE(), var2x -> this.l(var2x, var9));
                     }
                  }
               }
            } else {
               this.cxa.remove(var4, var5);
            }
         } else {
            this.cxa.remove(var4, var5);
            this.cxc.remove(var4);
         }
      }
   }

   public boolean f(int var1, long var2) {
      if (this.cxb.contains(var1)) {
         return true;
      } else {
         oy var4 = this.cxa.get(var1);
         return var4 != null && var4.Df() > var2;
      }
   }

   public void ct(int var1) {
      this.cxa.remove(var1);
      this.cxb.remove(var1);
      this.cxc.remove(var1);
   }

   public void clear() {
      this.cxa.clear();
      this.cxb.clear();
      this.cxc.clear();
   }

   public static int a(InventoryHolder var0) {
      if (var0 instanceof tl var7) {
         return var7.Fq();
      } else if (var0 instanceof tm var6) {
         return var6.Fq();
      } else if (var0 instanceof tn var5) {
         return var5.Fq();
      } else if (var0 instanceof qV var4) {
         return var4.Fq();
      } else if (var0 instanceof tK var3) {
         return var3.Fq();
      } else if (var0 instanceof pA var2) {
         return var2.Fq();
      } else {
         return var0 instanceof vv var1 ? var1.Fq() : -1;
      }
   }

   private boolean k(nM var1) {
      return var1.tO() || var1.wP() || var1.us() && var1.uv() || var1.ut() && var1.uQ() || var1.uu() && var1.vy();
   }

   private void l(Player var1, int var2) {
      this.h(var1, nY.e("combat-start-countdown.counting", "{seconds}", Integer.toString(var2)));
      this.b(var1, var2, false);
   }

   private void bd(Player var1) {
      this.h(var1, nY.cL("combat-start-countdown.started"));
      this.b(var1, 0, true);
   }

   private void b(UUID var1, Consumer<Player> var2) {
      Player var3 = this.cwY.getServer().getPlayer(var1);
      if (var3 != null) {
         this.cwY.BD().c(var3, () -> {
            if (var3.isOnline()) {
               var2.accept(var3);
            }
         });
      }
   }

   private void h(Player var1, String var2) {
      var1.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(var2));
   }

   private void b(Player var1, int var2, boolean var3) {
      if (this.cwZ.ya()) {
         NamespacedKey var4 = NamespacedKey.fromString(this.cwZ.yb());
         Sound var5 = var4 == null ? null : Registry.SOUNDS.get(var4);
         if (var5 == null) {
            var5 = Sound.BLOCK_NOTE_BLOCK_CHIME;
         }

         float var6 = (float)this.cwZ.yd();
         float var7 = var3 ? Math.min(2.0F, var6 + 0.22F) : Math.min(2.0F, var6 + Math.max(0, 5 - var2) * 0.035F);
         var1.playSound(var1.getLocation(), var5, (float)this.cwZ.yc(), var7);
      }
   }
}
