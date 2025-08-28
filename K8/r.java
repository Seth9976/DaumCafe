package k8;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry;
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

public final class r extends q implements s {
    public int e;
    public int f;

    public ProtoBuf.EnumEntry build() {
        ProtoBuf.EnumEntry protoBuf$EnumEntry0 = this.buildPartial();
        if(!protoBuf$EnumEntry0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$EnumEntry0);
        }
        return protoBuf$EnumEntry0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public E build() {
        return this.build();
    }

    public ProtoBuf.EnumEntry buildPartial() {
        ProtoBuf.EnumEntry protoBuf$EnumEntry0 = new ProtoBuf.EnumEntry(this, null);
        int v = (this.e & 1) == 1 ? 1 : 0;
        ProtoBuf.EnumEntry.access$20602(protoBuf$EnumEntry0, this.f);
        ProtoBuf.EnumEntry.access$20702(protoBuf$EnumEntry0, v);
        return protoBuf$EnumEntry0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public Object clone() {
        return this.clone();
    }

    public r clone() {
        return new r().mergeFrom(this.buildPartial());  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/q;-><init>()V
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

    public ProtoBuf.EnumEntry getDefaultInstanceForType() {
        return ProtoBuf.EnumEntry.getDefaultInstance();
    }

    @Override  // k8.s, kotlin.reflect.jvm.internal.impl.protobuf.p, kotlin.reflect.jvm.internal.impl.protobuf.s
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q, k8.s
    public final boolean isInitialized() {
        return this.c.isInitialized();
    }

    public r mergeFrom(ProtoBuf.EnumEntry protoBuf$EnumEntry0) {
        if(protoBuf$EnumEntry0 == ProtoBuf.EnumEntry.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$EnumEntry0.hasName()) {
            this.setName(protoBuf$EnumEntry0.getName());
        }
        this.a(protoBuf$EnumEntry0);
        this.setUnknownFields(this.getUnknownFields().concat(ProtoBuf.EnumEntry.access$20800(protoBuf$EnumEntry0)));
        return this;
    }

    public r mergeFrom(h h0, k k0) {
        ProtoBuf.EnumEntry protoBuf$EnumEntry1;
        ProtoBuf.EnumEntry protoBuf$EnumEntry0;
        try {
            try {
                protoBuf$EnumEntry0 = null;
                protoBuf$EnumEntry1 = (ProtoBuf.EnumEntry)ProtoBuf.EnumEntry.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.EnumEntry protoBuf$EnumEntry2 = (ProtoBuf.EnumEntry)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$EnumEntry0 = protoBuf$EnumEntry2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$EnumEntry0 != null) {
            this.mergeFrom(protoBuf$EnumEntry0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$EnumEntry1 != null) {
            this.mergeFrom(protoBuf$EnumEntry1);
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
        return this.mergeFrom(((ProtoBuf.EnumEntry)generatedMessageLite0));
    }

    public r setName(int v) {
        this.e |= 1;
        this.f = v;
        return this;
    }
}

