package com.kakao.adfit.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.A;

public final class u0 {
    private final Drawable a;
    private final int b;
    private final int c;

    public u0(Context context0, Bitmap bitmap0, d r0$d0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(bitmap0, "bitmap");
        A.checkNotNullParameter(r0$d0, "image");
        this(new BitmapDrawable(context0.getResources(), bitmap0), r0$d0.d(), r0$d0.a());
    }

    public u0(Drawable drawable0, int v, int v1) {
        A.checkNotNullParameter(drawable0, "imageDrawable");
        super();
        this.a = drawable0;
        this.b = v;
        this.c = v1;
    }

    public final int a() {
        return this.c;
    }

    public final Drawable b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }
}

