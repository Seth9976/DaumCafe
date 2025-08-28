package kotlin.reflect.jvm.internal.impl.metadata;

import k8.K;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class o extends p implements K {
    public int c;
    public int d;
    public int e;
    public Kind f;

    public o() {
        super();
        this.d = -1;
        this.f = Kind.PACKAGE;
    }

    public QualifiedName build() {
        QualifiedName protoBuf$QualifiedNameTable$QualifiedName0 = this.buildPartial();
        if(!protoBuf$QualifiedNameTable$QualifiedName0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$QualifiedNameTable$QualifiedName0);
        }
        return protoBuf$QualifiedNameTable$QualifiedName0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public QualifiedName buildPartial() {
        QualifiedName protoBuf$QualifiedNameTable$QualifiedName0 = new QualifiedName(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        protoBuf$QualifiedNameTable$QualifiedName0.parentQualifiedName_ = this.d;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        protoBuf$QualifiedNameTable$QualifiedName0.shortName_ = this.e;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        protoBuf$QualifiedNameTable$QualifiedName0.kind_ = this.f;
        protoBuf$QualifiedNameTable$QualifiedName0.bitField0_ = v1;
        return protoBuf$QualifiedNameTable$QualifiedName0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public o clone() {
        return new o().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public QualifiedName getDefaultInstanceForType() {
        return QualifiedName.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.K
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public boolean hasShortName() {
        return (this.c & 2) == 2;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.K
    public final boolean isInitialized() {
        return this.hasShortName();
    }

    public o mergeFrom(QualifiedName protoBuf$QualifiedNameTable$QualifiedName0) {
        if(protoBuf$QualifiedNameTable$QualifiedName0 == QualifiedName.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$QualifiedNameTable$QualifiedName0.hasParentQualifiedName()) {
            this.setParentQualifiedName(protoBuf$QualifiedNameTable$QualifiedName0.getParentQualifiedName());
        }
        if(protoBuf$QualifiedNameTable$QualifiedName0.hasShortName()) {
            this.setShortName(protoBuf$QualifiedNameTable$QualifiedName0.getShortName());
        }
        if(protoBuf$QualifiedNameTable$QualifiedName0.hasKind()) {
            this.setKind(protoBuf$QualifiedNameTable$QualifiedName0.getKind());
        }
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$QualifiedNameTable$QualifiedName0.unknownFields));
        return this;
    }

    public o mergeFrom(h h0, k k0) {
        QualifiedName protoBuf$QualifiedNameTable$QualifiedName1;
        QualifiedName protoBuf$QualifiedNameTable$QualifiedName0;
        try {
            try {
                protoBuf$QualifiedNameTable$QualifiedName0 = null;
                protoBuf$QualifiedNameTable$QualifiedName1 = (QualifiedName)QualifiedName.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                QualifiedName protoBuf$QualifiedNameTable$QualifiedName2 = (QualifiedName)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$QualifiedNameTable$QualifiedName0 = protoBuf$QualifiedNameTable$QualifiedName2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$QualifiedNameTable$QualifiedName0 != null) {
            this.mergeFrom(protoBuf$QualifiedNameTable$QualifiedName0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$QualifiedNameTable$QualifiedName1 != null) {
            this.mergeFrom(protoBuf$QualifiedNameTable$QualifiedName1);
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
        return this.mergeFrom(((QualifiedName)generatedMessageLite0));
    }

    public o setKind(Kind protoBuf$QualifiedNameTable$QualifiedName$Kind0) {
        protoBuf$QualifiedNameTable$QualifiedName$Kind0.getClass();
        this.c |= 4;
        this.f = protoBuf$QualifiedNameTable$QualifiedName$Kind0;
        return this;
    }

    public o setParentQualifiedName(int v) {
        this.c |= 1;
        this.d = v;
        return this;
    }

    public o setShortName(int v) {
        this.c |= 2;
        this.e = v;
        return this;
    }
}

