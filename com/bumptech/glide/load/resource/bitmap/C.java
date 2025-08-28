package com.bumptech.glide.load.resource.bitmap;

import D2.q;
import D2.r;
import D2.t;
import W2.m;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.X;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public final class c implements t {
    public static final q COMPRESSION_FORMAT;
    public static final q COMPRESSION_QUALITY;
    public final b a;

    static {
        c.COMPRESSION_QUALITY = q.memory("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
        c.COMPRESSION_FORMAT = q.memory("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    }

    @Deprecated
    public c() {
        super();
        this.a = null;
    }

    public c(b b0) {
        super();
        this.a = b0;
    }

    public boolean encode(X x0, File file0, r r0) {
        boolean z;
        b b0;
        FileOutputStream fileOutputStream0;
        Bitmap bitmap0 = (Bitmap)x0.get();
        Bitmap.CompressFormat bitmap$CompressFormat0 = (Bitmap.CompressFormat)r0.get(c.COMPRESSION_FORMAT);
        if(bitmap$CompressFormat0 == null) {
            bitmap$CompressFormat0 = bitmap0.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap0.getWidth();
        bitmap0.getHeight();
        long v = m.getLogTime();
        int v1 = (int)(((Integer)r0.get(c.COMPRESSION_QUALITY)));
        com.bumptech.glide.load.data.c c0 = null;
        try {
            try {
                fileOutputStream0 = new FileOutputStream(file0);
                b0 = this.a;
                if(b0 == null) {
                    goto label_18;
                }
                else {
                    c0 = fileOutputStream0;
                    c0 = new com.bumptech.glide.load.data.c(fileOutputStream0, b0);
                }
                goto label_19;
            }
            catch(IOException iOException0) {
                goto label_23;
            }
            try {
                c0 = fileOutputStream0;
                c0 = new com.bumptech.glide.load.data.c(fileOutputStream0, b0);
                goto label_19;
            }
            catch(IOException iOException0) {
            }
        }
        catch(Throwable throwable0) {
            goto label_30;
        }
        c0 = fileOutputStream0;
        goto label_23;
    label_18:
        c0 = fileOutputStream0;
        try {
        label_19:
            bitmap0.compress(bitmap$CompressFormat0, v1, c0);
            c0.close();
        }
        catch(IOException iOException0) {
            try {
            label_23:
                if(Log.isLoggable("BitmapEncoder", 3)) {
                    Log.d("BitmapEncoder", "Failed to encode Bitmap", iOException0);
                }
            }
            catch(Throwable throwable0) {
                goto label_30;
            }
            if(c0 != null) {
                try {
                    c0.close();
                }
                catch(IOException unused_ex) {
                }
            }
            z = false;
            goto label_35;
        }
        catch(Throwable throwable0) {
        label_30:
            if(c0 != null) {
                try {
                    c0.close();
                }
                catch(IOException unused_ex) {
                }
            }
            throw throwable0;
        }
        try {
            c0.close();
            z = true;
        }
        catch(IOException unused_ex) {
        }
    label_35:
        if(Log.isLoggable("BitmapEncoder", 2)) {
            Log.v("BitmapEncoder", "Compressed with type: " + bitmap$CompressFormat0 + " of size " + W2.t.getBitmapByteSize(bitmap0) + " in " + m.getElapsedMillis(v) + ", options format: " + r0.get(c.COMPRESSION_FORMAT) + ", hasAlpha: " + bitmap0.hasAlpha());
        }
        return z;
    }

    @Override  // D2.t
    public boolean encode(Object object0, File file0, r r0) {
        return this.encode(((X)object0), file0, r0);
    }

    @Override  // D2.t
    public EncodeStrategy getEncodeStrategy(r r0) {
        return EncodeStrategy.TRANSFORMED;
    }
}

