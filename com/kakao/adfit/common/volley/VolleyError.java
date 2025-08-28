package com.kakao.adfit.common.volley;

import com.kakao.adfit.p.d;

public class VolleyError extends Exception {
    public final d a;
    private long b;

    public VolleyError() {
        this.a = null;
    }

    public VolleyError(d d0) {
        this.a = d0;
    }

    public VolleyError(String s) {
        super(s);
        this.a = null;
    }

    public VolleyError(Throwable throwable0) {
        super(throwable0);
        this.a = null;
    }

    public void a(long v) {
        this.b = v;
    }
}

