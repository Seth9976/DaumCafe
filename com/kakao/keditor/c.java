package com.kakao.keditor;

import U7.a;
import com.kakao.keditor.util.eventbus.ViewRequest;

public final class c implements Runnable {
    public final int b;
    public final KeditorView c;
    public final int d;
    public final Object e;

    public c(KeditorView keditorView0, int v, Object object0, int v1) {
        this.b = v1;
        this.c = keditorView0;
        this.d = v;
        this.e = object0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                com.kakao.keditor.KeditorView.startViewRequestCollector.2.emit$lambda$6$lambda$5(this.c, this.d, ((ViewRequest)this.e));
                return;
            }
            case 1: {
                com.kakao.keditor.KeditorView.startViewRequestCollector.2.emit$lambda$10$lambda$9(this.c, this.d, ((ViewRequest)this.e));
                return;
            }
            default: {
                KeditorView.internalSmoothScrollToPosition$lambda$13(this.c, this.d, ((a)this.e));
            }
        }
    }
}

