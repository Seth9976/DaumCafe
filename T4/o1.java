package t4;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

public final class o1 implements x0 {
    public final B a;

    public o1(B b0) {
        super();
        this.a = b0;
    }

    @Override  // t4.x0
    public final void zaa(ConnectionResult connectionResult0) {
        B b0 = this.a;
        b0.m.lock();
        try {
            b0.j = connectionResult0;
            B.d(b0);
        }
        catch(Throwable throwable0) {
            b0.m.unlock();
            throw throwable0;
        }
        b0.m.unlock();
    }

    @Override  // t4.x0
    public final void zab(Bundle bundle0) {
        B b0 = this.a;
        b0.m.lock();
        try {
            Bundle bundle1 = b0.i;
            if(bundle1 == null) {
                b0.i = bundle0;
            }
            else if(bundle0 != null) {
                bundle1.putAll(bundle0);
            }
            b0.j = ConnectionResult.RESULT_SUCCESS;
            B.d(b0);
        }
        catch(Throwable throwable0) {
            b0.m.unlock();
            throw throwable0;
        }
        b0.m.unlock();
    }

    @Override  // t4.x0
    public final void zac(int v, boolean z) {
        B b0 = this.a;
        Lock lock0 = b0.m;
        b0.m.lock();
        try {
            if(!b0.l && (b0.k != null && b0.k.isSuccess())) {
                b0.l = true;
                b0.e.onConnectionSuspended(v);
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
    label_6:
        lock0.unlock();
        return;
        try {
        label_8:
            b0.l = false;
            b0.b.zac(v, z);
            b0.k = null;
            b0.j = null;
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
        lock0.unlock();
    }
}

