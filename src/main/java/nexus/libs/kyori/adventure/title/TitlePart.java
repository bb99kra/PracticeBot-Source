package nexus.libs.kyori.adventure.title;

import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface TitlePart<T> {
   TitlePart<Component> TITLE = new TitlePart$1();
   TitlePart<Component> SUBTITLE = new TitlePart$2();
   TitlePart<Title$Times> TIMES = new TitlePart$3();
}
