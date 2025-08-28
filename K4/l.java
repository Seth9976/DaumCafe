package k4;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView.Renderer;
import android.opengl.GLSurfaceView;
import com.google.android.exoplayer2.video.VideoDecoderOutputBuffer;
import j4.a;
import j4.t;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public final class l implements GLSurfaceView.Renderer, k {
    public final GLSurfaceView b;
    public final int[] c;
    public final AtomicReference d;
    public final FloatBuffer[] e;
    public int f;
    public final int[] g;
    public int h;
    public final int[] i;
    public final int[] j;
    public VideoDecoderOutputBuffer k;
    public static final float[] l;
    public static final float[] m;
    public static final float[] n;
    public static final String[] o;
    public static final FloatBuffer p;

    static {
        l.l = new float[]{1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};
        l.m = new float[]{1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};
        l.n = new float[]{1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};
        l.o = new String[]{"y_tex", "u_tex", "v_tex"};
        l.p = t.createBuffer(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
    }

    public l(GLSurfaceView gLSurfaceView0) {
        super();
        this.c = new int[3];
        this.b = gLSurfaceView0;
        this.d = new AtomicReference();
        this.e = new FloatBuffer[3];
        this.g = new int[3];
        this.i = new int[3];
        this.j = new int[3];
        for(int v = 0; v < 3; ++v) {
            this.j[v] = -1;
            this.i[v] = -1;
        }
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onDrawFrame(GL10 gL100) {
        VideoDecoderOutputBuffer videoDecoderOutputBuffer0 = (VideoDecoderOutputBuffer)this.d.getAndSet(null);
        if(videoDecoderOutputBuffer0 == null && this.k == null) {
            return;
        }
        if(videoDecoderOutputBuffer0 != null) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer1 = this.k;
            if(videoDecoderOutputBuffer1 != null) {
                videoDecoderOutputBuffer1.release();
            }
            this.k = videoDecoderOutputBuffer0;
        }
        VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = this.k;
        float[] arr_f = l.m;
        switch(videoDecoderOutputBuffer2.colorspace) {
            case 1: {
                arr_f = l.l;
                break;
            }
            case 3: {
                arr_f = l.n;
            }
        }
        GLES20.glUniformMatrix3fv(this.h, 1, false, arr_f, 0);
        for(int v = 0; v < 3; ++v) {
            int v1 = v == 0 ? videoDecoderOutputBuffer2.height : (videoDecoderOutputBuffer2.height + 1) / 2;
            GLES20.glActiveTexture(v + 0x84C0);
            GLES20.glBindTexture(0xDE1, this.c[v]);
            GLES20.glPixelStorei(0xCF5, 1);
            GLES20.glTexImage2D(0xDE1, 0, 6409, videoDecoderOutputBuffer2.yuvStrides[v], v1, 0, 6409, 0x1401, videoDecoderOutputBuffer2.yuvPlanes[v]);
        }
        int[] arr_v = new int[3];
        arr_v[0] = videoDecoderOutputBuffer2.width;
        int v2 = (videoDecoderOutputBuffer2.width + 1) / 2;
        arr_v[2] = v2;
        arr_v[1] = v2;
        for(int v3 = 0; v3 < 3; ++v3) {
            int[] arr_v1 = this.i;
            int[] arr_v2 = this.j;
            if(arr_v1[v3] != arr_v[v3] || arr_v2[v3] != videoDecoderOutputBuffer2.yuvStrides[v3]) {
                a.checkState(videoDecoderOutputBuffer2.yuvStrides[v3] != 0);
                float f = ((float)arr_v[v3]) / ((float)videoDecoderOutputBuffer2.yuvStrides[v3]);
                this.e[v3] = t.createBuffer(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f, 0.0f, f, 1.0f});
                GLES20.glVertexAttribPointer(this.g[v3], 2, 0x1406, false, 0, this.e[v3]);
                arr_v1[v3] = arr_v[v3];
                arr_v2[v3] = videoDecoderOutputBuffer2.yuvStrides[v3];
            }
        }
        GLES20.glClear(0x4000);
        GLES20.glDrawArrays(5, 0, 4);
        t.checkGlError();
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceChanged(GL10 gL100, int v, int v1) {
        GLES20.glViewport(0, 0, v, v1);
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceCreated(GL10 gL100, EGLConfig eGLConfig0) {
        int v = t.compileProgram("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
        this.f = v;
        GLES20.glUseProgram(v);
        int v1 = GLES20.glGetAttribLocation(this.f, "in_pos");
        GLES20.glEnableVertexAttribArray(v1);
        GLES20.glVertexAttribPointer(v1, 2, 0x1406, false, 0, l.p);
        this.g[0] = GLES20.glGetAttribLocation(this.f, "in_tc_y");
        GLES20.glEnableVertexAttribArray(this.g[0]);
        this.g[1] = GLES20.glGetAttribLocation(this.f, "in_tc_u");
        GLES20.glEnableVertexAttribArray(this.g[1]);
        this.g[2] = GLES20.glGetAttribLocation(this.f, "in_tc_v");
        GLES20.glEnableVertexAttribArray(this.g[2]);
        t.checkGlError();
        this.h = GLES20.glGetUniformLocation(this.f, "mColorConversion");
        t.checkGlError();
        int[] arr_v = this.c;
        GLES20.glGenTextures(3, arr_v, 0);
        for(int v2 = 0; v2 < 3; ++v2) {
            GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f, l.o[v2]), v2);
            GLES20.glActiveTexture(v2 + 0x84C0);
            GLES20.glBindTexture(0xDE1, arr_v[v2]);
            GLES20.glTexParameterf(0xDE1, 0x2801, 9729.0f);
            GLES20.glTexParameterf(0xDE1, 0x2800, 9729.0f);
            GLES20.glTexParameterf(0xDE1, 0x2802, 33071.0f);
            GLES20.glTexParameterf(0xDE1, 0x2803, 33071.0f);
        }
        t.checkGlError();
        t.checkGlError();
    }

    @Override  // k4.k
    public void setOutputBuffer(VideoDecoderOutputBuffer videoDecoderOutputBuffer0) {
        VideoDecoderOutputBuffer videoDecoderOutputBuffer1 = (VideoDecoderOutputBuffer)this.d.getAndSet(videoDecoderOutputBuffer0);
        if(videoDecoderOutputBuffer1 != null) {
            videoDecoderOutputBuffer1.release();
        }
        this.b.requestRender();
    }
}

