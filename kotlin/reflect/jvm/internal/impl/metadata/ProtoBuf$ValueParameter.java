package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import k8.a;
import k8.b0;
import k8.c0;
import k8.d0;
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

public final class ProtoBuf.ValueParameter extends ExtendableMessage implements d0 {
    public static G PARSER;
    private int bitField0_;
    private static final ProtoBuf.ValueParameter defaultInstance;
    private int flags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private int typeId_;
    private ProtoBuf.Type type_;
    private final g unknownFields;
    private int varargElementTypeId_;
    private ProtoBuf.Type varargElementType_;

    static {
        ProtoBuf.ValueParameter.PARSER = new b0();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.ValueParameter protoBuf$ValueParameter0 = new ProtoBuf.ValueParameter(true);
        ProtoBuf.ValueParameter.defaultInstance = protoBuf$ValueParameter0;
        protoBuf$ValueParameter0.initFields();
    }

    private ProtoBuf.ValueParameter(h h0, k k0) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = g.newOutput();
        i i0 = i.newInstance(f0, 1);
        boolean z = false;
        while(!z) {
            try {
                t t0 = null;
                int v = h0.readTag();
            alab1:
                switch(v) {
                    case 0: {
                        z = true;
                        break;
                    }
                    case 8: {
                        this.bitField0_ |= 1;
                        this.flags_ = h0.readInt32();
                        continue;
                    }
                    default: {
                        if(v == 16) {
                            this.bitField0_ |= 2;
                            this.name_ = h0.readInt32();
                            break;
                        }
                        else {
                            switch(v) {
                                case 26: {
                                    if((this.bitField0_ & 4) == 4) {
                                        t0 = this.type_.toBuilder();
                                    }
                                    ProtoBuf.Type protoBuf$Type0 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                                    this.type_ = protoBuf$Type0;
                                    if(t0 != null) {
                                        t0.mergeFrom(protoBuf$Type0);
                                        this.type_ = t0.buildPartial();
                                    }
                                    this.bitField0_ |= 4;
                                    break alab1;
                                }
                                case 34: {
                                    if((this.bitField0_ & 16) == 16) {
                                        t0 = this.varargElementType_.toBuilder();
                                    }
                                    ProtoBuf.Type protoBuf$Type1 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                                    this.varargElementType_ = protoBuf$Type1;
                                    if(t0 != null) {
                                        t0.mergeFrom(protoBuf$Type1);
                                        this.varargElementType_ = t0.buildPartial();
                                    }
                                    this.bitField0_ |= 16;
                                    break alab1;
                                }
                                case 40: {
                                    this.bitField0_ |= 8;
                                    this.typeId_ = h0.readInt32();
                                    break alab1;
                                }
                                case 0x30: {
                                    this.bitField0_ |= 0x20;
                                    this.varargElementTypeId_ = h0.readInt32();
                                    break alab1;
                                }
                                default: {
                                    if(this.parseUnknownField(h0, i0, k0, v)) {
                                        break alab1;
                                    }
                                }
                            }
                        }
                        z = true;
                        break;
                    }
                }
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                throw invalidProtocolBufferException0.setUnfinishedMessage(this);
            }
            catch(IOException iOException0) {
                throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
            }
            catch(Throwable throwable0) {
                goto label_59;
            }
            continue;
            try {
                try {
                    this.bitField0_ |= 1;
                    this.flags_ = h0.readInt32();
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
            label_59:
                i0.flush();
                goto label_64;
            }
            catch(IOException unused_ex) {
                goto label_64;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_64:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        try {
            i0.flush();
            goto label_72;
        }
        catch(IOException unused_ex) {
            goto label_72;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_72:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.ValueParameter(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.ValueParameter(q q0) {
        super(q0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.ValueParameter(q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.ValueParameter(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static int access$18102(ProtoBuf.ValueParameter protoBuf$ValueParameter0, int v) {
        protoBuf$ValueParameter0.flags_ = v;
        return v;
    }

    public static int access$18202(ProtoBuf.ValueParameter protoBuf$ValueParameter0, int v) {
        protoBuf$ValueParameter0.name_ = v;
        return v;
    }

    public static ProtoBuf.Type access$18302(ProtoBuf.ValueParameter protoBuf$ValueParameter0, ProtoBuf.Type protoBuf$Type0) {
        protoBuf$ValueParameter0.type_ = protoBuf$Type0;
        return protoBuf$Type0;
    }

    public static int access$18402(ProtoBuf.ValueParameter protoBuf$ValueParameter0, int v) {
        protoBuf$ValueParameter0.typeId_ = v;
        return v;
    }

    public static ProtoBuf.Type access$18502(ProtoBuf.ValueParameter protoBuf$ValueParameter0, ProtoBuf.Type protoBuf$Type0) {
        protoBuf$ValueParameter0.varargElementType_ = protoBuf$Type0;
        return protoBuf$Type0;
    }

    public static int access$18602(ProtoBuf.ValueParameter protoBuf$ValueParameter0, int v) {
        protoBuf$ValueParameter0.varargElementTypeId_ = v;
        return v;
    }

    public static int access$18702(ProtoBuf.ValueParameter protoBuf$ValueParameter0, int v) {
        protoBuf$ValueParameter0.bitField0_ = v;
        return v;
    }

    public static g access$18800(ProtoBuf.ValueParameter protoBuf$ValueParameter0) {
        return protoBuf$ValueParameter0.unknownFields;
    }

    public static ProtoBuf.ValueParameter getDefaultInstance() {
        return ProtoBuf.ValueParameter.defaultInstance;
    }

    public ProtoBuf.ValueParameter getDefaultInstanceForType() {
        return ProtoBuf.ValueParameter.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.d0
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getName() {
        return this.name_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.ValueParameter.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v1 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.flags_) : 0;
        if((this.bitField0_ & 2) == 2) {
            v1 += i.computeInt32Size(2, this.name_);
        }
        if((this.bitField0_ & 4) == 4) {
            v1 += i.computeMessageSize(3, this.type_);
        }
        if((this.bitField0_ & 16) == 16) {
            v1 += i.computeMessageSize(4, this.varargElementType_);
        }
        if((this.bitField0_ & 8) == 8) {
            v1 += i.computeInt32Size(5, this.typeId_);
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            v1 += i.computeInt32Size(6, this.varargElementTypeId_);
        }
        int v2 = this.extensionsSerializedSize();
        int v3 = this.unknownFields.size() + (v2 + v1);
        this.memoizedSerializedSize = v3;
        return v3;
    }

    public ProtoBuf.Type getType() {
        return this.type_;
    }

    public int getTypeId() {
        return this.typeId_;
    }

    public ProtoBuf.Type getVarargElementType() {
        return this.varargElementType_;
    }

    public int getVarargElementTypeId() {
        return this.varargElementTypeId_;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasName() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasType() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasTypeId() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasVarargElementType() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasVarargElementTypeId() {
        return (this.bitField0_ & 0x20) == 0x20;
    }

    private void initFields() {
        this.flags_ = 0;
        this.name_ = 0;
        this.type_ = ProtoBuf.Type.getDefaultInstance();
        this.typeId_ = 0;
        this.varargElementType_ = ProtoBuf.Type.getDefaultInstance();
        this.varargElementTypeId_ = 0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.d0
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        if(!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        if(this.hasType() && !this.getType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        if(this.hasVarargElementType() && !this.getVarargElementType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        if(!this.extensionsAreInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static c0 newBuilder() {
        return new c0();
    }

    public static c0 newBuilder(ProtoBuf.ValueParameter protoBuf$ValueParameter0) {
        return ProtoBuf.ValueParameter.newBuilder().mergeFrom(protoBuf$ValueParameter0);
    }

    public c0 newBuilderForType() {
        return ProtoBuf.ValueParameter.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public c0 toBuilder() {
        return ProtoBuf.ValueParameter.newBuilder(this);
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
            i0.writeInt32(1, this.flags_);
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeInt32(2, this.name_);
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeMessage(3, this.type_);
        }
        if((this.bitField0_ & 16) == 16) {
            i0.writeMessage(4, this.varargElementType_);
        }
        if((this.bitField0_ & 8) == 8) {
            i0.writeInt32(5, this.typeId_);
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            i0.writeInt32(6, this.varargElementTypeId_);
        }
        r0.writeUntil(200, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

