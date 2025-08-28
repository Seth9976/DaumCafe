package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.Z;
import k8.a;
import k8.f;
import k8.h0;
import k8.h;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class ProtoBuf.Class extends ExtendableMessage implements h {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class Kind extends Enum implements v {
        private static final Kind[] $VALUES;
        public static final enum Kind ANNOTATION_CLASS;
        public static final enum Kind CLASS;
        public static final enum Kind COMPANION_OBJECT;
        public static final enum Kind ENUM_CLASS;
        public static final enum Kind ENUM_ENTRY;
        public static final enum Kind INTERFACE;
        public static final enum Kind OBJECT;
        private static w internalValueMap;
        private final int value;

        static {
            Kind.CLASS = new Kind("CLASS", 0, 0, 0);
            Kind.INTERFACE = new Kind("INTERFACE", 1, 1, 1);
            Kind.ENUM_CLASS = new Kind("ENUM_CLASS", 2, 2, 2);
            Kind.ENUM_ENTRY = new Kind("ENUM_ENTRY", 3, 3, 3);
            Kind.ANNOTATION_CLASS = new Kind("ANNOTATION_CLASS", 4, 4, 4);
            Kind.OBJECT = new Kind("OBJECT", 5, 5, 5);
            Kind.COMPANION_OBJECT = new Kind("COMPANION_OBJECT", 6, 6, 6);
            Kind.$VALUES = new Kind[]{Kind.CLASS, Kind.INTERFACE, Kind.ENUM_CLASS, Kind.ENUM_ENTRY, Kind.ANNOTATION_CLASS, Kind.OBJECT, Kind.COMPANION_OBJECT};
            Kind.internalValueMap = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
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
                    return Kind.INTERFACE;
                }
                case 2: {
                    return Kind.ENUM_CLASS;
                }
                case 3: {
                    return Kind.ENUM_ENTRY;
                }
                case 4: {
                    return Kind.ANNOTATION_CLASS;
                }
                case 5: {
                    return Kind.OBJECT;
                }
                case 6: {
                    return Kind.COMPANION_OBJECT;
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
    private int companionObjectName_;
    private List constructor_;
    private int contextReceiverTypeIdMemoizedSerializedSize;
    private List contextReceiverTypeId_;
    private List contextReceiverType_;
    private static final ProtoBuf.Class defaultInstance;
    private List enumEntry_;
    private int flags_;
    private int fqName_;
    private List function_;
    private int inlineClassUnderlyingPropertyName_;
    private int inlineClassUnderlyingTypeId_;
    private ProtoBuf.Type inlineClassUnderlyingType_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int multiFieldValueClassUnderlyingNameMemoizedSerializedSize;
    private List multiFieldValueClassUnderlyingName_;
    private int multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize;
    private List multiFieldValueClassUnderlyingTypeId_;
    private List multiFieldValueClassUnderlyingType_;
    private int nestedClassNameMemoizedSerializedSize;
    private List nestedClassName_;
    private List property_;
    private int sealedSubclassFqNameMemoizedSerializedSize;
    private List sealedSubclassFqName_;
    private int supertypeIdMemoizedSerializedSize;
    private List supertypeId_;
    private List supertype_;
    private List typeAlias_;
    private List typeParameter_;
    private ProtoBuf.TypeTable typeTable_;
    private final kotlin.reflect.jvm.internal.impl.protobuf.g unknownFields;
    private ProtoBuf.VersionRequirementTable versionRequirementTable_;
    private List versionRequirement_;

    static {
        ProtoBuf.Class.PARSER = new f();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.Class protoBuf$Class0 = new ProtoBuf.Class(true);
        ProtoBuf.Class.defaultInstance = protoBuf$Class0;
        protoBuf$Class0.initFields();
    }

    private ProtoBuf.Class(kotlin.reflect.jvm.internal.impl.protobuf.h h0, k k0) {
        super();
        InvalidProtocolBufferException invalidProtocolBufferException1;
        Throwable throwable1;
        t t0;
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        kotlin.reflect.jvm.internal.impl.protobuf.f f0 = kotlin.reflect.jvm.internal.impl.protobuf.g.newOutput();
        i i0 = i.newInstance(f0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                int v1 = h0.readTag();
                t0 = null;
                switch(v1) {
                    case 0: {
                        break;
                    }
                    case 8: {
                        this.bitField0_ |= 1;
                        this.flags_ = h0.readInt32();
                        continue;
                    }
                    case 16: {
                        goto label_26;
                    }
                    case 18: {
                        goto label_31;
                    }
                    case 24: {
                        this.bitField0_ |= 2;
                        this.fqName_ = h0.readInt32();
                        continue;
                    }
                    case 0x20: {
                        this.bitField0_ |= 4;
                        this.companionObjectName_ = h0.readInt32();
                        continue;
                    }
                    case 42: {
                        goto label_46;
                    }
                    case 50: {
                        goto label_51;
                    }
                    case 56: {
                        goto label_56;
                    }
                    case 58: {
                        goto label_61;
                    }
                    case 66: {
                        goto label_70;
                    }
                    case 74: {
                        goto label_75;
                    }
                    case 82: {
                        goto label_80;
                    }
                    case 90: {
                        goto label_85;
                    }
                    case 106: {
                        goto label_90;
                    }
                    case 0x80: {
                        goto label_95;
                    }
                    case 130: {
                        goto label_100;
                    }
                    case 0x88: {
                        this.bitField0_ |= 8;
                        this.inlineClassUnderlyingPropertyName_ = h0.readInt32();
                        continue;
                    }
                    case 0x92: {
                        goto label_112;
                    }
                    case 0x98: {
                        this.bitField0_ |= 0x20;
                        this.inlineClassUnderlyingTypeId_ = h0.readInt32();
                        continue;
                    }
                    case 0xA2: {
                        goto label_124;
                    }
                    case 0xA8: {
                        goto label_129;
                    }
                    case 170: {
                        goto label_134;
                    }
                    case 0xB0: {
                        goto label_143;
                    }
                    case 0xB2: {
                        goto label_148;
                    }
                    case 0xBA: {
                        goto label_157;
                    }
                    case 0xC0: {
                        goto label_162;
                    }
                    case 0xC2: {
                        goto label_167;
                    }
                    case 0xF2: {
                        goto label_176;
                    }
                    case 0xF8: {
                        goto label_185;
                    }
                    case 0xFA: {
                        goto label_190;
                    }
                    case 0x102: {
                        goto label_199;
                    }
                    default: {
                        if(this.parseUnknownField(h0, i0, k0, v1)) {
                            continue;
                        }
                        z = true;
                        continue;
                    }
                }
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                invalidProtocolBufferException1 = invalidProtocolBufferException0;
                throw invalidProtocolBufferException1.setUnfinishedMessage(this);
            }
            catch(IOException iOException0) {
                goto label_212;
            }
            catch(Throwable throwable0) {
                throwable1 = throwable0;
                goto label_218;
            }
            z = true;
            continue;
            try {
                try {
                    this.bitField0_ |= 1;
                    this.flags_ = h0.readInt32();
                    continue;
                label_26:
                    if((v & 0x20) != 0x20) {
                        this.supertypeId_ = new ArrayList();
                        v |= 0x20;
                    }
                    this.supertypeId_.add(h0.readInt32());
                    continue;
                label_31:
                    int v2 = h0.pushLimit(h0.readRawVarint32());
                    if((v & 0x20) != 0x20 && h0.getBytesUntilLimit() > 0) {
                        this.supertypeId_ = new ArrayList();
                        v |= 0x20;
                    }
                    while(h0.getBytesUntilLimit() > 0) {
                        this.supertypeId_.add(h0.readInt32());
                    }
                    h0.popLimit(v2);
                    continue;
                label_46:
                    if((v & 8) != 8) {
                        this.typeParameter_ = new ArrayList();
                        v |= 8;
                    }
                    this.typeParameter_.add(h0.readMessage(ProtoBuf.TypeParameter.PARSER, k0));
                    continue;
                label_51:
                    if((v & 16) != 16) {
                        this.supertype_ = new ArrayList();
                        v |= 16;
                    }
                    this.supertype_.add(h0.readMessage(ProtoBuf.Type.PARSER, k0));
                    continue;
                label_56:
                    if((v & 0x40) != 0x40) {
                        this.nestedClassName_ = new ArrayList();
                        v |= 0x40;
                    }
                    this.nestedClassName_.add(h0.readInt32());
                    continue;
                label_61:
                    int v3 = h0.pushLimit(h0.readRawVarint32());
                    if((v & 0x40) != 0x40 && h0.getBytesUntilLimit() > 0) {
                        this.nestedClassName_ = new ArrayList();
                        v |= 0x40;
                    }
                    while(h0.getBytesUntilLimit() > 0) {
                        this.nestedClassName_.add(h0.readInt32());
                    }
                    h0.popLimit(v3);
                    continue;
                label_70:
                    if((v & 0x200) != 0x200) {
                        this.constructor_ = new ArrayList();
                        v |= 0x200;
                    }
                    this.constructor_.add(h0.readMessage(ProtoBuf.Constructor.PARSER, k0));
                    continue;
                label_75:
                    if((v & 0x400) != 0x400) {
                        this.function_ = new ArrayList();
                        v |= 0x400;
                    }
                    this.function_.add(h0.readMessage(ProtoBuf.Function.PARSER, k0));
                    continue;
                label_80:
                    if((v & 0x800) != 0x800) {
                        this.property_ = new ArrayList();
                        v |= 0x800;
                    }
                    this.property_.add(h0.readMessage(ProtoBuf.Property.PARSER, k0));
                    continue;
                label_85:
                    if((v & 0x1000) != 0x1000) {
                        this.typeAlias_ = new ArrayList();
                        v |= 0x1000;
                    }
                    this.typeAlias_.add(h0.readMessage(ProtoBuf.TypeAlias.PARSER, k0));
                    continue;
                label_90:
                    if((v & 0x2000) != 0x2000) {
                        this.enumEntry_ = new ArrayList();
                        v |= 0x2000;
                    }
                    this.enumEntry_.add(h0.readMessage(ProtoBuf.EnumEntry.PARSER, k0));
                    continue;
                label_95:
                    if((v & 0x4000) != 0x4000) {
                        this.sealedSubclassFqName_ = new ArrayList();
                        v |= 0x4000;
                    }
                    this.sealedSubclassFqName_.add(h0.readInt32());
                    continue;
                label_100:
                    int v4 = h0.pushLimit(h0.readRawVarint32());
                    if((v & 0x4000) != 0x4000 && h0.getBytesUntilLimit() > 0) {
                        this.sealedSubclassFqName_ = new ArrayList();
                        v |= 0x4000;
                    }
                    while(h0.getBytesUntilLimit() > 0) {
                        this.sealedSubclassFqName_.add(h0.readInt32());
                    }
                    h0.popLimit(v4);
                    continue;
                label_112:
                    if((this.bitField0_ & 16) == 16) {
                        t0 = this.inlineClassUnderlyingType_.toBuilder();
                    }
                    ProtoBuf.Type protoBuf$Type0 = (ProtoBuf.Type)h0.readMessage(ProtoBuf.Type.PARSER, k0);
                    this.inlineClassUnderlyingType_ = protoBuf$Type0;
                    if(t0 != null) {
                        t0.mergeFrom(protoBuf$Type0);
                        this.inlineClassUnderlyingType_ = t0.buildPartial();
                    }
                    this.bitField0_ |= 16;
                    continue;
                label_124:
                    if((v & 0x80) != 0x80) {
                        this.contextReceiverType_ = new ArrayList();
                        v |= 0x80;
                    }
                    this.contextReceiverType_.add(h0.readMessage(ProtoBuf.Type.PARSER, k0));
                    continue;
                label_129:
                    if((v & 0x100) != 0x100) {
                        this.contextReceiverTypeId_ = new ArrayList();
                        v |= 0x100;
                    }
                    this.contextReceiverTypeId_.add(h0.readInt32());
                    continue;
                label_134:
                    int v5 = h0.pushLimit(h0.readRawVarint32());
                    if((v & 0x100) != 0x100 && h0.getBytesUntilLimit() > 0) {
                        this.contextReceiverTypeId_ = new ArrayList();
                        v |= 0x100;
                    }
                    while(h0.getBytesUntilLimit() > 0) {
                        this.contextReceiverTypeId_.add(h0.readInt32());
                    }
                    h0.popLimit(v5);
                    continue;
                label_143:
                    if((v & 0x40000) != 0x40000) {
                        this.multiFieldValueClassUnderlyingName_ = new ArrayList();
                        v |= 0x40000;
                    }
                    this.multiFieldValueClassUnderlyingName_.add(h0.readInt32());
                    continue;
                label_148:
                    int v6 = h0.pushLimit(h0.readRawVarint32());
                    if((v & 0x40000) != 0x40000 && h0.getBytesUntilLimit() > 0) {
                        this.multiFieldValueClassUnderlyingName_ = new ArrayList();
                        v |= 0x40000;
                    }
                    while(h0.getBytesUntilLimit() > 0) {
                        this.multiFieldValueClassUnderlyingName_.add(h0.readInt32());
                    }
                    h0.popLimit(v6);
                    continue;
                label_157:
                    if((v & 0x80000) != 0x80000) {
                        this.multiFieldValueClassUnderlyingType_ = new ArrayList();
                        v |= 0x80000;
                    }
                    this.multiFieldValueClassUnderlyingType_.add(h0.readMessage(ProtoBuf.Type.PARSER, k0));
                    continue;
                label_162:
                    if((v & 0x100000) != 0x100000) {
                        this.multiFieldValueClassUnderlyingTypeId_ = new ArrayList();
                        v |= 0x100000;
                    }
                    this.multiFieldValueClassUnderlyingTypeId_.add(h0.readInt32());
                    continue;
                label_167:
                    int v7 = h0.pushLimit(h0.readRawVarint32());
                    if((v & 0x100000) != 0x100000 && h0.getBytesUntilLimit() > 0) {
                        this.multiFieldValueClassUnderlyingTypeId_ = new ArrayList();
                        v |= 0x100000;
                    }
                    while(h0.getBytesUntilLimit() > 0) {
                        this.multiFieldValueClassUnderlyingTypeId_.add(h0.readInt32());
                    }
                    h0.popLimit(v7);
                    continue;
                label_176:
                    if((this.bitField0_ & 0x40) == 0x40) {
                        t0 = this.typeTable_.toBuilder();
                    }
                    ProtoBuf.TypeTable protoBuf$TypeTable0 = (ProtoBuf.TypeTable)h0.readMessage(ProtoBuf.TypeTable.PARSER, k0);
                    this.typeTable_ = protoBuf$TypeTable0;
                    if(t0 != null) {
                        ((Z)t0).mergeFrom(protoBuf$TypeTable0);
                        this.typeTable_ = ((Z)t0).buildPartial();
                    }
                    this.bitField0_ |= 0x40;
                    continue;
                label_185:
                    if((v & 0x400000) != 0x400000) {
                        this.versionRequirement_ = new ArrayList();
                        v |= 0x400000;
                    }
                    this.versionRequirement_.add(h0.readInt32());
                    continue;
                label_190:
                    int v8 = h0.pushLimit(h0.readRawVarint32());
                    if((v & 0x400000) != 0x400000 && h0.getBytesUntilLimit() > 0) {
                        this.versionRequirement_ = new ArrayList();
                        v |= 0x400000;
                    }
                    while(h0.getBytesUntilLimit() > 0) {
                        this.versionRequirement_.add(h0.readInt32());
                    }
                    h0.popLimit(v8);
                    continue;
                label_199:
                    if((this.bitField0_ & 0x80) == 0x80) {
                        t0 = this.versionRequirementTable_.toBuilder();
                    }
                    ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0 = (ProtoBuf.VersionRequirementTable)h0.readMessage(ProtoBuf.VersionRequirementTable.PARSER, k0);
                    this.versionRequirementTable_ = protoBuf$VersionRequirementTable0;
                    if(t0 != null) {
                        ((h0)t0).mergeFrom(protoBuf$VersionRequirementTable0);
                        this.versionRequirementTable_ = ((h0)t0).buildPartial();
                    }
                    this.bitField0_ |= 0x80;
                    continue;
                label_212:
                    IOException iOException1 = iOException0;
                    throw new InvalidProtocolBufferException(iOException1.getMessage()).setUnfinishedMessage(this);
                }
                catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                    invalidProtocolBufferException1 = invalidProtocolBufferException0;
                    throw invalidProtocolBufferException1.setUnfinishedMessage(this);
                }
                catch(IOException iOException0) {
                    goto label_212;
                }
                throw invalidProtocolBufferException1.setUnfinishedMessage(this);
            }
            catch(Throwable throwable0) {
                throwable1 = throwable0;
            }
        label_218:
            if((v & 0x20) == 0x20) {
                this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
            }
            if((v & 8) == 8) {
                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
            }
            if((v & 16) == 16) {
                this.supertype_ = Collections.unmodifiableList(this.supertype_);
            }
            if((v & 0x40) == 0x40) {
                this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
            }
            if((v & 0x200) == 0x200) {
                this.constructor_ = Collections.unmodifiableList(this.constructor_);
            }
            if((v & 0x400) == 0x400) {
                this.function_ = Collections.unmodifiableList(this.function_);
            }
            if((v & 0x800) == 0x800) {
                this.property_ = Collections.unmodifiableList(this.property_);
            }
            if((v & 0x1000) == 0x1000) {
                this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
            }
            if((v & 0x2000) == 0x2000) {
                this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
            }
            if((v & 0x4000) == 0x4000) {
                this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
            }
            if((v & 0x80) == 0x80) {
                this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
            }
            if((v & 0x100) == 0x100) {
                this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
            }
            if((v & 0x40000) == 0x40000) {
                this.multiFieldValueClassUnderlyingName_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingName_);
            }
            if((v & 0x80000) == 0x80000) {
                this.multiFieldValueClassUnderlyingType_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingType_);
            }
            if((v & 0x100000) == 0x100000) {
                this.multiFieldValueClassUnderlyingTypeId_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingTypeId_);
            }
            if((v & 0x400000) == 0x400000) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
            }
            try {
                i0.flush();
                goto label_255;
            }
            catch(IOException unused_ex) {
                goto label_255;
            }
            catch(Throwable throwable2) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable2;
        label_255:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable1;
        }
        if((v & 0x20) == 0x20) {
            this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
        }
        if((v & 8) == 8) {
            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
        }
        if((v & 16) == 16) {
            this.supertype_ = Collections.unmodifiableList(this.supertype_);
        }
        if((v & 0x40) == 0x40) {
            this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
        }
        if((v & 0x200) == 0x200) {
            this.constructor_ = Collections.unmodifiableList(this.constructor_);
        }
        if((v & 0x400) == 0x400) {
            this.function_ = Collections.unmodifiableList(this.function_);
        }
        if((v & 0x800) == 0x800) {
            this.property_ = Collections.unmodifiableList(this.property_);
        }
        if((v & 0x1000) == 0x1000) {
            this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
        }
        if((v & 0x2000) == 0x2000) {
            this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
        }
        if((v & 0x4000) == 0x4000) {
            this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
        }
        if((v & 0x80) == 0x80) {
            this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
        }
        if((v & 0x100) == 0x100) {
            this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
        }
        if((v & 0x40000) == 0x40000) {
            this.multiFieldValueClassUnderlyingName_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingName_);
        }
        if((v & 0x80000) == 0x80000) {
            this.multiFieldValueClassUnderlyingType_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingType_);
        }
        if((v & 0x100000) == 0x100000) {
            this.multiFieldValueClassUnderlyingTypeId_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingTypeId_);
        }
        if((v & 0x400000) == 0x400000) {
            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
        }
        try {
            i0.flush();
            goto label_295;
        }
        catch(IOException unused_ex) {
            goto label_295;
        }
        catch(Throwable throwable3) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable3;
    label_295:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.Class(kotlin.reflect.jvm.internal.impl.protobuf.h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.Class(q q0) {
        super(q0);
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.Class(q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.Class(boolean z) {
        super();
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = kotlin.reflect.jvm.internal.impl.protobuf.g.EMPTY;
    }

    public static List access$10000(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.property_;
    }

    public static List access$10002(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.property_ = list0;
        return list0;
    }

    public static List access$10100(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.typeAlias_;
    }

    public static List access$10102(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.typeAlias_ = list0;
        return list0;
    }

    public static List access$10200(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.enumEntry_;
    }

    public static List access$10202(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.enumEntry_ = list0;
        return list0;
    }

    public static List access$10300(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.sealedSubclassFqName_;
    }

    public static List access$10302(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.sealedSubclassFqName_ = list0;
        return list0;
    }

    public static int access$10402(ProtoBuf.Class protoBuf$Class0, int v) {
        protoBuf$Class0.inlineClassUnderlyingPropertyName_ = v;
        return v;
    }

    public static ProtoBuf.Type access$10502(ProtoBuf.Class protoBuf$Class0, ProtoBuf.Type protoBuf$Type0) {
        protoBuf$Class0.inlineClassUnderlyingType_ = protoBuf$Type0;
        return protoBuf$Type0;
    }

    public static int access$10602(ProtoBuf.Class protoBuf$Class0, int v) {
        protoBuf$Class0.inlineClassUnderlyingTypeId_ = v;
        return v;
    }

    public static List access$10700(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.multiFieldValueClassUnderlyingName_;
    }

    public static List access$10702(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.multiFieldValueClassUnderlyingName_ = list0;
        return list0;
    }

    public static List access$10800(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.multiFieldValueClassUnderlyingType_;
    }

    public static List access$10802(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.multiFieldValueClassUnderlyingType_ = list0;
        return list0;
    }

    public static List access$10900(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.multiFieldValueClassUnderlyingTypeId_;
    }

    public static List access$10902(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.multiFieldValueClassUnderlyingTypeId_ = list0;
        return list0;
    }

    public static ProtoBuf.TypeTable access$11002(ProtoBuf.Class protoBuf$Class0, ProtoBuf.TypeTable protoBuf$TypeTable0) {
        protoBuf$Class0.typeTable_ = protoBuf$TypeTable0;
        return protoBuf$TypeTable0;
    }

    public static List access$11100(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.versionRequirement_;
    }

    public static List access$11102(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.versionRequirement_ = list0;
        return list0;
    }

    public static ProtoBuf.VersionRequirementTable access$11202(ProtoBuf.Class protoBuf$Class0, ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0) {
        protoBuf$Class0.versionRequirementTable_ = protoBuf$VersionRequirementTable0;
        return protoBuf$VersionRequirementTable0;
    }

    public static int access$11302(ProtoBuf.Class protoBuf$Class0, int v) {
        protoBuf$Class0.bitField0_ = v;
        return v;
    }

    public static kotlin.reflect.jvm.internal.impl.protobuf.g access$11400(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.unknownFields;
    }

    public static int access$8902(ProtoBuf.Class protoBuf$Class0, int v) {
        protoBuf$Class0.flags_ = v;
        return v;
    }

    public static int access$9002(ProtoBuf.Class protoBuf$Class0, int v) {
        protoBuf$Class0.fqName_ = v;
        return v;
    }

    public static int access$9102(ProtoBuf.Class protoBuf$Class0, int v) {
        protoBuf$Class0.companionObjectName_ = v;
        return v;
    }

    public static List access$9200(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.typeParameter_;
    }

    public static List access$9202(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.typeParameter_ = list0;
        return list0;
    }

    public static List access$9300(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.supertype_;
    }

    public static List access$9302(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.supertype_ = list0;
        return list0;
    }

    public static List access$9400(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.supertypeId_;
    }

    public static List access$9402(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.supertypeId_ = list0;
        return list0;
    }

    public static List access$9500(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.nestedClassName_;
    }

    public static List access$9502(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.nestedClassName_ = list0;
        return list0;
    }

    public static List access$9600(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.contextReceiverType_;
    }

    public static List access$9602(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.contextReceiverType_ = list0;
        return list0;
    }

    public static List access$9700(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.contextReceiverTypeId_;
    }

    public static List access$9702(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.contextReceiverTypeId_ = list0;
        return list0;
    }

    public static List access$9800(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.constructor_;
    }

    public static List access$9802(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.constructor_ = list0;
        return list0;
    }

    public static List access$9900(ProtoBuf.Class protoBuf$Class0) {
        return protoBuf$Class0.function_;
    }

    public static List access$9902(ProtoBuf.Class protoBuf$Class0, List list0) {
        protoBuf$Class0.function_ = list0;
        return list0;
    }

    public int getCompanionObjectName() {
        return this.companionObjectName_;
    }

    public ProtoBuf.Constructor getConstructor(int v) {
        return (ProtoBuf.Constructor)this.constructor_.get(v);
    }

    public int getConstructorCount() {
        return this.constructor_.size();
    }

    public List getConstructorList() {
        return this.constructor_;
    }

    public ProtoBuf.Type getContextReceiverType(int v) {
        return (ProtoBuf.Type)this.contextReceiverType_.get(v);
    }

    public int getContextReceiverTypeCount() {
        return this.contextReceiverType_.size();
    }

    public List getContextReceiverTypeIdList() {
        return this.contextReceiverTypeId_;
    }

    public List getContextReceiverTypeList() {
        return this.contextReceiverType_;
    }

    public static ProtoBuf.Class getDefaultInstance() {
        return ProtoBuf.Class.defaultInstance;
    }

    public ProtoBuf.Class getDefaultInstanceForType() {
        return ProtoBuf.Class.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.h
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.EnumEntry getEnumEntry(int v) {
        return (ProtoBuf.EnumEntry)this.enumEntry_.get(v);
    }

    public int getEnumEntryCount() {
        return this.enumEntry_.size();
    }

    public List getEnumEntryList() {
        return this.enumEntry_;
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getFqName() {
        return this.fqName_;
    }

    public ProtoBuf.Function getFunction(int v) {
        return (ProtoBuf.Function)this.function_.get(v);
    }

    public int getFunctionCount() {
        return this.function_.size();
    }

    public List getFunctionList() {
        return this.function_;
    }

    public int getInlineClassUnderlyingPropertyName() {
        return this.inlineClassUnderlyingPropertyName_;
    }

    public ProtoBuf.Type getInlineClassUnderlyingType() {
        return this.inlineClassUnderlyingType_;
    }

    public int getInlineClassUnderlyingTypeId() {
        return this.inlineClassUnderlyingTypeId_;
    }

    public int getMultiFieldValueClassUnderlyingNameCount() {
        return this.multiFieldValueClassUnderlyingName_.size();
    }

    public List getMultiFieldValueClassUnderlyingNameList() {
        return this.multiFieldValueClassUnderlyingName_;
    }

    public ProtoBuf.Type getMultiFieldValueClassUnderlyingType(int v) {
        return (ProtoBuf.Type)this.multiFieldValueClassUnderlyingType_.get(v);
    }

    public int getMultiFieldValueClassUnderlyingTypeCount() {
        return this.multiFieldValueClassUnderlyingType_.size();
    }

    public int getMultiFieldValueClassUnderlyingTypeIdCount() {
        return this.multiFieldValueClassUnderlyingTypeId_.size();
    }

    public List getMultiFieldValueClassUnderlyingTypeIdList() {
        return this.multiFieldValueClassUnderlyingTypeId_;
    }

    public List getMultiFieldValueClassUnderlyingTypeList() {
        return this.multiFieldValueClassUnderlyingType_;
    }

    public List getNestedClassNameList() {
        return this.nestedClassName_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.Class.PARSER;
    }

    public ProtoBuf.Property getProperty(int v) {
        return (ProtoBuf.Property)this.property_.get(v);
    }

    public int getPropertyCount() {
        return this.property_.size();
    }

    public List getPropertyList() {
        return this.property_;
    }

    public List getSealedSubclassFqNameList() {
        return this.sealedSubclassFqName_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public int getSerializedSize() {
        int v1 = this.memoizedSerializedSize;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.flags_) : 0;
        int v4 = 0;
        for(int v3 = 0; v3 < this.supertypeId_.size(); ++v3) {
            v4 += i.computeInt32SizeNoTag(((int)(((Integer)this.supertypeId_.get(v3)))));
        }
        int v5 = this.getSupertypeIdList().isEmpty() ? v2 + v4 : v2 + v4 + 1 + i.computeInt32SizeNoTag(v4);
        this.supertypeIdMemoizedSerializedSize = v4;
        if((this.bitField0_ & 2) == 2) {
            v5 += i.computeInt32Size(3, this.fqName_);
        }
        if((this.bitField0_ & 4) == 4) {
            v5 += i.computeInt32Size(4, this.companionObjectName_);
        }
        for(int v6 = 0; v6 < this.typeParameter_.size(); ++v6) {
            v5 += i.computeMessageSize(5, ((E)this.typeParameter_.get(v6)));
        }
        for(int v7 = 0; v7 < this.supertype_.size(); ++v7) {
            v5 += i.computeMessageSize(6, ((E)this.supertype_.get(v7)));
        }
        int v9 = 0;
        for(int v8 = 0; v8 < this.nestedClassName_.size(); ++v8) {
            v9 += i.computeInt32SizeNoTag(((int)(((Integer)this.nestedClassName_.get(v8)))));
        }
        int v10 = this.getNestedClassNameList().isEmpty() ? v5 + v9 : v5 + v9 + 1 + i.computeInt32SizeNoTag(v9);
        this.nestedClassNameMemoizedSerializedSize = v9;
        for(int v11 = 0; v11 < this.constructor_.size(); ++v11) {
            v10 += i.computeMessageSize(8, ((E)this.constructor_.get(v11)));
        }
        for(int v12 = 0; v12 < this.function_.size(); ++v12) {
            v10 += i.computeMessageSize(9, ((E)this.function_.get(v12)));
        }
        for(int v13 = 0; v13 < this.property_.size(); ++v13) {
            v10 += i.computeMessageSize(10, ((E)this.property_.get(v13)));
        }
        for(int v14 = 0; v14 < this.typeAlias_.size(); ++v14) {
            v10 += i.computeMessageSize(11, ((E)this.typeAlias_.get(v14)));
        }
        for(int v15 = 0; v15 < this.enumEntry_.size(); ++v15) {
            v10 += i.computeMessageSize(13, ((E)this.enumEntry_.get(v15)));
        }
        int v17 = 0;
        for(int v16 = 0; v16 < this.sealedSubclassFqName_.size(); ++v16) {
            v17 += i.computeInt32SizeNoTag(((int)(((Integer)this.sealedSubclassFqName_.get(v16)))));
        }
        int v18 = this.getSealedSubclassFqNameList().isEmpty() ? v10 + v17 : v10 + v17 + 2 + i.computeInt32SizeNoTag(v17);
        this.sealedSubclassFqNameMemoizedSerializedSize = v17;
        if((this.bitField0_ & 8) == 8) {
            v18 += i.computeInt32Size(17, this.inlineClassUnderlyingPropertyName_);
        }
        if((this.bitField0_ & 16) == 16) {
            v18 += i.computeMessageSize(18, this.inlineClassUnderlyingType_);
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            v18 += i.computeInt32Size(19, this.inlineClassUnderlyingTypeId_);
        }
        for(int v19 = 0; v19 < this.contextReceiverType_.size(); ++v19) {
            v18 += i.computeMessageSize(20, ((E)this.contextReceiverType_.get(v19)));
        }
        int v21 = 0;
        for(int v20 = 0; v20 < this.contextReceiverTypeId_.size(); ++v20) {
            v21 += i.computeInt32SizeNoTag(((int)(((Integer)this.contextReceiverTypeId_.get(v20)))));
        }
        int v22 = this.getContextReceiverTypeIdList().isEmpty() ? v18 + v21 : v18 + v21 + 2 + i.computeInt32SizeNoTag(v21);
        this.contextReceiverTypeIdMemoizedSerializedSize = v21;
        int v24 = 0;
        for(int v23 = 0; v23 < this.multiFieldValueClassUnderlyingName_.size(); ++v23) {
            v24 += i.computeInt32SizeNoTag(((int)(((Integer)this.multiFieldValueClassUnderlyingName_.get(v23)))));
        }
        int v25 = this.getMultiFieldValueClassUnderlyingNameList().isEmpty() ? v22 + v24 : v22 + v24 + 2 + i.computeInt32SizeNoTag(v24);
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = v24;
        for(int v26 = 0; v26 < this.multiFieldValueClassUnderlyingType_.size(); ++v26) {
            v25 += i.computeMessageSize(23, ((E)this.multiFieldValueClassUnderlyingType_.get(v26)));
        }
        int v28 = 0;
        for(int v27 = 0; v27 < this.multiFieldValueClassUnderlyingTypeId_.size(); ++v27) {
            v28 += i.computeInt32SizeNoTag(((int)(((Integer)this.multiFieldValueClassUnderlyingTypeId_.get(v27)))));
        }
        int v29 = this.getMultiFieldValueClassUnderlyingTypeIdList().isEmpty() ? v25 + v28 : v25 + v28 + 2 + i.computeInt32SizeNoTag(v28);
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = v28;
        if((this.bitField0_ & 0x40) == 0x40) {
            v29 += i.computeMessageSize(30, this.typeTable_);
        }
        int v30 = 0;
        for(int v = 0; v < this.versionRequirement_.size(); ++v) {
            v30 += i.computeInt32SizeNoTag(((int)(((Integer)this.versionRequirement_.get(v)))));
        }
        int v31 = this.getVersionRequirementList().size() * 2 + (v29 + v30);
        if((this.bitField0_ & 0x80) == 0x80) {
            v31 += i.computeMessageSize(0x20, this.versionRequirementTable_);
        }
        int v32 = this.extensionsSerializedSize();
        int v33 = this.unknownFields.size() + (v32 + v31);
        this.memoizedSerializedSize = v33;
        return v33;
    }

    public ProtoBuf.Type getSupertype(int v) {
        return (ProtoBuf.Type)this.supertype_.get(v);
    }

    public int getSupertypeCount() {
        return this.supertype_.size();
    }

    public List getSupertypeIdList() {
        return this.supertypeId_;
    }

    public List getSupertypeList() {
        return this.supertype_;
    }

    public ProtoBuf.TypeAlias getTypeAlias(int v) {
        return (ProtoBuf.TypeAlias)this.typeAlias_.get(v);
    }

    public int getTypeAliasCount() {
        return this.typeAlias_.size();
    }

    public List getTypeAliasList() {
        return this.typeAlias_;
    }

    public ProtoBuf.TypeParameter getTypeParameter(int v) {
        return (ProtoBuf.TypeParameter)this.typeParameter_.get(v);
    }

    public int getTypeParameterCount() {
        return this.typeParameter_.size();
    }

    public List getTypeParameterList() {
        return this.typeParameter_;
    }

    public ProtoBuf.TypeTable getTypeTable() {
        return this.typeTable_;
    }

    public List getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public ProtoBuf.VersionRequirementTable getVersionRequirementTable() {
        return this.versionRequirementTable_;
    }

    public boolean hasCompanionObjectName() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasFqName() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasInlineClassUnderlyingPropertyName() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasInlineClassUnderlyingType() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasInlineClassUnderlyingTypeId() {
        return (this.bitField0_ & 0x20) == 0x20;
    }

    public boolean hasTypeTable() {
        return (this.bitField0_ & 0x40) == 0x40;
    }

    public boolean hasVersionRequirementTable() {
        return (this.bitField0_ & 0x80) == 0x80;
    }

    private void initFields() {
        this.flags_ = 6;
        this.fqName_ = 0;
        this.companionObjectName_ = 0;
        this.typeParameter_ = Collections.emptyList();
        this.supertype_ = Collections.emptyList();
        this.supertypeId_ = Collections.emptyList();
        this.nestedClassName_ = Collections.emptyList();
        this.contextReceiverType_ = Collections.emptyList();
        this.contextReceiverTypeId_ = Collections.emptyList();
        this.constructor_ = Collections.emptyList();
        this.function_ = Collections.emptyList();
        this.property_ = Collections.emptyList();
        this.typeAlias_ = Collections.emptyList();
        this.enumEntry_ = Collections.emptyList();
        this.sealedSubclassFqName_ = Collections.emptyList();
        this.inlineClassUnderlyingPropertyName_ = 0;
        this.inlineClassUnderlyingType_ = ProtoBuf.Type.getDefaultInstance();
        this.inlineClassUnderlyingTypeId_ = 0;
        this.multiFieldValueClassUnderlyingName_ = Collections.emptyList();
        this.multiFieldValueClassUnderlyingType_ = Collections.emptyList();
        this.multiFieldValueClassUnderlyingTypeId_ = Collections.emptyList();
        this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
        this.versionRequirement_ = Collections.emptyList();
        this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.h
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        if(!this.hasFqName()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        for(int v1 = 0; v1 < this.getTypeParameterCount(); ++v1) {
            if(!this.getTypeParameter(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        for(int v2 = 0; v2 < this.getSupertypeCount(); ++v2) {
            if(!this.getSupertype(v2).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        for(int v3 = 0; v3 < this.getContextReceiverTypeCount(); ++v3) {
            if(!this.getContextReceiverType(v3).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        for(int v4 = 0; v4 < this.getConstructorCount(); ++v4) {
            if(!this.getConstructor(v4).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        for(int v5 = 0; v5 < this.getFunctionCount(); ++v5) {
            if(!this.getFunction(v5).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        for(int v6 = 0; v6 < this.getPropertyCount(); ++v6) {
            if(!this.getProperty(v6).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        for(int v7 = 0; v7 < this.getTypeAliasCount(); ++v7) {
            if(!this.getTypeAlias(v7).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        for(int v8 = 0; v8 < this.getEnumEntryCount(); ++v8) {
            if(!this.getEnumEntry(v8).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        if(this.hasInlineClassUnderlyingType() && !this.getInlineClassUnderlyingType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        for(int v9 = 0; v9 < this.getMultiFieldValueClassUnderlyingTypeCount(); ++v9) {
            if(!this.getMultiFieldValueClassUnderlyingType(v9).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        if(this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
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

    public static k8.g newBuilder() {
        return new k8.g();
    }

    public static k8.g newBuilder(ProtoBuf.Class protoBuf$Class0) {
        return ProtoBuf.Class.newBuilder().mergeFrom(protoBuf$Class0);
    }

    public k8.g newBuilderForType() {
        return ProtoBuf.Class.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public static ProtoBuf.Class parseFrom(InputStream inputStream0, k k0) {
        return (ProtoBuf.Class)((d)ProtoBuf.Class.PARSER).parseFrom(inputStream0, k0);
    }

    public k8.g toBuilder() {
        return ProtoBuf.Class.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public void writeTo(i i0) {
        this.getSerializedSize();
        r r0 = this.newExtensionWriter();
        if((this.bitField0_ & 1) == 1) {
            i0.writeInt32(1, this.flags_);
        }
        if(this.getSupertypeIdList().size() > 0) {
            i0.writeRawVarint32(18);
            i0.writeRawVarint32(this.supertypeIdMemoizedSerializedSize);
        }
        for(int v1 = 0; v1 < this.supertypeId_.size(); ++v1) {
            i0.writeInt32NoTag(((int)(((Integer)this.supertypeId_.get(v1)))));
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeInt32(3, this.fqName_);
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeInt32(4, this.companionObjectName_);
        }
        for(int v2 = 0; v2 < this.typeParameter_.size(); ++v2) {
            i0.writeMessage(5, ((E)this.typeParameter_.get(v2)));
        }
        for(int v3 = 0; v3 < this.supertype_.size(); ++v3) {
            i0.writeMessage(6, ((E)this.supertype_.get(v3)));
        }
        if(this.getNestedClassNameList().size() > 0) {
            i0.writeRawVarint32(58);
            i0.writeRawVarint32(this.nestedClassNameMemoizedSerializedSize);
        }
        for(int v4 = 0; v4 < this.nestedClassName_.size(); ++v4) {
            i0.writeInt32NoTag(((int)(((Integer)this.nestedClassName_.get(v4)))));
        }
        for(int v5 = 0; v5 < this.constructor_.size(); ++v5) {
            i0.writeMessage(8, ((E)this.constructor_.get(v5)));
        }
        for(int v6 = 0; v6 < this.function_.size(); ++v6) {
            i0.writeMessage(9, ((E)this.function_.get(v6)));
        }
        for(int v7 = 0; v7 < this.property_.size(); ++v7) {
            i0.writeMessage(10, ((E)this.property_.get(v7)));
        }
        for(int v8 = 0; v8 < this.typeAlias_.size(); ++v8) {
            i0.writeMessage(11, ((E)this.typeAlias_.get(v8)));
        }
        for(int v9 = 0; v9 < this.enumEntry_.size(); ++v9) {
            i0.writeMessage(13, ((E)this.enumEntry_.get(v9)));
        }
        if(this.getSealedSubclassFqNameList().size() > 0) {
            i0.writeRawVarint32(130);
            i0.writeRawVarint32(this.sealedSubclassFqNameMemoizedSerializedSize);
        }
        for(int v10 = 0; v10 < this.sealedSubclassFqName_.size(); ++v10) {
            i0.writeInt32NoTag(((int)(((Integer)this.sealedSubclassFqName_.get(v10)))));
        }
        if((this.bitField0_ & 8) == 8) {
            i0.writeInt32(17, this.inlineClassUnderlyingPropertyName_);
        }
        if((this.bitField0_ & 16) == 16) {
            i0.writeMessage(18, this.inlineClassUnderlyingType_);
        }
        if((this.bitField0_ & 0x20) == 0x20) {
            i0.writeInt32(19, this.inlineClassUnderlyingTypeId_);
        }
        for(int v11 = 0; v11 < this.contextReceiverType_.size(); ++v11) {
            i0.writeMessage(20, ((E)this.contextReceiverType_.get(v11)));
        }
        if(this.getContextReceiverTypeIdList().size() > 0) {
            i0.writeRawVarint32(170);
            i0.writeRawVarint32(this.contextReceiverTypeIdMemoizedSerializedSize);
        }
        for(int v12 = 0; v12 < this.contextReceiverTypeId_.size(); ++v12) {
            i0.writeInt32NoTag(((int)(((Integer)this.contextReceiverTypeId_.get(v12)))));
        }
        if(this.getMultiFieldValueClassUnderlyingNameList().size() > 0) {
            i0.writeRawVarint32(0xB2);
            i0.writeRawVarint32(this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize);
        }
        for(int v13 = 0; v13 < this.multiFieldValueClassUnderlyingName_.size(); ++v13) {
            i0.writeInt32NoTag(((int)(((Integer)this.multiFieldValueClassUnderlyingName_.get(v13)))));
        }
        for(int v14 = 0; v14 < this.multiFieldValueClassUnderlyingType_.size(); ++v14) {
            i0.writeMessage(23, ((E)this.multiFieldValueClassUnderlyingType_.get(v14)));
        }
        if(this.getMultiFieldValueClassUnderlyingTypeIdList().size() > 0) {
            i0.writeRawVarint32(0xC2);
            i0.writeRawVarint32(this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize);
        }
        for(int v15 = 0; v15 < this.multiFieldValueClassUnderlyingTypeId_.size(); ++v15) {
            i0.writeInt32NoTag(((int)(((Integer)this.multiFieldValueClassUnderlyingTypeId_.get(v15)))));
        }
        if((this.bitField0_ & 0x40) == 0x40) {
            i0.writeMessage(30, this.typeTable_);
        }
        for(int v = 0; v < this.versionRequirement_.size(); ++v) {
            i0.writeInt32(0x1F, ((int)(((Integer)this.versionRequirement_.get(v)))));
        }
        if((this.bitField0_ & 0x80) == 0x80) {
            i0.writeMessage(0x20, this.versionRequirementTable_);
        }
        r0.writeUntil(19000, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

