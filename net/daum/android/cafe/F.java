package net.daum.android.cafe;

import android.app.Activity;
import dagger.internal.d;
import n7.a;

public final class f implements t0 {
    public final F a;
    public final n b;
    public Activity c;

    public f(F f0, n n0) {
        super();
        this.a = f0;
        this.b = n0;
    }

    @Override  // net.daum.android.cafe.t0
    public a activity(Activity activity0) {
        return this.activity(activity0);
    }

    public f activity(Activity activity0) {
        this.c = (Activity)d.checkNotNull(activity0);
        return this;
    }

    @Override  // net.daum.android.cafe.t0
    public k7.a build() {
        return this.build();
    }

    public u0 build() {
        d.checkBuilderRequirement(this.c, Activity.class);
        return new k(this.a, this.b, this.c);
    }
}

