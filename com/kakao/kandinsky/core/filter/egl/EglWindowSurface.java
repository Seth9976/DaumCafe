package com.kakao.kandinsky.core.filter.egl;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH\u0016¢\u0006\u0004\b\u000E\u0010\u000FR\u0018\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\u0015\u001A\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001A\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/kakao/kandinsky/core/filter/egl/EglWindowSurface;", "Lcom/kakao/kandinsky/core/filter/egl/EglSurfaceBase;", "Lcom/kakao/kandinsky/core/filter/egl/EglCore;", "eglCore", "Landroid/view/Surface;", "surface", "", "releaseSurface", "<init>", "(Lcom/kakao/kandinsky/core/filter/egl/EglCore;Landroid/view/Surface;Z)V", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "(Lcom/kakao/kandinsky/core/filter/egl/EglCore;Landroid/graphics/SurfaceTexture;)V", "Lkotlin/L;", "release", "()V", "Landroid/view/Surface;", "Z", "", "getWidth", "()I", "width", "getHeight", "height", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EglWindowSurface extends EglSurfaceBase {
    private final boolean releaseSurface;
    private Surface surface;

    public EglWindowSurface(EglCore eglCore0, SurfaceTexture surfaceTexture0) {
        A.checkNotNullParameter(eglCore0, "eglCore");
        A.checkNotNullParameter(surfaceTexture0, "surfaceTexture");
        super(eglCore0);
        this.setEglSurface(eglCore0.createWindowSurface(surfaceTexture0));
        this.releaseSurface = false;
    }

    public EglWindowSurface(EglCore eglCore0, Surface surface0, boolean z) {
        A.checkNotNullParameter(eglCore0, "eglCore");
        A.checkNotNullParameter(surface0, "surface");
        super(eglCore0);
        this.setEglSurface(eglCore0.createWindowSurface(surface0));
        this.surface = surface0;
        this.releaseSurface = z;
    }

    @Override  // com.kakao.kandinsky.core.filter.egl.EglSurfaceBase
    public int getHeight() {
        return this.getEglCore().querySurface(this.getEglSurface(), 0x3056);
    }

    @Override  // com.kakao.kandinsky.core.filter.egl.EglSurfaceBase
    public int getWidth() {
        return this.getEglCore().querySurface(this.getEglSurface(), 0x3057);
    }

    @Override  // com.kakao.kandinsky.core.filter.egl.EglSurfaceBase
    public void release() {
        super.release();
        if(this.releaseSurface) {
            Surface surface0 = this.surface;
            if(surface0 != null) {
                surface0.release();
            }
        }
        this.surface = null;
    }
}

