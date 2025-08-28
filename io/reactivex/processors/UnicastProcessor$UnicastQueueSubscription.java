package io.reactivex.processors;

import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.c;

final class UnicastProcessor.UnicastQueueSubscription extends BasicIntQueueSubscription {
    private static final long serialVersionUID = 0xBC0B3640F713CD72L;

    public UnicastProcessor.UnicastQueueSubscription(l l0) {
        l.this = l0;
        super();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void cancel() {
        if(l.this.i) {
            return;
        }
        l.this.i = true;
        Runnable runnable0 = (Runnable)l.this.d.getAndSet(null);
        if(runnable0 != null) {
            runnable0.run();
        }
        l.this.h.lazySet(null);
        if(l.this.k.getAndIncrement() == 0) {
            l.this.h.lazySet(null);
            l l0 = l.this;
            if(!l0.m) {
                l0.c.clear();
            }
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        l.this.c.clear();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return l.this.c.isEmpty();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public Object poll() {
        return l.this.c.poll();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            c.add(l.this.l, v);
            l.this.f();
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public int requestFusion(int v) {
        if((v & 2) != 0) {
            l.this.m = true;
            return 2;
        }
        return 0;
    }
}

