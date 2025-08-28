package com.kakao.adfit.q;

import com.kakao.adfit.common.volley.e;
import com.kakao.adfit.common.volley.g.a;
import com.kakao.adfit.common.volley.g.b;
import com.kakao.adfit.common.volley.h;
import java.io.UnsupportedEncodingException;

public abstract class j extends e {
    private final Object q;
    private b r;
    private final String s;
    private static final String t = "application/json; charset=utf-8";

    public j(int v, String s, String s1, b g$b0, a g$a0) {
        super(v, s, g$a0);
        this.q = new Object();
        this.r = g$b0;
        this.s = s1;
    }

    @Override  // com.kakao.adfit.common.volley.e
    public void a() {
        super.a();
        __monitor_enter(this.q);
        this.r = null;
        __monitor_exit(this.q);
    }

    @Override  // com.kakao.adfit.common.volley.e
    public void a(Object object0) {
        __monitor_enter(this.q);
        b g$b0 = this.r;
        __monitor_exit(this.q);
        if(g$b0 != null) {
            g$b0.a(object0);
        }
    }

    @Override  // com.kakao.adfit.common.volley.e
    public byte[] b() {
        try {
            return this.s == null ? null : this.s.getBytes("utf-8");
        }
        catch(UnsupportedEncodingException unused_ex) {
            h.e("Unsupported Encoding while trying to get the bytes of %s using %s", new Object[]{this.s, "utf-8"});
            return null;
        }
    }

    @Override  // com.kakao.adfit.common.volley.e
    public String c() {
        return j.t;
    }

    @Override  // com.kakao.adfit.common.volley.e
    public byte[] j() {
        return this.b();
    }
}

