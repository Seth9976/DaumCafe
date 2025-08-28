package g4;

import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView.Renderer;
import android.opengl.Matrix;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public final class h implements GLSurfaceView.Renderer, a, j {
    public final f b;
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public float h;
    public float i;
    public final float[] j;
    public final float[] k;
    public final i l;

    public h(i i0, f f0) {
        this.l = i0;
        super();
        this.c = new float[16];
        this.d = new float[16];
        float[] arr_f = new float[16];
        this.e = arr_f;
        float[] arr_f1 = new float[16];
        this.f = arr_f1;
        float[] arr_f2 = new float[16];
        this.g = arr_f2;
        this.j = new float[16];
        this.k = new float[16];
        this.b = f0;
        Matrix.setIdentityM(arr_f, 0);
        Matrix.setIdentityM(arr_f1, 0);
        Matrix.setIdentityM(arr_f2, 0);
        this.i = 3.141593f;
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onDrawFrame(GL10 gL100) {
        __monitor_enter(this);
        try {
            Matrix.multiplyMM(this.k, 0, this.e, 0, this.g, 0);
            Matrix.multiplyMM(this.j, 0, this.f, 0, this.k, 0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        Matrix.multiplyMM(this.d, 0, this.c, 0, this.j, 0);
        this.b.drawFrame(this.d, false);
    }

    @Override  // g4.a
    public void onOrientationChange(float[] arr_f, float f) {
        __monitor_enter(this);
        try {
            System.arraycopy(arr_f, 0, this.e, 0, this.e.length);
            this.i = -f;
            Matrix.setRotateM(this.f, 0, -this.h, ((float)Math.cos(-f)), ((float)Math.sin(this.i)), 0.0f);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // g4.j
    public void onScrollChange(PointF pointF0) {
        __monitor_enter(this);
        try {
            this.h = pointF0.y;
            Matrix.setRotateM(this.f, 0, -pointF0.y, ((float)Math.cos(this.i)), ((float)Math.sin(this.i)), 0.0f);
            Matrix.setRotateM(this.g, 0, -pointF0.x, 0.0f, 1.0f, 0.0f);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceChanged(GL10 gL100, int v, int v1) {
        GLES20.glViewport(0, 0, v, v1);
        float f = ((float)v) / ((float)v1);
        Matrix.perspectiveM(this.c, 0, (f > 1.0f ? ((float)(Math.toDegrees(Math.atan(1.0 / ((double)f))) * 2.0)) : 90.0f), f, 0.1f, 100.0f);
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceCreated(GL10 gL100, EGLConfig eGLConfig0) {
        __monitor_enter(this);
        try {
            SurfaceTexture surfaceTexture0 = this.b.init();
            com.kakao.keditor.widget.extention.a a0 = new com.kakao.keditor.widget.extention.a(2, this.l, surfaceTexture0);
            this.l.e.post(a0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

