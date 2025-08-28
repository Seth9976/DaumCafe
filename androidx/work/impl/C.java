package androidx.work.impl;

import A1.a;
import B1.b;
import C1.d;
import kotlin.jvm.internal.A;

public final class c implements a {
    public c() {
        super();
    }

    @Override  // A1.a
    public void onPostMigrate(b b0) {
        a.super.onPostMigrate(b0);
    }

    @Override  // A1.a
    public void onPostMigrate(d d0) {
        A.checkNotNullParameter(d0, "db");
        d0.execSQL("UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0");
    }
}

