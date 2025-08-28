package com.kakao.adfit.n;

import android.content.Context;
import kotlin.jvm.internal.A;

public final class a0 {
    public static final a0 a;
    private static boolean b;

    static {
        a0.a = new a0();
    }

    private a0() {
        super();
    }

    private final void a(Context context0) {
        if(!y.a(context0)) {
            throw new SecurityException("Ensure that you add the INTERNET, ACCESS_NETWORK_STATE in your AndroidManifest.xml");
        }
        f.a.b(context0);
        b.a.a(context0);
        com.kakao.adfit.f.f.a.c(context0);
    }

    public final void b(Context context0) {
        A.checkNotNullParameter(context0, "context");
        if(!a0.b) {
            a0.b = true;
            this.a(context0);
        }
    }
}

