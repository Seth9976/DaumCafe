package com.bumptech.glide.load.engine;

import D2.m;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.e;

public interface i {
    void onDataFetcherFailed(m arg1, Exception arg2, e arg3, DataSource arg4);

    void onDataFetcherReady(m arg1, Object arg2, e arg3, DataSource arg4, m arg5);

    void reschedule();
}

