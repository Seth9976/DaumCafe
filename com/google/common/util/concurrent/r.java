package com.google.common.util.concurrent;

import com.bumptech.glide.h;
import com.google.common.base.D0;
import com.google.common.base.j0;
import com.google.common.base.z;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import z5.a;
import z5.b;

public abstract class r extends a implements l1 {
    public volatile Object b;
    public volatile f c;
    public volatile q d;
    public static final boolean e;
    public static final Logger f;
    public static final h g;
    public static final Object h;

    static {
        p p0;
        boolean z;
        Class class0;
        try {
            class0 = q.class;
            z = false;
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        }
        catch(SecurityException unused_ex) {
        }
        r.e = z;
        Class class1 = r.class;
        r.f = Logger.getLogger(class1.getName());
        Throwable throwable0 = null;
        try {
            p0 = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
            throwable1 = null;
        }
        catch(Throwable throwable1) {
            try {
                p0 = new g(AtomicReferenceFieldUpdater.newUpdater(class0, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(class0, class0, "b"), AtomicReferenceFieldUpdater.newUpdater(class1, class0, "d"), AtomicReferenceFieldUpdater.newUpdater(class1, f.class, "c"), AtomicReferenceFieldUpdater.newUpdater(class1, Object.class, "b"));
            }
            catch(Throwable throwable2) {
                throwable0 = throwable2;
                p0 = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
        }
        r.g = p0;
        if(throwable0 != null) {
            Level level0 = Level.SEVERE;
            r.f.log(level0, "UnsafeAtomicHelper is broken!", throwable1);
            r.f.log(level0, "SafeAtomicHelper is broken!", throwable0);
        }
        r.h = new Object();
    }

    public final void a(StringBuilder stringBuilder0) {
        try {
            Object object0 = r.h(this);
            stringBuilder0.append("SUCCESS, result=[");
            this.c(object0, stringBuilder0);
            stringBuilder0.append("]");
        }
        catch(ExecutionException executionException0) {
            stringBuilder0.append("FAILURE, cause=[");
            stringBuilder0.append(executionException0.getCause());
            stringBuilder0.append("]");
        }
        catch(CancellationException unused_ex) {
            stringBuilder0.append("CANCELLED");
        }
        catch(RuntimeException runtimeException0) {
            stringBuilder0.append("UNKNOWN, cause=[");
            stringBuilder0.append(runtimeException0.getClass());
            stringBuilder0.append(" thrown from get()]");
        }
    }

    @Override  // com.google.common.util.concurrent.l1
    public void addListener(Runnable runnable0, Executor executor0) {
        j0.checkNotNull(runnable0, "Runnable was null.");
        j0.checkNotNull(executor0, "Executor was null.");
        if(!this.isDone()) {
            f f0 = this.c;
            f f1 = f.d;
            if(f0 != f1) {
                f f2 = new f(runnable0, executor0);
                while(true) {
                    f2.c = f0;
                    if(r.g.h(this, f0, f2)) {
                        return;
                    }
                    f0 = this.c;
                    if(f0 == f1) {
                        break;
                    }
                }
            }
        }
        r.e(runnable0, executor0);
    }

    public void b() {
    }

    public final void c(Object object0, StringBuilder stringBuilder0) {
        if(object0 == null) {
            stringBuilder0.append("null");
            return;
        }
        if(object0 == this) {
            stringBuilder0.append("this future");
            return;
        }
        stringBuilder0.append(object0.getClass().getName());
        stringBuilder0.append("@");
        stringBuilder0.append(Integer.toHexString(System.identityHashCode(object0)));
    }

    @Override
    public boolean cancel(boolean z) {
        d d0;
        Object object0 = this.b;
        if((object0 == null | object0 instanceof com.google.common.util.concurrent.h) != 0) {
            if(r.e) {
                d0 = new d(z, new CancellationException("Future.cancel() was called."));
            }
            else {
                d0 = z ? d.c : d.d;
                Objects.requireNonNull(d0);
            }
            r r0 = this;
            boolean z1 = false;
            while(true) {
                if(r.g.j(r0, object0, d0)) {
                    if(z) {
                        r0.i();
                    }
                    r.d(r0);
                    if(object0 instanceof com.google.common.util.concurrent.h) {
                        l1 l10 = ((com.google.common.util.concurrent.h)object0).c;
                        if(!(l10 instanceof j)) {
                            l10.cancel(z);
                            return true;
                        }
                        r0 = (r)l10;
                        object0 = r0.b;
                        if((object0 == null | object0 instanceof com.google.common.util.concurrent.h) != 0) {
                            z1 = true;
                            continue;
                        }
                    }
                    return true;
                }
                object0 = r0.b;
                if(!(object0 instanceof com.google.common.util.concurrent.h)) {
                    break;
                }
            }
            return z1;
        }
        return false;
    }

    public static void d(r r0) {
        Runnable runnable0;
        f f2;
        f f0 = null;
        while(true) {
            r0.getClass();
            for(q q0 = r.g.y(r0); q0 != null; q0 = q0.b) {
                Thread thread0 = q0.a;
                if(thread0 != null) {
                    q0.a = null;
                    LockSupport.unpark(thread0);
                }
            }
            r0.b();
            f f1 = r.g.x(r0);
            f2 = f0;
            while(f1 != null) {
                f f3 = f1.c;
                f1.c = f2;
                f2 = f1;
                f1 = f3;
            }
        label_19:
            if(f2 != null) {
                f0 = f2.c;
                runnable0 = f2.a;
                Objects.requireNonNull(runnable0);
                if(runnable0 instanceof com.google.common.util.concurrent.h) {
                    r0 = ((com.google.common.util.concurrent.h)runnable0).b;
                    if(r0.b == ((com.google.common.util.concurrent.h)runnable0)) {
                        Object object0 = r.g(((com.google.common.util.concurrent.h)runnable0).c);
                        if(r.g.j(r0, ((com.google.common.util.concurrent.h)runnable0), object0)) {
                            continue;
                        }
                    }
                }
                else {
                    break;
                }
                f2 = f0;
                goto label_19;
            }
            return;
        }
        Objects.requireNonNull(f2.b);
        r.e(runnable0, f2.b);
        f2 = f0;
        goto label_19;
    }

    public static void e(Runnable runnable0, Executor executor0) {
        try {
            executor0.execute(runnable0);
        }
        catch(RuntimeException runtimeException0) {
            String s = String.valueOf(runnable0);
            String s1 = String.valueOf(executor0);
            r.f.log(Level.SEVERE, androidx.compose.ui.contentcapture.a.n("RuntimeException while executing runnable ", s1.length() + (s.length() + 57), s, " with executor ", s1), runtimeException0);
        }
    }

    public static Object f(Object object0) {
        if(!(object0 instanceof d)) {
            if(object0 instanceof e) {
                throw new ExecutionException(((e)object0).a);
            }
            return object0 == r.h ? null : object0;
        }
        CancellationException cancellationException0 = new CancellationException("Task was cancelled.");
        cancellationException0.initCause(((d)object0).b);
        throw cancellationException0;
    }

    public static Object g(l1 l10) {
        if(l10 instanceof j) {
            Object object0 = ((r)l10).b;
            if(object0 instanceof d && ((d)object0).a) {
                object0 = ((d)object0).b == null ? d.d : new d(false, ((d)object0).b);
            }
            Objects.requireNonNull(object0);
            return object0;
        }
        if(l10 instanceof a) {
            Throwable throwable0 = b.tryInternalFastPathGetFailure(((a)l10));
            if(throwable0 != null) {
                return new e(throwable0);
            }
        }
        boolean z = l10.isCancelled();
        if((!r.e & z) != 0) {
            Objects.requireNonNull(d.d);
            return d.d;
        }
        try {
            Object object1 = r.h(l10);
            if(z) {
                return new d(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + l10));
            }
            return object1 == null ? r.h : object1;
        label_23:
            if(z) {
                goto label_24;
            }
            return new e(executionException0.getCause());
        }
        catch(ExecutionException executionException0) {
            goto label_23;
        }
        catch(CancellationException cancellationException0) {
            goto label_27;
        }
        catch(Throwable throwable1) {
            return new e(throwable1);
        }
    label_24:
        String s = String.valueOf(l10);
        return new d(false, new IllegalArgumentException(z.k(s.length() + 84, "get() did not throw CancellationException, despite reporting isCancelled() == true: ", s), executionException0));
    label_27:
        if(!z) {
            String s1 = String.valueOf(l10);
            return new e(new IllegalArgumentException(z.k(s1.length() + 77, "get() threw CancellationException, despite reporting isCancelled() == false: ", s1), cancellationException0));
        }
        return new d(false, cancellationException0);
    }

    @Override
    public Object get() {
        if(Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object object0 = this.b;
        if(((object0 == null ? 0 : 1) & !(object0 instanceof com.google.common.util.concurrent.h)) != 0) {
            return r.f(object0);
        }
        q q0 = this.d;
        q q1 = q.c;
        if(q0 != q1) {
            q q2 = new q();
            while(true) {
                r.g.W(q2, q0);
                if(r.g.l(this, q0, q2)) {
                    while(true) {
                        LockSupport.park(this);
                        if(Thread.interrupted()) {
                            break;
                        }
                        Object object1 = this.b;
                        if(((object1 == null ? 0 : 1) & !(object1 instanceof com.google.common.util.concurrent.h)) != 0) {
                            return r.f(object1);
                        }
                    }
                    this.l(q2);
                    throw new InterruptedException();
                }
                q0 = this.d;
                if(q0 == q1) {
                    break;
                }
            }
        }
        Object object2 = this.b;
        Objects.requireNonNull(object2);
        return r.f(object2);
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) {
        long v1 = timeUnit0.toNanos(v);
        if(Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object object0 = this.b;
        if(((object0 == null ? 0 : 1) & !(object0 instanceof com.google.common.util.concurrent.h)) != 0) {
            return r.f(object0);
        }
        long v2 = v1 <= 0L ? 0L : System.nanoTime() + v1;
        if(v1 >= 1000L) {
            q q0 = this.d;
            q q1 = q.c;
            if(q0 != q1) {
                q q2 = new q();
                while(true) {
                    r.g.W(q2, q0);
                    if(r.g.l(this, q0, q2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(v1, 0x1DCD64FFFFFFFFFFL));
                            if(Thread.interrupted()) {
                                this.l(q2);
                                throw new InterruptedException();
                            }
                            Object object1 = this.b;
                            if(((object1 == null ? 0 : 1) & !(object1 instanceof com.google.common.util.concurrent.h)) != 0) {
                                return r.f(object1);
                            }
                            v1 = v2 - System.nanoTime();
                        }
                        while(v1 >= 1000L);
                        this.l(q2);
                        goto label_29;
                    }
                    q0 = this.d;
                    if(q0 == q1) {
                        break;
                    }
                }
            }
            Object object2 = this.b;
            Objects.requireNonNull(object2);
            return r.f(object2);
        }
    label_29:
        while(v1 > 0L) {
            Object object3 = this.b;
            if(((object3 == null ? 0 : 1) & !(object3 instanceof com.google.common.util.concurrent.h)) != 0) {
                return r.f(object3);
            }
            if(Thread.interrupted()) {
                throw new InterruptedException();
            }
            v1 = v2 - System.nanoTime();
        }
        String s = this.toString();
        Locale locale0 = Locale.ROOT;
        String s1 = timeUnit0.toString().toLowerCase(locale0);
        String s2 = "Waited " + v + " " + timeUnit0.toString().toLowerCase(locale0);
        if(v1 + 1000L < 0L) {
            String s3 = s2 + " (plus ";
            long v3 = timeUnit0.convert(-v1, TimeUnit.NANOSECONDS);
            long v4 = -v1 - timeUnit0.toNanos(v3);
            int v5 = Long.compare(v3, 0L);
            boolean z = v5 == 0 || v4 > 1000L;
            if(v5 > 0) {
                s3 = (z ? String.valueOf(s3) + v3 + " " + s1 + "," : String.valueOf(s3) + v3 + " " + s1) + " ";
            }
            if(z) {
                s3 = String.valueOf(s3) + v4 + " nanoseconds ";
            }
            s2 = s3 + "delay)";
        }
        throw this.isDone() ? new TimeoutException(s2 + " but future completed as timeout expired") : new TimeoutException(s2 + " for " + s);
    }

    public static Object h(l1 l10) {
        Object object0;
        boolean z = false;
        while(true) {
            try {
                object0 = l10.get();
                break;
            }
            catch(InterruptedException unused_ex) {
                z = true;
            }
            catch(Throwable throwable0) {
                if(z) {
                    Thread.currentThread().interrupt();
                }
                throw throwable0;
            }
        }
        if(z) {
            Thread.currentThread().interrupt();
        }
        return object0;
    }

    public void i() {
    }

    @Override
    public boolean isCancelled() {
        return this.b instanceof d;
    }

    @Override
    public boolean isDone() {
        return this.b == null ? 0 : !(this.b instanceof com.google.common.util.concurrent.h) & 1;
    }

    public final void j(Future future0) {
        if((future0 != null & this.isCancelled()) != 0) {
            future0.cancel(this.m());
        }
    }

    // 去混淆评级： 低(20)
    public String k() {
        return this instanceof ScheduledFuture ? "remaining delay=[" + ((ScheduledFuture)this).getDelay(TimeUnit.MILLISECONDS) + " ms]" : null;
    }

    public final void l(q q0) {
        q0.a = null;
    alab1:
        while(true) {
            q q1 = this.d;
            if(q1 == q.c) {
                return;
            }
            q q2 = null;
            while(true) {
                if(q1 == null) {
                    break alab1;
                }
                q q3 = q1.b;
                if(q1.a != null) {
                    q2 = q1;
                }
                else if(q2 == null) {
                    if(r.g.l(this, q1, q3)) {
                        q1 = q3;
                        continue;
                    }
                    break;
                }
                else {
                    q2.b = q3;
                    if(q2.a == null) {
                        break;
                    }
                }
                q1 = q3;
            }
        }
    }

    // 去混淆评级： 低(20)
    public final boolean m() {
        return this.b instanceof d && ((d)this.b).a;
    }

    public boolean set(Object object0) {
        if(object0 == null) {
            object0 = r.h;
        }
        if(r.g.j(this, null, object0)) {
            r.d(this);
            return true;
        }
        return false;
    }

    public boolean setException(Throwable throwable0) {
        e e0 = new e(((Throwable)j0.checkNotNull(throwable0)));
        if(r.g.j(this, null, e0)) {
            r.d(this);
            return true;
        }
        return false;
    }

    public boolean setFuture(l1 l10) {
        e e0;
        j0.checkNotNull(l10);
        Object object0 = this.b;
        if(object0 == null) {
            if(l10.isDone()) {
                Object object1 = r.g(l10);
                if(r.g.j(this, null, object1)) {
                    r.d(this);
                    return true;
                }
                return false;
            }
            com.google.common.util.concurrent.h h0 = new com.google.common.util.concurrent.h(this, l10);
            if(r.g.j(this, null, h0)) {
                try {
                    l10.addListener(h0, DirectExecutor.INSTANCE);
                }
                catch(Throwable throwable0) {
                    try {
                        e0 = new e(throwable0);
                    }
                    catch(Throwable unused_ex) {
                        e0 = e.b;
                    }
                    r.g.j(this, h0, e0);
                }
                return true;
            }
            object0 = this.b;
        }
        if(object0 instanceof d) {
            l10.cancel(((d)object0).a);
        }
        return false;
    }

    @Override
    public String toString() {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            stringBuilder0.append(this.getClass().getSimpleName());
        }
        else {
            stringBuilder0.append(this.getClass().getName());
        }
        stringBuilder0.append('@');
        stringBuilder0.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder0.append("[status=");
        if(this.isCancelled()) {
            stringBuilder0.append("CANCELLED");
        }
        else if(this.isDone()) {
            this.a(stringBuilder0);
        }
        else {
            int v = stringBuilder0.length();
            stringBuilder0.append("PENDING");
            Object object0 = this.b;
            if(object0 instanceof com.google.common.util.concurrent.h) {
                stringBuilder0.append(", setFuture=[");
                l1 l10 = ((com.google.common.util.concurrent.h)object0).c;
                try {
                    if(l10 == this) {
                        stringBuilder0.append("this future");
                    }
                    else {
                        stringBuilder0.append(l10);
                    }
                }
                catch(RuntimeException | StackOverflowError runtimeException0) {
                    stringBuilder0.append("Exception thrown from implementation: ");
                    stringBuilder0.append(runtimeException0.getClass());
                }
                stringBuilder0.append("]");
            }
            else {
                try {
                    s = D0.emptyToNull(this.k());
                }
                catch(RuntimeException | StackOverflowError runtimeException1) {
                    String s1 = String.valueOf(runtimeException1.getClass());
                    s = z.k(s1.length() + 38, "Exception thrown from implementation: ", s1);
                }
                if(s != null) {
                    stringBuilder0.append(", info=[");
                    stringBuilder0.append(s);
                    stringBuilder0.append("]");
                }
            }
            if(this.isDone()) {
                stringBuilder0.delete(v, stringBuilder0.length());
                this.a(stringBuilder0);
            }
        }
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }
}

