package com.kakao.kandinsky.core.filter.gl;

import android.graphics.SurfaceTexture;
import com.kakao.kandinsky.core.filter.egl.EglCore;
import com.kakao.kandinsky.core.filter.egl.EglOffScreenSurface;
import com.kakao.kandinsky.core.filter.egl.EglSurfaceBase;
import com.kakao.kandinsky.core.filter.egl.EglWindowSurface;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000E\u001A\u00020\u000B¢\u0006\u0004\b\u000E\u0010\u0003J\r\u0010\u000F\u001A\u00020\u000B¢\u0006\u0004\b\u000F\u0010\u0003J\r\u0010\u0010\u001A\u00020\u000B¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001A\u00020\u000B¢\u0006\u0004\b\u0011\u0010\u0003R\u0014\u0010\u0013\u001A\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001A\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/GLContext;", "", "<init>", "()V", "Landroid/graphics/SurfaceTexture;", "surface", "Lcom/kakao/kandinsky/core/filter/egl/EglSurfaceBase;", "createWindowSurface", "(Landroid/graphics/SurfaceTexture;)Lcom/kakao/kandinsky/core/filter/egl/EglSurfaceBase;", "createOffscreenSurface", "()Lcom/kakao/kandinsky/core/filter/egl/EglSurfaceBase;", "Lkotlin/L;", "setCurrentSurface", "(Landroid/graphics/SurfaceTexture;)V", "resetCurrentSurface", "makeCurrent", "swapBuffer", "delete", "Lcom/kakao/kandinsky/core/filter/egl/EglCore;", "eglCore", "Lcom/kakao/kandinsky/core/filter/egl/EglCore;", "defaultSurface", "Lcom/kakao/kandinsky/core/filter/egl/EglSurfaceBase;", "currentSurface", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GLContext {
    private EglSurfaceBase currentSurface;
    private final EglSurfaceBase defaultSurface;
    private final EglCore eglCore;

    public GLContext() {
        super();
        this.eglCore = new EglCore(null, 0, 3, null);
        EglSurfaceBase eglSurfaceBase0 = this.createOffscreenSurface();
        this.defaultSurface = eglSurfaceBase0;
        this.currentSurface = eglSurfaceBase0;
    }

    private final EglSurfaceBase createOffscreenSurface() {
        return new EglOffScreenSurface(this.eglCore, 1, 1);
    }

    private final EglSurfaceBase createWindowSurface(SurfaceTexture surfaceTexture0) {
        return new EglWindowSurface(this.eglCore, surfaceTexture0);
    }

    public final void delete() {
        this.eglCore.makeNothingCurrent();
        this.defaultSurface.release();
        if(!A.areEqual(this.defaultSurface, this.currentSurface)) {
            this.currentSurface.release();
        }
        this.eglCore.release();
    }

    public final void makeCurrent() {
        if(!this.currentSurface.isCurrent()) {
            this.currentSurface.makeCurrent();
        }
    }

    public final void resetCurrentSurface() {
        this.currentSurface = this.defaultSurface;
    }

    public final void setCurrentSurface(SurfaceTexture surfaceTexture0) {
        A.checkNotNullParameter(surfaceTexture0, "surface");
        this.currentSurface = this.createWindowSurface(surfaceTexture0);
    }

    public final void swapBuffer() {
        this.currentSurface.swapBuffers();
    }
}

