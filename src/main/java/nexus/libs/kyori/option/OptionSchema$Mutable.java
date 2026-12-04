package nexus.libs.kyori.option;

import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface OptionSchema$Mutable extends OptionSchema {
   Option<String> stringOption(String var1, String var2);

   Option<Boolean> booleanOption(String var1, boolean var2);

   Option<Integer> intOption(String var1, int var2);

   Option<Double> doubleOption(String var1, double var2);

   <E extends Enum<E>> Option<E> enumOption(String var1, Class<E> var2, E var3);

   OptionSchema frozenView();
}
