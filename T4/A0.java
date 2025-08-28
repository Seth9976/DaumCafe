package t4;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.q;

public final class a0 implements q {
    public final x a;

    public a0(x x0) {
        super();
        this.a = x0;
    }

    @Override  // com.google.android.gms.common.api.q
    public final void onConnectionFailed(ConnectionResult connectionResult0) {
        Status status0 = new Status(8);
        this.a.setResult(status0);
    }
}

