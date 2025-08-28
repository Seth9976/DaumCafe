package com.kakao.adfit.j;

import com.kakao.adfit.g.c;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

public final class k implements RejectedExecutionHandler {
    public final c a;

    public k(c c0) {
        super();
        this.a = c0;
    }

    @Override
    public final void rejectedExecution(Runnable runnable0, ThreadPoolExecutor threadPoolExecutor0) {
        b.a(this.a, runnable0, threadPoolExecutor0);
    }
}

