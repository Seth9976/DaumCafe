package com.kakao.adfit.d;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.jvm.internal.A;

public class m implements d1 {
    private final u0 a;
    private final u0 b;
    private final u0 c;

    public m(Context context0, n n0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(n0, "imageAsset");
        this(context0, n0.d(), n0.c(), n0.f(), n0.e());
    }

    public m(Context context0, b r0$b0, Bitmap bitmap0, Bitmap bitmap1, Bitmap bitmap2) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(r0$b0, "custom");
        A.checkNotNullParameter(bitmap0, "backgroundImageBitmap");
        A.checkNotNullParameter(bitmap1, "textImageBitmap");
        super();
        this.a = new u0(context0, bitmap0, r0$b0.a());
        this.b = new u0(context0, bitmap1, r0$b0.c());
        this.c = r0$b0.b() == null || bitmap2 == null ? null : new u0(context0, bitmap2, r0$b0.b());
    }

    public final u0 a() {
        return this.a;
    }

    public final u0 b() {
        return this.c;
    }

    public final u0 c() {
        return this.b;
    }
}

