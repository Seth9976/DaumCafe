package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.InputStream;

public final class v extends b {
    public v(AssetManager assetManager0, String s) {
        super(assetManager0, s);
    }

    @Override  // com.bumptech.glide.load.data.b
    public final void a(Object object0) {
        ((InputStream)object0).close();
    }

    @Override  // com.bumptech.glide.load.data.b
    public final Object b(AssetManager assetManager0, String s) {
        return assetManager0.open(s);
    }

    @Override  // com.bumptech.glide.load.data.b
    public Class getDataClass() {
        return InputStream.class;
    }
}

