package androidx.compose.foundation;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView.SurfaceTextureListener;
import g0.A;
import kotlinx.coroutines.V;

public final class b extends BaseAndroidExternalSurfaceState implements TextureView.SurfaceTextureListener {
    public long g;
    public final Matrix h;
    public Surface i;

    public b(V v0) {
        super(v0);
        this.g = A.Companion.getZero-YbymL2g();
        this.h = new Matrix();
    }

    public final Matrix getMatrix() {
        return this.h;
    }

    public final long getSurfaceSize-YbymL2g() {
        return this.g;
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
        if(!A.equals-impl0(this.g, A.Companion.getZero-YbymL2g())) {
            v = A.getWidth-impl(this.g);
            v1 = A.getHeight-impl(this.g);
            surfaceTexture0.setDefaultBufferSize(v, v1);
        }
        Surface surface0 = new Surface(surfaceTexture0);
        this.i = surface0;
        this.dispatchSurfaceCreated(surface0, v, v1);
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
        Surface surface0 = this.i;
        kotlin.jvm.internal.A.checkNotNull(surface0);
        this.dispatchSurfaceDestroyed(surface0);
        this.i = null;
        return true;
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
        if(!A.equals-impl0(this.g, A.Companion.getZero-YbymL2g())) {
            v = A.getWidth-impl(this.g);
            v1 = A.getHeight-impl(this.g);
            surfaceTexture0.setDefaultBufferSize(v, v1);
        }
        Surface surface0 = this.i;
        kotlin.jvm.internal.A.checkNotNull(surface0);
        this.dispatchSurfaceChanged(surface0, v, v1);
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
    }

    public final void setSurfaceSize-ozmzZPI(long v) {
        this.g = v;
    }
}

