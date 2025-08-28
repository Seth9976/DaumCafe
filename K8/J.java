package k8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import kotlin.reflect.jvm.internal.impl.protobuf.q;

public final class j extends q implements k {
    public int e;
    public int f;
    public List g;
    public List h;

    public j() {
        super();
        this.f = 6;
        this.g = Collections.emptyList();
        this.h = Collections.emptyList();
    }

    public ProtoBuf.Constructor build() {
        ProtoBuf.Constructor protoBuf$Constructor0 = this.buildPartial();
        if(!protoBuf$Constructor0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Constructor0);
        }
        return protoBuf$Constructor0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public E build() {
        return this.build();
    }

    public ProtoBuf.Constructor buildPartial() {
        ProtoBuf.Constructor protoBuf$Constructor0 = new ProtoBuf.Constructor(this, null);
        int v = (this.e & 1) == 1 ? 1 : 0;
        ProtoBuf.Constructor.access$13502(protoBuf$Constructor0, this.f);
        if((this.e & 2) == 2) {
            this.g = Collections.unmodifiableList(this.g);
            this.e &= -3;
        }
        ProtoBuf.Constructor.access$13602(protoBuf$Constructor0, this.g);
        if((this.e & 4) == 4) {
            this.h = Collections.unmodifiableList(this.h);
            this.e &= -5;
        }
        ProtoBuf.Constructor.access$13702(protoBuf$Constructor0, this.h);
        ProtoBuf.Constructor.access$13802(protoBuf$Constructor0, v);
        return protoBuf$Constructor0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public Object clone() {
        return this.clone();
    }

    public j clone() {
        return new j().mergeFrom(this.buildPartial());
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

    public ProtoBuf.Constructor getDefaultInstanceForType() {
        return ProtoBuf.Constructor.getDefaultInstance();
    }

    @Override  // k8.k, kotlin.reflect.jvm.internal.impl.protobuf.p, kotlin.reflect.jvm.internal.impl.protobuf.s
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.ValueParameter getValueParameter(int v) {
        return (ProtoBuf.ValueParameter)this.g.get(v);
    }

    public int getValueParameterCount() {
        return this.g.size();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q, k8.k
    public final boolean isInitialized() {
        for(int v = 0; v < this.getValueParameterCount(); ++v) {
            if(!this.getValueParameter(v).isInitialized()) {
                return false;
            }
        }
        return this.c.isInitialized();
    }

    public j mergeFrom(ProtoBuf.Constructor protoBuf$Constructor0) {
        if(protoBuf$Constructor0 == ProtoBuf.Constructor.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$Constructor0.hasFlags()) {
            this.setFlags(protoBuf$Constructor0.getFlags());
        }
        if(!ProtoBuf.Constructor.access$13600(protoBuf$Constructor0).isEmpty()) {
            if(this.g.isEmpty()) {
                this.g = ProtoBuf.Constructor.access$13600(protoBuf$Constructor0);
                this.e &= -3;
            }
            else {
                if((this.e & 2) != 2) {
                    this.g = new ArrayList(this.g);
                    this.e |= 2;
                }
                this.g.addAll(ProtoBuf.Constructor.access$13600(protoBuf$Constructor0));
            }
        }
        if(!ProtoBuf.Constructor.access$13700(protoBuf$Constructor0).isEmpty()) {
            if(this.h.isEmpty()) {
                this.h = ProtoBuf.Constructor.access$13700(protoBuf$Constructor0);
                this.e &= -5;
            }
            else {
                if((this.e & 4) != 4) {
                    this.h = new ArrayList(this.h);
                    this.e |= 4;
                }
                this.h.addAll(ProtoBuf.Constructor.access$13700(protoBuf$Constructor0));
            }
        }
        this.a(protoBuf$Constructor0);
        this.setUnknownFields(this.getUnknownFields().concat(ProtoBuf.Constructor.access$13900(protoBuf$Constructor0)));
        return this;
    }

    public j mergeFrom(h h0, kotlin.reflect.jvm.internal.impl.protobuf.k k0) {
        ProtoBuf.Constructor protoBuf$Constructor1;
        ProtoBuf.Constructor protoBuf$Constructor0;
        try {
            try {
                protoBuf$Constructor0 = null;
                protoBuf$Constructor1 = (ProtoBuf.Constructor)ProtoBuf.Constructor.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.Constructor protoBuf$Constructor2 = (ProtoBuf.Constructor)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Constructor0 = protoBuf$Constructor2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Constructor0 != null) {
            this.mergeFrom(protoBuf$Constructor0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Constructor1 != null) {
            this.mergeFrom(protoBuf$Constructor1);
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
        return this.mergeFrom(((ProtoBuf.Constructor)generatedMessageLite0));
    }

    public j setFlags(int v) {
        this.e |= 1;
        this.f = v;
        return this;
    }
}

