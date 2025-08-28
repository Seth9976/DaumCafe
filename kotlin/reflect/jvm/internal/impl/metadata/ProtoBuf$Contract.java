package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.a;
import k8.l;
import k8.m;
import k8.n;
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

public final class ProtoBuf.Contract extends GeneratedMessageLite implements n {
    public static G PARSER;
    private static final ProtoBuf.Contract defaultInstance;
    private List effect_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private final g unknownFields;

    static {
        ProtoBuf.Contract.PARSER = new l();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.Contract protoBuf$Contract0 = new ProtoBuf.Contract(true);
        ProtoBuf.Contract.defaultInstance = protoBuf$Contract0;
        protoBuf$Contract0.initFields();
    }

    private ProtoBuf.Contract(h h0, k k0) {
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
                        this.effect_ = new ArrayList();
                        z = true;
                    }
                    this.effect_.add(h0.readMessage(ProtoBuf.Effect.PARSER, k0));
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
                this.effect_ = Collections.unmodifiableList(this.effect_);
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
            this.effect_ = Collections.unmodifiableList(this.effect_);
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

    public ProtoBuf.Contract(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.Contract(p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public ProtoBuf.Contract(p p0, a a0) {
        this(p0);
    }

    private ProtoBuf.Contract(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static List access$23700(ProtoBuf.Contract protoBuf$Contract0) {
        return protoBuf$Contract0.effect_;
    }

    public static List access$23702(ProtoBuf.Contract protoBuf$Contract0, List list0) {
        protoBuf$Contract0.effect_ = list0;
        return list0;
    }

    public static g access$23800(ProtoBuf.Contract protoBuf$Contract0) {
        return protoBuf$Contract0.unknownFields;
    }

    public static ProtoBuf.Contract getDefaultInstance() {
        return ProtoBuf.Contract.defaultInstance;
    }

    public ProtoBuf.Contract getDefaultInstanceForType() {
        return ProtoBuf.Contract.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.n
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Effect getEffect(int v) {
        return (ProtoBuf.Effect)this.effect_.get(v);
    }

    public int getEffectCount() {
        return this.effect_.size();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.Contract.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.effect_.size(); ++v1) {
            v2 += i.computeMessageSize(1, ((E)this.effect_.get(v1)));
        }
        int v3 = this.unknownFields.size() + v2;
        this.memoizedSerializedSize = v3;
        return v3;
    }

    private void initFields() {
        this.effect_ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.n
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        for(int v1 = 0; v1 < this.getEffectCount(); ++v1) {
            if(!this.getEffect(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static m newBuilder() {
        return new m();
    }

    public static m newBuilder(ProtoBuf.Contract protoBuf$Contract0) {
        return ProtoBuf.Contract.newBuilder().mergeFrom(protoBuf$Contract0);
    }

    public m newBuilderForType() {
        return ProtoBuf.Contract.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public m toBuilder() {
        return ProtoBuf.Contract.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        for(int v = 0; v < this.effect_.size(); ++v) {
            i0.writeMessage(1, ((E)this.effect_.get(v)));
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

