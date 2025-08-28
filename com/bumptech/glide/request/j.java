package com.bumptech.glide.request;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.X;

public interface j {
    Object getLock();

    void onLoadFailed(GlideException arg1);

    void onResourceReady(X arg1, DataSource arg2, boolean arg3);
}

