package nexus.libs.kyori.adventure.pointer;

import java.util.function.Function;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface PointersSupplier$Builder<T> extends AbstractBuilder<PointersSupplier<T>> {
   @Contract("_ -> this")
   @NotNull
   PointersSupplier$Builder<T> parent(@Nullable PointersSupplier<? super T> var1);

   @Contract("_, _ -> this")
   @NotNull
   <P> PointersSupplier$Builder<T> resolving(@NotNull Pointer<P> var1, @NotNull Function<T, P> var2);
}
