package com.kakao.adfit.d;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.A;

public final class j0 implements w {
    private final s a;
    private Drawable b;
    private final int c;
    private final int d;

    public j0(s s0, b x0$b0) {
        A.checkNotNullParameter(s0, "view");
        A.checkNotNullParameter(x0$b0, "image");
        super();
        this.a = s0;
        this.c = x0$b0.c();
        this.d = x0$b0.a();
    }

    public void a(Drawable drawable0) {
        if(!A.areEqual(this.b, drawable0)) {
            this.b = drawable0;
            this.a.updateImageAdImage();
        }
    }

    @Override  // com.kakao.adfit.d.t
    public int c() {
        return this.d;
    }

    @Override  // com.kakao.adfit.d.t
    public int e() {
        return this.c;
    }

    @Override  // com.kakao.adfit.d.x
    public int i() {
        return 1;
    }

    @Override  // com.kakao.adfit.d.t
    public Drawable l() {
        return this.b;
    }
}

