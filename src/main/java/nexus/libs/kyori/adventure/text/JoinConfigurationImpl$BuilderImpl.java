package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class JoinConfigurationImpl$BuilderImpl implements JoinConfiguration$Builder {
   private ComponentLike prefix;
   private ComponentLike suffix;
   private ComponentLike separator;
   private ComponentLike lastSeparator;
   private ComponentLike lastSeparatorIfSerial;
   private Function<ComponentLike, Component> convertor;
   private Predicate<ComponentLike> predicate;
   private Style rootStyle;

   JoinConfigurationImpl$BuilderImpl() {
      this(JoinConfigurationImpl.NULL);
   }

   private JoinConfigurationImpl$BuilderImpl(@NotNull JoinConfigurationImpl var1) {
      this.separator = JoinConfigurationImpl.access$900(var1);
      this.lastSeparator = JoinConfigurationImpl.access$1000(var1);
      this.prefix = JoinConfigurationImpl.access$1100(var1);
      this.suffix = JoinConfigurationImpl.access$1200(var1);
      this.convertor = JoinConfigurationImpl.access$1300(var1);
      this.lastSeparatorIfSerial = JoinConfigurationImpl.access$1400(var1);
      this.predicate = JoinConfigurationImpl.access$1500(var1);
      this.rootStyle = JoinConfigurationImpl.access$1600(var1);
   }

   @NotNull
   @Override
   public JoinConfiguration$Builder prefix(@Nullable ComponentLike var1) {
      this.prefix = var1;
      return this;
   }

   @NotNull
   @Override
   public JoinConfiguration$Builder suffix(@Nullable ComponentLike var1) {
      this.suffix = var1;
      return this;
   }

   @NotNull
   @Override
   public JoinConfiguration$Builder separator(@Nullable ComponentLike var1) {
      this.separator = var1;
      return this;
   }

   @NotNull
   @Override
   public JoinConfiguration$Builder lastSeparator(@Nullable ComponentLike var1) {
      this.lastSeparator = var1;
      return this;
   }

   @NotNull
   @Override
   public JoinConfiguration$Builder lastSeparatorIfSerial(@Nullable ComponentLike var1) {
      this.lastSeparatorIfSerial = var1;
      return this;
   }

   @NotNull
   @Override
   public JoinConfiguration$Builder convertor(@NotNull Function<ComponentLike, Component> var1) {
      this.convertor = Objects.requireNonNull(var1, "convertor");
      return this;
   }

   @NotNull
   @Override
   public JoinConfiguration$Builder predicate(@NotNull Predicate<ComponentLike> var1) {
      this.predicate = Objects.requireNonNull(var1, "predicate");
      return this;
   }

   @NotNull
   @Override
   public JoinConfiguration$Builder parentStyle(@NotNull Style var1) {
      this.rootStyle = Objects.requireNonNull(var1, "rootStyle");
      return this;
   }

   @NotNull
   public JoinConfiguration build() {
      return new JoinConfigurationImpl(this, null);
   }
}
