package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.LivingEntity;

@TraitName("attributetrait")
public class AttributeTrait extends Trait {
   @Persist(
      nF = Attribute.class
   )
   private final Map<Attribute, Double> attributes = new HashMap<>();

   public AttributeTrait() {
      super($e$0);
   }

   public Double getAttributeValue(Attribute var1) {
      return this.attributes.get(var1);
   }

   public boolean hasAttribute(Attribute var1) {
      return this.attributes.containsKey(var1);
   }

   @Override
   public void load(DataKey var1) {
      if (this.attributes.containsKey(null)) {
         DataKey var2 = var1.z1($e$1);

         for (DataKey var4 : var2.om()) {
            if (SpigotUtil.a(Attribute.class, var4.name()) == null) {
               var2.B(var4.name());
            }
         }

         this.attributes.remove(null);
      }
   }

   @Override
   public void onSpawn() {
      if (this.npc.jw() instanceof LivingEntity) {
         LivingEntity var1 = (LivingEntity)this.npc.jw();

         for (Entry var3 : this.attributes.entrySet()) {
            Attribute var4 = (Attribute)var3.getKey();
            AttributeInstance var5 = var1.getAttribute(var4);
            if (var5 != null) {
               var5.setBaseValue((Double)var3.getValue());
            }
         }
      }
   }

   public void resetToDefaultValue(Attribute var1) {
      this.attributes.remove(var1);
      if (this.npc.jw() instanceof LivingEntity) {
         LivingEntity var2 = (LivingEntity)this.npc.jw();
         AttributeInstance var3 = var2.getAttribute(var1);
         var3.setBaseValue(var3.getDefaultValue());
      }
   }

   public void setAttributeValue(Attribute var1, double var2) {
      this.attributes.put(var1, var2);
      this.onSpawn();
   }
}
