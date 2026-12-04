package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.function.Supplier;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ArgumentQueue {
   Tag$Argument pop();

   Tag$Argument popOr(@NotNull String var1);

   Tag$Argument popOr(@NotNull Supplier<String> var1);

   Tag$Argument peek();

   boolean hasNext();

   void reset();
}
