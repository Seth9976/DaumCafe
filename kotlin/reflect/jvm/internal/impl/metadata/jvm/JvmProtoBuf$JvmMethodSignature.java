package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import n8.a;
import n8.e;
import n8.g;

public final class JvmProtoBuf.JvmMethodSignature extends GeneratedMessageLite implements g {
    public static G PARSER;
    private int bitField0_;
    private static final JvmProtoBuf.JvmMethodSignature defaultInstance;
    private int desc_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private final kotlin.reflect.jvm.internal.impl.protobuf.g unknownFields;

    static {
        JvmProtoBuf.JvmMethodSignature.PARSER = new e();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0 = new JvmProtoBuf.JvmMethodSignature(true);
        JvmProtoBuf.JvmMethodSignature.defaultInstance = jvmProtoBuf$JvmMethodSignature0;
        jvmProtoBuf$JvmMethodSignature0.initFields();
    }

    private JvmProtoBuf.JvmMethodSignature(h h0, k k0) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = kotlin.reflect.jvm.internal.impl.protobuf.g.newOutput();
        i i0 = i.newInstance(f0, 1);
        boolean z = false;
        while(!z) {
            try {
                try {
                    int v = h0.readTag();
                    switch(v) {
                        case 0: {
                            z = true;
                            continue;
                        }
                        case 8: {
                            this.bitField0_ |= 1;
                            this.name_ = h0.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 2;
                            this.desc_ = h0.readInt32();
                            continue;
                        }
                        default: {
                            if(!this.parseUnknownField(h0, i0, k0, v)) {
                                z = true;
                                continue;
                            }
                            continue;
                        }
                    }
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
            try {
                i0.flush();
                goto label_31;
            }
            catch(IOException unused_ex) {
                goto label_31;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_31:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        try {
            i0.flush();
            goto label_40;
        }
        catch(IOException unused_ex) {
            goto label_40;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_40:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public JvmProtoBuf.JvmMethodSignature(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private JvmProtoBuf.JvmMethodSignature(p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public JvmProtoBuf.JvmMethodSignature(p p0, a a0) {
        this(p0);
    }

    private JvmProtoBuf.JvmMethodSignature(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = kotlin.reflect.jvm.internal.impl.protobuf.g.EMPTY;
    }

    public static JvmProtoBuf.JvmMethodSignature getDefaultInstance() {
        return JvmProtoBuf.JvmMethodSignature.defaultInstance;
    }

    public JvmProtoBuf.JvmMethodSignature getDefaultInstanceForType() {
        return JvmProtoBuf.JvmMethodSignature.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, n8.g
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getDesc() {
        return this.desc_;
    }

    public int getName() {
        return this.name_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return JvmProtoBuf.JvmMethodSignature.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v1 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.name_) : 0;
        if((this.bitField0_ & 2) == 2) {
            v1 += i.computeInt32Size(2, this.desc_);
        }
        int v2 = this.unknownFields.size() + v1;
        this.memoizedSerializedSize = v2;
        return v2;
    }

    public boolean hasDesc() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasName() {
        return (this.bitField0_ & 1) == 1;
    }

    private void initFields() {
        this.name_ = 0;
        this.desc_ = 0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, n8.g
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

    public static n8.f newBuilder() {
        return new n8.f();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/p;-><init>()V
    }

    public static n8.f newBuilder(JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0) {
        return JvmProtoBuf.JvmMethodSignature.newBuilder().mergeFrom(jvmProtoBuf$JvmMethodSignature0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public n8.f newBuilderForType() {
        return JvmProtoBuf.JvmMethodSignature.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    public n8.f toBuilder() {
        return JvmProtoBuf.JvmMethodSignature.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(1, this.name_);
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeInt32(2, this.desc_);
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

