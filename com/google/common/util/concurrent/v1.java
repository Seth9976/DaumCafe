package com.google.common.util.concurrent;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.J0;
import com.google.common.base.j0;

public final class v1 extends k implements Runnable {
    public final Runnable i;

    public v1(Runnable runnable0) {
        super();
        this.i = (Runnable)j0.checkNotNull(runnable0);
    }

    @Override  // com.google.common.util.concurrent.r
    public final String k() {
        String s = String.valueOf(this.i);
        return a.i(s.length() + 7, "task=[", s, "]");
    }

    @Override
    public void run() {
        try {
            this.i.run();
        }
        catch(Throwable throwable0) {
            this.setException(throwable0);
            throw J0.propagate(throwable0);
        }
    }
}

