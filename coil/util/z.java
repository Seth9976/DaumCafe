package coil.util;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import coil.RealImageLoader;
import coil.network.d;
import coil.network.e;
import coil.network.f;
import coil.network.g;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;

public final class z implements ComponentCallbacks2, e {
    public static final y Companion;
    public final Context b;
    public final WeakReference c;
    public final f d;
    public volatile boolean e;
    public final AtomicBoolean f;

    static {
        z.Companion = new y(null);
    }

    public z(RealImageLoader realImageLoader0, Context context0, boolean z) {
        super();
        this.b = context0;
        this.c = new WeakReference(realImageLoader0);
        f f0 = z ? g.NetworkObserver(context0, this, null) : new d();
        this.d = f0;
        this.e = f0.isOnline();
        this.f = new AtomicBoolean(false);
    }

    public final WeakReference getImageLoader$coil_base_release() {
        return this.c;
    }

    public static void getImageLoader$coil_base_release$annotations() {
    }

    public final boolean isOnline() {
        return this.e;
    }

    public final boolean isShutdown() {
        return this.f.get();
    }

    @Override  // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration0) {
        if(((RealImageLoader)this.c.get()) == null) {
            this.shutdown();
        }
    }

    @Override  // coil.network.e
    public void onConnectivityChange(boolean z) {
        L l0;
        if(((RealImageLoader)this.c.get()) == null) {
            l0 = null;
        }
        else {
            this.e = z;
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            this.shutdown();
        }
    }

    @Override  // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.onTrimMemory(80);
    }

    @Override  // android.content.ComponentCallbacks2
    public void onTrimMemory(int v) {
        L l0;
        RealImageLoader realImageLoader0 = (RealImageLoader)this.c.get();
        if(realImageLoader0 == null) {
            l0 = null;
        }
        else {
            realImageLoader0.onTrimMemory$coil_base_release(v);
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            this.shutdown();
        }
    }

    public final void register() {
        this.b.registerComponentCallbacks(this);
    }

    public final void shutdown() {
        if(this.f.getAndSet(true)) {
            return;
        }
        this.b.unregisterComponentCallbacks(this);
        this.d.shutdown();
    }
}

