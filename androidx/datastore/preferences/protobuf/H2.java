package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

public abstract class h2 {
    public static final Class a;
    public static final v2 b;
    public static final x2 c;

    static {
        Class class1;
        Class class0;
        v2 v20 = null;
        try {
            class0 = null;
            class0 = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        }
        catch(Throwable unused_ex) {
        }
        try {
            h2.a = class0;
            class1 = null;
            class1 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        }
        catch(Throwable unused_ex) {
        }
        if(class1 != null) {
            try {
                v20 = (v2)class1.getConstructor(null).newInstance(null);
            }
            catch(Throwable unused_ex) {
            }
        }
        h2.b = v20;
        h2.c = new x2();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static Object A(Object object0, int v, List list0, e1 e10, Object object1, v2 v20) {
        if(e10 == null) {
            return object1;
        }
        if(list0 instanceof RandomAccess) {
            int v1 = list0.size();
            int v3 = 0;
            for(int v2 = 0; v2 < v1; ++v2) {
                Integer integer0 = (Integer)list0.get(v2);
                int v4 = (int)integer0;
                if(e10.isInRange(v4)) {
                    if(v2 != v3) {
                        list0.set(v3, integer0);
                    }
                    ++v3;
                }
                else {
                    object1 = h2.D(object0, v, v4, object1, v20);
                }
            }
            if(v3 != v1) {
                list0.subList(v3, v1).clear();
                return object1;
            }
        }
        else {
            Iterator iterator0 = list0.iterator();
            while(iterator0.hasNext()) {
                Object object2 = iterator0.next();
                int v5 = (int)(((Integer)object2));
                if(!e10.isInRange(v5)) {
                    object1 = h2.D(object0, v, v5, object1, v20);
                    iterator0.remove();
                }
            }
        }
        return object1;
    }

    public static void B(v2 v20, Object object0, Object object1) {
        ((x2)v20).getClass();
        w2 w20 = ((Y0)object0).unknownFields;
        w2 w21 = ((Y0)object1).unknownFields;
        if(!w2.getDefaultInstance().equals(w21)) {
            if(w2.getDefaultInstance().equals(w20)) {
                int v = w20.a + w21.a;
                int[] arr_v = Arrays.copyOf(w20.b, v);
                System.arraycopy(w21.b, 0, arr_v, w20.a, w21.a);
                Object[] arr_object = Arrays.copyOf(w20.c, v);
                System.arraycopy(w21.c, 0, arr_object, w20.a, w21.a);
                w20 = new w2(v, arr_v, arr_object, true);
            }
            else {
                w20.getClass();
                if(!w21.equals(w2.getDefaultInstance())) {
                    if(!w20.e) {
                        throw new UnsupportedOperationException();
                    }
                    int v1 = w20.a + w21.a;
                    w20.a(v1);
                    System.arraycopy(w21.b, 0, w20.b, w20.a, w21.a);
                    System.arraycopy(w21.c, 0, w20.c, w20.a, w21.a);
                    w20.a = v1;
                }
            }
        }
        ((Y0)object0).unknownFields = w20;
    }

    // 去混淆评级： 低(20)
    public static boolean C(Object object0, Object object1) {
        return object0 == object1 || object0 != null && object0.equals(object1);
    }

    public static Object D(Object object0, int v, int v1, Object object1, v2 v20) {
        if(object1 == null) {
            object1 = v20.a(object0);
        }
        ((x2)v20).getClass();
        ((w2)object1).c(v << 3, ((long)v1));
        return object1;
    }

    public static int a(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : J.computeBoolSize(v, true) * v1;
    }

    public static int b(List list0) {
        return list0.size();
    }

    public static int c(int v, List list0) {
        int v1 = list0.size();
        if(v1 == 0) {
            return 0;
        }
        int v3 = J.computeTagSize(v) * v1;
        for(int v2 = 0; v2 < list0.size(); ++v2) {
            v3 += J.computeBytesSizeNoTag(((ByteString)list0.get(v2)));
        }
        return v3;
    }

    public static int d(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : J.computeTagSize(v) * v1 + h2.e(list0);
    }

    public static int e(List list0) {
        int v2;
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof Z0) {
            v2 = 0;
            while(v1 < v) {
                v2 += J.computeEnumSizeNoTag(((Z0)list0).getInt(v1));
                ++v1;
            }
            return v2;
        }
        v2 = 0;
        while(v1 < v) {
            v2 += J.computeEnumSizeNoTag(((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
        return v2;
    }

    public static int f(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : J.computeFixed32Size(v, 0) * v1;
    }

    public static int g(List list0) {
        return list0.size() * 4;
    }

    public static int h(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : J.computeFixed64Size(v, 0L) * v1;
    }

    public static int i(List list0) {
        return list0.size() * 8;
    }

    public static int j(int v, List list0, f2 f20) {
        int v1 = list0.size();
        if(v1 == 0) {
            return 0;
        }
        int v3 = 0;
        for(int v2 = 0; v2 < v1; ++v2) {
            v3 += J.a(v, ((J1)list0.get(v2)), f20);
        }
        return v3;
    }

    public static int k(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : J.computeTagSize(v) * v1 + h2.l(list0);
    }

    public static int l(List list0) {
        int v2;
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof Z0) {
            v2 = 0;
            while(v1 < v) {
                v2 += J.computeInt32SizeNoTag(((Z0)list0).getInt(v1));
                ++v1;
            }
            return v2;
        }
        v2 = 0;
        while(v1 < v) {
            v2 += J.computeInt32SizeNoTag(((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
        return v2;
    }

    public static int m(int v, List list0) {
        return list0.size() == 0 ? 0 : J.computeTagSize(v) * list0.size() + h2.n(list0);
    }

    public static int n(List list0) {
        int v2;
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof v1) {
            v2 = 0;
            while(v1 < v) {
                v2 += J.computeInt64SizeNoTag(((v1)list0).getLong(v1));
                ++v1;
            }
            return v2;
        }
        v2 = 0;
        while(v1 < v) {
            v2 += J.computeInt64SizeNoTag(((long)(((Long)list0.get(v1)))));
            ++v1;
        }
        return v2;
    }

    public static int o(int v, Object object0, f2 f20) {
        if(object0 instanceof q1) {
            return J.computeLazyFieldSize(v, ((q1)object0));
        }
        int v1 = ((c)(((J1)object0))).b(f20);
        return J.computeUInt32SizeNoTag(v1) + v1 + J.computeTagSize(v);
    }

    public static int p(int v, List list0, f2 f20) {
        int v1 = list0.size();
        if(v1 == 0) {
            return 0;
        }
        int v3 = J.computeTagSize(v) * v1;
        for(int v2 = 0; v2 < v1; ++v2) {
            Object object0 = list0.get(v2);
            if(object0 instanceof q1) {
                v3 = J.computeLazyFieldSizeNoTag(((q1)object0)) + v3;
            }
            else {
                int v4 = ((c)(((J1)object0))).b(f20);
                v3 = J.computeUInt32SizeNoTag(v4) + v4 + v3;
            }
        }
        return v3;
    }

    public static int q(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : J.computeTagSize(v) * v1 + h2.r(list0);
    }

    public static int r(List list0) {
        int v2;
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof Z0) {
            v2 = 0;
            while(v1 < v) {
                v2 += J.computeSInt32SizeNoTag(((Z0)list0).getInt(v1));
                ++v1;
            }
            return v2;
        }
        v2 = 0;
        while(v1 < v) {
            v2 += J.computeSInt32SizeNoTag(((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
        return v2;
    }

    public static void requireGeneratedMessage(Class class0) {
        if(!Y0.class.isAssignableFrom(class0) && (h2.a != null && !h2.a.isAssignableFrom(class0))) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static int s(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : J.computeTagSize(v) * v1 + h2.t(list0);
    }

    public static boolean shouldUseTableSwitch(int v, int v1, int v2) {
        return v1 >= 40 ? ((long)v1) - ((long)v) + 10L <= (((long)v2) + 3L) * 3L + (2L * ((long)v2) + 3L) : true;
    }

    public static boolean shouldUseTableSwitch(K0[] arr_k0) {
        return arr_k0.length == 0 ? false : h2.shouldUseTableSwitch(arr_k0[0].getFieldNumber(), arr_k0[arr_k0.length - 1].getFieldNumber(), arr_k0.length);
    }

    public static int t(List list0) {
        int v2;
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof v1) {
            v2 = 0;
            while(v1 < v) {
                v2 += J.computeSInt64SizeNoTag(((v1)list0).getLong(v1));
                ++v1;
            }
            return v2;
        }
        v2 = 0;
        while(v1 < v) {
            v2 += J.computeSInt64SizeNoTag(((long)(((Long)list0.get(v1)))));
            ++v1;
        }
        return v2;
    }

    public static int u(int v, List list0) {
        int v1 = list0.size();
        int v2 = 0;
        if(v1 == 0) {
            return 0;
        }
        int v3 = J.computeTagSize(v) * v1;
        if(list0 instanceof r1) {
            while(v2 < v1) {
                Object object0 = ((r1)list0).c();
                v3 = (object0 instanceof ByteString ? J.computeBytesSizeNoTag(((ByteString)object0)) : J.computeStringSizeNoTag(((String)object0))) + v3;
                ++v2;
            }
            return v3;
        }
        while(v2 < v1) {
            Object object1 = list0.get(v2);
            v3 = (object1 instanceof ByteString ? J.computeBytesSizeNoTag(((ByteString)object1)) : J.computeStringSizeNoTag(((String)object1))) + v3;
            ++v2;
        }
        return v3;
    }

    public static v2 unknownFieldSetFullSchema() {
        return h2.b;
    }

    public static v2 unknownFieldSetLiteSchema() {
        return h2.c;
    }

    public static int v(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : J.computeTagSize(v) * v1 + h2.w(list0);
    }

    public static int w(List list0) {
        int v2;
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof Z0) {
            v2 = 0;
            while(v1 < v) {
                v2 += J.computeUInt32SizeNoTag(((Z0)list0).getInt(v1));
                ++v1;
            }
            return v2;
        }
        v2 = 0;
        while(v1 < v) {
            v2 += J.computeUInt32SizeNoTag(((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
        return v2;
    }

    public static void writeBool(int v, boolean z, I2 i20) {
        if(z) {
            ((L)i20).writeBool(v, true);
        }
    }

    public static void writeBoolList(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeBoolList(v, list0, z);
        }
    }

    public static void writeBytes(int v, ByteString byteString0, I2 i20) {
        if(byteString0 != null && !byteString0.isEmpty()) {
            ((L)i20).writeBytes(v, byteString0);
        }
    }

    public static void writeBytesList(int v, List list0, I2 i20) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeBytesList(v, list0);
        }
    }

    public static void writeDouble(int v, double f, I2 i20) {
        if(Double.doubleToRawLongBits(f) != 0L) {
            ((L)i20).writeDouble(v, f);
        }
    }

    public static void writeDoubleList(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeDoubleList(v, list0, z);
        }
    }

    public static void writeEnum(int v, int v1, I2 i20) {
        if(v1 != 0) {
            ((L)i20).writeEnum(v, v1);
        }
    }

    public static void writeEnumList(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeEnumList(v, list0, z);
        }
    }

    public static void writeFixed32(int v, int v1, I2 i20) {
        if(v1 != 0) {
            ((L)i20).writeFixed32(v, v1);
        }
    }

    public static void writeFixed32List(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeFixed32List(v, list0, z);
        }
    }

    public static void writeFixed64(int v, long v1, I2 i20) {
        if(v1 != 0L) {
            ((L)i20).writeFixed64(v, v1);
        }
    }

    public static void writeFixed64List(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeFixed64List(v, list0, z);
        }
    }

    public static void writeFloat(int v, float f, I2 i20) {
        if(Float.floatToRawIntBits(f) != 0) {
            ((L)i20).writeFloat(v, f);
        }
    }

    public static void writeFloatList(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeFloatList(v, list0, z);
        }
    }

    public static void writeGroupList(int v, List list0, I2 i20) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeGroupList(v, list0);
        }
    }

    public static void writeGroupList(int v, List list0, I2 i20, f2 f20) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeGroupList(v, list0, f20);
        }
    }

