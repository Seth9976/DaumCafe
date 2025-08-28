package t4;

import android.os.Bundle;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.r;
import java.util.concurrent.atomic.AtomicReference;
import u4.s;
import w4.a;

public final class Z implements p {
    public final AtomicReference a;
    public final x b;
    public final e0 c;

    public Z(e0 e00, AtomicReference atomicReference0, x x0) {
        super();
        this.c = e00;
        this.a = atomicReference0;
        this.b = x0;
    }

    @Override  // com.google.android.gms.common.api.p
    public final void onConnected(Bundle bundle0) {
        r r0 = (r)s.checkNotNull(((r)this.a.get()));
        this.c.getClass();
        a.zaa.zaa(r0).setResultCallback(new b0(this.c, this.b, true, r0));
    }

    @Override  // com.google.android.gms.common.api.p
    public final void onConnectionSuspended(int v) {
    }
}

