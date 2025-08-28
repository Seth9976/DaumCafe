package com.kakao.adfit.ads.ba;

import android.content.Context;
import android.widget.RelativeLayout;
import com.kakao.adfit.a.m;
import java.util.concurrent.atomic.AtomicBoolean;

class a {
    private final RelativeLayout a;
    private m b;
    private m c;
    private final AtomicBoolean d;

    public a(RelativeLayout relativeLayout0) {
        super();
        this.b = null;
        this.c = null;
        this.d = new AtomicBoolean(false);
        this.a = relativeLayout0;
    }

    public m a(Context context0) {
        m m0 = this.c;
        if(m0 != null) {
            m0.destroy();
        }
        m m1 = new m(context0);
        this.c = m1;
        return m1;
    }

    public void a() {
        if(this.d.getAndSet(true)) {
            return;
        }
        m m0 = this.c;
        if(m0 != null) {
            m0.destroy();
            this.c = null;
        }
        m m1 = this.b;
        if(m1 != null) {
            this.a.removeView(m1);
            this.b.destroy();
            this.b = null;
        }
    }

    public void a(m m0) {
        if(this.c != m0) {
            return;
        }
        this.a.addView(m0);
        m m1 = this.b;
        if(m1 != null) {
            this.a.removeView(m1);
            this.b.destroy();
        }
        this.b = m0;
        this.c = null;
    }

    public m[] b() {
        return new m[]{this.c, this.b};
    }

    public boolean c() {
        return this.d.get();
    }
}

