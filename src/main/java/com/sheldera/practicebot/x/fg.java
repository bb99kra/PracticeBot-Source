package com.sheldera.practicebot.x;

enum fg {
   ACTIVATION_RANGE,
   ACTION_CONSOLE_COMMAND,
   ACTION_MESSAGE,
   ACTION_PLAYER_COMMAND,
   ACTION_TELEPORT,
   BLUEPRINT_SAVE,
   COOLDOWN,
   CREATE_ID,
   DIALOGUE_ADD,
   DIALOGUE_COOLDOWN,
   DISPLAY_NAME,
   FOLLOW_DISTANCE,
   FORCEFIELD_HEIGHT,
   FORCEFIELD_STRENGTH,
   FORCEFIELD_VERTICAL_STRENGTH,
   FORCEFIELD_WIDTH,
   GRAPH_NODE_VALUE,
   HITBOX_HEIGHT,
   HITBOX_OFFSET,
   HITBOX_SCALE,
   HITBOX_WIDTH,
   HOLOGRAM_ADD,
   HOLOGRAM_DISTANCE,
   HOLOGRAM_HEIGHT,
   HOME_DELAY,
   HOME_DISTANCE,
   LOOK_DISTANCE,
   OWNER,
   ROTATION,
   SCALE,
   SKIN,
   SOUND_AMBIENT,
   SOUND_DEATH,
   SOUND_HURT,
   VISIBILITY_ADD,
   VISIBILITY_DISTANCE,
   VISIBILITY_REMOVE,
   VISUAL_BODY,
   VISUAL_BOOTS,
   VISUAL_CHESTPLATE,
   VISUAL_HAND,
   VISUAL_HELMET,
   VISUAL_LEGGINGS,
   VISUAL_MODEL,
   VISUAL_OFF_HAND,
   VISUAL_SADDLE,
   WANDER_DELAY,
   WANDER_RANGE;

   String command(String var1, String var2) {
      switch (this) {
         case ACTIVATION_RANGE:
            return $e$0 + var1 + $e$1 + var2;
         case ACTION_CONSOLE_COMMAND:
            return $e$2 + var1 + $e$3 + var2;
         case ACTION_MESSAGE:
            return $e$2 + var1 + $e$4 + var2;
         case ACTION_PLAYER_COMMAND:
            return $e$2 + var1 + $e$5 + var2;
         case ACTION_TELEPORT:
            return $e$2 + var1 + $e$6 + var2;
         case BLUEPRINT_SAVE:
            return $e$7 + var1 + $e$8 + var2;
         case COOLDOWN:
            return $e$9 + var1 + $e$a + var2;
         case CREATE_ID:
         case GRAPH_NODE_VALUE:
         case VISUAL_BODY:
         case VISUAL_BOOTS:
         case VISUAL_CHESTPLATE:
         case VISUAL_HAND:
         case VISUAL_HELMET:
         case VISUAL_LEGGINGS:
         case VISUAL_MODEL:
         case VISUAL_OFF_HAND:
         case VISUAL_SADDLE:
         default:
            return null;
         case DIALOGUE_ADD:
            return $e$b + var1 + $e$c + var2;
         case DIALOGUE_COOLDOWN:
            return $e$b + var1 + $e$d + var2;
         case DISPLAY_NAME:
            return $e$e + var1 + $e$a + var2;
         case FOLLOW_DISTANCE:
            return $e$f + var1 + $e$10 + var2;
         case FORCEFIELD_HEIGHT:
            return $e$11 + var1 + $e$12 + var2;
         case FORCEFIELD_STRENGTH:
            return $e$11 + var1 + $e$13 + var2;
         case FORCEFIELD_VERTICAL_STRENGTH:
            return $e$11 + var1 + $e$14 + var2;
         case FORCEFIELD_WIDTH:
            return $e$11 + var1 + $e$15 + var2;
         case HITBOX_HEIGHT:
            return $e$16 + var1 + $e$12 + var2;
         case HITBOX_OFFSET:
            return $e$16 + var1 + $e$17 + var2;
         case HITBOX_SCALE:
            return $e$16 + var1 + $e$18 + var2;
         case HITBOX_WIDTH:
            return $e$16 + var1 + $e$15 + var2;
         case HOLOGRAM_ADD:
            return $e$19 + var1 + $e$c + var2;
         case HOLOGRAM_DISTANCE:
            return $e$19 + var1 + $e$1a + var2;
         case HOLOGRAM_HEIGHT:
            return $e$19 + var1 + $e$1b + var2;
         case HOME_DELAY:
            return $e$1c + var1 + $e$1d + var2;
         case HOME_DISTANCE:
            return $e$1c + var1 + $e$10 + var2;
         case LOOK_DISTANCE:
            return $e$1e + var1 + $e$a + var2;
         case OWNER:
            return $e$1f + var1 + $e$20 + var2;
         case ROTATION:
            return $e$21 + var1 + $e$a + var2;
         case SCALE:
            return $e$22 + var1 + $e$a + var2;
         case SKIN:
            return $e$23 + var1 + $e$a + var2;
         case SOUND_AMBIENT:
            return $e$24 + var1 + $e$25 + var2;
         case SOUND_DEATH:
            return $e$24 + var1 + $e$26 + var2;
         case SOUND_HURT:
            return $e$24 + var1 + $e$27 + var2;
         case VISIBILITY_ADD:
            return $e$28 + var1 + $e$29 + var2;
         case VISIBILITY_DISTANCE:
            return $e$2a + var1 + $e$a + var2;
         case VISIBILITY_REMOVE:
            return $e$28 + var1 + $e$2b + var2;
         case WANDER_DELAY:
            return $e$2c + var1 + $e$1d + var2;
         case WANDER_RANGE:
            return $e$2c + var1 + $e$2d + var2;
      }
   }
}
