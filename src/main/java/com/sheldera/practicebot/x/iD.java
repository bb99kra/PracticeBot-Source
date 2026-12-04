package com.sheldera.practicebot.x;

public enum iD {
   CROAKING(8),
   CROUCHING(5),
   DIGGING(14),
   DYING(7),
   EMERGING(13),
   FALL_FLYING(1),
   INHALING(17),
   LONG_JUMPING(6),
   ROARING(11),
   SHOOTING(16),
   SITTING(10),
   SLEEPING(2),
   SLIDING(15),
   SNIFFING(12),
   SPIN_ATTACK(4),
   STANDING(0),
   SWIMMING(3),
   USING_TONGUE(9);

   private final int id;

   private iD(int var3) {
      this.id = var3;
   }

   @Deprecated
   public int id() {
      return this.id;
   }
}
