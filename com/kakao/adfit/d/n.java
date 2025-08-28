package com.kakao.adfit.d;

import android.graphics.Bitmap;
import kotlin.jvm.internal.A;

public final class n extends d {
    private final b c;
    private final Bitmap d;
    private final Bitmap e;
    private final Bitmap f;

    public n(b r0$b0, Bitmap bitmap0, Bitmap bitmap1, Bitmap bitmap2) {
        A.checkNotNullParameter(r0$b0, "custom");
        A.checkNotNullParameter(bitmap0, "backgroundImageBitmap");
        A.checkNotNullParameter(bitmap1, "textImageBitmap");
        super(r0$b0.c(), bitmap1, null);
        this.c = r0$b0;
        this.d = bitmap0;
        this.e = bitmap1;
        this.f = bitmap2;
    }

    public final Bitmap c() {
        return this.d;
    }

    public final b d() {
        return this.c;
    }

    public final Bitmap e() {
        return this.f;
    }

    public final Bitmap f() {
        return this.e;
    }
}

