package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.a;
import k8.g0;
import k8.h0;
import k8.i0;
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

public final class ProtoBuf.VersionRequirementTable extends GeneratedMessageLite implements i0 {
    public static G PARSER;
    private static final ProtoBuf.VersionRequirementTable defaultInstance;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private List requirement_;
    private final g unknownFields;

    static {
        ProtoBuf.VersionRequirementTable.PARSER = new g0();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0 = new ProtoBuf.VersionRequirementTable(true);
        ProtoBuf.VersionRequirementTable.defaultInstance = protoBuf$VersionRequirementTable0;
        protoBuf$VersionRequirementTable0.initFields();
    }

    private ProtoBuf.VersionRequirementTable(h h0, k k0) {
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
                    if(!z) {
                        this.requirement_ = new ArrayList();
                        z = true;
                    }
                    this.requirement_.add(h0.readMessage(ProtoBuf.VersionRequirement.PARSER, k0));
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
                this.requirement_ = Collections.unmodifiableList(this.requirement_);
            }
            try {
                i0.flush();
                goto label_33;
            }
            catch(IOException unused_ex) {
                goto label_33;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_33:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if(z) {
            this.requirement_ = Collections.unmodifiableList(this.requirement_);
        }
        try {
            i0.flush();
            goto label_43;
        }
        catch(IOException unused_ex) {
            goto label_43;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_43:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.VersionRequirementTable(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.VersionRequirementTable(p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public ProtoBuf.VersionRequirementTable(p p0, a a0) {
        this(p0);
    }

    private ProtoBuf.VersionRequirementTable(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static List access$22300(ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0) {
        return protoBuf$VersionRequirementTable0.requirement_;
    }

    public static List access$22302(ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0, List list0) {
        protoBuf$VersionRequirementTable0.requirement_ = list0;
        return list0;
    }

    public static g access$22400(ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0) {
        return protoBuf$VersionRequirementTable0.unknownFields;
    }

    public static ProtoBuf.VersionRequirementTable getDefaultInstance() {
        return ProtoBuf.VersionRequirementTable.defaultInstance;
    }

    public ProtoBuf.VersionRequirementTable getDefaultInstanceForType() {
        return ProtoBuf.VersionRequirementTable.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.i0
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.VersionRequirementTable.PARSER;
    }

    public int getRequirementCount() {
        return this.requirement_.size();
    }

    public List getRequirementList() {
        return this.requirement_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.requirement_.size(); ++v1) {
            v2 += i.computeMessageSize(1, ((E)this.requirement_.get(v1)));
        }
        int v3 = this.unknownFields.size() + v2;
        this.memoizedSerializedSize = v3;
        return v3;
    }

    private void initFields() {
        this.requirement_ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.i0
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

    public static h0 newBuilder() {
        return new h0();
    }

    public static h0 newBuilder(ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0) {
        return ProtoBuf.VersionRequirementTable.newBuilder().mergeFrom(protoBuf$VersionRequirementTable0);
    }

    public h0 newBuilderForType() {
        return ProtoBuf.VersionRequirementTable.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public h0 toBuilder() {
        return ProtoBuf.VersionRequirementTable.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        for(int v = 0; v < this.requirement_.size(); ++v) {
            i0.writeMessage(1, ((E)this.requirement_.get(v)));
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

