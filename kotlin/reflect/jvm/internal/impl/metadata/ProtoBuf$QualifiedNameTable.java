package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.J;
import k8.K;
import k8.L;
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
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class ProtoBuf.QualifiedNameTable extends GeneratedMessageLite implements L {
    public static final class QualifiedName extends GeneratedMessageLite implements K {
        // 部分失败：枚举糖化
        // 枚举按原样呈现，而不是糖化为Java 5枚举。
        public static final class Kind extends Enum implements v {
            private static final Kind[] $VALUES;
            public static final enum Kind CLASS;
            public static final enum Kind LOCAL;
            public static final enum Kind PACKAGE;
            private static w internalValueMap;
            private final int value;

            static {
                Kind.CLASS = new Kind("CLASS", 0, 0, 0);
                Kind.PACKAGE = new Kind("PACKAGE", 1, 1, 1);
                Kind.LOCAL = new Kind("LOCAL", 2, 2, 2);
                Kind.$VALUES = new Kind[]{Kind.CLASS, Kind.PACKAGE, Kind.LOCAL};
                Kind.internalValueMap = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
            }

            private Kind(String s, int v, int v1, int v2) {
                super(s, v);
                this.value = v2;
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
            public final int getNumber() {
                return this.value;
            }

            public static Kind valueOf(int v) {
                switch(v) {
                    case 0: {
                        return Kind.CLASS;
                    }
                    case 1: {
                        return Kind.PACKAGE;
                    }
                    case 2: {
                        return Kind.LOCAL;
                    }
                    default: {
                        return null;
                    }
                }
            }

            public static Kind valueOf(String s) {
                return (Kind)Enum.valueOf(Kind.class, s);
            }

            public static Kind[] values() {
                return (Kind[])Kind.$VALUES.clone();
            }
        }

        public static G PARSER;
        private int bitField0_;
        private static final QualifiedName defaultInstance;
        private Kind kind_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int parentQualifiedName_;
        private int shortName_;
        private final g unknownFields;

        static {
            QualifiedName.PARSER = new n();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
            QualifiedName protoBuf$QualifiedNameTable$QualifiedName0 = new QualifiedName(true);
            QualifiedName.defaultInstance = protoBuf$QualifiedNameTable$QualifiedName0;
            protoBuf$QualifiedNameTable$QualifiedName0.initFields();
        }

        private QualifiedName(h h0, k k0) {
            super();
            Kind protoBuf$QualifiedNameTable$QualifiedName$Kind0;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.initFields();
            f f0 = g.newOutput();
            i i0 = i.newInstance(f0, 1);
            boolean z = false;
            while(!z) {
                try {
                    int v = h0.readTag();
                    switch(v) {
                        case 0: {
                            z = true;
                            break;
                        }
                        case 8: {
                            this.bitField0_ |= 1;
                            this.parentQualifiedName_ = h0.readInt32();
                            break;
                        }
                        case 16: {
                            this.bitField0_ |= 2;
                            this.shortName_ = h0.readInt32();
                            break;
                        }
                        case 24: {
                            int v1 = h0.readEnum();
                            protoBuf$QualifiedNameTable$QualifiedName$Kind0 = Kind.valueOf(v1);
                            if(protoBuf$QualifiedNameTable$QualifiedName$Kind0 == null) {
                                i0.writeRawVarint32(24);
                                i0.writeRawVarint32(v1);
                            }
                            else {
                                this.bitField0_ |= 4;
                                this.kind_ = protoBuf$QualifiedNameTable$QualifiedName$Kind0;
                                continue;
                            }
                            break;
                        }
                        default: {
                            if(!this.parseUnknownField(h0, i0, k0, v)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    continue;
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
                    goto label_41;
                }
                catch(IOException unused_ex) {
                    goto label_41;
                }
                catch(Throwable throwable1) {
                }
                this.unknownFields = f0.toByteString();
                throw throwable1;
            label_41:
                this.unknownFields = f0.toByteString();
                this.makeExtensionsImmutable();
                throw throwable0;
            }
            try {
                i0.flush();
                goto label_49;
            }
            catch(IOException unused_ex) {
                goto label_49;
            }
            catch(Throwable throwable2) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable2;
        label_49:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
        }

        public QualifiedName(h h0, k k0, a a0) {
            this(h0, k0);
        }

        private QualifiedName(kotlin.reflect.jvm.internal.impl.protobuf.p p0) {
            super(p0);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = p0.getUnknownFields();
        }

        public QualifiedName(kotlin.reflect.jvm.internal.impl.protobuf.p p0, a a0) {
            this(p0);
        }

        private QualifiedName(boolean z) {
            super();
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = g.EMPTY;
        }

        public static QualifiedName getDefaultInstance() {
            return QualifiedName.defaultInstance;
        }

        public QualifiedName getDefaultInstanceForType() {
            return QualifiedName.defaultInstance;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.K
        public E getDefaultInstanceForType() {
            return this.getDefaultInstanceForType();
        }

        public Kind getKind() {
            return this.kind_;
        }

        public int getParentQualifiedName() {
            return this.parentQualifiedName_;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public G getParserForType() {
            return QualifiedName.PARSER;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public int getSerializedSize() {
            int v = this.memoizedSerializedSize;
            if(v != -1) {
                return v;
            }
            int v1 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.parentQualifiedName_) : 0;
            if((this.bitField0_ & 2) == 2) {
                v1 += i.computeInt32Size(2, this.shortName_);
            }
            if((this.bitField0_ & 4) == 4) {
                v1 += i.computeEnumSize(3, this.kind_.getNumber());
            }
            int v2 = this.unknownFields.size() + v1;
            this.memoizedSerializedSize = v2;
            return v2;
        }

        public int getShortName() {
            return this.shortName_;
        }

        public boolean hasKind() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasParentQualifiedName() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasShortName() {
            return (this.bitField0_ & 2) == 2;
        }

        private void initFields() {
            this.parentQualifiedName_ = -1;
            this.shortName_ = 0;
            this.kind_ = Kind.PACKAGE;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.K
        public final boolean isInitialized() {
            int v = this.memoizedIsInitialized;
            if(v == 1) {
                return true;
            }
            if(v == 0) {
                return false;
            }
            if(!this.hasShortName()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }

        public static o newBuilder() {
            return new o();
        }

        public static o newBuilder(QualifiedName protoBuf$QualifiedNameTable$QualifiedName0) {
            return QualifiedName.newBuilder().mergeFrom(protoBuf$QualifiedNameTable$QualifiedName0);
        }

        public o newBuilderForType() {
            return QualifiedName.newBuilder();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public D newBuilderForType() {
            return this.newBuilderForType();
        }

        public o toBuilder() {
            return QualifiedName.newBuilder(this);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public D toBuilder() {
            return this.toBuilder();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public void writeTo(i i0) {
            this.getSerializedSize();
            if((this.bitField0_ & 1) == 1) {
                i0.writeInt32(1, this.parentQualifiedName_);
            }
            if((this.bitField0_ & 2) == 2) {
                i0.writeInt32(2, this.shortName_);
            }
            if((this.bitField0_ & 4) == 4) {
                i0.writeEnum(3, this.kind_.getNumber());
            }
            i0.writeRawBytes(this.unknownFields);
        }
    }

    public static G PARSER;
    private static final ProtoBuf.QualifiedNameTable defaultInstance;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private List qualifiedName_;
    private final g unknownFields;

    static {
        ProtoBuf.QualifiedNameTable.PARSER = new J();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable0 = new ProtoBuf.QualifiedNameTable(true);
        ProtoBuf.QualifiedNameTable.defaultInstance = protoBuf$QualifiedNameTable0;
        protoBuf$QualifiedNameTable0.initFields();
    }

    private ProtoBuf.QualifiedNameTable(h h0, k k0) {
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
                        this.qualifiedName_ = new ArrayList();
                        z = true;
                    }
                    this.qualifiedName_.add(h0.readMessage(QualifiedName.PARSER, k0));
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
                this.qualifiedName_ = Collections.unmodifiableList(this.qualifiedName_);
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
            this.qualifiedName_ = Collections.unmodifiableList(this.qualifiedName_);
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

    public ProtoBuf.QualifiedNameTable(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.QualifiedNameTable(kotlin.reflect.jvm.internal.impl.protobuf.p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public ProtoBuf.QualifiedNameTable(kotlin.reflect.jvm.internal.impl.protobuf.p p0, a a0) {
        this(p0);
    }

    private ProtoBuf.QualifiedNameTable(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static ProtoBuf.QualifiedNameTable getDefaultInstance() {
        return ProtoBuf.QualifiedNameTable.defaultInstance;
    }

    public ProtoBuf.QualifiedNameTable getDefaultInstanceForType() {
        return ProtoBuf.QualifiedNameTable.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.L
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.QualifiedNameTable.PARSER;
    }

    public QualifiedName getQualifiedName(int v) {
        return (QualifiedName)this.qualifiedName_.get(v);
    }

    public int getQualifiedNameCount() {
        return this.qualifiedName_.size();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.qualifiedName_.size(); ++v1) {
            v2 += i.computeMessageSize(1, ((E)this.qualifiedName_.get(v1)));
        }
        int v3 = this.unknownFields.size() + v2;
        this.memoizedSerializedSize = v3;
        return v3;
    }

    private void initFields() {
        this.qualifiedName_ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.L
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        for(int v1 = 0; v1 < this.getQualifiedNameCount(); ++v1) {
            if(!this.getQualifiedName(v1).isInitialized()) {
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

    public static m newBuilder(ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable0) {
        return ProtoBuf.QualifiedNameTable.newBuilder().mergeFrom(protoBuf$QualifiedNameTable0);
    }

    public m newBuilderForType() {
        return ProtoBuf.QualifiedNameTable.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public m toBuilder() {
        return ProtoBuf.QualifiedNameTable.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        for(int v = 0; v < this.qualifiedName_.size(); ++v) {
            i0.writeMessage(1, ((E)this.qualifiedName_.get(v)));
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

