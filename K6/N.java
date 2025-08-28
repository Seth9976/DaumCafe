package k6;

import N4.c;
import N4.j;
import android.content.Context;
import android.content.Intent;
import androidx.glance.session.m;
import androidx.privacysandbox.ads.adservices.adid.b;

public final class n implements c {
    public final Context b;
    public final Intent c;
    public final boolean d;

    public n(Context context0, Intent intent0, boolean z) {
        super();
        this.b = context0;
        this.c = intent0;
        this.d = z;
    }

    @Override  // N4.c
    public final Object then(j j0) {
        return ((int)(((Integer)j0.getResult()))) == 402 ? o.a(this.b, this.c, this.d).continueWith(new b(0), new m(13)) : j0;
    }
}

