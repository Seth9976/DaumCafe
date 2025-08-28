package g4;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.WindowManager;
import j4.Y;
import j4.a;
import r3.S;
import r3.f0;

public final class i extends GLSurfaceView {
    public final SensorManager b;
    public final Sensor c;
    public final b d;
    public final Handler e;
    public final k f;
    public final f g;
    public SurfaceTexture h;
    public Surface i;
    public S j;
    public boolean k;
    public boolean l;
    public boolean m;

    public i(Context context0) {
        this(context0, null);
    }

    public i(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager0 = (SensorManager)a.checkNotNull(context0.getSystemService("sensor"));
        this.b = sensorManager0;
        Sensor sensor0 = Y.SDK_INT < 18 ? null : sensorManager0.getDefaultSensor(15);
        if(sensor0 == null) {
            sensor0 = sensorManager0.getDefaultSensor(11);
        }
        this.c = sensor0;
        f f0 = new f();
        this.g = f0;
        h h0 = new h(this, f0);
        k k0 = new k(context0, h0, 25.0f);
        this.f = k0;
        this.d = new b(((WindowManager)a.checkNotNull(((WindowManager)context0.getSystemService("window")))).getDefaultDisplay(), new g4.a[]{k0, h0});
        this.k = true;
        this.setEGLContextClientVersion(2);
        this.setRenderer(h0);
        this.setOnTouchListener(k0);
    }

    public final void a() {
        boolean z = this.k && this.l;
        Sensor sensor0 = this.c;
        if(sensor0 != null && z != this.m) {
            b b0 = this.d;
            SensorManager sensorManager0 = this.b;
            if(z) {
                sensorManager0.registerListener(b0, sensor0, 0);
            }
            else {
                sensorManager0.unregisterListener(b0);
            }
            this.m = z;
        }
    }

    @Override  // android.opengl.GLSurfaceView
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Ab.k k0 = new Ab.k(this, 29);
        this.e.post(k0);
    }

    @Override  // android.opengl.GLSurfaceView
    public void onPause() {
        this.l = false;
        this.a();
        super.onPause();
    }

    @Override  // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.l = true;
        this.a();
    }

    public void setDefaultStereoMode(int v) {
        this.g.setDefaultStereoMode(v);
    }

    public void setSingleTapListener(g g0) {
        this.f.setSingleTapListener(g0);
    }

    public void setUseSensorRotation(boolean z) {
        this.k = z;
        this.a();
    }

    public void setVideoComponent(S s0) {
        S s1 = this.j;
        if(s0 == s1) {
            return;
        }
        f f0 = this.g;
        if(s1 != null) {
            Surface surface0 = this.i;
            if(surface0 != null) {
                ((f0)s1).clearVideoSurface(surface0);
            }
            ((f0)this.j).clearVideoFrameMetadataListener(f0);
            ((f0)this.j).clearCameraMotionListener(f0);
        }
        this.j = s0;
        if(s0 != null) {
            ((f0)s0).setVideoFrameMetadataListener(f0);
            ((f0)this.j).setCameraMotionListener(f0);
            ((f0)this.j).setVideoSurface(this.i);
        }
    }
}

