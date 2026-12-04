package nexus.libs.kyori.examination;

import org.jetbrains.annotations.NotNull;

class ExaminableProperty$1 extends ExaminableProperty {
   ExaminableProperty$1(String var1, Object var2) {
      super(null);
      this.val$name = var1;
      this.val$value = var2;
   }

   @NotNull
   @Override
   public String name() {
      return this.val$name;
   }

   @NotNull
   @Override
   public <R> R examine(@NotNull Examiner<? extends R> var1) {
      return (R)var1.examine(this.val$value);
   }
}
