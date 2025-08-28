package net.daum.android.cafe.v5.presentation.screen.ocafe;

import U7.a;
import kotlin.L;

public final class v implements a {
    public final int b;
    public final Object c;

    public v(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                return OcafeUserStatusEventCollector.connectUserStatusEvent.2.invokeSuspend$lambda$2(((y)object0));
            }
            case 1: {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.1.invokeSuspend$lambda$0(((OcafeViewModel)object0));
            }
            default: {
                ((OcafeMainFragment)object0).q().setup(true);
                return L.INSTANCE;
            }
        }
    }
}

