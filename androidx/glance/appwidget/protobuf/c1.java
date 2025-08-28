package androidx.glance.appwidget.protobuf;

import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;

public final class C1 {
    public final B1 a;
    public final Object b;
    public final Object c;

    public C1(WireFormat.FieldType wireFormat$FieldType0, Object object0, WireFormat.FieldType wireFormat$FieldType1, Object object1) {
        super();
        this.a = new B1(wireFormat$FieldType0, object0, wireFormat$FieldType1, object1);
        this.b = object0;
        this.c = object1;
    }

    public static int a(B1 b10, Object object0, Object object1) {
        int v = O0.d(b10.keyType, 1, object0);
        return O0.d(b10.valueType, 2, object1) + v;
    }

    public static Object b(A a0, A0 a00, WireFormat.FieldType wireFormat$FieldType0, Object object0) {
        switch(A1.a[wireFormat$FieldType0.ordinal()]) {
            case 1: {
                I1 i10 = ((J1)object0).toBuilder();
                a0.readMessage(i10, a00);
                return ((S0)i10).buildPartial();
            }
            case 2: {
                return a0.readEnum();
            }
            case 3: {
                throw new RuntimeException("Groups are not allowed in maps.");
            }
            default: {
                return O0.readPrimitiveField(a0, wireFormat$FieldType0, true);
            }
        }
    }

    public static void c(J j0, B1 b10, Object object0, Object object1) {
        O0.l(j0, b10.keyType, 1, object0);
        O0.l(j0, b10.valueType, 2, object1);
    }

    public int computeMessageSize(int v, Object object0, Object object1) {
        int v1 = C1.a(this.a, object0, object1);
        return J.computeUInt32SizeNoTag(v1) + v1 + J.computeTagSize(v);
    }

    public Object getKey() {
        return this.b;
    }

    public Object getValue() {
        return this.c;
    }

    public static C1 newDefaultInstance(WireFormat.FieldType wireFormat$FieldType0, Object object0, WireFormat.FieldType wireFormat$FieldType1, Object object1) {
        return new C1(wireFormat$FieldType0, object0, wireFormat$FieldType1, object1);
    }

    public Map.Entry parseEntry(ByteString byteString0, A0 a00) {
        A a0 = byteString0.newCodedInput();
        B1 b10 = this.a;
        Object object0 = b10.defaultKey;
        Object object1 = b10.defaultValue;
        int v;
        while((v = a0.readTag()) != 0) {
            if(v == (b10.keyType.getWireType() | 8)) {
                object0 = C1.b(a0, a00, b10.keyType, object0);
            }
            else if(v == (b10.valueType.getWireType() | 16)) {
                object1 = C1.b(a0, a00, b10.valueType, object1);
            }
            else if(!a0.skipField(v)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(object0, object1);
    }

    public void parseInto(MapFieldLite mapFieldLite0, A a0, A0 a00) {
        int v = a0.pushLimit(a0.readRawVarint32());
        B1 b10 = this.a;
        Object object0 = b10.defaultKey;
        Object object1 = b10.defaultValue;
        int v1;
        while((v1 = a0.readTag()) != 0) {
            if(v1 == (b10.keyType.getWireType() | 8)) {
                object0 = C1.b(a0, a00, b10.keyType, object0);
            }
            else if(v1 == (b10.valueType.getWireType() | 16)) {
                object1 = C1.b(a0, a00, b10.valueType, object1);
            }
            else if(!a0.skipField(v1)) {
                break;
            }
        }
        a0.checkLastTagWas(0);
        a0.popLimit(v);
        mapFieldLite0.put(object0, object1);
    }

    public void serializeTo(J j0, int v, Object object0, Object object1) {
        j0.writeTag(v, 2);
        j0.writeUInt32NoTag(C1.a(this.a, object0, object1));
        C1.c(j0, this.a, object0, object1);
    }
}

