package k8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import kotlin.reflect.jvm.internal.impl.protobuf.q;

public final class g extends q implements h {
    public ProtoBuf.TypeTable A;
    public List B;
    public ProtoBuf.VersionRequirementTable C;
    public int e;
    public int f;
    public int g;
    public int h;
    public List i;
    public List j;
    public List k;
    public List l;
    public List m;
    public List n;
    public List o;
    public List p;
    public List q;
    public List r;
    public List s;
    public List t;
    public int u;
    public ProtoBuf.Type v;
    public int w;
    public List x;
    public List y;
    public List z;

    public g() {
        super();
        this.f = 6;
        this.i = Collections.emptyList();
        this.j = Collections.emptyList();
        this.k = Collections.emptyList();
        this.l = Collections.emptyList();
        this.m = Collections.emptyList();
        this.n = Collections.emptyList();
        this.o = Collections.emptyList();
        this.p = Collections.emptyList();
        this.q = Collections.emptyList();
        this.r = Collections.emptyList();
        this.s = Collections.emptyList();
        this.t = Collections.emptyList();
        this.v = ProtoBuf.Type.getDefaultInstance();
        this.x = Collections.emptyList();
        this.y = Collections.emptyList();
        this.z = Collections.emptyList();
        this.A = ProtoBuf.TypeTable.getDefaultInstance();
        this.B = Collections.emptyList();
        this.C = ProtoBuf.VersionRequirementTable.getDefaultInstance();
    }

    public ProtoBuf.Class build() {
        ProtoBuf.Class protoBuf$Class0 = this.buildPartial();
        if(!protoBuf$Class0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Class0);
        }
        return protoBuf$Class0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public E build() {
        return this.build();
    }

