package com.airbnb.lottie;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

public final class n implements Callable {
    public final WeakReference b;
    public final Context c;
    public final int d;
    public final String e;

    public n(WeakReference weakReference0, Context context0, int v, String s) {
        super();
        this.b = weakReference0;
        this.c = context0;
        this.d = v;
        this.e = s;
    }

    @Override
    public final Object call() {
        Context context0 = (Context)this.b.get();
        if(context0 == null) {
            context0 = this.c;
        }
        return r.fromRawResSync(context0, this.d, this.e);
    }
}

