package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.A;
import k8.B;
import k8.F;
import k8.Z;
import k8.a;
import k8.h0;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.r;

public final class ProtoBuf.Package extends ExtendableMessage implements F {
    public static G PARSER;
    private int bitField0_;
    private static final ProtoBuf.Package defaultInstance;
    private List function_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private List property_;
    private List typeAlias_;
    private ProtoBuf.TypeTable typeTable_;
    private final g unknownFields;
    private ProtoBuf.VersionRequirementTable versionRequirementTable_;

    static {
        ProtoBuf.Package.PARSER = new A();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.Package protoBuf$Package0 = new ProtoBuf.Package(true);
        ProtoBuf.Package.defaultInstance = protoBuf$Package0;
        protoBuf$Package0.initFields();
    }

    private ProtoBuf.Package(h h0, k k0) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = g.newOutput();
        i i0 = i.newInstance(f0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                Z z1 = null;
                int v1 = h0.readTag();
            alab1:
                switch(v1) {
                    case 0: {
                        z = true;
                        continue;
                    }
                    case 26: {
                        goto label_43;
                    }
                    case 34: {
                        goto label_48;
                    }
                    default: {
                        if(v1 == 42) {
                            goto label_36;
                        }
                        else {
                            switch(v1) {
                                case 0xF2: {
                                    if((this.bitField0_ & 1) == 1) {
                                        z1 = this.typeTable_.toBuilder();
                                    }
                                    ProtoBuf.TypeTable protoBuf$TypeTable0 = (ProtoBuf.TypeTable)h0.readMessage(ProtoBuf.TypeTable.PARSER, k0);
                                    this.typeTable_ = protoBuf$TypeTable0;
                                    if(z1 != null) {
                                        z1.mergeFrom(protoBuf$TypeTable0);
                                        this.typeTable_ = z1.buildPartial();
                                    }
                                    this.bitField0_ |= 1;
                                    break alab1;
                                }
                                case 0x102: {
                                    if((this.bitField0_ & 2) == 2) {
                                        z1 = this.versionRequirementTable_.toBuilder();
                                    }
                                    ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0 = (ProtoBuf.VersionRequirementTable)h0.readMessage(ProtoBuf.VersionRequirementTable.PARSER, k0);
                                    this.versionRequirementTable_ = protoBuf$VersionRequirementTable0;
                                    if(z1 != null) {
                                        ((h0)z1).mergeFrom(protoBuf$VersionRequirementTable0);
                                        this.versionRequirementTable_ = ((h0)z1).buildPartial();
                                    }
                                    this.bitField0_ |= 2;
                                    break alab1;
                                }
                                default: {
                                    if(this.parseUnknownField(h0, i0, k0, v1)) {
                                        break alab1;
                                    }
                                }
                            }
                        }
                        z = true;
                        continue;
                    }
                }
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                throw invalidProtocolBufferException0.setUnfinishedMessage(this);
            }
            catch(IOException iOException0) {
                throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
            }
            catch(Throwable throwable0) {
                goto label_60;
            }
            continue;
            try {
                try {
                label_36:
                    if((v & 4) != 4) {
                        this.typeAlias_ = new ArrayList();
                        v |= 4;
                    }
                    this.typeAlias_.add(h0.readMessage(ProtoBuf.TypeAlias.PARSER, k0));
                    continue;
                label_43:
                    if((v & 1) != 1) {
                        this.function_ = new ArrayList();
                        v |= 1;
                    }
                    this.function_.add(h0.readMessage(ProtoBuf.Function.PARSER, k0));
                    continue;
                label_48:
                    if((v & 2) != 2) {
                        this.property_ = new ArrayList();
                        v |= 2;
                    }
                    this.property_.add(h0.readMessage(ProtoBuf.Property.PARSER, k0));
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
        label_60:
            if((v & 1) == 1) {
                this.function_ = Collections.unmodifiableList(this.function_);
            }
            if((v & 2) == 2) {
                this.property_ = Collections.unmodifiableList(this.property_);
            }
            if((v & 4) == 4) {
                this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
            }
            try {
                i0.flush();
                goto label_71;
            }
            catch(IOException unused_ex) {
                goto label_71;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_71:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 1) == 1) {
            this.function_ = Collections.unmodifiableList(this.function_);
        }
        if((v & 2) == 2) {
            this.property_ = Collections.unmodifiableList(this.property_);
        }
        if((v & 4) == 4) {
            this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
        }
        try {
            i0.flush();
            goto label_85;
        }
        catch(IOException unused_ex) {
            goto label_85;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_85:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.Package(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.Package(q q0) {
        super(q0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.Package(q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.Package(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static List access$11800(ProtoBuf.Package protoBuf$Package0) {
        return protoBuf$Package0.function_;
    }

    public static List access$11802(ProtoBuf.Package protoBuf$Package0, List list0) {
        protoBuf$Package0.function_ = list0;
        return list0;
    }

    public static List access$11900(ProtoBuf.Package protoBuf$Package0) {
        return protoBuf$Package0.property_;
    }

    public static List access$11902(ProtoBuf.Package protoBuf$Package0, List list0) {
        protoBuf$Package0.property_ = list0;
        return list0;
    }

    public static List access$12000(ProtoBuf.Package protoBuf$Package0) {
        return protoBuf$Package0.typeAlias_;
    }

    public static List access$12002(ProtoBuf.Package protoBuf$Package0, List list0) {
        protoBuf$Package0.typeAlias_ = list0;
        return list0;
    }

    public static ProtoBuf.TypeTable access$12102(ProtoBuf.Package protoBuf$Package0, ProtoBuf.TypeTable protoBuf$TypeTable0) {
        protoBuf$Package0.typeTable_ = protoBuf$TypeTable0;
        return protoBuf$TypeTable0;
    }

    public static ProtoBuf.VersionRequirementTable access$12202(ProtoBuf.Package protoBuf$Package0, ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0) {
        protoBuf$Package0.versionRequirementTable_ = protoBuf$VersionRequirementTable0;
        return protoBuf$VersionRequirementTable0;
    }

    public static int access$12302(ProtoBuf.Package protoBuf$Package0, int v) {
        protoBuf$Package0.bitField0_ = v;
        return v;
    }

    public static g access$12400(ProtoBuf.Package protoBuf$Package0) {
        return protoBuf$Package0.unknownFields;
    }

    public static ProtoBuf.Package getDefaultInstance() {
        return ProtoBuf.Package.defaultInstance;
    }

    public ProtoBuf.Package getDefaultInstanceForType() {
        return ProtoBuf.Package.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.F
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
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

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.Package.PARSER;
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

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v3 = 0;
        for(int v2 = 0; v2 < this.function_.size(); ++v2) {
            v3 += i.computeMessageSize(3, ((E)this.function_.get(v2)));
        }
        for(int v4 = 0; v4 < this.property_.size(); ++v4) {
            v3 += i.computeMessageSize(4, ((E)this.property_.get(v4)));
        }
        for(int v1 = 0; v1 < this.typeAlias_.size(); ++v1) {
            v3 += i.computeMessageSize(5, ((E)this.typeAlias_.get(v1)));
        }
        if((this.bitField0_ & 1) == 1) {
            v3 += i.computeMessageSize(30, this.typeTable_);
        }
        if((this.bitField0_ & 2) == 2) {
            v3 += i.computeMessageSize(0x20, this.versionRequirementTable_);
        }
        int v5 = this.extensionsSerializedSize();
        int v6 = this.unknownFields.size() + (v5 + v3);
        this.memoizedSerializedSize = v6;
        return v6;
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

    public ProtoBuf.TypeTable getTypeTable() {
        return this.typeTable_;
    }

    public ProtoBuf.VersionRequirementTable getVersionRequirementTable() {
        return this.versionRequirementTable_;
    }

    public boolean hasTypeTable() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasVersionRequirementTable() {
        return (this.bitField0_ & 2) == 2;
    }

    private void initFields() {
        this.function_ = Collections.emptyList();
        this.property_ = Collections.emptyList();
        this.typeAlias_ = Collections.emptyList();
        this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
        this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.getDefaultInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.F
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        for(int v1 = 0; v1 < this.getFunctionCount(); ++v1) {
            if(!this.getFunction(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        for(int v2 = 0; v2 < this.getPropertyCount(); ++v2) {
            if(!this.getProperty(v2).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        for(int v3 = 0; v3 < this.getTypeAliasCount(); ++v3) {
            if(!this.getTypeAlias(v3).isInitialized()) {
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

    public static B newBuilder() {
        return new B();
    }

    public static B newBuilder(ProtoBuf.Package protoBuf$Package0) {
        return ProtoBuf.Package.newBuilder().mergeFrom(protoBuf$Package0);
    }

    public B newBuilderForType() {
        return ProtoBuf.Package.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public static ProtoBuf.Package parseFrom(InputStream inputStream0, k k0) {
        return (ProtoBuf.Package)((d)ProtoBuf.Package.PARSER).parseFrom(inputStream0, k0);
    }

    public B toBuilder() {
        return ProtoBuf.Package.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public void writeTo(i i0) {
        this.getSerializedSize();
        r r0 = this.newExtensionWriter();
        for(int v1 = 0; v1 < this.function_.size(); ++v1) {
            i0.writeMessage(3, ((E)this.function_.get(v1)));
        }
        for(int v2 = 0; v2 < this.property_.size(); ++v2) {
            i0.writeMessage(4, ((E)this.property_.get(v2)));
        }
        for(int v = 0; v < this.typeAlias_.size(); ++v) {
            i0.writeMessage(5, ((E)this.typeAlias_.get(v)));
        }
        if((this.bitField0_ & 1) == 1) {
            i0.writeMessage(30, this.typeTable_);
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeMessage(0x20, this.versionRequirementTable_);
        }
        r0.writeUntil(200, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

