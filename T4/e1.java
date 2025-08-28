package t4;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.api.r;

public final class e1 implements q {
    public final f1 a;
    public final int zaa;
    public final r zab;
    public final q zac;

    public e1(f1 f10, int v, r r0, q q0) {
        this.a = f10;
        super();
        this.zaa = v;
        this.zab = r0;
        this.zac = q0;
    }

    @Override  // com.google.android.gms.common.api.q
    public final void onConnectionFailed(ConnectionResult connectionResult0) {
        Log.d("AutoManageHelper", "beginFailureResolution for " + connectionResult0);
        this.a.zah(connectionResult0, this.zaa);
    }
}

