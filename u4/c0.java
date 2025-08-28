package u4;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

public final class c0 extends O {
    public final h e;

    public c0(h h0, int v, Bundle bundle0) {
        this.e = h0;
        super(h0, v, null);
    }

    @Override  // u4.O
    public final void b(ConnectionResult connectionResult0) {
        this.e.getClass();
        this.e.q.onReportServiceBinding(connectionResult0);
        this.e.e(connectionResult0);
    }

    @Override  // u4.O
    public final boolean c() {
        this.e.q.onReportServiceBinding(ConnectionResult.RESULT_SUCCESS);
        return true;
    }
}

