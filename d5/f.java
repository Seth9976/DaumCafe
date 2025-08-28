package D5;

import H5.c;
import J4.b;
import android.os.Bundle;

public final class f implements b {
    public final g a;

    public f(g g0) {
        this.a = g0;
        super();
    }

    @Override  // J4.b
    public final void onEvent(String s, String s1, Bundle bundle0, long v) {
        if(s != null && D5.b.zze(s1)) {
            Bundle bundle1 = new Bundle();
            bundle1.putString("name", s1);
            bundle1.putLong("timestampInMillis", v);
            bundle1.putBundle("params", bundle0);
            ((c)this.a.a).onMessageTriggered(3, bundle1);
        }
    }
}

