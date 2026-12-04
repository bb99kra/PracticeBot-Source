package nexus.libs.kyori.option;

import java.util.function.Consumer;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface OptionState$VersionedBuilder {
   OptionState$VersionedBuilder version(int var1, Consumer<OptionState$Builder> var2);

   OptionState$Versioned build();
}
