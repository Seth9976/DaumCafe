package com.google.common.util.concurrent;

import com.bumptech.glide.h;
import com.google.common.base.J0;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

public final class p extends h {
    public static final Unsafe b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;

    static {
        Unsafe unsafe0;
        Class class0;
        try {
            class0 = q.class;
            unsafe0 = Unsafe.getUnsafe();
        }
        catch(SecurityException unused_ex) {
            try {
                unsafe0 = (Unsafe)AccessController.doPrivileged(new o());
            }
            catch(PrivilegedActionException privilegedActionException0) {
                throw new RuntimeException("Could not initialize intrinsics", privilegedActionException0.getCause());
            }
        }
        try {
            p.d = unsafe0.objectFieldOffset(r.class.getDeclaredField("d"));
            p.c = unsafe0.objectFieldOffset(r.class.getDeclaredField("c"));
            p.e = unsafe0.objectFieldOffset(r.class.getDeclaredField("b"));
            p.f = unsafe0.objectFieldOffset(class0.getDeclaredField("a"));
            p.g = unsafe0.objectFieldOffset(class0.getDeclaredField("b"));
            p.b = unsafe0;
        }
        catch(Exception exception0) {
            J0.throwIfUnchecked(exception0);
            throw new RuntimeException(exception0);
        }
    }

    @Override  // com.bumptech.glide.h
    public final void W(q q0, q q1) {
        p.b.putObject(q0, p.g, q1);
    }

    @Override  // com.bumptech.glide.h
    public final void Y(q q0, Thread thread0) {
        p.b.putObject(q0, p.f, thread0);
    }

    @Override  // com.bumptech.glide.h
    public final boolean h(r r0, f f0, f f1) {
        return m.a(p.b, r0, p.c, f0, f1);
    }

    @Override  // com.bumptech.glide.h
    public final boolean j(r r0, Object object0, Object object1) {
        return n.a(p.b, r0, p.e, object0, object1);
    }

    @Override  // com.bumptech.glide.h
    public final boolean l(r r0, q q0, q q1) {
        return l.a(p.b, r0, p.d, q0, q1);
    }

    @Override  // com.bumptech.glide.h
    public final f x(r r0) {
        f f1;
        f f0 = f.d;
        do {
            f1 = r0.c;
            if(f0 == f1) {
                return f1;
            }
        }
        while(!this.h(r0, f1, f0));
        return f1;
    }

    @Override  // com.bumptech.glide.h
    public final q y(r r0) {
        q q1;
        q q0 = q.c;
        do {
            q1 = r0.d;
            if(q0 == q1) {
                return q1;
            }
        }
        while(!this.l(r0, q1, q0));
        return q1;
    }
}

