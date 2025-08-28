package r1;

import android.media.VolumeProvider;
import android.os.Build.VERSION;

public abstract class r {
    public static final int VOLUME_CONTROL_ABSOLUTE = 2;
    public static final int VOLUME_CONTROL_FIXED = 0;
    public static final int VOLUME_CONTROL_RELATIVE = 1;
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public q e;
    public VolumeProvider f;

    public r(int v, int v1, int v2) {
        this(v, v1, v2, null);
    }

    public r(int v, int v1, int v2, String s) {
        super();
        this.a = v;
        this.b = v1;
        this.d = v2;
        this.c = s;
    }

    public final int getCurrentVolume() {
        return this.d;
    }

    public final int getMaxVolume() {
        return this.b;
    }

    public final int getVolumeControl() {
        return this.a;
    }

    public final String getVolumeControlId() {
        return this.c;
    }

    public Object getVolumeProvider() {
        if(this.f == null) {
            if(Build.VERSION.SDK_INT >= 30) {
                this.f = new o(this, this.a, this.b, this.d, this.c);
                return this.f;
            }
            this.f = new p(this, this.a, this.b, this.d);
        }
        return this.f;
    }

    public void onAdjustVolume(int v) {
    }

    public void onSetVolumeTo(int v) {
    }

    public void setCallback(q q0) {
        this.e = q0;
    }

    public final void setCurrentVolume(int v) {
        this.d = v;
        ((VolumeProvider)this.getVolumeProvider()).setCurrentVolume(v);
        q q0 = this.e;
        if(q0 != null) {
            q0.onVolumeChanged(this);
        }
    }
}

