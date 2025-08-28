package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.a;
import k8.c;
import k8.d;
import k8.e;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class ProtoBuf.Annotation extends GeneratedMessageLite implements e {
    public static final class Argument extends GeneratedMessageLite implements d {
        public static final class Value extends GeneratedMessageLite implements c {
            // 部分失败：枚举糖化
            // 枚举按原样呈现，而不是糖化为Java 5枚举。
            public static final class Type extends Enum implements v {
                private static final Type[] $VALUES;
                public static final enum Type ANNOTATION;
                public static final enum Type ARRAY;
                public static final enum Type BOOLEAN;
                public static final enum Type BYTE;
                public static final enum Type CHAR;
                public static final enum Type CLASS;
                public static final enum Type DOUBLE;
                public static final enum Type ENUM;
                public static final enum Type FLOAT;
                public static final enum Type INT;
                public static final enum Type LONG;
                public static final enum Type SHORT;
                public static final enum Type STRING;
                private static w internalValueMap;
                private final int value;

                static {
                    Type.BYTE = new Type("BYTE", 0, 0, 0);
                    Type.CHAR = new Type("CHAR", 1, 1, 1);
                    Type.SHORT = new Type("SHORT", 2, 2, 2);
                    Type.INT = new Type("INT", 3, 3, 3);
                    Type.LONG = new Type("LONG", 4, 4, 4);
                    Type.FLOAT = new Type("FLOAT", 5, 5, 5);
                    Type.DOUBLE = new Type("DOUBLE", 6, 6, 6);
                    Type.BOOLEAN = new Type("BOOLEAN", 7, 7, 7);
                    Type.STRING = new Type("STRING", 8, 8, 8);
                    Type.CLASS = new Type("CLASS", 9, 9, 9);
                    Type.ENUM = new Type("ENUM", 10, 10, 10);
                    Type.ANNOTATION = new Type("ANNOTATION", 11, 11, 11);
                    Type.ARRAY = new Type("ARRAY", 12, 12, 12);
                    Type.$VALUES = new Type[]{Type.BYTE, Type.CHAR, Type.SHORT, Type.INT, Type.LONG, Type.FLOAT, Type.DOUBLE, Type.BOOLEAN, Type.STRING, Type.CLASS, Type.ENUM, Type.ANNOTATION, Type.ARRAY};
                    Type.internalValueMap = new kotlin.reflect.jvm.internal.impl.metadata.e();  // 初始化器: Ljava/lang/Object;-><init>()V
                }

                private Type(String s, int v, int v1, int v2) {
                    super(s, v);
                    this.value = v2;
                }

                @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
                public final int getNumber() {
                    return this.value;
                }

                public static Type valueOf(int v) {
                    switch(v) {
                        case 0: {
                            return Type.BYTE;
                        }
                        case 1: {
                            return Type.CHAR;
                        }
                        case 2: {
                            return Type.SHORT;
                        }
                        case 3: {
                            return Type.INT;
                        }
                        case 4: {
                            return Type.LONG;
                        }
                        case 5: {
                            return Type.FLOAT;
                        }
                        case 6: {
                            return Type.DOUBLE;
                        }
                        case 7: {
                            return Type.BOOLEAN;
                        }
                        case 8: {
                            return Type.STRING;
                        }
                        case 9: {
                            return Type.CLASS;
                        }
                        case 10: {
                            return Type.ENUM;
                        }
                        case 11: {
                            return Type.ANNOTATION;
                        }
                        case 12: {
                            return Type.ARRAY;
                        }
                        default: {
                            return null;
                        }
                    }
                }

                public static Type valueOf(String s) {
                    return (Type)Enum.valueOf(Type.class, s);
                }

                public static Type[] values() {
                    return (Type[])Type.$VALUES.clone();
                }
            }

            public static G PARSER;
            private ProtoBuf.Annotation annotation_;
            private int arrayDimensionCount_;
            private List arrayElement_;
            private int bitField0_;
            private int classId_;
            private static final Value defaultInstance;
            private double doubleValue_;
            private int enumValueId_;
            private int flags_;
            private float floatValue_;
            private long intValue_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private int stringValue_;
            private Type type_;
            private final g unknownFields;

            static {
                Value.PARSER = new kotlin.reflect.jvm.internal.impl.metadata.c();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
                Value protoBuf$Annotation$Argument$Value0 = new Value(true);
                Value.defaultInstance = protoBuf$Annotation$Argument$Value0;
                protoBuf$Annotation$Argument$Value0.initFields();
            }

            private Value(h h0, k k0) {
                super();
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.initFields();
                f f0 = g.newOutput();
                i i0 = i.newInstance(f0, 1);
                int v = 0;
                boolean z = false;
                while(!z) {
                    try {
                        try {
                            int v1 = h0.readTag();
                            switch(v1) {
                                case 0: {
                                    z = true;
                                    continue;
                                }
                                case 8: {
                                    int v2 = h0.readEnum();
                                    Type protoBuf$Annotation$Argument$Value$Type0 = Type.valueOf(v2);
                                    if(protoBuf$Annotation$Argument$Value$Type0 == null) {
                                        i0.writeRawVarint32(8);
                                        i0.writeRawVarint32(v2);
                                    }
                                    else {
                                        this.bitField0_ |= 1;
                                        this.type_ = protoBuf$Annotation$Argument$Value$Type0;
                                    }
                                    continue;
                                }
                                case 16: {
                                    this.bitField0_ |= 2;
                                    this.intValue_ = h0.readSInt64();
                                    continue;
                                }
                                case 29: {
                                    this.bitField0_ |= 4;
                                    this.floatValue_ = h0.readFloat();
                                    continue;
                                }
                                case 33: {
                                    this.bitField0_ |= 8;
                                    this.doubleValue_ = h0.readDouble();
                                    continue;
                                }
                                case 40: {
                                    this.bitField0_ |= 16;
                                    this.stringValue_ = h0.readInt32();
                                    continue;
                                }
                                case 0x30: {
                                    this.bitField0_ |= 0x20;
                                    this.classId_ = h0.readInt32();
                                    continue;
                                }
                                case 56: {
                                    this.bitField0_ |= 0x40;
                                    this.enumValueId_ = h0.readInt32();
                                    continue;
                                }
                                case 66: {
                                    kotlin.reflect.jvm.internal.impl.metadata.f f1 = (this.bitField0_ & 0x80) == 0x80 ? this.annotation_.toBuilder() : null;
                                    ProtoBuf.Annotation protoBuf$Annotation0 = (ProtoBuf.Annotation)h0.readMessage(ProtoBuf.Annotation.PARSER, k0);
                                    this.annotation_ = protoBuf$Annotation0;
                                    if(f1 != null) {
                                        f1.mergeFrom(protoBuf$Annotation0);
                                        this.annotation_ = f1.buildPartial();
                                    }
                                    this.bitField0_ |= 0x80;
                                    continue;
                                }
                                case 74: {
                                    if((v & 0x100) != 0x100) {
                                        this.arrayElement_ = new ArrayList();
                                        v = 0x100;
                                    }
                                    this.arrayElement_.add(h0.readMessage(Value.PARSER, k0));
                                    continue;
                                }
                                case 80: {
                                    this.bitField0_ |= 0x200;
                                    this.flags_ = h0.readInt32();
                                    continue;
                                }
                                case 88: {
                                    this.bitField0_ |= 0x100;
                                    this.arrayDimensionCount_ = h0.readInt32();
                                    continue;
                                }
                                default: {
                                    if(!this.parseUnknownField(h0, i0, k0, v1)) {
                                        z = true;
                                        continue;
                                    }
                                    continue;
                                }
                            }
                        }
                        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                        }
                        catch(IOException iOException0) {
                            throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
                        }
                        throw invalidProtocolBufferException0.setUnfinishedMessage(this);
                    }
                    catch(Throwable throwable0) {
                    }
                    if((v & 0x100) == 0x100) {
                        this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                    }
                    try {
                        i0.flush();
                        goto label_74;
                    }
                    catch(IOException unused_ex) {
                        goto label_74;
                    }
                    catch(Throwable throwable1) {
                    }
                    this.unknownFields = f0.toByteString();
                    throw throwable1;
                label_74:
                    this.unknownFields = f0.toByteString();
                    this.makeExtensionsImmutable();
                    throw throwable0;
                }
                if((v & 0x100) == 0x100) {
                    this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                }
                try {
                    i0.flush();
                    goto label_85;
                }
                catch(IOException unused_ex) {
                    goto label_85;
                }
                catch(Throwable throwable2) {
                }
                this.unknownFields = f0.toByteString();
                throw throwable2;
            label_85:
                this.unknownFields = f0.toByteString();
                this.makeExtensionsImmutable();
            }

            public Value(h h0, k k0, a a0) {
                this(h0, k0);
            }

            private Value(p p0) {
                super(p0);
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = p0.getUnknownFields();
            }

            public Value(p p0, a a0) {
                this(p0);
            }

            private Value(boolean z) {
                super();
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = g.EMPTY;
            }

            public ProtoBuf.Annotation getAnnotation() {
                return this.annotation_;
            }

            public int getArrayDimensionCount() {
                return this.arrayDimensionCount_;
            }

            public Value getArrayElement(int v) {
                return (Value)this.arrayElement_.get(v);
            }

            public int getArrayElementCount() {
                return this.arrayElement_.size();
            }

            public List getArrayElementList() {
                return this.arrayElement_;
            }

            public int getClassId() {
                return this.classId_;
            }

            public static Value getDefaultInstance() {
                return Value.defaultInstance;
            }

            public Value getDefaultInstanceForType() {
                return Value.defaultInstance;
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.c
            public E getDefaultInstanceForType() {
                return this.getDefaultInstanceForType();
            }

            public double getDoubleValue() {
                return this.doubleValue_;
            }

            public int getEnumValueId() {
                return this.enumValueId_;
            }

            public int getFlags() {
                return this.flags_;
            }

            public float getFloatValue() {
                return this.floatValue_;
            }

            public long getIntValue() {
                return this.intValue_;
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
            public G getParserForType() {
                return Value.PARSER;
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
            public int getSerializedSize() {
                int v1 = this.memoizedSerializedSize;
                if(v1 != -1) {
                    return v1;
                }
                int v2 = (this.bitField0_ & 1) == 1 ? i.computeEnumSize(1, this.type_.getNumber()) : 0;
                if((this.bitField0_ & 2) == 2) {
                    v2 += i.computeSInt64Size(2, this.intValue_);
                }
                if((this.bitField0_ & 4) == 4) {
                    v2 += i.computeFloatSize(3, this.floatValue_);
                }
                if((this.bitField0_ & 8) == 8) {
                    v2 += i.computeDoubleSize(4, this.doubleValue_);
                }
                if((this.bitField0_ & 16) == 16) {
                    v2 += i.computeInt32Size(5, this.stringValue_);
                }
                if((this.bitField0_ & 0x20) == 0x20) {
                    v2 += i.computeInt32Size(6, this.classId_);
                }
                if((this.bitField0_ & 0x40) == 0x40) {
                    v2 += i.computeInt32Size(7, this.enumValueId_);
                }
                if((this.bitField0_ & 0x80) == 0x80) {
                    v2 += i.computeMessageSize(8, this.annotation_);
                }
                for(int v = 0; v < this.arrayElement_.size(); ++v) {
                    v2 += i.computeMessageSize(9, ((E)this.arrayElement_.get(v)));
                }
                if((this.bitField0_ & 0x200) == 0x200) {
                    v2 += i.computeInt32Size(10, this.flags_);
                }
                if((this.bitField0_ & 0x100) == 0x100) {
                    v2 += i.computeInt32Size(11, this.arrayDimensionCount_);
                }
                int v3 = this.unknownFields.size() + v2;
                this.memoizedSerializedSize = v3;
                return v3;
            }

            public int getStringValue() {
                return this.stringValue_;
            }

            public Type getType() {
                return this.type_;
            }

            public boolean hasAnnotation() {
                return (this.bitField0_ & 0x80) == 0x80;
            }

            public boolean hasArrayDimensionCount() {
                return (this.bitField0_ & 0x100) == 0x100;
            }

            public boolean hasClassId() {
                return (this.bitField0_ & 0x20) == 0x20;
            }

            public boolean hasDoubleValue() {
                return (this.bitField0_ & 8) == 8;
            }

            public boolean hasEnumValueId() {
                return (this.bitField0_ & 0x40) == 0x40;
            }

            public boolean hasFlags() {
                return (this.bitField0_ & 0x200) == 0x200;
            }

            public boolean hasFloatValue() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasIntValue() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasStringValue() {
                return (this.bitField0_ & 16) == 16;
            }

            public boolean hasType() {
                return (this.bitField0_ & 1) == 1;
            }

            private void initFields() {
                this.type_ = Type.BYTE;
                this.intValue_ = 0L;
                this.floatValue_ = 0.0f;
                this.doubleValue_ = 0.0;
                this.stringValue_ = 0;
                this.classId_ = 0;
                this.enumValueId_ = 0;
                this.annotation_ = ProtoBuf.Annotation.getDefaultInstance();
                this.arrayElement_ = Collections.emptyList();
                this.arrayDimensionCount_ = 0;
                this.flags_ = 0;
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.c
            public final boolean isInitialized() {
                int v = this.memoizedIsInitialized;
                if(v == 1) {
                    return true;
                }
                if(v == 0) {
                    return false;
                }
                if(this.hasAnnotation() && !this.getAnnotation().isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
                for(int v1 = 0; v1 < this.getArrayElementCount(); ++v1) {
                    if(!this.getArrayElement(v1).isInitialized()) {
                        this.memoizedIsInitialized = 0;
                        return false;
                    }
                }
                this.memoizedIsInitialized = 1;
                return true;
            }

            public static kotlin.reflect.jvm.internal.impl.metadata.d newBuilder() {
                return new kotlin.reflect.jvm.internal.impl.metadata.d();
            }

            public static kotlin.reflect.jvm.internal.impl.metadata.d newBuilder(Value protoBuf$Annotation$Argument$Value0) {
                return Value.newBuilder().mergeFrom(protoBuf$Annotation$Argument$Value0);
            }

            public kotlin.reflect.jvm.internal.impl.metadata.d newBuilderForType() {
                return Value.newBuilder();
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
            public D newBuilderForType() {
                return this.newBuilderForType();
            }

            public kotlin.reflect.jvm.internal.impl.metadata.d toBuilder() {
                return Value.newBuilder(this);
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
            public D toBuilder() {
                return this.toBuilder();
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
            public void writeTo(i i0) {
                this.getSerializedSize();
                if((this.bitField0_ & 1) == 1) {
                    i0.writeEnum(1, this.type_.getNumber());
                }
                if((this.bitField0_ & 2) == 2) {
                    i0.writeSInt64(2, this.intValue_);
                }
                if((this.bitField0_ & 4) == 4) {
                    i0.writeFloat(3, this.floatValue_);
                }
                if((this.bitField0_ & 8) == 8) {
                    i0.writeDouble(4, this.doubleValue_);
                }
                if((this.bitField0_ & 16) == 16) {
                    i0.writeInt32(5, this.stringValue_);
                }
                if((this.bitField0_ & 0x20) == 0x20) {
                    i0.writeInt32(6, this.classId_);
                }
                if((this.bitField0_ & 0x40) == 0x40) {
                    i0.writeInt32(7, this.enumValueId_);
                }
                if((this.bitField0_ & 0x80) == 0x80) {
                    i0.writeMessage(8, this.annotation_);
                }
                for(int v = 0; v < this.arrayElement_.size(); ++v) {
                    i0.writeMessage(9, ((E)this.arrayElement_.get(v)));
                }
                if((this.bitField0_ & 0x200) == 0x200) {
                    i0.writeInt32(10, this.flags_);
                }
                if((this.bitField0_ & 0x100) == 0x100) {
                    i0.writeInt32(11, this.arrayDimensionCount_);
                }
                i0.writeRawBytes(this.unknownFields);
            }
        }

        public static G PARSER;
        private int bitField0_;
        private static final Argument defaultInstance;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int nameId_;
        private final g unknownFields;
        private Value value_;

        static {
            Argument.PARSER = new kotlin.reflect.jvm.internal.impl.metadata.a();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
            Argument protoBuf$Annotation$Argument0 = new Argument(true);
            Argument.defaultInstance = protoBuf$Annotation$Argument0;
            protoBuf$Annotation$Argument0.initFields();
        }

        private Argument(h h0, k k0) {
            super();
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.initFields();
            f f0 = g.newOutput();
            i i0 = i.newInstance(f0, 1);
            boolean z = false;
            while(!z) {
                try {
                    try {
                        int v = h0.readTag();
                        switch(v) {
                            case 0: {
                                z = true;
                                continue;
                            }
                            case 8: {
                                this.bitField0_ |= 1;
                                this.nameId_ = h0.readInt32();
                                continue;
                            }
                            case 18: {
                                kotlin.reflect.jvm.internal.impl.metadata.d d0 = (this.bitField0_ & 2) == 2 ? this.value_.toBuilder() : null;
                                Value protoBuf$Annotation$Argument$Value0 = (Value)h0.readMessage(Value.PARSER, k0);
                                this.value_ = protoBuf$Annotation$Argument$Value0;
                                if(d0 != null) {
                                    d0.mergeFrom(protoBuf$Annotation$Argument$Value0);
                                    this.value_ = d0.buildPartial();
                                }
                                break;
                            }
                            default: {
                                if(!this.parseUnknownField(h0, i0, k0, v)) {
                                    z = true;
                                    continue;
                                }
                                continue;
                            }
                        }
                        this.bitField0_ |= 2;
                        continue;
                    }
                    catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                    }
                    catch(IOException iOException0) {
                        throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
                    }
                    throw invalidProtocolBufferException0.setUnfinishedMessage(this);
                }
                catch(Throwable throwable0) {
                }
                try {
                    i0.flush();
                    goto label_36;
                }
                catch(IOException unused_ex) {
                    goto label_36;
                }
                catch(Throwable throwable1) {
                }
                this.unknownFields = f0.toByteString();
                throw throwable1;
            label_36:
                this.unknownFields = f0.toByteString();
                this.makeExtensionsImmutable();
                throw throwable0;
            }
            try {
                i0.flush();
                goto label_44;
            }
            catch(IOException unused_ex) {
                goto label_44;
            }
            catch(Throwable throwable2) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable2;
        label_44:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
        }

        public Argument(h h0, k k0, a a0) {
            this(h0, k0);
        }

        private Argument(p p0) {
            super(p0);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = p0.getUnknownFields();
        }

        public Argument(p p0, a a0) {
            this(p0);
        }

        private Argument(boolean z) {
            super();
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = g.EMPTY;
        }

        public static Argument getDefaultInstance() {
            return Argument.defaultInstance;
        }

        public Argument getDefaultInstanceForType() {
            return Argument.defaultInstance;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.d
        public E getDefaultInstanceForType() {
            return this.getDefaultInstanceForType();
        }

        public int getNameId() {
            return this.nameId_;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public G getParserForType() {
            return Argument.PARSER;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public int getSerializedSize() {
            int v = this.memoizedSerializedSize;
            if(v != -1) {
                return v;
            }
            int v1 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.nameId_) : 0;
            if((this.bitField0_ & 2) == 2) {
                v1 += i.computeMessageSize(2, this.value_);
            }
            int v2 = this.unknownFields.size() + v1;
            this.memoizedSerializedSize = v2;
            return v2;
        }

        public Value getValue() {
            return this.value_;
        }

        public boolean hasNameId() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasValue() {
            return (this.bitField0_ & 2) == 2;
        }

        private void initFields() {
            this.nameId_ = 0;
            this.value_ = Value.getDefaultInstance();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.d
        public final boolean isInitialized() {
            int v = this.memoizedIsInitialized;
            if(v == 1) {
                return true;
            }
            if(v == 0) {
                return false;
            }
            if(!this.hasNameId()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if(!this.hasValue()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if(!this.getValue().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }

        public static b newBuilder() {
            return new b();
        }

        public static b newBuilder(Argument protoBuf$Annotation$Argument0) {
            return Argument.newBuilder().mergeFrom(protoBuf$Annotation$Argument0);
        }

        public b newBuilderForType() {
            return Argument.newBuilder();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public D newBuilderForType() {
            return this.newBuilderForType();
        }

        public b toBuilder() {
            return Argument.newBuilder(this);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public D toBuilder() {
            return this.toBuilder();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public void writeTo(i i0) {
            this.getSerializedSize();
            if((this.bitField0_ & 1) == 1) {
                i0.writeInt32(1, this.nameId_);
            }
            if((this.bitField0_ & 2) == 2) {
                i0.writeMessage(2, this.value_);
            }
            i0.writeRawBytes(this.unknownFields);
        }
    }

    public static G PARSER;
    private List argument_;
    private int bitField0_;
    private static final ProtoBuf.Annotation defaultInstance;
    private int id_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private final g unknownFields;

    static {
        ProtoBuf.Annotation.PARSER = new k8.b();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.Annotation protoBuf$Annotation0 = new ProtoBuf.Annotation(true);
        ProtoBuf.Annotation.defaultInstance = protoBuf$Annotation0;
        protoBuf$Annotation0.initFields();
    }

    private ProtoBuf.Annotation(h h0, k k0) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = g.newOutput();
        i i0 = i.newInstance(f0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                try {
                    int v1 = h0.readTag();
                    switch(v1) {
                        case 0: {
                            z = true;
                            continue;
                        }
                        case 8: {
                            this.bitField0_ |= 1;
                            this.id_ = h0.readInt32();
                            continue;
                        }
                        case 18: {
                            if((v & 2) != 2) {
                                this.argument_ = new ArrayList();
                                v = 2;
                            }
                            break;
                        }
                        default: {
                            if(!this.parseUnknownField(h0, i0, k0, v1)) {
                                z = true;
                                continue;
                            }
                            continue;
                        }
                    }
                    this.argument_.add(h0.readMessage(Argument.PARSER, k0));
                    continue;
                }
                catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                }
                catch(IOException iOException0) {
                    throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
                }
                throw invalidProtocolBufferException0.setUnfinishedMessage(this);
            }
            catch(Throwable throwable0) {
            }
            if((v & 2) == 2) {
                this.argument_ = Collections.unmodifiableList(this.argument_);
            }
            try {
                i0.flush();
                goto label_36;
            }
            catch(IOException unused_ex) {
                goto label_36;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_36:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 2) == 2) {
            this.argument_ = Collections.unmodifiableList(this.argument_);
        }
        try {
            i0.flush();
            goto label_46;
        }
        catch(IOException unused_ex) {
            goto label_46;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_46:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.Annotation(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.Annotation(p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public ProtoBuf.Annotation(p p0, a a0) {
        this(p0);
    }

    private ProtoBuf.Annotation(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public Argument getArgument(int v) {
        return (Argument)this.argument_.get(v);
    }

    public int getArgumentCount() {
        return this.argument_.size();
    }

    public List getArgumentList() {
        return this.argument_;
    }

    public static ProtoBuf.Annotation getDefaultInstance() {
        return ProtoBuf.Annotation.defaultInstance;
    }

    public ProtoBuf.Annotation getDefaultInstanceForType() {
        return ProtoBuf.Annotation.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.e
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getId() {
        return this.id_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.Annotation.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v1 = this.memoizedSerializedSize;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.id_) : 0;
        for(int v = 0; v < this.argument_.size(); ++v) {
            v2 += i.computeMessageSize(2, ((E)this.argument_.get(v)));
        }
        int v3 = this.unknownFields.size() + v2;
        this.memoizedSerializedSize = v3;
        return v3;
    }

    public boolean hasId() {
        return (this.bitField0_ & 1) == 1;
    }

    private void initFields() {
        this.id_ = 0;
        this.argument_ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.e
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        if(!this.hasId()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        for(int v1 = 0; v1 < this.getArgumentCount(); ++v1) {
            if(!this.getArgument(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static kotlin.reflect.jvm.internal.impl.metadata.f newBuilder() {
        return new kotlin.reflect.jvm.internal.impl.metadata.f();
    }

    public static kotlin.reflect.jvm.internal.impl.metadata.f newBuilder(ProtoBuf.Annotation protoBuf$Annotation0) {
        return ProtoBuf.Annotation.newBuilder().mergeFrom(protoBuf$Annotation0);
    }

    public kotlin.reflect.jvm.internal.impl.metadata.f newBuilderForType() {
        return ProtoBuf.Annotation.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public kotlin.reflect.jvm.internal.impl.metadata.f toBuilder() {
        return ProtoBuf.Annotation.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(1, this.id_);
        }
        for(int v = 0; v < this.argument_.size(); ++v) {
            i0.writeMessage(2, ((E)this.argument_.get(v)));
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

