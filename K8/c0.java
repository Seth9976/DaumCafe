package k8;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import kotlin.reflect.jvm.internal.impl.protobuf.q;

public final class c0 extends q implements d0 {
    public int e;
    public int f;
    public int g;
    public ProtoBuf.Type h;
    public int i;
    public ProtoBuf.Type j;
    public int k;

    public c0() {
        super();
        this.h = ProtoBuf.Type.getDefaultInstance();
        this.j = ProtoBuf.Type.getDefaultInstance();
    }

    public ProtoBuf.ValueParameter build() {
        ProtoBuf.ValueParameter protoBuf$ValueParameter0 = this.buildPartial();
        if(!protoBuf$ValueParameter0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$ValueParameter0);
        }
        return protoBuf$ValueParameter0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public E build() {
        return this.build();
    }

    public ProtoBuf.ValueParameter buildPartial() {
        ProtoBuf.ValueParameter protoBuf$ValueParameter0 = new ProtoBuf.ValueParameter(this, null);
        int v = this.e;
        int v1 = (v & 1) == 1 ? 1 : 0;
        ProtoBuf.ValueParameter.access$18102(protoBuf$ValueParameter0, this.f);
        if((v & 2) == 2) {
            v1 |= 2;
        }
        ProtoBuf.ValueParameter.access$18202(protoBuf$ValueParameter0, this.g);
        if((v & 4) == 4) {
            v1 |= 4;
        }
        ProtoBuf.ValueParameter.access$18302(protoBuf$ValueParameter0, this.h);
        if((v & 8) == 8) {
            v1 |= 8;
        }
        ProtoBuf.ValueParameter.access$18402(protoBuf$ValueParameter0, this.i);
        if((v & 16) == 16) {
            v1 |= 16;
        }
        ProtoBuf.ValueParameter.access$18502(protoBuf$ValueParameter0, this.j);
        if((v & 0x20) == 0x20) {
            v1 |= 0x20;
        }
        ProtoBuf.ValueParameter.access$18602(protoBuf$ValueParameter0, this.k);
        ProtoBuf.ValueParameter.access$18702(protoBuf$ValueParameter0, v1);
        return protoBuf$ValueParameter0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public Object clone() {
        return this.clone();
    }

    public c0 clone() {
        return new c0().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public p clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public q clone() {
        return this.clone();
    }

    public ProtoBuf.ValueParameter getDefaultInstanceForType() {
        return ProtoBuf.ValueParameter.getDefaultInstance();
    }

    @Override  // k8.d0, kotlin.reflect.jvm.internal.impl.protobuf.p, kotlin.reflect.jvm.internal.impl.protobuf.s
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Type getType() {
        return this.h;
    }

    public ProtoBuf.Type getVarargElementType() {
        return this.j;
    }

    public boolean hasName() {
        return (this.e & 2) == 2;
    }

    public boolean hasType() {
        return (this.e & 4) == 4;
    }

    public boolean hasVarargElementType() {
        return (this.e & 16) == 16;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q, k8.d0
    public final boolean isInitialized() {
        if(!this.hasName()) {
            return false;
        }
        if(this.hasType() && !this.getType().isInitialized()) {
            return false;
        }
        return !this.hasVarargElementType() || this.getVarargElementType().isInitialized() ? this.c.isInitialized() : false;
    }

    public c0 mergeFrom(ProtoBuf.ValueParameter protoBuf$ValueParameter0) {
        if(protoBuf$ValueParameter0 == ProtoBuf.ValueParameter.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$ValueParameter0.hasFlags()) {
            this.setFlags(protoBuf$ValueParameter0.getFlags());
        }
        if(protoBuf$ValueParameter0.hasName()) {
            this.setName(protoBuf$ValueParameter0.getName());
        }
        if(protoBuf$ValueParameter0.hasType()) {
            this.mergeType(protoBuf$ValueParameter0.getType());
        }
        if(protoBuf$ValueParameter0.hasTypeId()) {
            this.setTypeId(protoBuf$ValueParameter0.getTypeId());
        }
        if(protoBuf$ValueParameter0.hasVarargElementType()) {
            this.mergeVarargElementType(protoBuf$ValueParameter0.getVarargElementType());
        }
        if(protoBuf$ValueParameter0.hasVarargElementTypeId()) {
            this.setVarargElementTypeId(protoBuf$ValueParameter0.getVarargElementTypeId());
        }
        this.a(protoBuf$ValueParameter0);
        this.setUnknownFields(this.getUnknownFields().concat(ProtoBuf.ValueParameter.access$18800(protoBuf$ValueParameter0)));
        return this;
    }

    public c0 mergeFrom(h h0, k k0) {
        ProtoBuf.ValueParameter protoBuf$ValueParameter1;
        ProtoBuf.ValueParameter protoBuf$ValueParameter0;
        try {
            try {
                protoBuf$ValueParameter0 = null;
                protoBuf$ValueParameter1 = (ProtoBuf.ValueParameter)ProtoBuf.ValueParameter.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.ValueParameter protoBuf$ValueParameter2 = (ProtoBuf.ValueParameter)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$ValueParameter0 = protoBuf$ValueParameter2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$ValueParameter0 != null) {
            this.mergeFrom(protoBuf$ValueParameter0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$ValueParameter1 != null) {
            this.mergeFrom(protoBuf$ValueParameter1);
        }
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public D mergeFrom(h h0, k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public b mergeFrom(h h0, k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p mergeFrom(GeneratedMessageLite generatedMessageLite0) {
        return this.mergeFrom(((ProtoBuf.ValueParameter)generatedMessageLite0));
    }

    public c0 mergeType(ProtoBuf.Type protoBuf$Type0) {
        this.h = (this.e & 4) != 4 || this.h == ProtoBuf.Type.getDefaultInstance() ? protoBuf$Type0 : ProtoBuf.Type.newBuilder(this.h).mergeFrom(protoBuf$Type0).buildPartial();
        this.e |= 4;
        return this;
    }

    public c0 mergeVarargElementType(ProtoBuf.Type protoBuf$Type0) {
        this.j = (this.e & 16) != 16 || this.j == ProtoBuf.Type.getDefaultInstance() ? protoBuf$Type0 : ProtoBuf.Type.newBuilder(this.j).mergeFrom(protoBuf$Type0).buildPartial();
        this.e |= 16;
        return this;
    }

    public c0 setFlags(int v) {
        this.e |= 1;
        this.f = v;
        return this;
    }

    public c0 setName(int v) {
        this.e |= 2;
        this.g = v;
        return this;
    }

    public c0 setTypeId(int v) {
        this.e |= 8;
        this.i = v;
        return this;
    }

    public c0 setVarargElementTypeId(int v) {
        this.e |= 0x20;
        this.k = v;
        return this;
    }
}

