package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import k8.M;
import k8.N;
import k8.O;
import k8.a;
import kotlin.reflect.jvm.internal.impl.protobuf.A;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.H;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

public final class ProtoBuf.StringTable extends GeneratedMessageLite implements O {
    public static G PARSER;
    private static final ProtoBuf.StringTable defaultInstance;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private A string_;
    private final g unknownFields;

    static {
        ProtoBuf.StringTable.PARSER = new M();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.StringTable protoBuf$StringTable0 = new ProtoBuf.StringTable(true);
        ProtoBuf.StringTable.defaultInstance = protoBuf$StringTable0;
        protoBuf$StringTable0.initFields();
    }

    private ProtoBuf.StringTable(h h0, k k0) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = g.newOutput();
        i i0 = i.newInstance(f0, 1);
        boolean z = false;
        boolean z1 = false;
        while(!z1) {
            try {
                try {
                    int v = h0.readTag();
                    switch(v) {
                        case 0: {
                            z1 = true;
                            continue;
                        }
                        case 10: {
                            break;
                        }
                        default: {
                            if(!this.parseUnknownField(h0, i0, k0, v)) {
                                z1 = true;
                                continue;
                            }
                            continue;
                        }
                    }
                    g g0 = h0.readBytes();
                    if(!z) {
                        this.string_ = new z();
                        z = true;
                    }
                    this.string_.add(g0);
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
            if(z) {
                this.string_ = this.string_.getUnmodifiableView();
            }
            try {
                i0.flush();
                goto label_34;
            }
            catch(IOException unused_ex) {
                goto label_34;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_34:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if(z) {
            this.string_ = this.string_.getUnmodifiableView();
        }
        try {
            i0.flush();
            goto label_44;
        }
        catch(IOException unused_ex) {
            goto label_44;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_44:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.StringTable(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.StringTable(p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public ProtoBuf.StringTable(p p0, a a0) {
        this(p0);
    }

    private ProtoBuf.StringTable(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static A access$300(ProtoBuf.StringTable protoBuf$StringTable0) {
        return protoBuf$StringTable0.string_;
    }

    public static A access$302(ProtoBuf.StringTable protoBuf$StringTable0, A a0) {
        protoBuf$StringTable0.string_ = a0;
        return a0;
    }

    public static g access$400(ProtoBuf.StringTable protoBuf$StringTable0) {
        return protoBuf$StringTable0.unknownFields;
    }

    public static ProtoBuf.StringTable getDefaultInstance() {
        return ProtoBuf.StringTable.defaultInstance;
    }

    public ProtoBuf.StringTable getDefaultInstanceForType() {
        return ProtoBuf.StringTable.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.O
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.StringTable.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.string_.size(); ++v1) {
            v2 += i.computeBytesSizeNoTag(this.string_.getByteString(v1));
        }
        int v3 = this.unknownFields.size() + (this.getStringList().size() + v2);
        this.memoizedSerializedSize = v3;
        return v3;
    }

    public String getString(int v) {
        return (String)this.string_.get(v);
    }

    public H getStringList() {
        return this.string_;
    }

    private void initFields() {
        this.string_ = z.EMPTY;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.O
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

    public static N newBuilder() {
        return new N();
    }

    public static N newBuilder(ProtoBuf.StringTable protoBuf$StringTable0) {
        return ProtoBuf.StringTable.newBuilder().mergeFrom(protoBuf$StringTable0);
    }

    public N newBuilderForType() {
        return ProtoBuf.StringTable.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public N toBuilder() {
        return ProtoBuf.StringTable.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        for(int v = 0; v < this.string_.size(); ++v) {
            i0.writeBytes(1, this.string_.getByteString(v));
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

