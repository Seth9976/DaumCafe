package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import n8.m;

public final class a extends p implements m {
    public int c;
    public List d;
    public List e;

    public a() {
        super();
        this.d = Collections.emptyList();
        this.e = Collections.emptyList();
    }

    public JvmProtoBuf.StringTableTypes build() {
        JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes0 = this.buildPartial();
        if(!jvmProtoBuf$StringTableTypes0.isInitialized()) {
            throw new UninitializedMessageException(jvmProtoBuf$StringTableTypes0);
        }
        return jvmProtoBuf$StringTableTypes0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public JvmProtoBuf.StringTableTypes buildPartial() {
        JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes0 = new JvmProtoBuf.StringTableTypes(this, null);
        if((this.c & 1) == 1) {
            this.d = Collections.unmodifiableList(this.d);
            this.c &= -2;
        }
        jvmProtoBuf$StringTableTypes0.record_ = this.d;
        if((this.c & 2) == 2) {
            this.e = Collections.unmodifiableList(this.e);
            this.c &= -3;
        }
        jvmProtoBuf$StringTableTypes0.localName_ = this.e;
        return jvmProtoBuf$StringTableTypes0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public a clone() {
        return new a().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public JvmProtoBuf.StringTableTypes getDefaultInstanceForType() {
        return JvmProtoBuf.StringTableTypes.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, n8.m
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, n8.m
    public final boolean isInitialized() {
        return true;
    }

    public a mergeFrom(JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes0) {
        if(jvmProtoBuf$StringTableTypes0 == JvmProtoBuf.StringTableTypes.getDefaultInstance()) {
            return this;
        }
        if(!jvmProtoBuf$StringTableTypes0.record_.isEmpty()) {
            if(this.d.isEmpty()) {
                this.d = jvmProtoBuf$StringTableTypes0.record_;
                this.c &= -2;
            }
            else {
                if((this.c & 1) != 1) {
                    this.d = new ArrayList(this.d);
                    this.c |= 1;
                }
                this.d.addAll(jvmProtoBuf$StringTableTypes0.record_);
            }
        }
        if(!jvmProtoBuf$StringTableTypes0.localName_.isEmpty()) {
            if(this.e.isEmpty()) {
                this.e = jvmProtoBuf$StringTableTypes0.localName_;
                this.c &= -3;
            }
            else {
                if((this.c & 2) != 2) {
                    this.e = new ArrayList(this.e);
                    this.c |= 2;
                }
                this.e.addAll(jvmProtoBuf$StringTableTypes0.localName_);
            }
        }
        this.setUnknownFields(this.getUnknownFields().concat(jvmProtoBuf$StringTableTypes0.unknownFields));
        return this;
    }

    public a mergeFrom(h h0, k k0) {
        JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes1;
        JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes0;
        try {
            try {
                jvmProtoBuf$StringTableTypes0 = null;
                jvmProtoBuf$StringTableTypes1 = (JvmProtoBuf.StringTableTypes)JvmProtoBuf.StringTableTypes.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes2 = (JvmProtoBuf.StringTableTypes)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    jvmProtoBuf$StringTableTypes0 = jvmProtoBuf$StringTableTypes2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(jvmProtoBuf$StringTableTypes0 != null) {
            this.mergeFrom(jvmProtoBuf$StringTableTypes0);
        }
        throw throwable0;
    label_13:
        if(jvmProtoBuf$StringTableTypes1 != null) {
            this.mergeFrom(jvmProtoBuf$StringTableTypes1);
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
        return this.mergeFrom(((JvmProtoBuf.StringTableTypes)generatedMessageLite0));
    }
}

