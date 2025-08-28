package x;

import android.os.Bundle;

public final class g implements Runnable {
    public final Bundle b;
    public final j c;

    public g(j j0, Bundle bundle0) {
        super();
        this.c = j0;
        this.b = bundle0;
    }

    @Override
    public void run() {
        this.c.b.onMessageChannelReady(this.b);
    }
}

