package kotlin.reflect.jvm.internal.impl.metadata;

import k8.f0;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class w extends p implements f0 {
    public int c;
    public int d;
    public int e;
    public Level f;
    public int g;
    public int h;
    public VersionKind i;

    public w() {
        super();
        this.f = Level.ERROR;
        this.i = VersionKind.LANGUAGE_VERSION;
    }

    public ProtoBuf.VersionRequirement build() {
        ProtoBuf.VersionRequirement protoBuf$VersionRequirement0 = this.buildPartial();
        if(!protoBuf$VersionRequirement0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$VersionRequirement0);
        }
        return protoBuf$VersionRequirement0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public ProtoBuf.VersionRequirement buildPartial() {
        ProtoBuf.VersionRequirement protoBuf$VersionRequirement0 = new ProtoBuf.VersionRequirement(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        protoBuf$VersionRequirement0.version_ = this.d;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        protoBuf$VersionRequirement0.versionFull_ = this.e;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        protoBuf$VersionRequirement0.level_ = this.f;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        protoBuf$VersionRequirement0.errorCode_ = this.g;
        if((v & 16) == 16) {
            v1 |= 16;
        }
        protoBuf$VersionRequirement0.message_ = this.h;
        if((v & 0x20) == 0x20) {
            v1 |= 0x20;
        }
        protoBuf$VersionRequirement0.versionKind_ = this.i;
        protoBuf$VersionRequirement0.bitField0_ = v1;
        return protoBuf$VersionRequirement0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public w clone() {
        return new w().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public ProtoBuf.VersionRequirement getDefaultInstanceForType() {
        return ProtoBuf.VersionRequirement.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.f0
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.f0
    public final boolean isInitialized() {
        return true;
    }

    public w mergeFrom(ProtoBuf.VersionRequirement protoBuf$VersionRequirement0) {
        if(protoBuf$VersionRequirement0 == ProtoBuf.VersionRequirement.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$VersionRequirement0.hasVersion()) {
            this.setVersion(protoBuf$VersionRequirement0.getVersion());
        }
        if(protoBuf$VersionRequirement0.hasVersionFull()) {
            this.setVersionFull(protoBuf$VersionRequirement0.getVersionFull());
        }
        if(protoBuf$VersionRequirement0.hasLevel()) {
            this.setLevel(protoBuf$VersionRequirement0.getLevel());
        }
        if(protoBuf$VersionRequirement0.hasErrorCode()) {
            this.setErrorCode(protoBuf$VersionRequirement0.getErrorCode());
        }
        if(protoBuf$VersionRequirement0.hasMessage()) {
            this.setMessage(protoBuf$VersionRequirement0.getMessage());
        }
        if(protoBuf$VersionRequirement0.hasVersionKind()) {
            this.setVersionKind(protoBuf$VersionRequirement0.getVersionKind());
        }
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$VersionRequirement0.unknownFields));
        return this;
    }

    public w mergeFrom(h h0, k k0) {
        ProtoBuf.VersionRequirement protoBuf$VersionRequirement1;
        ProtoBuf.VersionRequirement protoBuf$VersionRequirement0;
        try {
            try {
                protoBuf$VersionRequirement0 = null;
                protoBuf$VersionRequirement1 = (ProtoBuf.VersionRequirement)ProtoBuf.VersionRequirement.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.VersionRequirement protoBuf$VersionRequirement2 = (ProtoBuf.VersionRequirement)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$VersionRequirement0 = protoBuf$VersionRequirement2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$VersionRequirement0 != null) {
            this.mergeFrom(protoBuf$VersionRequirement0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$VersionRequirement1 != null) {
            this.mergeFrom(protoBuf$VersionRequirement1);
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
        return this.mergeFrom(((ProtoBuf.VersionRequirement)generatedMessageLite0));
    }

    public w setErrorCode(int v) {
        this.c |= 8;
        this.g = v;
        return this;
    }

    public w setLevel(Level protoBuf$VersionRequirement$Level0) {
        protoBuf$VersionRequirement$Level0.getClass();
        this.c |= 4;
        this.f = protoBuf$VersionRequirement$Level0;
        return this;
    }

    public w setMessage(int v) {
        this.c |= 16;
        this.h = v;
        return this;
    }

    public w setVersion(int v) {
        this.c |= 1;
        this.d = v;
        return this;
    }

    public w setVersionFull(int v) {
        this.c |= 2;
        this.e = v;
        return this;
    }

    public w setVersionKind(VersionKind protoBuf$VersionRequirement$VersionKind0) {
        protoBuf$VersionRequirement$VersionKind0.getClass();
        this.c |= 0x20;
        this.i = protoBuf$VersionRequirement$VersionKind0;
        return this;
    }
}

