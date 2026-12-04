package com.sheldera.practicebot.x;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;
import org.bukkit.scoreboard.Team.Option;
import org.bukkit.scoreboard.Team.OptionStatus;

public class jx implements jq {
   private final Team bsp;

   public jx(Team var1) {
      this.bsp = var1;
   }

   @Override
   public void aY(String var1) {
      this.bsp.addEntry(var1);
   }

   @Override
   public boolean aZ(String var1) {
      return this.bsp.hasEntry(var1);
   }

   @Override
   public void bA(String var1) {
      this.bsp.removeEntry(var1);
   }

   @Override
   public ChatColor getColor() {
      return this.bsp.getColor();
   }

   @Override
   public js rj() {
      return js.fromBukkit(this.bsp.getOption(Option.NAME_TAG_VISIBILITY));
   }

   @Override
   public jr rh() {
      return jr.fromBukkit(this.bsp.getOption(Option.COLLISION_RULE));
   }

   @Override
   public void setColor(ChatColor var1) {
      this.bsp.setColor(var1);
   }

   @Override
   public void a(js var1) {
      OptionStatus var2 = var1.getBukkitValue();
      this.bsp.setOption(Option.NAME_TAG_VISIBILITY, var2);
   }

   @Override
   public void a(jr var1) {
      OptionStatus var2 = var1.getBukkitValue();
      this.bsp.setOption(Option.COLLISION_RULE, var2);
   }

   public Team rm() {
      return this.bsp;
   }

   @Override
   public String jx() {
      return this.bsp.getName();
   }

   @Override
   public void a(Player var1, jt var2) {
      lc.sendTeamPacket(var1, this.bsp, var2.getValue());
   }

   @Override
   public int getSize() {
      return this.bsp.getSize();
   }
}
