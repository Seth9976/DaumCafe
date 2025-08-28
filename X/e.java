package x;

import android.os.Bundle;

public final class e implements Runnable {
    public final int b;
    public final Bundle c;
    public final j d;

    public e(j j0, int v, Bundle bundle0) {
        super();
        this.d = j0;
        this.b = v;
        this.c = bundle0;
    }

    @Override
    public void run() {
        this.d.b.onNavigationEvent(this.b, this.c);
    }
}

