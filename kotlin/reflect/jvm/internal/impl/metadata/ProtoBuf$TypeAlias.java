package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.S;
import k8.T;
import k8.U;
import k8.a;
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

public final class ProtoBuf.TypeAlias extends ExtendableMessage implements U {
    public static G PARSER;
    private List annotation_;
    private int bitField0_;
    private static final ProtoBuf.TypeAlias defaultInstance;
    private int expandedTypeId_;
    private ProtoBuf.Type expandedType_;
    private int flags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private List typeParameter_;
    private int underlyingTypeId_;
    private ProtoBuf.Type underlyingType_;
    private final g unknownFields;
    private List versionRequirement_;

    static {
        ProtoBuf.TypeAlias.PARSER = new S();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.TypeAlias protoBuf$TypeAlias0 = new ProtoBuf.TypeAlias(true);
        ProtoBuf.TypeAlias.defaultInstance = protoBuf$TypeAlias0;
        protoBuf$TypeAlias0.initFields();
    }

    private ProtoBuf.TypeAlias(h h0, k k0) {
        super();
        int v2;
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
                        label_13:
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
                            this.name_ = h0.readInt32();
                            continue;
                        }
                        case 26: {
                            if((v & 4) != 4) {
                                this.typeParameter_ = new ArrayList();
                                v |= 4;
                            }
                            this.typeParameter_.add(h0.readMessage(ProtoBuf.TypeParameter.PARSER, k0));
                            continue;
                        }
                        case 34: {
                            if((this.bitField0_ & 4) == 4) {
                                t0 = this.underlyingType_.toBuilder();
                            }
                            ProtoBuf.Type protoBuf$Type0 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                            this.underlyingType_ = protoBuf$Type0;
                            if(t0 != null) {
                                t0.mergeFrom(protoBuf$Type0);
                                this.underlyingType_ = t0.buildPartial();
                            }
                            this.bitField0_ |= 4;
                            continue;
                        }
                        case 40: {
                            this.bitField0_ |= 8;
                            this.underlyingTypeId_ = h0.readInt32();
                            continue;
                        }
                        case 50: {
                            if((this.bitField0_ & 16) == 16) {
                                t0 = this.expandedType_.toBuilder();
                            }
                            ProtoBuf.Type protoBuf$Type1 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                            this.expandedType_ = protoBuf$Type1;
                            if(t0 != null) {
                                t0.mergeFrom(protoBuf$Type1);
                                this.expandedType_ = t0.buildPartial();
                            }
                            this.bitField0_ |= 16;
                            continue;
                        }
                        case 56: {
                            this.bitField0_ |= 0x20;
                            this.expandedTypeId_ = h0.readInt32();
                            continue;
                        }
                        case 66: {
                            if((v & 0x80) != 0x80) {
                                this.annotation_ = new ArrayList();
                                v |= 0x80;
                            }
                            this.annotation_.add(h0.readMessage(ProtoBuf.Annotation.PARSER, k0));
                            continue;
                        }
                        case 0xF8: {
                            if((v & 0x100) != 0x100) {
                                this.versionRequirement_ = new ArrayList();
                                v |= 0x100;
                            }
                            this.versionRequirement_.add(h0.readInt32());
                            continue;
                        }
                        case 0xFA: {
                            v2 = h0.pushLimit(h0.readRawVarint32());
                            if((v & 0x100) != 0x100 && h0.getBytesUntilLimit() > 0) {
                                this.versionRequirement_ = new ArrayList();
                                v |= 0x100;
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
                                goto label_13;
                            }
                            continue;
                        }
                    }
                    h0.popLimit(v2);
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
            if((v & 4) == 4) {
                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
            }
            if((v & 0x80) == 0x80) {
                this.annotation_ = Collections.unmodifiableList(this.annotation_);
            }
            if((v & 0x100) == 0x100) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
            }
            try {
                i0.flush();
                goto label_87;
            }
            catch(IOException unused_ex) {
                goto label_87;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_87:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 4) == 4) {
            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
        }
        if((v & 0x80) == 0x80) {
            this.annotation_ = Collections.unmodifiableList(this.annotation_);
        }
        if((v & 0x100) == 0x100) {
            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
        }
        try {
            i0.flush();
            goto label_101;
        }
        catch(IOException unused_ex) {
            goto label_101;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_101:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.TypeAlias(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.TypeAlias(q q0) {
        super(q0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.TypeAlias(q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.TypeAlias(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static int access$19202(ProtoBuf.TypeAlias protoBuf$TypeAlias0, int v) {
        protoBuf$TypeAlias0.flags_ = v;
        return v;
    }

    public static int access$19302(ProtoBuf.TypeAlias protoBuf$TypeAlias0, int v) {
        protoBuf$TypeAlias0.name_ = v;
        return v;
    }

    public static List access$19400(ProtoBuf.TypeAlias protoBuf$TypeAlias0) {
        return protoBuf$TypeAlias0.typeParameter_;
    }

    public static List access$19402(ProtoBuf.TypeAlias protoBuf$TypeAlias0, List list0) {
        protoBuf$TypeAlias0.typeParameter_ = list0;
        return list0;
    }

    public static ProtoBuf.Type access$19502(ProtoBuf.TypeAlias protoBuf$TypeAlias0, ProtoBuf.Type protoBuf$Type0) {
        protoBuf$TypeAlias0.underlyingType_ = protoBuf$Type0;
        return protoBuf$Type0;
    }

    public static int access$19602(ProtoBuf.TypeAlias protoBuf$TypeAlias0, int v) {
        protoBuf$TypeAlias0.underlyingTypeId_ = v;
        return v;
    }

    public static ProtoBuf.Type access$19702(ProtoBuf.TypeAlias protoBuf$TypeAlias0, ProtoBuf.Type protoBuf$Type0) {
        protoBuf$TypeAlias0.expandedType_ = protoBuf$Type0;
        return protoBuf$Type0;
    }

    public static int access$19802(ProtoBuf.TypeAlias protoBuf$TypeAlias0, int v) {
        protoBuf$TypeAlias0.expandedTypeId_ = v;
        return v;
    }

    public static List access$19900(ProtoBuf.TypeAlias protoBuf$TypeAlias0) {
        return protoBuf$TypeAlias0.annotation_;
    }

    public static List access$19902(ProtoBuf.TypeAlias protoBuf$TypeAlias0, List list0) {
        protoBuf$TypeAlias0.annotation_ = list0;
        return list0;
    }

    public static List access$20000(ProtoBuf.TypeAlias protoBuf$TypeAlias0) {
        return protoBuf$TypeAlias0.versionRequirement_;
    }

    public static List access$20002(ProtoBuf.TypeAlias protoBuf$TypeAlias0, List list0) {
        protoBuf$TypeAlias0.versionRequirement_ = list0;
        return list0;
    }

    public static int access$20102(ProtoBuf.TypeAlias protoBuf$TypeAlias0, int v) {
        protoBuf$TypeAlias0.bitField0_ = v;
        return v;
    }

    public static g access$20200(ProtoBuf.TypeAlias protoBuf$TypeAlias0) {
        return protoBuf$TypeAlias0.unknownFields;
    }

    public ProtoBuf.Annotation getAnnotation(int v) {
        return (ProtoBuf.Annotation)this.annotation_.get(v);
    }

    public int getAnnotationCount() {
        return this.annotation_.size();
    }

    public List getAnnotationList() {
        return this.annotation_;
    }

    public static ProtoBuf.TypeAlias getDefaultInstance() {
        return ProtoBuf.TypeAlias.defaultInstance;
    }

    public ProtoBuf.TypeAlias getDefaultInstanceForType() {
        return ProtoBuf.TypeAlias.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.U
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Type getExpandedType() {
        return this.expandedType_;
    }

    public int getExpandedTypeId() {
        return this.expandedTypeId_;
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getName() {
        return this.name_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.TypeAlias.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public int getSerializedSize() {
        int v1 = this.memoizedSerializedSize;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.flags_) : 0;
        if((this.bitField0_ & 2) == 2) {
            v2 += i.computeInt32Size(2, this.name_);
        }
        for(int v3 = 0; v3 < this.typeParameter_.size(); ++v3) {
            v2 += i.computeMessageSize(3, ((E)this.typeParameter_.get(v3)));
        }
        if((this.bitField0_ & 4) == 4) {
            v2 += i.computeMessageSize(4, this.underlyingType_);
        }
        if((this.bitField0_ & 8) == 8) {
            v2 += i.computeInt32Size(5, this.underlyingTypeId_);
        }
        if((this.bitField0_ & 16) == 16) {
            v2 += i.computeMessageSize(6, this.expandedType_);
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            v2 += i.computeInt32Size(7, this.expandedTypeId_);
        }
        for(int v4 = 0; v4 < this.annotation_.size(); ++v4) {
            v2 += i.computeMessageSize(8, ((E)this.annotation_.get(v4)));
        }
        int v5 = 0;
        for(int v = 0; v < this.versionRequirement_.size(); ++v) {
            v5 += i.computeInt32SizeNoTag(((int)(((Integer)this.versionRequirement_.get(v)))));
        }
        int v6 = this.extensionsSerializedSize();
        int v7 = this.unknownFields.size() + (v6 + (this.getVersionRequirementList().size() * 2 + (v2 + v5)));
        this.memoizedSerializedSize = v7;
        return v7;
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

    public ProtoBuf.Type getUnderlyingType() {
        return this.underlyingType_;
    }

    public int getUnderlyingTypeId() {
        return this.underlyingTypeId_;
    }

    public List getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public boolean hasExpandedType() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasExpandedTypeId() {
        return (this.bitField0_ & 0x20) == 0x20;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasName() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasUnderlyingType() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasUnderlyingTypeId() {
        return (this.bitField0_ & 8) == 8;
    }

    private void initFields() {
        this.flags_ = 6;
        this.name_ = 0;
        this.typeParameter_ = Collections.emptyList();
        this.underlyingType_ = ProtoBuf.Type.getDefaultInstance();
        this.underlyingTypeId_ = 0;
        this.expandedType_ = ProtoBuf.Type.getDefaultInstance();
        this.expandedTypeId_ = 0;
        this.annotation_ = Collections.emptyList();
        this.versionRequirement_ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.U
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
        for(int v1 = 0; v1 < this.getTypeParameterCount(); ++v1) {
            if(!this.getTypeParameter(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        if(this.hasUnderlyingType() && !this.getUnderlyingType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        if(this.hasExpandedType() && !this.getExpandedType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        for(int v2 = 0; v2 < this.getAnnotationCount(); ++v2) {
            if(!this.getAnnotation(v2).isInitialized()) {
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

    public static T newBuilder() {
        return new T();
    }

    public static T newBuilder(ProtoBuf.TypeAlias protoBuf$TypeAlias0) {
        return ProtoBuf.TypeAlias.newBuilder().mergeFrom(protoBuf$TypeAlias0);
    }

    public T newBuilderForType() {
        return ProtoBuf.TypeAlias.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public static ProtoBuf.TypeAlias parseDelimitedFrom(InputStream inputStream0, k k0) {
        return (ProtoBuf.TypeAlias)((d)ProtoBuf.TypeAlias.PARSER).parseDelimitedFrom(inputStream0, k0);
    }

    public T toBuilder() {
        return ProtoBuf.TypeAlias.newBuilder(this);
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
        for(int v1 = 0; v1 < this.typeParameter_.size(); ++v1) {
            i0.writeMessage(3, ((E)this.typeParameter_.get(v1)));
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeMessage(4, this.underlyingType_);
        }
        if((this.bitField0_ & 8) == 8) {
            i0.writeInt32(5, this.underlyingTypeId_);
        }
        if((this.bitField0_ & 16) == 16) {
            i0.writeMessage(6, this.expandedType_);
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            i0.writeInt32(7, this.expandedTypeId_);
        }
        for(int v2 = 0; v2 < this.annotation_.size(); ++v2) {
            i0.writeMessage(8, ((E)this.annotation_.get(v2)));
        }
        for(int v = 0; v < this.versionRequirement_.size(); ++v) {
            i0.writeInt32(0x1F, ((int)(((Integer)this.versionRequirement_.get(v)))));
        }
        r0.writeUntil(200, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

