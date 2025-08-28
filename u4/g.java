package u4;

import android.os.Bundle;
import t4.h;

public final class G implements c {
    public final h b;

    public G(h h0) {
        super();
        this.b = h0;
    }

    @Override  // u4.c
    public final void onConnected(Bundle bundle0) {
        this.b.onConnected(bundle0);
    }

    @Override  // u4.c
    public final void onConnectionSuspended(int v) {
        this.b.onConnectionSuspended(v);
    }
}

