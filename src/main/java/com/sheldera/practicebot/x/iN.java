package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ClickRedirectTrait;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import java.util.Collection;
import java.util.Collections;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.joml.Vector3d;

public abstract class iN implements iI {
   protected NPC boT;
   private NPCRegistry aEw;
   private int boU;
   protected String text;
   private int viewRange = -1;

   protected abstract NPC a(NPC var1, String var2, Vector3d var3);

   protected void bv(NPC var1) {
   }

   @Override
   public void mV() {
      NPC var1 = this.boT;
      this.boT = null;
      d(var1, () -> this.bv(var1));
   }

   protected static void d(NPC var0, Runnable var1) {
      if (var0 != null) {
         Runnable var2 = () -> {
            var1.run();
            var0.mV();
         };
         Entity var3 = var0.jw();
         if (SpigotUtil.oF() && var3 != null && !NexusCoreAPI.in().i(var3)) {
            NexusCoreAPI.in().b(var3, var2);
         } else {
            var2.run();
         }
      }
   }

   @Override
   public Collection<Entity> qt() {
      return (Collection<Entity>)(this.boT != null && this.boT.jw() != null ? ImmutableList.of(this.boT.jw()) : Collections.emptyList());
   }

   @Override
   public String c(NPC var1, Player var2) {
      return this.text == null ? null : Placeholders.a(this.text, var2, var1);
   }

   @Override
   public NPC qu() {
      return this.boT != null ? this.boT : this.a(null, "", new Vector3d(0.0, 0.0, 0.0));
   }

   protected NPCRegistry qy() {
      return this.aEw == null ? (this.aEw = NexusCoreAPI.ip()) : this.aEw;
   }

   @Override
   public void b(NPC var1, Vector3d var2) {
      if (this.qt().isEmpty() && this.boU-- <= 0) {
         this.mV();
         this.c(var1, var2);
         this.boU = 5;
      }

      if (this.boT != null && this.boT.nv()) {
         this.a(var1, var2);
      }
   }

   protected abstract void a(NPC var1, Vector3d var2);

   public void d(NPCRegistry var1) {
      this.aEw = var1;
   }

   public void setViewRange(int var1) {
      this.viewRange = var1;
   }

   protected void c(NPC var1, Vector3d var2) {
      this.boT = this.a(var1, Placeholders.a(this.text, null, var1), var2);
      if (!this.boT.o(ClickRedirectTrait.class)) {
         this.boT.a(new ClickRedirectTrait(var1));
      }

      this.boT.mU().b(NPC$Metadata.HOLOGRAM_RENDERER, this);
      if (gw.PACKET_HOLOGRAMS.asBoolean()) {
         this.boT.k(PacketNPC.class);
      }

      if (this.viewRange != -1) {
         this.boT.mU().b(NPC$Metadata.TRACKING_RANGE, this.viewRange);
      } else if (var1.mU().b(NPC$Metadata.TRACKING_RANGE)) {
         this.boT.mU().b(NPC$Metadata.TRACKING_RANGE, var1.mU().a(NPC$Metadata.TRACKING_RANGE));
      }

      this.boT.i(var1.jw().getLocation().add(var2.x, var2.y + lc.p(var1.jw()), var2.z));
   }

   @Override
   public void k(NPC var1, String var2) {
      if (this.text == null || !this.text.equals(var2)) {
         this.text = var2;
         if (this.boT != null) {
            String var3 = Placeholders.a(this.text, null, var1);
            if (this.boT.nv()) {
               this.boT.jw().setCustomName(null);
            }

            this.boT.s0(var3);
            if (!Placeholders.T(this.text)) {
               this.boT.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, Messaging.K(this.text).length() > 0);
            }
         }
      }
   }
}
