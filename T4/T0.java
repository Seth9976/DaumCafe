package t4;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.h;
import java.util.Set;
import u4.e;
import u4.n;

public final class t0 implements P0, e {
    public final h a;
    public final b b;
    public n c;
    public Set d;
    public boolean e;
    public final i f;

    public t0(i i0, h h0, b b0) {
        this.f = i0;
        super();
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = h0;
        this.b = b0;
    }

    @Override  // u4.e
    public final void onReportServiceBinding(ConnectionResult connectionResult0) {
        s0 s00 = new s0(this, connectionResult0);
        this.f.o.post(s00);
    }

    @Override  // t4.P0
    public final void zae(ConnectionResult connectionResult0) {
        q0 q00 = (q0)this.f.k.get(this.b);
        if(q00 != null) {
            q00.zas(connectionResult0);
        }
    }

    @Override  // t4.P0
    public final void zaf(n n0, Set set0) {
        if(n0 != null && set0 != null) {
            this.c = n0;
            this.d = set0;
            if(this.e) {
                this.a.getRemoteService(n0, set0);
            }
            return;
        }
        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
        this.zae(new ConnectionResult(4));
    }
}

