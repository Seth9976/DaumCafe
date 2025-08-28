package com.google.common.hash;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Random;
import sun.misc.Unsafe;

abstract class Striped64 extends Number {
    static final int NCPU;
    private static final Unsafe UNSAFE;
    volatile transient long base;
    private static final long baseOffset;
    volatile transient int busy;
    private static final long busyOffset;
    volatile transient X[] cells;
    static final Random rng;
    static final ThreadLocal threadHashCode;

    static {
        Striped64.threadHashCode = new ThreadLocal();
        Striped64.rng = new Random();
        Striped64.NCPU = Runtime.getRuntime().availableProcessors();
        try {
            Unsafe unsafe0 = Striped64.getUnsafe();
            Striped64.UNSAFE = unsafe0;
            Striped64.baseOffset = unsafe0.objectFieldOffset(Striped64.class.getDeclaredField("base"));
            Striped64.busyOffset = unsafe0.objectFieldOffset(Striped64.class.getDeclaredField("busy"));
        }
        catch(Exception exception0) {
            throw new Error(exception0);
        }
    }

    public Striped64() {
        super();
    }

    public final boolean casBase(long v, long v1) {
        return Striped64.UNSAFE.compareAndSwapLong(this, Striped64.baseOffset, v, v1);
    }

    public final boolean casBusy() {
        return Striped64.UNSAFE.compareAndSwapInt(this, Striped64.busyOffset, 0, 1);
    }

    public abstract long fn(long arg1, long arg2);

    private static Unsafe getUnsafe() {
        try {
            return Unsafe.getUnsafe();
        }
        catch(SecurityException unused_ex) {
            try {
                return (Unsafe)AccessController.doPrivileged(new W());
            }
            catch(PrivilegedActionException privilegedActionException0) {
                throw new RuntimeException("Could not initialize intrinsics", privilegedActionException0.getCause());
            }
        }
    }

    public final void internalReset(long v) {
        X[] arr_x = this.cells;
        this.base = v;
        if(arr_x != null) {
            for(int v1 = 0; v1 < arr_x.length; ++v1) {
                X x0 = arr_x[v1];
                if(x0 != null) {
                    x0.a = v;
                }
            }
        }
    }

    public final void retryUpdate(long v, int[] arr_v, boolean z) {
        boolean z4;
        boolean z3;
        int v3;
        X[] arr_x;
        int v1;
        int[] arr_v1;
        if(arr_v == null) {
            arr_v1 = new int[1];
            Striped64.threadHashCode.set(arr_v1);
            v1 = Striped64.rng.nextInt();
            if(v1 == 0) {
                v1 = 1;
            }
            arr_v1[0] = v1;
        }
        else {
            v1 = arr_v[0];
            arr_v1 = arr_v;
        }
        boolean z1 = false;
        int v2 = v1;
        boolean z2 = z;
    alab1:
        while(true) {
            while(true) {
                do {
                label_13:
                    arr_x = this.cells;
                    if(arr_x == null) {
                        goto label_68;
                    }
                    v3 = arr_x.length;
                    if(v3 <= 0) {
                        goto label_68;
                    }
                    X x0 = arr_x[v3 - 1 & v2];
                    if(x0 != null) {
                        goto label_39;
                    }
                    if(this.busy != 0) {
                        z1 = false;
                        goto label_63;
                    }
                    X x1 = new X(v);
                    if(this.busy != 0 || !this.casBusy()) {
                        z1 = false;
                        goto label_63;
                    }
                    try {
                        X[] arr_x1 = this.cells;
                        if(arr_x1 != null && arr_x1.length > 0) {
                            int v4 = arr_x1.length - 1 & v2;
                            if(arr_x1[v4] == null) {
                                arr_x1[v4] = x1;
                                z3 = true;
                                goto label_34;
                            }
                        }
                        z3 = false;
                    }
                    catch(Throwable throwable0) {
                        this.busy = 0;
                        throw throwable0;
                    }
                label_34:
                    this.busy = 0;
                }
                while(!z3);
                return;
            label_39:
                if(z2) {
                    if(x0.a(x0.a, this.fn(x0.a, v))) {
                        break alab1;
                    }
                    if(v3 >= Striped64.NCPU || this.cells != arr_x) {
                        z1 = false;
                    }
                    else if(!z1) {
                        z1 = true;
                    }
                    else if(this.busy == 0 && this.casBusy()) {
                        try {
                            if(this.cells == arr_x) {
                                X[] arr_x2 = new X[v3 << 1];
                                for(int v5 = 0; v5 < v3; ++v5) {
                                    arr_x2[v5] = arr_x[v5];
                                }
                                this.cells = arr_x2;
                            }
                            this.busy = 0;
                            z1 = false;
                            goto label_13;
                        }
                        catch(Throwable throwable1) {
                        }
                        this.busy = 0;
                        throw throwable1;
                    }
                }
                else {
                    z2 = true;
                }
            label_63:
                int v6 = v2 ^ v2 << 13;
                int v7 = v6 ^ v6 >>> 17;
                v2 = v7 ^ v7 << 5;
                arr_v1[0] = v2;
                goto label_13;
            label_68:
                if(this.busy == 0 && this.cells == arr_x && this.casBusy()) {
                    try {
                        if(this.cells == arr_x) {
                            X[] arr_x3 = new X[2];
                            arr_x3[v2 & 1] = new X(v);
                            this.cells = arr_x3;
                            z4 = true;
                        }
                        else {
                            z4 = false;
                        }
                    }
                    catch(Throwable throwable2) {
                        this.busy = 0;
                        throw throwable2;
                    }
                    this.busy = 0;
                    if(!z4) {
                        goto label_13;
                    }
                    break;
                }
                goto label_83;
            }
            return;
        label_83:
            if(!this.casBase(this.base, this.fn(this.base, v))) {
                goto label_13;
            }
            break;
        }
    }
}

