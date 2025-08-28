package androidx.compose.ui.platform;

import android.view.MotionEvent;

public final class y implements Runnable {
    public final AndroidComposeView b;

    public y(AndroidComposeView androidComposeView0) {
        super();
        this.b = androidComposeView0;
    }

    @Override
    public void run() {
        boolean z = false;
        this.b.removeCallbacks(this);
        MotionEvent motionEvent0 = this.b.o0;
        if(motionEvent0 != null) {
            if(motionEvent0.getToolType(0) == 3) {
                z = true;
            }
            int v = motionEvent0.getActionMasked();
            if(z) {
                if(v != 1 && v != 10) {
                    this.b.o(motionEvent0, (v == 7 || v == 9 ? 7 : 2), this.b.p0, false);
                }
            }
            else if(v != 1) {
                this.b.o(motionEvent0, (v == 7 || v == 9 ? 7 : 2), this.b.p0, false);
            }
        }
    }
}

