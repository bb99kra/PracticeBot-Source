package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.Map.Entry;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.BlockNBTComponent;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.BuildableComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.EntityNBTComponent;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.NBTComponent;
import nexus.libs.kyori.adventure.text.NBTComponentBuilder;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import nexus.libs.kyori.adventure.text.StorageNBTComponent;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$Builder;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$ProfileProperty;
import nexus.libs.kyori.adventure.text.object.SpriteObjectContents;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.option.OptionState;
import org.jetbrains.annotations.Nullable;

final class ComponentSerializerImpl extends TypeAdapter<Component> {
   static final Type COMPONENT_LIST_TYPE = new ComponentSerializerImpl$1().getType();
   static final Type TRANSLATABLE_ARGUMENT_LIST_TYPE = new ComponentSerializerImpl$2().getType();
   static final Type PROPERTY_LIST_TYPE = new ComponentSerializerImpl$3().getType();
   private final boolean emitCompactTextComponent;
   private final Gson gson;

   static TypeAdapter<Component> create(OptionState var0, Gson var1) {
      return new ComponentSerializerImpl(var0.value(JSONOptions.EMIT_COMPACT_TEXT_COMPONENT), var1).nullSafe();
   }

   private ComponentSerializerImpl(boolean var1, Gson var2) {
      this.emitCompactTextComponent = var1;
      this.gson = var2;
   }

