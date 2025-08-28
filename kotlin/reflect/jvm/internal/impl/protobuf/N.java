package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

public final class n {
    public final M a;
    public boolean b;
    public static final n c;

    static {
        n.c = new n(0);
    }

    public n() {
        super();
        this.a = new M(16);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/U;-><init>(I)V
    }

    public n(int v) {
        super();
        this.a = new M(0);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/U;-><init>(I)V
        this.makeImmutable();
    }

    public static int a(WireFormat.FieldType wireFormat$FieldType0, Object object0) {
        switch(l.b[wireFormat$FieldType0.ordinal()]) {
            case 1: {
                return i.computeDoubleSizeNoTag(((double)(((Double)object0))));
            }
            case 2: {
                return i.computeFloatSizeNoTag(((float)(((Float)object0))));
            }
            case 3: {
                return i.computeInt64SizeNoTag(((long)(((Long)object0))));
            }
            case 4: {
                return i.computeUInt64SizeNoTag(((long)(((Long)object0))));
            }
            case 5: {
                return i.computeInt32SizeNoTag(((int)(((Integer)object0))));
            }
            case 6: {
                return i.computeFixed64SizeNoTag(((long)(((Long)object0))));
            }
            case 7: {
                return i.computeFixed32SizeNoTag(((int)(((Integer)object0))));
            }
            case 8: {
                return i.computeBoolSizeNoTag(((Boolean)object0).booleanValue());
            }
            case 9: {
                return i.computeStringSizeNoTag(((String)object0));
            }
            case 10: {
                return object0 instanceof g ? i.computeBytesSizeNoTag(((g)object0)) : i.computeByteArraySizeNoTag(((byte[])object0));
            }
            case 11: {
                return i.computeUInt32SizeNoTag(((int)(((Integer)object0))));
            }
            case 12: {
                return i.computeSFixed32SizeNoTag(((int)(((Integer)object0))));
            }
            case 13: {
                return i.computeSFixed64SizeNoTag(((long)(((Long)object0))));
            }
            case 14: {
                return i.computeSInt32SizeNoTag(((int)(((Integer)object0))));
            }
            case 15: {
                return i.computeSInt64SizeNoTag(((long)(((Long)object0))));
            }
            case 16: {
                return i.computeGroupSizeNoTag(((E)object0));
            }
            case 17: {
                return i.computeMessageSizeNoTag(((E)object0));
            }
            case 18: {
                return object0 instanceof v ? i.computeEnumSizeNoTag(((v)object0).getNumber()) : i.computeEnumSizeNoTag(((int)(((Integer)object0))));
            }
            default: {
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
            }
        }
    }

    public void addRepeatedField(m m0, Object object0) {
        List list0;
        if(!((t)m0).isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        n.d(((t)m0).getLiteType(), object0);
        Object object1 = this.getField(((t)m0));
        if(object1 == null) {
            list0 = new ArrayList();
            this.a.put(((t)m0), list0);
        }
        else {
            list0 = (List)object1;
        }
        list0.add(object0);
    }

    public static boolean b(Map.Entry map$Entry0) {
        t t0 = (t)(((m)map$Entry0.getKey()));
        if(t0.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
            if(t0.isRepeated()) {
                Iterator iterator0 = ((List)map$Entry0.getValue()).iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        return true;
                    }
                    Object object0 = iterator0.next();
                    if(((E)object0).isInitialized()) {
                        continue;
                    }
                    return false;
                }
            }
            Object object1 = map$Entry0.getValue();
            if(!(object1 instanceof E)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            return ((E)object1).isInitialized();
        }
        return true;
    }

