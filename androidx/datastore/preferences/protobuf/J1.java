package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;

public abstract class j1 {
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final ByteBuffer EMPTY_BYTE_BUFFER;
    public static final A EMPTY_CODED_INPUT_STREAM;
    public static final Charset a;
    public static final Charset b;

    static {
        Charset.forName("US-ASCII");
        j1.a = Charset.forName("UTF-8");
        j1.b = Charset.forName("ISO-8859-1");
        byte[] arr_b = new byte[0];
        j1.EMPTY_BYTE_ARRAY = arr_b;
        j1.EMPTY_BYTE_BUFFER = ByteBuffer.wrap(arr_b);
        j1.EMPTY_CODED_INPUT_STREAM = A.newInstance(arr_b);
    }

    public static void a(Object object0, String s) {
        if(object0 == null) {
            throw new NullPointerException(s);
        }
    }

    public static int b(int v, int v1, int v2, byte[] arr_b) {
        for(int v3 = v1; v3 < v1 + v2; ++v3) {
            v = v * 0x1F + arr_b[v3];
        }
        return v;
    }

    public static byte[] byteArrayDefaultValue(String s) {
        return s.getBytes(j1.b);
    }

    public static ByteBuffer byteBufferDefaultValue(String s) {
        return ByteBuffer.wrap(j1.byteArrayDefaultValue(s));
    }

    public static ByteString bytesDefaultValue(String s) {
        return ByteString.copyFrom(s.getBytes(j1.b));
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer byteBuffer0) {
        ByteBuffer byteBuffer1 = byteBuffer0.duplicate();
        byteBuffer1.clear();
        ByteBuffer byteBuffer2 = ByteBuffer.allocate(byteBuffer1.capacity());
        byteBuffer2.put(byteBuffer1);
        byteBuffer2.clear();
        return byteBuffer2;
    }

    public static boolean equals(List list0, List list1) {
        if(list0.size() != list1.size()) {
            return false;
        }
        for(int v = 0; v < list0.size(); ++v) {
            if(!Arrays.equals(((byte[])list0.get(v)), ((byte[])list1.get(v)))) {
                return false;
            }
        }
        return true;
    }

    public static boolean equalsByteBuffer(ByteBuffer byteBuffer0, ByteBuffer byteBuffer1) {
        if(byteBuffer0.capacity() != byteBuffer1.capacity()) {
            return false;
        }
        ByteBuffer byteBuffer2 = byteBuffer0.duplicate();
        byteBuffer2.clear();
        ByteBuffer byteBuffer3 = byteBuffer1.duplicate();
        byteBuffer3.clear();
        return byteBuffer2.equals(byteBuffer3);
    }

    public static boolean equalsByteBuffer(List list0, List list1) {
        if(list0.size() != list1.size()) {
            return false;
        }
        for(int v = 0; v < list0.size(); ++v) {
            if(!j1.equalsByteBuffer(((ByteBuffer)list0.get(v)), ((ByteBuffer)list1.get(v)))) {
                return false;
            }
        }
        return true;
    }

    public static J1 getDefaultInstance(Class class0) {
        try {
            Method method0 = class0.getMethod("getDefaultInstance", null);
            return (J1)method0.invoke(method0, null);
        }
        catch(Exception exception0) {
            throw new RuntimeException("Failed to get default instance for " + class0, exception0);
        }
    }

    // 去混淆评级： 低(20)
    public static int hashBoolean(boolean z) {
        return z ? 0x4CF : 0x4D5;
    }

    public static int hashCode(List list0) {
        int v = 1;
        for(Object object0: list0) {
            v = v * 0x1F + j1.hashCode(((byte[])object0));
        }
        return v;
    }

    public static int hashCode(byte[] arr_b) {
        int v = j1.b(arr_b.length, 0, arr_b.length, arr_b);
        return v == 0 ? 1 : v;
    }

    public static int hashCodeByteBuffer(ByteBuffer byteBuffer0) {
        int v = 0x1000;
        if(byteBuffer0.hasArray()) {
            byte[] arr_b = byteBuffer0.array();
            int v1 = j1.b(byteBuffer0.capacity(), byteBuffer0.arrayOffset(), byteBuffer0.capacity(), arr_b);
            return v1 == 0 ? 1 : v1;
        }
        if(byteBuffer0.capacity() <= 0x1000) {
            v = byteBuffer0.capacity();
        }
        byte[] arr_b1 = new byte[v];
        ByteBuffer byteBuffer1 = byteBuffer0.duplicate();
        byteBuffer1.clear();
        int v2;
        for(v2 = byteBuffer0.capacity(); byteBuffer1.remaining() > 0; v2 = j1.b(v2, 0, v3, arr_b1)) {
            int v3 = byteBuffer1.remaining() > v ? v : byteBuffer1.remaining();
            byteBuffer1.get(arr_b1, 0, v3);
        }
        return v2 == 0 ? 1 : v2;
    }

    public static int hashCodeByteBuffer(List list0) {
        int v = 1;
        for(Object object0: list0) {
            v = v * 0x1F + j1.hashCodeByteBuffer(((ByteBuffer)object0));
        }
        return v;
    }

    public static int hashEnum(c1 c10) {
        return c10.getNumber();
    }

    public static int hashEnumList(List list0) {
        int v = 1;
        for(Object object0: list0) {
            v = v * 0x1F + j1.hashEnum(((c1)object0));
        }
        return v;
    }

    public static int hashLong(long v) {
        return (int)(v ^ v >>> 0x20);
    }

    public static boolean isValidUtf8(ByteString byteString0) {
        return byteString0.isValidUtf8();
    }

    public static boolean isValidUtf8(byte[] arr_b) {
        return F2.a.l(0, arr_b, 0, arr_b.length) == 0;
    }

    public static String stringDefaultValue(String s) {
        return new String(s.getBytes(j1.b), j1.a);
    }

    public static byte[] toByteArray(String s) {
        return s.getBytes(j1.a);
    }

    public static String toStringUtf8(byte[] arr_b) {
        return new String(arr_b, j1.a);
    }
}

