package net.daum.android.cafe.activity.cafe.home;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.activity.cafe.n0;
import net.daum.android.cafe.activity.cafe.t0;
import net.daum.android.cafe.activity.cafe.t;

public final class u implements View.OnClickListener {
    public final int b;
    public final FanCafeHomeDelegate c;

    public u(FanCafeHomeDelegate fanCafeHomeDelegate0, int v) {
        this.b = v;
        this.c = fanCafeHomeDelegate0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                this.c.a().cafeGoAction(n0.INSTANCE);
                return;
            }
            case 1: {
                this.c.a().cafeAction(t.INSTANCE);
                return;
            }
            default: {
                this.c.a().cafeGoAction(t0.INSTANCE);
            }
        }
    }
}

