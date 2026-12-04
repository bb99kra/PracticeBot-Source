package nexus.libs.kyori.adventure.text.renderer;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import nexus.libs.kyori.adventure.text.BlockNBTComponent;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.BuildableComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.EntityNBTComponent;
import nexus.libs.kyori.adventure.text.EntityNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.KeybindComponent$Builder;
import nexus.libs.kyori.adventure.text.NBTComponent;
import nexus.libs.kyori.adventure.text.NBTComponentBuilder;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.ScoreComponent$Builder;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import nexus.libs.kyori.adventure.text.SelectorComponent$Builder;
import nexus.libs.kyori.adventure.text.StorageNBTComponent;
import nexus.libs.kyori.adventure.text.StorageNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.TranslatableComponent$Builder;
import nexus.libs.kyori.adventure.text.TranslationArgument;
import nexus.libs.kyori.adventure.text.VirtualComponent;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.format.Style$Merge;
import nexus.libs.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class TranslatableComponentRenderer<C> extends AbstractComponentRenderer<C> {
   private static final Set<Style$Merge> MERGES;

   @NotNull
   public static TranslatableComponentRenderer<Locale> usingTranslationSource(@NotNull Translator var0) {
      Objects.requireNonNull(var0, "source");
      return new TranslatableComponentRenderer$1(var0);
   }

   @Nullable
   protected MessageFormat translate(@NotNull String var1, @NotNull C var2) {
      return null;
   }

   @Nullable
   protected MessageFormat translate(@NotNull String var1, @Nullable String var2, @NotNull C var3) {
      return this.translate(var1, (C)var3);
   }

   @NotNull
   @Override
   protected Component renderBlockNbt(@NotNull BlockNBTComponent var1, @NotNull C var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.lang.invoke.DirectMethodHandle.allocateInstance(DirectMethodHandle.java:501)
      //   at java.base/java.util.stream.MatchOps.makeRef(MatchOps.java:97)
      //   at java.base/java.util.stream.ReferencePipeline.anyMatch(ReferencePipeline.java:632)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$21(InvocationExprent.java:1663)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 2
      // 02: invokestatic nexus/libs/kyori/adventure/text/Component.blockNBT ()Lnexus/libs/kyori/adventure/text/BlockNBTComponent$Builder;
      // 05: aload 1
      // 06: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.nbt (Ljava/lang/Object;Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;Lnexus/libs/kyori/adventure/text/NBTComponent;)Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;
      // 09: checkcast nexus/libs/kyori/adventure/text/BlockNBTComponent$Builder
      // 0c: aload 1
      // 0d: invokeinterface nexus/libs/kyori/adventure/text/BlockNBTComponent.pos ()Lnexus/libs/kyori/adventure/text/BlockNBTComponent$Pos; 1
      // 12: invokeinterface nexus/libs/kyori/adventure/text/BlockNBTComponent$Builder.pos (Lnexus/libs/kyori/adventure/text/BlockNBTComponent$Pos;)Lnexus/libs/kyori/adventure/text/BlockNBTComponent$Builder; 2
      // 17: astore 3
      // 18: aload 0
      // 19: aload 1
      // 1a: aload 3
      // 1b: aload 2
      // 1c: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender (Lnexus/libs/kyori/adventure/text/Component;Lnexus/libs/kyori/adventure/text/ComponentBuilder;Ljava/lang/Object;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 1f: areturn
   }

   @NotNull
   @Override
   protected Component renderEntityNbt(@NotNull EntityNBTComponent var1, @NotNull C var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at org.jetbrains.java.decompiler.struct.gen.VarType.remap(VarType.java:428)
      //   at org.jetbrains.java.decompiler.struct.gen.generics.GenericType.remap(GenericType.java:350)
      //   at org.jetbrains.java.decompiler.struct.gen.generics.GenericType.remap(GenericType.java:372)
      //   at org.jetbrains.java.decompiler.struct.gen.generics.GenericType.getGenericSuperType(GenericType.java:693)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$19(InvocationExprent.java:1623)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$20(InvocationExprent.java:1663)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 2
      // 02: invokestatic nexus/libs/kyori/adventure/text/Component.entityNBT ()Lnexus/libs/kyori/adventure/text/EntityNBTComponent$Builder;
      // 05: aload 1
      // 06: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.nbt (Ljava/lang/Object;Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;Lnexus/libs/kyori/adventure/text/NBTComponent;)Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;
      // 09: checkcast nexus/libs/kyori/adventure/text/EntityNBTComponent$Builder
      // 0c: aload 1
      // 0d: invokeinterface nexus/libs/kyori/adventure/text/EntityNBTComponent.selector ()Ljava/lang/String; 1
      // 12: invokeinterface nexus/libs/kyori/adventure/text/EntityNBTComponent$Builder.selector (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/EntityNBTComponent$Builder; 2
      // 17: astore 3
      // 18: aload 0
      // 19: aload 1
      // 1a: aload 3
      // 1b: aload 2
      // 1c: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender (Lnexus/libs/kyori/adventure/text/Component;Lnexus/libs/kyori/adventure/text/ComponentBuilder;Ljava/lang/Object;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 1f: areturn
   }

   @NotNull
   @Override
   protected Component renderStorageNbt(@NotNull StorageNBTComponent var1, @NotNull C var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at org.jetbrains.java.decompiler.struct.gen.VarType.remap(VarType.java:428)
      //   at org.jetbrains.java.decompiler.struct.gen.generics.GenericType.remap(GenericType.java:350)
      //   at org.jetbrains.java.decompiler.struct.gen.generics.GenericType.remap(GenericType.java:372)
      //   at org.jetbrains.java.decompiler.struct.gen.generics.GenericType.getGenericSuperType(GenericType.java:693)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$19(InvocationExprent.java:1623)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$20(InvocationExprent.java:1663)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 2
      // 02: invokestatic nexus/libs/kyori/adventure/text/Component.storageNBT ()Lnexus/libs/kyori/adventure/text/StorageNBTComponent$Builder;
      // 05: aload 1
      // 06: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.nbt (Ljava/lang/Object;Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;Lnexus/libs/kyori/adventure/text/NBTComponent;)Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;
      // 09: checkcast nexus/libs/kyori/adventure/text/StorageNBTComponent$Builder
      // 0c: aload 1
      // 0d: invokeinterface nexus/libs/kyori/adventure/text/StorageNBTComponent.storage ()Lnexus/libs/kyori/adventure/key/Key; 1
      // 12: invokeinterface nexus/libs/kyori/adventure/text/StorageNBTComponent$Builder.storage (Lnexus/libs/kyori/adventure/key/Key;)Lnexus/libs/kyori/adventure/text/StorageNBTComponent$Builder; 2
      // 17: astore 3
      // 18: aload 0
      // 19: aload 1
      // 1a: aload 3
      // 1b: aload 2
      // 1c: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender (Lnexus/libs/kyori/adventure/text/Component;Lnexus/libs/kyori/adventure/text/ComponentBuilder;Ljava/lang/Object;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 1f: areturn
   }

   protected <O extends NBTComponent<O, B>, B extends NBTComponentBuilder<O, B>> B nbt(@NotNull C var1, B var2, O var3) {
      var2.nbtPath(var3.nbtPath()).interpret(var3.interpret());
      Component var4 = var3.separator();
      if (var4 != null) {
         var2.separator(this.render(var4, (C)var1));
      }

      return (B)var2;
   }

   @NotNull
   @Override
   protected Component renderKeybind(@NotNull KeybindComponent var1, @NotNull C var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:279)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:293)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$19(InvocationExprent.java:1613)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$20(InvocationExprent.java:1663)
      //
      // Bytecode:
      // 00: invokestatic nexus/libs/kyori/adventure/text/Component.keybind ()Lnexus/libs/kyori/adventure/text/KeybindComponent$Builder;
      // 03: aload 1
      // 04: invokeinterface nexus/libs/kyori/adventure/text/KeybindComponent.keybind ()Ljava/lang/String; 1
      // 09: invokeinterface nexus/libs/kyori/adventure/text/KeybindComponent$Builder.keybind (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/KeybindComponent$Builder; 2
      // 0e: astore 3
      // 0f: aload 0
      // 10: aload 1
      // 11: aload 3
      // 12: aload 2
      // 13: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender (Lnexus/libs/kyori/adventure/text/Component;Lnexus/libs/kyori/adventure/text/ComponentBuilder;Ljava/lang/Object;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 16: areturn
   }

   @NotNull
   @Override
   protected Component renderScore(@NotNull ScoreComponent var1, @NotNull C var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:279)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:293)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$19(InvocationExprent.java:1613)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$20(InvocationExprent.java:1663)
      //
      // Bytecode:
      // 00: invokestatic nexus/libs/kyori/adventure/text/Component.score ()Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder;
      // 03: aload 1
      // 04: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent.name ()Ljava/lang/String; 1
      // 09: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent$Builder.name (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder; 2
      // 0e: aload 1
      // 0f: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent.objective ()Ljava/lang/String; 1
      // 14: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent$Builder.objective (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder; 2
      // 19: aload 1
      // 1a: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent.value ()Ljava/lang/String; 1
      // 1f: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent$Builder.value (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder; 2
      // 24: astore 3
      // 25: aload 0
      // 26: aload 1
      // 27: aload 3
      // 28: aload 2
      // 29: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender (Lnexus/libs/kyori/adventure/text/Component;Lnexus/libs/kyori/adventure/text/ComponentBuilder;Ljava/lang/Object;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 2c: areturn
   }

   @NotNull
   @Override
   protected Component renderSelector(@NotNull SelectorComponent var1, @NotNull C var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:279)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:293)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$19(InvocationExprent.java:1613)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$20(InvocationExprent.java:1663)
      //
      // Bytecode:
      // 00: invokestatic nexus/libs/kyori/adventure/text/Component.selector ()Lnexus/libs/kyori/adventure/text/SelectorComponent$Builder;
      // 03: aload 1
      // 04: invokeinterface nexus/libs/kyori/adventure/text/SelectorComponent.pattern ()Ljava/lang/String; 1
      // 09: invokeinterface nexus/libs/kyori/adventure/text/SelectorComponent$Builder.pattern (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/SelectorComponent$Builder; 2
      // 0e: astore 3
      // 0f: aload 0
      // 10: aload 1
      // 11: aload 3
      // 12: aload 2
      // 13: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender (Lnexus/libs/kyori/adventure/text/Component;Lnexus/libs/kyori/adventure/text/ComponentBuilder;Ljava/lang/Object;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 16: areturn
   }

   @NotNull
   @Override
   protected Component renderText(@NotNull TextComponent var1, @NotNull C var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:279)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:293)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$19(InvocationExprent.java:1613)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$20(InvocationExprent.java:1663)
      //
      // Bytecode:
      // 00: invokestatic nexus/libs/kyori/adventure/text/Component.text ()Lnexus/libs/kyori/adventure/text/TextComponent$Builder;
      // 03: aload 1
      // 04: invokeinterface nexus/libs/kyori/adventure/text/TextComponent.content ()Ljava/lang/String; 1
      // 09: invokeinterface nexus/libs/kyori/adventure/text/TextComponent$Builder.content (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/TextComponent$Builder; 2
      // 0e: astore 3
      // 0f: aload 0
      // 10: aload 1
      // 11: aload 3
      // 12: aload 2
      // 13: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender (Lnexus/libs/kyori/adventure/text/Component;Lnexus/libs/kyori/adventure/text/ComponentBuilder;Ljava/lang/Object;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 16: areturn
   }

   @NotNull
   @Override
   protected Component renderTranslatable(@NotNull TranslatableComponent var1, @NotNull C var2) {
      List var3 = var1.arguments();
      List var4 = var1.children();
      if (!var3.isEmpty() || !var4.isEmpty()) {
         TranslatableComponent$Builder var5 = var1.toBuilder();
         if (!var3.isEmpty()) {
            ArrayList var6 = new ArrayList(var3);

            for (int var7 = 0; var7 < var6.size(); var7++) {
               TranslationArgument var8 = (TranslationArgument)var6.get(var7);
               if (var8.value() instanceof Component && !(var8.value() instanceof VirtualComponent)) {
                  var6.set(var7, TranslationArgument.component(this.render((Component)var8.value(), (C)var2)));
               }
            }

            var5.arguments(var6);
         }

         var1 = var5.build();
      }

      return this.renderTranslatableInner(var1, (C)var2);
   }

   @NotNull
   protected Component renderTranslatableInner(@NotNull TranslatableComponent var1, @NotNull C var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.lang.invoke.DirectMethodHandle.allocateInstance(DirectMethodHandle.java:501)
      //   at java.base/java.util.stream.MatchOps.makeRef(MatchOps.java:97)
      //   at java.base/java.util.stream.ReferencePipeline.anyMatch(ReferencePipeline.java:632)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$21(InvocationExprent.java:1663)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 1
      // 002: invokeinterface nexus/libs/kyori/adventure/text/TranslatableComponent.key ()Ljava/lang/String; 1
      // 007: aload 1
      // 008: invokeinterface nexus/libs/kyori/adventure/text/TranslatableComponent.fallback ()Ljava/lang/String; 1
      // 00d: aload 2
      // 00e: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.translate (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/text/MessageFormat;
      // 011: astore 3
      // 012: aload 3
      // 013: ifnonnull 01d
      // 016: aload 0
      // 017: aload 1
      // 018: aload 2
      // 019: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.optionallyRenderChildrenAndStyle (Lnexus/libs/kyori/adventure/text/Component;Ljava/lang/Object;)Lnexus/libs/kyori/adventure/text/Component;
      // 01c: areturn
      // 01d: aload 1
      // 01e: invokeinterface nexus/libs/kyori/adventure/text/TranslatableComponent.arguments ()Ljava/util/List; 1
      // 023: astore 4
      // 025: invokestatic nexus/libs/kyori/adventure/text/Component.text ()Lnexus/libs/kyori/adventure/text/TextComponent$Builder;
      // 028: astore 5
      // 02a: aload 0
      // 02b: aload 1
      // 02c: aload 5
      // 02e: aload 2
      // 02f: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.mergeStyle (Lnexus/libs/kyori/adventure/text/Component;Lnexus/libs/kyori/adventure/text/ComponentBuilder;Ljava/lang/Object;)V
      // 032: aload 4
      // 034: invokeinterface java/util/List.isEmpty ()Z 1
      // 039: ifeq 062
      // 03c: aload 5
      // 03e: aload 3
      // 03f: aconst_null
      // 040: new java/lang/StringBuffer
      // 043: dup
      // 044: invokespecial java/lang/StringBuffer.<init> ()V
      // 047: aconst_null
      // 048: invokevirtual java/text/MessageFormat.format ([Ljava/lang/Object;Ljava/lang/StringBuffer;Ljava/text/FieldPosition;)Ljava/lang/StringBuffer;
      // 04b: invokevirtual java/lang/StringBuffer.toString ()Ljava/lang/String;
      // 04e: invokeinterface nexus/libs/kyori/adventure/text/TextComponent$Builder.content (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/TextComponent$Builder; 2
      // 053: pop
      // 054: aload 0
      // 055: aload 1
      // 056: invokeinterface nexus/libs/kyori/adventure/text/TranslatableComponent.children ()Ljava/util/List; 1
      // 05b: aload 5
      // 05d: aload 2
      // 05e: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.optionallyRenderChildrenAppendAndBuild (Ljava/util/List;Lnexus/libs/kyori/adventure/text/ComponentBuilder;Ljava/lang/Object;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 061: areturn
      // 062: aload 4
      // 064: invokeinterface java/util/List.size ()I 1
      // 069: anewarray 3
      // 06c: astore 6
      // 06e: aload 3
      // 06f: aload 6
      // 071: new java/lang/StringBuffer
      // 074: dup
      // 075: invokespecial java/lang/StringBuffer.<init> ()V
      // 078: aconst_null
      // 079: invokevirtual java/text/MessageFormat.format ([Ljava/lang/Object;Ljava/lang/StringBuffer;Ljava/text/FieldPosition;)Ljava/lang/StringBuffer;
      // 07c: astore 7
      // 07e: aload 3
      // 07f: aload 6
      // 081: invokevirtual java/text/MessageFormat.formatToCharacterIterator (Ljava/lang/Object;)Ljava/text/AttributedCharacterIterator;
      // 084: astore 8
      // 086: aload 8
      // 088: invokeinterface java/text/AttributedCharacterIterator.getIndex ()I 1
      // 08d: aload 8
      // 08f: invokeinterface java/text/AttributedCharacterIterator.getEndIndex ()I 1
      // 094: if_icmpge 0fd
      // 097: aload 8
      // 099: invokeinterface java/text/AttributedCharacterIterator.getRunLimit ()I 1
      // 09e: istore 9
      // 0a0: aload 8
      // 0a2: getstatic java/text/MessageFormat$Field.ARGUMENT Ljava/text/MessageFormat$Field;
      // 0a5: invokeinterface java/text/AttributedCharacterIterator.getAttribute (Ljava/text/AttributedCharacterIterator$Attribute;)Ljava/lang/Object; 2
      // 0aa: checkcast java/lang/Integer
      // 0ad: astore 10
      // 0af: aload 10
      // 0b1: ifnull 0d7
      // 0b4: aload 4
      // 0b6: aload 10
      // 0b8: invokevirtual java/lang/Integer.intValue ()I
      // 0bb: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0c0: checkcast nexus/libs/kyori/adventure/text/TranslationArgument
      // 0c3: astore 11
      // 0c5: aload 5
      // 0c7: aload 11
      // 0c9: invokeinterface nexus/libs/kyori/adventure/text/TranslationArgument.asComponent ()Lnexus/libs/kyori/adventure/text/Component; 1
      // 0ce: invokeinterface nexus/libs/kyori/adventure/text/TextComponent$Builder.append (Lnexus/libs/kyori/adventure/text/Component;)Lnexus/libs/kyori/adventure/text/ComponentBuilder; 2
      // 0d3: pop
      // 0d4: goto 0f0
      // 0d7: aload 5
      // 0d9: aload 7
      // 0db: aload 8
      // 0dd: invokeinterface java/text/AttributedCharacterIterator.getIndex ()I 1
      // 0e2: iload 9
      // 0e4: invokevirtual java/lang/StringBuffer.substring (II)Ljava/lang/String;
      // 0e7: invokestatic nexus/libs/kyori/adventure/text/Component.text (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/TextComponent;
      // 0ea: invokeinterface nexus/libs/kyori/adventure/text/TextComponent$Builder.append (Lnexus/libs/kyori/adventure/text/Component;)Lnexus/libs/kyori/adventure/text/ComponentBuilder; 2
      // 0ef: pop
      // 0f0: aload 8
      // 0f2: iload 9
      // 0f4: invokeinterface java/text/AttributedCharacterIterator.setIndex (I)C 2
      // 0f9: pop
      // 0fa: goto 086
      // 0fd: aload 0
      // 0fe: aload 1
      // 0ff: invokeinterface nexus/libs/kyori/adventure/text/TranslatableComponent.children ()Ljava/util/List; 1
      // 104: aload 5
      // 106: aload 2
      // 107: invokevirtual nexus/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.optionallyRenderChildrenAppendAndBuild (Ljava/util/List;Lnexus/libs/kyori/adventure/text/ComponentBuilder;Ljava/lang/Object;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 10a: areturn
   }

   protected Component optionallyRenderChildrenAndStyle(Component var1, C var2) {
      HoverEvent var3 = var1.hoverEvent();
      if (var3 != null) {
         var1 = var1.hoverEvent(var3.withRenderedValue(this, (C)var2));
      }

      List var4 = var1.children();
      if (var4.isEmpty()) {
         return var1;
      } else {
         ArrayList var5 = new ArrayList(var4.size());
         var4.forEach(var3x -> var5.add(this.render(var3x, (C)var2)));
         return var1.children(var5);
      }
   }

   protected <O extends BuildableComponent<O, B>, B extends ComponentBuilder<O, B>> O mergeStyleAndOptionallyDeepRender(Component var1, B var2, C var3) {
      this.mergeStyle(var1, (B)var2, (C)var3);
      return this.optionallyRenderChildrenAppendAndBuild(var1.children(), (B)var2, (C)var3);
   }

   protected <O extends BuildableComponent<O, B>, B extends ComponentBuilder<O, B>> O optionallyRenderChildrenAppendAndBuild(
      List<Component> var1, B var2, C var3
   ) {
      if (!var1.isEmpty()) {
         var1.forEach(var3x -> var2.append(this.render(var3x, (C)var3)));
      }

      return (O)var2.build();
   }

   protected <B extends ComponentBuilder<?, ?>> void mergeStyle(Component var1, B var2, C var3) {
      var2.mergeStyle(var1, MERGES);
      var2.clickEvent(var1.clickEvent());
      HoverEvent var4 = var1.hoverEvent();
      if (var4 != null) {
         var2.hoverEvent(var4.withRenderedValue(this, (C)var3));
      }
   }

   static {
      EnumSet var0 = EnumSet.allOf(Style$Merge.class);
      var0.remove(Style$Merge.EVENTS);
      MERGES = Collections.unmodifiableSet(var0);
   }
}
