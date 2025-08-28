package k8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class m extends p implements n {
    public int c;
    public List d;

    public m() {
        super();
        this.d = Collections.emptyList();
    }

    public ProtoBuf.Contract build() {
        ProtoBuf.Contract protoBuf$Contract0 = this.buildPartial();
        if(!protoBuf$Contract0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Contract0);
        }
        return protoBuf$Contract0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public ProtoBuf.Contract buildPartial() {
        ProtoBuf.Contract protoBuf$Contract0 = new ProtoBuf.Contract(this, null);
        if((this.c & 1) == 1) {
            this.d = Collections.unmodifiableList(this.d);
            this.c &= -2;
        }
        ProtoBuf.Contract.access$23702(protoBuf$Contract0, this.d);
        return protoBuf$Contract0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public m clone() {
        return new m().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public ProtoBuf.Contract getDefaultInstanceForType() {
        return ProtoBuf.Contract.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.n
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Effect getEffect(int v) {
        return (ProtoBuf.Effect)this.d.get(v);
    }

    public int getEffectCount() {
        return this.d.size();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.n
    public final boolean isInitialized() {
        for(int v = 0; v < this.getEffectCount(); ++v) {
            if(!this.getEffect(v).isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public m mergeFrom(ProtoBuf.Contract protoBuf$Contract0) {
        if(protoBuf$Contract0 == ProtoBuf.Contract.getDefaultInstance()) {
            return this;
        }
        if(!ProtoBuf.Contract.access$23700(protoBuf$Contract0).isEmpty()) {
            if(this.d.isEmpty()) {
                this.d = ProtoBuf.Contract.access$23700(protoBuf$Contract0);
                this.c &= -2;
            }
            else {
                if((this.c & 1) != 1) {
                    this.d = new ArrayList(this.d);
                    this.c |= 1;
                }
                this.d.addAll(ProtoBuf.Contract.access$23700(protoBuf$Contract0));
            }
        }
        this.setUnknownFields(this.getUnknownFields().concat(ProtoBuf.Contract.access$23800(protoBuf$Contract0)));
        return this;
    }

    public m mergeFrom(h h0, k k0) {
        ProtoBuf.Contract protoBuf$Contract1;
        ProtoBuf.Contract protoBuf$Contract0;
        try {
            try {
                protoBuf$Contract0 = null;
                protoBuf$Contract1 = (ProtoBuf.Contract)ProtoBuf.Contract.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.Contract protoBuf$Contract2 = (ProtoBuf.Contract)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Contract0 = protoBuf$Contract2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Contract0 != null) {
            this.mergeFrom(protoBuf$Contract0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Contract1 != null) {
            this.mergeFrom(protoBuf$Contract1);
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
        return this.mergeFrom(((ProtoBuf.Contract)generatedMessageLite0));
    }
}

