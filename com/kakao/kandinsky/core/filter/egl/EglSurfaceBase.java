package com.kakao.kandinsky.core.filter.egl;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import com.kakao.kandinsky.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b \u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001A\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000B\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\u0000¢\u0006\u0004\b\u000B\u0010\fJ\r\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u000E\u0010\u000FJ\u0015\u0010\u0012\u001A\u00020\u00062\u0006\u0010\u0011\u001A\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001A\u0010\u0003\u001A\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001A\u0004\u0018\u00010\u00178\u0004@\u0004X\u0084\u000E¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR\u0014\u0010!\u001A\u00020\u001E8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u001F\u0010 R\u0014\u0010#\u001A\u00020\u001E8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\"\u0010 R\u0011\u0010$\u001A\u00020\r8F¢\u0006\u0006\u001A\u0004\b$\u0010\u000FR\u0011\u0010%\u001A\u00020\r8F¢\u0006\u0006\u001A\u0004\b%\u0010\u000F¨\u0006&"}, d2 = {"Lcom/kakao/kandinsky/core/filter/egl/EglSurfaceBase;", "", "Lcom/kakao/kandinsky/core/filter/egl/EglCore;", "eglCore", "<init>", "(Lcom/kakao/kandinsky/core/filter/egl/EglCore;)V", "Lkotlin/L;", "release", "()V", "makeCurrent", "readSurface", "makeCurrentReadFrom", "(Lcom/kakao/kandinsky/core/filter/egl/EglSurfaceBase;)V", "", "swapBuffers", "()Z", "", "nsecs", "setPresentationTime", "(J)V", "Lcom/kakao/kandinsky/core/filter/egl/EglCore;", "getEglCore", "()Lcom/kakao/kandinsky/core/filter/egl/EglCore;", "Landroid/opengl/EGLSurface;", "eglSurface", "Landroid/opengl/EGLSurface;", "getEglSurface", "()Landroid/opengl/EGLSurface;", "setEglSurface", "(Landroid/opengl/EGLSurface;)V", "", "getWidth", "()I", "width", "getHeight", "height", "isReleased", "isCurrent", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class EglSurfaceBase {
    private final EglCore eglCore;
    private EGLSurface eglSurface;

    public EglSurfaceBase(EglCore eglCore0) {
        A.checkNotNullParameter(eglCore0, "eglCore");
        super();
        this.eglCore = eglCore0;
        this.eglSurface = EGL14.EGL_NO_SURFACE;
    }

    public final EglCore getEglCore() {
        return this.eglCore;
    }

    public final EGLSurface getEglSurface() {
        return this.eglSurface;
    }

    public abstract int getHeight();

    public abstract int getWidth();

    // 去混淆评级： 低(20)
    public final boolean isCurrent() {
        return !this.isReleased() && this.eglCore.isCurrent(this.eglSurface);
    }

    public final boolean isReleased() {
        return A.areEqual(this.eglSurface, EGL14.EGL_NO_SURFACE);
    }

    public final void makeCurrent() {
        this.eglCore.makeCurrent(this.eglSurface);
    }

    public final void makeCurrentReadFrom(EglSurfaceBase eglSurfaceBase0) {
        A.checkNotNullParameter(eglSurfaceBase0, "readSurface");
        this.eglCore.makeCurrent(this.eglSurface, eglSurfaceBase0.eglSurface);
    }

    public void release() {
        this.eglCore.releaseSurface(this.eglSurface);
        this.eglSurface = EGL14.EGL_NO_SURFACE;
    }

    public final void setEglSurface(EGLSurface eGLSurface0) {
        this.eglSurface = eGLSurface0;
    }

    public final void setPresentationTime(long v) {
        this.eglCore.setPresentationTime(this.eglSurface, v);
    }

    public final boolean swapBuffers() {
        boolean z = this.eglCore.swapBuffers(this.eglSurface);
        if(!z) {
            Logger.INSTANCE.log("WARNING: swapBuffers() failed");
        }
        return z;
    }
}

