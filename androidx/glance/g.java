package androidx.glance;

import android.graphics.Bitmap;

public final class g implements B {
    public static final int $stable = 8;
    public final Bitmap a;

    public g(Bitmap bitmap0) {
        super();
        this.a = bitmap0;
    }

    public final Bitmap getBitmap() {
        return this.a;
    }

    @Override
    public String toString() {
        return "BitmapImageProvider(bitmap=Bitmap(" + this.a.getWidth() + "px x " + this.a.getHeight() + "px))";
    }
}

