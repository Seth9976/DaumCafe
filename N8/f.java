package n8;

import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class f extends p implements g {
    public int c;
    public int d;
    public int e;

    public JvmProtoBuf.JvmMethodSignature build() {
        JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0 = this.buildPartial();
        if(!jvmProtoBuf$JvmMethodSignature0.isInitialized()) {
            throw new UninitializedMessageException(jvmProtoBuf$JvmMethodSignature0);
        }
        return jvmProtoBuf$JvmMethodSignature0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public JvmProtoBuf.JvmMethodSignature buildPartial() {
        JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0 = new JvmProtoBuf.JvmMethodSignature(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        jvmProtoBuf$JvmMethodSignature0.name_ = this.d;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        jvmProtoBuf$JvmMethodSignature0.desc_ = this.e;
        jvmProtoBuf$JvmMethodSignature0.bitField0_ = v1;
        return jvmProtoBuf$JvmMethodSignature0;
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

    public f clone() {
        return new f().mergeFrom(this.buildPartial());  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/p;-><init>()V
    }

    public JvmProtoBuf.JvmMethodSignature getDefaultInstanceForType() {
        return JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, n8.g
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, n8.g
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
        return this.mergeFrom(((JvmProtoBuf.JvmMethodSignature)generatedMessageLite0));
    }

    public f mergeFrom(JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0) {
        if(jvmProtoBuf$JvmMethodSignature0 == JvmProtoBuf.JvmMethodSignature.getDefaultInstance()) {
            return this;
        }
        if(jvmProtoBuf$JvmMethodSignature0.hasName()) {
            this.setName(jvmProtoBuf$JvmMethodSignature0.getName());
        }
        if(jvmProtoBuf$JvmMethodSignature0.hasDesc()) {
            this.setDesc(jvmProtoBuf$JvmMethodSignature0.getDesc());
        }
        this.setUnknownFields(this.getUnknownFields().concat(jvmProtoBuf$JvmMethodSignature0.unknownFields));
        return this;
    }

    public f mergeFrom(h h0, k k0) {
        JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature1;
        JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0;
        try {
            try {
                jvmProtoBuf$JvmMethodSignature0 = null;
                jvmProtoBuf$JvmMethodSignature1 = (JvmProtoBuf.JvmMethodSignature)JvmProtoBuf.JvmMethodSignature.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature2 = (JvmProtoBuf.JvmMethodSignature)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    jvmProtoBuf$JvmMethodSignature0 = jvmProtoBuf$JvmMethodSignature2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(jvmProtoBuf$JvmMethodSignature0 != null) {
            this.mergeFrom(jvmProtoBuf$JvmMethodSignature0);
        }
        throw throwable0;
    label_13:
        if(jvmProtoBuf$JvmMethodSignature1 != null) {
            this.mergeFrom(jvmProtoBuf$JvmMethodSignature1);
        }
        return this;
    }

    public f setDesc(int v) {
        this.c |= 2;
        this.e = v;
        return this;
    }

    public f setName(int v) {
        this.c |= 1;
        this.d = v;
        return this;
    }
}

