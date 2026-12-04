/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.Conversable
 *  org.bukkit.conversations.Conversation
 *  org.bukkit.conversations.ConversationFactory
 *  org.bukkit.conversations.Prompt
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Listener
 */
package com.sheldera.nexusnpc.core.trait.text;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Paginator;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.jX;
import com.sheldera.practicebot.x.jY;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.regex.Pattern;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Conversable;
import org.bukkit.conversations.Conversation;
import org.bukkit.conversations.ConversationFactory;
import org.bukkit.conversations.Prompt;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

@TraitName(value="text")
public class Text
extends Trait
implements Runnable,
Listener {
    private final Map<UUID, Long> cooldowns = new HashMap<UUID, Long>();
    private int currentIndex;
    @Persist
    private int delay = -1;
    @Persist(value="talkitem")
    private String itemInHandPattern = $e$1;
    @Persist(value="random-talker")
    private boolean randomTalker = gw.DEFAULT_RANDOM_TALKER.asBoolean();
    private double range = gw.DEFAULT_TALK_CLOSE_RANGE.asDouble();
    @Persist(value="realistic-looking")
    private boolean realisticLooker = gw.DEFAULT_REALISTIC_LOOKING.asBoolean();
    @Persist(value="send-text-to-chat")
    private boolean sendTextToChat = true;
    @Persist(value="speech-bubble-duration")
    private int speechBubbleDuration = gw.DEFAULT_TEXT_SPEECH_BUBBLE_DURATION.asTicks();
    @Persist(value="speech-bubbles")
    private boolean speechBubbles;
    @Persist(value="talk-close")
    private boolean talkClose = gw.DEFAULT_TALK_CLOSE.asBoolean();
    @Persist
    private final List<String> text = new ArrayList<String>();
    private static final Pattern NEWLINE_PATTERN;
    private static final Random RANDOM;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;
    private static final /* synthetic */ String $e$9;
    private static final /* synthetic */ String $e$a;
    private static final /* synthetic */ String $e$b;
    private static final /* synthetic */ String $e$c;

    public Text() {
        super($e$0);
    }

    public void add(String string) {
        this.text.add(string);
    }

    public void edit(int n2, String string) {
        this.text.set(n2, string);
    }

    public gR getEditor(Player player) {
        Conversation conversation = new ConversationFactory(NexusCoreAPI.im()).withLocalEcho(false).withEscapeSequence($e$2).withEscapeSequence($e$3).withModality(false).withFirstPrompt((Prompt)new jY(this)).buildConversation((Conversable)player);
        return new jX(this, player, conversation);
    }

    String getPageText(int n2) {
        Paginator paginator = new Paginator().S($e$4);
        for (int i2 = 0; i2 < this.text.size(); ++i2) {
            paginator.addLine($e$5 + i2 + $e$6 + this.text.get(i2));
        }
        return paginator.getPageText(n2);
    }

    public List<String> getTexts() {
        return this.text;
    }

    public boolean hasIndex(int n2) {
        return n2 >= 0 && this.text.size() > n2;
    }

    public boolean hasPage(int n2) {
        return new Paginator(this.text.size()).hasPage(n2);
    }

    public boolean isRandomTalker() {
        return this.randomTalker;
    }

    @Override
    public void load(DataKey dataKey) {
        this.range = dataKey.getDouble($e$7, gw.DEFAULT_TALK_CLOSE_RANGE.asDouble());
    }

    @TraitEventHandler
    private void onRightClick(NPCRightClickEvent nPCRightClickEvent) {
        String string;
        if (this.text.size() == 0) {
            return;
        }
        String string2 = string = $e$1.equals(this.itemInHandPattern) ? gw.TALK_ITEM.asString() : this.itemInHandPattern;
        if (lp.e(nPCRightClickEvent.kY(), string) && !this.shouldTalkClose()) {
            this.talk(nPCRightClickEvent.kY());
            nPCRightClickEvent.y(true);
        }
    }

    @Override
    public void onSpawn() {
        if (this.text.isEmpty()) {
            this.text.addAll(gw.DEFAULT_TEXT.asList());
        }
    }

    public void remove(int n2) {
        this.text.remove(n2);
    }

    @Override
    public void run() {
        if (!this.npc.nv() || !this.talkClose || this.text.size() == 0) {
            return;
        }
        for (Player player : NexusCoreAPI.ii().a(this.npc.jw(), this.range)) {
            this.talk(player);
        }
    }

    @Override
    public void save(DataKey dataKey) {
        dataKey.B($e$7);
        if (this.range != gw.DEFAULT_TALK_CLOSE_RANGE.asDouble()) {
            dataKey.setDouble($e$7, this.range);
        }
    }

    public boolean sendPage(CommandSender commandSender, int n2) {
        Paginator paginator = new Paginator().S($e$4).R($e$8);
        for (int i2 = 0; i2 < this.text.size(); ++i2) {
            paginator.addLine(this.text.get(i2) + $e$9 + i2 + $e$a + i2 + $e$b);
        }
        return paginator.sendPage(commandSender, n2);
    }

    private boolean sendText(Player player) {
        Object object;
        if (this.text.size() == 0) {
            return false;
        }
        int n2 = 0;
        if (this.randomTalker) {
            n2 = RANDOM.nextInt(this.text.size());
        } else {
            if (this.currentIndex > this.text.size() - 1) {
                this.currentIndex = 0;
            }
            n2 = this.currentIndex++;
        }
        if (this.speechBubbles) {
            object = this.npc.l(HologramTrait.class);
            String string = Placeholders.a(this.text.get(n2), (CommandSender)player, this.npc);
            for (String string2 : NEWLINE_PATTERN.split(string)) {
                ((HologramTrait)object).addTemporaryLine(string2, this.speechBubbleDuration);
            }
        }
        if (this.sendTextToChat) {
            object = new SpeechContext(this.text.get(n2), (Entity)player);
            ((SpeechContext)object).c(this.npc.jw());
            this.npc.a((SpeechContext)object);
        }
        return true;
    }

    public boolean sendTextToChat() {
        return this.sendTextToChat;
    }

    public void setDelay(int n2) {
        this.delay = n2;
    }

    public void setItemInHandPattern(String string) {
        this.itemInHandPattern = string;
    }

    public void setRange(double d2) {
        this.range = d2;
    }

    public void setSpeechBubbleDuration(Duration duration) {
        this.speechBubbleDuration = SpigotUtil.toTicks(duration);
    }

    public boolean shouldTalkClose() {
        return this.talkClose;
    }

    private void talk(Player player) {
        int n2;
        Long l2 = this.cooldowns.get(player.getUniqueId());
        if (l2 != null) {
            if (System.currentTimeMillis() < l2) {
                return;
            }
            this.cooldowns.remove(player.getUniqueId());
        }
        this.sendText(player);
        int n3 = n2 = this.delay == -1 ? gw.DEFAULT_TEXT_DELAY_MIN.asTicks() + lp.sW().nextInt(gw.DEFAULT_TEXT_DELAY_MAX.asTicks() - gw.DEFAULT_TEXT_DELAY_MIN.asTicks()) : this.delay;
        if (n2 <= 0) {
            return;
        }
        this.cooldowns.put(player.getUniqueId(), System.currentTimeMillis() + (long)(n2 * 50));
    }

    public boolean toggleRandomTalker() {
        this.randomTalker = !this.randomTalker;
        return this.randomTalker;
    }

    public boolean toggleRealisticLooking() {
        this.realisticLooker = !this.realisticLooker;
        return this.realisticLooker;
    }

    public boolean toggleSendTextToChat() {
        this.sendTextToChat = !this.sendTextToChat;
        return this.sendTextToChat;
    }

    public boolean toggleSpeechBubbles() {
        this.speechBubbles = !this.speechBubbles;
        return this.speechBubbles;
    }

    public boolean toggleTalkClose() {
        this.talkClose = !this.talkClose;
        return this.talkClose;
    }

    public boolean useRealisticLooking() {
        return this.realisticLooker;
    }

    public boolean useSpeechBubbles() {
        return this.speechBubbles;
    }

    static {
        $e$0 = nL.h("xQCzLg==", 1714999796);
        $e$1 = nL.h("+va/p7oB7g==", -1803759080);
        $e$2 = nL.h("TXLgNSTJWp/7", 1524085667);
        $e$3 = nL.h("wMJW1g==", -1328399618);
        $e$4 = nL.h("PmC8AIzOzNdY75dkQQ==", 356541874);
        $e$5 = nL.h("ytRz2FdiVg==", -833632092);
        $e$6 = nL.h("pqgdnZm9pzn+QfC4hjoQgUo=", -2046649014);
        $e$7 = nL.h("3OUGxeg=", -1409934468);
        $e$8 = nL.h("EKZtcrlcbK1XNvfHOSr5kzeL4q0=", -136829434);
        $e$9 = nL.h("b+7U3Kz3riNmG3XFigCoO8B/V7XRaHRus+ICnqNRL1tIQshqCQ==", -678427977);
        $e$a = nL.h("8TpvNqKVLeK9ykabnMPrAzEvp6PHYxzwrXSe4VipgJZQdswldxdp4x0RHFTcTV9L9Sgex6LgLrlBBF6gXobETv2ZOTn99IgRrH3WA8Czw1+T7CcT1qVzbzfXm3dJV3A=", 685926369);
        $e$b = nL.h("xRcpeRzXw48QjNXxQEroMfFkycuSsrdP", -433001482);
        $e$c = nL.h("yPadIhG8nA==", -2080076750);
        NEWLINE_PATTERN = Pattern.compile($e$c);
        RANDOM = lp.sW();
    }
}

