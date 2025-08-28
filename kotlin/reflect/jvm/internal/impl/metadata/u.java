package kotlin.reflect.jvm.internal.impl.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.X;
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

public final class u extends q implements X {
    public int e;
    public int f;
    public int g;
    public boolean h;
    public Variance i;
    public List j;
    public List k;

    public u() {
        super();
        this.i = Variance.INV;
        this.j = Collections.emptyList();
        this.k = Collections.emptyList();
    }

    public ProtoBuf.TypeParameter build() {
        ProtoBuf.TypeParameter protoBuf$TypeParameter0 = this.buildPartial();
        if(!protoBuf$TypeParameter0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$TypeParameter0);
        }
        return protoBuf$TypeParameter0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public E build() {
        return this.build();
    }

    public ProtoBuf.TypeParameter buildPartial() {
        ProtoBuf.TypeParameter protoBuf$TypeParameter0 = new ProtoBuf.TypeParameter(this, null);
        int v = this.e;
        int v1 = (v & 1) == 1 ? 1 : 0;
        protoBuf$TypeParameter0.id_ = this.f;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        protoBuf$TypeParameter0.name_ = this.g;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        protoBuf$TypeParameter0.reified_ = this.h;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        protoBuf$TypeParameter0.variance_ = this.i;
        if((this.e & 16) == 16) {
            this.j = Collections.unmodifiableList(this.j);
            this.e &= -17;
        }
        protoBuf$TypeParameter0.upperBound_ = this.j;
        if((this.e & 0x20) == 0x20) {
            this.k = Collections.unmodifiableList(this.k);
            this.e &= -33;
        }
        protoBuf$TypeParameter0.upperBoundId_ = this.k;
        protoBuf$TypeParameter0.bitField0_ = v1;
        return protoBuf$TypeParameter0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public Object clone() {
        return this.clone();
    }

    public u clone() {
        return new u().mergeFrom(this.buildPartial());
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

    public ProtoBuf.TypeParameter getDefaultInstanceForType() {
        return ProtoBuf.TypeParameter.getDefaultInstance();
    }

    @Override  // k8.X, kotlin.reflect.jvm.internal.impl.protobuf.p, kotlin.reflect.jvm.internal.impl.protobuf.s
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Type getUpperBound(int v) {
        return (ProtoBuf.Type)this.j.get(v);
    }

    public int getUpperBoundCount() {
        return this.j.size();
    }

    public boolean hasId() {
        return (this.e & 1) == 1;
    }

    public boolean hasName() {
        return (this.e & 2) == 2;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q, k8.X
    public final boolean isInitialized() {
        if(!this.hasId()) {
            return false;
        }
        if(!this.hasName()) {
            return false;
        }
        for(int v = 0; v < this.getUpperBoundCount(); ++v) {
            if(!this.getUpperBound(v).isInitialized()) {
                return false;
            }
        }
        return this.c.isInitialized();
    }

    public u mergeFrom(ProtoBuf.TypeParameter protoBuf$TypeParameter0) {
        if(protoBuf$TypeParameter0 == ProtoBuf.TypeParameter.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$TypeParameter0.hasId()) {
            this.setId(protoBuf$TypeParameter0.getId());
        }
        if(protoBuf$TypeParameter0.hasName()) {
            this.setName(protoBuf$TypeParameter0.getName());
        }
        if(protoBuf$TypeParameter0.hasReified()) {
            this.setReified(protoBuf$TypeParameter0.getReified());
        }
        if(protoBuf$TypeParameter0.hasVariance()) {
            this.setVariance(protoBuf$TypeParameter0.getVariance());
        }
        if(!protoBuf$TypeParameter0.upperBound_.isEmpty()) {
            if(this.j.isEmpty()) {
                this.j = protoBuf$TypeParameter0.upperBound_;
                this.e &= -17;
            }
            else {
                if((this.e & 16) != 16) {
                    this.j = new ArrayList(this.j);
                    this.e |= 16;
                }
                this.j.addAll(protoBuf$TypeParameter0.upperBound_);
            }
        }
        if(!protoBuf$TypeParameter0.upperBoundId_.isEmpty()) {
            if(this.k.isEmpty()) {
                this.k = protoBuf$TypeParameter0.upperBoundId_;
                this.e &= -33;
            }
            else {
                if((this.e & 0x20) != 0x20) {
                    this.k = new ArrayList(this.k);
                    this.e |= 0x20;
                }
                this.k.addAll(protoBuf$TypeParameter0.upperBoundId_);
            }
        }
        this.a(protoBuf$TypeParameter0);
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$TypeParameter0.unknownFields));
        return this;
    }

    public u mergeFrom(h h0, k k0) {
        ProtoBuf.TypeParameter protoBuf$TypeParameter1;
        ProtoBuf.TypeParameter protoBuf$TypeParameter0;
        try {
            try {
                protoBuf$TypeParameter0 = null;
                protoBuf$TypeParameter1 = (ProtoBuf.TypeParameter)ProtoBuf.TypeParameter.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.TypeParameter protoBuf$TypeParameter2 = (ProtoBuf.TypeParameter)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$TypeParameter0 = protoBuf$TypeParameter2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$TypeParameter0 != null) {
            this.mergeFrom(protoBuf$TypeParameter0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$TypeParameter1 != null) {
            this.mergeFrom(protoBuf$TypeParameter1);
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
        return this.mergeFrom(((ProtoBuf.TypeParameter)generatedMessageLite0));
    }

    public u setId(int v) {
        this.e |= 1;
        this.f = v;
        return this;
    }

    public u setName(int v) {
        this.e |= 2;
        this.g = v;
        return this;
    }

    public u setReified(boolean z) {
        this.e |= 4;
        this.h = z;
        return this;
    }

    public u setVariance(Variance protoBuf$TypeParameter$Variance0) {
        protoBuf$TypeParameter$Variance0.getClass();
        this.e |= 8;
        this.i = protoBuf$TypeParameter$Variance0;
        return this;
    }
}

