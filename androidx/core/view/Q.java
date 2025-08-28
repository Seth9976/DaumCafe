package androidx.core.view;

import N5.a;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.core.widget.s;

public final class q {
    public final Context a;
    public final r b;
    public final a c;
    public final a d;
    public VelocityTracker e;
    public float f;
    public int g;
    public int h;
    public int i;
    public final int[] j;

    public q(Context context0, r r0) {
        a a0 = new a(28);
        a a1 = new a(29);
        super();
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = new int[]{0x7FFFFFFF, 0};
        this.a = context0;
        this.b = r0;
        this.c = a0;
        this.d = a1;
    }

    public void onMotionEvent(MotionEvent motionEvent0, int v) {
        boolean z;
        int v1 = motionEvent0.getSource();
        int v2 = motionEvent0.getDeviceId();
        int[] arr_v = this.j;
        if(this.h != v1 || this.i != v2 || this.g != v) {
            this.c.calculateFlingVelocityThresholds(this.a, arr_v, motionEvent0, v);
            this.h = v1;
            this.i = v2;
            this.g = v;
            z = true;
        }
        else {
            z = false;
        }
        if(arr_v[0] == 0x7FFFFFFF) {
            VelocityTracker velocityTracker0 = this.e;
            if(velocityTracker0 != null) {
                velocityTracker0.recycle();
                this.e = null;
            }
            return;
        }
        if(this.e == null) {
            this.e = VelocityTracker.obtain();
        }
        float f = this.d.getCurrentVelocity(this.e, motionEvent0, v);
        s s0 = (s)this.b;
        float f1 = s0.getScaledScrollFactor() * f;
        float f2 = Math.signum(f1);
        float f3 = 0.0f;
        if(z || f2 != Math.signum(this.f) && f2 != 0.0f) {
            s0.stopDifferentialMotionFling();
        }
        if(Math.abs(f1) < ((float)arr_v[0])) {
            return;
        }
        float f4 = Math.max(-arr_v[1], Math.min(f1, arr_v[1]));
        if(s0.startDifferentialMotionFling(f4)) {
            f3 = f4;
        }
        this.f = f3;
    }
}

