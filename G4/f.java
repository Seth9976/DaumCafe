package g4;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.Format;
import j4.P;
import j4.t;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import k4.m;
import l4.a;
import l4.c;
import l4.g;

public final class f implements m, a {
    public final AtomicBoolean b;
    public final AtomicBoolean c;
    public final d d;
    public final c e;
    public final P f;
    public final P g;
    public final float[] h;
    public final float[] i;
    public int j;
    public SurfaceTexture k;
    public volatile int l;
    public int m;
    public byte[] n;

    public f() {
        super();
        this.b = new AtomicBoolean();
        this.c = new AtomicBoolean(true);
        this.d = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.e = new c();
        this.f = new P();
        this.g = new P();
        this.h = new float[16];
        this.i = new float[16];
        this.l = 0;
        this.m = -1;
    }

    public void drawFrame(float[] arr_f, boolean z) {
        float[] arr_f2;
        GLES20.glClear(0x4000);
        t.checkGlError();
        boolean z1 = this.b.compareAndSet(true, false);
        d d0 = this.d;
        if(z1) {
            ((SurfaceTexture)j4.a.checkNotNull(this.k)).updateTexImage();
            t.checkGlError();
            boolean z2 = this.c.compareAndSet(true, false);
            float[] arr_f1 = this.h;
            if(z2) {
                Matrix.setIdentityM(arr_f1, 0);
            }
            long v = this.k.getTimestamp();
            Long long0 = (Long)this.f.poll(v);
            if(long0 != null) {
                this.e.pollRotationMatrix(arr_f1, ((long)long0));
            }
            l4.f f0 = (l4.f)this.g.pollFloor(v);
            if(f0 != null) {
                d0.setProjection(f0);
            }
        }
        Matrix.multiplyMM(this.i, 0, arr_f, 0, this.h, 0);
        int v1 = this.j;
        g4.c c0 = z ? d0.c : d0.b;
        if(c0 != null) {
            GLES20.glUseProgram(d0.d);
            t.checkGlError();
            GLES20.glEnableVertexAttribArray(d0.g);
            GLES20.glEnableVertexAttribArray(d0.h);
            t.checkGlError();
            int v2 = d0.a;
            if(v2 != 1) {
                if(v2 != 2) {
                    arr_f2 = d.l;
                }
                else if(z) {
                    arr_f2 = d.p;
                }
                else {
                    arr_f2 = d.o;
                }
            }
            else if(z) {
                arr_f2 = d.n;
            }
            else {
                arr_f2 = d.m;
            }
            GLES20.glUniformMatrix3fv(d0.f, 1, false, arr_f2, 0);
            GLES20.glUniformMatrix4fv(d0.e, 1, false, this.i, 0);
            GLES20.glActiveTexture(0x84C0);
            GLES20.glBindTexture(0x8D65, v1);
            GLES20.glUniform1i(d0.i, 0);
            t.checkGlError();
            GLES20.glVertexAttribPointer(d0.g, 3, 0x1406, false, 12, c0.b);
            t.checkGlError();
            GLES20.glVertexAttribPointer(d0.h, 2, 0x1406, false, 8, c0.c);
            t.checkGlError();
            GLES20.glDrawArrays(c0.d, 0, c0.a);
            t.checkGlError();
            GLES20.glDisableVertexAttribArray(d0.g);
            GLES20.glDisableVertexAttribArray(d0.h);
        }
    }

    public SurfaceTexture init() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        t.checkGlError();
        this.d.getClass();
        int v = t.compileProgram(d.j, d.k);
        this.d.d = v;
        this.d.e = GLES20.glGetUniformLocation(v, "uMvpMatrix");
        this.d.f = GLES20.glGetUniformLocation(this.d.d, "uTexMatrix");
        this.d.g = GLES20.glGetAttribLocation(this.d.d, "aPosition");
        this.d.h = GLES20.glGetAttribLocation(this.d.d, "aTexCoords");
        this.d.i = GLES20.glGetUniformLocation(this.d.d, "uTexture");
        t.checkGlError();
        this.j = t.createExternalTexture();
        SurfaceTexture surfaceTexture0 = new SurfaceTexture(this.j);
        this.k = surfaceTexture0;
        surfaceTexture0.setOnFrameAvailableListener(new e(this));
        return this.k;
    }

    @Override  // l4.a
    public void onCameraMotion(long v, float[] arr_f) {
        this.e.setRotation(v, arr_f);
    }

    @Override  // l4.a
    public void onCameraMotionReset() {
        this.f.clear();
        this.e.reset();
        this.c.set(true);
    }

    @Override  // k4.m
    public void onVideoFrameAboutToBeRendered(long v, long v1, Format format0, MediaFormat mediaFormat0) {
        this.f.add(v1, v);
        int v2 = format0.stereoMode;
        byte[] arr_b = this.n;
        int v3 = this.m;
        this.n = format0.projectionData;
        if(v2 == -1) {
            v2 = this.l;
        }
        this.m = v2;
        if(v3 != v2 || !Arrays.equals(arr_b, this.n)) {
            l4.f f0 = this.n == null ? null : g.decode(this.n, this.m);
            if(f0 == null || !d.isSupported(f0)) {
                f0 = l4.f.createEquirectangular(this.m);
            }
            this.g.add(v1, f0);
        }
    }

    public void setDefaultStereoMode(int v) {
        this.l = v;
    }

    public void shutdown() {
        int v = this.d.d;
        if(v != 0) {
            GLES20.glDeleteProgram(v);
        }
    }
}

