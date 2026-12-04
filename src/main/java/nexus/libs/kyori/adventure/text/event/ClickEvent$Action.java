package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import nexus.libs.kyori.adventure.util.Index;
import org.jetbrains.annotations.NotNull;

public enum ClickEvent$Action {
   OPEN_URL("open_url", true, ClickEvent$Payload$Text.class),
   OPEN_FILE("open_file", false, ClickEvent$Payload$Text.class),
   RUN_COMMAND("run_command", true, ClickEvent$Payload$Text.class),
   SUGGEST_COMMAND("suggest_command", true, ClickEvent$Payload$Text.class),
   CHANGE_PAGE("change_page", true, ClickEvent$Payload$Int.class),
   COPY_TO_CLIPBOARD("copy_to_clipboard", true, ClickEvent$Payload$Text.class),
   SHOW_DIALOG("show_dialog", false, ClickEvent$Payload$Dialog.class),
   CUSTOM("custom", true, ClickEvent$Payload$Custom.class);

   public static final Index<String, ClickEvent$Action> NAMES = Index.create(ClickEvent$Action.class, var0 -> var0.name);
   private final String name;
   private final boolean readable;
   private final Class<? extends ClickEvent$Payload> payloadType;

   private ClickEvent$Action(@NotNull String var3, boolean var4, @NotNull Class<? extends ClickEvent$Payload> var5) {
      this.name = var3;
      this.readable = var4;
      this.payloadType = var5;
   }

   public boolean readable() {
      return this.readable;
   }

   public boolean supports(@NotNull ClickEvent$Payload var1) {
      Objects.requireNonNull(var1, "payload");
      return this.payloadType.isAssignableFrom(var1.getClass());
   }

   @Deprecated
   @NotNull
   public Class<? extends ClickEvent$Payload> payloadType() {
      return this.payloadType;
   }

   @NotNull
   @Override
   public String toString() {
      return this.name;
   }
}
