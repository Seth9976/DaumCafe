package com.bumptech.glide.load.resource.bitmap;

import D2.r;
import D2.s;
import K2.b;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder.Source;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.engine.X;
import com.bumptech.glide.load.engine.bitmap_recycle.e;

public final class d implements s {
    public final e a;

    public d() {
        super();
        this.a = new e();
    }

    public X decode(ImageDecoder.Source imageDecoder$Source0, int v, int v1, r r0) {
        Bitmap bitmap0 = ImageDecoder.decodeBitmap(imageDecoder$Source0, new b(v, v1, r0));
        if(Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmap0.getWidth() + "x" + bitmap0.getHeight() + "] for [" + v + "x" + v1 + "]");
        }
        return new com.bumptech.glide.load.resource.bitmap.e(bitmap0, this.a);
    }

    @Override  // D2.s
    public X decode(Object object0, int v, int v1, r r0) {
        return this.decode(((ImageDecoder.Source)object0), v, v1, r0);
    }

    public boolean handles(ImageDecoder.Source imageDecoder$Source0, r r0) {
        return true;
    }

    @Override  // D2.s
    public boolean handles(Object object0, r r0) {
        return this.handles(((ImageDecoder.Source)object0), r0);
    }
}

