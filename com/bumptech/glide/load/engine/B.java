package com.bumptech.glide.load.engine;

import java.util.concurrent.ThreadFactory;

public final class b implements ThreadFactory {
    @Override
    public Thread newThread(Runnable runnable0) {
        return new Thread(new a(runnable0), "glide-active-resources");
    }
}

