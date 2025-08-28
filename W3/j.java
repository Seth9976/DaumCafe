package w3;

import com.google.android.exoplayer2.drm.b;
import com.google.android.exoplayer2.drm.e;
import j4.a;

public final class j implements v {
    public final b a;

    public j(b b0) {
        super();
        this.a = b0;
    }

    @Override  // w3.v
    public void onEvent(e e0, byte[] arr_b, int v, int v1, byte[] arr_b1) {
        ((k)a.checkNotNull(this.a.t)).obtainMessage(v, arr_b).sendToTarget();
    }
}

