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
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.regex.Pattern;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Conversation;
import org.bukkit.conversations.ConversationFactory;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

@TraitName("text")
public class Text extends Trait implements Runnable, Listener {
   private final Map<UUID, Long> cooldowns = new HashMap<>();
   private int currentIndex;
   @Persist
   private int delay = -1;
   @Persist("talkitem")
   private String itemInHandPattern;
   @Persist("random-talker")
   private boolean randomTalker;
   private double range;
   @Persist("realistic-looking")
   private boolean realisticLooker;
   @Persist("send-text-to-chat")
   private boolean sendTextToChat;
   @Persist("speech-bubble-duration")
   private int speechBubbleDuration;
   @Persist("speech-bubbles")
   private boolean speechBubbles;
   @Persist("talk-close")
   private boolean talkClose;
   @Persist
   private final List<String> text;
   private static final Pattern NEWLINE_PATTERN = Pattern.compile(Text.$e$c);
   private static final Random RANDOM = lp.sW();

   public Text() {
      super($e$0);
      this.itemInHandPattern = $e$1;
      this.randomTalker = gw.DEFAULT_RANDOM_TALKER.asBoolean();
      this.range = gw.DEFAULT_TALK_CLOSE_RANGE.asDouble();
      this.realisticLooker = gw.DEFAULT_REALISTIC_LOOKING.asBoolean();
      this.sendTextToChat = true;
      this.speechBubbleDuration = gw.DEFAULT_TEXT_SPEECH_BUBBLE_DURATION.asTicks();
      this.talkClose = gw.DEFAULT_TALK_CLOSE.asBoolean();
      this.text = new ArrayList<>();
   }

   public void add(String var1) {
      this.text.add(var1);
   }

   public void edit(int var1, String var2) {
      this.text.set(var1, var2);
   }

   public gR getEditor(Player var1) {
      Conversation var2 = new ConversationFactory(NexusCoreAPI.im())
         .withLocalEcho(false)
         .withEscapeSequence($e$2)
         .withEscapeSequence($e$3)
         .withModality(false)
         .withFirstPrompt(new jY(this))
         .buildConversation(var1);
      return new jX(this, var1, var2);
   }

   String getPageText(int var1) {
      Paginator var2 = new Paginator().S($e$4);

      for (int var3 = 0; var3 < this.text.size(); var3++) {
         var2.addLine($e$5 + var3 + $e$6 + this.text.get(var3));
      }

      return var2.getPageText(var1);
   }

   public List<String> getTexts() {
      return this.text;
   }

   public boolean hasIndex(int var1) {
      return var1 >= 0 && this.text.size() > var1;
   }

   public boolean hasPage(int var1) {
      return new Paginator(this.text.size()).hasPage(var1);
   }

   public boolean isRandomTalker() {
      return this.randomTalker;
   }

   @Override
   public void load(DataKey var1) {
      this.range = var1.getDouble($e$7, gw.DEFAULT_TALK_CLOSE_RANGE.asDouble());
   }

   @TraitEventHandler
   private void onRightClick(NPCRightClickEvent var1) {
      if (this.text.size() != 0) {
         String var2 = $e$1.equals(this.itemInHandPattern) ? gw.TALK_ITEM.asString() : this.itemInHandPattern;
         if (lp.e(var1.kY(), var2) && !this.shouldTalkClose()) {
            this.talk(var1.kY());
            var1.y(true);
         }
      }
   }

   @Override
   public void onSpawn() {
      if (this.text.isEmpty()) {
         this.text.addAll(gw.DEFAULT_TEXT.asList());
      }
   }

   public void remove(int var1) {
      this.text.remove(var1);
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.talkClose && this.text.size() != 0) {
         for (Player var2 : NexusCoreAPI.ii().a(this.npc.jw(), this.range)) {
            this.talk(var2);
         }
      }
   }

   @Override
   public void save(DataKey var1) {
      var1.B($e$7);
      if (this.range != gw.DEFAULT_TALK_CLOSE_RANGE.asDouble()) {
         var1.setDouble($e$7, this.range);
      }
   }

   public boolean sendPage(CommandSender var1, int var2) {
      Paginator var3 = new Paginator().S($e$4).R($e$8);

      for (int var4 = 0; var4 < this.text.size(); var4++) {
         var3.addLine(this.text.get(var4) + $e$9 + var4 + $e$a + var4 + $e$b);
      }

      return var3.sendPage(var1, var2);
   }

   private boolean sendText(Player var1) {
      if (this.text.size() == 0) {
         return false;
      } else {
         int var2 = 0;
         if (this.randomTalker) {
            var2 = RANDOM.nextInt(this.text.size());
         } else {
            if (this.currentIndex > this.text.size() - 1) {
               this.currentIndex = 0;
            }

            var2 = this.currentIndex++;
         }

         if (this.speechBubbles) {
            HologramTrait var3 = this.npc.l(HologramTrait.class);
            String var4 = Placeholders.a(this.text.get(var2), var1, this.npc);

            for (String var8 : NEWLINE_PATTERN.split(var4)) {
               var3.addTemporaryLine(var8, this.speechBubbleDuration);
            }
         }

         if (this.sendTextToChat) {
            SpeechContext var10 = new SpeechContext(this.text.get(var2), var1);
            var10.c(this.npc.jw());
            this.npc.a(var10);
         }

         return true;
      }
   }

   public boolean sendTextToChat() {
      return this.sendTextToChat;
   }

   public void setDelay(int var1) {
      this.delay = var1;
   }

   public void setItemInHandPattern(String var1) {
      this.itemInHandPattern = var1;
   }

   public void setRange(double var1) {
      this.range = var1;
   }

   public void setSpeechBubbleDuration(Duration var1) {
      this.speechBubbleDuration = SpigotUtil.toTicks(var1);
   }

   public boolean shouldTalkClose() {
      return this.talkClose;
   }

   private void talk(Player var1) {
      Long var2 = this.cooldowns.get(var1.getUniqueId());
      if (var2 != null) {
         if (System.currentTimeMillis() < var2) {
            return;
         }

         this.cooldowns.remove(var1.getUniqueId());
      }

      this.sendText(var1);
      int var3 = this.delay == -1
         ? gw.DEFAULT_TEXT_DELAY_MIN.asTicks() + lp.sW().nextInt(gw.DEFAULT_TEXT_DELAY_MAX.asTicks() - gw.DEFAULT_TEXT_DELAY_MIN.asTicks())
         : this.delay;
      if (var3 > 0) {
         this.cooldowns.put(var1.getUniqueId(), System.currentTimeMillis() + var3 * 50);
      }
   }

   public boolean toggleRandomTalker() {
      return this.randomTalker = !this.randomTalker;
   }

   public boolean toggleRealisticLooking() {
      return this.realisticLooker = !this.realisticLooker;
   }

   public boolean toggleSendTextToChat() {
      return this.sendTextToChat = !this.sendTextToChat;
   }

   public boolean toggleSpeechBubbles() {
      return this.speechBubbles = !this.speechBubbles;
   }

   public boolean toggleTalkClose() {
      return this.talkClose = !this.talkClose;
   }

   public boolean useRealisticLooking() {
      return this.realisticLooker;
   }

   public boolean useSpeechBubbles() {
      return this.speechBubbles;
   }
}
