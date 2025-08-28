package j4;

import android.annotation.TargetApi;
import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public abstract class t {
    public static void a(int v, int v1, String s) {
        int v2 = GLES20.glCreateShader(v);
        GLES20.glShaderSource(v2, s);
        GLES20.glCompileShader(v2);
        int[] arr_v = {0};
        GLES20.glGetShaderiv(v2, 0x8B81, arr_v, 0);
        if(arr_v[0] != 1) {
            v.e("GlUtil", GLES20.glGetShaderInfoLog(v2) + ", source: " + s);
        }
        GLES20.glAttachShader(v1, v2);
        GLES20.glDeleteShader(v2);
        t.checkGlError();
    }

    public static void checkGlError() {
        int v;
        while((v = GLES20.glGetError()) != 0) {
            v.e("GlUtil", "glError " + GLU.gluErrorString(v));
        }
    }

    public static int compileProgram(String s, String s1) {
        int v = GLES20.glCreateProgram();
        t.checkGlError();
        t.a(0x8B31, v, s);
        t.a(0x8B30, v, s1);
        GLES20.glLinkProgram(v);
        int[] arr_v = {0};
        GLES20.glGetProgramiv(v, 0x8B82, arr_v, 0);
        if(arr_v[0] != 1) {
            v.e("GlUtil", "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(v));
        }
        t.checkGlError();
        return v;
    }

    public static int compileProgram(String[] arr_s, String[] arr_s1) {
        return t.compileProgram(TextUtils.join("\n", arr_s), TextUtils.join("\n", arr_s1));
    }

    public static FloatBuffer createBuffer(int v) {
        return ByteBuffer.allocateDirect(v * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static FloatBuffer createBuffer(float[] arr_f) {
        return (FloatBuffer)t.createBuffer(arr_f.length).put(arr_f).flip();
    }

    public static int createExternalTexture() {
        int[] arr_v = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(arr_v));
        GLES20.glBindTexture(0x8D65, arr_v[0]);
        GLES20.glTexParameteri(0x8D65, 0x2801, 0x2601);
        GLES20.glTexParameteri(0x8D65, 0x2800, 0x2601);
        GLES20.glTexParameteri(0x8D65, 0x2802, 0x812F);
        GLES20.glTexParameteri(0x8D65, 0x2803, 0x812F);
        t.checkGlError();
        return arr_v[0];
    }

    public static r[] getAttributes(int v) {
        int[] arr_v = new int[1];
        GLES20.glGetProgramiv(v, 0x8B89, arr_v, 0);
        if(arr_v[0] != 2) {
            throw new IllegalStateException("expected two attributes");
        }
        r[] arr_r = new r[2];
        for(int v1 = 0; v1 < arr_v[0]; ++v1) {
            arr_r[v1] = new r(v, v1);
        }
        return arr_r;
    }

    public static s[] getUniforms(int v) {
        int[] arr_v = new int[1];
        GLES20.glGetProgramiv(v, 0x8B86, arr_v, 0);
        s[] arr_s = new s[arr_v[0]];
        for(int v1 = 0; v1 < arr_v[0]; ++v1) {
            arr_s[v1] = new s(v, v1);
        }
        return arr_s;
    }

    @TargetApi(24)
    public static boolean isProtectedContentExtensionSupported(Context context0) {
        int v = Y.SDK_INT;
        if(v < 24) {
            return false;
        }
        if(v < 26 && ("samsung".equals(Y.MANUFACTURER) || "XT1650".equals(Y.MODEL))) {
            return false;
        }
        if(v < 26 && !context0.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
            return false;
        }
        String s = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 0x3055);
        return s != null && s.contains("EGL_EXT_protected_content");
    }

    @TargetApi(17)
    public static boolean isSurfacelessContextExtensionSupported() {
        if(Y.SDK_INT < 17) {
            return false;
        }
        String s = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 0x3055);
        return s != null && s.contains("EGL_KHR_surfaceless_context");
    }
}

