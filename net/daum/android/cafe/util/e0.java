package net.daum.android.cafe.util;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore.Images.Thumbnails;
import java.util.concurrent.Callable;

public final class e0 implements Callable {
    public final Context b;
    public final Uri c;

    public e0(Context context0, Uri uri0) {
        super();
        this.b = context0;
        this.c = uri0;
    }

    @Override
    public final Object call() {
        f0.INSTANCE.getClass();
        Uri uri0 = this.c;
        if(uri0 != null) {
            long v = ContentUris.parseId(uri0);
            return MediaStore.Images.Thumbnails.getThumbnail(this.b.getContentResolver(), v, 1, null);
        }
        return null;
    }
}

