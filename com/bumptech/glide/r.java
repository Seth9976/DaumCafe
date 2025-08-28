package com.bumptech.glide;

public final class r implements Runnable {
    public final u b;

    public r(u u0) {
        super();
        this.b = u0;
    }

    @Override
    public void run() {
        this.b.d.addListener(this.b);
    }
}

