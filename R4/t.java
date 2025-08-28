package r4;

import android.os.Bundle;
import com.google.android.gms.cloudmessaging.zzs;

public final class t extends u {
    public final int e;

    public t(int v, int v1, Bundle bundle0, int v2) {
        this.e = v2;
        super(v, v1, bundle0);
    }

    @Override  // r4.u
    public final void a(Bundle bundle0) {
        if(this.e != 0) {
            Bundle bundle1 = bundle0.getBundle("data");
            if(bundle1 == null) {
                bundle1 = Bundle.EMPTY;
            }
            this.d(bundle1);
            return;
        }
        if(bundle0.getBoolean("ack", false)) {
            this.d(null);
            return;
        }
        this.c(new zzs(4, "Invalid response to one way request", null));
    }

    @Override  // r4.u
    public final boolean b() {
        return this.e == 0;
    }
}

