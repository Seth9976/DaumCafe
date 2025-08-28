package u4;

import com.google.android.gms.common.ConnectionResult;

public final class f implements e {
    public final h a;

    public f(h h0) {
        this.a = h0;
        super();
    }

    @Override  // u4.e
    public final void onReportServiceBinding(ConnectionResult connectionResult0) {
        h h0 = this.a;
        if(connectionResult0.isSuccess()) {
            h0.getRemoteService(null, h0.b());
            return;
        }
        d d0 = h0.w;
        if(d0 != null) {
            d0.onConnectionFailed(connectionResult0);
        }
    }
}

