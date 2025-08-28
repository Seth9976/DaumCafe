package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;

public final class z2 extends C2 {
    @Override  // androidx.datastore.preferences.protobuf.C2
    public void copyMemory(long v, byte[] arr_b, long v1, long v2) {
        throw new UnsupportedOperationException();
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public void copyMemory(byte[] arr_b, long v, long v1, long v2) {
        throw new UnsupportedOperationException();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.datastore.preferences.protobuf.C2
    public boolean getBoolean(Object object0, long v) {
        return D2.h ? D2.j(object0, v) != 0 : D2.k(object0, v) != 0;
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public byte getByte(long v) {
        throw new UnsupportedOperationException();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.datastore.preferences.protobuf.C2
    public byte getByte(Object object0, long v) {
        return D2.h ? D2.j(object0, v) : D2.k(object0, v);
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public double getDouble(Object object0, long v) {
        return Double.longBitsToDouble(this.getLong(object0, v));
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public float getFloat(Object object0, long v) {
        return Float.intBitsToFloat(this.getInt(object0, v));
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public int getInt(long v) {
        throw new UnsupportedOperationException();
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public long getLong(long v) {
        throw new UnsupportedOperationException();
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public Object getStaticObject(Field field0) {
        try {
            return field0.get(null);
        }
        catch(IllegalAccessException unused_ex) {
            return null;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public void putBoolean(Object object0, long v, boolean z) {
        if(D2.h) {
            D2.p(object0, v, ((byte)z));
            return;
        }
        D2.q(object0, v, ((byte)z));
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public void putByte(long v, byte b) {
        throw new UnsupportedOperationException();
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public void putByte(Object object0, long v, byte b) {
        if(D2.h) {
            D2.p(object0, v, b);
            return;
        }
        D2.q(object0, v, b);
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public void putDouble(Object object0, long v, double f) {
        this.putLong(object0, v, Double.doubleToLongBits(f));
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public void putFloat(Object object0, long v, float f) {
        this.putInt(object0, v, Float.floatToIntBits(f));
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public void putInt(long v, int v1) {
        throw new UnsupportedOperationException();
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public void putLong(long v, long v1) {
        throw new UnsupportedOperationException();
    }

    @Override  // androidx.datastore.preferences.protobuf.C2
    public boolean supportsUnsafeByteBufferOperations() {
        return false;
    }
}

