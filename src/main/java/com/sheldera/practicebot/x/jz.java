package com.sheldera.practicebot.x;

import java.util.Locale;
import javax.annotation.Nullable;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class jz implements jq {
   private final ScoreboardTeam bsr;
   private final TeamDisplay bss;

   public jz(ScoreboardTeam var1) {
      this.bsr = var1;
      this.bss = var1.defaultDisplay();
   }

   @Override
   public void aY(String var1) {
      this.bss.addEntry(var1);
   }

   @Override
   public boolean aZ(String var1) {
      return this.bss.entries().contains(var1);
   }

   @Override
   public void bA(String var1) {
      this.bss.removeEntry(var1);
   }

   @Override
   public ChatColor getColor() {
      return this.a(this.bss.playerColor());
   }

   @Override
   public js rj() {
      return js.fromPacket(this.bss.nameTagVisibility());
   }

   @Override
   public jr rh() {
      return jr.fromPacket(this.bss.collisionRule());
   }

   @Override
   public void setColor(ChatColor var1) {
      this.bss.playerColor(this.a(var1));
   }

   @Override
   public void a(js var1) {
      NameTagVisibility var2 = var1.getFoliaValue();
      this.bss.nameTagVisibility(var2);
   }

   @Override
   public void a(jr var1) {
      CollisionRule var2 = var1.getFoliaValue();
      this.bss.collisionRule(var2);
   }

   @Override
   public Object ri() {
      return this.bsr;
   }

   @Override
   public String jx() {
      return this.bsr.name();
   }

   @Override
   public int getSize() {
      return this.bss.entries().size();
   }

   @Override
   public void refresh() {
      this.bss.refresh();

      for (Player var2 : this.bsr.teamManager().players()) {
         if (this.bsr.display(var2) == this.bss) {
            this.b(var2, jt.UPDATE);
         }
      }
   }

   @Override
   public void a(Player var1, jt var2) {
      if (!this.bsr.teamManager().players().contains(var1)) {
         this.bsr.teamManager().addPlayer(var1);
      }

      if (var2 == jt.REMOVE) {
         TeamDisplay var3 = this.bsr.createDisplay();
         this.bsr.display(var1, var3);
         this.b(var1, var2);
      } else {
         if (this.bsr.display(var1) != this.bss) {
            this.bsr.display(var1, this.bss);
         }

         this.b(var1, var2);
      }
   }

   private void b(Player var1, jt var2) {
      lc.sendTeamPacket(var1, this.jx(), this.bss.entries(), this.getColor(), this.rj() != js.NEVER_SHOW, this.rh() != jr.NEVER, var2.getValue());
   }

   private ChatColor a(@Nullable NamedTextColor var1) {
      return var1 == null ? null : ChatColor.valueOf(var1.toString().toUpperCase(Locale.ROOT));
   }

   private NamedTextColor a(@Nullable ChatColor var1) {
      return var1 == null ? null : NamedTextColor.NAMES.value(var1.name().toLowerCase(Locale.ROOT));
   }
}