   public BuildableComponent<?, ?> read(JsonReader var1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:513)
      //   at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
      //   at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:230)
      //   at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:196)
      //   at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
      //   at java.base/java.util.stream.ReferencePipeline.anyMatch(ReferencePipeline.java:632)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.lambda$isMappingInBounds$21(InvocationExprent.java:1663)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual com/google/gson/stream/JsonReader.peek ()Lcom/google/gson/stream/JsonToken;
      // 004: astore 2
      // 005: aload 2
      // 006: getstatic com/google/gson/stream/JsonToken.STRING Lcom/google/gson/stream/JsonToken;
      // 009: if_acmpeq 01a
      // 00c: aload 2
      // 00d: getstatic com/google/gson/stream/JsonToken.NUMBER Lcom/google/gson/stream/JsonToken;
      // 010: if_acmpeq 01a
      // 013: aload 2
      // 014: getstatic com/google/gson/stream/JsonToken.BOOLEAN Lcom/google/gson/stream/JsonToken;
      // 017: if_acmpne 022
      // 01a: aload 1
      // 01b: invokestatic nexus/libs/kyori/adventure/text/serializer/gson/GsonHacks.readString (Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;
      // 01e: invokestatic nexus/libs/kyori/adventure/text/Component.text (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/TextComponent;
      // 021: areturn
      // 022: aload 2
      // 023: getstatic com/google/gson/stream/JsonToken.BEGIN_ARRAY Lcom/google/gson/stream/JsonToken;
      // 026: if_acmpne 06f
      // 029: aconst_null
      // 02a: astore 3
      // 02b: aload 1
      // 02c: invokevirtual com/google/gson/stream/JsonReader.beginArray ()V
      // 02f: aload 1
      // 030: invokevirtual com/google/gson/stream/JsonReader.hasNext ()Z
      // 033: ifeq 058
      // 036: aload 0
      // 037: aload 1
      // 038: invokevirtual nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.read (Lcom/google/gson/stream/JsonReader;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 03b: astore 4
      // 03d: aload 3
      // 03e: ifnonnull 04c
      // 041: aload 4
      // 043: invokeinterface nexus/libs/kyori/adventure/text/BuildableComponent.toBuilder ()Lnexus/libs/kyori/adventure/text/ComponentBuilder; 1
      // 048: astore 3
      // 049: goto 055
      // 04c: aload 3
      // 04d: aload 4
      // 04f: invokeinterface nexus/libs/kyori/adventure/text/ComponentBuilder.append (Lnexus/libs/kyori/adventure/text/Component;)Lnexus/libs/kyori/adventure/text/ComponentBuilder; 2
      // 054: pop
      // 055: goto 02f
      // 058: aload 3
      // 059: ifnonnull 064
      // 05c: aload 1
      // 05d: invokevirtual com/google/gson/stream/JsonReader.getPath ()Ljava/lang/String;
      // 060: invokestatic nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.notSureHowToDeserialize (Ljava/lang/Object;)Lcom/google/gson/JsonParseException;
      // 063: athrow
      // 064: aload 1
      // 065: invokevirtual com/google/gson/stream/JsonReader.endArray ()V
      // 068: aload 3
      // 069: invokeinterface nexus/libs/kyori/adventure/text/ComponentBuilder.build ()Lnexus/libs/kyori/adventure/text/BuildableComponent; 1
      // 06e: areturn
      // 06f: aload 2
      // 070: getstatic com/google/gson/stream/JsonToken.BEGIN_OBJECT Lcom/google/gson/stream/JsonToken;
      // 073: if_acmpeq 07e
      // 076: aload 1
      // 077: invokevirtual com/google/gson/stream/JsonReader.getPath ()Ljava/lang/String;
      // 07a: invokestatic nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.notSureHowToDeserialize (Ljava/lang/Object;)Lcom/google/gson/JsonParseException;
      // 07d: athrow
      // 07e: new com/google/gson/JsonObject
      // 081: dup
      // 082: invokespecial com/google/gson/JsonObject.<init> ()V
      // 085: astore 3
      // 086: invokestatic java/util/Collections.emptyList ()Ljava/util/List;
      // 089: astore 4
      // 08b: aconst_null
      // 08c: astore 5
      // 08e: aconst_null
      // 08f: astore 6
      // 091: aconst_null
      // 092: astore 7
      // 094: aconst_null
      // 095: astore 8
      // 097: aconst_null
      // 098: astore 9
      // 09a: aconst_null
      // 09b: astore 10
      // 09d: aconst_null
      // 09e: astore 11
      // 0a0: aconst_null
      // 0a1: astore 12
      // 0a3: aconst_null
      // 0a4: astore 13
      // 0a6: aconst_null
      // 0a7: astore 14
      // 0a9: bipush 0
      // 0aa: istore 15
      // 0ac: aconst_null
      // 0ad: astore 16
      // 0af: aconst_null
      // 0b0: astore 17
      // 0b2: aconst_null
      // 0b3: astore 18
      // 0b5: aconst_null
      // 0b6: astore 19
      // 0b8: aconst_null
      // 0b9: astore 20
      // 0bb: aconst_null
      // 0bc: astore 21
      // 0be: aconst_null
      // 0bf: astore 22
      // 0c1: bipush 0
      // 0c2: istore 23
      // 0c4: aload 1
      // 0c5: invokevirtual com/google/gson/stream/JsonReader.beginObject ()V
      // 0c8: aload 1
      // 0c9: invokevirtual com/google/gson/stream/JsonReader.hasNext ()Z
      // 0cc: ifeq 420
      // 0cf: aload 1
      // 0d0: invokevirtual com/google/gson/stream/JsonReader.nextName ()Ljava/lang/String;
      // 0d3: astore 24
      // 0d5: aload 24
      // 0d7: ldc "text"
      // 0d9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0dc: ifeq 0e8
      // 0df: aload 1
      // 0e0: invokestatic nexus/libs/kyori/adventure/text/serializer/gson/GsonHacks.readString (Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;
      // 0e3: astore 5
      // 0e5: goto 41d
      // 0e8: aload 24
      // 0ea: ldc "translate"
      // 0ec: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ef: ifeq 0fb
      // 0f2: aload 1
      // 0f3: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 0f6: astore 6
      // 0f8: goto 41d
      // 0fb: aload 24
      // 0fd: ldc "fallback"
      // 0ff: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 102: ifeq 10e
      // 105: aload 1
      // 106: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 109: astore 7
      // 10b: goto 41d
      // 10e: aload 24
      // 110: ldc "with"
      // 112: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 115: ifeq 12b
      // 118: aload 0
      // 119: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 11c: aload 1
      // 11d: getstatic nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.TRANSLATABLE_ARGUMENT_LIST_TYPE Ljava/lang/reflect/Type;
      // 120: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 123: checkcast java/util/List
      // 126: astore 8
      // 128: goto 41d
      // 12b: aload 24
      // 12d: ldc "score"
      // 12f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 132: ifeq 1a1
      // 135: aload 1
      // 136: invokevirtual com/google/gson/stream/JsonReader.beginObject ()V
      // 139: aload 1
      // 13a: invokevirtual com/google/gson/stream/JsonReader.hasNext ()Z
      // 13d: ifeq 186
      // 140: aload 1
      // 141: invokevirtual com/google/gson/stream/JsonReader.nextName ()Ljava/lang/String;
      // 144: astore 25
      // 146: aload 25
      // 148: ldc "name"
      // 14a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 14d: ifeq 159
      // 150: aload 1
      // 151: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 154: astore 9
      // 156: goto 183
      // 159: aload 25
      // 15b: ldc "objective"
      // 15d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 160: ifeq 16c
      // 163: aload 1
      // 164: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 167: astore 10
      // 169: goto 183
      // 16c: aload 25
      // 16e: ldc "value"
      // 170: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 173: ifeq 17f
      // 176: aload 1
      // 177: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 17a: astore 11
      // 17c: goto 183
      // 17f: aload 1
      // 180: invokevirtual com/google/gson/stream/JsonReader.skipValue ()V
      // 183: goto 139
      // 186: aload 9
      // 188: ifnull 190
      // 18b: aload 10
      // 18d: ifnonnull 19a
      // 190: new com/google/gson/JsonParseException
      // 193: dup
      // 194: ldc "A score component requires a name and objective"
      // 196: invokespecial com/google/gson/JsonParseException.<init> (Ljava/lang/String;)V
      // 199: athrow
      // 19a: aload 1
      // 19b: invokevirtual com/google/gson/stream/JsonReader.endObject ()V
      // 19e: goto 41d
      // 1a1: aload 24
      // 1a3: ldc "selector"
      // 1a5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1a8: ifeq 1b4
      // 1ab: aload 1
      // 1ac: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 1af: astore 12
      // 1b1: goto 41d
      // 1b4: aload 24
      // 1b6: ldc "keybind"
      // 1b8: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1bb: ifeq 1c7
      // 1be: aload 1
      // 1bf: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 1c2: astore 13
      // 1c4: goto 41d
      // 1c7: aload 24
      // 1c9: ldc "nbt"
      // 1cb: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1ce: ifeq 1da
      // 1d1: aload 1
      // 1d2: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 1d5: astore 14
      // 1d7: goto 41d
      // 1da: aload 24
      // 1dc: ldc "interpret"
      // 1de: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1e1: ifeq 1ed
      // 1e4: aload 1
      // 1e5: invokevirtual com/google/gson/stream/JsonReader.nextBoolean ()Z
      // 1e8: istore 15
      // 1ea: goto 41d
      // 1ed: aload 24
      // 1ef: ldc "block"
      // 1f1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1f4: ifeq 20a
      // 1f7: aload 0
      // 1f8: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 1fb: aload 1
      // 1fc: getstatic nexus/libs/kyori/adventure/text/serializer/gson/SerializerFactory.BLOCK_NBT_POS_TYPE Ljava/lang/Class;
      // 1ff: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 202: checkcast nexus/libs/kyori/adventure/text/BlockNBTComponent$Pos
      // 205: astore 16
      // 207: goto 41d
      // 20a: aload 24
      // 20c: ldc "entity"
      // 20e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 211: ifeq 21d
      // 214: aload 1
      // 215: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 218: astore 17
      // 21a: goto 41d
      // 21d: aload 24
      // 21f: ldc "storage"
      // 221: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 224: ifeq 23a
      // 227: aload 0
      // 228: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 22b: aload 1
      // 22c: getstatic nexus/libs/kyori/adventure/text/serializer/gson/SerializerFactory.KEY_TYPE Ljava/lang/Class;
      // 22f: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 232: checkcast nexus/libs/kyori/adventure/key/Key
      // 235: astore 18
      // 237: goto 41d
      // 23a: aload 24
      // 23c: ldc "extra"
      // 23e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 241: ifeq 257
      // 244: aload 0
      // 245: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 248: aload 1
      // 249: getstatic nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.COMPONENT_LIST_TYPE Ljava/lang/reflect/Type;
      // 24c: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 24f: checkcast java/util/List
      // 252: astore 4
      // 254: goto 41d
      // 257: aload 24
      // 259: ldc "separator"
      // 25b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 25e: ifeq 26b
      // 261: aload 0
      // 262: aload 1
      // 263: invokevirtual nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.read (Lcom/google/gson/stream/JsonReader;)Lnexus/libs/kyori/adventure/text/BuildableComponent;
      // 266: astore 19
      // 268: goto 41d
      // 26b: aload 24
      // 26d: ldc "atlas"
      // 26f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 272: ifeq 288
      // 275: aload 0
      // 276: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 279: aload 1
      // 27a: getstatic nexus/libs/kyori/adventure/text/serializer/gson/SerializerFactory.KEY_TYPE Ljava/lang/Class;
      // 27d: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 280: checkcast nexus/libs/kyori/adventure/key/Key
      // 283: astore 20
      // 285: goto 41d
      // 288: aload 24
      // 28a: ldc "sprite"
      // 28c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 28f: ifeq 2a5
      // 292: aload 0
      // 293: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 296: aload 1
      // 297: getstatic nexus/libs/kyori/adventure/text/serializer/gson/SerializerFactory.KEY_TYPE Ljava/lang/Class;
      // 29a: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 29d: checkcast nexus/libs/kyori/adventure/key/Key
      // 2a0: astore 21
      // 2a2: goto 41d
      // 2a5: aload 24
      // 2a7: ldc "player"
      // 2a9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2ac: ifeq 3e7
      // 2af: aload 22
      // 2b1: ifnonnull 2b9
      // 2b4: invokestatic nexus/libs/kyori/adventure/text/object/ObjectContents.playerHead ()Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder;
      // 2b7: astore 22
      // 2b9: aload 1
      // 2ba: invokevirtual com/google/gson/stream/JsonReader.peek ()Lcom/google/gson/stream/JsonToken;
      // 2bd: astore 25
      // 2bf: aload 25
      // 2c1: getstatic com/google/gson/stream/JsonToken.STRING Lcom/google/gson/stream/JsonToken;
      // 2c4: if_acmpne 2d9
      // 2c7: bipush 1
      // 2c8: istore 23
      // 2ca: aload 22
      // 2cc: aload 1
      // 2cd: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 2d0: invokeinterface nexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder.name (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder; 2
      // 2d5: pop
      // 2d6: goto 3e4
      // 2d9: aload 25
      // 2db: getstatic com/google/gson/stream/JsonToken.BEGIN_OBJECT Lcom/google/gson/stream/JsonToken;
      // 2de: if_acmpne 3e0
      // 2e1: bipush 1
      // 2e2: istore 23
      // 2e4: aload 1
      // 2e5: invokevirtual com/google/gson/stream/JsonReader.beginObject ()V
      // 2e8: aload 1
      // 2e9: invokevirtual com/google/gson/stream/JsonReader.hasNext ()Z
      // 2ec: ifeq 3d9
      // 2ef: aload 1
      // 2f0: invokevirtual com/google/gson/stream/JsonReader.nextName ()Ljava/lang/String;
      // 2f3: astore 26
      // 2f5: aload 26
      // 2f7: ldc "name"
      // 2f9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2fc: ifeq 30e
      // 2ff: aload 22
      // 301: aload 1
      // 302: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 305: invokeinterface nexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder.name (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder; 2
      // 30a: pop
      // 30b: goto 3d6
      // 30e: aload 26
      // 310: ldc "id"
      // 312: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 315: ifeq 331
      // 318: aload 22
      // 31a: aload 0
      // 31b: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 31e: aload 1
      // 31f: getstatic nexus/libs/kyori/adventure/text/serializer/gson/SerializerFactory.UUID_TYPE Ljava/lang/Class;
      // 322: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 325: checkcast java/util/UUID
      // 328: invokeinterface nexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder.id (Ljava/util/UUID;)Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder; 2
      // 32d: pop
      // 32e: goto 3d6
      // 331: aload 26
      // 333: ldc "properties"
      // 335: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 338: ifeq 3af
      // 33b: aload 1
      // 33c: invokevirtual com/google/gson/stream/JsonReader.peek ()Lcom/google/gson/stream/JsonToken;
      // 33f: astore 27
      // 341: aload 27
      // 343: getstatic com/google/gson/stream/JsonToken.BEGIN_ARRAY Lcom/google/gson/stream/JsonToken;
      // 346: if_acmpne 362
      // 349: aload 22
      // 34b: aload 0
      // 34c: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 34f: aload 1
      // 350: getstatic nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.PROPERTY_LIST_TYPE Ljava/lang/reflect/Type;
      // 353: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 356: checkcast java/util/Collection
      // 359: invokeinterface nexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder.profileProperties (Ljava/util/Collection;)Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder; 2
      // 35e: pop
      // 35f: goto 3ac
      // 362: aload 27
      // 364: getstatic com/google/gson/stream/JsonToken.BEGIN_OBJECT Lcom/google/gson/stream/JsonToken;
      // 367: if_acmpne 3a8
      // 36a: aload 1
      // 36b: invokevirtual com/google/gson/stream/JsonReader.beginObject ()V
      // 36e: aload 1
      // 36f: invokevirtual com/google/gson/stream/JsonReader.hasNext ()Z
      // 372: ifeq 3a1
      // 375: aload 1
      // 376: invokevirtual com/google/gson/stream/JsonReader.nextName ()Ljava/lang/String;
      // 379: astore 28
      // 37b: aload 1
      // 37c: invokevirtual com/google/gson/stream/JsonReader.beginArray ()V
      // 37f: aload 1
      // 380: invokevirtual com/google/gson/stream/JsonReader.hasNext ()Z
      // 383: ifeq 39a
      // 386: aload 22
      // 388: aload 28
      // 38a: aload 1
      // 38b: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 38e: invokestatic nexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents.property (Ljava/lang/String;Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$ProfileProperty;
      // 391: invokeinterface nexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder.profileProperty (Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$ProfileProperty;)Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder; 2
      // 396: pop
      // 397: goto 37f
      // 39a: aload 1
      // 39b: invokevirtual com/google/gson/stream/JsonReader.endArray ()V
      // 39e: goto 36e
      // 3a1: aload 1
      // 3a2: invokevirtual com/google/gson/stream/JsonReader.endObject ()V
      // 3a5: goto 3ac
      // 3a8: aload 1
      // 3a9: invokevirtual com/google/gson/stream/JsonReader.skipValue ()V
      // 3ac: goto 3d6
      // 3af: aload 26
      // 3b1: ldc "texture"
      // 3b3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 3b6: ifeq 3d2
      // 3b9: aload 22
      // 3bb: aload 0
      // 3bc: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 3bf: aload 1
      // 3c0: getstatic nexus/libs/kyori/adventure/text/serializer/gson/SerializerFactory.KEY_TYPE Ljava/lang/Class;
      // 3c3: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 3c6: checkcast nexus/libs/kyori/adventure/key/Key
      // 3c9: invokeinterface nexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder.texture (Lnexus/libs/kyori/adventure/key/Key;)Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder; 2
      // 3ce: pop
      // 3cf: goto 3d6
      // 3d2: aload 1
      // 3d3: invokevirtual com/google/gson/stream/JsonReader.skipValue ()V
      // 3d6: goto 2e8
      // 3d9: aload 1
      // 3da: invokevirtual com/google/gson/stream/JsonReader.endObject ()V
      // 3dd: goto 3e4
      // 3e0: aload 1
      // 3e1: invokevirtual com/google/gson/stream/JsonReader.skipValue ()V
      // 3e4: goto 41d
      // 3e7: aload 24
      // 3e9: ldc "hat"
      // 3eb: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 3ee: ifeq 40a
      // 3f1: aload 22
      // 3f3: ifnonnull 3fb
      // 3f6: invokestatic nexus/libs/kyori/adventure/text/object/ObjectContents.playerHead ()Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder;
      // 3f9: astore 22
      // 3fb: aload 22
      // 3fd: aload 1
      // 3fe: invokevirtual com/google/gson/stream/JsonReader.nextBoolean ()Z
      // 401: invokeinterface nexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder.hat (Z)Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder; 2
      // 406: pop
      // 407: goto 41d
      // 40a: aload 3
      // 40b: aload 24
      // 40d: aload 0
      // 40e: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 411: aload 1
      // 412: ldc com/google/gson/JsonElement
      // 414: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 417: checkcast com/google/gson/JsonElement
      // 41a: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 41d: goto 0c8
      // 420: aload 5
      // 422: ifnull 434
      // 425: invokestatic nexus/libs/kyori/adventure/text/Component.text ()Lnexus/libs/kyori/adventure/text/TextComponent$Builder;
      // 428: aload 5
      // 42a: invokeinterface nexus/libs/kyori/adventure/text/TextComponent$Builder.content (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/TextComponent$Builder; 2
      // 42f: astore 24
      // 431: goto 599
      // 434: aload 6
      // 436: ifnull 471
      // 439: aload 8
      // 43b: ifnull 45b
      // 43e: invokestatic nexus/libs/kyori/adventure/text/Component.translatable ()Lnexus/libs/kyori/adventure/text/TranslatableComponent$Builder;
      // 441: aload 6
      // 443: invokeinterface nexus/libs/kyori/adventure/text/TranslatableComponent$Builder.key (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/TranslatableComponent$Builder; 2
      // 448: aload 7
      // 44a: invokeinterface nexus/libs/kyori/adventure/text/TranslatableComponent$Builder.fallback (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/TranslatableComponent$Builder; 2
      // 44f: aload 8
      // 451: invokeinterface nexus/libs/kyori/adventure/text/TranslatableComponent$Builder.arguments (Ljava/util/List;)Lnexus/libs/kyori/adventure/text/TranslatableComponent$Builder; 2
      // 456: astore 24
      // 458: goto 599
      // 45b: invokestatic nexus/libs/kyori/adventure/text/Component.translatable ()Lnexus/libs/kyori/adventure/text/TranslatableComponent$Builder;
      // 45e: aload 6
      // 460: invokeinterface nexus/libs/kyori/adventure/text/TranslatableComponent$Builder.key (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/TranslatableComponent$Builder; 2
      // 465: aload 7
      // 467: invokeinterface nexus/libs/kyori/adventure/text/TranslatableComponent$Builder.fallback (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/TranslatableComponent$Builder; 2
      // 46c: astore 24
      // 46e: goto 599
      // 471: aload 9
      // 473: ifnull 4b3
      // 476: aload 10
      // 478: ifnull 4b3
      // 47b: aload 11
      // 47d: ifnonnull 496
      // 480: invokestatic nexus/libs/kyori/adventure/text/Component.score ()Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder;
      // 483: aload 9
      // 485: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent$Builder.name (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder; 2
      // 48a: aload 10
      // 48c: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent$Builder.objective (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder; 2
      // 491: astore 24
      // 493: goto 599
      // 496: invokestatic nexus/libs/kyori/adventure/text/Component.score ()Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder;
      // 499: aload 9
      // 49b: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent$Builder.name (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder; 2
      // 4a0: aload 10
      // 4a2: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent$Builder.objective (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder; 2
      // 4a7: aload 11
      // 4a9: invokeinterface nexus/libs/kyori/adventure/text/ScoreComponent$Builder.value (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/ScoreComponent$Builder; 2
      // 4ae: astore 24
      // 4b0: goto 599
      // 4b3: aload 12
      // 4b5: ifnull 4ce
      // 4b8: invokestatic nexus/libs/kyori/adventure/text/Component.selector ()Lnexus/libs/kyori/adventure/text/SelectorComponent$Builder;
      // 4bb: aload 12
      // 4bd: invokeinterface nexus/libs/kyori/adventure/text/SelectorComponent$Builder.pattern (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/SelectorComponent$Builder; 2
      // 4c2: aload 19
      // 4c4: invokeinterface nexus/libs/kyori/adventure/text/SelectorComponent$Builder.separator (Lnexus/libs/kyori/adventure/text/ComponentLike;)Lnexus/libs/kyori/adventure/text/SelectorComponent$Builder; 2
      // 4c9: astore 24
      // 4cb: goto 599
      // 4ce: aload 13
      // 4d0: ifnull 4e2
      // 4d3: invokestatic nexus/libs/kyori/adventure/text/Component.keybind ()Lnexus/libs/kyori/adventure/text/KeybindComponent$Builder;
      // 4d6: aload 13
      // 4d8: invokeinterface nexus/libs/kyori/adventure/text/KeybindComponent$Builder.keybind (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/KeybindComponent$Builder; 2
      // 4dd: astore 24
      // 4df: goto 599
      // 4e2: aload 14
      // 4e4: ifnull 54f
      // 4e7: aload 16
      // 4e9: ifnull 507
      // 4ec: invokestatic nexus/libs/kyori/adventure/text/Component.blockNBT ()Lnexus/libs/kyori/adventure/text/BlockNBTComponent$Builder;
      // 4ef: aload 14
      // 4f1: iload 15
      // 4f3: aload 19
      // 4f5: invokestatic nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.nbt (Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;Ljava/lang/String;ZLnexus/libs/kyori/adventure/text/Component;)Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;
      // 4f8: checkcast nexus/libs/kyori/adventure/text/BlockNBTComponent$Builder
      // 4fb: aload 16
      // 4fd: invokeinterface nexus/libs/kyori/adventure/text/BlockNBTComponent$Builder.pos (Lnexus/libs/kyori/adventure/text/BlockNBTComponent$Pos;)Lnexus/libs/kyori/adventure/text/BlockNBTComponent$Builder; 2
      // 502: astore 24
      // 504: goto 599
      // 507: aload 17
      // 509: ifnull 527
      // 50c: invokestatic nexus/libs/kyori/adventure/text/Component.entityNBT ()Lnexus/libs/kyori/adventure/text/EntityNBTComponent$Builder;
      // 50f: aload 14
      // 511: iload 15
      // 513: aload 19
      // 515: invokestatic nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.nbt (Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;Ljava/lang/String;ZLnexus/libs/kyori/adventure/text/Component;)Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;
      // 518: checkcast nexus/libs/kyori/adventure/text/EntityNBTComponent$Builder
      // 51b: aload 17
      // 51d: invokeinterface nexus/libs/kyori/adventure/text/EntityNBTComponent$Builder.selector (Ljava/lang/String;)Lnexus/libs/kyori/adventure/text/EntityNBTComponent$Builder; 2
      // 522: astore 24
      // 524: goto 599
      // 527: aload 18
      // 529: ifnull 547
      // 52c: invokestatic nexus/libs/kyori/adventure/text/Component.storageNBT ()Lnexus/libs/kyori/adventure/text/StorageNBTComponent$Builder;
      // 52f: aload 14
      // 531: iload 15
      // 533: aload 19
      // 535: invokestatic nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.nbt (Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;Ljava/lang/String;ZLnexus/libs/kyori/adventure/text/Component;)Lnexus/libs/kyori/adventure/text/NBTComponentBuilder;
      // 538: checkcast nexus/libs/kyori/adventure/text/StorageNBTComponent$Builder
      // 53b: aload 18
      // 53d: invokeinterface nexus/libs/kyori/adventure/text/StorageNBTComponent$Builder.storage (Lnexus/libs/kyori/adventure/key/Key;)Lnexus/libs/kyori/adventure/text/StorageNBTComponent$Builder; 2
      // 542: astore 24
      // 544: goto 599
      // 547: aload 1
      // 548: invokevirtual com/google/gson/stream/JsonReader.getPath ()Ljava/lang/String;
      // 54b: invokestatic nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.notSureHowToDeserialize (Ljava/lang/Object;)Lcom/google/gson/JsonParseException;
      // 54e: athrow
      // 54f: aload 21
      // 551: ifnull 573
      // 554: invokestatic nexus/libs/kyori/adventure/text/Component.object ()Lnexus/libs/kyori/adventure/text/ObjectComponent$Builder;
      // 557: aload 20
      // 559: ifnull 561
      // 55c: aload 20
      // 55e: goto 564
      // 561: getstatic nexus/libs/kyori/adventure/text/object/SpriteObjectContents.DEFAULT_ATLAS Lnexus/libs/kyori/adventure/key/Key;
      // 564: aload 21
      // 566: invokestatic nexus/libs/kyori/adventure/text/object/ObjectContents.sprite (Lnexus/libs/kyori/adventure/key/Key;Lnexus/libs/kyori/adventure/key/Key;)Lnexus/libs/kyori/adventure/text/object/SpriteObjectContents;
      // 569: invokeinterface nexus/libs/kyori/adventure/text/ObjectComponent$Builder.contents (Lnexus/libs/kyori/adventure/text/object/ObjectContents;)Lnexus/libs/kyori/adventure/text/ObjectComponent$Builder; 2
      // 56e: astore 24
      // 570: goto 599
      // 573: aload 22
      // 575: ifnull 591
      // 578: iload 23
      // 57a: ifeq 591
      // 57d: invokestatic nexus/libs/kyori/adventure/text/Component.object ()Lnexus/libs/kyori/adventure/text/ObjectComponent$Builder;
      // 580: aload 22
      // 582: invokeinterface nexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents$Builder.build ()Lnexus/libs/kyori/adventure/text/object/PlayerHeadObjectContents; 1
      // 587: invokeinterface nexus/libs/kyori/adventure/text/ObjectComponent$Builder.contents (Lnexus/libs/kyori/adventure/text/object/ObjectContents;)Lnexus/libs/kyori/adventure/text/ObjectComponent$Builder; 2
      // 58c: astore 24
      // 58e: goto 599
      // 591: aload 1
      // 592: invokevirtual com/google/gson/stream/JsonReader.getPath ()Ljava/lang/String;
      // 595: invokestatic nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.notSureHowToDeserialize (Ljava/lang/Object;)Lcom/google/gson/JsonParseException;
      // 598: athrow
      // 599: aload 24
      // 59b: aload 0
      // 59c: getfield nexus/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.gson Lcom/google/gson/Gson;
      // 59f: aload 3
      // 5a0: getstatic nexus/libs/kyori/adventure/text/serializer/gson/SerializerFactory.STYLE_TYPE Ljava/lang/Class;
      // 5a3: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/JsonElement;Ljava/lang/Class;)Ljava/lang/Object;
      // 5a6: checkcast nexus/libs/kyori/adventure/text/format/Style
      // 5a9: invokeinterface nexus/libs/kyori/adventure/text/ComponentBuilder.style (Lnexus/libs/kyori/adventure/text/format/Style;)Lnexus/libs/kyori/adventure/text/ComponentBuilder; 2
      // 5ae: aload 4
      // 5b0: invokeinterface nexus/libs/kyori/adventure/text/ComponentBuilder.append (Ljava/lang/Iterable;)Lnexus/libs/kyori/adventure/text/ComponentBuilder; 2
      // 5b5: pop
      // 5b6: aload 1
      // 5b7: invokevirtual com/google/gson/stream/JsonReader.endObject ()V
      // 5ba: aload 24
      // 5bc: invokeinterface nexus/libs/kyori/adventure/text/ComponentBuilder.build ()Lnexus/libs/kyori/adventure/text/BuildableComponent; 1
      // 5c1: areturn
   }

   private static <C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>> B nbt(B var0, String var1, boolean var2, @Nullable Component var3) {
      return (B)var0.nbtPath(var1).interpret(var2).separator(var3);
   }

   public void write(JsonWriter var1, Component var2) {
      if (var2 instanceof TextComponent && var2.children().isEmpty() && !var2.hasStyling() && this.emitCompactTextComponent) {
         var1.value(((TextComponent)var2).content());
      } else {
         var1.beginObject();
         if (var2.hasStyling()) {
            JsonElement var3 = this.gson.toJsonTree(var2.style(), SerializerFactory.STYLE_TYPE);
            if (var3.isJsonObject()) {
               for (Entry var5 : var3.getAsJsonObject().entrySet()) {
                  var1.name((String)var5.getKey());
                  this.gson.toJson((JsonElement)var5.getValue(), var1);
               }
            }
         }

         if (!var2.children().isEmpty()) {
            var1.name("extra");
            this.gson.toJson(var2.children(), COMPONENT_LIST_TYPE, var1);
         }

         if (var2 instanceof TextComponent) {
            var1.name("text");
            var1.value(((TextComponent)var2).content());
         } else if (var2 instanceof TranslatableComponent) {
            TranslatableComponent var10 = (TranslatableComponent)var2;
            var1.name("translate");
            var1.value(var10.key());
            String var15 = var10.fallback();
            if (var15 != null) {
               var1.name("fallback");
               var1.value(var15);
            }

            if (!var10.arguments().isEmpty()) {
               var1.name("with");
               this.gson.toJson(var10.arguments(), TRANSLATABLE_ARGUMENT_LIST_TYPE, var1);
            }
         } else if (var2 instanceof ScoreComponent) {
            ScoreComponent var11 = (ScoreComponent)var2;
            var1.name("score");
            var1.beginObject();
            var1.name("name");
            var1.value(var11.name());
            var1.name("objective");
            var1.value(var11.objective());
            if (var11.value() != null) {
               var1.name("value");
               var1.value(var11.value());
            }

            var1.endObject();
         } else if (var2 instanceof SelectorComponent) {
            SelectorComponent var12 = (SelectorComponent)var2;
            var1.name("selector");
            var1.value(var12.pattern());
            this.serializeSeparator(var1, var12.separator());
         } else if (var2 instanceof KeybindComponent) {
            var1.name("keybind");
            var1.value(((KeybindComponent)var2).keybind());
         } else if (var2 instanceof NBTComponent) {
            NBTComponent var13 = (NBTComponent)var2;
            var1.name("nbt");
            var1.value(var13.nbtPath());
            var1.name("interpret");
            var1.value(var13.interpret());
            this.serializeSeparator(var1, var13.separator());
            if (var2 instanceof BlockNBTComponent) {
               var1.name("block");
               this.gson.toJson(((BlockNBTComponent)var2).pos(), SerializerFactory.BLOCK_NBT_POS_TYPE, var1);
            } else if (var2 instanceof EntityNBTComponent) {
               var1.name("entity");
               var1.value(((EntityNBTComponent)var2).selector());
            } else {
               if (!(var2 instanceof StorageNBTComponent)) {
                  throw notSureHowToSerialize(var2);
               }

               var1.name("storage");
               this.gson.toJson(((StorageNBTComponent)var2).storage(), SerializerFactory.KEY_TYPE, var1);
            }
         } else {
            if (!(var2 instanceof ObjectComponent)) {
               throw notSureHowToSerialize(var2);
            }

            ObjectComponent var14 = (ObjectComponent)var2;
            ObjectContents var16 = var14.contents();
            if (var16 instanceof SpriteObjectContents) {
               SpriteObjectContents var17 = (SpriteObjectContents)var16;
               if (!var17.atlas().equals(SpriteObjectContents.DEFAULT_ATLAS)) {
                  var1.name("atlas");
                  this.gson.toJson(var17.atlas(), SerializerFactory.KEY_TYPE, var1);
               }

               var1.name("sprite");
               this.gson.toJson(var17.sprite(), SerializerFactory.KEY_TYPE, var1);
            } else {
               if (!(var16 instanceof PlayerHeadObjectContents)) {
                  throw notSureHowToSerialize(var2);
               }

               PlayerHeadObjectContents var18 = (PlayerHeadObjectContents)var16;
               var1.name("hat");
               var1.value(var18.hat());
               String var6 = var18.name();
               UUID var7 = var18.id();
               List var8 = var18.profileProperties();
               Key var9 = var18.texture();
               var1.name("player");
               if (var6 != null && var7 == null && var8.isEmpty() && var9 == null) {
                  var1.value(var6);
               } else {
                  var1.beginObject();
                  if (var6 != null) {
                     var1.name("name");
                     var1.value(var6);
                  }

                  if (var7 != null) {
                     var1.name("id");
                     this.gson.toJson(var7, SerializerFactory.UUID_TYPE, var1);
                  }

                  if (!var8.isEmpty()) {
                     var1.name("properties");
                     this.gson.toJson(var8, PROPERTY_LIST_TYPE, var1);
                  }

                  if (var9 != null) {
                     var1.name("texture");
                     this.gson.toJson(var9, SerializerFactory.KEY_TYPE, var1);
                  }

                  var1.endObject();
               }
            }
         }

         var1.endObject();
      }
   }

   private void serializeSeparator(JsonWriter var1, @Nullable Component var2) {
      if (var2 != null) {
         var1.name("separator");
         this.write(var1, var2);
      }
   }

   static JsonParseException notSureHowToDeserialize(Object var0) {
      return new JsonParseException("Don't know how to turn " + var0 + " into a Component");
   }

   private static IllegalArgumentException notSureHowToSerialize(Component var0) {
      return new IllegalArgumentException("Don't know how to serialize " + var0 + " as a Component");
   }
}
