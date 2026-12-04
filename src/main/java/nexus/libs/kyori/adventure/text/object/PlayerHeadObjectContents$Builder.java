package nexus.libs.kyori.adventure.text.object;

import java.util.Collection;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface PlayerHeadObjectContents$Builder {
   @Contract("_ -> this")
   @NotNull
   PlayerHeadObjectContents$Builder name(@Nullable String var1);

   @Contract("_ -> this")
   @NotNull
   PlayerHeadObjectContents$Builder id(@Nullable UUID var1);

   @Contract("_ -> this")
   @NotNull
   PlayerHeadObjectContents$Builder profileProperty(@NotNull PlayerHeadObjectContents$ProfileProperty var1);

   @Contract("_ -> this")
   @NotNull
   PlayerHeadObjectContents$Builder profileProperties(@NotNull Collection<PlayerHeadObjectContents$ProfileProperty> var1);

   @Contract("_ -> this")
   @NotNull
   PlayerHeadObjectContents$Builder skin(@NotNull PlayerHeadObjectContents$SkinSource var1);

   @Contract("_ -> this")
   @NotNull
   PlayerHeadObjectContents$Builder hat(boolean var1);

   @Contract("_ -> this")
   @NotNull
   PlayerHeadObjectContents$Builder texture(@Nullable Key var1);

   @Contract(
      value = "-> new",
      pure = true
   )
   @NotNull
   PlayerHeadObjectContents build();
}
