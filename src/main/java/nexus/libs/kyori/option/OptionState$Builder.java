package nexus.libs.kyori.option;

import nexus.libs.kyori.option.value.ValueSource;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface OptionState$Builder {
   <V> OptionState$Builder value(Option<V> var1, V var2);

   OptionState$Builder values(OptionState var1);

   OptionState$Builder values(ValueSource var1);

   OptionState build();
}
