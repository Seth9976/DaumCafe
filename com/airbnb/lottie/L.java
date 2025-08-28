package com.airbnb.lottie;

import android.content.Context;
import java.util.concurrent.Callable;
import q2.g;
import u2.h;

public final class l implements Callable {
    public final int b;
    public final Context c;
    public final String d;
    public final String e;

    public l(Context context0, int v, String s, String s1) {
        this.b = v;
        this.c = context0;
        this.d = s;
        this.e = s1;
        super();
    }

    @Override
    public final Object call() {
        if(this.b != 0) {
            h h0 = c.networkFetcher(this.c);
            String s = this.e;
            Object object0 = h0.fetchSync(this.c, this.d, s);
            if(s != null && ((J)object0).getValue() != null) {
                g.getInstance().put(s, ((j)((J)object0).getValue()));
            }
            return object0;
        }
        return r.fromAssetSync(this.c, this.d, this.e);
    }
}

