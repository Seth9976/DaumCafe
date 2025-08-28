package com.bumptech.glide.load.engine.bitmap_recycle;

import W2.t;
import java.util.Queue;

public abstract class c {
    public final Queue a;

    public c() {
        super();
        this.a = t.createQueue(20);
    }

    public void offer(q q0) {
        Queue queue0 = this.a;
        if(queue0.size() < 20) {
            queue0.offer(q0);
        }
    }
}

