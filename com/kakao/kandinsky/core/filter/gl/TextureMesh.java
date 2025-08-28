package com.kakao.kandinsky.core.filter.gl;

import android.opengl.GLES20;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001D\u0010\n\u001A\u00020\t2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u0006¢\u0006\u0004\b\n\u0010\u000BJ\r\u0010\f\u001A\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000F\u001A\u00020\u000E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000F\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/TextureMesh;", "", "", "vertices", "<init>", "([F)V", "", "positionLocation", "texCoordLocation", "Lkotlin/L;", "draw", "(II)V", "release", "()V", "Lcom/kakao/kandinsky/core/filter/gl/GLArrayBuffer;", "vertexBuffer", "Lcom/kakao/kandinsky/core/filter/gl/GLArrayBuffer;", "Companion", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TextureMesh {
    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006R\u000E\u0010\u0007\u001A\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u0006¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/TextureMesh$Companion;", "", "()V", "FLIPPED_VERTICES", "", "getFLIPPED_VERTICES", "()[F", "FLOAT_SIZE", "", "POSITION_COMPONENT_COUNT", "STRIDE", "TEXCOORD_COMPONENT_COUNT", "TEXCOORD_OFFSET", "VERTICES", "getVERTICES", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final float[] getFLIPPED_VERTICES() {
            return TextureMesh.FLIPPED_VERTICES;
        }

        public final float[] getVERTICES() {
            return TextureMesh.VERTICES;
        }
    }

    public static final Companion Companion = null;
    private static final float[] FLIPPED_VERTICES = null;
    private static final int FLOAT_SIZE = 4;
    private static final int POSITION_COMPONENT_COUNT = 2;
    private static final int STRIDE = 16;
    private static final int TEXCOORD_COMPONENT_COUNT = 2;
    private static final int TEXCOORD_OFFSET = 2;
    private static final float[] VERTICES;
    private final GLArrayBuffer vertexBuffer;

    static {
        TextureMesh.Companion = new Companion(null);
        TextureMesh.VERTICES = new float[]{-1.0f, -1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
        TextureMesh.FLIPPED_VERTICES = new float[]{-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    }

    public TextureMesh() {
        this(null, 1, null);
    }

    public TextureMesh(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "vertices");
        super();
        this.vertexBuffer = new GLArrayBuffer(arr_f, 0, 0, 6, null);
    }

    public TextureMesh(float[] arr_f, int v, s s0) {
        if((v & 1) != 0) {
            arr_f = TextureMesh.VERTICES;
        }
        this(arr_f);
    }

    public final void draw(int v, int v1) {
        this.vertexBuffer.bind();
        GLES20.glEnableVertexAttribArray(v);
        GLES20.glVertexAttribPointer(v, 2, 0x1406, false, 16, 0);
        GLES20.glEnableVertexAttribArray(v1);
        GLES20.glVertexAttribPointer(v1, 2, 0x1406, false, 16, 8);
        GLES20.glDrawArrays(5, 0, 4);
        this.vertexBuffer.unBind();
    }

    public final void release() {
        this.vertexBuffer.delete();
    }
}

