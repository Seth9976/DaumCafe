package net.daum.android.cafe.activity.cafe.home;

import kotlin.jvm.internal.A;
import v9.r;

public final class w implements Runnable {
    public final int b;
    public final FanCafeHomeDelegate c;

    public w(FanCafeHomeDelegate fanCafeHomeDelegate0, int v) {
        this.b = v;
        this.c = fanCafeHomeDelegate0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            FanCafeHomeDelegate fanCafeHomeDelegate0 = this.c;
            r r0 = fanCafeHomeDelegate0.g;
            if(r0 == null) {
                A.throwUninitializedPropertyAccessException("customHeaderView");
                r0 = null;
            }
            r0.showUnfoldContent();
            fanCafeHomeDelegate0.b(false);
            return;
        }
        FanCafeHomeDelegate fanCafeHomeDelegate1 = this.c;
        r r1 = fanCafeHomeDelegate1.g;
        if(r1 == null) {
            A.throwUninitializedPropertyAccessException("customHeaderView");
            r1 = null;
        }
        r1.showFoldContent();
        fanCafeHomeDelegate1.b(true);
    }
}