    public final void c(Map.Entry map$Entry0) {
        m m0 = (m)map$Entry0.getKey();
        Object object0 = map$Entry0.getValue();
        M m1 = this.a;
        if(((t)m0).isRepeated()) {
            Object object1 = this.getField(((t)m0));
            if(object1 == null) {
                object1 = new ArrayList();
            }
            for(Object object2: ((List)object0)) {
                if(object2 instanceof byte[]) {
                    byte[] arr_b = new byte[((byte[])object2).length];
                    System.arraycopy(((byte[])object2), 0, arr_b, 0, ((byte[])object2).length);
                    object2 = arr_b;
                }
                ((List)object1).add(object2);
            }
            m1.put(((t)m0), object1);
            return;
        }
        if(((t)m0).getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
            Object object3 = this.getField(((t)m0));
            if(object3 == null) {
                if(object0 instanceof byte[]) {
                    byte[] arr_b1 = new byte[((byte[])object0).length];
                    System.arraycopy(((byte[])object0), 0, arr_b1, 0, ((byte[])object0).length);
                    object0 = arr_b1;
                }
                m1.put(((t)m0), object0);
                return;
            }
            m1.put(((t)m0), ((t)m0).internalMergeFrom(((E)object3).toBuilder(), ((E)object0)).build());
            return;
        }
        if(object0 instanceof byte[]) {
            byte[] arr_b2 = new byte[((byte[])object0).length];
            System.arraycopy(((byte[])object0), 0, arr_b2, 0, ((byte[])object0).length);
            object0 = arr_b2;
        }
        m1.put(((t)m0), object0);
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    public n clone() {
        n n0 = n.newFieldSet();
        for(int v = 0; true; ++v) {
            M m0 = this.a;
            if(v >= m0.getNumArrayEntries()) {
                break;
            }
            Map.Entry map$Entry0 = m0.getArrayEntryAt(v);
            n0.setField(((m)map$Entry0.getKey()), map$Entry0.getValue());
        }
        for(Object object0: m0.getOverflowEntries()) {
            n0.setField(((m)((Map.Entry)object0).getKey()), ((Map.Entry)object0).getValue());
        }
        n0.getClass();
        return n0;
    }

    public static int computeFieldSize(m m0, Object object0) {
        int v = 0;
        WireFormat.FieldType wireFormat$FieldType0 = ((t)m0).getLiteType();
        int v1 = ((t)m0).getNumber();
        if(((t)m0).isRepeated()) {
            if(((t)m0).isPacked()) {
                for(Object object1: ((List)object0)) {
                    v += n.a(wireFormat$FieldType0, object1);
                }
                return i.computeRawVarint32Size(v) + (i.computeTagSize(v1) + v);
            }
            for(Object object2: ((List)object0)) {
                v += n.a(wireFormat$FieldType0, object2) + (wireFormat$FieldType0 == WireFormat.FieldType.GROUP ? i.computeTagSize(v1) * 2 : i.computeTagSize(v1));
            }
            return v;
        }
        return n.a(wireFormat$FieldType0, object0) + (wireFormat$FieldType0 == WireFormat.FieldType.GROUP ? i.computeTagSize(v1) * 2 : i.computeTagSize(v1));
    }

    public static void d(WireFormat.FieldType wireFormat$FieldType0, Object object0) {
        object0.getClass();
        boolean z = true;
        boolean z1 = false;
        switch(l.a[wireFormat$FieldType0.getJavaType().ordinal()]) {
            case 1: {
                z1 = object0 instanceof Integer;
                break;
            }
            case 2: {
                z1 = object0 instanceof Long;
                break;
            }
            case 3: {
                z1 = object0 instanceof Float;
                break;
            }
            case 4: {
                z1 = object0 instanceof Double;
                break;
            }
            case 5: {
                z1 = object0 instanceof Boolean;
                break;
            }
            case 6: {
                z1 = object0 instanceof String;
                break;
            }
            case 7: {
                if(!(object0 instanceof g) && !(object0 instanceof byte[])) {
                    z = false;
                }
                z1 = z;
                break;
            }
            case 8: {
                if(!(object0 instanceof Integer) && !(object0 instanceof v)) {
                    z = false;
                }
                z1 = z;
                break;
            }
            case 9: {
                z1 = object0 instanceof E;
            }
        }
        if(!z1) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static void e(i i0, WireFormat.FieldType wireFormat$FieldType0, Object object0) {
        switch(l.b[wireFormat$FieldType0.ordinal()]) {
            case 1: {
                i0.writeDoubleNoTag(((double)(((Double)object0))));
                return;
            }
            case 2: {
                i0.writeFloatNoTag(((float)(((Float)object0))));
                return;
            }
            case 3: {
                i0.writeInt64NoTag(((long)(((Long)object0))));
                return;
            }
            case 4: {
                i0.writeUInt64NoTag(((long)(((Long)object0))));
                return;
            }
            case 5: {
                i0.writeInt32NoTag(((int)(((Integer)object0))));
                return;
            }
            case 6: {
                i0.writeFixed64NoTag(((long)(((Long)object0))));
                return;
            }
            case 7: {
                i0.writeFixed32NoTag(((int)(((Integer)object0))));
                return;
            }
            case 8: {
                i0.writeBoolNoTag(((Boolean)object0).booleanValue());
                return;
            }
            case 9: {
                i0.writeStringNoTag(((String)object0));
                return;
            }
            case 10: {
                if(object0 instanceof g) {
                    i0.writeBytesNoTag(((g)object0));
                    return;
                }
                i0.writeByteArrayNoTag(((byte[])object0));
                return;
            }
            case 11: {
                i0.writeUInt32NoTag(((int)(((Integer)object0))));
                return;
            }
            case 12: {
                i0.writeSFixed32NoTag(((int)(((Integer)object0))));
                return;
            }
            case 13: {
                i0.writeSFixed64NoTag(((long)(((Long)object0))));
                return;
            }
            case 14: {
                i0.writeSInt32NoTag(((int)(((Integer)object0))));
                return;
            }
            case 15: {
                i0.writeSInt64NoTag(((long)(((Long)object0))));
                return;
            }
            case 16: {
                i0.writeGroupNoTag(((E)object0));
                return;
            }
            case 17: {
                i0.writeMessageNoTag(((E)object0));
                return;
            }
            case 18: {
                if(object0 instanceof v) {
                    i0.writeEnumNoTag(((v)object0).getNumber());
                    return;
                }
                i0.writeEnumNoTag(((int)(((Integer)object0))));
            }
        }
    }

    public static n emptySet() {
        return n.c;
    }

    public Object getField(m m0) {
        return this.a.get(m0);
    }

    public Object getRepeatedField(m m0, int v) {
        if(!((t)m0).isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object object0 = this.getField(((t)m0));
        if(object0 == null) {
            throw new IndexOutOfBoundsException();
        }
        return ((List)object0).get(v);
    }

    public int getRepeatedFieldCount(m m0) {
        if(!((t)m0).isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object object0 = this.getField(((t)m0));
        return object0 == null ? 0 : ((List)object0).size();
    }

    public int getSerializedSize() {
        int v1 = 0;
        for(int v = 0; true; ++v) {
            M m0 = this.a;
            if(v >= m0.getNumArrayEntries()) {
                break;
            }
            Map.Entry map$Entry0 = m0.getArrayEntryAt(v);
            v1 += n.computeFieldSize(((m)map$Entry0.getKey()), map$Entry0.getValue());
        }
        for(Object object0: m0.getOverflowEntries()) {
            v1 += n.computeFieldSize(((m)((Map.Entry)object0).getKey()), ((Map.Entry)object0).getValue());
        }
        return v1;
    }

    public boolean hasField(m m0) {
        if(((t)m0).isRepeated()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.a.get(((t)m0)) != null;
    }

    public boolean isInitialized() {
        for(int v = 0; true; ++v) {
            M m0 = this.a;
            if(v >= m0.getNumArrayEntries()) {
                break;
            }
            if(!n.b(m0.getArrayEntryAt(v))) {
                return false;
            }
        }
        for(Object object0: m0.getOverflowEntries()) {
            if(!n.b(((Map.Entry)object0))) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public Iterator iterator() {
        return this.a.entrySet().iterator();
    }

    public void makeImmutable() {
        if(this.b) {
            return;
        }
        this.a.makeImmutable();
        this.b = true;
    }

    public void mergeFrom(n n0) {
        for(int v = 0; true; ++v) {
            M m0 = n0.a;
            if(v >= n0.a.getNumArrayEntries()) {
                break;
            }
            this.c(m0.getArrayEntryAt(v));
        }
        for(Object object0: m0.getOverflowEntries()) {
            this.c(((Map.Entry)object0));
        }
    }

    public static n newFieldSet() {
        return new n();
    }

    public static Object readPrimitiveField(h h0, WireFormat.FieldType wireFormat$FieldType0, boolean z) {
        switch(l.b[wireFormat$FieldType0.ordinal()]) {
            case 1: {
                return h0.readDouble();
            }
            case 2: {
                return h0.readFloat();
            }
            case 3: {
                return h0.readInt64();
            }
            case 4: {
                return h0.readUInt64();
            }
            case 5: {
                return h0.readInt32();
            }
            case 6: {
                return h0.readFixed64();
            }
            case 7: {
                return h0.readFixed32();
            }
            case 8: {
                return Boolean.valueOf(h0.readBool());
            }
            case 9: {
                return z ? h0.readStringRequireUtf8() : h0.readString();
            }
            case 10: {
                return h0.readBytes();
            }
            case 11: {
                return h0.readUInt32();
            }
            case 12: {
                return h0.readSFixed32();
            }
            case 13: {
                return h0.readSFixed64();
            }
            case 14: {
                return h0.readSInt32();
            }
            case 15: {
                return h0.readSInt64();
            }
            case 16: {
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            }
            case 17: {
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            }
            case 18: {
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            }
            default: {
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
            }
        }
    }

    public void setField(m m0, Object object0) {
        if(((t)m0).isRepeated()) {
            if(!(object0 instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList0 = new ArrayList();
            arrayList0.addAll(((List)object0));
            for(Object object1: arrayList0) {
                n.d(((t)m0).getLiteType(), object1);
            }
            object0 = arrayList0;
        }
        else {
            n.d(((t)m0).getLiteType(), object0);
        }
        this.a.put(((t)m0), object0);
    }

    public static void writeField(m m0, Object object0, i i0) {
        WireFormat.FieldType wireFormat$FieldType0 = ((t)m0).getLiteType();
        int v = ((t)m0).getNumber();
        if(((t)m0).isRepeated()) {
            if(((t)m0).isPacked()) {
                i0.writeTag(v, 2);
                int v1 = 0;
                for(Object object1: ((List)object0)) {
                    v1 += n.a(wireFormat$FieldType0, object1);
                }
                i0.writeRawVarint32(v1);
                for(Object object2: ((List)object0)) {
                    n.e(i0, wireFormat$FieldType0, object2);
                }
                return;
            }
            for(Object object3: ((List)object0)) {
                if(wireFormat$FieldType0 == WireFormat.FieldType.GROUP) {
                    i0.writeGroup(v, ((E)object3));
                }
                else {
                    i0.writeTag(v, wireFormat$FieldType0.getWireType());
                    n.e(i0, wireFormat$FieldType0, object3);
                }
            }
            return;
        }
        if(wireFormat$FieldType0 == WireFormat.FieldType.GROUP) {
            i0.writeGroup(v, ((E)object0));
            return;
        }
        i0.writeTag(v, wireFormat$FieldType0.getWireType());
        n.e(i0, wireFormat$FieldType0, object0);
    }
}

