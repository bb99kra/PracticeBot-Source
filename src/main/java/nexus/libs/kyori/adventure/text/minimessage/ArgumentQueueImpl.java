package nexus.libs.kyori.adventure.text.minimessage;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ArgumentQueueImpl<T extends Tag$Argument> implements ArgumentQueue {
   private final Context context;
   final List<T> args;
   private int ptr = 0;

   ArgumentQueueImpl(Context var1, List<T> var2) {
      this.context = var1;
      this.args = var2;
   }

   @NotNull
   @Override
   public T pop() {
      if (!this.hasNext()) {
         throw this.context.newException("Missing argument for this tag!", this);
      } else {
         return this.args.get(this.ptr++);
      }
   }

   @NotNull
   @Override
   public T popOr(@NotNull String var1) {
      Objects.requireNonNull(var1, "errorMessage");
      if (!this.hasNext()) {
         throw this.context.newException(var1, this);
      } else {
         return this.args.get(this.ptr++);
      }
   }

   @NotNull
   @Override
   public T popOr(@NotNull Supplier<String> var1) {
      Objects.requireNonNull(var1, "errorMessage");
      if (!this.hasNext()) {
         throw this.context.newException(Objects.requireNonNull((String)var1.get(), "errorMessage.get()"), this);
      } else {
         return this.args.get(this.ptr++);
      }
   }

   @Nullable
   @Override
   public T peek() {
      return this.hasNext() ? this.args.get(this.ptr) : null;
   }

   @Override
   public boolean hasNext() {
      return this.ptr < this.args.size();
   }

   @Override
   public void reset() {
      this.ptr = 0;
   }

   @Override
   public String toString() {
      return this.args.toString();
   }
}
