package com.bumptech.glide.request;

import T2.n;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;

public abstract class c implements h {
    public c() {
        super();
    }

    @Override  // com.bumptech.glide.request.h
    public abstract boolean onLoadFailed(GlideException arg1, Object arg2, n arg3, boolean arg4);

    public void onRequestStarted(Object object0) {
    }

    @Override  // com.bumptech.glide.request.h
    public abstract boolean onResourceReady(Object arg1, Object arg2, n arg3, DataSource arg4, boolean arg5);

    public abstract boolean onResourceReady(Object arg1, Object arg2, n arg3, DataSource arg4, boolean arg5, boolean arg6);
}

