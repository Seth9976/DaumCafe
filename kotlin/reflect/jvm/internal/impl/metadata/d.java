package kotlin.reflect.jvm.internal.impl.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.c;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class d extends p implements c {
    public int c;
    public Type d;
    public long e;
    public float f;
    public double g;
    public int h;
    public int i;
    public int j;
    public ProtoBuf.Annotation k;
    public List l;
    public int m;
    public int n;

    public d() {
        super();
        this.d = Type.BYTE;
        this.k = ProtoBuf.Annotation.getDefaultInstance();
        this.l = Collections.emptyList();
    }

    public Value build() {
        Value protoBuf$Annotation$Argument$Value0 = this.buildPartial();
        if(!protoBuf$Annotation$Argument$Value0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Annotation$Argument$Value0);
        }
        return protoBuf$Annotation$Argument$Value0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public E build() {
        return this.build();
    }

    public Value buildPartial() {
        Value protoBuf$Annotation$Argument$Value0 = new Value(this, null);
        int v = this.c;
        int v1 = (v & 1) == 1 ? 1 : 0;
        protoBuf$Annotation$Argument$Value0.type_ = this.d;
        if((v & 2) == 2) {
            v1 |= 2;
        }
        protoBuf$Annotation$Argument$Value0.intValue_ = this.e;
        if((v & 4) == 4) {
            v1 |= 4;
        }
        protoBuf$Annotation$Argument$Value0.floatValue_ = this.f;
        if((v & 8) == 8) {
            v1 |= 8;
        }
        protoBuf$Annotation$Argument$Value0.doubleValue_ = this.g;
        if((v & 16) == 16) {
            v1 |= 16;
        }
        protoBuf$Annotation$Argument$Value0.stringValue_ = this.h;
        if((v & 0x20) == 0x20) {
            v1 |= 0x20;
        }
        protoBuf$Annotation$Argument$Value0.classId_ = this.i;
        if((v & 0x40) == 0x40) {
            v1 |= 0x40;
        }
        protoBuf$Annotation$Argument$Value0.enumValueId_ = this.j;
        if((v & 0x80) == 0x80) {
            v1 |= 0x80;
        }
        protoBuf$Annotation$Argument$Value0.annotation_ = this.k;
        if((this.c & 0x100) == 0x100) {
            this.l = Collections.unmodifiableList(this.l);
            this.c &= 0xFFFFFEFF;
        }
        protoBuf$Annotation$Argument$Value0.arrayElement_ = this.l;
        if((v & 0x200) == 0x200) {
            v1 |= 0x100;
        }
        protoBuf$Annotation$Argument$Value0.arrayDimensionCount_ = this.m;
        if((v & 0x400) == 0x400) {
            v1 |= 0x200;
        }
        protoBuf$Annotation$Argument$Value0.flags_ = this.n;
        protoBuf$Annotation$Argument$Value0.bitField0_ = v1;
        return protoBuf$Annotation$Argument$Value0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public Object clone() {
        return this.clone();
    }

    public d clone() {
        return new d().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p clone() {
        return this.clone();
    }

    public ProtoBuf.Annotation getAnnotation() {
        return this.k;
    }

    public Value getArrayElement(int v) {
        return (Value)this.l.get(v);
    }

    public int getArrayElementCount() {
        return this.l.size();
    }

    public Value getDefaultInstanceForType() {
        return Value.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.c
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public boolean hasAnnotation() {
        return (this.c & 0x80) == 0x80;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p, k8.c
    public final boolean isInitialized() {
        if(this.hasAnnotation() && !this.getAnnotation().isInitialized()) {
            return false;
        }
        for(int v = 0; v < this.getArrayElementCount(); ++v) {
            if(!this.getArrayElement(v).isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public d mergeAnnotation(ProtoBuf.Annotation protoBuf$Annotation0) {
        this.k = (this.c & 0x80) != 0x80 || this.k == ProtoBuf.Annotation.getDefaultInstance() ? protoBuf$Annotation0 : ProtoBuf.Annotation.newBuilder(this.k).mergeFrom(protoBuf$Annotation0).buildPartial();
        this.c |= 0x80;
        return this;
    }

    public d mergeFrom(Value protoBuf$Annotation$Argument$Value0) {
        if(protoBuf$Annotation$Argument$Value0 == Value.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$Annotation$Argument$Value0.hasType()) {
            this.setType(protoBuf$Annotation$Argument$Value0.getType());
        }
        if(protoBuf$Annotation$Argument$Value0.hasIntValue()) {
            this.setIntValue(protoBuf$Annotation$Argument$Value0.getIntValue());
        }
        if(protoBuf$Annotation$Argument$Value0.hasFloatValue()) {
            this.setFloatValue(protoBuf$Annotation$Argument$Value0.getFloatValue());
        }
        if(protoBuf$Annotation$Argument$Value0.hasDoubleValue()) {
            this.setDoubleValue(protoBuf$Annotation$Argument$Value0.getDoubleValue());
        }
        if(protoBuf$Annotation$Argument$Value0.hasStringValue()) {
            this.setStringValue(protoBuf$Annotation$Argument$Value0.getStringValue());
        }
        if(protoBuf$Annotation$Argument$Value0.hasClassId()) {
            this.setClassId(protoBuf$Annotation$Argument$Value0.getClassId());
        }
        if(protoBuf$Annotation$Argument$Value0.hasEnumValueId()) {
            this.setEnumValueId(protoBuf$Annotation$Argument$Value0.getEnumValueId());
        }
        if(protoBuf$Annotation$Argument$Value0.hasAnnotation()) {
            this.mergeAnnotation(protoBuf$Annotation$Argument$Value0.getAnnotation());
        }
        if(!protoBuf$Annotation$Argument$Value0.arrayElement_.isEmpty()) {
            if(this.l.isEmpty()) {
                this.l = protoBuf$Annotation$Argument$Value0.arrayElement_;
                this.c &= 0xFFFFFEFF;
            }
            else {
                if((this.c & 0x100) != 0x100) {
                    this.l = new ArrayList(this.l);
                    this.c |= 0x100;
                }
                this.l.addAll(protoBuf$Annotation$Argument$Value0.arrayElement_);
            }
        }
        if(protoBuf$Annotation$Argument$Value0.hasArrayDimensionCount()) {
            this.setArrayDimensionCount(protoBuf$Annotation$Argument$Value0.getArrayDimensionCount());
        }
        if(protoBuf$Annotation$Argument$Value0.hasFlags()) {
            this.setFlags(protoBuf$Annotation$Argument$Value0.getFlags());
        }
        this.setUnknownFields(this.getUnknownFields().concat(protoBuf$Annotation$Argument$Value0.unknownFields));
        return this;
    }

    public d mergeFrom(h h0, k k0) {
        Value protoBuf$Annotation$Argument$Value1;
        Value protoBuf$Annotation$Argument$Value0;
        try {
            try {
                protoBuf$Annotation$Argument$Value0 = null;
                protoBuf$Annotation$Argument$Value1 = (Value)Value.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                Value protoBuf$Annotation$Argument$Value2 = (Value)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Annotation$Argument$Value0 = protoBuf$Annotation$Argument$Value2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Annotation$Argument$Value0 != null) {
            this.mergeFrom(protoBuf$Annotation$Argument$Value0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Annotation$Argument$Value1 != null) {
            this.mergeFrom(protoBuf$Annotation$Argument$Value1);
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
        return this.mergeFrom(((Value)generatedMessageLite0));
    }

    public d setArrayDimensionCount(int v) {
        this.c |= 0x200;
        this.m = v;
        return this;
    }

    public d setClassId(int v) {
        this.c |= 0x20;
        this.i = v;
        return this;
    }

    public d setDoubleValue(double f) {
        this.c |= 8;
        this.g = f;
        return this;
    }

    public d setEnumValueId(int v) {
        this.c |= 0x40;
        this.j = v;
        return this;
    }

    public d setFlags(int v) {
        this.c |= 0x400;
        this.n = v;
        return this;
    }

    public d setFloatValue(float f) {
        this.c |= 4;
        this.f = f;
        return this;
    }

    public d setIntValue(long v) {
        this.c |= 2;
        this.e = v;
        return this;
    }

    public d setStringValue(int v) {
        this.c |= 16;
        this.h = v;
        return this;
    }

    public d setType(Type protoBuf$Annotation$Argument$Value$Type0) {
        protoBuf$Annotation$Argument$Value$Type0.getClass();
        this.c |= 1;
        this.d = protoBuf$Annotation$Argument$Value$Type0;
        return this;
    }
}

