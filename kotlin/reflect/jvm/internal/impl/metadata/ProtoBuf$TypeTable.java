package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.Y;
import k8.Z;
import k8.a0;
import k8.a;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

public final class ProtoBuf.TypeTable extends GeneratedMessageLite implements a0 {
    public static G PARSER;
    private int bitField0_;
    private static final ProtoBuf.TypeTable defaultInstance;
    private int firstNullable_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private List type_;
    private final g unknownFields;

    static {
        ProtoBuf.TypeTable.PARSER = new Y();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.TypeTable protoBuf$TypeTable0 = new ProtoBuf.TypeTable(true);
        ProtoBuf.TypeTable.defaultInstance = protoBuf$TypeTable0;
        protoBuf$TypeTable0.initFields();
    }

    private ProtoBuf.TypeTable(h h0, k k0) {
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
                            if(!z) {
                                this.type_ = new ArrayList();
                                z = true;
                            }
                            this.type_.add(h0.readMessage(ProtoBuf.Type.PARSER, k0));
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 1;
                            this.firstNullable_ = h0.readInt32();
                            continue;
                        }
                        default: {
                            if(!this.parseUnknownField(h0, i0, k0, v)) {
                                z1 = true;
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
            if(z) {
                this.type_ = Collections.unmodifiableList(this.type_);
            }
            try {
                i0.flush();
                goto label_36;
            }
            catch(IOException unused_ex) {
                goto label_36;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_36:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if(z) {
            this.type_ = Collections.unmodifiableList(this.type_);
        }
        try {
            i0.flush();
            goto label_47;
        }
        catch(IOException unused_ex) {
            goto label_47;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_47:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.TypeTable(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.TypeTable(p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public ProtoBuf.TypeTable(p p0, a a0) {
        this(p0);
    }

    private ProtoBuf.TypeTable(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static List access$12800(ProtoBuf.TypeTable protoBuf$TypeTable0) {
        return protoBuf$TypeTable0.type_;
    }

    public static List access$12802(ProtoBuf.TypeTable protoBuf$TypeTable0, List list0) {
        protoBuf$TypeTable0.type_ = list0;
        return list0;
    }

    public static int access$12902(ProtoBuf.TypeTable protoBuf$TypeTable0, int v) {
        protoBuf$TypeTable0.firstNullable_ = v;
        return v;
    }

    public static int access$13002(ProtoBuf.TypeTable protoBuf$TypeTable0, int v) {
        protoBuf$TypeTable0.bitField0_ = v;
        return v;
    }

    public static g access$13100(ProtoBuf.TypeTable protoBuf$TypeTable0) {
        return protoBuf$TypeTable0.unknownFields;
    }

    public static ProtoBuf.TypeTable getDefaultInstance() {
        return ProtoBuf.TypeTable.defaultInstance;
    }

    public ProtoBuf.TypeTable getDefaultInstanceForType() {
        return ProtoBuf.TypeTable.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.a0
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getFirstNullable() {
        return this.firstNullable_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.TypeTable.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.type_.size(); ++v1) {
            v2 += i.computeMessageSize(1, ((E)this.type_.get(v1)));
        }
        if((this.bitField0_ & 1) == 1) {
            v2 += i.computeInt32Size(2, this.firstNullable_);
        }
        int v3 = this.unknownFields.size() + v2;
        this.memoizedSerializedSize = v3;
        return v3;
    }

    public ProtoBuf.Type getType(int v) {
        return (ProtoBuf.Type)this.type_.get(v);
    }

    public int getTypeCount() {
        return this.type_.size();
    }

    public List getTypeList() {
        return this.type_;
    }

    public boolean hasFirstNullable() {
        return (this.bitField0_ & 1) == 1;
    }

    private void initFields() {
        this.type_ = Collections.emptyList();
        this.firstNullable_ = -1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.a0
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        for(int v1 = 0; v1 < this.getTypeCount(); ++v1) {
            if(!this.getType(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static Z newBuilder() {
        return new Z();
    }

    public static Z newBuilder(ProtoBuf.TypeTable protoBuf$TypeTable0) {
        return ProtoBuf.TypeTable.newBuilder().mergeFrom(protoBuf$TypeTable0);
    }

    public Z newBuilderForType() {
        return ProtoBuf.TypeTable.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public Z toBuilder() {
        return ProtoBuf.TypeTable.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        for(int v = 0; v < this.type_.size(); ++v) {
            i0.writeMessage(1, ((E)this.type_.get(v)));
        }
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(2, this.firstNullable_);
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

