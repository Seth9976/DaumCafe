package com.bumptech.glide.request;

import T2.m;
import T2.n;
import W2.t;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.g;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.F;
import com.bumptech.glide.load.engine.G;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.X;
import java.util.List;
import java.util.concurrent.Executor;

public final class k implements m, e, j {
    public int A;
    public int B;
    public boolean C;
    public final RuntimeException D;
    public static final boolean E;
    public int a;
    public final String b;
    public final X2.k c;
    public final Object d;
    public final h e;
    public final f f;
    public final Context g;
    public final com.bumptech.glide.j h;
    public final Object i;
    public final Class j;
    public final a k;
    public final int l;
    public final int m;
    public final Priority n;
    public final n o;
    public final List p;
    public final U2.k q;
    public final Executor r;
    public X s;
    public F t;
    public long u;
    public volatile G v;
    public SingleRequest.Status w;
    public Drawable x;
    public Drawable y;
    public Drawable z;

    static {
        k.E = Log.isLoggable("GlideRequest", 2);
    }

    public k(Context context0, com.bumptech.glide.j j0, Object object0, Object object1, Class class0, a a0, int v, int v1, Priority priority0, n n0, h h0, List list0, f f0, G g0, U2.k k0, Executor executor0) {
        super();
        this.b = k.E ? String.valueOf(this.hashCode()) : null;
        this.c = X2.k.newInstance();
        this.d = object0;
        this.g = context0;
        this.h = j0;
        this.i = object1;
        this.j = class0;
        this.k = a0;
        this.l = v;
        this.m = v1;
        this.n = priority0;
        this.o = n0;
        this.e = h0;
        this.p = list0;
        this.f = f0;
        this.v = g0;
        this.q = k0;
        this.r = executor0;
        this.w = SingleRequest.Status.PENDING;
        if(this.D == null && j0.getExperiments().isEnabled(g.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    public final Drawable a() {
        if(this.z == null) {
            a a0 = this.k;
            Drawable drawable0 = a0.getFallbackDrawable();
            this.z = drawable0;
            if(drawable0 == null && a0.getFallbackId() > 0) {
                this.z = this.d(a0.getFallbackId());
            }
        }
        return this.z;
    }

    public final Drawable b() {
        if(this.y == null) {
            a a0 = this.k;
            Drawable drawable0 = a0.getPlaceholderDrawable();
            this.y = drawable0;
            if(drawable0 == null && a0.getPlaceholderId() > 0) {
                this.y = this.d(a0.getPlaceholderId());
            }
        }
        return this.y;
    }

    @Override  // com.bumptech.glide.request.e
    public void begin() {
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            if(this.C) {
                throw new IllegalStateException("You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            }
            this.c.throwIfRecycled();
            this.u = W2.m.getLogTime();
            Object object1 = this.i;
            if(object1 != null) {
                SingleRequest.Status singleRequest$Status0 = this.w;
                if(singleRequest$Status0 == SingleRequest.Status.RUNNING) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if(singleRequest$Status0 != SingleRequest.Status.COMPLETE) {
                    List list0 = this.p;
                    if(list0 != null) {
                        for(Object object2: list0) {
                            h h0 = (h)object2;
                            if(h0 instanceof c) {
                                ((c)h0).onRequestStarted(object1);
                            }
                        }
                    }
                    this.a = -1;
                    SingleRequest.Status singleRequest$Status1 = SingleRequest.Status.WAITING_FOR_SIZE;
                    this.w = singleRequest$Status1;
                    if(t.isValidDimensions(this.l, this.m)) {
                        this.onSizeReady(this.l, this.m);
                    }
                    else {
                        this.o.getSize(this);
                    }
                    if((this.w == SingleRequest.Status.RUNNING || this.w == singleRequest$Status1) && (this.f == null || this.f.canNotifyStatusChanged(this))) {
                        Drawable drawable0 = this.b();
                        this.o.onLoadStarted(drawable0);
                    }
                    if(k.E) {
                        this.e("finished run method in " + W2.m.getElapsedMillis(this.u));
                    }
                    goto label_33;
                }
                goto label_35;
            }
            goto label_38;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_33:
        __monitor_exit(object0);
        return;
        try {
        label_35:
            this.onResourceReady(this.s, DataSource.MEMORY_CACHE, false);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return;
        try {
        label_38:
            if(t.isValidDimensions(this.l, this.m)) {
                this.A = this.l;
                this.B = this.m;
            }
            int v = this.a() == null ? 5 : 3;
            this.f(new GlideException("Received null model"), v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final boolean c() {
        return this.f == null || !this.f.getRoot().isAnyResourceSet();
    }

    @Override  // com.bumptech.glide.request.e
    public void clear() {
        X x0;
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            if(this.C) {
                throw new IllegalStateException("You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            }
            this.c.throwIfRecycled();
            SingleRequest.Status singleRequest$Status0 = SingleRequest.Status.CLEARED;
            if(this.w != singleRequest$Status0) {
                if(this.C) {
                    throw new IllegalStateException("You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.c.throwIfRecycled();
                this.o.removeCallback(this);
                F f0 = this.t;
                x0 = null;
                if(f0 != null) {
                    f0.cancel();
                    this.t = null;
                }
                X x1 = this.s;
                if(x1 != null) {
                    this.s = null;
                    x0 = x1;
                }
                if(this.f == null || this.f.canNotifyCleared(this)) {
                    Drawable drawable0 = this.b();
                    this.o.onLoadCleared(drawable0);
                }
                this.w = singleRequest$Status0;
                goto label_28;
            }
            goto label_32;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_28:
        __monitor_exit(object0);
        if(x0 != null) {
            this.v.release(x0);
        }
        return;
    label_32:
        __monitor_exit(object0);
    }

    public final Drawable d(int v) {
        return this.k.getTheme() == null ? M2.e.getDrawable(this.g, v, this.g.getTheme()) : M2.e.getDrawable(this.g, v, this.k.getTheme());
    }

    public final void e(String s) {
        StringBuilder stringBuilder0 = B.e.x(s, " this: ");
        stringBuilder0.append(this.b);
        Log.v("GlideRequest", stringBuilder0.toString());
    }

    public final void f(GlideException glideException0, int v) {
        boolean z1;
        boolean z;
        this.c.throwIfRecycled();
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            glideException0.setOrigin(this.D);
            int v1 = this.h.getLogLevel();
            if(v1 <= v) {
                Log.w("Glide", "Load failed for [" + this.i + "] with dimensions [" + this.A + "x" + this.B + "]", glideException0);
                if(v1 <= 4) {
                    glideException0.logRootCauses("Glide");
                }
            }
            this.t = null;
            this.w = SingleRequest.Status.FAILED;
            f f0 = this.f;
            if(f0 != null) {
                f0.onRequestFailed(this);
            }
            z = true;
            this.C = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        try {
            List list0 = this.p;
            if(list0 == null) {
                z1 = false;
            }
            else {
                z1 = false;
                for(Object object1: list0) {
                    boolean z2 = this.c();
                    z1 |= ((h)object1).onLoadFailed(glideException0, this.i, this.o, z2);
                }
            }
            h h0 = this.e;
            if(h0 == null) {
                z = false;
            }
            else {
                boolean z3 = this.c();
                if(!h0.onLoadFailed(glideException0, this.i, this.o, z3)) {
                    z = false;
                }
            }
            if((z1 | z) == 0) {
                this.h();
            }
            goto label_41;
        }
        catch(Throwable throwable1) {
        }
        try {
            this.C = false;
            throw throwable1;
        label_41:
            this.C = false;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void g(X x0, Object object0, DataSource dataSource0) {
        boolean z2;
        boolean z = this.c();
        this.w = SingleRequest.Status.COMPLETE;
        this.s = x0;
        if(this.h.getLogLevel() <= 3) {
            Log.d("Glide", "Finished loading " + object0.getClass().getSimpleName() + " from " + dataSource0 + " for " + this.i + " with size [" + this.A + "x" + this.B + "] in " + W2.m.getElapsedMillis(this.u) + " ms");
        }
        f f0 = this.f;
        if(f0 != null) {
            f0.onRequestSuccess(this);
        }
        try {
            boolean z1 = true;
            this.C = true;
            List list0 = this.p;
            if(list0 == null) {
                z2 = false;
            }
            else {
                z2 = false;
                for(Object object1: list0) {
                    z2 |= ((h)object1).onResourceReady(object0, this.i, this.o, dataSource0, z);
                }
            }
            if(this.e == null || !this.e.onResourceReady(object0, this.i, this.o, dataSource0, z)) {
                z1 = false;
            }
            if((z1 | z2) == 0) {
                U2.j j0 = this.q.build(dataSource0, z);
                this.o.onResourceReady(object0, j0);
            }
            this.C = false;
            return;
        }
        catch(Throwable throwable0) {
        }
        this.C = false;
        throw throwable0;
    }

    @Override  // com.bumptech.glide.request.j
    public Object getLock() {
        this.c.throwIfRecycled();
        return this.d;
    }

    public final void h() {
        if(this.f != null && !this.f.canNotifyStatusChanged(this)) {
            return;
        }
        Drawable drawable0 = this.i == null ? this.a() : null;
        if(drawable0 == null) {
            if(this.x == null) {
                a a0 = this.k;
                Drawable drawable1 = a0.getErrorPlaceholder();
                this.x = drawable1;
                if(drawable1 == null && a0.getErrorId() > 0) {
                    this.x = this.d(a0.getErrorId());
                }
            }
            drawable0 = this.x;
        }
        if(drawable0 == null) {
            drawable0 = this.b();
        }
        this.o.onLoadFailed(drawable0);
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isAnyResourceSet() {
        __monitor_enter(this.d);
        __monitor_exit(this.d);
        return this.w == SingleRequest.Status.COMPLETE;
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isCleared() {
        __monitor_enter(this.d);
        __monitor_exit(this.d);
        return this.w == SingleRequest.Status.CLEARED;
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isComplete() {
        __monitor_enter(this.d);
        __monitor_exit(this.d);
        return this.w == SingleRequest.Status.COMPLETE;
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isEquivalentTo(e e0) {
        int v5;
        Priority priority1;
        a a1;
        Class class1;
        Object object3;
        int v4;
        int v3;
        int v2;
        Priority priority0;
        a a0;
        Class class0;
        Object object1;
        int v1;
        int v;
        if(!(e0 instanceof k)) {
            return false;
        }
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            v = this.l;
            v1 = this.m;
            object1 = this.i;
            class0 = this.j;
            a0 = this.k;
            priority0 = this.n;
            List list0 = this.p;
            v2 = list0 == null ? 0 : list0.size();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        k k0 = (k)e0;
        Object object2 = k0.d;
        __monitor_enter(object2);
        try {
            v3 = k0.l;
            v4 = k0.m;
            object3 = k0.i;
            class1 = k0.j;
            a1 = k0.k;
            priority1 = k0.n;
            List list1 = k0.p;
            v5 = list1 == null ? 0 : list1.size();
        }
        catch(Throwable throwable1) {
            __monitor_exit(object2);
            throw throwable1;
        }
        __monitor_exit(object2);
        return v == v3 && v1 == v4 && t.bothModelsNullEquivalentOrEquals(object1, object3) && class0.equals(class1) && a0.equals(a1) && priority0 == priority1 && v2 == v5;
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isRunning() {
        __monitor_enter(this.d);
        __monitor_exit(this.d);
        return this.w == SingleRequest.Status.RUNNING || this.w == SingleRequest.Status.WAITING_FOR_SIZE;
    }

    public static k obtain(Context context0, com.bumptech.glide.j j0, Object object0, Object object1, Class class0, a a0, int v, int v1, Priority priority0, n n0, h h0, List list0, f f0, G g0, U2.k k0, Executor executor0) {
        return new k(context0, j0, object0, object1, class0, a0, v, v1, priority0, n0, h0, list0, f0, g0, k0, executor0);
    }

    @Override  // com.bumptech.glide.request.j
    public void onLoadFailed(GlideException glideException0) {
        this.f(glideException0, 5);
    }

    @Override  // com.bumptech.glide.request.j
    public void onResourceReady(X x0, DataSource dataSource0, boolean z) {
        Object object1;
        Object object0;
        this.c.throwIfRecycled();
        X x1 = null;
        try {
            object0 = this.d;
            __monitor_enter(object0);
        }
        catch(Throwable throwable0) {
            goto label_49;
        }
        try {
            this.t = null;
            if(x0 == null) {
                this.onLoadFailed(new GlideException("Expected to receive a Resource<R> with an object of " + this.j + " inside, but instead got null."));
                __monitor_exit(object0);
                return;
            }
            object1 = x0.get();
            if(object1 != null) {
                Class class0 = object1.getClass();
                if(this.j.isAssignableFrom(class0)) {
                    if(this.f == null || this.f.canSetImage(this)) {
                        this.g(x0, object1, dataSource0);
                        __monitor_exit(object0);
                        return;
                    }
                    goto label_17;
                }
            }
            goto label_22;
        }
        catch(Throwable throwable1) {
            goto label_46;
        }
        try {
        label_17:
            this.s = null;
            this.w = SingleRequest.Status.COMPLETE;
            __monitor_exit(object0);
        }
        catch(Throwable throwable2) {
            goto label_41;
        }
        this.v.release(x0);
        return;
        try {
        label_22:
            this.s = null;
            StringBuilder stringBuilder0 = new StringBuilder("Expected to receive an object of ");
            stringBuilder0.append(this.j);
            stringBuilder0.append(" but instead got ");
            Class class1 = object1 == null ? "" : object1.getClass();
            stringBuilder0.append(class1);
            stringBuilder0.append("{");
            stringBuilder0.append(object1);
            stringBuilder0.append("} inside Resource{");
            stringBuilder0.append(x0);
            stringBuilder0.append("}.");
            stringBuilder0.append((object1 == null ? " To indicate failure return a null Resource object, rather than a Resource object containing null data." : ""));
            this.onLoadFailed(new GlideException(stringBuilder0.toString()));
            __monitor_exit(object0);
            goto label_52;
        }
        catch(Throwable throwable2) {
        label_41:
            x1 = x0;
            throwable1 = throwable2;
            try {
                while(true) {
                    __monitor_exit(object0);
                    break;
                label_46:
                }
            }
            catch(Throwable throwable1) {
                goto label_46;
            }
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable0) {
        label_49:
            if(x1 != null) {
                this.v.release(x1);
            }
            throw throwable0;
        }
    label_52:
        this.v.release(x0);
    }

    @Override  // T2.m
    public void onSizeReady(int v, int v1) {
        this.c.throwIfRecycled();
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            boolean z = k.E;
            if(z) {
                this.e("Got onSizeReady in " + W2.m.getElapsedMillis(this.u));
            }
            if(this.w == SingleRequest.Status.WAITING_FOR_SIZE) {
                SingleRequest.Status singleRequest$Status0 = SingleRequest.Status.RUNNING;
                this.w = singleRequest$Status0;
                float f = this.k.getSizeMultiplier();
                if(v != 0x80000000) {
                    v = Math.round(((float)v) * f);
                }
                this.A = v;
                this.B = v1 == 0x80000000 ? 0x80000000 : Math.round(f * ((float)v1));
                if(z) {
                    this.e("finished setup for calling load in " + W2.m.getElapsedMillis(this.u));
                }
                this.t = this.v.load(this.h, this.i, this.k.getSignature(), this.A, this.B, this.k.getResourceClass(), this.j, this.n, this.k.getDiskCacheStrategy(), this.k.getTransformations(), this.k.isTransformationRequired(), this.k.z, this.k.getOptions(), this.k.isMemoryCacheable(), this.k.getUseUnlimitedSourceGeneratorsPool(), this.k.getUseAnimationPool(), this.k.getOnlyRetrieveFromCache(), this, this.r);
                if(this.w != singleRequest$Status0) {
                    this.t = null;
                }
                if(z) {
                    this.e("finished onSizeReady in " + W2.m.getElapsedMillis(this.u));
                }
                goto label_25;
            }
            goto label_27;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_25:
        __monitor_exit(object0);
        return;
    label_27:
        __monitor_exit(object0);
    }

    @Override  // com.bumptech.glide.request.e
    public void pause() {
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            if(this.isRunning()) {
                this.clear();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override
    public String toString() {
        __monitor_enter(this.d);
        __monitor_exit(this.d);
        return super.toString() + "[model=" + this.i + ", transcodeClass=" + this.j + "]";
    }
}

