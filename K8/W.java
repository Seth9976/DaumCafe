package k8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.b;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import kotlin.reflect.jvm.internal.impl.protobuf.q;

public final class w extends q implements x {
    public int e;
    public int f;
    public int g;
    public int h;
    public ProtoBuf.Type i;
    public int j;
    public List k;
    public ProtoBuf.Type l;
    public int m;
    public List n;
    public List o;
    public List p;
    public ProtoBuf.TypeTable q;
    public List r;
    public ProtoBuf.Contract s;

    public w() {
        super();
        this.f = 6;
        this.g = 6;
        this.i = ProtoBuf.Type.getDefaultInstance();
        this.k = Collections.emptyList();
        this.l = ProtoBuf.Type.getDefaultInstance();
        this.n = Collections.emptyList();
        this.o = Collections.emptyList();
        this.p = Collections.emptyList();
        this.q = ProtoBuf.TypeTable.getDefaultInstance();
        this.r = Collections.emptyList();
        this.s = ProtoBuf.Contract.getDefaultInstance();
    }

    public ProtoBuf.Function build() {
        ProtoBuf.Function protoBuf$Function0 = this.buildPartial();
        if(!protoBuf$Function0.isInitialized()) {
            throw new UninitializedMessageException(protoBuf$Function0);
        }
        return protoBuf$Function0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public E build() {
        return this.build();
    }

    public ProtoBuf.Function buildPartial() {
        ProtoBuf.Function protoBuf$Function0 = new ProtoBuf.Function(this, null);
        int v = this.e;
        int v1 = (v & 1) == 1 ? 1 : 0;
        ProtoBuf.Function.access$14302(protoBuf$Function0, this.f);
        if((v & 2) == 2) {
            v1 |= 2;
        }
        ProtoBuf.Function.access$14402(protoBuf$Function0, this.g);
        if((v & 4) == 4) {
            v1 |= 4;
        }
        ProtoBuf.Function.access$14502(protoBuf$Function0, this.h);
        if((v & 8) == 8) {
            v1 |= 8;
        }
        ProtoBuf.Function.access$14602(protoBuf$Function0, this.i);
        if((v & 16) == 16) {
            v1 |= 16;
        }
        ProtoBuf.Function.access$14702(protoBuf$Function0, this.j);
        if((this.e & 0x20) == 0x20) {
            this.k = Collections.unmodifiableList(this.k);
            this.e &= -33;
        }
        ProtoBuf.Function.access$14802(protoBuf$Function0, this.k);
        if((v & 0x40) == 0x40) {
            v1 |= 0x20;
        }
        ProtoBuf.Function.access$14902(protoBuf$Function0, this.l);
        if((v & 0x80) == 0x80) {
            v1 |= 0x40;
        }
        ProtoBuf.Function.access$15002(protoBuf$Function0, this.m);
        if((this.e & 0x100) == 0x100) {
            this.n = Collections.unmodifiableList(this.n);
            this.e &= 0xFFFFFEFF;
        }
        ProtoBuf.Function.access$15102(protoBuf$Function0, this.n);
        if((this.e & 0x200) == 0x200) {
            this.o = Collections.unmodifiableList(this.o);
            this.e &= 0xFFFFFDFF;
        }
        ProtoBuf.Function.access$15202(protoBuf$Function0, this.o);
        if((this.e & 0x400) == 0x400) {
            this.p = Collections.unmodifiableList(this.p);
            this.e &= 0xFFFFFBFF;
        }
        ProtoBuf.Function.access$15302(protoBuf$Function0, this.p);
        if((v & 0x800) == 0x800) {
            v1 |= 0x80;
        }
        ProtoBuf.Function.access$15402(protoBuf$Function0, this.q);
        if((this.e & 0x1000) == 0x1000) {
            this.r = Collections.unmodifiableList(this.r);
            this.e &= 0xFFFFEFFF;
        }
        ProtoBuf.Function.access$15502(protoBuf$Function0, this.r);
        if((v & 0x2000) == 0x2000) {
            v1 |= 0x100;
        }
        ProtoBuf.Function.access$15602(protoBuf$Function0, this.s);
        ProtoBuf.Function.access$15702(protoBuf$Function0, v1);
        return protoBuf$Function0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q
    public Object clone() {
        return this.clone();
    }

    public w clone() {
        return new w().mergeFrom(this.buildPartial());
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

    public ProtoBuf.Type getContextReceiverType(int v) {
        return (ProtoBuf.Type)this.n.get(v);
    }

    public int getContextReceiverTypeCount() {
        return this.n.size();
    }

    public ProtoBuf.Contract getContract() {
        return this.s;
    }

    public ProtoBuf.Function getDefaultInstanceForType() {
        return ProtoBuf.Function.getDefaultInstance();
    }

    @Override  // k8.x, kotlin.reflect.jvm.internal.impl.protobuf.p, kotlin.reflect.jvm.internal.impl.protobuf.s
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public GeneratedMessageLite getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public ProtoBuf.Type getReceiverType() {
        return this.l;
    }

    public ProtoBuf.Type getReturnType() {
        return this.i;
    }

    public ProtoBuf.TypeParameter getTypeParameter(int v) {
        return (ProtoBuf.TypeParameter)this.k.get(v);
    }

    public int getTypeParameterCount() {
        return this.k.size();
    }

    public ProtoBuf.TypeTable getTypeTable() {
        return this.q;
    }

    public ProtoBuf.ValueParameter getValueParameter(int v) {
        return (ProtoBuf.ValueParameter)this.p.get(v);
    }

    public int getValueParameterCount() {
        return this.p.size();
    }

    public boolean hasContract() {
        return (this.e & 0x2000) == 0x2000;
    }

    public boolean hasName() {
        return (this.e & 4) == 4;
    }

    public boolean hasReceiverType() {
        return (this.e & 0x40) == 0x40;
    }

    public boolean hasReturnType() {
        return (this.e & 8) == 8;
    }

    public boolean hasTypeTable() {
        return (this.e & 0x800) == 0x800;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.q, k8.x
    public final boolean isInitialized() {
        if(!this.hasName()) {
            return false;
        }
        if(this.hasReturnType() && !this.getReturnType().isInitialized()) {
            return false;
        }
        for(int v = 0; v < this.getTypeParameterCount(); ++v) {
            if(!this.getTypeParameter(v).isInitialized()) {
                return false;
            }
        }
        if(this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
            return false;
        }
        for(int v1 = 0; v1 < this.getContextReceiverTypeCount(); ++v1) {
            if(!this.getContextReceiverType(v1).isInitialized()) {
                return false;
            }
        }
        for(int v2 = 0; v2 < this.getValueParameterCount(); ++v2) {
            if(!this.getValueParameter(v2).isInitialized()) {
                return false;
            }
        }
        if(this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
            return false;
        }
        return !this.hasContract() || this.getContract().isInitialized() ? this.c.isInitialized() : false;
    }

    public w mergeContract(ProtoBuf.Contract protoBuf$Contract0) {
        this.s = (this.e & 0x2000) != 0x2000 || this.s == ProtoBuf.Contract.getDefaultInstance() ? protoBuf$Contract0 : ProtoBuf.Contract.newBuilder(this.s).mergeFrom(protoBuf$Contract0).buildPartial();
        this.e |= 0x2000;
        return this;
    }

    public w mergeFrom(ProtoBuf.Function protoBuf$Function0) {
        if(protoBuf$Function0 == ProtoBuf.Function.getDefaultInstance()) {
            return this;
        }
        if(protoBuf$Function0.hasFlags()) {
            this.setFlags(protoBuf$Function0.getFlags());
        }
        if(protoBuf$Function0.hasOldFlags()) {
            this.setOldFlags(protoBuf$Function0.getOldFlags());
        }
        if(protoBuf$Function0.hasName()) {
            this.setName(protoBuf$Function0.getName());
        }
        if(protoBuf$Function0.hasReturnType()) {
            this.mergeReturnType(protoBuf$Function0.getReturnType());
        }
        if(protoBuf$Function0.hasReturnTypeId()) {
            this.setReturnTypeId(protoBuf$Function0.getReturnTypeId());
        }
        if(!ProtoBuf.Function.access$14800(protoBuf$Function0).isEmpty()) {
            if(this.k.isEmpty()) {
                this.k = ProtoBuf.Function.access$14800(protoBuf$Function0);
                this.e &= -33;
            }
            else {
                if((this.e & 0x20) != 0x20) {
                    this.k = new ArrayList(this.k);
                    this.e |= 0x20;
                }
                this.k.addAll(ProtoBuf.Function.access$14800(protoBuf$Function0));
            }
        }
        if(protoBuf$Function0.hasReceiverType()) {
            this.mergeReceiverType(protoBuf$Function0.getReceiverType());
        }
        if(protoBuf$Function0.hasReceiverTypeId()) {
            this.setReceiverTypeId(protoBuf$Function0.getReceiverTypeId());
        }
        if(!ProtoBuf.Function.access$15100(protoBuf$Function0).isEmpty()) {
            if(this.n.isEmpty()) {
                this.n = ProtoBuf.Function.access$15100(protoBuf$Function0);
                this.e &= 0xFFFFFEFF;
            }
            else {
                if((this.e & 0x100) != 0x100) {
                    this.n = new ArrayList(this.n);
                    this.e |= 0x100;
                }
                this.n.addAll(ProtoBuf.Function.access$15100(protoBuf$Function0));
            }
        }
        if(!ProtoBuf.Function.access$15200(protoBuf$Function0).isEmpty()) {
            if(this.o.isEmpty()) {
                this.o = ProtoBuf.Function.access$15200(protoBuf$Function0);
                this.e &= 0xFFFFFDFF;
            }
            else {
                if((this.e & 0x200) != 0x200) {
                    this.o = new ArrayList(this.o);
                    this.e |= 0x200;
                }
                this.o.addAll(ProtoBuf.Function.access$15200(protoBuf$Function0));
            }
        }
        if(!ProtoBuf.Function.access$15300(protoBuf$Function0).isEmpty()) {
            if(this.p.isEmpty()) {
                this.p = ProtoBuf.Function.access$15300(protoBuf$Function0);
                this.e &= 0xFFFFFBFF;
            }
            else {
                if((this.e & 0x400) != 0x400) {
                    this.p = new ArrayList(this.p);
                    this.e |= 0x400;
                }
                this.p.addAll(ProtoBuf.Function.access$15300(protoBuf$Function0));
            }
        }
        if(protoBuf$Function0.hasTypeTable()) {
            this.mergeTypeTable(protoBuf$Function0.getTypeTable());
        }
        if(!ProtoBuf.Function.access$15500(protoBuf$Function0).isEmpty()) {
            if(this.r.isEmpty()) {
                this.r = ProtoBuf.Function.access$15500(protoBuf$Function0);
                this.e &= 0xFFFFEFFF;
            }
            else {
                if((this.e & 0x1000) != 0x1000) {
                    this.r = new ArrayList(this.r);
                    this.e |= 0x1000;
                }
                this.r.addAll(ProtoBuf.Function.access$15500(protoBuf$Function0));
            }
        }
        if(protoBuf$Function0.hasContract()) {
            this.mergeContract(protoBuf$Function0.getContract());
        }
        this.a(protoBuf$Function0);
        this.setUnknownFields(this.getUnknownFields().concat(ProtoBuf.Function.access$15800(protoBuf$Function0)));
        return this;
    }

    public w mergeFrom(h h0, k k0) {
        ProtoBuf.Function protoBuf$Function1;
        ProtoBuf.Function protoBuf$Function0;
        try {
            try {
                protoBuf$Function0 = null;
                protoBuf$Function1 = (ProtoBuf.Function)ProtoBuf.Function.PARSER.parsePartialFrom(h0, k0);
                goto label_13;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                ProtoBuf.Function protoBuf$Function2 = (ProtoBuf.Function)invalidProtocolBufferException0.getUnfinishedMessage();
                try {
                    throw invalidProtocolBufferException0;
                }
                catch(Throwable throwable0) {
                    protoBuf$Function0 = protoBuf$Function2;
                }
            }
        }
        catch(Throwable throwable0) {
        }
        if(protoBuf$Function0 != null) {
            this.mergeFrom(protoBuf$Function0);
        }
        throw throwable0;
    label_13:
        if(protoBuf$Function1 != null) {
            this.mergeFrom(protoBuf$Function1);
        }
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public D mergeFrom(h h0, k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.b
    public b mergeFrom(h h0, k k0) {
        return this.mergeFrom(h0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.p
    public p mergeFrom(GeneratedMessageLite generatedMessageLite0) {
        return this.mergeFrom(((ProtoBuf.Function)generatedMessageLite0));
    }

    public w mergeReceiverType(ProtoBuf.Type protoBuf$Type0) {
        this.l = (this.e & 0x40) != 0x40 || this.l == ProtoBuf.Type.getDefaultInstance() ? protoBuf$Type0 : ProtoBuf.Type.newBuilder(this.l).mergeFrom(protoBuf$Type0).buildPartial();
        this.e |= 0x40;
        return this;
    }

    public w mergeReturnType(ProtoBuf.Type protoBuf$Type0) {
        this.i = (this.e & 8) != 8 || this.i == ProtoBuf.Type.getDefaultInstance() ? protoBuf$Type0 : ProtoBuf.Type.newBuilder(this.i).mergeFrom(protoBuf$Type0).buildPartial();
        this.e |= 8;
        return this;
    }

    public w mergeTypeTable(ProtoBuf.TypeTable protoBuf$TypeTable0) {
        this.q = (this.e & 0x800) != 0x800 || this.q == ProtoBuf.TypeTable.getDefaultInstance() ? protoBuf$TypeTable0 : ProtoBuf.TypeTable.newBuilder(this.q).mergeFrom(protoBuf$TypeTable0).buildPartial();
        this.e |= 0x800;
        return this;
    }

    public w setFlags(int v) {
        this.e |= 1;
        this.f = v;
        return this;
    }

    public w setName(int v) {
        this.e |= 4;
        this.h = v;
        return this;
    }

    public w setOldFlags(int v) {
        this.e |= 2;
        this.g = v;
        return this;
    }

    public w setReceiverTypeId(int v) {
        this.e |= 0x80;
        this.m = v;
        return this;
    }

    public w setReturnTypeId(int v) {
        this.e |= 16;
        this.j = v;
        return this;
    }
}

