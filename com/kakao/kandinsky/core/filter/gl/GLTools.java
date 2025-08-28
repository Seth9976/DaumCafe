package com.kakao.kandinsky.core.filter.gl;

import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.compose.ui.contentcapture.a;
import com.kakao.kandinsky.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001A\u00020\t2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\b\u0010\b\u001A\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\u000E\u001A\u00020\u00062\u0006\u0010\r\u001A\u00020\fH\u0002¢\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u0010\u001A\u00020\u00062\u0006\u0010\r\u001A\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000FJ#\u0010\u0012\u001A\u00020\u00042\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001A\u00020\u00042\b\u0010\u0011\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/GLTools;", "", "<init>", "()V", "", "throwFatal", "", "glErrorMessage", "userMessage", "Lkotlin/L;", "logError", "(ZLjava/lang/String;Ljava/lang/String;)V", "", "error", "getGLFramebufferErrorString", "(I)Ljava/lang/String;", "getGLErrorString", "message", "checkGLError", "(Ljava/lang/String;Z)Z", "checkGLFramebufferError", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GLTools {
    public static final GLTools INSTANCE;

    static {
        GLTools.INSTANCE = new GLTools();
    }

    private GLTools() {
        super();
    }

    public final boolean checkGLError(String s, boolean z) {
        int v = GLES20.glGetError();
        if(v != 0) {
            this.logError(z, a.D("GL error : ", this.getGLErrorString(v)), s);
        }
        return v != 0;
    }

    public static boolean checkGLError$default(GLTools gLTools0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            z = false;
        }
        return gLTools0.checkGLError(s, z);
    }

    public final boolean checkGLFramebufferError(String s, boolean z) {
        int v = GLES20.glCheckFramebufferStatus(0x8D40);
        if(v != 36053) {
            this.logError(z, a.D("GL Framebuffer error: ", this.getGLFramebufferErrorString(v)), s);
        }
        return v != 36053;
    }

    public static boolean checkGLFramebufferError$default(GLTools gLTools0, String s, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        return gLTools0.checkGLFramebufferError(s, z);
    }

    private final String getGLErrorString(int v) {
        String s = "0x" + Integer.toHexString(v);
        switch(v) {
            case 0: {
                return "GL_NO_ERROR (" + s + ")";
            }
            case 0x500: {
                return "GL_INVALID_ENUM (" + s + ")";
            }
            case 0x501: {
                return "GL_INVALID_VALUE (" + s + ")";
            }
            case 0x502: {
                return "GL_INVALID_OPERATION (" + s + ")";
            }
            case 0x505: {
                return "GL_OUT_OF_MEMORY (" + s + ")";
            }
            case 0x506: {
                return "GL_INVALID_FRAMEBUFFER_OPERATION (" + s + ")";
            }
            default: {
                String s1 = GLUtils.getEGLErrorString(v);
                A.checkNotNullExpressionValue(s1, "getEGLErrorString(...)");
                return s1;
            }
        }
    }

    private final String getGLFramebufferErrorString(int v) {
        String s = "0x" + Integer.toHexString(v);
        switch(v) {
            case 36053: {
                return "GL_FRAMEBUFFER_COMPLETE (" + s + ")";
            }
            case 36054: {
                return "GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT (" + s + ")";
            }
            case 36055: {
                return "GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT (" + s + ")";
            }
            case 36057: {
                return "GL_FRAMEBUFFER_INCOMPLETE_DIMENSIONS (" + s + ")";
            }
            case 36061: {
                return "GL_FRAMEBUFFER_UNSUPPORTED (" + s + ")";
            }
            default: {
                String s1 = GLUtils.getEGLErrorString(v);
                A.checkNotNullExpressionValue(s1, "getEGLErrorString(...)");
                return s1;
            }
        }
    }

    private final void logError(boolean z, String s, String s1) {
        String s2 = s1 == null || !T.isBlank(s1) != 1 ? "" : s1 + " \n";
        Logger.INSTANCE.error(s2 + s);
        if(z) {
            throw new RuntimeException(s);
        }
    }
}

