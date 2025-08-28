package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.W;
import k8.X;
import k8.a;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class ProtoBuf.TypeParameter extends ExtendableMessage implements X {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class Variance extends Enum implements v {
        private static final Variance[] $VALUES;
        public static final enum Variance IN;
        public static final enum Variance INV;
        public static final enum Variance OUT;
        private static w internalValueMap;
        private final int value;

        static {
            Variance.IN = new Variance("IN", 0, 0, 0);
            Variance.OUT = new Variance("OUT", 1, 1, 1);
            Variance.INV = new Variance("INV", 2, 2, 2);
            Variance.$VALUES = new Variance[]{Variance.IN, Variance.OUT, Variance.INV};
            Variance.internalValueMap = new kotlin.reflect.jvm.internal.impl.metadata.v();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        private Variance(String s, int v, int v1, int v2) {
            super(s, v);
            this.value = v2;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
        public final int getNumber() {
            return this.value;
        }

        public static Variance valueOf(int v) {
            switch(v) {
                case 0: {
                    return Variance.IN;
                }
                case 1: {
                    return Variance.OUT;
                }
                case 2: {
                    return Variance.INV;
                }
                default: {
                    return null;
                }
            }
        }

        public static Variance valueOf(String s) {
            return (Variance)Enum.valueOf(Variance.class, s);
        }

        public static Variance[] values() {
            return (Variance[])Variance.$VALUES.clone();
        }
    }

    public static G PARSER;
    private int bitField0_;
    private static final ProtoBuf.TypeParameter defaultInstance;
    private int id_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private boolean reified_;
    private final g unknownFields;
    private int upperBoundIdMemoizedSerializedSize;
    private List upperBoundId_;
    private List upperBound_;
    private Variance variance_;

    static {
        ProtoBuf.TypeParameter.PARSER = new W();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.TypeParameter protoBuf$TypeParameter0 = new ProtoBuf.TypeParameter(true);
        ProtoBuf.TypeParameter.defaultInstance = protoBuf$TypeParameter0;
        protoBuf$TypeParameter0.initFields();
    }

    private ProtoBuf.TypeParameter(h h0, k k0) {
        super();
        this.upperBoundIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = g.newOutput();
        i i0 = i.newInstance(f0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                int v1 = h0.readTag();
                if(v1 != 0) {
                    switch(v1) {
                        case 8: {
                            this.bitField0_ |= 1;
                            this.id_ = h0.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 2;
                            this.name_ = h0.readInt32();
                            continue;
                        }
                        case 24: {
                            this.bitField0_ |= 4;
                            this.reified_ = h0.readBool();
                            continue;
                        }
                        case 0x20: {
                            int v2 = h0.readEnum();
                            Variance protoBuf$TypeParameter$Variance0 = Variance.valueOf(v2);
                            if(protoBuf$TypeParameter$Variance0 == null) {
                                i0.writeRawVarint32(0x20);
                                i0.writeRawVarint32(v2);
                            }
                            else {
                                this.bitField0_ |= 8;
                                this.variance_ = protoBuf$TypeParameter$Variance0;
                            }
                            continue;
                        }
                        case 42: {
                            if((v & 16) != 16) {
                                this.upperBound_ = new ArrayList();
                                v |= 16;
                            }
                            this.upperBound_.add(h0.readMessage(ProtoBuf.Type.PARSER, k0));
                            continue;
                        }
                        case 0x30: {
                            if((v & 0x20) != 0x20) {
                                this.upperBoundId_ = new ArrayList();
                                v |= 0x20;
                            }
                            this.upperBoundId_.add(h0.readInt32());
                            continue;
                        }
                        case 50: {
                            int v3 = h0.pushLimit(h0.readRawVarint32());
                            if((v & 0x20) != 0x20 && h0.getBytesUntilLimit() > 0) {
                                this.upperBoundId_ = new ArrayList();
                                v |= 0x20;
                            }
                            while(h0.getBytesUntilLimit() > 0) {
                                this.upperBoundId_.add(h0.readInt32());
                            }
                            h0.popLimit(v3);
                            continue;
                        }
                        default: {
                            if(this.parseUnknownField(h0, i0, k0, v1)) {
                                continue;
                            }
                        }
                    }
                }
                try {
                    try {
                        z = true;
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
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                throw invalidProtocolBufferException0.setUnfinishedMessage(this);
            }
            catch(IOException iOException0) {
                throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
            }
            catch(Throwable throwable0) {
            }
            if((v & 16) == 16) {
                this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
            }
            if((v & 0x20) == 0x20) {
                this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
            }
            try {
                i0.flush();
                goto label_77;
            }
            catch(IOException unused_ex) {
                goto label_77;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_77:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 16) == 16) {
            this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
        }
        if((v & 0x20) == 0x20) {
            this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
        }
        try {
            i0.flush();
            goto label_89;
        }
        catch(IOException unused_ex) {
            goto label_89;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_89:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.TypeParameter(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.TypeParameter(q q0) {
        super(q0);
        this.upperBoundIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.TypeParameter(q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.TypeParameter(boolean z) {
        super();
        this.upperBoundIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static ProtoBuf.TypeParameter getDefaultInstance() {
        return ProtoBuf.TypeParameter.defaultInstance;
    }

    public ProtoBuf.TypeParameter getDefaultInstanceForType() {
        return ProtoBuf.TypeParameter.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.X
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getId() {
        return this.id_;
    }

    public int getName() {
        return this.name_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.TypeParameter.PARSER;
    }

    public boolean getReified() {
        return this.reified_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public int getSerializedSize() {
        int v1 = this.memoizedSerializedSize;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.id_) : 0;
        if((this.bitField0_ & 2) == 2) {
            v2 += i.computeInt32Size(2, this.name_);
        }
        if((this.bitField0_ & 4) == 4) {
            v2 += i.computeBoolSize(3, this.reified_);
        }
        if((this.bitField0_ & 8) == 8) {
            v2 += i.computeEnumSize(4, this.variance_.getNumber());
        }
        for(int v3 = 0; v3 < this.upperBound_.size(); ++v3) {
            v2 += i.computeMessageSize(5, ((E)this.upperBound_.get(v3)));
        }
        int v4 = 0;
        for(int v = 0; v < this.upperBoundId_.size(); ++v) {
            v4 += i.computeInt32SizeNoTag(((int)(((Integer)this.upperBoundId_.get(v)))));
        }
        this.upperBoundIdMemoizedSerializedSize = v4;
        int v5 = this.extensionsSerializedSize();
        int v6 = this.unknownFields.size() + (v5 + (this.getUpperBoundIdList().isEmpty() ? v2 + v4 : v2 + v4 + 1 + i.computeInt32SizeNoTag(v4)));
        this.memoizedSerializedSize = v6;
        return v6;
    }

    public ProtoBuf.Type getUpperBound(int v) {
        return (ProtoBuf.Type)this.upperBound_.get(v);
    }

    public int getUpperBoundCount() {
        return this.upperBound_.size();
    }

    public List getUpperBoundIdList() {
        return this.upperBoundId_;
    }

    public List getUpperBoundList() {
        return this.upperBound_;
    }

    public Variance getVariance() {
        return this.variance_;
    }

    public boolean hasId() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasName() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasReified() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasVariance() {
        return (this.bitField0_ & 8) == 8;
    }

    private void initFields() {
        this.id_ = 0;
        this.name_ = 0;
        this.reified_ = false;
        this.variance_ = Variance.INV;
        this.upperBound_ = Collections.emptyList();
        this.upperBoundId_ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.X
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
        if(!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        for(int v1 = 0; v1 < this.getUpperBoundCount(); ++v1) {
            if(!this.getUpperBound(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        if(!this.extensionsAreInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static u newBuilder() {
        return new u();
    }

    public static u newBuilder(ProtoBuf.TypeParameter protoBuf$TypeParameter0) {
        return ProtoBuf.TypeParameter.newBuilder().mergeFrom(protoBuf$TypeParameter0);
    }

    public u newBuilderForType() {
        return ProtoBuf.TypeParameter.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public u toBuilder() {
        return ProtoBuf.TypeParameter.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public void writeTo(i i0) {
        this.getSerializedSize();
        r r0 = this.newExtensionWriter();
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(1, this.id_);
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeInt32(2, this.name_);
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeBool(3, this.reified_);
        }
        if((this.bitField0_ & 8) == 8) {
            i0.writeEnum(4, this.variance_.getNumber());
        }
        for(int v1 = 0; v1 < this.upperBound_.size(); ++v1) {
            i0.writeMessage(5, ((E)this.upperBound_.get(v1)));
        }
        if(this.getUpperBoundIdList().size() > 0) {
            i0.writeRawVarint32(50);
            i0.writeRawVarint32(this.upperBoundIdMemoizedSerializedSize);
        }
        for(int v = 0; v < this.upperBoundId_.size(); ++v) {
            i0.writeInt32NoTag(((int)(((Integer)this.upperBoundId_.get(v)))));
        }
        r0.writeUntil(1000, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

