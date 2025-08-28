package kotlin.reflect.jvm.internal.impl.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.u;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class k extends p implements u {
    public int c;
    public int d;
    public int e;
    public ConstantValue f;
    public ProtoBuf.Type g;
    public int h;
    public List i;
    public List j;

    public k() {
        super();
        this.f = ConstantValue.TRUE;
        this.g = ProtoBuf.Type.getDefaultInstance();
        this.i = Collections.emptyList();
        this.j = Collections.emptyList();
    }

    public ProtoBuf.Expression build() {
        ProtoBuf.Expression protoBuf$Expression0 = this.buildPartial();
        if(!protoBuf$Expression0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Expression0);
        }
        return protoBuf$Expression0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public ProtoBuf.Expression buildPartial() {
        ProtoBuf.Expression protoBuf$Expression0 = new ProtoBuf.Expression(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        protoBuf$Expression0.flags_ = this.d;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        protoBuf$Expression0.valueParameterReference_ = this.e;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        protoBuf$Expression0.constantValue_ = this.f;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        protoBuf$Expression0.isInstanceType_ = this.g;
        if((v & 16) == 16) {
            v1 |= 16;
        }
        protoBuf$Expression0.isInstanceTypeId_ = this.h;
        if((this.c & 0x20) == 0x20) {
            this.i = Collections.unmodifiableList(this.i);
            this.c &= -33;
        }
        protoBuf$Expression0.andArgument_ = this.i;
        if((this.c & 0x40) == 0x40) {
            this.j = Collections.unmodifiableList(this.j);
            this.c &= -65;
        }
        protoBuf$Expression0.orArgument_ = this.j;
        protoBuf$Expression0.bitField0_ = v1;
        return protoBuf$Expression0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public k clone() {
        return new k().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public ProtoBuf.Expression getAndArgument(int v) {
        return (ProtoBuf.Expression)this.i.get(v);
    }

    public int getAndArgumentCount() {
        return this.i.size();
    }

    public ProtoBuf.Expression getDefaultInstanceForType() {
        return ProtoBuf.Expression.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.u
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Type getIsInstanceType() {
        return this.g;
    }

    public ProtoBuf.Expression getOrArgument(int v) {
        return (ProtoBuf.Expression)this.j.get(v);
    }

    public int getOrArgumentCount() {
        return this.j.size();
    }

    public boolean hasIsInstanceType() {
        return (this.c & 8) == 8;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.u
    public final boolean isInitialized() {
        if(this.hasIsInstanceType() && !this.getIsInstanceType().isInitialized()) {
            return false;
        }
        for(int v = 0; v < this.getAndArgumentCount(); ++v) {
            if(!this.getAndArgument(v).isInitialized()) {
                return false;
            }
        }
        for(int v1 = 0; v1 < this.getOrArgumentCount(); ++v1) {
            if(!this.getOrArgument(v1).isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public k mergeFrom(ProtoBuf.Expression protoBuf$Expression0) {
        if(protoBuf$Expression0 == ProtoBuf.Expression.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$Expression0.hasFlags()) {
            this.setFlags(protoBuf$Expression0.getFlags());
        }
        if(protoBuf$Expression0.hasValueParameterReference()) {
            this.setValueParameterReference(protoBuf$Expression0.getValueParameterReference());
        }
        if(protoBuf$Expression0.hasConstantValue()) {
            this.setConstantValue(protoBuf$Expression0.getConstantValue());
        }
        if(protoBuf$Expression0.hasIsInstanceType()) {
            this.mergeIsInstanceType(protoBuf$Expression0.getIsInstanceType());
        }
        if(protoBuf$Expression0.hasIsInstanceTypeId()) {
            this.setIsInstanceTypeId(protoBuf$Expression0.getIsInstanceTypeId());
        }
        if(!protoBuf$Expression0.andArgument_.isEmpty()) {
            if(this.i.isEmpty()) {
                this.i = protoBuf$Expression0.andArgument_;
                this.c &= -33;
            }
            else {
                if((this.c & 0x20) != 0x20) {
                    this.i = new ArrayList(this.i);
                    this.c |= 0x20;
                }
                this.i.addAll(protoBuf$Expression0.andArgument_);
            }
        }
        if(!protoBuf$Expression0.orArgument_.isEmpty()) {
            if(this.j.isEmpty()) {
                this.j = protoBuf$Expression0.orArgument_;
                this.c &= -65;
            }
            else {
                if((this.c & 0x40) != 0x40) {
                    this.j = new ArrayList(this.j);
                    this.c |= 0x40;
                }
                this.j.addAll(protoBuf$Expression0.orArgument_);
            }
        }
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$Expression0.unknownFields));
        return this;
    }

    public k mergeFrom(h h0, kotlin.reflect.jvm.internal.impl.protobuf.k k0) {
        ProtoBuf.Expression protoBuf$Expression1;
        ProtoBuf.Expression protoBuf$Expression0;
        try {
            try {
                protoBuf$Expression0 = null;
                protoBuf$Expression1 = (ProtoBuf.Expression)ProtoBuf.Expression.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.Expression protoBuf$Expression2 = (ProtoBuf.Expression)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Expression0 = protoBuf$Expression2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Expression0 != null) {
            this.mergeFrom(protoBuf$Expression0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Expression1 != null) {
            this.mergeFrom(protoBuf$Expression1);
        }
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public D mergeFrom(h h0, kotlin.reflect.jvm.internal.impl.protobuf.k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public b mergeFrom(h h0, kotlin.reflect.jvm.internal.impl.protobuf.k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p mergeFrom(GeneratedMessageLite generatedMessageLite0) {
        return this.mergeFrom(((ProtoBuf.Expression)generatedMessageLite0));
    }

    public k mergeIsInstanceType(ProtoBuf.Type protoBuf$Type0) {
        this.g = (this.c & 8) != 8 || this.g == ProtoBuf.Type.getDefaultInstance() ? protoBuf$Type0 : ProtoBuf.Type.newBuilder(this.g).mergeFrom(protoBuf$Type0).buildPartial();
        this.c |= 8;
        return this;
    }

    public k setConstantValue(ConstantValue protoBuf$Expression$ConstantValue0) {
        protoBuf$Expression$ConstantValue0.getClass();
        this.c |= 4;
        this.f = protoBuf$Expression$ConstantValue0;
        return this;
    }

    public k setFlags(int v) {
        this.c |= 1;
        this.d = v;
        return this;
    }

    public k setIsInstanceTypeId(int v) {
        this.c |= 16;
        this.h = v;
        return this;
    }

    public k setValueParameterReference(int v) {
        this.c |= 2;
        this.e = v;
        return this;
    }
}

