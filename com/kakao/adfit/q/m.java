package com.kakao.adfit.q;

import com.kakao.adfit.common.volley.e;
import com.kakao.adfit.common.volley.g.a;
import com.kakao.adfit.common.volley.g.b;
import com.kakao.adfit.common.volley.g;
import com.kakao.adfit.p.d;
import java.io.UnsupportedEncodingException;

public class m extends e {
    private final Object q;
    private b r;

    public m(int v, String s, b g$b0, a g$a0) {
        super(v, s, g$a0);
        this.q = new Object();
        this.r = g$b0;
    }

    public m(String s, b g$b0, a g$a0) {
        this(0, s, g$b0, g$a0);
    }

    @Override  // com.kakao.adfit.common.volley.e
    public g a(d d0) {
        try {
            String s = com.kakao.adfit.q.e.a(d0.c);
            return g.a(new String(d0.b, s), com.kakao.adfit.q.e.a(d0));
        }
        catch(UnsupportedEncodingException unused_ex) {
            return g.a(new String(d0.b), com.kakao.adfit.q.e.a(d0));
        }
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
        this.d(((String)object0));
    }

    public void d(String s) {
        __monitor_enter(this.q);
        b g$b0 = this.r;
        __monitor_exit(this.q);
        if(g$b0 != null) {
            g$b0.a(s);
        }
    }
}

