package net.daum.android.cafe.util;

import android.content.Context;
import n4.b;

public final class a implements Runnable {
    public final Context b;
    public final Runnable c;

    public a(Context context0, Runnable runnable0) {
        super();
        this.b = context0;
        this.c = runnable0;
    }

    @Override
    public final void run() {
        n4.a a0;
        try {
            a0 = b.getAdvertisingIdInfo(this.b);
            if(a0 != null) {
                goto label_2;
            }
        }
        catch(Throwable unused_ex) {
        }
        return;
    label_2:
        net.daum.android.cafe.util.b.setGoogleAdid(a0);
        this.c.run();
    }
}

