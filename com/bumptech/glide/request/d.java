package com.bumptech.glide.request;

import T2.m;
import T2.n;
import U2.j;
import android.graphics.drawable.Drawable;
import java.util.concurrent.Future;

public interface d extends n, Future {
    @Override  // T2.n
    e getRequest();

    @Override  // T2.n
    void getSize(m arg1);

    @Override  // T2.n
    void onDestroy();

    @Override  // T2.n
    void onLoadCleared(Drawable arg1);

    @Override  // T2.n
    void onLoadFailed(Drawable arg1);

    @Override  // T2.n
    void onLoadStarted(Drawable arg1);

    @Override  // T2.n
    void onResourceReady(Object arg1, j arg2);

    @Override  // T2.n
    void onStart();

    @Override  // T2.n
    void onStop();

    @Override  // T2.n
    void removeCallback(m arg1);

    @Override  // T2.n
    void setRequest(e arg1);
}

