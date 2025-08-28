package com.kakao.kandinsky.core.filter.egl;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.kakao.kandinsky.utils.Logger;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0000\u0018\u0000 =2\u00020\u0001:\u0001=B\u001D\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007J=\u0010\u000B\u001A\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\b\u0010\u0003\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ!\u0010\r\u001A\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\u000FH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001A\u00020\u0011\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001A\u00020\u00112\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001B\u001A\u00020\u00162\u0006\u0010\u001A\u001A\u00020\u0001\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u001D\u0010\u001F\u001A\u00020\u00162\u0006\u0010\u001D\u001A\u00020\u00042\u0006\u0010\u001E\u001A\u00020\u0004\u00A2\u0006\u0004\b\u001F\u0010 J\u0017\u0010!\u001A\u00020\u00112\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\u0004\b!\u0010\u0019J!\u0010!\u001A\u00020\u00112\b\u0010\"\u001A\u0004\u0018\u00010\u00162\b\u0010#\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\u0004\b!\u0010$J\r\u0010%\u001A\u00020\u0011\u00A2\u0006\u0004\b%\u0010\u0015J\u0017\u0010\'\u001A\u00020&2\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\u0004\b\'\u0010(J\u001F\u0010+\u001A\u00020\u00112\b\u0010\u0017\u001A\u0004\u0018\u00010\u00162\u0006\u0010*\u001A\u00020)\u00A2\u0006\u0004\b+\u0010,J\u0017\u0010-\u001A\u00020&2\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\u0004\b-\u0010(J\u001F\u0010/\u001A\u00020\u00042\b\u0010\u0017\u001A\u0004\u0018\u00010\u00162\u0006\u0010.\u001A\u00020\u0004\u00A2\u0006\u0004\b/\u00100J\u0015\u00101\u001A\u00020\u000F2\u0006\u0010.\u001A\u00020\u0004\u00A2\u0006\u0004\b1\u00102R\u001E\u00105\u001A\n 4*\u0004\u0018\u000103038\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b5\u00106R\u001E\u00107\u001A\n 4*\u0004\u0018\u00010\u00020\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001A\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b;\u0010<\u00A8\u0006>"}, d2 = {"Lcom/kakao/kandinsky/core/filter/egl/EglCore;", "", "Landroid/opengl/EGLContext;", "sharedContext", "", "flags", "<init>", "(Landroid/opengl/EGLContext;I)V", "version", "Lkotlin/Triple;", "Landroid/opengl/EGLConfig;", "getConfigAndContext", "(Landroid/opengl/EGLContext;II)Lkotlin/Triple;", "getConfig", "(II)Landroid/opengl/EGLConfig;", "", "msg", "Lkotlin/L;", "checkEglError", "(Ljava/lang/String;)V", "release", "()V", "Landroid/opengl/EGLSurface;", "eglSurface", "releaseSurface", "(Landroid/opengl/EGLSurface;)V", "surface", "createWindowSurface", "(Ljava/lang/Object;)Landroid/opengl/EGLSurface;", "width", "height", "createOffscreenSurface", "(II)Landroid/opengl/EGLSurface;", "makeCurrent", "drawSurface", "readSurface", "(Landroid/opengl/EGLSurface;Landroid/opengl/EGLSurface;)V", "makeNothingCurrent", "", "swapBuffers", "(Landroid/opengl/EGLSurface;)Z", "", "time", "setPresentationTime", "(Landroid/opengl/EGLSurface;J)V", "isCurrent", "what", "querySurface", "(Landroid/opengl/EGLSurface;I)I", "queryString", "(I)Ljava/lang/String;", "Landroid/opengl/EGLDisplay;", "kotlin.jvm.PlatformType", "eglDisplay", "Landroid/opengl/EGLDisplay;", "eglContext", "Landroid/opengl/EGLContext;", "eglConfig", "Landroid/opengl/EGLConfig;", "glVersion", "I", "Companion", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EglCore {
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001A\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000BR\u0014\u0010\f\u001A\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000BR\u0014\u0010\r\u001A\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000B¨\u0006\u000E"}, d2 = {"Lcom/kakao/kandinsky/core/filter/egl/EglCore$Companion;", "", "<init>", "()V", "", "msg", "Lkotlin/L;", "logCurrent", "(Ljava/lang/String;)V", "", "EGL_RECORDABLE_ANDROID", "I", "FLAG_RECORDABLE", "FLAG_TRY_GLES3", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final void logCurrent(String s) {
            A.checkNotNullParameter(s, "msg");
            EGLDisplay eGLDisplay0 = EGL14.eglGetCurrentDisplay();
            EGLContext eGLContext0 = EGL14.eglGetCurrentContext();
            EGLSurface eGLSurface0 = EGL14.eglGetCurrentSurface(0x3059);
            Logger.INSTANCE.log("Current EGL (" + s + "): display=" + eGLDisplay0 + ", context=" + eGLContext0 + ", surface=" + eGLSurface0);
        }
    }

    public static final Companion Companion = null;
    private static final int EGL_RECORDABLE_ANDROID = 12610;
    public static final int FLAG_RECORDABLE = 1;
    public static final int FLAG_TRY_GLES3 = 2;
    private EGLConfig eglConfig;
    private EGLContext eglContext;
    private EGLDisplay eglDisplay;
    private final int glVersion;

    static {
        EglCore.Companion = new Companion(null);
    }

    public EglCore() {
        this(null, 0, 3, null);
    }

    public EglCore(EGLContext eGLContext0, int v) {
        super();
        this.eglDisplay = EGL14.EGL_NO_DISPLAY;
        this.eglContext = EGL14.EGL_NO_CONTEXT;
        EGLDisplay eGLDisplay0 = EGL14.eglGetDisplay(0);
        this.eglDisplay = eGLDisplay0;
        if(A.areEqual(eGLDisplay0, EGL14.EGL_NO_DISPLAY)) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        Triple triple0 = null;
        int[] arr_v = new int[2];
        if(!EGL14.eglInitialize(this.eglDisplay, arr_v, 0, arr_v, 1)) {
            throw new RuntimeException("unable to initialize EGL14");
        }
        for(Object object0: h0.listOfNotNull(new Integer[]{((v & 2) == 0 ? null : 3), 2})) {
            Triple triple1 = this.getConfigAndContext(eGLContext0, v, ((Number)object0).intValue());
            if(triple1 != null) {
                triple0 = triple1;
                break;
            }
            if(false) {
                break;
            }
        }
        if(triple0 == null) {
            throw new RuntimeException("EGLContext create fail");
        }
        EGLContext eGLContext1 = (EGLContext)triple0.component2();
        this.eglContext = eGLContext1;
        this.eglConfig = (EGLConfig)triple0.component1();
        this.glVersion = ((Number)triple0.component3()).intValue();
        int[] arr_v1 = new int[1];
        EGL14.eglQueryContext(this.eglDisplay, eGLContext1, 0x3098, arr_v1, 0);
        Logger.INSTANCE.log("EGLContext created, client version " + arr_v1[0]);
    }

    public EglCore(EGLContext eGLContext0, int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            eGLContext0 = EGL14.EGL_NO_CONTEXT;
        }
        if((v1 & 2) != 0) {
            v = 0;
        }
        this(eGLContext0, v);
    }

    private final void checkEglError(String s) {
        int v = EGL14.eglGetError();
        if(v != 0x3000) {
            throw new RuntimeException(s + ": EGL error: 0x" + Integer.toHexString(v));
        }
    }

    public final EGLSurface createOffscreenSurface(int v, int v1) {
        EGLSurface eGLSurface0 = EGL14.eglCreatePbufferSurface(this.eglDisplay, this.eglConfig, new int[]{0x3057, v, 0x3056, v1, 0x3038}, 0);
        this.checkEglError("eglCreatePbufferSurface");
        if(eGLSurface0 == null) {
            throw new RuntimeException("surface was null");
        }
        return eGLSurface0;
    }

    public final EGLSurface createWindowSurface(Object object0) {
        A.checkNotNullParameter(object0, "surface");
        if(!(object0 instanceof Surface) && !(object0 instanceof SurfaceTexture)) {
            throw new RuntimeException("invalid surface: " + object0);
        }
        EGLSurface eGLSurface0 = EGL14.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, object0, new int[]{0x3038}, 0);
        this.checkEglError("eglCreateWindowSurface");
        if(eGLSurface0 == null) {
            throw new RuntimeException("surface was null");
        }
        return eGLSurface0;
    }

    private final EGLConfig getConfig(int v, int v1) {
        int[] arr_v = {0x3024, 8, 0x3023, 8, 0x3022, 8, 0x3021, 8, 0x3040, (v1 < 3 ? 4 : 68), 0x3038, 0, 0x3038};
        if((v & 1) != 0) {
            arr_v[10] = 12610;
            arr_v[11] = 1;
        }
        EGLConfig[] arr_eGLConfig = new EGLConfig[1];
        if(!EGL14.eglChooseConfig(this.eglDisplay, arr_v, 0, arr_eGLConfig, 0, 1, new int[1], 0)) {
            Logger.INSTANCE.log("unable to find RGB8888 / " + v1 + " EGLConfig");
            return null;
        }
        return (EGLConfig)b0.first(arr_eGLConfig);
    }

    private final Triple getConfigAndContext(EGLContext eGLContext0, int v, int v1) {
        EGLConfig eGLConfig0 = this.getConfig(v, v1);
        if(eGLConfig0 == null) {
            return null;
        }
        EGLContext eGLContext1 = EGL14.eglCreateContext(this.eglDisplay, eGLConfig0, eGLContext0, new int[]{0x3098, v1, 0x3038}, 0);
        int v2 = EGL14.eglGetError();
        if(v2 == 0x3000) {
            return new Triple(eGLConfig0, eGLContext1, v1);
        }
        Logger.INSTANCE.error("eglCreateContext: EGL error: 0x" + Integer.toHexString(v2));
        return null;
    }

    // 去混淆评级： 低(20)
    public final boolean isCurrent(EGLSurface eGLSurface0) {
        return A.areEqual(this.eglContext, EGL14.eglGetCurrentContext()) && A.areEqual(eGLSurface0, EGL14.eglGetCurrentSurface(0x3059));
    }

    public final void makeCurrent(EGLSurface eGLSurface0) {
        if(A.areEqual(this.eglDisplay, EGL14.EGL_NO_DISPLAY)) {
            Logger.INSTANCE.log("NOTE: makeCurrent w/o display");
        }
        if(EGL14.eglMakeCurrent(this.eglDisplay, eGLSurface0, eGLSurface0, this.eglContext)) {
            return;
        }
        this.checkEglError("make current");
        throw new RuntimeException("eglMakeCurrent failed");
    }

    public final void makeCurrent(EGLSurface eGLSurface0, EGLSurface eGLSurface1) {
        if(A.areEqual(this.eglDisplay, EGL14.EGL_NO_DISPLAY)) {
            Logger.INSTANCE.log("NOTE: makeCurrent w/o display");
        }
        if(!EGL14.eglMakeCurrent(this.eglDisplay, eGLSurface0, eGLSurface1, this.eglContext)) {
            throw new RuntimeException("eglMakeCurrent(draw,read) failed");
        }
    }

    public final void makeNothingCurrent() {
        if(!EGL14.eglMakeCurrent(this.eglDisplay, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    public final String queryString(int v) {
        String s = EGL14.eglQueryString(this.eglDisplay, v);
        A.checkNotNullExpressionValue(s, "eglQueryString(...)");
        return s;
    }

    public final int querySurface(EGLSurface eGLSurface0, int v) {
        int[] arr_v = new int[1];
        EGL14.eglQuerySurface(this.eglDisplay, eGLSurface0, v, arr_v, 0);
        return b0.first(arr_v);
    }

    public final void release() {
        if(!A.areEqual(this.eglDisplay, EGL14.EGL_NO_DISPLAY)) {
            EGL14.eglMakeCurrent(this.eglDisplay, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext(this.eglDisplay, this.eglContext);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.eglDisplay);
        }
        this.eglDisplay = EGL14.EGL_NO_DISPLAY;
        this.eglContext = EGL14.EGL_NO_CONTEXT;
        this.eglConfig = null;
    }

    public final void releaseSurface(EGLSurface eGLSurface0) {
        EGL14.eglDestroySurface(this.eglDisplay, eGLSurface0);
    }

    public final void setPresentationTime(EGLSurface eGLSurface0, long v) {
        EGLExt.eglPresentationTimeANDROID(this.eglDisplay, eGLSurface0, v);
    }

    public final boolean swapBuffers(EGLSurface eGLSurface0) {
        return EGL14.eglSwapBuffers(this.eglDisplay, eGLSurface0);
    }
}

