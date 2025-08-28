package androidx.work;

import android.annotation.SuppressLint;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public final class m {
    public static final m EMPTY = null;
    @SuppressLint({"MinMaxConstant"})
    public static final int MAX_DATA_BYTES = 0x2800;
    public final HashMap a;
    public static final String b;

    static {
        m.b = z.tagWithPrefix("Data");
        m.EMPTY = new l().build();
    }

    public m(m m0) {
        super();
        this.a = new HashMap(m0.a);
    }

    public m(Map map0) {
        super();
        this.a = new HashMap(map0);
    }

    public static Boolean[] convertPrimitiveBooleanArray(boolean[] arr_z) {
        Boolean[] arr_boolean = new Boolean[arr_z.length];
        for(int v = 0; v < arr_z.length; ++v) {
            arr_boolean[v] = Boolean.valueOf(arr_z[v]);
        }
        return arr_boolean;
    }

    public static Byte[] convertPrimitiveByteArray(byte[] arr_b) {
        Byte[] arr_byte = new Byte[arr_b.length];
        for(int v = 0; v < arr_b.length; ++v) {
            arr_byte[v] = (byte)arr_b[v];
        }
        return arr_byte;
    }

    public static Double[] convertPrimitiveDoubleArray(double[] arr_f) {
        Double[] arr_double = new Double[arr_f.length];
        for(int v = 0; v < arr_f.length; ++v) {
            arr_double[v] = (double)arr_f[v];
        }
        return arr_double;
    }

    public static Float[] convertPrimitiveFloatArray(float[] arr_f) {
        Float[] arr_float = new Float[arr_f.length];
        for(int v = 0; v < arr_f.length; ++v) {
            arr_float[v] = (float)arr_f[v];
        }
        return arr_float;
    }

    public static Integer[] convertPrimitiveIntArray(int[] arr_v) {
        Integer[] arr_integer = new Integer[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_integer[v] = (int)arr_v[v];
        }
        return arr_integer;
    }

    public static Long[] convertPrimitiveLongArray(long[] arr_v) {
        Long[] arr_long = new Long[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_long[v] = (long)arr_v[v];
        }
        return arr_long;
    }

    public static byte[] convertToPrimitiveArray(Byte[] arr_byte) {
        byte[] arr_b = new byte[arr_byte.length];
        for(int v = 0; v < arr_byte.length; ++v) {
            arr_b[v] = (byte)arr_byte[v];
        }
        return arr_b;
    }

    public static double[] convertToPrimitiveArray(Double[] arr_double) {
        double[] arr_f = new double[arr_double.length];
        for(int v = 0; v < arr_double.length; ++v) {
            arr_f[v] = (double)arr_double[v];
        }
        return arr_f;
    }

    public static float[] convertToPrimitiveArray(Float[] arr_float) {
        float[] arr_f = new float[arr_float.length];
        for(int v = 0; v < arr_float.length; ++v) {
            arr_f[v] = (float)arr_float[v];
        }
        return arr_f;
    }

    public static int[] convertToPrimitiveArray(Integer[] arr_integer) {
        int[] arr_v = new int[arr_integer.length];
        for(int v = 0; v < arr_integer.length; ++v) {
            arr_v[v] = (int)arr_integer[v];
        }
        return arr_v;
    }

    public static long[] convertToPrimitiveArray(Long[] arr_long) {
        long[] arr_v = new long[arr_long.length];
        for(int v = 0; v < arr_long.length; ++v) {
            arr_v[v] = (long)arr_long[v];
        }
        return arr_v;
    }

    public static boolean[] convertToPrimitiveArray(Boolean[] arr_boolean) {
        boolean[] arr_z = new boolean[arr_boolean.length];
        for(int v = 0; v < arr_boolean.length; ++v) {
            arr_z[v] = arr_boolean[v].booleanValue();
        }
        return arr_z;
    }

    @Override
    public boolean equals(Object object0) {
        boolean z;
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(m.class == class0) {
                HashMap hashMap0 = this.a;
                Set set0 = hashMap0.keySet();
                HashMap hashMap1 = ((m)object0).a;
                if(!set0.equals(hashMap1.keySet())) {
                    return false;
                }
                for(Object object1: set0) {
                    Object object2 = hashMap0.get(((String)object1));
                    Object object3 = hashMap1.get(((String)object1));
                    if(object2 == null || object3 == null) {
                        z = object2 == object3;
                    }
                    else if(!(object2 instanceof Object[]) || !(object3 instanceof Object[])) {
                        z = object2.equals(object3);
                    }
                    else {
                        z = Arrays.deepEquals(((Object[])object2), ((Object[])object3));
                    }
                    if(!z) {
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static m fromByteArray(byte[] arr_b) {
        Throwable throwable1;
        IOException iOException1;
        ObjectInputStream objectInputStream0;
        String s = m.b;
        if(arr_b.length <= 0x2800) {
            HashMap hashMap0 = new HashMap();
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
            try {
                objectInputStream0 = null;
                objectInputStream0 = new ObjectInputStream(byteArrayInputStream0);
            }
            catch(IOException | ClassNotFoundException iOException0) {
                iOException1 = iOException0;
                goto label_19;
            }
            catch(Throwable throwable0) {
                throwable1 = throwable0;
                goto label_28;
            }
            try {
                int v = objectInputStream0.readInt();
                while(true) {
                    if(v <= 0) {
                        goto label_38;
                    }
                    hashMap0.put(objectInputStream0.readUTF(), objectInputStream0.readObject());
                    --v;
                }
            }
            catch(IOException | ClassNotFoundException iOException1) {
                try {
                label_19:
                    Log.e(s, "Error in Data#fromByteArray: ", iOException1);
                    if(objectInputStream0 != null) {
                        goto label_21;
                    }
                    goto label_25;
                }
                catch(Throwable throwable1) {
                    goto label_28;
                }
                try {
                label_21:
                    objectInputStream0.close();
                }
                catch(IOException iOException2) {
                    Log.e(s, "Error in Data#fromByteArray: ", iOException2);
                }
                try {
                label_25:
                    byteArrayInputStream0.close();
                }
                catch(IOException iOException3) {
                    Log.e(s, "Error in Data#fromByteArray: ", iOException3);
                    return new m(hashMap0);
                }
                return new m(hashMap0);
            }
            catch(Throwable throwable1) {
            }
        label_28:
            if(objectInputStream0 != null) {
                try {
                    objectInputStream0.close();
                }
                catch(IOException iOException4) {
                    Log.e(s, "Error in Data#fromByteArray: ", iOException4);
                }
            }
            try {
                byteArrayInputStream0.close();
            }
            catch(IOException iOException5) {
                Log.e(s, "Error in Data#fromByteArray: ", iOException5);
            }
            throw throwable1;
            try {
            label_38:
                objectInputStream0.close();
            }
            catch(IOException iOException6) {
                Log.e(s, "Error in Data#fromByteArray: ", iOException6);
            }
            try {
                byteArrayInputStream0.close();
                return new m(hashMap0);
            }
            catch(IOException iOException3) {
                Log.e(s, "Error in Data#fromByteArray: ", iOException3);
                return new m(hashMap0);
            }
        }
        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
    }

    public boolean getBoolean(String s, boolean z) {
        Object object0 = this.a.get(s);
        return object0 instanceof Boolean ? ((Boolean)object0).booleanValue() : z;
    }

    public boolean[] getBooleanArray(String s) {
        Object object0 = this.a.get(s);
        return object0 instanceof Boolean[] ? m.convertToPrimitiveArray(((Boolean[])object0)) : null;
    }

    public byte getByte(String s, byte b) {
        Object object0 = this.a.get(s);
        return object0 instanceof Byte ? ((byte)(((Byte)object0))) : b;
    }

    public byte[] getByteArray(String s) {
        Object object0 = this.a.get(s);
        return object0 instanceof Byte[] ? m.convertToPrimitiveArray(((Byte[])object0)) : null;
    }

    public double getDouble(String s, double f) {
        Object object0 = this.a.get(s);
        return object0 instanceof Double ? ((double)(((Double)object0))) : f;
    }

    public double[] getDoubleArray(String s) {
        Object object0 = this.a.get(s);
        return object0 instanceof Double[] ? m.convertToPrimitiveArray(((Double[])object0)) : null;
    }

    public float getFloat(String s, float f) {
        Object object0 = this.a.get(s);
        return object0 instanceof Float ? ((float)(((Float)object0))) : f;
    }

    public float[] getFloatArray(String s) {
        Object object0 = this.a.get(s);
        return object0 instanceof Float[] ? m.convertToPrimitiveArray(((Float[])object0)) : null;
    }

    public int getInt(String s, int v) {
        Object object0 = this.a.get(s);
        return object0 instanceof Integer ? ((int)(((Integer)object0))) : v;
    }

    public int[] getIntArray(String s) {
        Object object0 = this.a.get(s);
        return object0 instanceof Integer[] ? m.convertToPrimitiveArray(((Integer[])object0)) : null;
    }

    public Map getKeyValueMap() {
        return Collections.unmodifiableMap(this.a);
    }

    public long getLong(String s, long v) {
        Object object0 = this.a.get(s);
        return object0 instanceof Long ? ((long)(((Long)object0))) : v;
    }

    public long[] getLongArray(String s) {
        Object object0 = this.a.get(s);
        return object0 instanceof Long[] ? m.convertToPrimitiveArray(((Long[])object0)) : null;
    }

    public String getString(String s) {
        Object object0 = this.a.get(s);
        return object0 instanceof String ? ((String)object0) : null;
    }

    public String[] getStringArray(String s) {
        Object object0 = this.a.get(s);
        return object0 instanceof String[] ? ((String[])object0) : null;
    }

    public boolean hasKeyWithValueOfType(String s, Class class0) {
        Object object0 = this.a.get(s);
        return object0 != null && class0.isAssignableFrom(object0.getClass());
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() * 0x1F;
    }

    public int size() {
        return this.a.size();
    }

    public byte[] toByteArray() {
        return m.toByteArrayInternal(this);
    }

    public static byte[] toByteArrayInternal(m m0) {
        byte[] arr_b;
        String s = m.b;
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream0 = null;
        try {
            try {
                objectOutputStream0 = new ObjectOutputStream(byteArrayOutputStream0);
                objectOutputStream0.writeInt(m0.size());
                Iterator iterator0 = m0.a.entrySet().iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_35;
                    }
                    Object object0 = iterator0.next();
                    objectOutputStream0.writeUTF(((String)((Map.Entry)object0).getKey()));
                    objectOutputStream0.writeObject(((Map.Entry)object0).getValue());
                }
            }
            catch(IOException iOException0) {
            }
            Log.e(s, "Error in Data#toByteArray: ", iOException0);
            arr_b = byteArrayOutputStream0.toByteArray();
            if(objectOutputStream0 != null) {
                goto label_15;
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
            goto label_25;
        }
        try {
        label_15:
            objectOutputStream0.close();
        }
        catch(IOException iOException1) {
            Log.e(s, "Error in Data#toByteArray: ", iOException1);
        }
        try {
        label_19:
            byteArrayOutputStream0.close();
        }
        catch(IOException iOException2) {
            Log.e(s, "Error in Data#toByteArray: ", iOException2);
        }
        return arr_b;
    label_25:
        if(objectOutputStream0 != null) {
            try {
                objectOutputStream0.close();
            }
            catch(IOException iOException3) {
                Log.e(s, "Error in Data#toByteArray: ", iOException3);
            }
        }
        try {
            byteArrayOutputStream0.close();
        }
        catch(IOException iOException4) {
            Log.e(s, "Error in Data#toByteArray: ", iOException4);
        }
        throw throwable0;
        try {
        label_35:
            objectOutputStream0.close();
        }
        catch(IOException iOException5) {
            Log.e(s, "Error in Data#toByteArray: ", iOException5);
        }
        try {
            byteArrayOutputStream0.close();
        }
        catch(IOException iOException6) {
            Log.e(s, "Error in Data#toByteArray: ", iOException6);
        }
        if(byteArrayOutputStream0.size() > 0x2800) {
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }
        return byteArrayOutputStream0.toByteArray();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Data {");
        HashMap hashMap0 = this.a;
        if(!hashMap0.isEmpty()) {
            for(Object object0: hashMap0.keySet()) {
                stringBuilder0.append(((String)object0));
                stringBuilder0.append(" : ");
                Object object1 = hashMap0.get(((String)object0));
                if(object1 instanceof Object[]) {
                    stringBuilder0.append(Arrays.toString(((Object[])object1)));
                }
                else {
                    stringBuilder0.append(object1);
                }
                stringBuilder0.append(", ");
            }
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }
}

