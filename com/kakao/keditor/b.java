package com.kakao.keditor;

import U7.a;
import com.kakao.keditor.util.eventbus.ViewRequest;

public final class b implements Runnable {
    public final int b;
    public final Object c;

    public b(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                com.kakao.keditor.KeditorView.startViewRequestCollector.2.emit$lambda$2(((ViewRequest)this.c));
                return;
            }
            case 1: {
                KeditorView.internalSmoothScrollToPosition$lambda$13$lambda$12(((a)this.c));
                return;
            }
            default: {
                KeditorView.load$lambda$36(((KeditorView)this.c));
            }
        }
    }
}

