package com.kakao.kphotopicker.util;

import Q1.s;
import android.content.ContentResolver;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder.Source;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build.VERSION;
import android.provider.MediaStore.Images.Thumbnails;
import android.provider.MediaStore.Video.Thumbnails;
import android.util.Size;
import java.io.BufferedInputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u0004H\u0002J \u0010\t\u001A\u0004\u0018\u00010\n2\u0006\u0010\u000B\u001A\u00020\f2\u0006\u0010\r\u001A\u00020\u00042\u0006\u0010\u000E\u001A\u00020\u0004J\u0018\u0010\u000F\u001A\u00020\n2\u0006\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u0013H\u0007J\u0018\u0010\u0014\u001A\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0015\u001A\u00020\u0016J \u0010\u0017\u001A\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\u00192\u0006\u0010\u000E\u001A\u00020\u0019J(\u0010\u001A\u001A\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u001B\u001A\u00020\u00132\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u0004J\u0018\u0010\u001C\u001A\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0015\u001A\u00020\u0016J\u0016\u0010\u001D\u001A\u00020\n2\u0006\u0010\u0018\u001A\u00020\n2\u0006\u0010\u001E\u001A\u00020\u0004¨\u0006\u001F"}, d2 = {"Lcom/kakao/kphotopicker/util/BitmapUtil;", "", "()V", "calculateSamplingSize", "", "width", "height", "resultWidth", "resultHeight", "getBitmap", "Landroid/graphics/Bitmap;", "inputStream", "Ljava/io/InputStream;", "viewWidth", "viewHeight", "getBitmapFromP", "contentResolver", "Landroid/content/ContentResolver;", "uri", "Landroid/net/Uri;", "getImageThumbnailBitmapFromLocalImageID", "localImageId", "", "getScaledBitmap", "bitmap", "", "getThumbnailBitmapFromQ", "contentUri", "getVideoThumbnailBitmapFromLocalImageID", "rotateBitmap", "imageOrientation", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BitmapUtil {
    public static final BitmapUtil INSTANCE;

    static {
        BitmapUtil.INSTANCE = new BitmapUtil();
    }

    private BitmapUtil() {
        super();
    }

    private final int calculateSamplingSize(int v, int v1, int v2, int v3) {
        int v4 = 1;
        if(v > v2 || v1 > v3) {
            while(v / 2 / v4 > v2 && v1 / 2 / v4 > v3) {
                v4 *= 2;
            }
        }
        return v4;
    }

    public final Bitmap getBitmap(InputStream inputStream0, int v, int v1) {
        A.checkNotNullParameter(inputStream0, "inputStream");
        BufferedInputStream bufferedInputStream0 = new BufferedInputStream(inputStream0);
        bufferedInputStream0.mark(bufferedInputStream0.available());
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(bufferedInputStream0, null, bitmapFactory$Options0);
        bufferedInputStream0.reset();
        bitmapFactory$Options0.inSampleSize = this.calculateSamplingSize(bitmapFactory$Options0.outWidth, bitmapFactory$Options0.outHeight, v, v1);
        bitmapFactory$Options0.inJustDecodeBounds = false;
        bitmapFactory$Options0.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmap0 = BitmapFactory.decodeStream(bufferedInputStream0, null, bitmapFactory$Options0);
        bufferedInputStream0.close();
        return bitmap0;
    }

    public final Bitmap getBitmapFromP(ContentResolver contentResolver0, Uri uri0) {
        A.checkNotNullParameter(contentResolver0, "contentResolver");
        A.checkNotNullParameter(uri0, "uri");
        ImageDecoder.Source imageDecoder$Source0 = ImageDecoder.createSource(contentResolver0, uri0);
        A.checkNotNullExpressionValue(imageDecoder$Source0, "createSource(...)");
        Bitmap bitmap0 = ImageDecoder.decodeBitmap(imageDecoder$Source0);
        A.checkNotNullExpressionValue(bitmap0, "decodeBitmap(...)");
        return bitmap0;
    }

    public final Bitmap getImageThumbnailBitmapFromLocalImageID(ContentResolver contentResolver0, long v) {
        A.checkNotNullParameter(contentResolver0, "contentResolver");
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inDither = true;
        bitmapFactory$Options0.inPurgeable = true;
        bitmapFactory$Options0.inSampleSize = 1;
        try {
            return MediaStore.Images.Thumbnails.getThumbnail(contentResolver0, v, 1, bitmapFactory$Options0);
        }
        catch(OutOfMemoryError outOfMemoryError0) {
            Logger.INSTANCE.error("getImageThumbnailBitmapFromLocalImageID: OutOfMemoryError " + outOfMemoryError0);
            return null;
        }
        catch(Exception exception0) {
            Logger.INSTANCE.error("MediaStore.Images.Thumbnails.getThumbnail failed: " + exception0);
            return null;
        }
    }

    public final Bitmap getScaledBitmap(Bitmap bitmap0, float f, float f1) {
        A.checkNotNullParameter(bitmap0, "bitmap");
        if(Float.compare(f1, 0.0f) > 0) {
            float f2 = (float)bitmap0.getWidth();
            float f3 = (float)bitmap0.getHeight();
            float f4 = f2 / f3;
            float f5 = f / f1;
            int v = Float.compare(f, f2);
            if(v < 0 && f1 > f3) {
                return Bitmap.createScaledBitmap(bitmap0, ((int)f), ((int)(f / f2 * f3)), true);
            }
            int v1 = Float.compare(f, f2);
            if(v1 > 0 && f1 < f3) {
                return Bitmap.createScaledBitmap(bitmap0, ((int)(f1 / f3 * f2)), ((int)f1), true);
            }
            if(v < 0 && f1 < f3) {
                return f4 < f5 ? Bitmap.createScaledBitmap(bitmap0, ((int)(f1 / f3 * f2)), ((int)f1), true) : Bitmap.createScaledBitmap(bitmap0, ((int)f), ((int)(f / f2 * f3)), true);
            }
            if(v1 > 0 && f1 > f3) {
                return f4 > f5 ? Bitmap.createScaledBitmap(bitmap0, ((int)f), ((int)(f / f2 * f3)), true) : Bitmap.createScaledBitmap(bitmap0, ((int)(f / f2 * f2)), ((int)f1), true);
            }
            return Bitmap.createScaledBitmap(bitmap0, ((int)f2), ((int)f3), true);
        }
        return bitmap0;
    }

    public final Bitmap getThumbnailBitmapFromQ(ContentResolver contentResolver0, Uri uri0, int v, int v1) {
        A.checkNotNullParameter(contentResolver0, "contentResolver");
        A.checkNotNullParameter(uri0, "contentUri");
        if(Build.VERSION.SDK_INT >= 29) {
            try {
                return s.b(contentResolver0, uri0, new Size(v, v1));
            }
            catch(Exception unused_ex) {
            }
        }
        return null;
    }

    public final Bitmap getVideoThumbnailBitmapFromLocalImageID(ContentResolver contentResolver0, long v) {
        A.checkNotNullParameter(contentResolver0, "contentResolver");
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inDither = true;
        bitmapFactory$Options0.inPurgeable = true;
        bitmapFactory$Options0.inSampleSize = 1;
        try {
            return MediaStore.Video.Thumbnails.getThumbnail(contentResolver0, v, 1, bitmapFactory$Options0);
        }
        catch(OutOfMemoryError outOfMemoryError0) {
            Logger.INSTANCE.error("getThumbnailBitmapFromLocalImageID: OutOfMemoryError " + outOfMemoryError0);
            return null;
        }
        catch(Exception exception0) {
            Logger.INSTANCE.error("MediaStore.Video.Thumbnails.getThumbnail failed: " + exception0);
            return null;
        }
    }

    public final Bitmap rotateBitmap(Bitmap bitmap0, int v) {
        A.checkNotNullParameter(bitmap0, "bitmap");
        if(v != 0) {
            int v1 = bitmap0.getWidth();
            int v2 = bitmap0.getHeight();
            Matrix matrix0 = new Matrix();
            matrix0.setRotate(((float)v), ((float)bitmap0.getWidth()) / 2.0f, ((float)bitmap0.getHeight()) / 2.0f);
            bitmap0 = Bitmap.createBitmap(bitmap0, 0, 0, v1, v2, matrix0, true);
            A.checkNotNull(bitmap0);
        }
        return bitmap0;
    }
}

