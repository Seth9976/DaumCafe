package androidx.compose.ui.graphics;

import P.b;
import android.content.Context;
import android.os.Build.VERSION;
import android.view.ViewGroup;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.k;
import androidx.compose.ui.graphics.layer.n;
import androidx.compose.ui.graphics.layer.q;

public final class j implements u0 {
    public static final h Companion = null;
    public final ViewGroup a;
    public final Object b;
    public b c;
    public boolean d;
    public boolean e;
    public static final boolean enableLayerPersistence = false;
    public static boolean f;

    static {
        j.Companion = new h(null);
        j.f = true;
    }

    public j(ViewGroup viewGroup0) {
        super();
        this.a = viewGroup0;
        this.b = new Object();
    }

    public static final q access$getLayerManager$p(j j0) {
        j0.getClass();
        return null;
    }

    public static final ViewGroup access$getOwnerView$p(j j0) {
        return j0.a;
    }

    public static final boolean access$getPredrawListenerRegistered$p(j j0) {
        return j0.e;
    }

    public static final boolean access$isRenderNodeCompatible$cp() {
        return j.f;
    }

    public static final void access$registerComponentCallback(j j0, Context context0) {
        if(!j0.d) {
            context0.getApplicationContext().registerComponentCallbacks(null);
            j0.d = true;
        }
    }

    public static final void access$setPredrawListenerRegistered$p(j j0, boolean z) {
        j0.e = z;
    }

    public static final void access$setRenderNodeCompatible$cp(boolean z) {
        j.f = z;
    }

    public static final void access$unregisterComponentCallback(j j0, Context context0) {
        if(j0.d) {
            context0.getApplicationContext().unregisterComponentCallbacks(null);
            j0.d = false;
        }
    }

    @Override  // androidx.compose.ui.graphics.u0
    public GraphicsLayer createGraphicsLayer() {
        GraphicsLayer graphicsLayer0;
        b b5;
        b b2;
        k k0;
        long v1;
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            int v = Build.VERSION.SDK_INT;
            v1 = v < 29 ? -1L : i.getUniqueDrawingId(this.a);
            if(v >= 29) {
                k0 = new k(v1, null, null, 6, null);
            }
            else {
                if(!j.f) {
                    ViewGroup viewGroup0 = this.a;
                    b b0 = this.c;
                    if(b0 == null) {
                        b b1 = new b(viewGroup0.getContext());
                        viewGroup0.addView(b1);
                        this.c = b1;
                        b2 = b1;
                    }
                    else {
                        b2 = b0;
                    }
                    k0 = new n(b2, v1, null, null, 12, null);
                    graphicsLayer0 = new GraphicsLayer(k0, null);
                    goto label_37;
                }
                k0 = new androidx.compose.ui.graphics.layer.i(this.a, v1, null, null, 12, null);
                graphicsLayer0 = new GraphicsLayer(k0, null);
                goto label_37;
            }
            graphicsLayer0 = new GraphicsLayer(k0, null);
            goto label_37;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        try {
            k0 = new androidx.compose.ui.graphics.layer.i(this.a, v1, null, null, 12, null);
            graphicsLayer0 = new GraphicsLayer(k0, null);
        }
        catch(Throwable unused_ex) {
            try {
                j.f = false;
                ViewGroup viewGroup1 = this.a;
                b b3 = this.c;
                if(b3 == null) {
                    b b4 = new b(viewGroup1.getContext());
                    viewGroup1.addView(b4);
                    this.c = b4;
                    b5 = b4;
                }
                else {
                    b5 = b3;
                }
                k0 = new n(b5, v1, null, null, 12, null);
                graphicsLayer0 = new GraphicsLayer(k0, null);
                goto label_37;
            }
            catch(Throwable throwable0) {
            }
            __monitor_exit(object0);
            throw throwable0;
        }
    label_37:
        __monitor_exit(object0);
        return graphicsLayer0;
    }

    public final boolean isLayerManagerInitialized() {
        return false;
    }

    @Override  // androidx.compose.ui.graphics.u0
    public void releaseGraphicsLayer(GraphicsLayer graphicsLayer0) {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            graphicsLayer0.release$ui_graphics_release();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

