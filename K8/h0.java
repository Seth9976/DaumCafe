package k8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class h0 extends p implements i0 {
    public int c;
    public List d;

    public h0() {
        super();
        this.d = Collections.emptyList();
    }

    public ProtoBuf.VersionRequirementTable build() {
        ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0 = this.buildPartial();
        if(!protoBuf$VersionRequirementTable0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$VersionRequirementTable0);
        }
        return protoBuf$VersionRequirementTable0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public ProtoBuf.VersionRequirementTable buildPartial() {
        ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0 = new ProtoBuf.VersionRequirementTable(this, null);
        if((this.c & 1) == 1) {
            this.d = Collections.unmodifiableList(this.d);
            this.c &= -2;
        }
        ProtoBuf.VersionRequirementTable.access$22302(protoBuf$VersionRequirementTable0, this.d);
        return protoBuf$VersionRequirementTable0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public h0 clone() {
        return new h0().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public ProtoBuf.VersionRequirementTable getDefaultInstanceForType() {
        return ProtoBuf.VersionRequirementTable.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.i0
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.i0
    public final boolean isInitialized() {
        return true;
    }

    public h0 mergeFrom(ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0) {
        if(protoBuf$VersionRequirementTable0 == ProtoBuf.VersionRequirementTable.getDefaultInstance()) {
            return this;
        }
        if(!ProtoBuf.VersionRequirementTable.access$22300(protoBuf$VersionRequirementTable0).isEmpty()) {
            if(this.d.isEmpty()) {
                this.d = ProtoBuf.VersionRequirementTable.access$22300(protoBuf$VersionRequirementTable0);
                this.c &= -2;
            }
            else {
                if((this.c & 1) != 1) {
                    this.d = new ArrayList(this.d);
                    this.c |= 1;
                }
                this.d.addAll(ProtoBuf.VersionRequirementTable.access$22300(protoBuf$VersionRequirementTable0));
            }
        }
        this.setUnknownFields(this.getUnknownFields().concat(ProtoBuf.VersionRequirementTable.access$22400(protoBuf$VersionRequirementTable0)));
        return this;
    }

    public h0 mergeFrom(h h0, k k0) {
        ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable1;
        ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0;
        try {
            try {
                protoBuf$VersionRequirementTable0 = null;
                protoBuf$VersionRequirementTable1 = (ProtoBuf.VersionRequirementTable)ProtoBuf.VersionRequirementTable.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable2 = (ProtoBuf.VersionRequirementTable)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$VersionRequirementTable0 = protoBuf$VersionRequirementTable2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$VersionRequirementTable0 != null) {
            this.mergeFrom(protoBuf$VersionRequirementTable0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$VersionRequirementTable1 != null) {
            this.mergeFrom(protoBuf$VersionRequirementTable1);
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
        return this.mergeFrom(((ProtoBuf.VersionRequirementTable)generatedMessageLite0));
    }
}

