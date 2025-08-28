package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import k8.a;
import k8.q;
import k8.r;
import k8.s;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;

public final class ProtoBuf.EnumEntry extends ExtendableMessage implements s {
    public static G PARSER;
    private int bitField0_;
    private static final ProtoBuf.EnumEntry defaultInstance;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private final g unknownFields;

    static {
        ProtoBuf.EnumEntry.PARSER = new q();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.EnumEntry protoBuf$EnumEntry0 = new ProtoBuf.EnumEntry(true);
        ProtoBuf.EnumEntry.defaultInstance = protoBuf$EnumEntry0;
        protoBuf$EnumEntry0.initFields();
    }

    private ProtoBuf.EnumEntry(h h0, k k0) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = g.newOutput();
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
                            break;
                        }
                        default: {
                            if(!this.parseUnknownField(h0, i0, k0, v)) {
                                z = true;
                                continue;
                            }
                            continue;
                        }
                    }
                    this.bitField0_ |= 1;
                    this.name_ = h0.readInt32();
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
            try {
                i0.flush();
                goto label_28;
            }
            catch(IOException unused_ex) {
                goto label_28;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_28:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        try {
            i0.flush();
            goto label_36;
        }
        catch(IOException unused_ex) {
            goto label_36;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_36:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.EnumEntry(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.EnumEntry(kotlin.reflect.jvm.internal.impl.protobuf.q q0) {
        super(q0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.EnumEntry(kotlin.reflect.jvm.internal.impl.protobuf.q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.EnumEntry(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static int access$20602(ProtoBuf.EnumEntry protoBuf$EnumEntry0, int v) {
        protoBuf$EnumEntry0.name_ = v;
        return v;
    }

    public static int access$20702(ProtoBuf.EnumEntry protoBuf$EnumEntry0, int v) {
        protoBuf$EnumEntry0.bitField0_ = v;
        return v;
    }

    public static g access$20800(ProtoBuf.EnumEntry protoBuf$EnumEntry0) {
        return protoBuf$EnumEntry0.unknownFields;
    }

    public static ProtoBuf.EnumEntry getDefaultInstance() {
        return ProtoBuf.EnumEntry.defaultInstance;
    }

    public ProtoBuf.EnumEntry getDefaultInstanceForType() {
        return ProtoBuf.EnumEntry.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.s
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getName() {
        return this.name_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.EnumEntry.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v1 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.name_) : 0;
        int v2 = this.extensionsSerializedSize();
        int v3 = this.unknownFields.size() + (v2 + v1);
        this.memoizedSerializedSize = v3;
        return v3;
    }

    public boolean hasName() {
        return (this.bitField0_ & 1) == 1;
    }

    private void initFields() {
        this.name_ = 0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.s
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        if(!this.extensionsAreInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static r newBuilder() {
        return new r();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/q;-><init>()V
    }

    public static r newBuilder(ProtoBuf.EnumEntry protoBuf$EnumEntry0) {
        return ProtoBuf.EnumEntry.newBuilder().mergeFrom(protoBuf$EnumEntry0);
    }

    public r newBuilderForType() {
        return ProtoBuf.EnumEntry.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public r toBuilder() {
        return ProtoBuf.EnumEntry.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public void writeTo(i i0) {
        this.getSerializedSize();
        kotlin.reflect.jvm.internal.impl.protobuf.r r0 = this.newExtensionWriter();
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(1, this.name_);
        }
        r0.writeUntil(200, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

