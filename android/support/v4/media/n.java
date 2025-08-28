package android.support.v4.media;

import android.os.Bundle;

public final class n implements Runnable {
    public final e b;
    public final String c;
    public final Bundle d;

    public n(String s, Bundle bundle0, e e0) {
        super();
        this.b = e0;
        this.c = s;
        this.d = bundle0;
    }

    @Override
    public void run() {
        this.b.onError(this.c, this.d, null);
    }
}

