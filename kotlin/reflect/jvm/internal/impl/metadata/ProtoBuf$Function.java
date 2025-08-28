package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.Z;
import k8.a;
import k8.m;
import k8.v;
import k8.w;
import k8.x;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.r;

public final class ProtoBuf.Function extends ExtendableMessage implements x {
    public static G PARSER;
    private int bitField0_;
    private int contextReceiverTypeIdMemoizedSerializedSize;
    private List contextReceiverTypeId_;
    private List contextReceiverType_;
    private ProtoBuf.Contract contract_;
    private static final ProtoBuf.Function defaultInstance;
    private int flags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private int oldFlags_;
    private int receiverTypeId_;
    private ProtoBuf.Type receiverType_;
    private int returnTypeId_;
    private ProtoBuf.Type returnType_;
    private List typeParameter_;
    private ProtoBuf.TypeTable typeTable_;
    private final g unknownFields;
    private List valueParameter_;
    private List versionRequirement_;

    static {
        ProtoBuf.Function.PARSER = new v();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.Function protoBuf$Function0 = new ProtoBuf.Function(true);
        ProtoBuf.Function.defaultInstance = protoBuf$Function0;
        protoBuf$Function0.initFields();
    }

    private ProtoBuf.Function(h h0, k k0) {
        super();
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
                            if((v & 0x400) != 0x400) {
                                this.valueParameter_ = new ArrayList();
                                v |= 0x400;
                            }
                            this.valueParameter_.add(h0.readMessage(ProtoBuf.ValueParameter.PARSER, k0));
                            continue;
                        }
                        case 56: {
                            this.bitField0_ |= 16;
                            this.returnTypeId_ = h0.readInt32();
                            continue;
                        }
                        case 0x40: {
                            this.bitField0_ |= 0x40;
                            this.receiverTypeId_ = h0.readInt32();
                            continue;
                        }
                        case 72: {
                            this.bitField0_ |= 1;
                            this.flags_ = h0.readInt32();
                            continue;
                        }
                        case 82: {
                            if((v & 0x100) != 0x100) {
                                this.contextReceiverType_ = new ArrayList();
                                v |= 0x100;
                            }
                            this.contextReceiverType_.add(h0.readMessage(ProtoBuf.Type.PARSER, k0));
                            continue;
                        }
                        case 88: {
                            if((v & 0x200) != 0x200) {
                                this.contextReceiverTypeId_ = new ArrayList();
                                v |= 0x200;
                            }
                            this.contextReceiverTypeId_.add(h0.readInt32());
                            continue;
                        }
                        case 90: {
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
                        case 0xF2: {
                            if((this.bitField0_ & 0x80) == 0x80) {
                                t0 = this.typeTable_.toBuilder();
                            }
                            ProtoBuf.TypeTable protoBuf$TypeTable0 = (ProtoBuf.TypeTable)h0.readMessage(ProtoBuf.TypeTable.PARSER, k0);
                            this.typeTable_ = protoBuf$TypeTable0;
                            if(t0 != null) {
                                ((Z)t0).mergeFrom(protoBuf$TypeTable0);
                                this.typeTable_ = ((Z)t0).buildPartial();
                            }
                            this.bitField0_ |= 0x80;
                            continue;
                        }
                        case 0xF8: {
                            if((v & 0x1000) != 0x1000) {
                                this.versionRequirement_ = new ArrayList();
                                v |= 0x1000;
                            }
                            this.versionRequirement_.add(h0.readInt32());
                            continue;
                        }
                        case 0xFA: {
                            int v3 = h0.pushLimit(h0.readRawVarint32());
                            if((v & 0x1000) != 0x1000 && h0.getBytesUntilLimit() > 0) {
                                this.versionRequirement_ = new ArrayList();
                                v |= 0x1000;
                            }
                            while(h0.getBytesUntilLimit() > 0) {
                                this.versionRequirement_.add(h0.readInt32());
                            }
                            h0.popLimit(v3);
                            continue;
                        }
                        case 0x102: {
                            if((this.bitField0_ & 0x100) == 0x100) {
                                t0 = this.contract_.toBuilder();
                            }
                            ProtoBuf.Contract protoBuf$Contract0 = (ProtoBuf.Contract)h0.readMessage(ProtoBuf.Contract.PARSER, k0);
                            this.contract_ = protoBuf$Contract0;
                            if(t0 != null) {
                                ((m)t0).mergeFrom(protoBuf$Contract0);
                                this.contract_ = ((m)t0).buildPartial();
                            }
                            break;
                        }
                        default: {
                            if(!this.parseUnknownField(h0, i0, k0, v1)) {
                                goto label_14;
                            }
                            continue;
                        }
                    }
                    this.bitField0_ |= 0x100;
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
            if((v & 0x400) == 0x400) {
                this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
            }
            if((v & 0x100) == 0x100) {
                this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
            }
            if((v & 0x200) == 0x200) {
                this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
            }
            if((v & 0x1000) == 0x1000) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
            }
            try {
                i0.flush();
                goto label_132;
            }
            catch(IOException unused_ex) {
                goto label_132;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_132:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 0x20) == 0x20) {
            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
        }
        if((v & 0x400) == 0x400) {
            this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
        }
        if((v & 0x100) == 0x100) {
            this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
        }
        if((v & 0x200) == 0x200) {
            this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
        }
        if((v & 0x1000) == 0x1000) {
            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
        }
        try {
            i0.flush();
            goto label_150;
        }
        catch(IOException unused_ex) {
            goto label_150;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_150:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.Function(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.Function(q q0) {
        super(q0);
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.Function(q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.Function(boolean z) {
        super();
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static int access$14302(ProtoBuf.Function protoBuf$Function0, int v) {
        protoBuf$Function0.flags_ = v;
        return v;
    }

    public static int access$14402(ProtoBuf.Function protoBuf$Function0, int v) {
        protoBuf$Function0.oldFlags_ = v;
        return v;
    }

    public static int access$14502(ProtoBuf.Function protoBuf$Function0, int v) {
        protoBuf$Function0.name_ = v;
        return v;
    }

    public static ProtoBuf.Type access$14602(ProtoBuf.Function protoBuf$Function0, ProtoBuf.Type protoBuf$Type0) {
        protoBuf$Function0.returnType_ = protoBuf$Type0;
        return protoBuf$Type0;
    }

    public static int access$14702(ProtoBuf.Function protoBuf$Function0, int v) {
        protoBuf$Function0.returnTypeId_ = v;
        return v;
    }

    public static List access$14800(ProtoBuf.Function protoBuf$Function0) {
        return protoBuf$Function0.typeParameter_;
    }

    public static List access$14802(ProtoBuf.Function protoBuf$Function0, List list0) {
        protoBuf$Function0.typeParameter_ = list0;
        return list0;
    }

    public static ProtoBuf.Type access$14902(ProtoBuf.Function protoBuf$Function0, ProtoBuf.Type protoBuf$Type0) {
        protoBuf$Function0.receiverType_ = protoBuf$Type0;
        return protoBuf$Type0;
    }

    public static int access$15002(ProtoBuf.Function protoBuf$Function0, int v) {
        protoBuf$Function0.receiverTypeId_ = v;
        return v;
    }

    public static List access$15100(ProtoBuf.Function protoBuf$Function0) {
        return protoBuf$Function0.contextReceiverType_;
    }

    public static List access$15102(ProtoBuf.Function protoBuf$Function0, List list0) {
        protoBuf$Function0.contextReceiverType_ = list0;
        return list0;
    }

    public static List access$15200(ProtoBuf.Function protoBuf$Function0) {
        return protoBuf$Function0.contextReceiverTypeId_;
    }

    public static List access$15202(ProtoBuf.Function protoBuf$Function0, List list0) {
        protoBuf$Function0.contextReceiverTypeId_ = list0;
        return list0;
    }

    public static List access$15300(ProtoBuf.Function protoBuf$Function0) {
        return protoBuf$Function0.valueParameter_;
    }

    public static List access$15302(ProtoBuf.Function protoBuf$Function0, List list0) {
        protoBuf$Function0.valueParameter_ = list0;
        return list0;
    }

    public static ProtoBuf.TypeTable access$15402(ProtoBuf.Function protoBuf$Function0, ProtoBuf.TypeTable protoBuf$TypeTable0) {
        protoBuf$Function0.typeTable_ = protoBuf$TypeTable0;
        return protoBuf$TypeTable0;
    }

    public static List access$15500(ProtoBuf.Function protoBuf$Function0) {
        return protoBuf$Function0.versionRequirement_;
    }

    public static List access$15502(ProtoBuf.Function protoBuf$Function0, List list0) {
        protoBuf$Function0.versionRequirement_ = list0;
        return list0;
    }

    public static ProtoBuf.Contract access$15602(ProtoBuf.Function protoBuf$Function0, ProtoBuf.Contract protoBuf$Contract0) {
        protoBuf$Function0.contract_ = protoBuf$Contract0;
        return protoBuf$Contract0;
    }

    public static int access$15702(ProtoBuf.Function protoBuf$Function0, int v) {
        protoBuf$Function0.bitField0_ = v;
        return v;
    }

    public static g access$15800(ProtoBuf.Function protoBuf$Function0) {
        return protoBuf$Function0.unknownFields;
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

    public ProtoBuf.Contract getContract() {
        return this.contract_;
    }

    public static ProtoBuf.Function getDefaultInstance() {
        return ProtoBuf.Function.defaultInstance;
    }

    public ProtoBuf.Function getDefaultInstanceForType() {
        return ProtoBuf.Function.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.x
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getName() {
        return this.name_;
    }

    public int getOldFlags() {
        return this.oldFlags_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.Function.PARSER;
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
        for(int v4 = 0; v4 < this.valueParameter_.size(); ++v4) {
            v2 += i.computeMessageSize(6, ((E)this.valueParameter_.get(v4)));
        }
        if((this.bitField0_ & 16) == 16) {
            v2 += i.computeInt32Size(7, this.returnTypeId_);
        }
        if((this.bitField0_ & 0x40) == 0x40) {
            v2 += i.computeInt32Size(8, this.receiverTypeId_);
        }
        if((this.bitField0_ & 1) == 1) {
            v2 += i.computeInt32Size(9, this.flags_);
        }
        for(int v5 = 0; v5 < this.contextReceiverType_.size(); ++v5) {
            v2 += i.computeMessageSize(10, ((E)this.contextReceiverType_.get(v5)));
        }
        int v7 = 0;
        for(int v6 = 0; v6 < this.contextReceiverTypeId_.size(); ++v6) {
            v7 += i.computeInt32SizeNoTag(((int)(((Integer)this.contextReceiverTypeId_.get(v6)))));
        }
        int v8 = this.getContextReceiverTypeIdList().isEmpty() ? v2 + v7 : v2 + v7 + 1 + i.computeInt32SizeNoTag(v7);
        this.contextReceiverTypeIdMemoizedSerializedSize = v7;
        if((this.bitField0_ & 0x80) == 0x80) {
            v8 += i.computeMessageSize(30, this.typeTable_);
        }
        int v9 = 0;
        for(int v = 0; v < this.versionRequirement_.size(); ++v) {
            v9 += i.computeInt32SizeNoTag(((int)(((Integer)this.versionRequirement_.get(v)))));
        }
        int v10 = this.getVersionRequirementList().size() * 2 + (v8 + v9);
        if((this.bitField0_ & 0x100) == 0x100) {
            v10 += i.computeMessageSize(0x20, this.contract_);
        }
        int v11 = this.extensionsSerializedSize();
        int v12 = this.unknownFields.size() + (v11 + v10);
        this.memoizedSerializedSize = v12;
        return v12;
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

    public ProtoBuf.TypeTable getTypeTable() {
        return this.typeTable_;
    }

    public ProtoBuf.ValueParameter getValueParameter(int v) {
        return (ProtoBuf.ValueParameter)this.valueParameter_.get(v);
    }

    public int getValueParameterCount() {
        return this.valueParameter_.size();
    }

    public List getValueParameterList() {
        return this.valueParameter_;
    }

    public List getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public boolean hasContract() {
        return (this.bitField0_ & 0x100) == 0x100;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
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

    public boolean hasTypeTable() {
        return (this.bitField0_ & 0x80) == 0x80;
    }

    private void initFields() {
        this.flags_ = 6;
        this.oldFlags_ = 6;
        this.name_ = 0;
        this.returnType_ = ProtoBuf.Type.getDefaultInstance();
        this.returnTypeId_ = 0;
        this.typeParameter_ = Collections.emptyList();
        this.receiverType_ = ProtoBuf.Type.getDefaultInstance();
        this.receiverTypeId_ = 0;
        this.contextReceiverType_ = Collections.emptyList();
        this.contextReceiverTypeId_ = Collections.emptyList();
        this.valueParameter_ = Collections.emptyList();
        this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
        this.versionRequirement_ = Collections.emptyList();
        this.contract_ = ProtoBuf.Contract.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.x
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
        for(int v3 = 0; v3 < this.getValueParameterCount(); ++v3) {
            if(!this.getValueParameter(v3).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        if(this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        if(this.hasContract() && !this.getContract().isInitialized()) {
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

    public static w newBuilder() {
        return new w();
    }

    public static w newBuilder(ProtoBuf.Function protoBuf$Function0) {
        return ProtoBuf.Function.newBuilder().mergeFrom(protoBuf$Function0);
    }

    public w newBuilderForType() {
        return ProtoBuf.Function.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public static ProtoBuf.Function parseFrom(InputStream inputStream0, k k0) {
        return (ProtoBuf.Function)((d)ProtoBuf.Function.PARSER).parseFrom(inputStream0, k0);
    }

    public w toBuilder() {
        return ProtoBuf.Function.newBuilder(this);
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
        for(int v2 = 0; v2 < this.valueParameter_.size(); ++v2) {
            i0.writeMessage(6, ((E)this.valueParameter_.get(v2)));
        }
        if((this.bitField0_ & 16) == 16) {
            i0.writeInt32(7, this.returnTypeId_);
        }
        if((this.bitField0_ & 0x40) == 0x40) {
            i0.writeInt32(8, this.receiverTypeId_);
        }
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(9, this.flags_);
        }
        for(int v3 = 0; v3 < this.contextReceiverType_.size(); ++v3) {
            i0.writeMessage(10, ((E)this.contextReceiverType_.get(v3)));
        }
        if(this.getContextReceiverTypeIdList().size() > 0) {
            i0.writeRawVarint32(90);
            i0.writeRawVarint32(this.contextReceiverTypeIdMemoizedSerializedSize);
        }
        for(int v4 = 0; v4 < this.contextReceiverTypeId_.size(); ++v4) {
            i0.writeInt32NoTag(((int)(((Integer)this.contextReceiverTypeId_.get(v4)))));
        }
        if((this.bitField0_ & 0x80) == 0x80) {
            i0.writeMessage(30, this.typeTable_);
        }
        for(int v = 0; v < this.versionRequirement_.size(); ++v) {
            i0.writeInt32(0x1F, ((int)(((Integer)this.versionRequirement_.get(v)))));
        }
        if((this.bitField0_ & 0x100) == 0x100) {
            i0.writeMessage(0x20, this.contract_);
        }
        r0.writeUntil(19000, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

