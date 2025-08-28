package Q5;

import N4.k;
import c3.i;
import com.google.firebase.crashlytics.internal.common.L;

public final class b implements i {
    public final d b;
    public final k c;
    public final boolean d;
    public final L e;

    public b(d d0, k k0, boolean z, L l0) {
        super();
        this.b = d0;
        this.c = k0;
        this.d = z;
        this.e = l0;
    }

    @Override  // c3.i
    public final void onSchedule(Exception exception0) {
        d d0 = this.b;
        d0.getClass();
        k k0 = this.c;
        if(exception0 != null) {
            k0.trySetException(exception0);
            return;
        }
        if(this.d) {
            d0.flushScheduledReportsIfAble();
        }
        k0.trySetResult(this.e);
    }
}

