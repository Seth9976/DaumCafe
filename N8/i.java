package n8;

import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmFieldSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class i extends p implements j {
    public int c;
    public JvmProtoBuf.JvmFieldSignature d;
    public JvmProtoBuf.JvmMethodSignature e;
    public JvmProtoBuf.JvmMethodSignature f;
    public JvmProtoBuf.JvmMethodSignature g;
    public JvmProtoBuf.JvmMethodSignature h;

    public i() {
        super();
        this.d = JvmProtoBuf.JvmFieldSignature.getDefaultInstance();
        this.e = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
        this.f = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
        this.g = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
        this.h = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
    }

    public JvmProtoBuf.JvmPropertySignature build() {
        JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature0 = this.buildPartial();
        if(!jvmProtoBuf$JvmPropertySignature0.isInitialized()) {
            throw new UninitializedMessageException(jvmProtoBuf$JvmPropertySignature0);
        }
        return jvmProtoBuf$JvmPropertySignature0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public JvmProtoBuf.JvmPropertySignature buildPartial() {
        JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature0 = new JvmProtoBuf.JvmPropertySignature(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        jvmProtoBuf$JvmPropertySignature0.field_ = this.d;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        jvmProtoBuf$JvmPropertySignature0.syntheticMethod_ = this.e;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        jvmProtoBuf$JvmPropertySignature0.getter_ = this.f;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        jvmProtoBuf$JvmPropertySignature0.setter_ = this.g;
        if((v & 16) == 16) {
            v1 |= 16;
        }
        jvmProtoBuf$JvmPropertySignature0.delegateMethod_ = this.h;
        jvmProtoBuf$JvmPropertySignature0.bitField0_ = v1;
        return jvmProtoBuf$JvmPropertySignature0;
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

    public i clone() {
        return new i().mergeFrom(this.buildPartial());
    }

    public JvmProtoBuf.JvmPropertySignature getDefaultInstanceForType() {
        return JvmProtoBuf.JvmPropertySignature.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, n8.j
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, n8.j
    public final boolean isInitialized() {
        return true;
    }

    public i mergeDelegateMethod(JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0) {
        this.h = (this.c & 16) != 16 || this.h == JvmProtoBuf.JvmMethodSignature.getDefaultInstance() ? jvmProtoBuf$JvmMethodSignature0 : JvmProtoBuf.JvmMethodSignature.newBuilder(this.h).mergeFrom(jvmProtoBuf$JvmMethodSignature0).buildPartial();
        this.c |= 16;
        return this;
    }

    public i mergeField(JvmProtoBuf.JvmFieldSignature jvmProtoBuf$JvmFieldSignature0) {
        this.d = (this.c & 1) != 1 || this.d == JvmProtoBuf.JvmFieldSignature.getDefaultInstance() ? jvmProtoBuf$JvmFieldSignature0 : JvmProtoBuf.JvmFieldSignature.newBuilder(this.d).mergeFrom(jvmProtoBuf$JvmFieldSignature0).buildPartial();
        this.c |= 1;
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
        return this.mergeFrom(((JvmProtoBuf.JvmPropertySignature)generatedMessageLite0));
    }

    public i mergeFrom(JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature0) {
        if(jvmProtoBuf$JvmPropertySignature0 == JvmProtoBuf.JvmPropertySignature.getDefaultInstance()) {
            return this;
        }
        if(jvmProtoBuf$JvmPropertySignature0.hasField()) {
            this.mergeField(jvmProtoBuf$JvmPropertySignature0.getField());
        }
        if(jvmProtoBuf$JvmPropertySignature0.hasSyntheticMethod()) {
            this.mergeSyntheticMethod(jvmProtoBuf$JvmPropertySignature0.getSyntheticMethod());
        }
        if(jvmProtoBuf$JvmPropertySignature0.hasGetter()) {
            this.mergeGetter(jvmProtoBuf$JvmPropertySignature0.getGetter());
        }
        if(jvmProtoBuf$JvmPropertySignature0.hasSetter()) {
            this.mergeSetter(jvmProtoBuf$JvmPropertySignature0.getSetter());
        }
        if(jvmProtoBuf$JvmPropertySignature0.hasDelegateMethod()) {
            this.mergeDelegateMethod(jvmProtoBuf$JvmPropertySignature0.getDelegateMethod());
        }
        this.setUnknownFields(this.getUnknownFields().concat(jvmProtoBuf$JvmPropertySignature0.unknownFields));
        return this;
    }

    public i mergeFrom(h h0, k k0) {
        JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature1;
        JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature0;
        try {
            try {
                jvmProtoBuf$JvmPropertySignature0 = null;
                jvmProtoBuf$JvmPropertySignature1 = (JvmProtoBuf.JvmPropertySignature)JvmProtoBuf.JvmPropertySignature.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature2 = (JvmProtoBuf.JvmPropertySignature)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    jvmProtoBuf$JvmPropertySignature0 = jvmProtoBuf$JvmPropertySignature2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(jvmProtoBuf$JvmPropertySignature0 != null) {
            this.mergeFrom(jvmProtoBuf$JvmPropertySignature0);
        }
        throw throwable0;
    label_13:
        if(jvmProtoBuf$JvmPropertySignature1 != null) {
            this.mergeFrom(jvmProtoBuf$JvmPropertySignature1);
        }
        return this;
    }

    public i mergeGetter(JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0) {
        this.f = (this.c & 4) != 4 || this.f == JvmProtoBuf.JvmMethodSignature.getDefaultInstance() ? jvmProtoBuf$JvmMethodSignature0 : JvmProtoBuf.JvmMethodSignature.newBuilder(this.f).mergeFrom(jvmProtoBuf$JvmMethodSignature0).buildPartial();
        this.c |= 4;
        return this;
    }

    public i mergeSetter(JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0) {
        this.g = (this.c & 8) != 8 || this.g == JvmProtoBuf.JvmMethodSignature.getDefaultInstance() ? jvmProtoBuf$JvmMethodSignature0 : JvmProtoBuf.JvmMethodSignature.newBuilder(this.g).mergeFrom(jvmProtoBuf$JvmMethodSignature0).buildPartial();
        this.c |= 8;
        return this;
    }

    public i mergeSyntheticMethod(JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0) {
        this.e = (this.c & 2) != 2 || this.e == JvmProtoBuf.JvmMethodSignature.getDefaultInstance() ? jvmProtoBuf$JvmMethodSignature0 : JvmProtoBuf.JvmMethodSignature.newBuilder(this.e).mergeFrom(jvmProtoBuf$JvmMethodSignature0).buildPartial();
        this.c |= 2;
        return this;
    }
}

