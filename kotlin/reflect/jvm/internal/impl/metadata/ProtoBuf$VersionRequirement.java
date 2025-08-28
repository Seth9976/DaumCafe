package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import k8.a;
import k8.e0;
import k8.f0;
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
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class ProtoBuf.VersionRequirement extends GeneratedMessageLite implements f0 {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class Level extends Enum implements v {
        private static final Level[] $VALUES;
        public static final enum Level ERROR;
        public static final enum Level HIDDEN;
        public static final enum Level WARNING;
        private static w internalValueMap;
        private final int value;

        static {
            Level.WARNING = new Level("WARNING", 0, 0, 0);
            Level.ERROR = new Level("ERROR", 1, 1, 1);
            Level.HIDDEN = new Level("HIDDEN", 2, 2, 2);
            Level.$VALUES = new Level[]{Level.WARNING, Level.ERROR, Level.HIDDEN};
            Level.internalValueMap = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        private Level(String s, int v, int v1, int v2) {
            super(s, v);
            this.value = v2;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
        public final int getNumber() {
            return this.value;
        }

        public static Level valueOf(int v) {
            switch(v) {
                case 0: {
                    return Level.WARNING;
                }
                case 1: {
                    return Level.ERROR;
                }
                case 2: {
                    return Level.HIDDEN;
                }
                default: {
                    return null;
                }
            }
        }

        public static Level valueOf(String s) {
            return (Level)Enum.valueOf(Level.class, s);
        }

        public static Level[] values() {
            return (Level[])Level.$VALUES.clone();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class VersionKind extends Enum implements v {
        private static final VersionKind[] $VALUES;
        public static final enum VersionKind API_VERSION;
        public static final enum VersionKind COMPILER_VERSION;
        public static final enum VersionKind LANGUAGE_VERSION;
        private static w internalValueMap;
        private final int value;

        static {
            VersionKind.LANGUAGE_VERSION = new VersionKind("LANGUAGE_VERSION", 0, 0, 0);
            VersionKind.COMPILER_VERSION = new VersionKind("COMPILER_VERSION", 1, 1, 1);
            VersionKind.API_VERSION = new VersionKind("API_VERSION", 2, 2, 2);
            VersionKind.$VALUES = new VersionKind[]{VersionKind.LANGUAGE_VERSION, VersionKind.COMPILER_VERSION, VersionKind.API_VERSION};
            VersionKind.internalValueMap = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        private VersionKind(String s, int v, int v1, int v2) {
            super(s, v);
            this.value = v2;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
        public final int getNumber() {
            return this.value;
        }

        public static VersionKind valueOf(int v) {
            switch(v) {
                case 0: {
                    return VersionKind.LANGUAGE_VERSION;
                }
                case 1: {
                    return VersionKind.COMPILER_VERSION;
                }
                case 2: {
                    return VersionKind.API_VERSION;
                }
                default: {
                    return null;
                }
            }
        }

        public static VersionKind valueOf(String s) {
            return (VersionKind)Enum.valueOf(VersionKind.class, s);
        }

        public static VersionKind[] values() {
            return (VersionKind[])VersionKind.$VALUES.clone();
        }
    }

    public static G PARSER;
    private int bitField0_;
    private static final ProtoBuf.VersionRequirement defaultInstance;
    private int errorCode_;
    private Level level_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int message_;
    private final g unknownFields;
    private int versionFull_;
    private VersionKind versionKind_;
    private int version_;

    static {
        ProtoBuf.VersionRequirement.PARSER = new e0();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.VersionRequirement protoBuf$VersionRequirement0 = new ProtoBuf.VersionRequirement(true);
        ProtoBuf.VersionRequirement.defaultInstance = protoBuf$VersionRequirement0;
        protoBuf$VersionRequirement0.initFields();
    }

    private ProtoBuf.VersionRequirement(h h0, k k0) {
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
                            this.bitField0_ |= 1;
                            this.version_ = h0.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 2;
                            this.versionFull_ = h0.readInt32();
                            continue;
                        }
                        case 24: {
                            int v2 = h0.readEnum();
                            Level protoBuf$VersionRequirement$Level0 = Level.valueOf(v2);
                            if(protoBuf$VersionRequirement$Level0 == null) {
                                i0.writeRawVarint32(24);
                                i0.writeRawVarint32(v2);
                            }
                            else {
                                this.bitField0_ |= 4;
                                this.level_ = protoBuf$VersionRequirement$Level0;
                            }
                            continue;
                        }
                        case 0x20: {
                            this.bitField0_ |= 8;
                            this.errorCode_ = h0.readInt32();
                            continue;
                        }
                        case 40: {
                            this.bitField0_ |= 16;
                            this.message_ = h0.readInt32();
                            continue;
                        }
                        case 0x30: {
                            int v1 = h0.readEnum();
                            VersionKind protoBuf$VersionRequirement$VersionKind0 = VersionKind.valueOf(v1);
                            if(protoBuf$VersionRequirement$VersionKind0 == null) {
                                i0.writeRawVarint32(0x30);
                                i0.writeRawVarint32(v1);
                            }
                            else {
                                this.bitField0_ |= 0x20;
                                this.versionKind_ = protoBuf$VersionRequirement$VersionKind0;
                            }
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
                goto label_55;
            }
            catch(IOException unused_ex) {
                goto label_55;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_55:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        try {
            i0.flush();
            goto label_64;
        }
        catch(IOException unused_ex) {
            goto label_64;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_64:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.VersionRequirement(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.VersionRequirement(p p0) {
        super(p0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public ProtoBuf.VersionRequirement(p p0, a a0) {
        this(p0);
    }

    private ProtoBuf.VersionRequirement(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static ProtoBuf.VersionRequirement getDefaultInstance() {
        return ProtoBuf.VersionRequirement.defaultInstance;
    }

    public ProtoBuf.VersionRequirement getDefaultInstanceForType() {
        return ProtoBuf.VersionRequirement.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.f0
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getErrorCode() {
        return this.errorCode_;
    }

    public Level getLevel() {
        return this.level_;
    }

    public int getMessage() {
        return this.message_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.VersionRequirement.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v1 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.version_) : 0;
        if((this.bitField0_ & 2) == 2) {
            v1 += i.computeInt32Size(2, this.versionFull_);
        }
        if((this.bitField0_ & 4) == 4) {
            v1 += i.computeEnumSize(3, this.level_.getNumber());
        }
        if((this.bitField0_ & 8) == 8) {
            v1 += i.computeInt32Size(4, this.errorCode_);
        }
        if((this.bitField0_ & 16) == 16) {
            v1 += i.computeInt32Size(5, this.message_);
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            v1 += i.computeEnumSize(6, this.versionKind_.getNumber());
        }
        int v2 = this.unknownFields.size() + v1;
        this.memoizedSerializedSize = v2;
        return v2;
    }

    public int getVersion() {
        return this.version_;
    }

    public int getVersionFull() {
        return this.versionFull_;
    }

    public VersionKind getVersionKind() {
        return this.versionKind_;
    }

    public boolean hasErrorCode() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasLevel() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasMessage() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasVersion() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasVersionFull() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasVersionKind() {
        return (this.bitField0_ & 0x20) == 0x20;
    }

    private void initFields() {
        this.version_ = 0;
        this.versionFull_ = 0;
        this.level_ = Level.ERROR;
        this.errorCode_ = 0;
        this.message_ = 0;
        this.versionKind_ = VersionKind.LANGUAGE_VERSION;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.f0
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

    public static kotlin.reflect.jvm.internal.impl.metadata.w newBuilder() {
        return new kotlin.reflect.jvm.internal.impl.metadata.w();
    }

    public static kotlin.reflect.jvm.internal.impl.metadata.w newBuilder(ProtoBuf.VersionRequirement protoBuf$VersionRequirement0) {
        return ProtoBuf.VersionRequirement.newBuilder().mergeFrom(protoBuf$VersionRequirement0);
    }

    public kotlin.reflect.jvm.internal.impl.metadata.w newBuilderForType() {
        return ProtoBuf.VersionRequirement.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public kotlin.reflect.jvm.internal.impl.metadata.w toBuilder() {
        return ProtoBuf.VersionRequirement.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(1, this.version_);
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeInt32(2, this.versionFull_);
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeEnum(3, this.level_.getNumber());
        }
        if((this.bitField0_ & 8) == 8) {
            i0.writeInt32(4, this.errorCode_);
        }
        if((this.bitField0_ & 16) == 16) {
            i0.writeInt32(5, this.message_);
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            i0.writeEnum(6, this.versionKind_.getNumber());
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

