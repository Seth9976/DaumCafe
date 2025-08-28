package com.kakao.adfit.d;

import android.graphics.Bitmap;
import kotlin.jvm.internal.s;

public abstract class d {
    private final com.kakao.adfit.d.r0.d a;
    private final Bitmap b;

    private d(com.kakao.adfit.d.r0.d r0$d0, Bitmap bitmap0) {
        super();
        this.a = r0$d0;
        this.b = bitmap0;
    }

    public d(com.kakao.adfit.d.r0.d r0$d0, Bitmap bitmap0, s s0) {
        this(r0$d0, bitmap0);
    }

    public final com.kakao.adfit.d.r0.d a() {
        return this.a;
    }

    public final Bitmap b() {
        return this.b;
    }
}

