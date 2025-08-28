package com.kakao.adfit.q;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.widget.ImageView.ScaleType;
import com.kakao.adfit.common.volley.ParseError;
import com.kakao.adfit.common.volley.e.c;
import com.kakao.adfit.common.volley.e;
import com.kakao.adfit.common.volley.g.a;
import com.kakao.adfit.common.volley.g.b;
import com.kakao.adfit.common.volley.g;
import com.kakao.adfit.common.volley.h;
import com.kakao.adfit.p.d;

public class i extends e {
    private final Object q;
    private b r;
    private final Bitmap.Config s;
    private final int t;
    private final int u;
    private final ImageView.ScaleType v;
    private static final Object w;

    static {
        i.w = new Object();
    }

    public i(String s, b g$b0, int v, int v1, ImageView.ScaleType imageView$ScaleType0, Bitmap.Config bitmap$Config0, a g$a0) {
        super(0, s, g$a0);
        this.q = new Object();
        this.a(new com.kakao.adfit.p.a(1000, 2, 2.0f));
        this.r = g$b0;
        this.s = bitmap$Config0;
        this.t = v;
        this.u = v1;
        this.v = imageView$ScaleType0;
    }

    public static int a(int v, int v1, int v2, int v3) {
        double f = Math.min(((double)v) / ((double)v2), ((double)v1) / ((double)v3));
        float f1;
        for(f1 = 1.0f; ((double)(2.0f * f1)) <= f; f1 *= 2.0f) {
        }
        return (int)f1;
    }

    private static int a(int v, int v1, int v2, int v3, ImageView.ScaleType imageView$ScaleType0) {
        if(v == 0 && v1 == 0) {
            return v2;
        }
        if(imageView$ScaleType0 == ImageView.ScaleType.FIT_XY) {
            return v == 0 ? v2 : v;
        }
        if(v == 0) {
            return (int)(((double)v2) * (((double)v1) / ((double)v3)));
        }
        if(v1 == 0) {
            return v;
        }
        double f = ((double)v3) / ((double)v2);
        if(imageView$ScaleType0 == ImageView.ScaleType.CENTER_CROP) {
            return ((double)v) * f < ((double)v1) ? ((int)(((double)v1) / f)) : v;
        }
        return ((double)v) * f > ((double)v1) ? ((int)(((double)v1) / f)) : v;
    }

    @Override  // com.kakao.adfit.common.volley.e
    public g a(d d0) {
        g g0;
        Object object0 = i.w;
        __monitor_enter(object0);
        try {
            try {
                g0 = this.b(d0);
                goto label_11;
            }
            catch(OutOfMemoryError outOfMemoryError0) {
            }
            h.c("Caught OOM for %d byte image, url=%s", new Object[]{((int)d0.b.length), this.q()});
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return g.a(new ParseError(outOfMemoryError0));
    label_11:
        __monitor_exit(object0);
        return g0;
    }

    @Override  // com.kakao.adfit.common.volley.e
    public void a() {
        super.a();
        __monitor_enter(this.q);
        this.r = null;
        __monitor_exit(this.q);
    }

    public void a(Bitmap bitmap0) {
        __monitor_enter(this.q);
        b g$b0 = this.r;
        __monitor_exit(this.q);
        if(g$b0 != null) {
            g$b0.a(bitmap0);
        }
    }

    @Override  // com.kakao.adfit.common.volley.e
    public void a(Object object0) {
        this.a(((Bitmap)object0));
    }

    private g b(d d0) {
        Bitmap bitmap0;
        byte[] arr_b = d0.b;
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        if(this.t == 0 && this.u == 0) {
            bitmapFactory$Options0.inPreferredConfig = this.s;
            bitmap0 = BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length, bitmapFactory$Options0);
            return bitmap0 == null ? g.a(new ParseError(d0)) : g.a(bitmap0, com.kakao.adfit.q.e.a(d0));
        }
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length, bitmapFactory$Options0);
        int v = bitmapFactory$Options0.outWidth;
        int v1 = bitmapFactory$Options0.outHeight;
        int v2 = i.a(this.t, this.u, v, v1, this.v);
        int v3 = i.a(this.u, this.t, v1, v, this.v);
        bitmapFactory$Options0.inJustDecodeBounds = false;
        bitmapFactory$Options0.inSampleSize = i.a(v, v1, v2, v3);
        bitmap0 = BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length, bitmapFactory$Options0);
        if(bitmap0 != null && (bitmap0.getWidth() > v2 || bitmap0.getHeight() > v3)) {
            Bitmap bitmap1 = Bitmap.createScaledBitmap(bitmap0, v2, v3, true);
            bitmap0.recycle();
            bitmap0 = bitmap1;
        }
        return bitmap0 == null ? g.a(new ParseError(d0)) : g.a(bitmap0, com.kakao.adfit.q.e.a(d0));
    }

    @Override  // com.kakao.adfit.common.volley.e
    public c m() {
        return c.c;
    }
}

