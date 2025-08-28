package kotlin.reflect.jvm.internal.impl.metadata;

import k8.Q;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class r extends p implements Q {
    public int c;
    public Projection d;
    public ProtoBuf.Type e;
    public int f;

    public r() {
        super();
        this.d = Projection.INV;
        this.e = ProtoBuf.Type.getDefaultInstance();
    }

    public Argument build() {
        Argument protoBuf$Type$Argument0 = this.buildPartial();
        if(!protoBuf$Type$Argument0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Type$Argument0);
        }
        return protoBuf$Type$Argument0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public Argument buildPartial() {
        Argument protoBuf$Type$Argument0 = new Argument(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        protoBuf$Type$Argument0.projection_ = this.d;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        protoBuf$Type$Argument0.type_ = this.e;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        protoBuf$Type$Argument0.typeId_ = this.f;
        protoBuf$Type$Argument0.bitField0_ = v1;
        return protoBuf$Type$Argument0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public r clone() {
        return new r().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public Argument getDefaultInstanceForType() {
        return Argument.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.Q
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Type getType() {
        return this.e;
    }

    public boolean hasType() {
        return (this.c & 2) == 2;
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.Q
    public final boolean isInitialized() {
        return !this.hasType() || this.getType().isInitialized();
    }

    public r mergeFrom(Argument protoBuf$Type$Argument0) {
        if(protoBuf$Type$Argument0 == Argument.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$Type$Argument0.hasProjection()) {
            this.setProjection(protoBuf$Type$Argument0.getProjection());
        }
        if(protoBuf$Type$Argument0.hasType()) {
            this.mergeType(protoBuf$Type$Argument0.getType());
        }
        if(protoBuf$Type$Argument0.hasTypeId()) {
            this.setTypeId(protoBuf$Type$Argument0.getTypeId());
        }
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$Type$Argument0.unknownFields));
        return this;
    }

    public r mergeFrom(h h0, k k0) {
        Argument protoBuf$Type$Argument1;
        Argument protoBuf$Type$Argument0;
        try {
            try {
                protoBuf$Type$Argument0 = null;
                protoBuf$Type$Argument1 = (Argument)Argument.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                Argument protoBuf$Type$Argument2 = (Argument)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Type$Argument0 = protoBuf$Type$Argument2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Type$Argument0 != null) {
            this.mergeFrom(protoBuf$Type$Argument0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Type$Argument1 != null) {
            this.mergeFrom(protoBuf$Type$Argument1);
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
        return this.mergeFrom(((Argument)generatedMessageLite0));
    }

    public r mergeType(ProtoBuf.Type protoBuf$Type0) {
        this.e = (this.c & 2) != 2 || this.e == ProtoBuf.Type.getDefaultInstance() ? protoBuf$Type0 : ProtoBuf.Type.newBuilder(this.e).mergeFrom(protoBuf$Type0).buildPartial();
        this.c |= 2;
        return this;
    }

    public r setProjection(Projection protoBuf$Type$Argument$Projection0) {
        protoBuf$Type$Argument$Projection0.getClass();
        this.c |= 1;
        this.d = protoBuf$Type$Argument$Projection0;
        return this;
    }

    public r setTypeId(int v) {
        this.c |= 4;
        this.f = v;
        return this;
    }
}

