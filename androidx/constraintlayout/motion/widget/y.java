package androidx.constraintlayout.motion.widget;

import android.view.View;

public final class y implements Runnable {
    public final View b;

    public y(View view0) {
        super();
        this.b = view0;
    }

    @Override
    public void run() {
        this.b.setNestedScrollingEnabled(true);
    }
}

