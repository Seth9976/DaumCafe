package kotlin.reflect.jvm.internal.impl.metadata;

import k8.d;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class b extends p implements d {
    public int c;
    public int d;
    public Value e;

    public b() {
        super();
        this.e = Value.getDefaultInstance();
    }

    public Argument build() {
        Argument protoBuf$Annotation$Argument0 = this.buildPartial();
        if(!protoBuf$Annotation$Argument0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Annotation$Argument0);
        }
        return protoBuf$Annotation$Argument0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public Argument buildPartial() {
        Argument protoBuf$Annotation$Argument0 = new Argument(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        protoBuf$Annotation$Argument0.nameId_ = this.d;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        protoBuf$Annotation$Argument0.value_ = this.e;
        protoBuf$Annotation$Argument0.bitField0_ = v1;
        return protoBuf$Annotation$Argument0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public b clone() {
        return new b().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public kotlin.reflect.jvm.internal.impl.protobuf.b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public Argument getDefaultInstanceForType() {
        return Argument.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.d
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public Value getValue() {
        return this.e;
    }

    public boolean hasNameId() {
        return (this.c & 1) == 1;
    }

    public boolean hasValue() {
        return (this.c & 2) == 2;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.d
    public final boolean isInitialized() {
        if(!this.hasNameId()) {
            return false;
        }
        return this.hasValue() ? this.getValue().isInitialized() : false;
    }

    public b mergeFrom(Argument protoBuf$Annotation$Argument0) {
        if(protoBuf$Annotation$Argument0 == Argument.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$Annotation$Argument0.hasNameId()) {
            this.setNameId(protoBuf$Annotation$Argument0.getNameId());
        }
        if(protoBuf$Annotation$Argument0.hasValue()) {
            this.mergeValue(protoBuf$Annotation$Argument0.getValue());
        }
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$Annotation$Argument0.unknownFields));
        return this;
    }

    public b mergeFrom(h h0, k k0) {
        Argument protoBuf$Annotation$Argument1;
        Argument protoBuf$Annotation$Argument0;
        try {
            try {
                protoBuf$Annotation$Argument0 = null;
                protoBuf$Annotation$Argument1 = (Argument)Argument.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                Argument protoBuf$Annotation$Argument2 = (Argument)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Annotation$Argument0 = protoBuf$Annotation$Argument2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Annotation$Argument0 != null) {
            this.mergeFrom(protoBuf$Annotation$Argument0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Annotation$Argument1 != null) {
            this.mergeFrom(protoBuf$Annotation$Argument1);
        }
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public D mergeFrom(h h0, k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public kotlin.reflect.jvm.internal.impl.protobuf.b mergeFrom(h h0, k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p mergeFrom(GeneratedMessageLite generatedMessageLite0) {
        return this.mergeFrom(((Argument)generatedMessageLite0));
    }

    public b mergeValue(Value protoBuf$Annotation$Argument$Value0) {
        this.e = (this.c & 2) != 2 || this.e == Value.getDefaultInstance() ? protoBuf$Annotation$Argument$Value0 : Value.newBuilder(this.e).mergeFrom(protoBuf$Annotation$Argument$Value0).buildPartial();
        this.c |= 2;
        return this;
    }

    public b setNameId(int v) {
        this.c |= 1;
        this.d = v;
        return this;
    }
}

