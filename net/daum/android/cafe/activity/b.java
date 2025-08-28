package net.daum.android.cafe.activity;

import U7.l;
import androidx.lifecycle.G;

public final class b implements Runnable {
    public final CafeBaseFragment b;
    public final long c;
    public final l d;

    public b(CafeBaseFragment cafeBaseFragment0, long v, l l0) {
        super();
        this.b = cafeBaseFragment0;
        this.c = v;
        this.d = l0;
    }

    @Override
    public final void run() {
        kotlinx.coroutines.l.launch$default(G.getLifecycleScope(this.b), null, null, new net.daum.android.cafe.activity.CafeBaseFragment.runnableSafely.1.1(this.c, this.b, this.d, null), 3, null);
    }
}

