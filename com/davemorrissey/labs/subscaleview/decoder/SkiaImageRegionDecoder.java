package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import jeb.synthetic.TWR;

public class SkiaImageRegionDecoder implements ImageRegionDecoder {
    private static final String ASSET_PREFIX = "file:///android_asset/";
    private static final String FILE_PREFIX = "file://";
    private static final String RESOURCE_PREFIX = "android.resource://";
    private final Bitmap.Config bitmapConfig;
    private BitmapRegionDecoder decoder;
    private final ReadWriteLock decoderLock;

    @Keep
    public SkiaImageRegionDecoder() {
        this(null);
    }

    public SkiaImageRegionDecoder(Bitmap.Config bitmap$Config0) {
        super();
        this.decoderLock = new ReentrantReadWriteLock(true);
        Bitmap.Config bitmap$Config1 = SubsamplingScaleImageView.getPreferredBitmapConfig();
        if(bitmap$Config0 != null) {
            this.bitmapConfig = bitmap$Config0;
            return;
        }
        if(bitmap$Config1 != null) {
            this.bitmapConfig = bitmap$Config1;
            return;
        }
        this.bitmapConfig = Bitmap.Config.RGB_565;
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public Bitmap decodeRegion(Rect rect0, int v) {
        Bitmap bitmap0;
        this.getDecodeLock().lock();
        try {
            if(this.decoder == null || this.decoder.isRecycled()) {
                throw new IllegalStateException("Cannot decode region after decoder has been recycled");
            }
            BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
            bitmapFactory$Options0.inSampleSize = v;
            bitmapFactory$Options0.inPreferredConfig = this.bitmapConfig;
            bitmap0 = this.decoder.decodeRegion(rect0, bitmapFactory$Options0);
            if(bitmap0 == null) {
                throw new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
            }
        }
        catch(Throwable throwable0) {
            this.getDecodeLock().unlock();
            throw throwable0;
        }
        this.getDecodeLock().unlock();
        return bitmap0;
    }

    private Lock getDecodeLock() {
        return this.decoderLock.readLock();
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public Point init(Context context0, Uri uri0) {
        String s = uri0.toString();
        if(s.startsWith("android.resource://")) {
            String s1 = uri0.getAuthority();
            Resources resources0 = context0.getPackageName().equals(s1) ? context0.getResources() : context0.getPackageManager().getResourcesForApplication(s1);
            int v = 0;
            List list0 = uri0.getPathSegments();
            int v1 = list0.size();
            if(v1 == 2 && ((String)list0.get(0)).equals("drawable")) {
                v = resources0.getIdentifier(((String)list0.get(1)), "drawable", s1);
            }
            else if(v1 == 1 && TextUtils.isDigitsOnly(((CharSequence)list0.get(0)))) {
                try {
                    v = Integer.parseInt(((String)list0.get(0)));
                }
                catch(NumberFormatException unused_ex) {
                }
            }
            this.decoder = BitmapRegionDecoder.newInstance(context0.getResources().openRawResource(v), false);
            return new Point(this.decoder.getWidth(), this.decoder.getHeight());
        }
        if(s.startsWith("file:///android_asset/")) {
            this.decoder = BitmapRegionDecoder.newInstance(context0.getAssets().open(s.substring(22), 1), false);
            return new Point(this.decoder.getWidth(), this.decoder.getHeight());
        }
        if(s.startsWith("file://")) {
            this.decoder = BitmapRegionDecoder.newInstance(s.substring(7), false);
            return new Point(this.decoder.getWidth(), this.decoder.getHeight());
        }
        InputStream inputStream0 = context0.getContentResolver().openInputStream(uri0);
        try {
            this.decoder = BitmapRegionDecoder.newInstance(inputStream0, false);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(inputStream0, throwable0);
            throw throwable0;
        }
        if(inputStream0 != null) {
            try {
                inputStream0.close();
            }
            catch(Exception unused_ex) {
            }
        }
        return new Point(this.decoder.getWidth(), this.decoder.getHeight());
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public boolean isReady() {
        __monitor_enter(this);
        try {
            if(this.decoder == null || this.decoder.isRecycled()) {
                goto label_8;
            }
            else {
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_6:
        boolean z = true;
        goto label_9;
    label_8:
        z = false;
    label_9:
        __monitor_exit(this);
        return z;
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public void recycle() {
        __monitor_enter(this);
        try {
            this.decoderLock.writeLock().lock();
            try {
                this.decoder.recycle();
                this.decoder = null;
            }
            catch(Throwable throwable1) {
                this.decoderLock.writeLock().unlock();
                throw throwable1;
            }
            this.decoderLock.writeLock().unlock();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

