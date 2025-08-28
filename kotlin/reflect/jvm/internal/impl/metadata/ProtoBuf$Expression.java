package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.a;
import k8.t;
import k8.u;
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

public final class ProtoBuf.Expression extends GeneratedMessageLite implements u {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class ConstantValue extends Enum implements v {
        private static final ConstantValue[] $VALUES;
        public static final enum ConstantValue FALSE;
        public static final enum ConstantValue NULL;
        public static final enum ConstantValue TRUE;
        private static w internalValueMap;
        private final int value;

        static {
            ConstantValue.TRUE = new ConstantValue("TRUE", 0, 0, 0);
            ConstantValue.FALSE = new ConstantValue("FALSE", 1, 1, 1);
            ConstantValue.NULL = new ConstantValue("NULL", 2, 2, 2);
            ConstantValue.$VALUES = new ConstantValue[]{ConstantValue.TRUE, ConstantValue.FALSE, ConstantValue.NULL};
            ConstantValue.internalValueMap = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        private ConstantValue(String s, int v, int v1, int v2) {
            super(s, v);
            this.value = v2;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
        public final int getNumber() {
            return this.value;
        }

        public static ConstantValue valueOf(int v) {
            switch(v) {
                case 0: {
                    return ConstantValue.TRUE;
                }
                case 1: {
                    return ConstantValue.FALSE;
                }
                case 2: {
                    return ConstantValue.NULL;
                }
                default: {
                    return null;
                }
            }
        }

        public static ConstantValue valueOf(String s) {
            return (ConstantValue)Enum.valueOf(ConstantValue.class, s);
        }

        public static ConstantValue[] values() {
            return (ConstantValue[])ConstantValue.$VALUES.clone();
        }
    }

    public static G PARSER;
    private List andArgument_;
    private int bitField0_;
    private ConstantValue constantValue_;
    private static final ProtoBuf.Expression defaultInstance;
    private int flags_;
    private int isInstanceTypeId_;
    private ProtoBuf.Type isInstanceType_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private List orArgument_;
    private final g unknownFields;
    private int valueParameterReference_;

    static {
        ProtoBuf.Expression.PARSER = new t();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.Expression protoBuf$Expression0 = new ProtoBuf.Expression(true);
        ProtoBuf.Expression.defaultInstance = protoBuf$Expression0;
        protoBuf$Expression0.initFields();
    }

    private ProtoBuf.Expression(h h0, k k0) {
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
                            this.flags_ = h0.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 2;
                            this.valueParameterReference_ = h0.readInt32();
                            continue;
                        }
                        case 24: {
                            int v2 = h0.readEnum();
                            ConstantValue protoBuf$Expression$ConstantValue0 = ConstantValue.valueOf(v2);
                            if(protoBuf$Expression$ConstantValue0 == null) {
                                i0.writeRawVarint32(24);
                                i0.writeRawVarint32(v2);
                            }
                            else {
                                this.bitField0_ |= 4;
                                this.constantValue_ = protoBuf$Expression$ConstantValue0;
                            }
                            continue;
                        }
                        case 34: {
                            kotlin.reflect.jvm.internal.impl.metadata.t t0 = (this.bitField0_ & 8) == 8 ? this.isInstanceType_.toBuilder() : null;
                            ProtoBuf.Type protoBuf$Type0 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                            this.isInstanceType_ = protoBuf$Type0;
                            if(t0 != null) {
                                t0.mergeFrom(protoBuf$Type0);
                                this.isInstanceType_ = t0.buildPartial();
                            }
                            this.bitField0_ |= 8;
                            continue;
                        }
                        case 40: {
                            this.bitField0_ |= 16;
                            this.isInstanceTypeId_ = h0.readInt32();
                            continue;
                        }
                        case 50: {
                            if((v & 0x20) != 0x20) {
                                this.andArgument_ = new ArrayList();
                                v |= 0x20;
                            }
                            this.andArgument_.add(h0.readMessage(ProtoBuf.Expression.PARSER, k0));
                            continue;
                        }
                        case 58: {
                            if((v & 0x40) != 0x40) {
                                this.orArgument_ = new ArrayList();
                                v |= 0x40;
                            }
                            this.orArgument_.add(h0.readMessage(ProtoBuf.Expression.PARSER, k0));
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
            if((v & 0x20) == 0x20) {
                this.andArgument_ = Collections.unmodifiableList(this.andArgument_);
            }
            if((v & 0x40) == 0x40) {
                this.orArgument_ = Collections.unmodifiableList(this.orArgument_);
            }
            try {
                i0.flush();
                goto label_66;
            }
            catch(IOException unused_ex) {
                goto label_66;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_66:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 0x20) == 0x20) {
            this.andArgument_ = Collections.unmodifiableList(this.andArgument_);
        }
        if((v & 0x40) == 0x40) {
            this.orArgument_ = Collections.unmodifiableList(this.orArgument_);
        }
        try {
            i0.flush();
            goto label_79;
        }
        catch(IOException unused_ex) {
            goto label_79;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_79:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.Expression(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.Expression(p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public ProtoBuf.Expression(p p0, a a0) {
        this(p0);
    }

    private ProtoBuf.Expression(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public ProtoBuf.Expression getAndArgument(int v) {
        return (ProtoBuf.Expression)this.andArgument_.get(v);
    }

    public int getAndArgumentCount() {
        return this.andArgument_.size();
    }

    public ConstantValue getConstantValue() {
        return this.constantValue_;
    }

    public static ProtoBuf.Expression getDefaultInstance() {
        return ProtoBuf.Expression.defaultInstance;
    }

    public ProtoBuf.Expression getDefaultInstanceForType() {
        return ProtoBuf.Expression.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.u
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getFlags() {
        return this.flags_;
    }

    public ProtoBuf.Type getIsInstanceType() {
        return this.isInstanceType_;
    }

    public int getIsInstanceTypeId() {
        return this.isInstanceTypeId_;
    }

    public ProtoBuf.Expression getOrArgument(int v) {
        return (ProtoBuf.Expression)this.orArgument_.get(v);
    }

    public int getOrArgumentCount() {
        return this.orArgument_.size();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.Expression.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v1 = this.memoizedSerializedSize;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.flags_) : 0;
        if((this.bitField0_ & 2) == 2) {
            v2 += i.computeInt32Size(2, this.valueParameterReference_);
        }
        if((this.bitField0_ & 4) == 4) {
            v2 += i.computeEnumSize(3, this.constantValue_.getNumber());
        }
        if((this.bitField0_ & 8) == 8) {
            v2 += i.computeMessageSize(4, this.isInstanceType_);
        }
        if((this.bitField0_ & 16) == 16) {
            v2 += i.computeInt32Size(5, this.isInstanceTypeId_);
        }
        for(int v3 = 0; v3 < this.andArgument_.size(); ++v3) {
            v2 += i.computeMessageSize(6, ((E)this.andArgument_.get(v3)));
        }
        for(int v = 0; v < this.orArgument_.size(); ++v) {
            v2 += i.computeMessageSize(7, ((E)this.orArgument_.get(v)));
        }
        int v4 = this.unknownFields.size() + v2;
        this.memoizedSerializedSize = v4;
        return v4;
    }

    public int getValueParameterReference() {
        return this.valueParameterReference_;
    }

    public boolean hasConstantValue() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasIsInstanceType() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasIsInstanceTypeId() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasValueParameterReference() {
        return (this.bitField0_ & 2) == 2;
    }

    private void initFields() {
        this.flags_ = 0;
        this.valueParameterReference_ = 0;
        this.constantValue_ = ConstantValue.TRUE;
        this.isInstanceType_ = ProtoBuf.Type.getDefaultInstance();
        this.isInstanceTypeId_ = 0;
        this.andArgument_ = Collections.emptyList();
        this.orArgument_ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.u
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        if(this.hasIsInstanceType() && !this.getIsInstanceType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        for(int v1 = 0; v1 < this.getAndArgumentCount(); ++v1) {
            if(!this.getAndArgument(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        for(int v2 = 0; v2 < this.getOrArgumentCount(); ++v2) {
            if(!this.getOrArgument(v2).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static kotlin.reflect.jvm.internal.impl.metadata.k newBuilder() {
        return new kotlin.reflect.jvm.internal.impl.metadata.k();
    }

    public static kotlin.reflect.jvm.internal.impl.metadata.k newBuilder(ProtoBuf.Expression protoBuf$Expression0) {
        return ProtoBuf.Expression.newBuilder().mergeFrom(protoBuf$Expression0);
    }

    public kotlin.reflect.jvm.internal.impl.metadata.k newBuilderForType() {
        return ProtoBuf.Expression.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public kotlin.reflect.jvm.internal.impl.metadata.k toBuilder() {
        return ProtoBuf.Expression.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(1, this.flags_);
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeInt32(2, this.valueParameterReference_);
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeEnum(3, this.constantValue_.getNumber());
        }
        if((this.bitField0_ & 8) == 8) {
            i0.writeMessage(4, this.isInstanceType_);
        }
        if((this.bitField0_ & 16) == 16) {
            i0.writeInt32(5, this.isInstanceTypeId_);
        }
        for(int v1 = 0; v1 < this.andArgument_.size(); ++v1) {
            i0.writeMessage(6, ((E)this.andArgument_.get(v1)));
        }
        for(int v = 0; v < this.orArgument_.size(); ++v) {
            i0.writeMessage(7, ((E)this.orArgument_.get(v)));
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

