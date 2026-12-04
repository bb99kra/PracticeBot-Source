package com.sheldera.practicebot.api;

import com.sheldera.practicebot.api.bot.PracticeBotHandle;
import com.sheldera.practicebot.api.cart.CartSettingsSnapshot;
import com.sheldera.practicebot.api.cart.CartSettingsUpdateRequest;
import com.sheldera.practicebot.api.cpvp.CpvpSettingsUpdateRequest;
import com.sheldera.practicebot.api.mace.MaceSettingsSnapshot;
import com.sheldera.practicebot.api.mace.MaceSettingsUpdateRequest;
import com.sheldera.practicebot.api.spawn.BotSpawnRequest;
import com.sheldera.practicebot.api.template.BotTemplateView;
import com.sheldera.practicebot.api.uhc.UhcSettingsSnapshot;
import com.sheldera.practicebot.api.uhc.UhcSettingsUpdateRequest;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PracticeBotApi {
   String getApiVersion();

   Optional<PracticeBotHandle> getBotByNpcUuid(UUID var1);

   Optional<PracticeBotHandle> getBotByEntityUuid(UUID var1);

   List<PracticeBotHandle> getActiveBots();

   Optional<BotTemplateView> getTemplate(String var1);

   List<BotTemplateView> getTemplates();

   Optional<MaceSettingsSnapshot> getTemplateMaceSettings(String var1);

   default Optional<CartSettingsSnapshot> getTemplateCartSettings(String var1) {
      return Optional.empty();
   }

   default Optional<UhcSettingsSnapshot> getTemplateUhcSettings(String var1) {
      return Optional.empty();
   }

   PracticeBotHandle spawnBot(BotSpawnRequest var1);

   boolean despawnBot(UUID var1);

   PracticeBotHandle applyTemplate(UUID var1, String var2, UUID var3);

   PracticeBotHandle updateCpvpSettings(UUID var1, CpvpSettingsUpdateRequest var2);

   MaceSettingsSnapshot getMaceSettings(UUID var1);

   PracticeBotHandle updateMaceSettings(UUID var1, MaceSettingsUpdateRequest var2);

   default CartSettingsSnapshot getCartSettings(UUID var1) {
      throw new UnsupportedOperationException("Cart settings are not supported by this API implementation.");
   }

   default PracticeBotHandle updateCartSettings(UUID var1, CartSettingsUpdateRequest var2) {
      throw new UnsupportedOperationException("Cart settings are not supported by this API implementation.");
   }

   default UhcSettingsSnapshot getUhcSettings(UUID var1) {
      throw new UnsupportedOperationException("UHC settings are not supported by this API implementation.");
   }

   default PracticeBotHandle updateUhcSettings(UUID var1, UhcSettingsUpdateRequest var2) {
      throw new UnsupportedOperationException("UHC settings are not supported by this API implementation.");
   }
}
