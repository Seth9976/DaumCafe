package com.kakao.adfit.d;

public abstract class t1 {
    private boolean a;

    public t1() {
        super();
        this.a = true;
    }

    public final boolean a() {
        return this.a;
    }

    public abstract void b();

    public final void c() {
        if(this.a) {
            this.a = false;
            this.b();
        }
    }
}

