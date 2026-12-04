package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.NotNull;

@Deprecated
public interface BuildableComponent<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> extends Component, Buildable<C, B> {
   @NotNull
   @Override
   B toBuilder();
}
