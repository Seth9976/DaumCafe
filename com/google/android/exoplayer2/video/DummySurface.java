package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import j4.Y;
import j4.a;
import j4.t;
import k4.d;

@TargetApi(17)
public final class DummySurface extends Surface {
    public final d b;
    public boolean c;
    public static int d;
    public static boolean e;
    public final boolean secure;

    public DummySurface(d d0, SurfaceTexture surfaceTexture0, boolean z) {
        super(surfaceTexture0);
        this.b = d0;
        this.secure = z;
    }

    public static boolean isSecureSupported(Context context0) {
        int v;
        boolean z = false;
        Class class0 = DummySurface.class;
        __monitor_enter(class0);
        try {
            if(!DummySurface.e) {
                if(!t.isProtectedContentExtensionSupported(context0)) {
                    v = 0;
                }
                else if(t.isSurfacelessContextExtensionSupported()) {
                    v = 1;
                }
                else {
                    v = 2;
                }
                DummySurface.d = v;
                DummySurface.e = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        if(DummySurface.d != 0) {
            z = true;
        }
        __monitor_exit(class0);
        return z;
    }

    public static DummySurface newInstanceV17(Context context0, boolean z) {
        int v = 0;
        if(Y.SDK_INT < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
        a.checkState(!z || DummySurface.isSecureSupported(context0));
        d d0 = new d();
        if(z) {
            v = DummySurface.d;
        }
        return d0.init(v);
    }

    @Override  // android.view.Surface
    public void release() {
        super.release();
        d d0 = this.b;
        __monitor_enter(d0);
        try {
            if(!this.c) {
                this.b.release();
                this.c = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(d0);
            throw throwable0;
        }
        __monitor_exit(d0);
    }
}

