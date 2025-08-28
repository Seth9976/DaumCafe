package com.bumptech.glide.integration.okhttp3;

import I2.I;
import R2.c;
import android.content.Context;
import com.bumptech.glide.i;
import com.bumptech.glide.n;
import java.io.InputStream;

@Deprecated
public class OkHttpGlideModule implements c {
    public OkHttpGlideModule() {
        super();
    }

    @Override  // R2.c
    public void applyOptions(Context context0, i i0) {
    }

    @Override  // R2.c
    public void registerComponents(Context context0, com.bumptech.glide.c c0, n n0) {
        C2.c c1 = new C2.c();
        n0.replace(I.class, InputStream.class, c1);
    }
}

