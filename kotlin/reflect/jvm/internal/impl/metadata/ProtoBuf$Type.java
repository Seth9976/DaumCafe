package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.P;
import k8.Q;
import k8.V;
import k8.a;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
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

public final class ProtoBuf.Type extends ExtendableMessage implements V {
    public static final class Argument extends GeneratedMessageLite implements Q {
        // 部分失败：枚举糖化
        // 枚举按原样呈现，而不是糖化为Java 5枚举。
        public static final class Projection extends Enum implements v {
            private static final Projection[] $VALUES;
            public static final enum Projection IN;
            public static final enum Projection INV;
            public static final enum Projection OUT;
            public static final enum Projection STAR;
            private static w internalValueMap;
            private final int value;

            static {
                Projection.IN = new Projection("IN", 0, 0, 0);
                Projection.OUT = new Projection("OUT", 1, 1, 1);
                Projection.INV = new Projection("INV", 2, 2, 2);
                Projection.STAR = new Projection("STAR", 3, 3, 3);
                Projection.$VALUES = new Projection[]{Projection.IN, Projection.OUT, Projection.INV, Projection.STAR};
                Projection.internalValueMap = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
            }

            private Projection(String s, int v, int v1, int v2) {
                super(s, v);
                this.value = v2;
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
            public final int getNumber() {
                return this.value;
            }

            public static Projection valueOf(int v) {
                switch(v) {
                    case 0: {
                        return Projection.IN;
                    }
                    case 1: {
                        return Projection.OUT;
                    }
                    case 2: {
                        return Projection.INV;
                    }
                    case 3: {
                        return Projection.STAR;
                    }
                    default: {
                        return null;
                    }
                }
            }

            public static Projection valueOf(String s) {
                return (Projection)Enum.valueOf(Projection.class, s);
            }

            public static Projection[] values() {
                return (Projection[])Projection.$VALUES.clone();
            }
        }

        public static G PARSER;
        private int bitField0_;
        private static final Argument defaultInstance;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private Projection projection_;
        private int typeId_;
        private ProtoBuf.Type type_;
        private final g unknownFields;

        static {
            Argument.PARSER = new q();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
            Argument protoBuf$Type$Argument0 = new Argument(true);
            Argument.defaultInstance = protoBuf$Type$Argument0;
            protoBuf$Type$Argument0.initFields();
        }

        private Argument(h h0, k k0) {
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
                                int v1 = h0.readEnum();
                                Projection protoBuf$Type$Argument$Projection0 = Projection.valueOf(v1);
                                if(protoBuf$Type$Argument$Projection0 == null) {
                                    i0.writeRawVarint32(8);
                                    i0.writeRawVarint32(v1);
                                }
                                else {
                                    this.bitField0_ |= 1;
                                    this.projection_ = protoBuf$Type$Argument$Projection0;
                                }
                                continue;
                            }
                            case 18: {
                                t t0 = (this.bitField0_ & 2) == 2 ? this.type_.toBuilder() : null;
                                ProtoBuf.Type protoBuf$Type0 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                                this.type_ = protoBuf$Type0;
                                if(t0 != null) {
                                    t0.mergeFrom(protoBuf$Type0);
                                    this.type_ = t0.buildPartial();
                                }
                                this.bitField0_ |= 2;
                                continue;
                            }
                            case 24: {
                                this.bitField0_ |= 4;
                                this.typeId_ = h0.readInt32();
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
                    goto label_45;
                }
                catch(IOException unused_ex) {
                    goto label_45;
                }
                catch(Throwable throwable1) {
                }
                this.unknownFields = f0.toByteString();
                throw throwable1;
            label_45:
                this.unknownFields = f0.toByteString();
                this.makeExtensionsImmutable();
                throw throwable0;
            }
            try {
                i0.flush();
                goto label_54;
            }
            catch(IOException unused_ex) {
                goto label_54;
            }
            catch(Throwable throwable2) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable2;
        label_54:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
        }

