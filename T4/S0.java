package t4;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.h;
import u4.n;

public final class s0 implements Runnable {
    public final ConnectionResult b;
    public final t0 c;

    public s0(t0 t00, ConnectionResult connectionResult0) {
        super();
        this.c = t00;
        this.b = connectionResult0;
    }

    @Override
    public final void run() {
        t0 t00 = this.c;
        q0 q00 = (q0)t00.f.k.get(t00.b);
        if(q00 == null) {
            return;
        }
        ConnectionResult connectionResult0 = this.b;
        if(connectionResult0.isSuccess()) {
            t00.e = true;
            h h0 = t00.a;
            if(h0.requiresSignIn()) {
                if(t00.e) {
                    n n0 = t00.c;
                    if(n0 != null) {
                        h0.getRemoteService(n0, t00.d);
                    }
                }
                return;
            }
            try {
                h0.getRemoteService(null, h0.getScopesForConnectionlessNonSignIn());
            }
            catch(SecurityException securityException0) {
                Log.e("GoogleApiManager", "Failed to get service from broker. ", securityException0);
                h0.disconnect("Failed to get service from broker.");
                q00.zar(new ConnectionResult(10), null);
            }
            return;
        }
        q00.zar(connectionResult0, null);
    }
}

