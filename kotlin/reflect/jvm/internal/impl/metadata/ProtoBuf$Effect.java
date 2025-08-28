package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.a;
import k8.o;
import k8.p;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class ProtoBuf.Effect extends GeneratedMessageLite implements p {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class EffectType extends Enum implements v {
        private static final EffectType[] $VALUES;
        public static final enum EffectType CALLS;
        public static final enum EffectType RETURNS_CONSTANT;
        public static final enum EffectType RETURNS_NOT_NULL;
        private static w internalValueMap;
        private final int value;

        static {
            EffectType.RETURNS_CONSTANT = new EffectType("RETURNS_CONSTANT", 0, 0, 0);
            EffectType.CALLS = new EffectType("CALLS", 1, 1, 1);
            EffectType.RETURNS_NOT_NULL = new EffectType("RETURNS_NOT_NULL", 2, 2, 2);
            EffectType.$VALUES = new EffectType[]{EffectType.RETURNS_CONSTANT, EffectType.CALLS, EffectType.RETURNS_NOT_NULL};
            EffectType.internalValueMap = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        private EffectType(String s, int v, int v1, int v2) {
            super(s, v);
            this.value = v2;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
        public final int getNumber() {
            return this.value;
        }

        public static EffectType valueOf(int v) {
            switch(v) {
                case 0: {
                    return EffectType.RETURNS_CONSTANT;
                }
                case 1: {
                    return EffectType.CALLS;
                }
                case 2: {
                    return EffectType.RETURNS_NOT_NULL;
                }
                default: {
                    return null;
                }
            }
        }

        public static EffectType valueOf(String s) {
            return (EffectType)Enum.valueOf(EffectType.class, s);
        }

        public static EffectType[] values() {
            return (EffectType[])EffectType.$VALUES.clone();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class InvocationKind extends Enum implements v {
        private static final InvocationKind[] $VALUES;
        public static final enum InvocationKind AT_LEAST_ONCE;
        public static final enum InvocationKind AT_MOST_ONCE;
        public static final enum InvocationKind EXACTLY_ONCE;
        private static w internalValueMap;
        private final int value;

        static {
            InvocationKind.AT_MOST_ONCE = new InvocationKind("AT_MOST_ONCE", 0, 0, 0);
            InvocationKind.EXACTLY_ONCE = new InvocationKind("EXACTLY_ONCE", 1, 1, 1);
            InvocationKind.AT_LEAST_ONCE = new InvocationKind("AT_LEAST_ONCE", 2, 2, 2);
            InvocationKind.$VALUES = new InvocationKind[]{InvocationKind.AT_MOST_ONCE, InvocationKind.EXACTLY_ONCE, InvocationKind.AT_LEAST_ONCE};
            InvocationKind.internalValueMap = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        private InvocationKind(String s, int v, int v1, int v2) {
            super(s, v);
            this.value = v2;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
        public final int getNumber() {
            return this.value;
        }

        public static InvocationKind valueOf(int v) {
            switch(v) {
                case 0: {
                    return InvocationKind.AT_MOST_ONCE;
                }
                case 1: {
                    return InvocationKind.EXACTLY_ONCE;
                }
                case 2: {
                    return InvocationKind.AT_LEAST_ONCE;
                }
                default: {
                    return null;
                }
            }
        }

        public static InvocationKind valueOf(String s) {
            return (InvocationKind)Enum.valueOf(InvocationKind.class, s);
        }

        public static InvocationKind[] values() {
            return (InvocationKind[])InvocationKind.$VALUES.clone();
        }
    }

    public static G PARSER;
    private int bitField0_;
    private ProtoBuf.Expression conclusionOfConditionalEffect_;
    private static final ProtoBuf.Effect defaultInstance;
    private List effectConstructorArgument_;
    private EffectType effectType_;
    private InvocationKind kind_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private final g unknownFields;

    static {
        ProtoBuf.Effect.PARSER = new o();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.Effect protoBuf$Effect0 = new ProtoBuf.Effect(true);
        ProtoBuf.Effect.defaultInstance = protoBuf$Effect0;
        protoBuf$Effect0.initFields();
    }

    private ProtoBuf.Effect(h h0, k k0) {
        super();
        EffectType protoBuf$Effect$EffectType0;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = g.newOutput();
        kotlin.reflect.jvm.internal.impl.protobuf.i i0 = kotlin.reflect.jvm.internal.impl.protobuf.i.newInstance(f0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                int v1 = h0.readTag();
                switch(v1) {
                    case 0: {
                        z = true;
                        break;
                    }
                    case 8: {
                        int v3 = h0.readEnum();
                        protoBuf$Effect$EffectType0 = EffectType.valueOf(v3);
                        if(protoBuf$Effect$EffectType0 == null) {
                            i0.writeRawVarint32(8);
                            i0.writeRawVarint32(v3);
                        }
                        else {
                            this.bitField0_ |= 1;
                            this.effectType_ = protoBuf$Effect$EffectType0;
                            continue;
                        }
                        break;
                    }
                    case 18: {
                        if((v & 2) != 2) {
                            this.effectConstructorArgument_ = new ArrayList();
                            v = 2;
                        }
                        this.effectConstructorArgument_.add(h0.readMessage(ProtoBuf.Expression.PARSER, k0));
                        break;
                    }
                    case 26: {
                        kotlin.reflect.jvm.internal.impl.metadata.k k1 = (this.bitField0_ & 2) == 2 ? this.conclusionOfConditionalEffect_.toBuilder() : null;
                        ProtoBuf.Expression protoBuf$Expression0 = (ProtoBuf.Expression)h0.readMessage(ProtoBuf.Expression.PARSER, k0);
                        this.conclusionOfConditionalEffect_ = protoBuf$Expression0;
                        if(k1 != null) {
                            k1.mergeFrom(protoBuf$Expression0);
                            this.conclusionOfConditionalEffect_ = k1.buildPartial();
                        }
                        this.bitField0_ |= 2;
                        break;
                    }
                    case 0x20: {
                        int v2 = h0.readEnum();
                        InvocationKind protoBuf$Effect$InvocationKind0 = InvocationKind.valueOf(v2);
                        if(protoBuf$Effect$InvocationKind0 == null) {
                            i0.writeRawVarint32(0x20);
                            i0.writeRawVarint32(v2);
                        }
                        else {
                            this.bitField0_ |= 4;
                            this.kind_ = protoBuf$Effect$InvocationKind0;
                        }
                        break;
                    }
                    default: {
                        if(!this.parseUnknownField(h0, i0, k0, v1)) {
                            z = true;
                            break;
                        }
                    }
                }
                continue;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                throw invalidProtocolBufferException0.setUnfinishedMessage(this);
            }
            catch(IOException iOException0) {
                throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
            }
            catch(Throwable throwable0) {
            }
            if((v & 2) == 2) {
                this.effectConstructorArgument_ = Collections.unmodifiableList(this.effectConstructorArgument_);
            }
            try {
                i0.flush();
                goto label_60;
            }
            catch(IOException unused_ex) {
                goto label_60;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_60:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 2) == 2) {
            this.effectConstructorArgument_ = Collections.unmodifiableList(this.effectConstructorArgument_);
        }
        try {
            i0.flush();
            goto label_70;
        }
        catch(IOException unused_ex) {
            goto label_70;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_70:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.Effect(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.Effect(kotlin.reflect.jvm.internal.impl.protobuf.p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public ProtoBuf.Effect(kotlin.reflect.jvm.internal.impl.protobuf.p p0, a a0) {
        this(p0);
    }

    private ProtoBuf.Effect(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public ProtoBuf.Expression getConclusionOfConditionalEffect() {
        return this.conclusionOfConditionalEffect_;
    }

    public static ProtoBuf.Effect getDefaultInstance() {
        return ProtoBuf.Effect.defaultInstance;
    }

    public ProtoBuf.Effect getDefaultInstanceForType() {
        return ProtoBuf.Effect.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.p
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Expression getEffectConstructorArgument(int v) {
        return (ProtoBuf.Expression)this.effectConstructorArgument_.get(v);
    }

    public int getEffectConstructorArgumentCount() {
        return this.effectConstructorArgument_.size();
    }

    public EffectType getEffectType() {
        return this.effectType_;
    }

    public InvocationKind getKind() {
        return this.kind_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.Effect.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v1 = this.memoizedSerializedSize;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.bitField0_ & 1) == 1 ? kotlin.reflect.jvm.internal.impl.protobuf.i.computeEnumSize(1, this.effectType_.getNumber()) : 0;
        for(int v = 0; v < this.effectConstructorArgument_.size(); ++v) {
            v2 += kotlin.reflect.jvm.internal.impl.protobuf.i.computeMessageSize(2, ((E)this.effectConstructorArgument_.get(v)));
        }
        if((this.bitField0_ & 2) == 2) {
            v2 += kotlin.reflect.jvm.internal.impl.protobuf.i.computeMessageSize(3, this.conclusionOfConditionalEffect_);
        }
        if((this.bitField0_ & 4) == 4) {
            v2 += kotlin.reflect.jvm.internal.impl.protobuf.i.computeEnumSize(4, this.kind_.getNumber());
        }
        int v3 = this.unknownFields.size() + v2;
        this.memoizedSerializedSize = v3;
        return v3;
    }

    public boolean hasConclusionOfConditionalEffect() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasEffectType() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasKind() {
        return (this.bitField0_ & 4) == 4;
    }

    private void initFields() {
        this.effectType_ = EffectType.RETURNS_CONSTANT;
        this.effectConstructorArgument_ = Collections.emptyList();
        this.conclusionOfConditionalEffect_ = ProtoBuf.Expression.getDefaultInstance();
        this.kind_ = InvocationKind.AT_MOST_ONCE;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.p
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        for(int v1 = 0; v1 < this.getEffectConstructorArgumentCount(); ++v1) {
            if(!this.getEffectConstructorArgument(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        if(this.hasConclusionOfConditionalEffect() && !this.getConclusionOfConditionalEffect().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static kotlin.reflect.jvm.internal.impl.metadata.h newBuilder() {
        return new kotlin.reflect.jvm.internal.impl.metadata.h();
    }

    public static kotlin.reflect.jvm.internal.impl.metadata.h newBuilder(ProtoBuf.Effect protoBuf$Effect0) {
        return ProtoBuf.Effect.newBuilder().mergeFrom(protoBuf$Effect0);
    }

    public kotlin.reflect.jvm.internal.impl.metadata.h newBuilderForType() {
        return ProtoBuf.Effect.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public kotlin.reflect.jvm.internal.impl.metadata.h toBuilder() {
        return ProtoBuf.Effect.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(kotlin.reflect.jvm.internal.impl.protobuf.i i0) {
        this.getSerializedSize();
        if((this.bitField0_ & 1) == 1) {
            i0.writeEnum(1, this.effectType_.getNumber());
        }
        for(int v = 0; v < this.effectConstructorArgument_.size(); ++v) {
            i0.writeMessage(2, ((E)this.effectConstructorArgument_.get(v)));
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeMessage(3, this.conclusionOfConditionalEffect_);
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeEnum(4, this.kind_.getNumber());
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

