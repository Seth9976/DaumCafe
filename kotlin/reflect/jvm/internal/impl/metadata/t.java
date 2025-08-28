package kotlin.reflect.jvm.internal.impl.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.V;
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

public final class t extends q implements V {
    public int e;
    public List f;
    public boolean g;
    public int h;
    public ProtoBuf.Type i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public ProtoBuf.Type o;
    public int p;
    public ProtoBuf.Type q;
    public int r;
    public int s;

    public t() {
        super();
        this.f = Collections.emptyList();
        this.i = ProtoBuf.Type.getDefaultInstance();
        this.o = ProtoBuf.Type.getDefaultInstance();
        this.q = ProtoBuf.Type.getDefaultInstance();
    }

    public ProtoBuf.Type build() {
        ProtoBuf.Type protoBuf$Type0 = this.buildPartial();
        if(!protoBuf$Type0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Type0);
        }
        return protoBuf$Type0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public E build() {
        return this.build();
    }

    public ProtoBuf.Type buildPartial() {
        ProtoBuf.Type protoBuf$Type0 = new ProtoBuf.Type(this, null);
        int v = this.e;
        int v1 = 1;
        if((v & 1) == 1) {
            this.f = Collections.unmodifiableList(this.f);
            this.e &= -2;
        }
        protoBuf$Type0.argument_ = this.f;
        if((v & 2) != 2) {
            v1 = 0;
        }
        protoBuf$Type0.nullable_ = this.g;
        if((v & 4) == 4) {
            v1 |= 2;
        }
        protoBuf$Type0.flexibleTypeCapabilitiesId_ = this.h;
        if((v & 8) == 8) {
            v1 |= 4;
        }
        protoBuf$Type0.flexibleUpperBound_ = this.i;
        if((v & 16) == 16) {
            v1 |= 8;
        }
        protoBuf$Type0.flexibleUpperBoundId_ = this.j;
        if((v & 0x20) == 0x20) {
            v1 |= 16;
        }
        protoBuf$Type0.className_ = this.k;
        if((v & 0x40) == 0x40) {
            v1 |= 0x20;
        }
        protoBuf$Type0.typeParameter_ = this.l;
        if((v & 0x80) == 0x80) {
            v1 |= 0x40;
        }
        protoBuf$Type0.typeParameterName_ = this.m;
        if((v & 0x100) == 0x100) {
            v1 |= 0x80;
        }
        protoBuf$Type0.typeAliasName_ = this.n;
        if((v & 0x200) == 0x200) {
            v1 |= 0x100;
        }
        protoBuf$Type0.outerType_ = this.o;
        if((v & 0x400) == 0x400) {
            v1 |= 0x200;
        }
        protoBuf$Type0.outerTypeId_ = this.p;
        if((v & 0x800) == 0x800) {
            v1 |= 0x400;
        }
        protoBuf$Type0.abbreviatedType_ = this.q;
        if((v & 0x1000) == 0x1000) {
            v1 |= 0x800;
        }
        protoBuf$Type0.abbreviatedTypeId_ = this.r;
        if((v & 0x2000) == 0x2000) {
            v1 |= 0x1000;
        }
        protoBuf$Type0.flags_ = this.s;
        protoBuf$Type0.bitField0_ = v1;
        return protoBuf$Type0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public Object clone() {
        return this.clone();
    }

    public t clone() {
        return new t().mergeFrom(this.buildPartial());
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

    public ProtoBuf.Type getAbbreviatedType() {
        return this.q;
    }

    public Argument getArgument(int v) {
        return (Argument)this.f.get(v);
    }

    public int getArgumentCount() {
        return this.f.size();
    }

    public ProtoBuf.Type getDefaultInstanceForType() {
        return ProtoBuf.Type.getDefaultInstance();
    }

    @Override  // k8.V, kotlin.reflect.jvm.internal.impl.protobuf.p, kotlin.reflect.jvm.internal.impl.protobuf.s
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Type getFlexibleUpperBound() {
        return this.i;
    }

    public ProtoBuf.Type getOuterType() {
        return this.o;
    }

    public boolean hasAbbreviatedType() {
        return (this.e & 0x800) == 0x800;
    }

    public boolean hasFlexibleUpperBound() {
        return (this.e & 8) == 8;
    }

    public boolean hasOuterType() {
        return (this.e & 0x200) == 0x200;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q, k8.V
    public final boolean isInitialized() {
        for(int v = 0; v < this.getArgumentCount(); ++v) {
            if(!this.getArgument(v).isInitialized()) {
                return false;
            }
        }
        if(this.hasFlexibleUpperBound() && !this.getFlexibleUpperBound().isInitialized()) {
            return false;
        }
        if(this.hasOuterType() && !this.getOuterType().isInitialized()) {
            return false;
        }
        return !this.hasAbbreviatedType() || this.getAbbreviatedType().isInitialized() ? this.c.isInitialized() : false;
    }

    public t mergeAbbreviatedType(ProtoBuf.Type protoBuf$Type0) {
        this.q = (this.e & 0x800) != 0x800 || this.q == ProtoBuf.Type.getDefaultInstance() ? protoBuf$Type0 : ProtoBuf.Type.newBuilder(this.q).mergeFrom(protoBuf$Type0).buildPartial();
        this.e |= 0x800;
        return this;
    }

    public t mergeFlexibleUpperBound(ProtoBuf.Type protoBuf$Type0) {
        this.i = (this.e & 8) != 8 || this.i == ProtoBuf.Type.getDefaultInstance() ? protoBuf$Type0 : ProtoBuf.Type.newBuilder(this.i).mergeFrom(protoBuf$Type0).buildPartial();
        this.e |= 8;
        return this;
    }

    public t mergeFrom(ProtoBuf.Type protoBuf$Type0) {
        if(protoBuf$Type0 == ProtoBuf.Type.getDefaultInstance()) {
            return this;
        }
        if(!protoBuf$Type0.argument_.isEmpty()) {
            if(this.f.isEmpty()) {
                this.f = protoBuf$Type0.argument_;
                this.e &= -2;
            }
            else {
                if((this.e & 1) != 1) {
                    this.f = new ArrayList(this.f);
                    this.e |= 1;
                }
                this.f.addAll(protoBuf$Type0.argument_);
            }
        }
        if(protoBuf$Type0.hasNullable()) {
            this.setNullable(protoBuf$Type0.getNullable());
        }
        if(protoBuf$Type0.hasFlexibleTypeCapabilitiesId()) {
            this.setFlexibleTypeCapabilitiesId(protoBuf$Type0.getFlexibleTypeCapabilitiesId());
        }
        if(protoBuf$Type0.hasFlexibleUpperBound()) {
            this.mergeFlexibleUpperBound(protoBuf$Type0.getFlexibleUpperBound());
        }
        if(protoBuf$Type0.hasFlexibleUpperBoundId()) {
            this.setFlexibleUpperBoundId(protoBuf$Type0.getFlexibleUpperBoundId());
        }
        if(protoBuf$Type0.hasClassName()) {
            this.setClassName(protoBuf$Type0.getClassName());
        }
        if(protoBuf$Type0.hasTypeParameter()) {
            this.setTypeParameter(protoBuf$Type0.getTypeParameter());
        }
        if(protoBuf$Type0.hasTypeParameterName()) {
            this.setTypeParameterName(protoBuf$Type0.getTypeParameterName());
        }
        if(protoBuf$Type0.hasTypeAliasName()) {
            this.setTypeAliasName(protoBuf$Type0.getTypeAliasName());
        }
        if(protoBuf$Type0.hasOuterType()) {
            this.mergeOuterType(protoBuf$Type0.getOuterType());
        }
        if(protoBuf$Type0.hasOuterTypeId()) {
            this.setOuterTypeId(protoBuf$Type0.getOuterTypeId());
        }
        if(protoBuf$Type0.hasAbbreviatedType()) {
            this.mergeAbbreviatedType(protoBuf$Type0.getAbbreviatedType());
        }
        if(protoBuf$Type0.hasAbbreviatedTypeId()) {
            this.setAbbreviatedTypeId(protoBuf$Type0.getAbbreviatedTypeId());
        }
        if(protoBuf$Type0.hasFlags()) {
            this.setFlags(protoBuf$Type0.getFlags());
        }
        this.a(protoBuf$Type0);
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$Type0.unknownFields));
        return this;
    }

    public t mergeFrom(h h0, k k0) {
        ProtoBuf.Type protoBuf$Type1;
        ProtoBuf.Type protoBuf$Type0;
        try {
            try {
                protoBuf$Type0 = null;
                protoBuf$Type1 = (ProtoBuf.Type)ProtoBuf.Type.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.Type protoBuf$Type2 = (ProtoBuf.Type)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Type0 = protoBuf$Type2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Type0 != null) {
            this.mergeFrom(protoBuf$Type0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Type1 != null) {
            this.mergeFrom(protoBuf$Type1);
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
        return this.mergeFrom(((ProtoBuf.Type)generatedMessageLite0));
    }

    public t mergeOuterType(ProtoBuf.Type protoBuf$Type0) {
        this.o = (this.e & 0x200) != 0x200 || this.o == ProtoBuf.Type.getDefaultInstance() ? protoBuf$Type0 : ProtoBuf.Type.newBuilder(this.o).mergeFrom(protoBuf$Type0).buildPartial();
        this.e |= 0x200;
        return this;
    }

    public t setAbbreviatedTypeId(int v) {
        this.e |= 0x1000;
        this.r = v;
        return this;
    }

    public t setClassName(int v) {
        this.e |= 0x20;
        this.k = v;
        return this;
    }

    public t setFlags(int v) {
        this.e |= 0x2000;
        this.s = v;
        return this;
    }

    public t setFlexibleTypeCapabilitiesId(int v) {
        this.e |= 4;
        this.h = v;
        return this;
    }

    public t setFlexibleUpperBoundId(int v) {
        this.e |= 16;
        this.j = v;
        return this;
    }

    public t setNullable(boolean z) {
        this.e |= 2;
        this.g = z;
        return this;
    }

    public t setOuterTypeId(int v) {
        this.e |= 0x400;
        this.p = v;
        return this;
    }

    public t setTypeAliasName(int v) {
        this.e |= 0x100;
        this.n = v;
        return this;
    }

    public t setTypeParameter(int v) {
        this.e |= 0x40;
        this.l = v;
        return this;
    }

    public t setTypeParameterName(int v) {
        this.e |= 0x80;
        this.m = v;
        return this;
    }
}

