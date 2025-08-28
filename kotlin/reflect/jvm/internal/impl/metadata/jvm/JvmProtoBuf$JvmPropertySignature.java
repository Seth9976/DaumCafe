package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import n8.a;
import n8.c;
import n8.h;
import n8.j;

public final class JvmProtoBuf.JvmPropertySignature extends GeneratedMessageLite implements j {
    public static G PARSER;
    private int bitField0_;
    private static final JvmProtoBuf.JvmPropertySignature defaultInstance;
    private JvmProtoBuf.JvmMethodSignature delegateMethod_;
    private JvmProtoBuf.JvmFieldSignature field_;
    private JvmProtoBuf.JvmMethodSignature getter_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private JvmProtoBuf.JvmMethodSignature setter_;
    private JvmProtoBuf.JvmMethodSignature syntheticMethod_;
    private final g unknownFields;

    static {
        JvmProtoBuf.JvmPropertySignature.PARSER = new h();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature0 = new JvmProtoBuf.JvmPropertySignature(true);
        JvmProtoBuf.JvmPropertySignature.defaultInstance = jvmProtoBuf$JvmPropertySignature0;
        jvmProtoBuf$JvmPropertySignature0.initFields();
    }

    private JvmProtoBuf.JvmPropertySignature(kotlin.reflect.jvm.internal.impl.protobuf.h h0, k k0) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = g.newOutput();
        i i0 = i.newInstance(f0, 1);
        boolean z = false;
        while(!z) {
            try {
                int v = h0.readTag();
                if(v != 0) {
                    c c0 = null;
                    switch(v) {
                        case 10: {
                            if((this.bitField0_ & 1) == 1) {
                                c0 = this.field_.toBuilder();
                            }
                            JvmProtoBuf.JvmFieldSignature jvmProtoBuf$JvmFieldSignature0 = (JvmProtoBuf.JvmFieldSignature)h0.readMessage(JvmProtoBuf.JvmFieldSignature.PARSER, k0);
                            this.field_ = jvmProtoBuf$JvmFieldSignature0;
                            if(c0 != null) {
                                c0.mergeFrom(jvmProtoBuf$JvmFieldSignature0);
                                this.field_ = c0.buildPartial();
                            }
                            this.bitField0_ |= 1;
                            continue;
                        }
                        case 18: {
                            if((this.bitField0_ & 2) == 2) {
                                c0 = this.syntheticMethod_.toBuilder();
                            }
                            JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature3 = (JvmProtoBuf.JvmMethodSignature)h0.readMessage(JvmProtoBuf.JvmMethodSignature.PARSER, k0);
                            this.syntheticMethod_ = jvmProtoBuf$JvmMethodSignature3;
                            if(c0 != null) {
                                ((n8.f)c0).mergeFrom(jvmProtoBuf$JvmMethodSignature3);
                                this.syntheticMethod_ = ((n8.f)c0).buildPartial();
                            }
                            this.bitField0_ |= 2;
                            continue;
                        }
                        case 26: {
                            if((this.bitField0_ & 4) == 4) {
                                c0 = this.getter_.toBuilder();
                            }
                            JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature2 = (JvmProtoBuf.JvmMethodSignature)h0.readMessage(JvmProtoBuf.JvmMethodSignature.PARSER, k0);
                            this.getter_ = jvmProtoBuf$JvmMethodSignature2;
                            if(c0 != null) {
                                ((n8.f)c0).mergeFrom(jvmProtoBuf$JvmMethodSignature2);
                                this.getter_ = ((n8.f)c0).buildPartial();
                            }
                            this.bitField0_ |= 4;
                            continue;
                        }
                        case 34: {
                            if((this.bitField0_ & 8) == 8) {
                                c0 = this.setter_.toBuilder();
                            }
                            JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature1 = (JvmProtoBuf.JvmMethodSignature)h0.readMessage(JvmProtoBuf.JvmMethodSignature.PARSER, k0);
                            this.setter_ = jvmProtoBuf$JvmMethodSignature1;
                            if(c0 != null) {
                                ((n8.f)c0).mergeFrom(jvmProtoBuf$JvmMethodSignature1);
                                this.setter_ = ((n8.f)c0).buildPartial();
                            }
                            this.bitField0_ |= 8;
                            continue;
                        }
                        case 42: {
                            if((this.bitField0_ & 16) == 16) {
                                c0 = this.delegateMethod_.toBuilder();
                            }
                            JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0 = (JvmProtoBuf.JvmMethodSignature)h0.readMessage(JvmProtoBuf.JvmMethodSignature.PARSER, k0);
                            this.delegateMethod_ = jvmProtoBuf$JvmMethodSignature0;
                            if(c0 != null) {
                                ((n8.f)c0).mergeFrom(jvmProtoBuf$JvmMethodSignature0);
                                this.delegateMethod_ = ((n8.f)c0).buildPartial();
                            }
                            this.bitField0_ |= 16;
                            continue;
                        }
                        default: {
                            if(this.parseUnknownField(h0, i0, k0, v)) {
                                continue;
                            }
                        }
                    }
                }
                try {
                    try {
                        z = true;
                        continue;
                    }
                    catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                    }
                    catch(IOException iOException0) {
                        throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
                    }
                    throw invalidProtocolBufferException0.setUnfinishedMessage(this);
                }
                catch(Throwable throwable0) {
                }
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                throw invalidProtocolBufferException0.setUnfinishedMessage(this);
            }
            catch(IOException iOException0) {
                throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
            }
            catch(Throwable throwable0) {
            }
            try {
                i0.flush();
                goto label_78;
            }
            catch(IOException unused_ex) {
                goto label_78;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_78:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        try {
            i0.flush();
            goto label_86;
        }
        catch(IOException unused_ex) {
            goto label_86;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_86:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public JvmProtoBuf.JvmPropertySignature(kotlin.reflect.jvm.internal.impl.protobuf.h h0, k k0, a a0) {
        this(h0, k0);
    }

    private JvmProtoBuf.JvmPropertySignature(p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public JvmProtoBuf.JvmPropertySignature(p p0, a a0) {
        this(p0);
    }

    private JvmProtoBuf.JvmPropertySignature(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static JvmProtoBuf.JvmPropertySignature getDefaultInstance() {
        return JvmProtoBuf.JvmPropertySignature.defaultInstance;
    }

    public JvmProtoBuf.JvmPropertySignature getDefaultInstanceForType() {
        return JvmProtoBuf.JvmPropertySignature.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, n8.j
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public JvmProtoBuf.JvmMethodSignature getDelegateMethod() {
        return this.delegateMethod_;
    }

    public JvmProtoBuf.JvmFieldSignature getField() {
        return this.field_;
    }

    public JvmProtoBuf.JvmMethodSignature getGetter() {
        return this.getter_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return JvmProtoBuf.JvmPropertySignature.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v1 = (this.bitField0_ & 1) == 1 ? i.computeMessageSize(1, this.field_) : 0;
        if((this.bitField0_ & 2) == 2) {
            v1 += i.computeMessageSize(2, this.syntheticMethod_);
        }
        if((this.bitField0_ & 4) == 4) {
            v1 += i.computeMessageSize(3, this.getter_);
        }
        if((this.bitField0_ & 8) == 8) {
            v1 += i.computeMessageSize(4, this.setter_);
        }
        if((this.bitField0_ & 16) == 16) {
            v1 += i.computeMessageSize(5, this.delegateMethod_);
        }
        int v2 = this.unknownFields.size() + v1;
        this.memoizedSerializedSize = v2;
        return v2;
    }

    public JvmProtoBuf.JvmMethodSignature getSetter() {
        return this.setter_;
    }

    public JvmProtoBuf.JvmMethodSignature getSyntheticMethod() {
        return this.syntheticMethod_;
    }

    public boolean hasDelegateMethod() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasField() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasGetter() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasSetter() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasSyntheticMethod() {
        return (this.bitField0_ & 2) == 2;
    }

    private void initFields() {
        this.field_ = JvmProtoBuf.JvmFieldSignature.getDefaultInstance();
        this.syntheticMethod_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
        this.getter_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
        this.setter_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
        this.delegateMethod_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, n8.j
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static n8.i newBuilder() {
        return new n8.i();
    }

    public static n8.i newBuilder(JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature0) {
        return JvmProtoBuf.JvmPropertySignature.newBuilder().mergeFrom(jvmProtoBuf$JvmPropertySignature0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public n8.i newBuilderForType() {
        return JvmProtoBuf.JvmPropertySignature.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    public n8.i toBuilder() {
        return JvmProtoBuf.JvmPropertySignature.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        if((this.bitField0_ & 1) == 1) {
            i0.writeMessage(1, this.field_);
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeMessage(2, this.syntheticMethod_);
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeMessage(3, this.getter_);
        }
        if((this.bitField0_ & 8) == 8) {
            i0.writeMessage(4, this.setter_);
        }
        if((this.bitField0_ & 16) == 16) {
            i0.writeMessage(5, this.delegateMethod_);
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

