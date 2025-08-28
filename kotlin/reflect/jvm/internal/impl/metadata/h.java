package kotlin.reflect.jvm.internal.impl.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class h extends p implements k8.p {
    public int c;
    public EffectType d;
    public List e;
    public ProtoBuf.Expression f;
    public InvocationKind g;

    public h() {
        super();
        this.d = EffectType.RETURNS_CONSTANT;
        this.e = Collections.emptyList();
        this.f = ProtoBuf.Expression.getDefaultInstance();
        this.g = InvocationKind.AT_MOST_ONCE;
    }

    public ProtoBuf.Effect build() {
        ProtoBuf.Effect protoBuf$Effect0 = this.buildPartial();
        if(!protoBuf$Effect0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Effect0);
        }
        return protoBuf$Effect0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public ProtoBuf.Effect buildPartial() {
        ProtoBuf.Effect protoBuf$Effect0 = new ProtoBuf.Effect(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        protoBuf$Effect0.effectType_ = this.d;
        if((this.c & 2) == 2) {
            this.e = Collections.unmodifiableList(this.e);
            this.c &= -3;
        }
        protoBuf$Effect0.effectConstructorArgument_ = this.e;
        if((v & 4) == 4) {
            v1 |= 2;
        }
        protoBuf$Effect0.conclusionOfConditionalEffect_ = this.f;
        if((v & 8) == 8) {
            v1 |= 4;
        }
        protoBuf$Effect0.kind_ = this.g;
        protoBuf$Effect0.bitField0_ = v1;
        return protoBuf$Effect0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public h clone() {
        return new h().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public ProtoBuf.Expression getConclusionOfConditionalEffect() {
        return this.f;
    }

    public ProtoBuf.Effect getDefaultInstanceForType() {
        return ProtoBuf.Effect.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.p
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Expression getEffectConstructorArgument(int v) {
        return (ProtoBuf.Expression)this.e.get(v);
    }

    public int getEffectConstructorArgumentCount() {
        return this.e.size();
    }

    public boolean hasConclusionOfConditionalEffect() {
        return (this.c & 4) == 4;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.p
    public final boolean isInitialized() {
        for(int v = 0; v < this.getEffectConstructorArgumentCount(); ++v) {
            if(!this.getEffectConstructorArgument(v).isInitialized()) {
                return false;
            }
        }
        return !this.hasConclusionOfConditionalEffect() || this.getConclusionOfConditionalEffect().isInitialized();
    }

    public h mergeConclusionOfConditionalEffect(ProtoBuf.Expression protoBuf$Expression0) {
        this.f = (this.c & 4) != 4 || this.f == ProtoBuf.Expression.getDefaultInstance() ? protoBuf$Expression0 : ProtoBuf.Expression.newBuilder(this.f).mergeFrom(protoBuf$Expression0).buildPartial();
        this.c |= 4;
        return this;
    }

    public h mergeFrom(ProtoBuf.Effect protoBuf$Effect0) {
        if(protoBuf$Effect0 == ProtoBuf.Effect.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$Effect0.hasEffectType()) {
            this.setEffectType(protoBuf$Effect0.getEffectType());
        }
        if(!protoBuf$Effect0.effectConstructorArgument_.isEmpty()) {
            if(this.e.isEmpty()) {
                this.e = protoBuf$Effect0.effectConstructorArgument_;
                this.c &= -3;
            }
            else {
                if((this.c & 2) != 2) {
                    this.e = new ArrayList(this.e);
                    this.c |= 2;
                }
                this.e.addAll(protoBuf$Effect0.effectConstructorArgument_);
            }
        }
        if(protoBuf$Effect0.hasConclusionOfConditionalEffect()) {
            this.mergeConclusionOfConditionalEffect(protoBuf$Effect0.getConclusionOfConditionalEffect());
        }
        if(protoBuf$Effect0.hasKind()) {
            this.setKind(protoBuf$Effect0.getKind());
        }
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$Effect0.unknownFields));
        return this;
    }

    public h mergeFrom(kotlin.reflect.jvm.internal.impl.protobuf.h h0, k k0) {
        ProtoBuf.Effect protoBuf$Effect1;
        ProtoBuf.Effect protoBuf$Effect0;
        try {
            try {
                protoBuf$Effect0 = null;
                protoBuf$Effect1 = (ProtoBuf.Effect)ProtoBuf.Effect.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.Effect protoBuf$Effect2 = (ProtoBuf.Effect)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Effect0 = protoBuf$Effect2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Effect0 != null) {
            this.mergeFrom(protoBuf$Effect0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Effect1 != null) {
            this.mergeFrom(protoBuf$Effect1);
        }
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public D mergeFrom(kotlin.reflect.jvm.internal.impl.protobuf.h h0, k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public b mergeFrom(kotlin.reflect.jvm.internal.impl.protobuf.h h0, k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p mergeFrom(GeneratedMessageLite generatedMessageLite0) {
        return this.mergeFrom(((ProtoBuf.Effect)generatedMessageLite0));
    }

    public h setEffectType(EffectType protoBuf$Effect$EffectType0) {
        protoBuf$Effect$EffectType0.getClass();
        this.c |= 1;
        this.d = protoBuf$Effect$EffectType0;
        return this;
    }

    public h setKind(InvocationKind protoBuf$Effect$InvocationKind0) {
        protoBuf$Effect$InvocationKind0.getClass();
        this.c |= 8;
        this.g = protoBuf$Effect$InvocationKind0;
        return this;
    }
}

