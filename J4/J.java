package j4;

import android.graphics.SurfaceTexture.OnFrameAvailableListener;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import com.google.android.exoplayer2.util.EGLSurfaceTexture.GlException;

public final class j implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    public static final int SECURE_MODE_NONE = 0;
    public static final int SECURE_MODE_PROTECTED_PBUFFER = 2;
    public static final int SECURE_MODE_SURFACELESS_CONTEXT = 1;
    public final Handler b;
    public final int[] c;
    public EGLDisplay d;
    public EGLContext e;
    public EGLSurface f;
    public SurfaceTexture g;
    public static final int[] h;

    static {
        j.h = new int[]{0x3040, 4, 0x3024, 8, 0x3023, 8, 0x3022, 8, 0x3021, 8, 0x3025, 0, 0x3027, 0x3038, 0x3033, 4, 0x3038};
    }

    public j(Handler handler0) {
        this(handler0, null);
    }

    public j(Handler handler0, i i0) {
        super();
        this.b = handler0;
        this.c = new int[1];
    }

    public SurfaceTexture getSurfaceTexture() {
        return (SurfaceTexture)a.checkNotNull(this.g);
    }

    public void init(int v) {
        EGLSurface eGLSurface0;
        EGLDisplay eGLDisplay0 = EGL14.eglGetDisplay(0);
        if(eGLDisplay0 == null) {
            throw new EGLSurfaceTexture.GlException("eglGetDisplay failed", null);
        }
        int[] arr_v = new int[2];
        if(!EGL14.eglInitialize(eGLDisplay0, arr_v, 0, arr_v, 1)) {
            throw new EGLSurfaceTexture.GlException("eglInitialize failed", null);
        }
        this.d = eGLDisplay0;
        EGLConfig[] arr_eGLConfig = new EGLConfig[1];
        int[] arr_v1 = new int[1];
        boolean z = EGL14.eglChooseConfig(eGLDisplay0, j.h, 0, arr_eGLConfig, 0, 1, arr_v1, 0);
        if(z && arr_v1[0] > 0) {
            EGLConfig eGLConfig0 = arr_eGLConfig[0];
            if(eGLConfig0 != null) {
                EGLContext eGLContext0 = EGL14.eglCreateContext(this.d, eGLConfig0, EGL14.EGL_NO_CONTEXT, (v == 0 ? new int[]{0x3098, 2, 0x3038} : new int[]{0x3098, 2, 0x32C0, 1, 0x3038}), 0);
                if(eGLContext0 == null) {
                    throw new EGLSurfaceTexture.GlException("eglCreateContext failed", null);
                }
                this.e = eGLContext0;
                EGLDisplay eGLDisplay1 = this.d;
                if(v == 1) {
                    eGLSurface0 = EGL14.EGL_NO_SURFACE;
                }
                else {
                    eGLSurface0 = EGL14.eglCreatePbufferSurface(eGLDisplay1, eGLConfig0, (v == 2 ? new int[]{0x3057, 1, 0x3056, 1, 0x32C0, 1, 0x3038} : new int[]{0x3057, 1, 0x3056, 1, 0x3038}), 0);
                    if(eGLSurface0 == null) {
                        throw new EGLSurfaceTexture.GlException("eglCreatePbufferSurface failed", null);
                    }
                }
                if(!EGL14.eglMakeCurrent(eGLDisplay1, eGLSurface0, eGLSurface0, eGLContext0)) {
                    throw new EGLSurfaceTexture.GlException("eglMakeCurrent failed", null);
                }
                this.f = eGLSurface0;
                GLES20.glGenTextures(1, this.c, 0);
                t.checkGlError();
                SurfaceTexture surfaceTexture0 = new SurfaceTexture(this.c[0]);
                this.g = surfaceTexture0;
                surfaceTexture0.setOnFrameAvailableListener(this);
                return;
            }
        }
        throw new EGLSurfaceTexture.GlException(Y.formatInvariant("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", new Object[]{Boolean.valueOf(z), ((int)arr_v1[0]), arr_eGLConfig[0]}), null);
    }

    @Override  // android.graphics.SurfaceTexture$OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture0) {
        this.b.post(this);
    }

    public void release() {
        this.b.removeCallbacks(this);
        SurfaceTexture surfaceTexture0 = this.g;
        if(surfaceTexture0 != null) {
            try {
                surfaceTexture0.release();
                GLES20.glDeleteTextures(1, this.c, 0);
            }
            catch(Throwable throwable0) {
                if(this.d != null && !this.d.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGL14.eglMakeCurrent(this.d, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
                }
                if(this.f != null && !this.f.equals(EGL14.EGL_NO_SURFACE)) {
                    EGL14.eglDestroySurface(this.d, this.f);
                }
                EGLContext eGLContext0 = this.e;
                if(eGLContext0 != null) {
                    EGL14.eglDestroyContext(this.d, eGLContext0);
                }
                if(Y.SDK_INT >= 19) {
                    EGL14.eglReleaseThread();
                }
                if(this.d != null && !this.d.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGL14.eglTerminate(this.d);
                }
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                throw throwable0;
            }
        }
        if(this.d != null && !this.d.equals(EGL14.EGL_NO_DISPLAY)) {
            EGL14.eglMakeCurrent(this.d, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
        }
        if(this.f != null && !this.f.equals(EGL14.EGL_NO_SURFACE)) {
            EGL14.eglDestroySurface(this.d, this.f);
        }
        EGLContext eGLContext1 = this.e;
        if(eGLContext1 != null) {
            EGL14.eglDestroyContext(this.d, eGLContext1);
        }
        if(Y.SDK_INT >= 19) {
            EGL14.eglReleaseThread();
        }
        if(this.d != null && !this.d.equals(EGL14.EGL_NO_DISPLAY)) {
            EGL14.eglTerminate(this.d);
        }
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
    }

    @Override
    public void run() {
        SurfaceTexture surfaceTexture0 = this.g;
        if(surfaceTexture0 != null) {
            try {
                surfaceTexture0.updateTexImage();
            }
            catch(RuntimeException unused_ex) {
            }
        }
    }
}