    public ProtoBuf.Class buildPartial() {
        ProtoBuf.Class protoBuf$Class0 = new ProtoBuf.Class(this, null);
        int v = this.e;
        int v1 = (v & 1) == 1 ? 1 : 0;
        ProtoBuf.Class.access$8902(protoBuf$Class0, this.f);
        if((v & 2) == 2) {
            v1 |= 2;
        }
        ProtoBuf.Class.access$9002(protoBuf$Class0, this.g);
        if((v & 4) == 4) {
            v1 |= 4;
        }
        ProtoBuf.Class.access$9102(protoBuf$Class0, this.h);
        if((this.e & 8) == 8) {
            this.i = Collections.unmodifiableList(this.i);
            this.e &= -9;
        }
        ProtoBuf.Class.access$9202(protoBuf$Class0, this.i);
        if((this.e & 16) == 16) {
            this.j = Collections.unmodifiableList(this.j);
            this.e &= -17;
        }
        ProtoBuf.Class.access$9302(protoBuf$Class0, this.j);
        if((this.e & 0x20) == 0x20) {
            this.k = Collections.unmodifiableList(this.k);
            this.e &= -33;
        }
        ProtoBuf.Class.access$9402(protoBuf$Class0, this.k);
        if((this.e & 0x40) == 0x40) {
            this.l = Collections.unmodifiableList(this.l);
            this.e &= -65;
        }
        ProtoBuf.Class.access$9502(protoBuf$Class0, this.l);
        if((this.e & 0x80) == 0x80) {
            this.m = Collections.unmodifiableList(this.m);
            this.e &= 0xFFFFFF7F;
        }
        ProtoBuf.Class.access$9602(protoBuf$Class0, this.m);
        if((this.e & 0x100) == 0x100) {
            this.n = Collections.unmodifiableList(this.n);
            this.e &= 0xFFFFFEFF;
        }
        ProtoBuf.Class.access$9702(protoBuf$Class0, this.n);
        if((this.e & 0x200) == 0x200) {
            this.o = Collections.unmodifiableList(this.o);
            this.e &= 0xFFFFFDFF;
        }
        ProtoBuf.Class.access$9802(protoBuf$Class0, this.o);
        if((this.e & 0x400) == 0x400) {
            this.p = Collections.unmodifiableList(this.p);
            this.e &= 0xFFFFFBFF;
        }
        ProtoBuf.Class.access$9902(protoBuf$Class0, this.p);
        if((this.e & 0x800) == 0x800) {
            this.q = Collections.unmodifiableList(this.q);
            this.e &= 0xFFFFF7FF;
        }
        ProtoBuf.Class.access$10002(protoBuf$Class0, this.q);
        if((this.e & 0x1000) == 0x1000) {
            this.r = Collections.unmodifiableList(this.r);
            this.e &= 0xFFFFEFFF;
        }
        ProtoBuf.Class.access$10102(protoBuf$Class0, this.r);
        if((this.e & 0x2000) == 0x2000) {
            this.s = Collections.unmodifiableList(this.s);
            this.e &= 0xFFFFDFFF;
        }
        ProtoBuf.Class.access$10202(protoBuf$Class0, this.s);
        if((this.e & 0x4000) == 0x4000) {
            this.t = Collections.unmodifiableList(this.t);
            this.e &= 0xFFFFBFFF;
        }
        ProtoBuf.Class.access$10302(protoBuf$Class0, this.t);
        if((v & 0x8000) == 0x8000) {
            v1 |= 8;
        }
        ProtoBuf.Class.access$10402(protoBuf$Class0, this.u);
        if((v & 0x10000) == 0x10000) {
            v1 |= 16;
        }
        ProtoBuf.Class.access$10502(protoBuf$Class0, this.v);
        if((v & 0x20000) == 0x20000) {
            v1 |= 0x20;
        }
        ProtoBuf.Class.access$10602(protoBuf$Class0, this.w);
        if((this.e & 0x40000) == 0x40000) {
            this.x = Collections.unmodifiableList(this.x);
            this.e &= 0xFFFBFFFF;
        }
        ProtoBuf.Class.access$10702(protoBuf$Class0, this.x);
        if((this.e & 0x80000) == 0x80000) {
            this.y = Collections.unmodifiableList(this.y);
            this.e &= 0xFFF7FFFF;
        }
        ProtoBuf.Class.access$10802(protoBuf$Class0, this.y);
        if((this.e & 0x100000) == 0x100000) {
            this.z = Collections.unmodifiableList(this.z);
            this.e &= 0xFFEFFFFF;
        }
        ProtoBuf.Class.access$10902(protoBuf$Class0, this.z);
        if((v & 0x200000) == 0x200000) {
            v1 |= 0x40;
        }
        ProtoBuf.Class.access$11002(protoBuf$Class0, this.A);
        if((this.e & 0x400000) == 0x400000) {
            this.B = Collections.unmodifiableList(this.B);
            this.e &= 0xFFBFFFFF;
        }
        ProtoBuf.Class.access$11102(protoBuf$Class0, this.B);
        if((v & 0x800000) == 0x800000) {
            v1 |= 0x80;
        }
        ProtoBuf.Class.access$11202(protoBuf$Class0, this.C);
        ProtoBuf.Class.access$11302(protoBuf$Class0, v1);
        return protoBuf$Class0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public Object clone() {
        return this.clone();
    }

    public g clone() {
        return new g().mergeFrom(this.buildPartial());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public b clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public p clone() {
        return this.clone();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public q clone() {
        return this.clone();
    }

    public ProtoBuf.Constructor getConstructor(int v) {
        return (ProtoBuf.Constructor)this.o.get(v);
    }

    public int getConstructorCount() {
        return this.o.size();
    }

    public ProtoBuf.Type getContextReceiverType(int v) {
        return (ProtoBuf.Type)this.m.get(v);
    }

    public int getContextReceiverTypeCount() {
        return this.m.size();
    }

    public ProtoBuf.Class getDefaultInstanceForType() {
        return ProtoBuf.Class.getDefaultInstance();
    }

    @Override  // k8.h, kotlin.reflect.jvm.internal.impl.protobuf.p, kotlin.reflect.jvm.internal.impl.protobuf.s
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.EnumEntry getEnumEntry(int v) {
        return (ProtoBuf.EnumEntry)this.s.get(v);
    }

    public int getEnumEntryCount() {
        return this.s.size();
    }

    public ProtoBuf.Function getFunction(int v) {
        return (ProtoBuf.Function)this.p.get(v);
    }

    public int getFunctionCount() {
        return this.p.size();
    }

    public ProtoBuf.Type getInlineClassUnderlyingType() {
        return this.v;
    }

    public ProtoBuf.Type getMultiFieldValueClassUnderlyingType(int v) {
        return (ProtoBuf.Type)this.y.get(v);
    }

    public int getMultiFieldValueClassUnderlyingTypeCount() {
        return this.y.size();
    }

    public ProtoBuf.Property getProperty(int v) {
        return (ProtoBuf.Property)this.q.get(v);
    }

    public int getPropertyCount() {
        return this.q.size();
    }

    public ProtoBuf.Type getSupertype(int v) {
        return (ProtoBuf.Type)this.j.get(v);
    }

    public int getSupertypeCount() {
        return this.j.size();
    }

    public ProtoBuf.TypeAlias getTypeAlias(int v) {
        return (ProtoBuf.TypeAlias)this.r.get(v);
    }

    public int getTypeAliasCount() {
        return this.r.size();
    }

    public ProtoBuf.TypeParameter getTypeParameter(int v) {
        return (ProtoBuf.TypeParameter)this.i.get(v);
    }

    public int getTypeParameterCount() {
        return this.i.size();
    }

    public ProtoBuf.TypeTable getTypeTable() {
        return this.A;
    }

    public boolean hasFqName() {
        return (this.e & 2) == 2;
    }

    public boolean hasInlineClassUnderlyingType() {
        return (this.e & 0x10000) == 0x10000;
    }

    public boolean hasTypeTable() {
        return (this.e & 0x200000) == 0x200000;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q, k8.h
    public final boolean isInitialized() {
        if(!this.hasFqName()) {
            return false;
        }
        for(int v = 0; v < this.getTypeParameterCount(); ++v) {
            if(!this.getTypeParameter(v).isInitialized()) {
                return false;
            }
        }
        for(int v1 = 0; v1 < this.getSupertypeCount(); ++v1) {
            if(!this.getSupertype(v1).isInitialized()) {
                return false;
            }
        }
        for(int v2 = 0; v2 < this.getContextReceiverTypeCount(); ++v2) {
            if(!this.getContextReceiverType(v2).isInitialized()) {
                return false;
            }
        }
        for(int v3 = 0; v3 < this.getConstructorCount(); ++v3) {
            if(!this.getConstructor(v3).isInitialized()) {
                return false;
            }
        }
        for(int v4 = 0; v4 < this.getFunctionCount(); ++v4) {
            if(!this.getFunction(v4).isInitialized()) {
                return false;
            }
        }
        for(int v5 = 0; v5 < this.getPropertyCount(); ++v5) {
            if(!this.getProperty(v5).isInitialized()) {
                return false;
            }
        }
        for(int v6 = 0; v6 < this.getTypeAliasCount(); ++v6) {
            if(!this.getTypeAlias(v6).isInitialized()) {
                return false;
            }
        }
        for(int v7 = 0; v7 < this.getEnumEntryCount(); ++v7) {
            if(!this.getEnumEntry(v7).isInitialized()) {
                return false;
            }
        }
        if(this.hasInlineClassUnderlyingType() && !this.getInlineClassUnderlyingType().isInitialized()) {
            return false;
        }
        for(int v8 = 0; v8 < this.getMultiFieldValueClassUnderlyingTypeCount(); ++v8) {
            if(!this.getMultiFieldValueClassUnderlyingType(v8).isInitialized()) {
                return false;
            }
        }
        return !this.hasTypeTable() || this.getTypeTable().isInitialized() ? this.c.isInitialized() : false;
    }

    public g mergeFrom(ProtoBuf.Class protoBuf$Class0) {
        if(protoBuf$Class0 == ProtoBuf.Class.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$Class0.hasFlags()) {
            this.setFlags(protoBuf$Class0.getFlags());
        }
        if(protoBuf$Class0.hasFqName()) {
            this.setFqName(protoBuf$Class0.getFqName());
        }
        if(protoBuf$Class0.hasCompanionObjectName()) {
            this.setCompanionObjectName(protoBuf$Class0.getCompanionObjectName());
        }
        if(!ProtoBuf.Class.access$9200(protoBuf$Class0).isEmpty()) {
            if(this.i.isEmpty()) {
                this.i = ProtoBuf.Class.access$9200(protoBuf$Class0);
                this.e &= -9;
            }
            else {
                if((this.e & 8) != 8) {
                    this.i = new ArrayList(this.i);
                    this.e |= 8;
                }
                this.i.addAll(ProtoBuf.Class.access$9200(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$9300(protoBuf$Class0).isEmpty()) {
            if(this.j.isEmpty()) {
                this.j = ProtoBuf.Class.access$9300(protoBuf$Class0);
                this.e &= -17;
            }
            else {
                if((this.e & 16) != 16) {
                    this.j = new ArrayList(this.j);
                    this.e |= 16;
                }
                this.j.addAll(ProtoBuf.Class.access$9300(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$9400(protoBuf$Class0).isEmpty()) {
            if(this.k.isEmpty()) {
                this.k = ProtoBuf.Class.access$9400(protoBuf$Class0);
                this.e &= -33;
            }
            else {
                if((this.e & 0x20) != 0x20) {
                    this.k = new ArrayList(this.k);
                    this.e |= 0x20;
                }
                this.k.addAll(ProtoBuf.Class.access$9400(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$9500(protoBuf$Class0).isEmpty()) {
            if(this.l.isEmpty()) {
                this.l = ProtoBuf.Class.access$9500(protoBuf$Class0);
                this.e &= -65;
            }
            else {
                if((this.e & 0x40) != 0x40) {
                    this.l = new ArrayList(this.l);
                    this.e |= 0x40;
                }
                this.l.addAll(ProtoBuf.Class.access$9500(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$9600(protoBuf$Class0).isEmpty()) {
            if(this.m.isEmpty()) {
                this.m = ProtoBuf.Class.access$9600(protoBuf$Class0);
                this.e &= 0xFFFFFF7F;
            }
            else {
                if((this.e & 0x80) != 0x80) {
                    this.m = new ArrayList(this.m);
                    this.e |= 0x80;
                }
                this.m.addAll(ProtoBuf.Class.access$9600(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$9700(protoBuf$Class0).isEmpty()) {
            if(this.n.isEmpty()) {
                this.n = ProtoBuf.Class.access$9700(protoBuf$Class0);
                this.e &= 0xFFFFFEFF;
            }
            else {
                if((this.e & 0x100) != 0x100) {
                    this.n = new ArrayList(this.n);
                    this.e |= 0x100;
                }
                this.n.addAll(ProtoBuf.Class.access$9700(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$9800(protoBuf$Class0).isEmpty()) {
            if(this.o.isEmpty()) {
                this.o = ProtoBuf.Class.access$9800(protoBuf$Class0);
                this.e &= 0xFFFFFDFF;
            }
            else {
                if((this.e & 0x200) != 0x200) {
                    this.o = new ArrayList(this.o);
                    this.e |= 0x200;
                }
                this.o.addAll(ProtoBuf.Class.access$9800(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$9900(protoBuf$Class0).isEmpty()) {
            if(this.p.isEmpty()) {
                this.p = ProtoBuf.Class.access$9900(protoBuf$Class0);
                this.e &= 0xFFFFFBFF;
            }
            else {
                if((this.e & 0x400) != 0x400) {
                    this.p = new ArrayList(this.p);
                    this.e |= 0x400;
                }
                this.p.addAll(ProtoBuf.Class.access$9900(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$10000(protoBuf$Class0).isEmpty()) {
            if(this.q.isEmpty()) {
                this.q = ProtoBuf.Class.access$10000(protoBuf$Class0);
                this.e &= 0xFFFFF7FF;
            }
            else {
                if((this.e & 0x800) != 0x800) {
                    this.q = new ArrayList(this.q);
                    this.e |= 0x800;
                }
                this.q.addAll(ProtoBuf.Class.access$10000(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$10100(protoBuf$Class0).isEmpty()) {
            if(this.r.isEmpty()) {
                this.r = ProtoBuf.Class.access$10100(protoBuf$Class0);
                this.e &= 0xFFFFEFFF;
            }
            else {
                if((this.e & 0x1000) != 0x1000) {
                    this.r = new ArrayList(this.r);
                    this.e |= 0x1000;
                }
                this.r.addAll(ProtoBuf.Class.access$10100(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$10200(protoBuf$Class0).isEmpty()) {
            if(this.s.isEmpty()) {
                this.s = ProtoBuf.Class.access$10200(protoBuf$Class0);
                this.e &= 0xFFFFDFFF;
            }
            else {
                if((this.e & 0x2000) != 0x2000) {
                    this.s = new ArrayList(this.s);
                    this.e |= 0x2000;
                }
                this.s.addAll(ProtoBuf.Class.access$10200(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$10300(protoBuf$Class0).isEmpty()) {
            if(this.t.isEmpty()) {
                this.t = ProtoBuf.Class.access$10300(protoBuf$Class0);
                this.e &= 0xFFFFBFFF;
            }
            else {
                if((this.e & 0x4000) != 0x4000) {
                    this.t = new ArrayList(this.t);
                    this.e |= 0x4000;
                }
                this.t.addAll(ProtoBuf.Class.access$10300(protoBuf$Class0));
            }
        }
        if(protoBuf$Class0.hasInlineClassUnderlyingPropertyName()) {
            this.setInlineClassUnderlyingPropertyName(protoBuf$Class0.getInlineClassUnderlyingPropertyName());
        }
        if(protoBuf$Class0.hasInlineClassUnderlyingType()) {
            this.mergeInlineClassUnderlyingType(protoBuf$Class0.getInlineClassUnderlyingType());
        }
        if(protoBuf$Class0.hasInlineClassUnderlyingTypeId()) {
            this.setInlineClassUnderlyingTypeId(protoBuf$Class0.getInlineClassUnderlyingTypeId());
        }
        if(!ProtoBuf.Class.access$10700(protoBuf$Class0).isEmpty()) {
            if(this.x.isEmpty()) {
                this.x = ProtoBuf.Class.access$10700(protoBuf$Class0);
                this.e &= 0xFFFBFFFF;
            }
            else {
                if((this.e & 0x40000) != 0x40000) {
                    this.x = new ArrayList(this.x);
                    this.e |= 0x40000;
                }
                this.x.addAll(ProtoBuf.Class.access$10700(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$10800(protoBuf$Class0).isEmpty()) {
            if(this.y.isEmpty()) {
                this.y = ProtoBuf.Class.access$10800(protoBuf$Class0);
                this.e &= 0xFFF7FFFF;
            }
            else {
                if((this.e & 0x80000) != 0x80000) {
                    this.y = new ArrayList(this.y);
                    this.e |= 0x80000;
                }
                this.y.addAll(ProtoBuf.Class.access$10800(protoBuf$Class0));
            }
        }
        if(!ProtoBuf.Class.access$10900(protoBuf$Class0).isEmpty()) {
            if(this.z.isEmpty()) {
                this.z = ProtoBuf.Class.access$10900(protoBuf$Class0);
                this.e &= 0xFFEFFFFF;
            }
            else {
                if((this.e & 0x100000) != 0x100000) {
                    this.z = new ArrayList(this.z);
                    this.e |= 0x100000;
                }
                this.z.addAll(ProtoBuf.Class.access$10900(protoBuf$Class0));
            }
        }
        if(protoBuf$Class0.hasTypeTable()) {
            this.mergeTypeTable(protoBuf$Class0.getTypeTable());
        }
        if(!ProtoBuf.Class.access$11100(protoBuf$Class0).isEmpty()) {
            if(this.B.isEmpty()) {
                this.B = ProtoBuf.Class.access$11100(protoBuf$Class0);
                this.e &= 0xFFBFFFFF;
            }
            else {
                if((this.e & 0x400000) != 0x400000) {
                    this.B = new ArrayList(this.B);
                    this.e |= 0x400000;
                }
                this.B.addAll(ProtoBuf.Class.access$11100(protoBuf$Class0));
            }
        }
        if(protoBuf$Class0.hasVersionRequirementTable()) {
            this.mergeVersionRequirementTable(protoBuf$Class0.getVersionRequirementTable());
        }
        this.a(protoBuf$Class0);
        this.setUnknownFields(this.getUnknownFields().concat(ProtoBuf.Class.access$11400(protoBuf$Class0)));
        return this;
    }

    public g mergeFrom(kotlin.reflect.jvm.internal.impl.protobuf.h h0, k k0) {
        ProtoBuf.Class protoBuf$Class1;
        ProtoBuf.Class protoBuf$Class0;
        try {
            try {
                protoBuf$Class0 = null;
                protoBuf$Class1 = (ProtoBuf.Class)ProtoBuf.Class.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.Class protoBuf$Class2 = (ProtoBuf.Class)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Class0 = protoBuf$Class2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Class0 != null) {
            this.mergeFrom(protoBuf$Class0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Class1 != null) {
            this.mergeFrom(protoBuf$Class1);
        }
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public D mergeFrom(kotlin.reflect.jvm.internal.impl.protobuf.h h0, k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public b mergeFrom(kotlin.reflect.jvm.internal.impl.protobuf.h h0, k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p mergeFrom(GeneratedMessageLite generatedMessageLite0) {
        return this.mergeFrom(((ProtoBuf.Class)generatedMessageLite0));
    }

    public g mergeInlineClassUnderlyingType(ProtoBuf.Type protoBuf$Type0) {
        this.v = (this.e & 0x10000) != 0x10000 || this.v == ProtoBuf.Type.getDefaultInstance() ? protoBuf$Type0 : ProtoBuf.Type.newBuilder(this.v).mergeFrom(protoBuf$Type0).buildPartial();
        this.e |= 0x10000;
        return this;
    }

    public g mergeTypeTable(ProtoBuf.TypeTable protoBuf$TypeTable0) {
        this.A = (this.e & 0x200000) != 0x200000 || this.A == ProtoBuf.TypeTable.getDefaultInstance() ? protoBuf$TypeTable0 : ProtoBuf.TypeTable.newBuilder(this.A).mergeFrom(protoBuf$TypeTable0).buildPartial();
        this.e |= 0x200000;
        return this;
    }

    public g mergeVersionRequirementTable(ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0) {
        this.C = (this.e & 0x800000) != 0x800000 || this.C == ProtoBuf.VersionRequirementTable.getDefaultInstance() ? protoBuf$VersionRequirementTable0 : ProtoBuf.VersionRequirementTable.newBuilder(this.C).mergeFrom(protoBuf$VersionRequirementTable0).buildPartial();
        this.e |= 0x800000;
        return this;
    }

    public g setCompanionObjectName(int v) {
        this.e |= 4;
        this.h = v;
        return this;
    }

    public g setFlags(int v) {
        this.e |= 1;
        this.f = v;
        return this;
    }

    public g setFqName(int v) {
        this.e |= 2;
        this.g = v;
        return this;
    }

    public g setInlineClassUnderlyingPropertyName(int v) {
        this.e |= 0x8000;
        this.u = v;
        return this;
    }

    public g setInlineClassUnderlyingTypeId(int v) {
        this.e |= 0x20000;
        this.w = v;
        return this;
    }
}

