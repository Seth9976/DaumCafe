package com.bumptech.glide.request;

import T2.n;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;

public interface h {
    boolean onLoadFailed(GlideException arg1, Object arg2, n arg3, boolean arg4);

    boolean onResourceReady(Object arg1, Object arg2, n arg3, DataSource arg4, boolean arg5);
}

