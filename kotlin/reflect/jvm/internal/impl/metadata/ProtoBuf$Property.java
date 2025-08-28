package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.H;
import k8.I;
import k8.a;
import k8.c0;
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

public final class ProtoBuf.Property extends ExtendableMessage implements I {
    public static G PARSER;
    private int bitField0_;
    private int contextReceiverTypeIdMemoizedSerializedSize;
    private List contextReceiverTypeId_;
    private List contextReceiverType_;
    private static final ProtoBuf.Property defaultInstance;
    private int flags_;
    private int getterFlags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private int oldFlags_;
    private int receiverTypeId_;
    private ProtoBuf.Type receiverType_;
    private int returnTypeId_;
    private ProtoBuf.Type returnType_;
    private int setterFlags_;
    private ProtoBuf.ValueParameter setterValueParameter_;
    private List typeParameter_;
    private final g unknownFields;
    private List versionRequirement_;

    static {
        ProtoBuf.Property.PARSER = new k8.G();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.Property protoBuf$Property0 = new ProtoBuf.Property(true);
        ProtoBuf.Property.defaultInstance = protoBuf$Property0;
        protoBuf$Property0.initFields();
    }

    private ProtoBuf.Property(h h0, k k0) {
        super();
        int v3;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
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
                    t t0 = null;
                alab1:
                    switch(v1) {
                        case 0: {
                        label_14:
                            z = true;
                            continue;
                        }
                        case 8: {
                            this.bitField0_ |= 2;
                            this.oldFlags_ = h0.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 4;
                            this.name_ = h0.readInt32();
                            continue;
                        }
                        case 26: {
                            if((this.bitField0_ & 8) == 8) {
                                t0 = this.returnType_.toBuilder();
                            }
                            ProtoBuf.Type protoBuf$Type0 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                            this.returnType_ = protoBuf$Type0;
                            if(t0 != null) {
                                t0.mergeFrom(protoBuf$Type0);
                                this.returnType_ = t0.buildPartial();
                            }
                            this.bitField0_ |= 8;
                            continue;
                        }
                        case 34: {
                            if((v & 0x20) != 0x20) {
                                this.typeParameter_ = new ArrayList();
                                v |= 0x20;
                            }
                            this.typeParameter_.add(h0.readMessage(ProtoBuf.TypeParameter.PARSER, k0));
                            continue;
                        }
                        case 42: {
                            if((this.bitField0_ & 0x20) == 0x20) {
                                t0 = this.receiverType_.toBuilder();
                            }
                            ProtoBuf.Type protoBuf$Type1 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                            this.receiverType_ = protoBuf$Type1;
                            if(t0 != null) {
                                t0.mergeFrom(protoBuf$Type1);
                                this.receiverType_ = t0.buildPartial();
                            }
                            this.bitField0_ |= 0x20;
                            continue;
                        }
                        case 50: {
                            if((this.bitField0_ & 0x80) == 0x80) {
                                t0 = this.setterValueParameter_.toBuilder();
                            }
                            ProtoBuf.ValueParameter protoBuf$ValueParameter0 = (ProtoBuf.ValueParameter)h0.readMessage(ProtoBuf.ValueParameter.PARSER, k0);
                            this.setterValueParameter_ = protoBuf$ValueParameter0;
                            if(t0 != null) {
                                ((c0)t0).mergeFrom(protoBuf$ValueParameter0);
                                this.setterValueParameter_ = ((c0)t0).buildPartial();
                            }
                            this.bitField0_ |= 0x80;
                            continue;
                        }
                        case 56: {
                            this.bitField0_ |= 0x100;
                            this.getterFlags_ = h0.readInt32();
                            continue;
                        }
                        case 0x40: {
                            this.bitField0_ |= 0x200;
                            this.setterFlags_ = h0.readInt32();
                            continue;
                        }
                        case 72: {
                            this.bitField0_ |= 16;
                            this.returnTypeId_ = h0.readInt32();
                            continue;
                        }
                        case 80: {
                            this.bitField0_ |= 0x40;
                            this.receiverTypeId_ = h0.readInt32();
                            continue;
                        }
                        case 88: {
                            this.bitField0_ |= 1;
                            this.flags_ = h0.readInt32();
                            continue;
                        }
                        case 98: {
                            if((v & 0x100) != 0x100) {
                                this.contextReceiverType_ = new ArrayList();
                                v |= 0x100;
                            }
                            this.contextReceiverType_.add(h0.readMessage(ProtoBuf.Type.PARSER, k0));
                            continue;
                        }
                        case 104: {
                            if((v & 0x200) != 0x200) {
                                this.contextReceiverTypeId_ = new ArrayList();
                                v |= 0x200;
                            }
                            this.contextReceiverTypeId_.add(h0.readInt32());
                            continue;
                        }
                        case 106: {
                            int v2 = h0.pushLimit(h0.readRawVarint32());
                            if((v & 0x200) != 0x200 && h0.getBytesUntilLimit() > 0) {
                                this.contextReceiverTypeId_ = new ArrayList();
                                v |= 0x200;
                            }
                            while(h0.getBytesUntilLimit() > 0) {
                                this.contextReceiverTypeId_.add(h0.readInt32());
                            }
                            h0.popLimit(v2);
                            continue;
                        }
                        case 0xF8: {
                            if((v & 0x2000) != 0x2000) {
                                this.versionRequirement_ = new ArrayList();
                                v |= 0x2000;
                            }
                            this.versionRequirement_.add(h0.readInt32());
                            continue;
                        }
                        case 0xFA: {
                            v3 = h0.pushLimit(h0.readRawVarint32());
                            if((v & 0x2000) != 0x2000 && h0.getBytesUntilLimit() > 0) {
                                this.versionRequirement_ = new ArrayList();
                                v |= 0x2000;
                            }
                            while(true) {
                                if(h0.getBytesUntilLimit() <= 0) {
                                    break alab1;
                                }
                                this.versionRequirement_.add(h0.readInt32());
                            }
                        }
                        default: {
                            if(!this.parseUnknownField(h0, i0, k0, v1)) {
                                goto label_14;
                            }
                            continue;
                        }
                    }
                    h0.popLimit(v3);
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
            if((v & 0x20) == 0x20) {
                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
            }
            if((v & 0x100) == 0x100) {
                this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
            }
            if((v & 0x200) == 0x200) {
                this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
            }
            if((v & 0x2000) == 0x2000) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
            }
            try {
                i0.flush();
                goto label_122;
            }
            catch(IOException unused_ex) {
                goto label_122;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_122:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 0x20) == 0x20) {
            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
        }
        if((v & 0x100) == 0x100) {
            this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
        }
        if((v & 0x200) == 0x200) {
            this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
        }
        if((v & 0x2000) == 0x2000) {
            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
        }
        try {
            i0.flush();
            goto label_138;
        }
        catch(IOException unused_ex) {
            goto label_138;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_138:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.Property(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.Property(q q0) {
        super(q0);
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.Property(q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.Property(boolean z) {
        super();
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static int access$16202(ProtoBuf.Property protoBuf$Property0, int v) {
        protoBuf$Property0.flags_ = v;
        return v;
    }

    public static int access$16302(ProtoBuf.Property protoBuf$Property0, int v) {
        protoBuf$Property0.oldFlags_ = v;
        return v;
    }

    public static int access$16402(ProtoBuf.Property protoBuf$Property0, int v) {
        protoBuf$Property0.name_ = v;
        return v;
    }

    public static ProtoBuf.Type access$16502(ProtoBuf.Property protoBuf$Property0, ProtoBuf.Type protoBuf$Type0) {
        protoBuf$Property0.returnType_ = protoBuf$Type0;
        return protoBuf$Type0;
    }

    public static int access$16602(ProtoBuf.Property protoBuf$Property0, int v) {
        protoBuf$Property0.returnTypeId_ = v;
        return v;
    }

    public static List access$16700(ProtoBuf.Property protoBuf$Property0) {
        return protoBuf$Property0.typeParameter_;
    }

    public static List access$16702(ProtoBuf.Property protoBuf$Property0, List list0) {
        protoBuf$Property0.typeParameter_ = list0;
        return list0;
    }

    public static ProtoBuf.Type access$16802(ProtoBuf.Property protoBuf$Property0, ProtoBuf.Type protoBuf$Type0) {
        protoBuf$Property0.receiverType_ = protoBuf$Type0;
        return protoBuf$Type0;
    }

    public static int access$16902(ProtoBuf.Property protoBuf$Property0, int v) {
        protoBuf$Property0.receiverTypeId_ = v;
        return v;
    }

    public static List access$17000(ProtoBuf.Property protoBuf$Property0) {
        return protoBuf$Property0.contextReceiverType_;
    }

    public static List access$17002(ProtoBuf.Property protoBuf$Property0, List list0) {
        protoBuf$Property0.contextReceiverType_ = list0;
        return list0;
    }

    public static List access$17100(ProtoBuf.Property protoBuf$Property0) {
        return protoBuf$Property0.contextReceiverTypeId_;
    }

    public static List access$17102(ProtoBuf.Property protoBuf$Property0, List list0) {
        protoBuf$Property0.contextReceiverTypeId_ = list0;
        return list0;
    }

    public static ProtoBuf.ValueParameter access$17202(ProtoBuf.Property protoBuf$Property0, ProtoBuf.ValueParameter protoBuf$ValueParameter0) {
        protoBuf$Property0.setterValueParameter_ = protoBuf$ValueParameter0;
        return protoBuf$ValueParameter0;
    }

    public static int access$17302(ProtoBuf.Property protoBuf$Property0, int v) {
        protoBuf$Property0.getterFlags_ = v;
        return v;
    }

    public static int access$17402(ProtoBuf.Property protoBuf$Property0, int v) {
        protoBuf$Property0.setterFlags_ = v;
        return v;
    }

    public static List access$17500(ProtoBuf.Property protoBuf$Property0) {
        return protoBuf$Property0.versionRequirement_;
    }

    public static List access$17502(ProtoBuf.Property protoBuf$Property0, List list0) {
        protoBuf$Property0.versionRequirement_ = list0;
        return list0;
    }

    public static int access$17602(ProtoBuf.Property protoBuf$Property0, int v) {
        protoBuf$Property0.bitField0_ = v;
        return v;
    }

    public static g access$17700(ProtoBuf.Property protoBuf$Property0) {
        return protoBuf$Property0.unknownFields;
    }

    public ProtoBuf.Type getContextReceiverType(int v) {
        return (ProtoBuf.Type)this.contextReceiverType_.get(v);
    }

    public int getContextReceiverTypeCount() {
        return this.contextReceiverType_.size();
    }

    public List getContextReceiverTypeIdList() {
        return this.contextReceiverTypeId_;
    }

    public List getContextReceiverTypeList() {
        return this.contextReceiverType_;
    }

    public static ProtoBuf.Property getDefaultInstance() {
        return ProtoBuf.Property.defaultInstance;
    }

    public ProtoBuf.Property getDefaultInstanceForType() {
        return ProtoBuf.Property.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.I
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getGetterFlags() {
        return this.getterFlags_;
    }

    public int getName() {
        return this.name_;
    }

    public int getOldFlags() {
        return this.oldFlags_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.Property.PARSER;
    }

    public ProtoBuf.Type getReceiverType() {
        return this.receiverType_;
    }

    public int getReceiverTypeId() {
        return this.receiverTypeId_;
    }

    public ProtoBuf.Type getReturnType() {
        return this.returnType_;
    }

    public int getReturnTypeId() {
        return this.returnTypeId_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public int getSerializedSize() {
        int v1 = this.memoizedSerializedSize;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.bitField0_ & 2) == 2 ? i.computeInt32Size(1, this.oldFlags_) : 0;
        if((this.bitField0_ & 4) == 4) {
            v2 += i.computeInt32Size(2, this.name_);
        }
        if((this.bitField0_ & 8) == 8) {
            v2 += i.computeMessageSize(3, this.returnType_);
        }
        for(int v3 = 0; v3 < this.typeParameter_.size(); ++v3) {
            v2 += i.computeMessageSize(4, ((E)this.typeParameter_.get(v3)));
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            v2 += i.computeMessageSize(5, this.receiverType_);
        }
        if((this.bitField0_ & 0x80) == 0x80) {
            v2 += i.computeMessageSize(6, this.setterValueParameter_);
        }
        if((this.bitField0_ & 0x100) == 0x100) {
            v2 += i.computeInt32Size(7, this.getterFlags_);
        }
        if((this.bitField0_ & 0x200) == 0x200) {
            v2 += i.computeInt32Size(8, this.setterFlags_);
        }
        if((this.bitField0_ & 16) == 16) {
            v2 += i.computeInt32Size(9, this.returnTypeId_);
        }
        if((this.bitField0_ & 0x40) == 0x40) {
            v2 += i.computeInt32Size(10, this.receiverTypeId_);
        }
        if((this.bitField0_ & 1) == 1) {
            v2 += i.computeInt32Size(11, this.flags_);
        }
        for(int v4 = 0; v4 < this.contextReceiverType_.size(); ++v4) {
            v2 += i.computeMessageSize(12, ((E)this.contextReceiverType_.get(v4)));
        }
        int v6 = 0;
        for(int v5 = 0; v5 < this.contextReceiverTypeId_.size(); ++v5) {
            v6 += i.computeInt32SizeNoTag(((int)(((Integer)this.contextReceiverTypeId_.get(v5)))));
        }
        int v7 = this.getContextReceiverTypeIdList().isEmpty() ? v2 + v6 : v2 + v6 + 1 + i.computeInt32SizeNoTag(v6);
        this.contextReceiverTypeIdMemoizedSerializedSize = v6;
        int v8 = 0;
        for(int v = 0; v < this.versionRequirement_.size(); ++v) {
            v8 += i.computeInt32SizeNoTag(((int)(((Integer)this.versionRequirement_.get(v)))));
        }
        int v9 = this.extensionsSerializedSize();
        int v10 = this.unknownFields.size() + (v9 + (this.getVersionRequirementList().size() * 2 + (v7 + v8)));
        this.memoizedSerializedSize = v10;
        return v10;
    }

    public int getSetterFlags() {
        return this.setterFlags_;
    }

    public ProtoBuf.ValueParameter getSetterValueParameter() {
        return this.setterValueParameter_;
    }

    public ProtoBuf.TypeParameter getTypeParameter(int v) {
        return (ProtoBuf.TypeParameter)this.typeParameter_.get(v);
    }

    public int getTypeParameterCount() {
        return this.typeParameter_.size();
    }

    public List getTypeParameterList() {
        return this.typeParameter_;
    }

    public List getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasGetterFlags() {
        return (this.bitField0_ & 0x100) == 0x100;
    }

    public boolean hasName() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasOldFlags() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasReceiverType() {
        return (this.bitField0_ & 0x20) == 0x20;
    }

    public boolean hasReceiverTypeId() {
        return (this.bitField0_ & 0x40) == 0x40;
    }

    public boolean hasReturnType() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasReturnTypeId() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasSetterFlags() {
        return (this.bitField0_ & 0x200) == 0x200;
    }

    public boolean hasSetterValueParameter() {
        return (this.bitField0_ & 0x80) == 0x80;
    }

    private void initFields() {
        this.flags_ = 0x206;
        this.oldFlags_ = 0x806;
        this.name_ = 0;
        this.returnType_ = ProtoBuf.Type.getDefaultInstance();
        this.returnTypeId_ = 0;
        this.typeParameter_ = Collections.emptyList();
        this.receiverType_ = ProtoBuf.Type.getDefaultInstance();
        this.receiverTypeId_ = 0;
        this.contextReceiverType_ = Collections.emptyList();
        this.contextReceiverTypeId_ = Collections.emptyList();
        this.setterValueParameter_ = ProtoBuf.ValueParameter.getDefaultInstance();
        this.getterFlags_ = 0;
        this.setterFlags_ = 0;
        this.versionRequirement_ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.I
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
        if(this.hasReturnType() && !this.getReturnType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        for(int v1 = 0; v1 < this.getTypeParameterCount(); ++v1) {
            if(!this.getTypeParameter(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        if(this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        for(int v2 = 0; v2 < this.getContextReceiverTypeCount(); ++v2) {
            if(!this.getContextReceiverType(v2).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        if(this.hasSetterValueParameter() && !this.getSetterValueParameter().isInitialized()) {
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

    public static H newBuilder() {
        return new H();
    }

    public static H newBuilder(ProtoBuf.Property protoBuf$Property0) {
        return ProtoBuf.Property.newBuilder().mergeFrom(protoBuf$Property0);
    }

    public H newBuilderForType() {
        return ProtoBuf.Property.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public H toBuilder() {
        return ProtoBuf.Property.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public void writeTo(i i0) {
        this.getSerializedSize();
        r r0 = this.newExtensionWriter();
        if((this.bitField0_ & 2) == 2) {
            i0.writeInt32(1, this.oldFlags_);
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeInt32(2, this.name_);
        }
        if((this.bitField0_ & 8) == 8) {
            i0.writeMessage(3, this.returnType_);
        }
        for(int v1 = 0; v1 < this.typeParameter_.size(); ++v1) {
            i0.writeMessage(4, ((E)this.typeParameter_.get(v1)));
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            i0.writeMessage(5, this.receiverType_);
        }
        if((this.bitField0_ & 0x80) == 0x80) {
            i0.writeMessage(6, this.setterValueParameter_);
        }
        if((this.bitField0_ & 0x100) == 0x100) {
            i0.writeInt32(7, this.getterFlags_);
        }
        if((this.bitField0_ & 0x200) == 0x200) {
            i0.writeInt32(8, this.setterFlags_);
        }
        if((this.bitField0_ & 16) == 16) {
            i0.writeInt32(9, this.returnTypeId_);
        }
        if((this.bitField0_ & 0x40) == 0x40) {
            i0.writeInt32(10, this.receiverTypeId_);
        }
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(11, this.flags_);
        }
        for(int v2 = 0; v2 < this.contextReceiverType_.size(); ++v2) {
            i0.writeMessage(12, ((E)this.contextReceiverType_.get(v2)));
        }
        if(this.getContextReceiverTypeIdList().size() > 0) {
            i0.writeRawVarint32(106);
            i0.writeRawVarint32(this.contextReceiverTypeIdMemoizedSerializedSize);
        }
        for(int v3 = 0; v3 < this.contextReceiverTypeId_.size(); ++v3) {
            i0.writeInt32NoTag(((int)(((Integer)this.contextReceiverTypeId_.get(v3)))));
        }
        for(int v = 0; v < this.versionRequirement_.size(); ++v) {
            i0.writeInt32(0x1F, ((int)(((Integer)this.versionRequirement_.get(v)))));
        }
        r0.writeUntil(19000, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

