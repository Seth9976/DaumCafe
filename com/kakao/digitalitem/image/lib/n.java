package com.kakao.digitalitem.image.lib;

public final class n implements Runnable {
    public final p b;

    public n(p p0) {
        super();
        this.b = p0;
    }

    @Override
    public void run() {
        this.b.d.b = null;
        this.b.d.a();
    }
}

