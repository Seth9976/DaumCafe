package net.daum.android.cafe.activity.profile.view;

import android.view.View.OnClickListener;
import android.view.View;

public final class y implements View.OnClickListener {
    public final int b;
    public final z c;

    public y(z z0, int v) {
        this.b = v;
        this.c = z0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                this.c.c.performClick();
                return;
            }
            case 1: {
                this.c.b.performClick();
                return;
            }
            default: {
                this.c.d.performClick();
            }
        }
    }
}

