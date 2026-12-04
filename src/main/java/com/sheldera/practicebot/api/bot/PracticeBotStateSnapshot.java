package com.sheldera.practicebot.api.bot;

import com.sheldera.practicebot.api.PracticeBotType;
import java.util.Optional;
import java.util.UUID;

public record PracticeBotStateSnapshot(
   UUID npcUuid,
   UUID entityUuid,
   String name,
   PracticeBotType botType,
   boolean spawned,
   boolean alive,
   boolean inCombat,
   boolean pvpEnabled,
   boolean cpvpEnabled,
   boolean anchoringMode,
   boolean blockBreaking,
   boolean frozen,
   boolean templateControlled,
   boolean autoTargetingEnabled,
   boolean autoTargetBotsOnly,
   UUID ownerUuid,
   String templateKey,
   PracticeBotLocationSnapshot location,
   PracticeBotTargetSnapshot target
) {
   public PracticeBotStateSnapshot(
      UUID var1,
      UUID var2,
      String var3,
      PracticeBotType var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      UUID var14,
      String var15,
      PracticeBotLocationSnapshot var16,
      PracticeBotTargetSnapshot var17
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, false, false, var10, var11, var12, var13, var14, var15, var16, var17);
   }

   public Optional<UUID> entityUuidOptional() {
      return Optional.ofNullable(this.entityUuid);
   }

   public Optional<UUID> ownerUuidOptional() {
      return Optional.ofNullable(this.ownerUuid);
   }

   public Optional<String> templateKeyOptional() {
      return Optional.ofNullable(this.templateKey);
   }

   public Optional<PracticeBotLocationSnapshot> locationOptional() {
      return Optional.ofNullable(this.location);
   }

   public Optional<PracticeBotTargetSnapshot> targetOptional() {
      return Optional.ofNullable(this.target);
   }
}
