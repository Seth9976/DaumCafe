package t4;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import u4.s;

public final class l1 implements p, q {
    public final boolean a;
    public m1 b;
    public final j zaa;

    public l1(j j0, boolean z) {
        super();
        this.zaa = j0;
        this.a = z;
    }

    @Override  // com.google.android.gms.common.api.p
    public final void onConnected(Bundle bundle0) {
        s.checkNotNull(this.b, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.b.onConnected(bundle0);
    }

    @Override  // com.google.android.gms.common.api.q
    public final void onConnectionFailed(ConnectionResult connectionResult0) {
        s.checkNotNull(this.b, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.b.zaa(connectionResult0, this.zaa, this.a);
    }

    @Override  // com.google.android.gms.common.api.p
    public final void onConnectionSuspended(int v) {
        s.checkNotNull(this.b, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.b.onConnectionSuspended(v);
    }

    public final void zaa(m1 m10) {
        this.b = m10;
    }
}

