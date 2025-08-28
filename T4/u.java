package t4;

import K4.e;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import java.util.concurrent.locks.Lock;
import u4.j;
import u4.s;

public final class U implements p, q {
    public final W a;

    public U(W w0) {
        super();
        this.a = w0;
    }

    @Override  // com.google.android.gms.common.api.p
    public final void onConnected(Bundle bundle0) {
        j j0 = (j)s.checkNotNull(this.a.r);
        ((e)s.checkNotNull(this.a.k)).zad(new T(this.a));
    }

    @Override  // com.google.android.gms.common.api.q
    public final void onConnectionFailed(ConnectionResult connectionResult0) {
        W w0 = this.a;
        Lock lock0 = w0.b;
        w0.b.lock();
        try {
            if(!w0.l || connectionResult0.hasResolution()) {
                w0.d(connectionResult0);
            }
            else {
                w0.a();
                w0.f();
            }
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
        lock0.unlock();
    }

    @Override  // com.google.android.gms.common.api.p
    public final void onConnectionSuspended(int v) {
    }
}

