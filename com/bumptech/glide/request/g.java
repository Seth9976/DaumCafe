package com.bumptech.glide.request;

import T2.m;
import T2.n;
import U2.j;
import W2.t;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.j0;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class g implements d, h {
    public final int b;
    public final int c;
    public Object d;
    public e e;
    public boolean f;
    public boolean g;
    public boolean h;
    public GlideException i;

    static {
    }

    public g(int v, int v1) {
        super();
        this.b = v;
        this.c = v1;
    }

    public final Object a(Long long0) {
        __monitor_enter(this);
        try {
            if(!this.isDone()) {
                t.assertBackgroundThread();
            }
            if(this.f) {
                throw new CancellationException();
            }
            if(this.h) {
                throw new ExecutionException(this.i);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        if(this.g) {
            __monitor_exit(this);
            return this.d;
        }
        try {
            if(long0 == null) {
                this.wait(0L);
            }
            else if(((long)long0) > 0L) {
                long v = System.currentTimeMillis();
                long v1 = ((long)long0) + v;
                while(!this.isDone() && v < v1) {
                    this.wait(v1 - v);
                    v = System.currentTimeMillis();
                }
            }
            if(Thread.interrupted()) {
                throw new InterruptedException();
            }
            if(this.h) {
                throw new ExecutionException(this.i);
            }
            if(this.f) {
                throw new CancellationException();
            }
            if(!this.g) {
                throw new TimeoutException();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.d;
    }

    @Override
    public boolean cancel(boolean z) {
        e e0;
        __monitor_enter(this);
        try {
            if(!this.isDone()) {
                this.f = true;
                this.notifyAll();
                e0 = null;
                if(z) {
                    e e1 = this.e;
                    this.e = null;
                    e0 = e1;
                }
                goto label_13;
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_13:
        __monitor_exit(this);
        if(e0 != null) {
            e0.clear();
        }
        return true;
    label_17:
        __monitor_exit(this);
        return false;
    }

    @Override
    public Object get() {
        try {
            return this.a(null);
        }
        catch(TimeoutException timeoutException0) {
            throw new AssertionError(timeoutException0);
        }
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) {
        return this.a(timeUnit0.toMillis(v));
    }

    @Override  // com.bumptech.glide.request.d
    public e getRequest() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.e;
    }

    @Override  // com.bumptech.glide.request.d
    public void getSize(m m0) {
        ((k)m0).onSizeReady(this.b, this.c);
    }

    @Override
    public boolean isCancelled() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.f;
    }

    @Override
    public boolean isDone() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.f || this.g || this.h;
    }

    @Override  // com.bumptech.glide.request.d
    public void onDestroy() {
    }

    @Override  // com.bumptech.glide.request.d
    public void onLoadCleared(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.request.d
    public void onLoadFailed(Drawable drawable0) {
        __monitor_enter(this);
        __monitor_exit(this);
    }

    @Override  // com.bumptech.glide.request.h
    public boolean onLoadFailed(GlideException glideException0, Object object0, n n0, boolean z) {
        __monitor_enter(this);
        try {
            this.h = true;
            this.i = glideException0;
            this.notifyAll();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return false;
    }

    @Override  // com.bumptech.glide.request.d
    public void onLoadStarted(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.request.d
    public void onResourceReady(Object object0, j j0) {
        __monitor_enter(this);
        __monitor_exit(this);
    }

    @Override  // com.bumptech.glide.request.h
    public boolean onResourceReady(Object object0, Object object1, n n0, DataSource dataSource0, boolean z) {
        __monitor_enter(this);
        try {
            this.g = true;
            this.d = object0;
            this.notifyAll();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return false;
    }

    @Override  // com.bumptech.glide.request.d
    public void onStart() {
    }

    @Override  // com.bumptech.glide.request.d
    public void onStop() {
    }

    @Override  // com.bumptech.glide.request.d
    public void removeCallback(m m0) {
    }

    @Override  // com.bumptech.glide.request.d
    public void setRequest(e e0) {
        __monitor_enter(this);
        this.e = e0;
        __monitor_exit(this);
    }

    @Override
    public String toString() {
        String s1;
        e e0 = null;
        String s = j0.r(new StringBuilder(), super.toString(), "[status=");
        __monitor_enter(this);
        if(this.f) {
            s1 = "CANCELLED";
        }
        else if(this.h) {
            s1 = "FAILURE";
        }
        else if(this.g) {
            s1 = "SUCCESS";
        }
        else {
            s1 = "PENDING";
            e0 = this.e;
        }
        __monitor_exit(this);
        return e0 == null ? s + s1 + "]" : s + s1 + ", request=[" + e0 + "]]";
    }
}

