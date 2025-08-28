package kotlin.reflect.jvm.internal.impl.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.L;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class m extends p implements L {
    public int c;
    public List d;

    public m() {
        super();
        this.d = Collections.emptyList();
    }

    public ProtoBuf.QualifiedNameTable build() {
        ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable0 = this.buildPartial();
        if(!protoBuf$QualifiedNameTable0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$QualifiedNameTable0);
        }
        return protoBuf$QualifiedNameTable0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public ProtoBuf.QualifiedNameTable buildPartial() {
        ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable0 = new ProtoBuf.QualifiedNameTable(this, null);
        if((this.c & 1) == 1) {
            this.d = Collections.unmodifiableList(this.d);
            this.c &= -2;
        }
        protoBuf$QualifiedNameTable0.qualifiedName_ = this.d;
        return protoBuf$QualifiedNameTable0;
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

    public ProtoBuf.QualifiedNameTable getDefaultInstanceForType() {
        return ProtoBuf.QualifiedNameTable.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.L
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public QualifiedName getQualifiedName(int v) {
        return (QualifiedName)this.d.get(v);
    }

    public int getQualifiedNameCount() {
        return this.d.size();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.L
    public final boolean isInitialized() {
        for(int v = 0; v < this.getQualifiedNameCount(); ++v) {
            if(!this.getQualifiedName(v).isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public m mergeFrom(ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable0) {
        if(protoBuf$QualifiedNameTable0 == ProtoBuf.QualifiedNameTable.getDefaultInstance()) {
            return this;
        }
        if(!protoBuf$QualifiedNameTable0.qualifiedName_.isEmpty()) {
            if(this.d.isEmpty()) {
                this.d = protoBuf$QualifiedNameTable0.qualifiedName_;
                this.c &= -2;
            }
            else {
                if((this.c & 1) != 1) {
                    this.d = new ArrayList(this.d);
                    this.c |= 1;
                }
                this.d.addAll(protoBuf$QualifiedNameTable0.qualifiedName_);
            }
        }
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$QualifiedNameTable0.unknownFields));
        return this;
    }

    public m mergeFrom(h h0, k k0) {
        ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable1;
        ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable0;
        try {
            try {
                protoBuf$QualifiedNameTable0 = null;
                protoBuf$QualifiedNameTable1 = (ProtoBuf.QualifiedNameTable)ProtoBuf.QualifiedNameTable.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable2 = (ProtoBuf.QualifiedNameTable)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$QualifiedNameTable0 = protoBuf$QualifiedNameTable2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$QualifiedNameTable0 != null) {
            this.mergeFrom(protoBuf$QualifiedNameTable0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$QualifiedNameTable1 != null) {
            this.mergeFrom(protoBuf$QualifiedNameTable1);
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
        return this.mergeFrom(((ProtoBuf.QualifiedNameTable)generatedMessageLite0));
    }
}

