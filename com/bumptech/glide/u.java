package com.bumptech.glide;

import O2.e;
import Q2.I;
import Q2.d;
import Q2.g;
import Q2.m;
import Q2.o;
import Q2.x;
import Q2.y;
import T2.n;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.bumptech.glide.load.engine.z;
import com.bumptech.glide.request.h;
import com.bumptech.glide.request.i;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class u implements o, ComponentCallbacks2, l {
    public final c b;
    public final Context c;
    public final m d;
    public final y e;
    public final x f;
    public final I g;
    public final r h;
    public final d i;
    public final CopyOnWriteArrayList j;
    public i k;
    public boolean l;
    public static final i m;
    public static final i n;
    public static final i o;

    static {
        u.m = (i)i.decodeTypeOf(Bitmap.class).lock();
        u.n = (i)i.decodeTypeOf(e.class).lock();
        u.o = (i)((i)i.diskCacheStrategyOf(z.DATA).priority(Priority.LOW)).skipMemoryCache(true);
    }

    public u(c c0, m m0, x x0, Context context0) {
        y y0 = new y();
        super();
        this.g = new I();
        r r0 = new r(this);
        this.h = r0;
        this.b = c0;
        this.d = m0;
        this.f = x0;
        this.e = y0;
        this.c = context0;
        Context context1 = context0.getApplicationContext();
        t t0 = new t(this, y0);
        d d0 = ((g)c0.h).build(context1, t0);
        this.i = d0;
        ArrayList arrayList0 = c0.i;
        __monitor_enter(arrayList0);
        try {
            if(c0.i.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            c0.i.add(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayList0);
            throw throwable0;
        }
        __monitor_exit(arrayList0);
        if(W2.t.isOnBackgroundThread()) {
            W2.t.postOnUiThread(r0);
        }
        else {
            m0.addListener(this);
        }
        m0.addListener(d0);
        this.j = new CopyOnWriteArrayList(c0.e.getDefaultRequestListeners());
        this.a(c0.e.getDefaultRequestOptions());
    }

    public final void a(i i0) {
        __monitor_enter(this);
        try {
            this.k = (i)((i)i0.clone()).autoClone();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public u addDefaultRequestListener(h h0) {
        this.j.add(h0);
        return this;
    }

    public u applyDefaultRequestOptions(i i0) {
        __monitor_enter(this);
        try {
            __monitor_enter(this);
            try {
                this.k = (i)this.k.apply(i0);
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        __monitor_exit(this);
        return this;
    }

    public q as(Class class0) {
        return new q(this.b, this, class0, this.c);
    }

    public q asBitmap() {
        return this.as(Bitmap.class).apply(u.m);
    }

    public q asDrawable() {
        return this.as(Drawable.class);
    }

    public q asFile() {
        return this.as(File.class).apply(i.skipMemoryCacheOf(true));
    }

    public q asGif() {
        return this.as(e.class).apply(u.n);
    }

    public final boolean b(n n0) {
        __monitor_enter(this);
        try {
            com.bumptech.glide.request.e e0 = n0.getRequest();
            if(e0 != null) {
                if(this.e.clearAndRemove(e0)) {
                    this.g.untrack(n0);
                    n0.setRequest(null);
                    goto label_10;
                }
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return true;
    label_12:
        __monitor_exit(this);
        return false;
    label_14:
        __monitor_exit(this);
        return true;
    }

    public void clear(n n0) {
        if(n0 == null) {
            return;
        }
        boolean z = this.b(n0);
        com.bumptech.glide.request.e e0 = n0.getRequest();
        if(!z) {
            ArrayList arrayList0 = this.b.i;
            __monitor_enter(arrayList0);
            try {
                Iterator iterator0 = this.b.i.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_18;
                    }
                    Object object0 = iterator0.next();
                    if(((u)object0).b(n0)) {
                        break;
                    }
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(arrayList0);
                throw throwable0;
            }
            __monitor_exit(arrayList0);
            return;
        label_18:
            __monitor_exit(arrayList0);
            if(e0 != null) {
                n0.setRequest(null);
                e0.clear();
            }
        }
    }

    public void clear(View view0) {
        this.clear(new s(view0));  // 初始化器: LT2/g;-><init>(Landroid/view/View;)V
    }

    public q download(Object object0) {
        return this.downloadOnly().load(object0);
    }

    public q downloadOnly() {
        return this.as(File.class).apply(u.o);
    }

    public boolean isPaused() {
        boolean z;
        __monitor_enter(this);
        try {
            z = this.e.isPaused();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z;
    }

    public q load(Bitmap bitmap0) {
        return this.asDrawable().load(bitmap0);
    }

    public q load(Drawable drawable0) {
        return this.asDrawable().load(drawable0);
    }

    public q load(Uri uri0) {
        return this.asDrawable().load(uri0);
    }

    public q load(File file0) {
        return this.asDrawable().load(file0);
    }

    public q load(Integer integer0) {
        return this.asDrawable().load(integer0);
    }

    public q load(Object object0) {
        return this.asDrawable().load(object0);
    }

    public q load(String s) {
        return this.asDrawable().load(s);
    }

    @Deprecated
    public q load(URL uRL0) {
        return this.asDrawable().load(uRL0);
    }

    public q load(byte[] arr_b) {
        return this.asDrawable().load(arr_b);
    }

    @Override  // com.bumptech.glide.l
    public Object load(Bitmap bitmap0) {
        return this.load(bitmap0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(Drawable drawable0) {
        return this.load(drawable0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(Uri uri0) {
        return this.load(uri0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(File file0) {
        return this.load(file0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(Integer integer0) {
        return this.load(integer0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(Object object0) {
        return this.load(object0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(String s) {
        return this.load(s);
    }

    @Override  // com.bumptech.glide.l
    @Deprecated
    public Object load(URL uRL0) {
        return this.load(uRL0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(byte[] arr_b) {
        return this.load(arr_b);
    }

    @Override  // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // Q2.o
    public void onDestroy() {
        __monitor_enter(this);
        try {
            this.g.onDestroy();
            for(Object object0: this.g.getAll()) {
                this.clear(((n)object0));
            }
            this.g.clear();
            this.e.clearRequests();
            this.d.removeListener(this);
            this.d.removeListener(this.i);
            W2.t.removeCallbacksOnUiThread(this.h);
            c c0 = this.b;
            ArrayList arrayList0 = c0.i;
            __monitor_enter(arrayList0);
            try {
                if(!c0.i.contains(this)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                c0.i.remove(this);
            }
            catch(Throwable throwable1) {
                __monitor_exit(arrayList0);
                throw throwable1;
            }
            __monitor_exit(arrayList0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override  // Q2.o
    public void onStart() {
        __monitor_enter(this);
        try {
            this.resumeRequests();
            this.g.onStart();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // Q2.o
    public void onStop() {
        __monitor_enter(this);
        try {
            this.pauseRequests();
            this.g.onStop();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // android.content.ComponentCallbacks2
    public void onTrimMemory(int v) {
        if(v == 60 && this.l) {
            this.pauseAllRequestsRecursive();
        }
    }

    public void pauseAllRequests() {
        __monitor_enter(this);
        try {
            this.e.pauseAllRequests();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void pauseAllRequestsRecursive() {
        __monitor_enter(this);
        try {
            this.pauseAllRequests();
            for(Object object0: this.f.getDescendants()) {
                ((u)object0).pauseAllRequests();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void pauseRequests() {
        __monitor_enter(this);
        try {
            this.e.pauseRequests();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void pauseRequestsRecursive() {
        __monitor_enter(this);
        try {
            this.pauseRequests();
            for(Object object0: this.f.getDescendants()) {
                ((u)object0).pauseRequests();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void resumeRequests() {
        __monitor_enter(this);
        try {
            this.e.resumeRequests();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void resumeRequestsRecursive() {
        __monitor_enter(this);
        try {
            W2.t.assertMainThread();
            this.resumeRequests();
            for(Object object0: this.f.getDescendants()) {
                ((u)object0).resumeRequests();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public u setDefaultRequestOptions(i i0) {
        __monitor_enter(this);
        try {
            this.a(i0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this;
    }

    public void setPauseAllRequestsOnTrimMemoryModerate(boolean z) {
        this.l = z;
    }

    @Override
    public String toString() {
        __monitor_enter(this);
        __monitor_exit(this);
        return super.toString() + "{tracker=" + this.e + ", treeNode=" + this.f + "}";
    }
}

