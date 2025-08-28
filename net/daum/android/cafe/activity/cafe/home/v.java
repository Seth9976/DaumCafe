package net.daum.android.cafe.activity.cafe.home;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import p9.d;
import p9.h;

public final class v implements l {
    public final int b;
    public final FanCafeHomeDelegate c;

    public v(FanCafeHomeDelegate fanCafeHomeDelegate0, int v) {
        this.b = v;
        this.c = fanCafeHomeDelegate0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((h)object0), "it");
            FanCafeHomeDelegate fanCafeHomeDelegate0 = this.c;
            l l0 = fanCafeHomeDelegate0.i;
            if(l0 != null) {
                l0.invoke(((h)object0));
            }
            boolean z = A.areEqual(((h)object0), d.INSTANCE);
            fanCafeHomeDelegate0.b.toggleOrGone(z);
            return L.INSTANCE;
        }
        A.checkNotNull(((Boolean)object0));
        this.c.d(((Boolean)object0).booleanValue());
        return L.INSTANCE;
    }
}

