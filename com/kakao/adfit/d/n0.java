package com.kakao.adfit.d;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.jvm.internal.A;

public final class n0 extends d {
    private final h c;
    private final Bitmap d;
    private final Bitmap e;
    private final Bitmap f;
    private final List g;

    public n0(h r0$h0, Bitmap bitmap0, Bitmap bitmap1, Bitmap bitmap2, List list0) {
        A.checkNotNullParameter(r0$h0, "motion");
        A.checkNotNullParameter(bitmap0, "videoImageBitmap");
        A.checkNotNullParameter(bitmap1, "backgroundImageBitmap");
        A.checkNotNullParameter(bitmap2, "textImageBitmap");
        A.checkNotNullParameter(list0, "objectImageBitmaps");
        super(r0$h0.e(), bitmap2, null);
        this.c = r0$h0;
        this.d = bitmap0;
        this.e = bitmap1;
        this.f = bitmap2;
        this.g = list0;
    }

    public final Bitmap c() {
        return this.e;
    }

    public final h d() {
        return this.c;
    }

    public final List e() {
        return this.g;
    }

    public final Bitmap f() {
        return this.f;
    }

    public final Bitmap g() {
        return this.d;
    }
}

