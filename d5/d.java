package D5;

import H5.c;
import J4.b;
import android.os.Bundle;

public final class d implements b {
    public final e a;

    public d(e e0) {
        this.a = e0;
        super();
    }

    @Override  // J4.b
    public final void onEvent(String s, String s1, Bundle bundle0, long v) {
        e e0 = this.a;
        if(!e0.a.contains(s1)) {
            return;
        }
        Bundle bundle1 = new Bundle();
        bundle1.putString("events", D5.b.zza(s1));
        ((c)e0.b).onMessageTriggered(2, bundle1);
    }
}

