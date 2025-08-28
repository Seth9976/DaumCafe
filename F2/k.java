package F2;

import A2.e;
import A2.f;
import D2.m;
import android.util.Log;
import com.bumptech.glide.load.engine.h;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;

public final class k implements c {
    public final y a;
    public final File b;
    public final long c;
    public final D0.c d;
    public f e;
    public static k f;

    public k(File file0, long v) {
        super();
        this.d = new D0.c(2);
        this.b = file0;
        this.c = v;
        this.a = new y();
    }

    public final f a() {
        __monitor_enter(this);
        try {
            if(this.e == null) {
                this.e = f.open(this.b, 1, 1, this.c);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.e;
    }

    @Override  // F2.c
    public void clear() {
        __monitor_enter(this);
        try {
            try {
                this.a().delete();
            }
            catch(IOException iOException0) {
                if(Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", iOException0);
                }
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            try {
                __monitor_enter(this);
                this.e = null;
                __monitor_exit(this);
                throw throwable0;
            label_12:
                __monitor_enter(this);
                goto label_17;
            }
            catch(Throwable throwable1) {
            }
        }
        __monitor_exit(this);
        throw throwable1;
    label_17:
        this.e = null;
        __monitor_exit(this);
        __monitor_exit(this);
    }

    public static c create(File file0, long v) {
        return new k(file0, v);
    }

    @Override  // F2.c
    public void delete(m m0) {
        String s = this.a.getSafeKey(m0);
        try {
            this.a().remove(s);
        }
        catch(IOException iOException0) {
            if(Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to delete from disk cache", iOException0);
            }
        }
    }

    @Deprecated
    public static c get(File file0, long v) {
        Class class0 = k.class;
        __monitor_enter(class0);
        try {
            if(k.f == null) {
                k.f = new k(file0, v);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return k.f;
    }

    @Override  // F2.c
    public File get(m m0) {
        String s = this.a.getSafeKey(m0);
        if(Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + s + " for for Key: " + m0);
        }
        try {
            e e0 = this.a().get(s);
            if(e0 != null) {
                return e0.getFile(0);
            }
        }
        catch(IOException iOException0) {
            if(Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", iOException0);
            }
        }
        return null;
    }

    @Override  // F2.c
    public void put(m m0, b b0) {
        A2.c c1;
        ArrayDeque arrayDeque0;
        F2.f f0;
        F2.e e0;
        String s = this.a.getSafeKey(m0);
        D0.c c0 = this.d;
        __monitor_enter(c0);
        try {
            e0 = (F2.e)((HashMap)c0.a).get(s);
            if(e0 == null) {
                f0 = (F2.f)c0.b;
                arrayDeque0 = f0.a;
                __monitor_enter(arrayDeque0);
                e0 = (F2.e)f0.a.poll();
                goto label_13;
            }
            ++e0.b;
            goto label_22;
        }
        catch(Throwable throwable0) {
            __monitor_exit(c0);
            throw throwable0;
        }
        try {
            e0 = (F2.e)f0.a.poll();
            goto label_13;
        }
        catch(Throwable throwable1) {
            try {
                __monitor_exit(arrayDeque0);
                throw throwable1;
            label_13:
                __monitor_exit(arrayDeque0);
                if(e0 == null) {
                    e0 = new F2.e();
                }
                ((HashMap)c0.a).put(s, e0);
                ++e0.b;
                goto label_22;
            }
            catch(Throwable throwable0) {
            }
        }
        __monitor_exit(c0);
        throw throwable0;
    label_22:
        __monitor_exit(c0);
        e0.a.lock();
        try {
            if(Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + s + " for for Key: " + m0);
            }
            try {
                f f1 = this.a();
                if(f1.get(s) == null) {
                    c1 = f1.edit(s);
                    if(c1 == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + s);
                    }
                    goto label_31;
                }
                goto label_48;
            }
            catch(IOException iOException0) {
                goto label_40;
            }
        }
        catch(Throwable throwable2) {
            this.d.f(s);
            throw throwable2;
        }
        try {
        label_31:
            if(((h)b0).write(c1.getFile(0))) {
                c1.commit();
            }
            goto label_37;
        }
        catch(Throwable throwable3) {
            try {
                try {
                    c1.abortUnlessCommitted();
                    throw throwable3;
                label_37:
                    c1.abortUnlessCommitted();
                    goto label_46;
                }
                catch(IOException iOException0) {
                }
            label_40:
                if(Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", iOException0);
                }
                goto label_46;
            }
            catch(Throwable throwable2) {
            }
        }
        this.d.f(s);
        throw throwable2;
    label_46:
        this.d.f(s);
        return;
    label_48:
        this.d.f(s);
    }
}

