package com.kakao.adfit.d;

import android.graphics.drawable.Drawable;
import android.view.Surface;

public interface d0 {
    public static abstract class a {
        public static int a(d0 d00) {
            return d00.e() - d00.B();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class b extends Enum {
        public static final enum b a;
        public static final enum b b;
        public static final enum b c;
        public static final enum b d;
        public static final enum b e;
        public static final enum b f;
        public static final enum b g;
        private static final b[] h;

        static {
            b.a = new b("IDLE", 0);
            b.b = new b("INITIALIZED", 1);
            b.c = new b("LOADING", 2);
            b.d = new b("PLAYING", 3);
            b.e = new b("PAUSED", 4);
            b.f = new b("COMPLETED", 5);
            b.g = new b("ERROR", 6);
            b.h = new b[]{b.a, b.b, b.c, b.d, b.e, b.f, b.g};
        }

        private b(String s, int v) {
            super(s, v);
        }

        private static final b[] a() [...] // Inlined contents

        public static b valueOf(String s) {
            return (b)Enum.valueOf(b.class, s);
        }

        public static b[] values() {
            return (b[])b.h.clone();
        }
    }

    Drawable A();

    int B();

    b a();

    void a(float arg1);

    void a(Surface arg1);

    boolean c();

    int e();

    void g();

    int getVideoHeight();

    int getVideoWidth();

    void h();

    int j();

    void l();

    void m();

    void pause();

    void play();

    void s();

    void t();

    boolean u();

    float y();

    boolean z();
}

