package com.kakao.adfit.p;

import com.kakao.adfit.common.volley.VolleyError;

public class a implements g {
    private int a;
    private int b;
    private final int c;
    private final float d;

    public a() {
        this(2500, 1, 1.0f);
    }

    public a(int v, int v1, float f) {
        super();
        this.a = v;
        this.c = v1;
        this.d = f;
    }

    @Override  // com.kakao.adfit.p.g
    public int a() {
        return this.a;
    }

    @Override  // com.kakao.adfit.p.g
    public void a(VolleyError volleyError0) {
        ++this.b;
        this.a = (int)(this.d * ((float)this.a) + ((float)this.a));
        if(!this.c()) {
            throw volleyError0;
        }
    }

    @Override  // com.kakao.adfit.p.g
    public int b() {
        return this.b;
    }

    public boolean c() {
        return this.b <= this.c;
    }
}

