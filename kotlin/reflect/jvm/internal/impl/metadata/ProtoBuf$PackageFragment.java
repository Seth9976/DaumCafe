package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k8.B;
import k8.C;
import k8.D;
import k8.E;
import k8.N;
import k8.a;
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

public final class ProtoBuf.PackageFragment extends ExtendableMessage implements E {
    public static G PARSER;
    private int bitField0_;
    private List class__;
    private static final ProtoBuf.PackageFragment defaultInstance;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private ProtoBuf.Package package_;
    private ProtoBuf.QualifiedNameTable qualifiedNames_;
    private ProtoBuf.StringTable strings_;
    private final g unknownFields;

    static {
        ProtoBuf.PackageFragment.PARSER = new C();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        ProtoBuf.PackageFragment protoBuf$PackageFragment0 = new ProtoBuf.PackageFragment(true);
        ProtoBuf.PackageFragment.defaultInstance = protoBuf$PackageFragment0;
        protoBuf$PackageFragment0.initFields();
    }

    private ProtoBuf.PackageFragment(h h0, k k0) {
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
                N n0 = null;
                int v1 = h0.readTag();
                if(v1 != 0) {
                    switch(v1) {
                        case 10: {
                            if((this.bitField0_ & 1) == 1) {
                                n0 = this.strings_.toBuilder();
                            }
                            ProtoBuf.StringTable protoBuf$StringTable0 = (ProtoBuf.StringTable)h0.readMessage(ProtoBuf.StringTable.PARSER, k0);
                            this.strings_ = protoBuf$StringTable0;
                            if(n0 != null) {
                                n0.mergeFrom(protoBuf$StringTable0);
                                this.strings_ = n0.buildPartial();
                            }
                            this.bitField0_ |= 1;
                            continue;
                        }
                        case 18: {
                            if((this.bitField0_ & 2) == 2) {
                                n0 = this.qualifiedNames_.toBuilder();
                            }
                            ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable0 = (ProtoBuf.QualifiedNameTable)h0.readMessage(ProtoBuf.QualifiedNameTable.PARSER, k0);
                            this.qualifiedNames_ = protoBuf$QualifiedNameTable0;
                            if(n0 != null) {
                                ((m)n0).mergeFrom(protoBuf$QualifiedNameTable0);
                                this.qualifiedNames_ = ((m)n0).buildPartial();
                            }
                            this.bitField0_ |= 2;
                            continue;
                        }
                        case 26: {
                            if((this.bitField0_ & 4) == 4) {
                                n0 = this.package_.toBuilder();
                            }
                            ProtoBuf.Package protoBuf$Package0 = (ProtoBuf.Package)h0.readMessage(ProtoBuf.Package.PARSER, k0);
                            this.package_ = protoBuf$Package0;
                            if(n0 != null) {
                                ((B)n0).mergeFrom(protoBuf$Package0);
                                this.package_ = ((B)n0).buildPartial();
                            }
                            this.bitField0_ |= 4;
                            continue;
                        }
                        case 34: {
                            if((v & 8) != 8) {
                                this.class__ = new ArrayList();
                                v = 8;
                            }
                            this.class__.add(h0.readMessage(ProtoBuf.Class.PARSER, k0));
                            continue;
                        }
                        default: {
                            if(this.parseUnknownField(h0, i0, k0, v1)) {
                                continue;
                            }
                        }
                    }
                }
                try {
                    try {
                        z = true;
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
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                throw invalidProtocolBufferException0.setUnfinishedMessage(this);
            }
            catch(IOException iOException0) {
                throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
            }
            catch(Throwable throwable0) {
            }
            if((v & 8) == 8) {
                this.class__ = Collections.unmodifiableList(this.class__);
            }
            try {
                i0.flush();
                goto label_67;
            }
            catch(IOException unused_ex) {
                goto label_67;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_67:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 8) == 8) {
            this.class__ = Collections.unmodifiableList(this.class__);
        }
        try {
            i0.flush();
            goto label_77;
        }
        catch(IOException unused_ex) {
            goto label_77;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_77:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public ProtoBuf.PackageFragment(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private ProtoBuf.PackageFragment(q q0) {
        super(q0);
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = q0.getUnknownFields();
    }

    public ProtoBuf.PackageFragment(q q0, a a0) {
        this(q0);
    }

    private ProtoBuf.PackageFragment(boolean z) {
        super();
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static ProtoBuf.StringTable access$22802(ProtoBuf.PackageFragment protoBuf$PackageFragment0, ProtoBuf.StringTable protoBuf$StringTable0) {
        protoBuf$PackageFragment0.strings_ = protoBuf$StringTable0;
        return protoBuf$StringTable0;
    }

    public static ProtoBuf.QualifiedNameTable access$22902(ProtoBuf.PackageFragment protoBuf$PackageFragment0, ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable0) {
        protoBuf$PackageFragment0.qualifiedNames_ = protoBuf$QualifiedNameTable0;
        return protoBuf$QualifiedNameTable0;
    }

    public static ProtoBuf.Package access$23002(ProtoBuf.PackageFragment protoBuf$PackageFragment0, ProtoBuf.Package protoBuf$Package0) {
        protoBuf$PackageFragment0.package_ = protoBuf$Package0;
        return protoBuf$Package0;
    }

    public static List access$23100(ProtoBuf.PackageFragment protoBuf$PackageFragment0) {
        return protoBuf$PackageFragment0.class__;
    }

    public static List access$23102(ProtoBuf.PackageFragment protoBuf$PackageFragment0, List list0) {
        protoBuf$PackageFragment0.class__ = list0;
        return list0;
    }

    public static int access$23202(ProtoBuf.PackageFragment protoBuf$PackageFragment0, int v) {
        protoBuf$PackageFragment0.bitField0_ = v;
        return v;
    }

    public static g access$23300(ProtoBuf.PackageFragment protoBuf$PackageFragment0) {
        return protoBuf$PackageFragment0.unknownFields;
    }

    public ProtoBuf.Class getClass_(int v) {
        return (ProtoBuf.Class)this.class__.get(v);
    }

    public int getClass_Count() {
        return this.class__.size();
    }

    public List getClass_List() {
        return this.class__;
    }

    public static ProtoBuf.PackageFragment getDefaultInstance() {
        return ProtoBuf.PackageFragment.defaultInstance;
    }

    public ProtoBuf.PackageFragment getDefaultInstanceForType() {
        return ProtoBuf.PackageFragment.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.E
    public kotlin.reflect.jvm.internal.impl.protobuf.E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Package getPackage() {
        return this.package_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return ProtoBuf.PackageFragment.PARSER;
    }

    public ProtoBuf.QualifiedNameTable getQualifiedNames() {
        return this.qualifiedNames_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public int getSerializedSize() {
        int v1 = this.memoizedSerializedSize;
        if(v1 != -1) {
            return v1;
        }
        int v2 = (this.bitField0_ & 1) == 1 ? i.computeMessageSize(1, this.strings_) : 0;
        if((this.bitField0_ & 2) == 2) {
            v2 += i.computeMessageSize(2, this.qualifiedNames_);
        }
        if((this.bitField0_ & 4) == 4) {
            v2 += i.computeMessageSize(3, this.package_);
        }
        for(int v = 0; v < this.class__.size(); ++v) {
            v2 += i.computeMessageSize(4, ((kotlin.reflect.jvm.internal.impl.protobuf.E)this.class__.get(v)));
        }
        int v3 = this.extensionsSerializedSize();
        int v4 = this.unknownFields.size() + (v3 + v2);
        this.memoizedSerializedSize = v4;
        return v4;
    }

    public ProtoBuf.StringTable getStrings() {
        return this.strings_;
    }

    public boolean hasPackage() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasQualifiedNames() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasStrings() {
        return (this.bitField0_ & 1) == 1;
    }

    private void initFields() {
        this.strings_ = ProtoBuf.StringTable.getDefaultInstance();
        this.qualifiedNames_ = ProtoBuf.QualifiedNameTable.getDefaultInstance();
        this.package_ = ProtoBuf.Package.getDefaultInstance();
        this.class__ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage, k8.E
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        if(this.hasQualifiedNames() && !this.getQualifiedNames().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        if(this.hasPackage() && !this.getPackage().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        for(int v1 = 0; v1 < this.getClass_Count(); ++v1) {
            if(!this.getClass_(v1).isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
        }
        if(!this.extensionsAreInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static D newBuilder() {
        return new D();
    }

    public static D newBuilder(ProtoBuf.PackageFragment protoBuf$PackageFragment0) {
        return ProtoBuf.PackageFragment.newBuilder().mergeFrom(protoBuf$PackageFragment0);
    }

    public D newBuilderForType() {
        return ProtoBuf.PackageFragment.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public kotlin.reflect.jvm.internal.impl.protobuf.D newBuilderForType() {
        return this.newBuilderForType();
    }

    public static ProtoBuf.PackageFragment parseFrom(InputStream inputStream0, k k0) {
        return (ProtoBuf.PackageFragment)((d)ProtoBuf.PackageFragment.PARSER).parseFrom(inputStream0, k0);
    }

    public D toBuilder() {
        return ProtoBuf.PackageFragment.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public kotlin.reflect.jvm.internal.impl.protobuf.D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$ExtendableMessage
    public void writeTo(i i0) {
        this.getSerializedSize();
        r r0 = this.newExtensionWriter();
        if((this.bitField0_ & 1) == 1) {
            i0.writeMessage(1, this.strings_);
        }
        if((this.bitField0_ & 2) == 2) {
            i0.writeMessage(2, this.qualifiedNames_);
        }
        if((this.bitField0_ & 4) == 4) {
            i0.writeMessage(3, this.package_);
        }
        for(int v = 0; v < this.class__.size(); ++v) {
            i0.writeMessage(4, ((kotlin.reflect.jvm.internal.impl.protobuf.E)this.class__.get(v)));
        }
        r0.writeUntil(200, i0);
        i0.writeRawBytes(this.unknownFields);
    }
}

