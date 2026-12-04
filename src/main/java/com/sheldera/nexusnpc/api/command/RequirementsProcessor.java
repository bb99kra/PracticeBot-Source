package com.sheldera.nexusnpc.api.command;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.exception.RequirementMissingException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;

public class RequirementsProcessor implements CommandAnnotationProcessor {
   @Override
   public Class<? extends Annotation> kx() {
      return Requirements.class;
   }

   @Override
   public void a(CommandSender var1, CommandContext var2, Annotation var3, Object[] var4) {
      Requirements var5 = (Requirements)var3;
      NPC var6 = var4.length >= 3 && var4[2] instanceof NPC ? (NPC)var4[2] : null;
      boolean var7 = (var2.bz(aym) || var2.bz(ayn)) && var1.hasPermission(ayo);
      String var8 = Messaging.c(ayp);
      if (var7) {
         if (var2.bz(aym)) {
            var6 = NexusCoreAPI.il().o(UUID.fromString(var2.bv(aym)));
         } else {
            var6 = NexusCoreAPI.il().N(var2.bx(ayn));
         }

         if (var4.length >= 3) {
            var4[2] = var6;
         }

         if (var6 == null) {
            var8 = var8 + ' ' + Messaging.c(ayq, var2.k(ayn, var2.bv(aym)));
         }
      }

      if (var5.kQ() && var6 == null) {
         throw new RequirementMissingException(var8);
      } else if (var5.kP() && var6 != null && !var1.hasPermission(ayr) && !var6.l(Owner.class).isOwnedBy(var1)) {
         throw new RequirementMissingException(Messaging.c(ays));
      } else if (var6 != null) {
         for (Class var12 : var5.kR()) {
            if (!var6.o(var12)) {
               throw new RequirementMissingException(Messaging.c(ayt, var12.getSimpleName()));
            }
         }

         EnumSet var13 = Sets.newEnumSet(Arrays.asList(var5.kS()), EntityType.class);
         if (var13.contains(EntityType.UNKNOWN)) {
            var13 = EnumSet.allOf(EntityType.class);
         }

         var13.removeAll(Sets.newHashSet(var5.kN()));
         EnumSet var14 = Sets.newEnumSet(Arrays.asList(var5.kM()), EntityType.class);
         if (var14.contains(EntityType.UNKNOWN)) {
            var14 = EnumSet.allOf(EntityType.class);
         }

         var14.removeAll(Sets.newHashSet(var5.kN()));
         if (!var14.contains(var6.nq())) {
            throw new RequirementMissingException(Messaging.c(ayu, var6.nq().name().toLowerCase(Locale.ROOT).replace('_', ' ')));
         } else {
            EntityType var15 = var6.l(MobType.class).getType();
            if (!var13.contains(var15)) {
               throw new RequirementMissingException(Messaging.c(ayu, var15.name().toLowerCase(Locale.ROOT).replace('_', ' ')));
            } else if (var5.kO() && !var15.isAlive()) {
               throw new RequirementMissingException(Messaging.c(ayv, var4));
            }
         }
      }
   }
}
