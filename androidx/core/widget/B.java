package androidx.core.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.G0;

public final class b implements Runnable {
    public final c b;

    public b(c c0) {
        super();
        this.b = c0;
    }

    @Override
    public void run() {
        c c0 = this.b;
        if(!c0.p) {
            return;
        }
        a a0 = c0.b;
        if(c0.n) {
            c0.n = false;
            a0.start();
        }
        if(!a0.isFinished() && c0.d()) {
            View view0 = c0.d;
            if(c0.o) {
                c0.o = false;
                long v = SystemClock.uptimeMillis();
                MotionEvent motionEvent0 = MotionEvent.obtain(v, v, 3, 0.0f, 0.0f, 0);
                view0.onTouchEvent(motionEvent0);
                motionEvent0.recycle();
            }
            a0.computeScrollDelta();
            c0.scrollTargetBy(a0.getDeltaX(), a0.getDeltaY());
            G0.postOnAnimation(view0, this);
            return;
        }
        c0.p = false;
    }
}

