package com.kakao.adfit.d;

import W7.d;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.kakao.adfit.ads.R.string;
import com.kakao.adfit.n.k;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public final class a extends t1 implements c {
    private final ImageView b;
    private final int c;
    private final int d;
    private k e;
    private final int f;
    private final int g;

    public a(ImageView imageView0, b x0$b0, int v, int v1, v0 v00) {
        A.checkNotNullParameter(imageView0, "view");
        A.checkNotNullParameter(v00, "imageLoader");
        super();
        this.b = imageView0;
        this.c = v;
        this.d = v1;
        CharSequence charSequence0 = imageView0.getContentDescription();
        if(charSequence0 == null || T.isBlank(charSequence0)) {
            imageView0.setContentDescription(imageView0.getResources().getString(string.adfit_ad_info_description));
        }
        if(x0$b0 != null) {
            this.f = x0$b0.c();
            this.g = x0$b0.a();
            v00.a(x0$b0.b(), this);
            return;
        }
        this.f = 0;
        this.g = 0;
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
        public static final class com.kakao.adfit.d.a.a extends BitmapDrawable {
            final int a;
            final int b;

            public com.kakao.adfit.d.a.a(Bitmap bitmap0, int v, int v1, Resources resources0) {
                this.a = v;
                this.b = v1;
                super(resources0, bitmap0);
            }

            @Override  // android.graphics.drawable.BitmapDrawable
            public int getIntrinsicHeight() {
                return this.b;
            }

            @Override  // android.graphics.drawable.BitmapDrawable
            public int getIntrinsicWidth() {
                return this.a;
            }
        }

        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(bitmap0, "image");
        this.e = null;
        if(this.f > 0 && (this.g > 0 && ((float)this.f) / ((float)this.g) == ((float)bitmap0.getWidth()) / ((float)bitmap0.getHeight()))) {
            float f = this.b.getContext().getResources().getDisplayMetrics().density;
            com.kakao.adfit.d.a.a a$a0 = new com.kakao.adfit.d.a.a(bitmap0, d.roundToInt(((float)this.f) * f), d.roundToInt(((float)this.g) * f), this.b.getResources());
            this.b.setImageDrawable(a$a0);
            return;
        }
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

