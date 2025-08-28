package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.ArrayList;

public final class g {
    public final q a;
    public ArrayList b;
    public g c;
    public g d;

    public g(q q0) {
        super();
        this.d = this;
        this.c = this;
        this.a = q0;
    }

    public void add(Object object0) {
        if(this.b == null) {
            this.b = new ArrayList();
        }
        this.b.add(object0);
    }

    public Object removeLast() {
        int v = this.size();
        return v <= 0 ? null : this.b.remove(v - 1);
    }

    public int size() {
        return this.b == null ? 0 : this.b.size();
    }
}

