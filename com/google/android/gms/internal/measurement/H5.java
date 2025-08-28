package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

public abstract class h5 {
    public final Unsafe a;

    public h5(Unsafe unsafe0) {
        super();
        this.a = unsafe0;
    }

    public abstract double zza(Object arg1, long arg2);

    public abstract void zza(Object arg1, long arg2, byte arg3);

    public abstract void zza(Object arg1, long arg2, double arg3);

    public abstract void zza(Object arg1, long arg2, float arg3);

    public final void zza(Object object0, long v, int v1) {
        this.a.putInt(object0, v, v1);
    }

    public final void zza(Object object0, long v, long v1) {
        this.a.putLong(object0, v, v1);
    }

    public abstract void zza(Object arg1, long arg2, boolean arg3);

    public final boolean zza() {
        Class class0 = Class.class;
        Class class1 = Object.class;
        Unsafe unsafe0 = this.a;
        if(unsafe0 == null) {
            return false;
        }
        try {
            Class class2 = unsafe0.getClass();
            class2.getMethod("objectFieldOffset", Field.class);
            class2.getMethod("arrayBaseOffset", class0);
            class2.getMethod("arrayIndexScale", class0);
            Class class3 = Long.TYPE;
            class2.getMethod("getInt", class1, class3);
            class2.getMethod("putInt", class1, class3, Integer.TYPE);
            class2.getMethod("getLong", class1, class3);
            class2.getMethod("putLong", class1, class3, class3);
            class2.getMethod("getObject", class1, class3);
            class2.getMethod("putObject", class1, class3, class1);
            return true;
        }
        catch(Throwable throwable0) {
            Logger.getLogger(i5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: " + throwable0);
            return false;
        }
    }

    public abstract float zzb(Object arg1, long arg2);

    public final boolean zzb() {
        Field field1;
        Field field0;
        Unsafe unsafe0 = this.a;
        if(unsafe0 == null) {
            return false;
        }
        try {
            Class class0 = unsafe0.getClass();
            class0.getMethod("objectFieldOffset", Field.class);
            class0.getMethod("getLong", Object.class, Long.TYPE);
            Class class1 = Buffer.class;
            try {
                field0 = null;
                field0 = class1.getDeclaredField("effectiveDirectAddress");
            }
            catch(Throwable unused_ex) {
            }
            if(field0 != null) {
                return field0 != null;
            }
            try {
                field1 = null;
                field1 = class1.getDeclaredField("address");
            }
            catch(Throwable unused_ex) {
            }
            if(field1 != null && field1.getType() == Long.TYPE) {
                return field1 != null;
            }
        }
        catch(Throwable throwable0) {
            Logger.getLogger(i5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: " + throwable0);
        }
        return false;
    }

    public abstract boolean zzc(Object arg1, long arg2);

    public final int zzd(Object object0, long v) {
        return this.a.getInt(object0, v);
    }

    public final long zze(Object object0, long v) {
        return this.a.getLong(object0, v);
    }
}

