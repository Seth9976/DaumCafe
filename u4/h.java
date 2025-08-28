package u4;

import com.google.android.gms.common.ConnectionResult;
import t4.q;

public final class H implements d {
    public final q b;

    public H(q q0) {
        super();
        this.b = q0;
    }

    @Override  // u4.d
    public final void onConnectionFailed(ConnectionResult connectionResult0) {
        this.b.onConnectionFailed(connectionResult0);
    }
}

