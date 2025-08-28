package J5;

import C5.d;
import C5.f;
import android.os.Bundle;

public final class e implements a {
    public final d b;

    public e(d d0) {
        super();
        this.b = d0;
    }

    @Override  // J5.a
    public void logEvent(String s, Bundle bundle0) {
        ((f)this.b).logEvent("clx", s, bundle0);
    }
}

