package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceHolder;
import kotlinx.coroutines.V;

public final class d extends BaseAndroidExternalSurfaceState implements SurfaceHolder.Callback {
    public int g;
    public int h;

    public d(V v0) {
        super(v0);
        this.g = -1;
        this.h = -1;
    }

    public final int getLastHeight() {
        return this.h;
    }

    public final int getLastWidth() {
        return this.g;
    }

    public final void setLastHeight(int v) {
        this.h = v;
    }

    public final void setLastWidth(int v) {
        this.g = v;
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
        if(this.g != v1 || this.h != v2) {
            this.g = v1;
            this.h = v2;
            this.dispatchSurfaceChanged(surfaceHolder0.getSurface(), v1, v2);
        }
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder0) {
        Rect rect0 = surfaceHolder0.getSurfaceFrame();
        this.g = rect0.width();
        this.h = rect0.height();
        this.dispatchSurfaceCreated(surfaceHolder0.getSurface(), this.g, this.h);
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
        this.dispatchSurfaceDestroyed(surfaceHolder0.getSurface());
    }
}

