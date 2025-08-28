package net.daum.android.cafe.v5.presentation.screen.ocafe;

import net.daum.android.cafe.v5.data.repository.x;

public final class w implements Runnable {
    public final int b;
    public final Object c;

    public w(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override
    public final void run() {
        Object object0 = this.c;
        if(this.b != 0) {
            ((OcafeMainFragment)object0).q().setBadgeVisible(true);
            return;
        }
        OcafeUserStatusEventCollector.connectUserStatusEvent.2.invokeSuspend$lambda$1$lambda$0(((x)object0));
    }
}

