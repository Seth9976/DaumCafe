package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import sun.misc.Unsafe;

public abstract class i5 {
    public static final Unsafe a;
    public static final Class b;
    public static final h5 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    static {
        Field field2;
        Field field1;
        f5 f50;
        Unsafe unsafe0 = i5.j();
        i5.a = unsafe0;
        i5.b = h3.a;
        boolean z = i5.q(Long.TYPE);
        boolean z1 = i5.q(Integer.TYPE);
        Field field0 = null;
        if(unsafe0 == null) {
            f50 = null;
        }
        else if(z) {
            f50 = new f5(unsafe0);
        }
        else if(z1) {
            f50 = new g5(unsafe0);
        }
        else {
            f50 = null;
        }
        i5.c = f50;
        boolean z2 = false;
        i5.d = f50 == null ? false : f50.zzb();
        i5.e = f50 == null ? false : f50.zza();
        i5.f = (long)i5.i(byte[].class);
        i5.i(boolean[].class);
        i5.l(boolean[].class);
        i5.i(int[].class);
        i5.l(int[].class);
        i5.i(long[].class);
        i5.l(long[].class);
        i5.i(float[].class);
        i5.l(float[].class);
        i5.i(double[].class);
        i5.l(double[].class);
        i5.i(Object[].class);
        i5.l(Object[].class);
        Class class0 = Buffer.class;
        try {
            field1 = null;
            field1 = class0.getDeclaredField("effectiveDirectAddress");
        }
        catch(Throwable unused_ex) {
        }
        if(field1 == null) {
            try {
                field2 = null;
                field2 = class0.getDeclaredField("address");
            }
            catch(Throwable unused_ex) {
            }
            if(field2 != null && field2.getType() == Long.TYPE) {
                field0 = field2;
            }
        }
        else {
            field0 = field1;
        }
        if(field0 != null && f50 != null) {
            f50.a.objectFieldOffset(field0);
        }
        if(ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
            z2 = true;
        }
        i5.g = z2;
    }

    public static double a(Object object0, long v) {
        return i5.c.zza(object0, v);
    }

    public static Object b(Class class0) {
        try {
            return i5.a.allocateInstance(class0);
        }
        catch(InstantiationException instantiationException0) {
            throw new IllegalStateException(instantiationException0);
        }
    }

    public static void c(long v, Object object0, Object object1) {
        i5.c.a.putObject(object0, v, object1);
    }

    public static void d(Object object0, long v, double f) {
        i5.c.zza(object0, v, f);
    }

    public static void e(Object object0, long v, float f) {
        i5.c.zza(object0, v, f);
    }

    public static void f(Object object0, long v, int v1) {
        i5.c.zza(object0, v, v1);
    }

    public static void g(Object object0, long v, long v1) {
        i5.c.zza(object0, v, v1);
    }

    public static float h(Object object0, long v) {
        return i5.c.zzb(object0, v);
    }

    // 去混淆评级： 低(20)
    public static int i(Class class0) {
        return i5.e ? i5.c.a.arrayBaseOffset(class0) : -1;
    }

    public static Unsafe j() {
        try {
            return (Unsafe)AccessController.doPrivileged(new e5());
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    public static int k(Object object0, long v) {
        return i5.c.zzd(object0, v);
    }

    public static void l(Class class0) {
        if(i5.e) {
            i5.c.a.arrayIndexScale(class0);
        }
    }

    public static void m(Object object0, long v, byte b) {
        int v1 = (~((int)v) & 3) << 3;
        i5.f(object0, -4L & v, (0xFF & b) << v1 | i5.c.zzd(object0, -4L & v) & ~(0xFF << v1));
    }

    public static void n(Object object0, long v, boolean z) {
        i5.c.zza(object0, v, z);
    }

    public static long o(Object object0, long v) {
        return i5.c.zze(object0, v);
    }

    public static void p(Object object0, long v, byte b) {
        int v1 = (((int)v) & 3) << 3;
        i5.f(object0, -4L & v, (0xFF & b) << v1 | i5.c.zzd(object0, -4L & v) & ~(0xFF << v1));
    }

    public static boolean q(Class class0) {
        try {
            Class class1 = Boolean.TYPE;
            i5.b.getMethod("peekLong", class0, class1);
            i5.b.getMethod("pokeLong", class0, Long.TYPE, class1);
            Class class2 = Integer.TYPE;
            i5.b.getMethod("pokeInt", class0, class2, class1);
            i5.b.getMethod("peekInt", class0, class1);
            i5.b.getMethod("pokeByte", class0, Byte.TYPE);
            i5.b.getMethod("peekByte", class0);
            i5.b.getMethod("pokeByteArray", class0, byte[].class, class2, class2);
            i5.b.getMethod("peekByteArray", class0, byte[].class, class2, class2);
            return true;
        }
        catch(Throwable unused_ex) {
            return false;
        }
    }

    public static Object r(Object object0, long v) {
        return i5.c.a.getObject(object0, v);
    }

    public static boolean s(Object object0, long v) {
        return i5.c.zzc(object0, v);
    }
}

