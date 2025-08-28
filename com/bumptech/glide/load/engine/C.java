package com.bumptech.glide.load.engine;

public final class c implements Runnable {
    public final e b;

    public c(e e0) {
        super();
        this.b = e0;
    }

    @Override
    public void run() {
        e e0 = this.b;
        while(!e0.f) {
            try {
                e0.b(((d)e0.d.remove()));
            }
            catch(InterruptedException unused_ex) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

