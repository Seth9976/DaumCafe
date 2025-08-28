package com.kakao.adfit.b;

import android.content.Context;
import android.os.Bundle;
import com.kakao.adfit.ads.AdListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.text.T;

public final class b implements com.kakao.adfit.a.b {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    private final c a;
    private final Context b;
    private String c;
    private String d;
    private final U7.a e;
    private boolean f;
    private String g;
    private final Map h;
    private AdListener i;
    private int j;
    private long k;
    private int l;
    public static final a m;

    static {
        b.m = new a(null);
    }

    public b(c c0) {
        static final class com.kakao.adfit.b.b.b extends Lambda implements U7.a {
            final b a;

            public com.kakao.adfit.b.b.b(b b0) {
                this.a = b0;
                super(0);
            }

            // 去混淆评级： 低(40)
            public final Boolean a() {
                return !b.a(this.a).c() || !b.a(this.a).g() || !b.a(this.a).h() || !b.a(this.a).b() ? false : true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.a();
            }
        }

        A.checkNotNullParameter(c0, "view");
        super();
        this.a = c0;
        Context context0 = c0.a().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "view.context.applicationContext");
        this.b = context0;
        this.c = "https://display.ad.daum.net/sdk/banner";
        this.e = new com.kakao.adfit.b.b.b(this);
        String s = c0.a().getPackageName();
        A.checkNotNullExpressionValue(s, "view.context.packageName");
        this.g = s;
        this.h = new LinkedHashMap();
        this.k = 60000L;
        this.l = 3000;
    }

    public static final c a(b b0) {
        return b0.a;
    }

    @Override  // com.kakao.adfit.a.b
    public Context a() {
        return this.b;
    }

    public void a(int v) {
        com.kakao.adfit.a.b.a.a(this, v);
    }

    public void a(long v) {
        if(this.j()) {
            v = Math.max(v, 0L);
        }
        else if(v <= 0L) {
            v = 0L;
        }
        else if(v <= 30000L) {
            v = 30000L;
        }
        else if(v >= 120000L) {
            v = 120000L;
        }
        this.k = v;
    }

    public void a(AdListener adListener0) {
        this.i = adListener0;
    }

    public void a(String s) {
        if(s != null && !T.isBlank(s) == 1) {
            this.d = s;
        }
    }

    public void a(String s, String s1) {
        com.kakao.adfit.a.b.a.a(this, s, s1);
    }

    public void a(boolean z) {
        this.f = z;
    }

    @Override  // com.kakao.adfit.a.b
    public int b() {
        return this.j;
    }

    public void b(int v) {
        this.j = v;
    }

    @Override  // com.kakao.adfit.a.b
    public String c() {
        return this.c;
    }

    public void c(int v) {
        this.l = Math.max(v, 1000);
    }

    @Override  // com.kakao.adfit.a.b
    public Map d() {
        return this.h;
    }

    @Override  // com.kakao.adfit.a.b
    public long e() {
        return this.k;
    }

    @Override  // com.kakao.adfit.a.b
    public U7.a f() {
        return this.e;
    }

    @Override  // com.kakao.adfit.a.b
    public String g() {
        return this.g;
    }

    @Override  // com.kakao.adfit.a.b
    public String h() {
        return this.k();
    }

    @Override  // com.kakao.adfit.a.b
    public AdListener i() {
        return this.i;
    }

    @Override  // com.kakao.adfit.a.b
    public boolean j() {
        return this.f;
    }

    public String k() {
        return this.d;
    }

    public Bundle l() {
        return com.kakao.adfit.a.b.a.a(this);
    }

    public int m() {
        return this.l;
    }

    public void n() {
        com.kakao.adfit.a.b.a.b(this);
    }

    public void o() {
        com.kakao.adfit.a.b.a.c(this);
    }
}

