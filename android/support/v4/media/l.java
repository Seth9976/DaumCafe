package android.support.v4.media;

import android.os.Bundle;

public final class l implements Runnable {
    public final u b;
    public final String c;
    public final Bundle d;

    public l(String s, Bundle bundle0, u u0) {
        super();
        this.b = u0;
        this.c = s;
        this.d = bundle0;
    }

    @Override
    public void run() {
        this.b.onError(this.c, this.d);
    }
}

