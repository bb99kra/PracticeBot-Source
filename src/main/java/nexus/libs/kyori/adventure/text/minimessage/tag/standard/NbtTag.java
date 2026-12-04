package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.BlockNBTComponent;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.EntityNBTComponent;
import nexus.libs.kyori.adventure.text.NBTComponent;
import nexus.libs.kyori.adventure.text.NBTComponentBuilder;
import nexus.libs.kyori.adventure.text.StorageNBTComponent;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.Nullable;

final class NbtTag {
   private static final String NBT = "nbt";
   private static final String DATA = "data";
   private static final String BLOCK = "block";
   private static final String ENTITY = "entity";
   private static final String STORAGE = "storage";
   private static final String INTERPRET = "interpret";
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent(StandardTags.names("nbt", "data"), NbtTag::resolve, NbtTag::emit);

   private NbtTag() {
   }

   static Tag resolve(ArgumentQueue var0, Context var1) {
      String var2 = var0.popOr("a type of block, entity, or storage is required").lowerValue();
      Object var3;
      if ("block".equals(var2)) {
         String var4 = var0.popOr("A position is required").value();

         try {
            var3 = Component.blockNBT().pos(BlockNBTComponent$Pos.fromString(var4));
         } catch (IllegalArgumentException var6) {
            throw var1.newException(var6.getMessage(), var0);
         }
      } else if ("entity".equals(var2)) {
         var3 = Component.entityNBT().selector(var0.popOr("A selector is required").value());
      } else {
         if (!"storage".equals(var2)) {
            throw var1.newException("Unknown nbt tag type '" + var2 + "'", var0);
         }

         var3 = Component.storageNBT().storage(Key.key(var0.popOr("A storage key is required").value()));
      }

      ((NBTComponentBuilder)var3).nbtPath(var0.popOr("An NBT path is required").value());
      if (var0.hasNext()) {
         String var7 = var0.pop().value();
         if ("interpret".equalsIgnoreCase(var7)) {
            ((NBTComponentBuilder)var3).interpret(true);
         } else {
            ((NBTComponentBuilder)var3).separator(var1.deserialize(var7));
            if (var0.hasNext() && var0.pop().value().equalsIgnoreCase("interpret")) {
               ((NBTComponentBuilder)var3).interpret(true);
            }
         }
      }

      return Tag.inserting((Component)((NBTComponentBuilder)var3).build());
   }

   @Nullable
   static Emitable emit(Component var0) {
      String var1;
      String var2;
      if (var0 instanceof BlockNBTComponent) {
         var1 = "block";
         var2 = ((BlockNBTComponent)var0).pos().asString();
      } else if (var0 instanceof EntityNBTComponent) {
         var1 = "entity";
         var2 = ((EntityNBTComponent)var0).selector();
      } else {
         if (!(var0 instanceof StorageNBTComponent)) {
            return null;
         }

         var1 = "storage";
         var2 = ((StorageNBTComponent)var0).storage().asString();
      }

      return var3 -> {
         NBTComponent var4 = (NBTComponent)var0;
         var3.tag("nbt").argument(var1).argument(var2).argument(var4.nbtPath());
         if (var4.separator() != null) {
            var3.argument(var4.separator());
         }

         if (var4.interpret()) {
            var3.argument("interpret");
         }
      };
   }
}