    public static void writeInt32(int v, int v1, I2 i20) {
        if(v1 != 0) {
            ((L)i20).writeInt32(v, v1);
        }
    }

    public static void writeInt32List(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeInt32List(v, list0, z);
        }
    }

    public static void writeInt64(int v, long v1, I2 i20) {
        if(v1 != 0L) {
            ((L)i20).writeInt64(v, v1);
        }
    }

    public static void writeInt64List(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeInt64List(v, list0, z);
        }
    }

    public static void writeLazyFieldList(int v, List list0, I2 i20) {
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                q1 q10 = (q1)object0;
                if(q10.d == null) {
                    ByteString byteString0 = q10.a;
                    if(byteString0 != null) {
                        ((L)i20).writeBytes(v, byteString0);
                    }
                    else if(q10.c == null) {
                        ((L)i20).writeBytes(v, ByteString.EMPTY);
                    }
                    else {
                        ((L)i20).writeMessage(v, q10.c);
                    }
                }
                else {
                    ((L)i20).writeBytes(v, q10.d);
                }
            }
        }
    }

    public static void writeMessage(int v, Object object0, I2 i20) {
        if(object0 != null) {
            ((L)i20).writeMessage(v, object0);
        }
    }

    public static void writeMessageList(int v, List list0, I2 i20) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeMessageList(v, list0);
        }
    }

    public static void writeMessageList(int v, List list0, I2 i20, f2 f20) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeMessageList(v, list0, f20);
        }
    }

    public static void writeSFixed32(int v, int v1, I2 i20) {
        if(v1 != 0) {
            ((L)i20).writeSFixed32(v, v1);
        }
    }

    public static void writeSFixed32List(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeSFixed32List(v, list0, z);
        }
    }

    public static void writeSFixed64(int v, long v1, I2 i20) {
        if(v1 != 0L) {
            ((L)i20).writeSFixed64(v, v1);
        }
    }

    public static void writeSFixed64List(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeSFixed64List(v, list0, z);
        }
    }

    public static void writeSInt32(int v, int v1, I2 i20) {
        if(v1 != 0) {
            ((L)i20).writeSInt32(v, v1);
        }
    }

    public static void writeSInt32List(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeSInt32List(v, list0, z);
        }
    }

    public static void writeSInt64(int v, long v1, I2 i20) {
        if(v1 != 0L) {
            ((L)i20).writeSInt64(v, v1);
        }
    }

    public static void writeSInt64List(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeSInt64List(v, list0, z);
        }
    }

    public static void writeString(int v, Object object0, I2 i20) {
        if(!(object0 instanceof String)) {
            h2.writeBytes(v, ((ByteString)object0), i20);
        }
        else if(((String)object0) != null && !((String)object0).isEmpty()) {
            ((L)i20).writeString(v, ((String)object0));
        }
    }

    public static void writeStringList(int v, List list0, I2 i20) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeStringList(v, list0);
        }
    }

    public static void writeUInt32(int v, int v1, I2 i20) {
        if(v1 != 0) {
            ((L)i20).writeUInt32(v, v1);
        }
    }

    public static void writeUInt32List(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeUInt32List(v, list0, z);
        }
    }

    public static void writeUInt64(int v, long v1, I2 i20) {
        if(v1 != 0L) {
            ((L)i20).writeUInt64(v, v1);
        }
    }

    public static void writeUInt64List(int v, List list0, I2 i20, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            ((L)i20).writeUInt64List(v, list0, z);
        }
    }

    public static int x(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : J.computeTagSize(v) * v1 + h2.y(list0);
    }

    public static int y(List list0) {
        int v2;
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof v1) {
            v2 = 0;
            while(v1 < v) {
                v2 += J.computeUInt64SizeNoTag(((v1)list0).getLong(v1));
                ++v1;
            }
            return v2;
        }
        v2 = 0;
        while(v1 < v) {
            v2 += J.computeUInt64SizeNoTag(((long)(((Long)list0.get(v1)))));
            ++v1;
        }
        return v2;
    }

    public static Object z(Object object0, int v, AbstractList abstractList0, d1 d10, Object object1, v2 v20) {
        if(d10 == null) {
            return object1;
        }
        int v1 = abstractList0.size();
        int v3 = 0;
        for(int v2 = 0; v2 < v1; ++v2) {
            Integer integer0 = (Integer)abstractList0.get(v2);
            int v4 = (int)integer0;
            if(d10.findValueByNumber(v4) == null) {
                object1 = h2.D(object0, v, v4, object1, v20);
            }
            else {
                if(v2 != v3) {
                    abstractList0.set(v3, integer0);
                }
                ++v3;
            }
        }
        if(v3 != v1) {
            abstractList0.subList(v3, v1).clear();
        }
        return object1;
    }
}

