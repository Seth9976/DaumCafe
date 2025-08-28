package k6;

import N4.j;
import android.content.Intent;

public final class l implements P {
    public final m a;

    public l(m m0) {
        super();
        this.a = m0;
    }

    @Override  // k6.P
    public j handle(Intent intent0) {
        return this.a.c(intent0);
    }
}

