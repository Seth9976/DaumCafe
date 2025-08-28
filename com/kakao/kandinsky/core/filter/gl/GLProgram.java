package com.kakao.kandinsky.core.filter.gl;

import B.e;
import android.opengl.GLES20;
import com.kakao.kandinsky.utils.Logger;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0004\u0018\u0000 \u001D2\u00020\u0001:\u0001\u001DB\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001F\u0010\n\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\t\u001A\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000BJ\r\u0010\r\u001A\u00020\f¢\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0010\u001A\u00020\u00072\b\u0010\u000F\u001A\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001A\u00020\u00072\b\u0010\u000F\u001A\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001A\u00020\f¢\u0006\u0004\b\u0013\u0010\u000ER\u0017\u0010\u0014\u001A\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001A\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001A\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001A\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001B\u001A\u00020\u001A8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001B\u0010\u001C¨\u0006\u001E"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/GLProgram;", "", "", "vertexShaderCode", "fragmentShaderCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "shaderType", "shaderCode", "createShader", "(ILjava/lang/String;)I", "Lkotlin/L;", "use", "()V", "name", "uniformLocation", "(Ljava/lang/String;)I", "attribLocation", "delete", "id", "I", "getId", "()I", "cacheKey", "getCacheKey", "", "available", "Z", "Companion", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GLProgram {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/GLProgram$Companion;", "", "()V", "cacheKey", "", "vs", "", "fs", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final int cacheKey(String s, String s1) {
            A.checkNotNullParameter(s, "vs");
            A.checkNotNullParameter(s1, "fs");
            return (s + s1).hashCode();
        }
    }

    public static final Companion Companion;
    private boolean available;
    private final int cacheKey;
    private final int id;

    static {
        GLProgram.Companion = new Companion(null);
    }

    public GLProgram(String s, String s1) {
        A.checkNotNullParameter(s, "vertexShaderCode");
        A.checkNotNullParameter(s1, "fragmentShaderCode");
        super();
        Logger logger0 = Logger.INSTANCE;
        logger0.log("glProgram init");
        int v = this.createShader(0x8B31, s);
        int v1 = this.createShader(0x8B30, s1);
        int v2 = GLES20.glCreateProgram();
        this.id = v2;
        GLES20.glAttachShader(v2, v);
        GLES20.glAttachShader(v2, v1);
        GLES20.glLinkProgram(v2);
        GLES20.glDeleteShader(v);
        GLES20.glDeleteShader(v1);
        int[] arr_v = new int[1];
        GLES20.glGetProgramiv(v2, 0x8B82, arr_v, 0);
        if(b0.first(arr_v) != 0) {
            this.available = true;
            this.cacheKey = GLProgram.Companion.cacheKey(s, s1);
            return;
        }
        String s2 = GLES20.glGetProgramInfoLog(v2);
        A.checkNotNullExpressionValue(s2, "glGetProgramInfoLog(...)");
        logger0.error(s2);
        GLES20.glDeleteProgram(v2);
        throw new RuntimeException("program link fail " + GLProgram.class.getName());
    }

    public final int attribLocation(String s) {
        return GLES20.glGetAttribLocation(this.id, s);
    }

    private final int createShader(int v, String s) {
        int v1 = GLES20.glCreateShader(v);
        GLES20.glShaderSource(v1, s);
        GLES20.glCompileShader(v1);
        int[] arr_v = new int[1];
        GLES20.glGetShaderiv(v1, 0x8B81, arr_v, 0);
        if(b0.first(arr_v) != 0) {
            return v1;
        }
        String s1 = GLES20.glGetShaderInfoLog(v1);
        A.checkNotNullExpressionValue(s1, "glGetShaderInfoLog(...)");
        Logger.INSTANCE.error(s1);
        StringBuilder stringBuilder0 = e.t(v1, v, "Invalid shader ", " ", " ");
        stringBuilder0.append(s);
        throw new RuntimeException(stringBuilder0.toString());
    }

    public final void delete() {
        if(this.available) {
            GLES20.glDeleteProgram(this.id);
            this.available = false;
        }
    }

    public final int getCacheKey() {
        return this.cacheKey;
    }

    public final int getId() {
        return this.id;
    }

    public final int uniformLocation(String s) {
        return GLES20.glGetUniformLocation(this.id, s);
    }

    public final void use() {
        GLES20.glUseProgram(this.id);
    }
}

