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
import n8.l;

public final class c extends p implements l {
    public int c;
    public int d;
    public int e;
    public Object f;
    public Operation g;
    public List h;
    public List i;

    public c() {
        super();
        this.d = 1;
        this.f = "";
        this.g = Operation.NONE;
        this.h = Collections.emptyList();
        this.i = Collections.emptyList();
    }

    public Record build() {
        Record jvmProtoBuf$StringTableTypes$Record0 = this.buildPartial();
        if(!jvmProtoBuf$StringTableTypes$Record0.isInitialized()) {
            throw new UninitializedMessageException(jvmProtoBuf$StringTableTypes$Record0);
        }
        return jvmProtoBuf$StringTableTypes$Record0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public Record buildPartial() {
        Record jvmProtoBuf$StringTableTypes$Record0 = new Record(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        jvmProtoBuf$StringTableTypes$Record0.range_ = this.d;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        jvmProtoBuf$StringTableTypes$Record0.predefinedIndex_ = this.e;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        jvmProtoBuf$StringTableTypes$Record0.string_ = this.f;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        jvmProtoBuf$StringTableTypes$Record0.operation_ = this.g;
        if((this.c & 16) == 16) {
            this.h = Collections.unmodifiableList(this.h);
            this.c &= -17;
        }
        jvmProtoBuf$StringTableTypes$Record0.substringIndex_ = this.h;
        if((this.c & 0x20) == 0x20) {
            this.i = Collections.unmodifiableList(this.i);
            this.c &= -33;
        }
        jvmProtoBuf$StringTableTypes$Record0.replaceChar_ = this.i;
        jvmProtoBuf$StringTableTypes$Record0.bitField0_ = v1;
        return jvmProtoBuf$StringTableTypes$Record0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public c clone() {
        return new c().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public Record getDefaultInstanceForType() {
        return Record.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, n8.l
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, n8.l
    public final boolean isInitialized() {
        return true;
    }

    public c mergeFrom(Record jvmProtoBuf$StringTableTypes$Record0) {
        if(jvmProtoBuf$StringTableTypes$Record0 == Record.getDefaultInstance()) {
            return this;
        }
        if(jvmProtoBuf$StringTableTypes$Record0.hasRange()) {
            this.setRange(jvmProtoBuf$StringTableTypes$Record0.getRange());
        }
        if(jvmProtoBuf$StringTableTypes$Record0.hasPredefinedIndex()) {
            this.setPredefinedIndex(jvmProtoBuf$StringTableTypes$Record0.getPredefinedIndex());
        }
        if(jvmProtoBuf$StringTableTypes$Record0.hasString()) {
            this.c |= 4;
            this.f = jvmProtoBuf$StringTableTypes$Record0.string_;
        }
        if(jvmProtoBuf$StringTableTypes$Record0.hasOperation()) {
            this.setOperation(jvmProtoBuf$StringTableTypes$Record0.getOperation());
        }
        if(!jvmProtoBuf$StringTableTypes$Record0.substringIndex_.isEmpty()) {
            if(this.h.isEmpty()) {
                this.h = jvmProtoBuf$StringTableTypes$Record0.substringIndex_;
                this.c &= -17;
            }
            else {
                if((this.c & 16) != 16) {
                    this.h = new ArrayList(this.h);
                    this.c |= 16;
                }
                this.h.addAll(jvmProtoBuf$StringTableTypes$Record0.substringIndex_);
            }
        }
        if(!jvmProtoBuf$StringTableTypes$Record0.replaceChar_.isEmpty()) {
            if(this.i.isEmpty()) {
                this.i = jvmProtoBuf$StringTableTypes$Record0.replaceChar_;
                this.c &= -33;
            }
            else {
                if((this.c & 0x20) != 0x20) {
                    this.i = new ArrayList(this.i);
                    this.c |= 0x20;
                }
                this.i.addAll(jvmProtoBuf$StringTableTypes$Record0.replaceChar_);
            }
        }
        this.setUnknownFields(this.getUnknownFields().concat(jvmProtoBuf$StringTableTypes$Record0.unknownFields));
        return this;
    }

    public c mergeFrom(h h0, k k0) {
        Record jvmProtoBuf$StringTableTypes$Record1;
        Record jvmProtoBuf$StringTableTypes$Record0;
        try {
            try {
                jvmProtoBuf$StringTableTypes$Record0 = null;
                jvmProtoBuf$StringTableTypes$Record1 = (Record)Record.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                Record jvmProtoBuf$StringTableTypes$Record2 = (Record)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    jvmProtoBuf$StringTableTypes$Record0 = jvmProtoBuf$StringTableTypes$Record2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(jvmProtoBuf$StringTableTypes$Record0 != null) {
            this.mergeFrom(jvmProtoBuf$StringTableTypes$Record0);
        }
        throw throwable0;
    label_13:
        if(jvmProtoBuf$StringTableTypes$Record1 != null) {
            this.mergeFrom(jvmProtoBuf$StringTableTypes$Record1);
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
        return this.mergeFrom(((Record)generatedMessageLite0));
    }

    public c setOperation(Operation jvmProtoBuf$StringTableTypes$Record$Operation0) {
        jvmProtoBuf$StringTableTypes$Record$Operation0.getClass();
        this.c |= 8;
        this.g = jvmProtoBuf$StringTableTypes$Record$Operation0;
        return this;
    }

    public c setPredefinedIndex(int v) {
        this.c |= 2;
        this.e = v;
        return this;
    }

    public c setRange(int v) {
        this.c |= 1;
        this.d = v;
        return this;
    }
}

