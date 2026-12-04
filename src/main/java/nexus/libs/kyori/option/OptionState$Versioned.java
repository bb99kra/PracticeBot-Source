package nexus.libs.kyori.option;

import java.util.Map;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface OptionState$Versioned extends OptionState {
   Map<Integer, OptionState> childStates();

   OptionState$Versioned at(int var1);
}
