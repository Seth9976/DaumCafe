package net.daum.android.cafe.external;

import android.net.Uri;
import kotlin.jvm.internal.s;

public abstract class q {
    public static final int $stable;
    public static final m Companion;
    public final Uri a;

    static {
        q.Companion = new m(null);
        q.$stable = 8;
    }

    public q(Uri uri0, s s0) {
        super();
        this.a = uri0;
    }

    public final Uri getUri() {
        return this.a;
    }
}

