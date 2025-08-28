package n8;

import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmFieldSignature;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class c extends p implements d {
    public int c;
    public int d;
    public int e;

    public JvmProtoBuf.JvmFieldSignature build() {
        JvmProtoBuf.JvmFieldSignature jvmProtoBuf$JvmFieldSignature0 = this.buildPartial();
        if(!jvmProtoBuf$JvmFieldSignature0.isInitialized()) {
            throw new UninitializedMessageException(jvmProtoBuf$JvmFieldSignature0);
        }
        return jvmProtoBuf$JvmFieldSignature0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public JvmProtoBuf.JvmFieldSignature buildPartial() {
        JvmProtoBuf.JvmFieldSignature jvmProtoBuf$JvmFieldSignature0 = new JvmProtoBuf.JvmFieldSignature(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        jvmProtoBuf$JvmFieldSignature0.name_ = this.d;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        jvmProtoBuf$JvmFieldSignature0.desc_ = this.e;
        jvmProtoBuf$JvmFieldSignature0.bitField0_ = v1;
        return jvmProtoBuf$JvmFieldSignature0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public c clone() {
        return new c().mergeFrom(this.buildPartial());  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/p;-><init>()V
    }

    public JvmProtoBuf.JvmFieldSignature getDefaultInstanceForType() {
        return JvmProtoBuf.JvmFieldSignature.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, n8.d
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, n8.d
    public final boolean isInitialized() {
        return true;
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
        return this.mergeFrom(((JvmProtoBuf.JvmFieldSignature)generatedMessageLite0));
    }

    public c mergeFrom(JvmProtoBuf.JvmFieldSignature jvmProtoBuf$JvmFieldSignature0) {
        if(jvmProtoBuf$JvmFieldSignature0 == JvmProtoBuf.JvmFieldSignature.getDefaultInstance()) {
            return this;
        }
        if(jvmProtoBuf$JvmFieldSignature0.hasName()) {
            this.setName(jvmProtoBuf$JvmFieldSignature0.getName());
        }
        if(jvmProtoBuf$JvmFieldSignature0.hasDesc()) {
            this.setDesc(jvmProtoBuf$JvmFieldSignature0.getDesc());
        }
        this.setUnknownFields(this.getUnknownFields().concat(jvmProtoBuf$JvmFieldSignature0.unknownFields));
        return this;
    }

    public c mergeFrom(h h0, k k0) {
        JvmProtoBuf.JvmFieldSignature jvmProtoBuf$JvmFieldSignature1;
        JvmProtoBuf.JvmFieldSignature jvmProtoBuf$JvmFieldSignature0;
        try {
            try {
                jvmProtoBuf$JvmFieldSignature0 = null;
                jvmProtoBuf$JvmFieldSignature1 = (JvmProtoBuf.JvmFieldSignature)JvmProtoBuf.JvmFieldSignature.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                JvmProtoBuf.JvmFieldSignature jvmProtoBuf$JvmFieldSignature2 = (JvmProtoBuf.JvmFieldSignature)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    jvmProtoBuf$JvmFieldSignature0 = jvmProtoBuf$JvmFieldSignature2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(jvmProtoBuf$JvmFieldSignature0 != null) {
            this.mergeFrom(jvmProtoBuf$JvmFieldSignature0);
        }
        throw throwable0;
    label_13:
        if(jvmProtoBuf$JvmFieldSignature1 != null) {
            this.mergeFrom(jvmProtoBuf$JvmFieldSignature1);
        }
        return this;
    }

    public c setDesc(int v) {
        this.c |= 2;
        this.e = v;
        return this;
    }

    public c setName(int v) {
        this.c |= 1;
        this.d = v;
        return this;
    }
}

