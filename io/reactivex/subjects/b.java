package io.reactivex.subjects;

import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;
import v7.H;

public final class b implements io.reactivex.disposables.b, a {
    public final H b;
    public final c c;
    public boolean d;
    public boolean e;
    public io.reactivex.internal.util.b f;
    public boolean g;
    public volatile boolean h;
    public long i;

    public b(H h0, c c0) {
        super();
        this.b = h0;
        this.c = c0;
    }

    public final void a(Object object0, long v) {
        if(this.h) {
            return;
        }
        if(!this.g) {
            __monitor_enter(this);
            if(!this.h) {
                if(this.i != v) {
                    try {
                        if(this.e) {
                            io.reactivex.internal.util.b b0 = this.f;
                            if(b0 == null) {
                                b0 = new io.reactivex.internal.util.b(4);
                                this.f = b0;
                            }
                            b0.add(object0);
                            goto label_12;
                        }
                        goto label_14;
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(this);
                        throw throwable0;
                    }
                label_12:
                    __monitor_exit(this);
                    return;
                    try {
                    label_14:
                        this.d = true;
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(this);
                        throw throwable0;
                    }
                    __monitor_exit(this);
                    this.g = true;
                    this.test(object0);
                    return;
                }
                __monitor_exit(this);
                return;
            }
            __monitor_exit(this);
            return;
        }
        this.test(object0);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.h) {
            this.h = true;
            this.c.d(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.h;
    }

    // 去混淆评级： 低(20)
    @Override  // io.reactivex.internal.util.a
    public boolean test(Object object0) {
        return this.h || NotificationLite.accept(object0, this.b);
    }
}

