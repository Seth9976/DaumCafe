package com.kakao.adfit.d;

import android.content.Context;
import kotlin.jvm.internal.A;

public final class e1 {
    public static final e1 a;

    static {
        e1.a = new e1();
    }

    private e1() {
        super();
    }

    public final d1 a(Context context0, d d0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(d0, "imageAsset");
        if(d0 instanceof n0) {
            return new m0(context0, ((n0)d0));
        }
        return d0 instanceof n ? new m(context0, ((n)d0)) : null;
    }
}

