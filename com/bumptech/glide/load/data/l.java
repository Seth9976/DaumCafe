package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;

public final class l extends b {
    public l(AssetManager assetManager0, String s) {
        super(assetManager0, s);
    }

    @Override  // com.bumptech.glide.load.data.b
    public final void a(Object object0) {
        ((AssetFileDescriptor)object0).close();
    }

    @Override  // com.bumptech.glide.load.data.b
    public final Object b(AssetManager assetManager0, String s) {
        return assetManager0.openFd(s);
    }

    @Override  // com.bumptech.glide.load.data.b
    public Class getDataClass() {
        return AssetFileDescriptor.class;
    }
}