        public Argument(h h0, k k0, a a0) {
            this(h0, k0);
        }

        private Argument(p p0) {
            super(p0);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = p0.getUnknownFields();
        }

        public Argument(p p0, a a0) {
            this(p0);
        }

        private Argument(boolean z) {
            super();
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = g.EMPTY;
        }

        public static Argument getDefaultInstance() {
            return Argument.defaultInstance;
        }

        public Argument getDefaultInstanceForType() {
            return Argument.defaultInstance;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.Q
        public E getDefaultInstanceForType() {
            return this.getDefaultInstanceForType();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public G getParserForType() {
            return Argument.PARSER;
        }

        public Projection getProjection() {
            return this.projection_;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public int getSerializedSize() {
            int v = this.memoizedSerializedSize;
            if(v != -1) {
                return v;
            }
            int v1 = (this.bitField0_ & 1) == 1 ? i.computeEnumSize(1, this.projection_.getNumber()) : 0;
            if((this.bitField0_ & 2) == 2) {
                v1 += i.computeMessageSize(2, this.type_);
            }
            if((this.bitField0_ & 4) == 4) {
                v1 += i.computeInt32Size(3, this.typeId_);
            }
            int v2 = this.unknownFields.size() + v1;
            this.memoizedSerializedSize = v2;
            return v2;
        }

        public ProtoBuf.Type getType() {
            return this.type_;
        }

        public int getTypeId() {
            return this.typeId_;
        }

        public boolean hasProjection() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasType() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasTypeId() {
            return (this.bitField0_ & 4) == 4;
        }

        private void initFields() {
            this.projection_ = Projection.INV;
            this.type_ = ProtoBuf.Type.getDefaultInstance();
            this.typeId_ = 0;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, k8.Q
        public final boolean isInitialized() {
            int v = this.memoizedIsInitialized;
            if(v == 1) {
                return true;
            }
            if(v == 0) {
                return false;
            }
            if(this.hasType() && !this.getType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }

        public static r newBuilder() {
            return new r();
        }

        public static r newBuilder(Argument protoBuf$Type$Argument0) {
            return Argument.newBuilder().mergeFrom(protoBuf$Type$Argument0);
        }

        public r newBuilderForType() {
            return Argument.newBuilder();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public D newBuilderForType() {
            return this.newBuilderForType();
        }

        public r toBuilder() {
            return Argument.newBuilder(this);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public D toBuilder() {
            return this.toBuilder();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public void writeTo(i i0) {
            this.getSerializedSize();
            if((this.bitField0_ & 1) == 1) {
                i0.writeEnum(1, this.projection_.getNumber());
            }
            if((this.bitField0_ & 2) == 2) {
                i0.writeMessage(2, this.type_);
            }
            if((this.bitField0_ & 4) == 4) {
                i0.writeInt32(3, this.typeId_);
            }
            i0.writeRawBytes(this.unknownFields);
        }
    }

    public static G PARSER;
    private int abbreviatedTypeId_;
    private ProtoBuf.Type abbreviatedType_;
    private List argument_;
    private int bitField0_;
    private int className_;
    private static final ProtoBuf.Type defaultInstance;
    private int flags_;
    private int flexibleTypeCapabilitiesId_;
    private int flexibleUpperBoundId_;
    private ProtoBuf.Type flexibleUpperBound_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private boolean nullable_;
    private int outerTypeId_;
    private ProtoBuf.Type outerType_;
    private int typeAliasName_;
    private int typeParameterName_;
    private int typeParameter_;
    private final g unknownFields;

    static {
        ProtoBuf.Type.PARSER = new P();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.Type protoBuf$Type0 = new ProtoBuf.Type(true);
        ProtoBuf.Type.defaultInstance = protoBuf$Type0;
        protoBuf$Type0.initFields();
    }

    private ProtoBuf.Type(h h0, k k0) {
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
                    t t0 = null;
                    switch(v) {
                        case 0: {
                            z1 = true;
                            continue;
                        }
                        case 8: {
                            this.bitField0_ |= 0x1000;
                            this.flags_ = h0.readInt32();
                            continue;
                        }
                        case 18: {
                            if(!z) {
                                this.argument_ = new ArrayList();
                                z = true;
                            }
                            this.argument_.add(h0.readMessage(Argument.PARSER, k0));
                            continue;
                        }
                        case 24: {
                            this.bitField0_ |= 1;
                            this.nullable_ = h0.readBool();
                            continue;
                        }
                        case 0x20: {
                            this.bitField0_ |= 2;
                            this.flexibleTypeCapabilitiesId_ = h0.readInt32();
                            continue;
                        }
                        case 42: {
                            if((this.bitField0_ & 4) == 4) {
                                t0 = this.flexibleUpperBound_.toBuilder();
                            }
                            ProtoBuf.Type protoBuf$Type0 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                            this.flexibleUpperBound_ = protoBuf$Type0;
                            if(t0 != null) {
                                t0.mergeFrom(protoBuf$Type0);
                                this.flexibleUpperBound_ = t0.buildPartial();
                            }
                            this.bitField0_ |= 4;
                            continue;
                        }
                        case 0x30: {
                            this.bitField0_ |= 16;
                            this.className_ = h0.readInt32();
                            continue;
                        }
                        case 56: {
                            this.bitField0_ |= 0x20;
                            this.typeParameter_ = h0.readInt32();
                            continue;
                        }
                        case 0x40: {
                            this.bitField0_ |= 8;
                            this.flexibleUpperBoundId_ = h0.readInt32();
                            continue;
                        }
                        case 72: {
                            this.bitField0_ |= 0x40;
                            this.typeParameterName_ = h0.readInt32();
                            continue;
                        }
                        case 82: {
                            if((this.bitField0_ & 0x100) == 0x100) {
                                t0 = this.outerType_.toBuilder();
                            }
                            ProtoBuf.Type protoBuf$Type1 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                            this.outerType_ = protoBuf$Type1;
                            if(t0 != null) {
                                t0.mergeFrom(protoBuf$Type1);
                                this.outerType_ = t0.buildPartial();
                            }
                            this.bitField0_ |= 0x100;
                            continue;
                        }
                        case 88: {
                            this.bitField0_ |= 0x200;
                            this.outerTypeId_ = h0.readInt32();
                            continue;
                        }
                        case 0x60: {
                            this.bitField0_ |= 0x80;
                            this.typeAliasName_ = h0.readInt32();
                            continue;
                        }
                        case 106: {
                            if((this.bitField0_ & 0x400) == 0x400) {
                                t0 = this.abbreviatedType_.toBuilder();
                            }
                            ProtoBuf.Type protoBuf$Type2 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                            this.abbreviatedType_ = protoBuf$Type2;
                            if(t0 != null) {
                                t0.mergeFrom(protoBuf$Type2);
                                this.abbreviatedType_ = t0.buildPartial();
                            }
                            this.bitField0_ |= 0x400;
                            continue;
                        }
                        case 0x70: {
                            this.bitField0_ |= 0x800;
                            this.abbreviatedTypeId_ = h0.readInt32();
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
                this.argument_ = Collections.unmodifiableList(this.argument_);
            }
            try {
                i0.flush();
                goto label_91;
            }
            catch(IOException unused_ex) {
                goto label_91;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_91:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if(z) {
            this.argument_ = Collections.unmodifiableList(this.argument_);
        }
        try {
            i0.flush();
            goto label_102;
        }
        catch(IOException unused_ex) {
            goto label_102;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_102:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.Type(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.Type(kotlin.reflect.jvm.internal.impl.protobuf.q q0) {
        super(q0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.Type(kotlin.reflect.jvm.internal.impl.protobuf.q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.Type(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public ProtoBuf.Type getAbbreviatedType() {
        return this.abbreviatedType_;
    }

    public int getAbbreviatedTypeId() {
        return this.abbreviatedTypeId_;
    }

    public Argument getArgument(int v) {
        return (Argument)this.argument_.get(v);
    }

    public int getArgumentCount() {
        return this.argument_.size();
    }

    public List getArgumentList() {
        return this.argument_;
    }

    public int getClassName() {
        return this.className_;
    }

    public static ProtoBuf.Type getDefaultInstance() {
        return ProtoBuf.Type.defaultInstance;
    }

    public ProtoBuf.Type getDefaultInstanceForType() {
        return ProtoBuf.Type.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.V
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getFlexibleTypeCapabilitiesId() {
        return this.flexibleTypeCapabilitiesId_;
    }

    public ProtoBuf.Type getFlexibleUpperBound() {
        return this.flexibleUpperBound_;
    }

    public int getFlexibleUpperBoundId() {
        return this.flexibleUpperBoundId_;
    }

    public boolean getNullable() {
        return this.nullable_;
    }

    public ProtoBuf.Type getOuterType() {
        return this.outerType_;
    }

    public int getOuterTypeId() {
        return this.outerTypeId_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.Type.PARSER;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public int getSerializedSize() {
        int v1 = this.memoizedSerializedSize;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.bitField0_ & 0x1000) == 0x1000 ? i.computeInt32Size(1, this.flags_) : 0;
        for(int v = 0; v < this.argument_.size(); ++v) {
            v2 += i.computeMessageSize(2, ((E)this.argument_.get(v)));
        }
        if((this.bitField0_ & 1) == 1) {
            v2 += i.computeBoolSize(3, this.nullable_);
        }
        if((this.bitField0_ & 2) == 2) {
            v2 += i.computeInt32Size(4, this.flexibleTypeCapabilitiesId_);
        }
        if((this.bitField0_ & 4) == 4) {
            v2 += i.computeMessageSize(5, this.flexibleUpperBound_);
        }
        if((this.bitField0_ & 16) == 16) {
            v2 += i.computeInt32Size(6, this.className_);
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            v2 += i.computeInt32Size(7, this.typeParameter_);
        }
        if((this.bitField0_ & 8) == 8) {
            v2 += i.computeInt32Size(8, this.flexibleUpperBoundId_);
        }
        if((this.bitField0_ & 0x40) == 0x40) {
            v2 += i.computeInt32Size(9, this.typeParameterName_);
        }
        if((this.bitField0_ & 0x100) == 0x100) {
            v2 += i.computeMessageSize(10, this.outerType_);
        }
        if((this.bitField0_ & 0x200) == 0x200) {
            v2 += i.computeInt32Size(11, this.outerTypeId_);
        }
        if((this.bitField0_ & 0x80) == 0x80) {
            v2 += i.computeInt32Size(12, this.typeAliasName_);
        }
        if((this.bitField0_ & 0x400) == 0x400) {
            v2 += i.computeMessageSize(13, this.abbreviatedType_);
        }
        if((this.bitField0_ & 0x800) == 0x800) {
            v2 += i.computeInt32Size(14, this.abbreviatedTypeId_);
        }
        int v3 = this.extensionsSerializedSize();
        int v4 = this.unknownFields.size() + (v3 + v2);
        this.memoizedSerializedSize = v4;
        return v4;
    }

    public int getTypeAliasName() {
        return this.typeAliasName_;
    }

    public int getTypeParameter() {
        return this.typeParameter_;
    }

    public int getTypeParameterName() {
        return this.typeParameterName_;
    }

    public boolean hasAbbreviatedType() {
        return (this.bitField0_ & 0x400) == 0x400;
    }

    public boolean hasAbbreviatedTypeId() {
        return (this.bitField0_ & 0x800) == 0x800;
    }

    public boolean hasClassName() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 0x1000) == 0x1000;
    }

    public boolean hasFlexibleTypeCapabilitiesId() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasFlexibleUpperBound() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasFlexibleUpperBoundId() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasNullable() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasOuterType() {
        return (this.bitField0_ & 0x100) == 0x100;
    }

    public boolean hasOuterTypeId() {
        return (this.bitField0_ & 0x200) == 0x200;
    }

    public boolean hasTypeAliasName() {
        return (this.bitField0_ & 0x80) == 0x80;
    }

    public boolean hasTypeParameter() {
        return (this.bitField0_ & 0x20) == 0x20;
    }

    public boolean hasTypeParameterName() {
        return (this.bitField0_ & 0x40) == 0x40;
    }

    private void initFields() {
        this.argument_ = Collections.emptyList();
        this.nullable_ = false;
        this.flexibleTypeCapabilitiesId_ = 0;
        this.flexibleUpperBound_ = ProtoBuf.Type.getDefaultInstance();
        this.flexibleUpperBoundId_ = 0;
        this.className_ = 0;
        this.typeParameter_ = 0;
        this.typeParameterName_ = 0;
        this.typeAliasName_ = 0;
        this.outerType_ = ProtoBuf.Type.getDefaultInstance();
        this.outerTypeId_ = 0;
        this.abbreviatedType_ = ProtoBuf.Type.getDefaultInstance();
        this.abbreviatedTypeId_ = 0;
        this.flags_ = 0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.V
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        for(int v1 = 0; v1 < this.getArgumentCount(); ++v1) {
            if(!this.getArgument(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        if(this.hasFlexibleUpperBound() && !this.getFlexibleUpperBound().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        if(this.hasOuterType() && !this.getOuterType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        if(this.hasAbbreviatedType() && !this.getAbbreviatedType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        if(!this.extensionsAreInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static t newBuilder() {
        return new t();
    }

    public static t newBuilder(ProtoBuf.Type protoBuf$Type0) {
        return ProtoBuf.Type.newBuilder().mergeFrom(protoBuf$Type0);
    }

    public t newBuilderForType() {
        return ProtoBuf.Type.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public t toBuilder() {
        return ProtoBuf.Type.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public void writeTo(i i0) {
        this.getSerializedSize();
        kotlin.reflect.jvm.internal.impl.protobuf.r r0 = this.newExtensionWriter();
        if((this.bitField0_ & 0x1000) == 0x1000) {
            i0.writeInt32(1, this.flags_);
        }
        for(int v = 0; v < this.argument_.size(); ++v) {
            i0.writeMessage(2, ((E)this.argument_.get(v)));
        }
        if((this.bitField0_ & 1) == 1) {
            i0.writeBool(3, this.nullable_);
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeInt32(4, this.flexibleTypeCapabilitiesId_);
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeMessage(5, this.flexibleUpperBound_);
        }
        if((this.bitField0_ & 16) == 16) {
            i0.writeInt32(6, this.className_);
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            i0.writeInt32(7, this.typeParameter_);
        }
        if((this.bitField0_ & 8) == 8) {
            i0.writeInt32(8, this.flexibleUpperBoundId_);
        }
        if((this.bitField0_ & 0x40) == 0x40) {
            i0.writeInt32(9, this.typeParameterName_);
        }
        if((this.bitField0_ & 0x100) == 0x100) {
            i0.writeMessage(10, this.outerType_);
        }
        if((this.bitField0_ & 0x200) == 0x200) {
            i0.writeInt32(11, this.outerTypeId_);
        }
        if((this.bitField0_ & 0x80) == 0x80) {
            i0.writeInt32(12, this.typeAliasName_);
        }
        if((this.bitField0_ & 0x400) == 0x400) {
            i0.writeMessage(13, this.abbreviatedType_);
        }
        if((this.bitField0_ & 0x800) == 0x800) {
            i0.writeInt32(14, this.abbreviatedTypeId_);
        }
        r0.writeUntil(200, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

