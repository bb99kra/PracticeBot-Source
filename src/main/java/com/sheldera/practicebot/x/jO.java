package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.persistence.PersisterRegistry;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public abstract class jO implements Cloneable {
   private static final List<jP> btB = new ArrayList<>();
   private static final PersisterRegistry<jO> btC = PersistenceLoader.r(jO.class);

   public jO rv() {
      try {
         return (jO)super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new Error(var2);
      }
   }

   public abstract String qF();

   public abstract int a(Entity var1, kZ var2);

   public abstract jQ a(jj var1, Entity var2, kZ var3, int var4);

   public jQ i(Player var1, int var2) {
      return this.a(new jj(), var1, new kZ(var1.getInventory()), var2);
   }

   public abstract jQ b(jj var1, Entity var2, kZ var3, int var4);

   public jQ j(Player var1, int var2) {
      return this.b(new jj(), var1, new kZ(var1.getInventory()), var2);
   }

   public static Iterable<jP> rw() {
      return btB;
   }

   public static void a(Class<? extends jO> var0, String var1, jP var2) {
      btC.a(var1, var0);
      btB.add(var2);
   }
}
