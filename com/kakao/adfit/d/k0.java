package com.kakao.adfit.d;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.kakao.adfit.n.k;
import kotlin.jvm.internal.A;

public final class k0 extends t1 implements c {
    private final ImageView b;
    private final int c;
    private final int d;
    private k e;

    public k0(ImageView imageView0, b x0$b0, int v, int v1, v0 v00) {
        A.checkNotNullParameter(imageView0, "view");
        A.checkNotNullParameter(v00, "imageLoader");
        super();
        this.b = imageView0;
        this.c = v;
        this.d = v1;
        if(x0$b0 != null) {
            v00.a(x0$b0.b(), this);
            return;
        }
        if(v != 0) {
            imageView0.setImageResource(v);
        }
    }

    @Override  // com.kakao.adfit.d.v0$c
    public void a(String s) {
        A.checkNotNullParameter(s, "url");
    }

    @Override  // com.kakao.adfit.d.v0$c
    public void a(String s, Bitmap bitmap0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(bitmap0, "image");
        this.e = null;
        this.b.setImageBitmap(bitmap0);
    }

    @Override  // com.kakao.adfit.d.v0$c
    public void a(String s, k k0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(k0, "loadingDisposer");
        this.e = k0;
        int v = this.c;
        if(v != 0) {
            this.b.setImageResource(v);
        }
    }

    @Override  // com.kakao.adfit.d.v0$c
    public void a(String s, Exception exception0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(exception0, "e");
        this.e = null;
        int v = this.d;
        if(v != 0) {
            this.b.setImageResource(v);
        }
    }

    @Override  // com.kakao.adfit.d.t1
    public void b() {
        k k0 = this.e;
        if(k0 != null) {
            k0.a();
        }
        this.e = null;
    }
}

