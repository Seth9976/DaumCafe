package androidx.work;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;

public final class l {
    public final HashMap a;

    public l() {
        super();
        this.a = new HashMap();
    }

    public m build() {
        m m0 = new m(this.a);
        m.toByteArrayInternal(m0);
        return m0;
    }

    public l put(String s, Object object0) {
        HashMap hashMap0 = this.a;
        if(object0 == null) {
            hashMap0.put(s, null);
            return this;
        }
        Class class0 = object0.getClass();
        if(class0 != Boolean.class && class0 != Byte.class && class0 != Integer.class && class0 != Long.class && class0 != Float.class && class0 != Double.class && class0 != String.class && class0 != Boolean[].class && class0 != Byte[].class && class0 != Integer[].class && class0 != Long[].class && class0 != Float[].class && class0 != Double[].class && class0 != String[].class) {
            if(class0 == boolean[].class) {
                hashMap0.put(s, m.convertPrimitiveBooleanArray(((boolean[])object0)));
                return this;
            }
            if(class0 == byte[].class) {
                hashMap0.put(s, m.convertPrimitiveByteArray(((byte[])object0)));
                return this;
            }
            if(class0 == int[].class) {
                hashMap0.put(s, m.convertPrimitiveIntArray(((int[])object0)));
                return this;
            }
            if(class0 == long[].class) {
                hashMap0.put(s, m.convertPrimitiveLongArray(((long[])object0)));
                return this;
            }
            if(class0 == float[].class) {
                hashMap0.put(s, m.convertPrimitiveFloatArray(((float[])object0)));
                return this;
            }
            if(class0 != double[].class) {
                throw new IllegalArgumentException("Key " + s + " has invalid type " + class0);
            }
            hashMap0.put(s, m.convertPrimitiveDoubleArray(((double[])object0)));
            return this;
        }
        hashMap0.put(s, object0);
        return this;
    }

    public l putAll(m m0) {
        this.putAll(m0.a);
        return this;
    }

    public l putAll(Map map0) {
        for(Object object0: map0.entrySet()) {
            this.put(((String)((Map.Entry)object0).getKey()), ((Map.Entry)object0).getValue());
        }
        return this;
    }

    public l putBoolean(String s, boolean z) {
        this.a.put(s, Boolean.valueOf(z));
        return this;
    }

    public l putBooleanArray(String s, boolean[] arr_z) {
        Boolean[] arr_boolean = m.convertPrimitiveBooleanArray(arr_z);
        this.a.put(s, arr_boolean);
        return this;
    }

    public l putByte(String s, byte b) {
        this.a.put(s, b);
        return this;
    }

    public l putByteArray(String s, byte[] arr_b) {
        Byte[] arr_byte = m.convertPrimitiveByteArray(arr_b);
        this.a.put(s, arr_byte);
        return this;
    }

    public l putDouble(String s, double f) {
        this.a.put(s, f);
        return this;
    }

    public l putDoubleArray(String s, double[] arr_f) {
        Double[] arr_double = m.convertPrimitiveDoubleArray(arr_f);
        this.a.put(s, arr_double);
        return this;
    }

    public l putFloat(String s, float f) {
        this.a.put(s, f);
        return this;
    }

    public l putFloatArray(String s, float[] arr_f) {
        Float[] arr_float = m.convertPrimitiveFloatArray(arr_f);
        this.a.put(s, arr_float);
        return this;
    }

    public l putInt(String s, int v) {
        this.a.put(s, v);
        return this;
    }

    public l putIntArray(String s, int[] arr_v) {
        Integer[] arr_integer = m.convertPrimitiveIntArray(arr_v);
        this.a.put(s, arr_integer);
        return this;
    }

    public l putLong(String s, long v) {
        this.a.put(s, v);
        return this;
    }

    public l putLongArray(String s, long[] arr_v) {
        Long[] arr_long = m.convertPrimitiveLongArray(arr_v);
        this.a.put(s, arr_long);
        return this;
    }

    public l putString(String s, String s1) {
        this.a.put(s, s1);
        return this;
    }

    public l putStringArray(String s, String[] arr_s) {
        this.a.put(s, arr_s);
        return this;
    }
}

