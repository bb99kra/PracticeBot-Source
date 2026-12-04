/*
 * Decompiled with CFR 0.152.
 */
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
    public String getApiVersion();

    public Optional<PracticeBotHandle> getBotByNpcUuid(UUID var1);

    public Optional<PracticeBotHandle> getBotByEntityUuid(UUID var1);

    public List<PracticeBotHandle> getActiveBots();

    public Optional<BotTemplateView> getTemplate(String var1);

    public List<BotTemplateView> getTemplates();

    public Optional<MaceSettingsSnapshot> getTemplateMaceSettings(String var1);

    default public Optional<CartSettingsSnapshot> getTemplateCartSettings(String string) {
        return Optional.empty();
    }

    default public Optional<UhcSettingsSnapshot> getTemplateUhcSettings(String string) {
        return Optional.empty();
    }

    public PracticeBotHandle spawnBot(BotSpawnRequest var1);

    public boolean despawnBot(UUID var1);

    public PracticeBotHandle applyTemplate(UUID var1, String var2, UUID var3);

    public PracticeBotHandle updateCpvpSettings(UUID var1, CpvpSettingsUpdateRequest var2);

    public MaceSettingsSnapshot getMaceSettings(UUID var1);

    public PracticeBotHandle updateMaceSettings(UUID var1, MaceSettingsUpdateRequest var2);

    default public CartSettingsSnapshot getCartSettings(UUID uUID) {
        throw new UnsupportedOperationException("Cart settings are not supported by this API implementation.");
    }

    default public PracticeBotHandle updateCartSettings(UUID uUID, CartSettingsUpdateRequest cartSettingsUpdateRequest) {
        throw new UnsupportedOperationException("Cart settings are not supported by this API implementation.");
    }

    default public UhcSettingsSnapshot getUhcSettings(UUID uUID) {
        throw new UnsupportedOperationException("UHC settings are not supported by this API implementation.");
    }

    default public PracticeBotHandle updateUhcSettings(UUID uUID, UhcSettingsUpdateRequest uhcSettingsUpdateRequest) {
        throw new UnsupportedOperationException("UHC settings are not supported by this API implementation.");
    }
}

