package com.kakao.kandinsky.core.filter.gl;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B%\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB\u001B\b\u0016\u0012\u0006\u0010\n\u001A\u00020\t\u0012\b\b\u0002\u0010\u000B\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\fJ\r\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u000E\u0010\u000FJ\r\u0010\u0010\u001A\u00020\r¢\u0006\u0004\b\u0010\u0010\u000FJ\r\u0010\u0011\u001A\u00020\r¢\u0006\u0004\b\u0011\u0010\u000FR\u0014\u0010\u0012\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/GLArrayBuffer;", "", "", "data", "", "offset", "count", "<init>", "([FII)V", "Ljava/nio/Buffer;", "bufferData", "usage", "(Ljava/nio/Buffer;I)V", "Lkotlin/L;", "bind", "()V", "unBind", "delete", "id", "I", "Companion", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GLArrayBuffer {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/GLArrayBuffer$Companion;", "", "()V", "BYTES_PER_FLOAT", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    private static final int BYTES_PER_FLOAT = 4;
    public static final Companion Companion;
    private final int id;

    static {
        GLArrayBuffer.Companion = new Companion(null);
    }

    public GLArrayBuffer(Buffer buffer0, int v) {
        A.checkNotNullParameter(buffer0, "bufferData");
        super();
        int[] arr_v = new int[1];
        GLES20.glGenBuffers(1, arr_v, 0);
        int v1 = b0.first(arr_v);
        this.id = v1;
        if(v1 == 0) {
            throw new RuntimeException("Could not create a new buffer object.");
        }
        this.bind();
        GLES20.glBufferData(0x8892, buffer0.capacity() * 4, buffer0, v);
        this.unBind();
    }

    public GLArrayBuffer(Buffer buffer0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            v = 35044;
        }
        this(buffer0, v);
    }

    public GLArrayBuffer(float[] arr_f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "data");
        FloatBuffer floatBuffer0 = ByteBuffer.allocateDirect(arr_f.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        if(v1 <= 0) {
            v1 = arr_f.length;
        }
        Buffer buffer0 = floatBuffer0.put(arr_f, v, v1).position(0);
        A.checkNotNullExpressionValue(buffer0, "position(...)");
        this(buffer0, 0, 2, null);
    }

    public GLArrayBuffer(float[] arr_f, int v, int v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = 0;
        }
        this(arr_f, v, v1);
    }

    public final void bind() {
        GLES20.glBindBuffer(0x8892, this.id);
    }

    public final void delete() {
        GLES20.glDeleteBuffers(1, new int[]{this.id}, 0);
    }

    public final void unBind() {
        GLES20.glBindBuffer(0x8892, 0);
    }
}

