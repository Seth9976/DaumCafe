package x;

import android.os.Bundle;

public final class h implements Runnable {
    public final String b;
    public final Bundle c;
    public final j d;

    public h(j j0, String s, Bundle bundle0) {
        super();
        this.d = j0;
        this.b = s;
        this.c = bundle0;
    }

    @Override
    public void run() {
        this.d.b.onPostMessage(this.b, this.c);
    }
}

