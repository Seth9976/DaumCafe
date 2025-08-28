package kotlin.reflect.jvm.internal.impl.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.e;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class f extends p implements e {
    public int c;
    public int d;
    public List e;

    public f() {
        super();
        this.e = Collections.emptyList();
    }

    public ProtoBuf.Annotation build() {
        ProtoBuf.Annotation protoBuf$Annotation0 = this.buildPartial();
        if(!protoBuf$Annotation0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Annotation0);
        }
        return protoBuf$Annotation0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public ProtoBuf.Annotation buildPartial() {
        ProtoBuf.Annotation protoBuf$Annotation0 = new ProtoBuf.Annotation(this, null);
        int v = (this.c & 1) == 1 ? 1 : 0;
        protoBuf$Annotation0.id_ = this.d;
        if((this.c & 2) == 2) {
            this.e = Collections.unmodifiableList(this.e);
            this.c &= -3;
        }
        protoBuf$Annotation0.argument_ = this.e;
        protoBuf$Annotation0.bitField0_ = v;
        return protoBuf$Annotation0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public f clone() {
        return new f().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public Argument getArgument(int v) {
        return (Argument)this.e.get(v);
    }

    public int getArgumentCount() {
        return this.e.size();
    }

    public ProtoBuf.Annotation getDefaultInstanceForType() {
        return ProtoBuf.Annotation.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.e
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public boolean hasId() {
        return (this.c & 1) == 1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.e
    public final boolean isInitialized() {
        if(!this.hasId()) {
            return false;
        }
        for(int v = 0; v < this.getArgumentCount(); ++v) {
            if(!this.getArgument(v).isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public f mergeFrom(ProtoBuf.Annotation protoBuf$Annotation0) {
        if(protoBuf$Annotation0 == ProtoBuf.Annotation.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$Annotation0.hasId()) {
            this.setId(protoBuf$Annotation0.getId());
        }
        if(!protoBuf$Annotation0.argument_.isEmpty()) {
            if(this.e.isEmpty()) {
                this.e = protoBuf$Annotation0.argument_;
                this.c &= -3;
            }
            else {
                if((this.c & 2) != 2) {
                    this.e = new ArrayList(this.e);
                    this.c |= 2;
                }
                this.e.addAll(protoBuf$Annotation0.argument_);
            }
        }
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$Annotation0.unknownFields));
        return this;
    }

    public f mergeFrom(h h0, k k0) {
        ProtoBuf.Annotation protoBuf$Annotation1;
        ProtoBuf.Annotation protoBuf$Annotation0;
        try {
            try {
                protoBuf$Annotation0 = null;
                protoBuf$Annotation1 = (ProtoBuf.Annotation)ProtoBuf.Annotation.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.Annotation protoBuf$Annotation2 = (ProtoBuf.Annotation)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Annotation0 = protoBuf$Annotation2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Annotation0 != null) {
            this.mergeFrom(protoBuf$Annotation0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Annotation1 != null) {
            this.mergeFrom(protoBuf$Annotation1);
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
        return this.mergeFrom(((ProtoBuf.Annotation)generatedMessageLite0));
    }

    public f setId(int v) {
        this.c |= 1;
        this.d = v;
        return this;
    }
}

