package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.a;
import k8.i;
import k8.j;
import k8.k;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.r;

public final class ProtoBuf.Constructor extends ExtendableMessage implements k {
    public static G PARSER;
    private int bitField0_;
    private static final ProtoBuf.Constructor defaultInstance;
    private int flags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private final g unknownFields;
    private List valueParameter_;
    private List versionRequirement_;

    static {
        ProtoBuf.Constructor.PARSER = new i();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.Constructor protoBuf$Constructor0 = new ProtoBuf.Constructor(true);
        ProtoBuf.Constructor.defaultInstance = protoBuf$Constructor0;
        protoBuf$Constructor0.initFields();
    }

    private ProtoBuf.Constructor(h h0, kotlin.reflect.jvm.internal.impl.protobuf.k k0) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = g.newOutput();
        kotlin.reflect.jvm.internal.impl.protobuf.i i0 = kotlin.reflect.jvm.internal.impl.protobuf.i.newInstance(f0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                try {
                    int v1 = h0.readTag();
                    switch(v1) {
                        case 0: {
                        label_12:
                            z = true;
                            continue;
                        }
                        case 8: {
                            this.bitField0_ |= 1;
                            this.flags_ = h0.readInt32();
                            continue;
                        }
                        case 18: {
                            if((v & 2) != 2) {
                                this.valueParameter_ = new ArrayList();
                                v |= 2;
                            }
                            this.valueParameter_.add(h0.readMessage(ProtoBuf.ValueParameter.PARSER, k0));
                            continue;
                        }
                        case 0xF8: {
                            if((v & 4) != 4) {
                                this.versionRequirement_ = new ArrayList();
                                v |= 4;
                            }
                            this.versionRequirement_.add(h0.readInt32());
                            continue;
                        }
                        case 0xFA: {
                            int v2 = h0.pushLimit(h0.readRawVarint32());
                            if((v & 4) != 4 && h0.getBytesUntilLimit() > 0) {
                                this.versionRequirement_ = new ArrayList();
                                v |= 4;
                            }
                            while(h0.getBytesUntilLimit() > 0) {
                                this.versionRequirement_.add(h0.readInt32());
                            }
                            h0.popLimit(v2);
                            continue;
                        }
                        default: {
                            if(!this.parseUnknownField(h0, i0, k0, v1)) {
                                goto label_12;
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
            if((v & 2) == 2) {
                this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
            }
            if((v & 4) == 4) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
            }
            try {
                i0.flush();
                goto label_52;
            }
            catch(IOException unused_ex) {
                goto label_52;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_52:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 2) == 2) {
            this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
        }
        if((v & 4) == 4) {
            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
        }
        try {
            i0.flush();
            goto label_65;
        }
        catch(IOException unused_ex) {
            goto label_65;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_65:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.Constructor(h h0, kotlin.reflect.jvm.internal.impl.protobuf.k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.Constructor(q q0) {
        super(q0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.Constructor(q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.Constructor(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static int access$13502(ProtoBuf.Constructor protoBuf$Constructor0, int v) {
        protoBuf$Constructor0.flags_ = v;
        return v;
    }

    public static List access$13600(ProtoBuf.Constructor protoBuf$Constructor0) {
        return protoBuf$Constructor0.valueParameter_;
    }

    public static List access$13602(ProtoBuf.Constructor protoBuf$Constructor0, List list0) {
        protoBuf$Constructor0.valueParameter_ = list0;
        return list0;
    }

    public static List access$13700(ProtoBuf.Constructor protoBuf$Constructor0) {
        return protoBuf$Constructor0.versionRequirement_;
    }

    public static List access$13702(ProtoBuf.Constructor protoBuf$Constructor0, List list0) {
        protoBuf$Constructor0.versionRequirement_ = list0;
        return list0;
    }

    public static int access$13802(ProtoBuf.Constructor protoBuf$Constructor0, int v) {
        protoBuf$Constructor0.bitField0_ = v;
        return v;
    }

    public static g access$13900(ProtoBuf.Constructor protoBuf$Constructor0) {
        return protoBuf$Constructor0.unknownFields;
    }

    public static ProtoBuf.Constructor getDefaultInstance() {
        return ProtoBuf.Constructor.defaultInstance;
    }

    public ProtoBuf.Constructor getDefaultInstanceForType() {
        return ProtoBuf.Constructor.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.k
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getFlags() {
        return this.flags_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.Constructor.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public int getSerializedSize() {
        int v1 = this.memoizedSerializedSize;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.bitField0_ & 1) == 1 ? kotlin.reflect.jvm.internal.impl.protobuf.i.computeInt32Size(1, this.flags_) : 0;
        for(int v3 = 0; v3 < this.valueParameter_.size(); ++v3) {
            v2 += kotlin.reflect.jvm.internal.impl.protobuf.i.computeMessageSize(2, ((E)this.valueParameter_.get(v3)));
        }
        int v4 = 0;
        for(int v = 0; v < this.versionRequirement_.size(); ++v) {
            v4 += kotlin.reflect.jvm.internal.impl.protobuf.i.computeInt32SizeNoTag(((int)(((Integer)this.versionRequirement_.get(v)))));
        }
        int v5 = this.extensionsSerializedSize();
        int v6 = this.unknownFields.size() + (v5 + (this.getVersionRequirementList().size() * 2 + (v2 + v4)));
        this.memoizedSerializedSize = v6;
        return v6;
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

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    private void initFields() {
        this.flags_ = 6;
        this.valueParameter_ = Collections.emptyList();
        this.versionRequirement_ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.k
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        for(int v1 = 0; v1 < this.getValueParameterCount(); ++v1) {
            if(!this.getValueParameter(v1).isInitialized()) {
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

    public static j newBuilder() {
        return new j();
    }

    public static j newBuilder(ProtoBuf.Constructor protoBuf$Constructor0) {
        return ProtoBuf.Constructor.newBuilder().mergeFrom(protoBuf$Constructor0);
    }

    public j newBuilderForType() {
        return ProtoBuf.Constructor.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public j toBuilder() {
        return ProtoBuf.Constructor.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public void writeTo(kotlin.reflect.jvm.internal.impl.protobuf.i i0) {
        this.getSerializedSize();
        r r0 = this.newExtensionWriter();
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(1, this.flags_);
        }
        for(int v1 = 0; v1 < this.valueParameter_.size(); ++v1) {
            i0.writeMessage(2, ((E)this.valueParameter_.get(v1)));
        }
        for(int v = 0; v < this.versionRequirement_.size(); ++v) {
            i0.writeInt32(0x1F, ((int)(((Integer)this.versionRequirement_.get(v)))));
        }
        r0.writeUntil(19000, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

