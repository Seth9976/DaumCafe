package com.kakao.adfit.common.volley;

public class g {
    public interface a {
        void a(VolleyError arg1);
    }

    public interface b {
        void a(Object arg1);
    }

    public final Object a;
    public final com.kakao.adfit.common.volley.a.a b;
    public final VolleyError c;
    public boolean d;

    private g(VolleyError volleyError0) {
        super();
        this.d = false;
        this.a = null;
        this.b = null;
        this.c = volleyError0;
    }

    private g(Object object0, com.kakao.adfit.common.volley.a.a a$a0) {
        super();
        this.d = false;
        this.a = object0;
        this.b = a$a0;
        this.c = null;
    }

    public static g a(VolleyError volleyError0) {
        return new g(volleyError0);
    }

    public static g a(Object object0, com.kakao.adfit.common.volley.a.a a$a0) {
        return new g(object0, a$a0);
    }

    public boolean a() {
        return this.c == null;
    }
}

