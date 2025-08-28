package com.bumptech.glide.load.resource.bitmap;

import D2.q;
import W2.m;
import W2.r;
import W2.t;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.ColorSpace.Named;
import android.graphics.ColorSpace;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.compose.animation.j0;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.u;
import com.bumptech.glide.load.engine.X;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import com.bumptech.glide.load.engine.bitmap_recycle.l;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;

public final class z {
    public static final q ALLOW_HARDWARE_CONFIG;
    public static final q DECODE_FORMAT;
    @Deprecated
    public static final q DOWNSAMPLE_STRATEGY;
    public static final q FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS;
    public static final q PREFERRED_COLOR_SPACE;
    public final d a;
    public final DisplayMetrics b;
    public final b c;
    public final List d;
    public final F e;
    public static final x f;
    public static final Queue g;

    static {
        z.DECODE_FORMAT = q.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);
        z.PREFERRED_COLOR_SPACE = q.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
        z.DOWNSAMPLE_STRATEGY = w.OPTION;
        z.FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS = q.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", Boolean.FALSE);
        z.ALLOW_HARDWARE_CONFIG = q.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", Boolean.FALSE);
        Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"image/vnd.wap.wbmp", "image/x-ico"})));
        z.f = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        z.g = t.createQueue(0);
    }

    public z(List list0, DisplayMetrics displayMetrics0, d d0, b b0) {
        super();
        this.e = F.getInstance();
        this.d = list0;
        this.b = (DisplayMetrics)r.checkNotNull(displayMetrics0);
        this.a = (d)r.checkNotNull(d0);
        this.c = (b)r.checkNotNull(b0);
    }

    public final e a(J j0, int v, int v1, D2.r r0, y y0) {
        e e0;
        BitmapFactory.Options bitmapFactory$Options0;
        Queue queue0;
        Object object0 = ((l)this.c).get(0x10000, byte[].class);
        Class class0 = z.class;
        __monitor_enter(class0);
        try {
            queue0 = z.g;
            __monitor_enter(queue0);
            try {
                bitmapFactory$Options0 = (BitmapFactory.Options)queue0.poll();
            }
            catch(Throwable throwable1) {
                __monitor_exit(queue0);
                throw throwable1;
            }
            __monitor_exit(queue0);
            if(bitmapFactory$Options0 == null) {
                bitmapFactory$Options0 = new BitmapFactory.Options();
                z.e(bitmapFactory$Options0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        bitmapFactory$Options0.inTempStorage = (byte[])object0;
        DecodeFormat decodeFormat0 = (DecodeFormat)r0.get(z.DECODE_FORMAT);
        PreferredColorSpace preferredColorSpace0 = (PreferredColorSpace)r0.get(z.PREFERRED_COLOR_SPACE);
        w w0 = (w)r0.get(w.OPTION);
        boolean z = ((Boolean)r0.get(z.FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS)).booleanValue();
        boolean z1 = r0.get(z.ALLOW_HARDWARE_CONFIG) != null && ((Boolean)r0.get(z.ALLOW_HARDWARE_CONFIG)).booleanValue();
        try {
            e0 = e.obtain(this.b(j0, bitmapFactory$Options0, w0, decodeFormat0, preferredColorSpace0, z1, v, v1, z, y0), this.a);
        }
        catch(Throwable throwable2) {
            z.e(bitmapFactory$Options0);
            Queue queue1 = z.g;
            __monitor_enter(queue1);
            try {
                queue1.offer(bitmapFactory$Options0);
            }
            catch(Throwable throwable3) {
                __monitor_exit(queue1);
                throw throwable3;
            }
            __monitor_exit(queue1);
            ((l)this.c).put(((byte[])object0));
            throw throwable2;
        }
        z.e(bitmapFactory$Options0);
        __monitor_enter(queue0);
        try {
            queue0.offer(bitmapFactory$Options0);
        }
        catch(Throwable throwable4) {
            __monitor_exit(queue0);
            throw throwable4;
        }
        __monitor_exit(queue0);
        ((l)this.c).put(((byte[])object0));
        return e0;
    }

    public final Bitmap b(J j0, BitmapFactory.Options bitmapFactory$Options0, w w0, DecodeFormat decodeFormat0, PreferredColorSpace preferredColorSpace0, boolean z, int v, int v1, boolean z1, y y0) {
        int v22;
        boolean z4;
        int v17;
        int v16;
        int v11;
        int v10;
        int v9;
        int v8;
        int v7;
        long v2 = m.getLogTime();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        d d0 = this.a;
        z.c(j0, bitmapFactory$Options0, y0, d0);
        bitmapFactory$Options0.inJustDecodeBounds = false;
        int v3 = bitmapFactory$Options0.outWidth;
        int v4 = bitmapFactory$Options0.outHeight;
        String s = bitmapFactory$Options0.outMimeType;
        int v5 = j0.getImageOrientation();
        int v6 = W.getExifOrientationDegrees(v5);
        boolean z2 = W.isExifOrientationRequired(v5);
        if(v != 0x80000000) {
            v7 = v;
        }
        else if(v6 != 90 && v6 != 270) {
            v7 = v3;
        }
        else {
            v7 = v4;
        }
        if(v1 != 0x80000000) {
            v8 = v1;
        }
        else if(v6 != 90 && v6 != 270) {
            v8 = v4;
        }
        else {
            v8 = v3;
        }
        ImageHeaderParser.ImageType imageHeaderParser$ImageType0 = j0.getImageType();
        float f = 1.0f;
        if(v3 <= 0) {
            v9 = v7;
        label_115:
            if(Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageHeaderParser$ImageType0 + " with target [" + v9 + "x" + v8 + "]");
            }
        }
        else if(v4 <= 0) {
            v9 = v7;
            goto label_115;
        }
        else {
            if(v6 == 90 || v6 == 270) {
                v11 = v4;
                v10 = v3;
            }
            else {
                v10 = v4;
                v11 = v3;
            }
            float f1 = w0.getScaleFactor(v11, v10, v7, v8);
            if(f1 <= 0.0f) {
                goto label_103;
            }
            DownsampleStrategy.SampleSizeRounding downsampleStrategy$SampleSizeRounding0 = w0.getSampleSizeRounding(v11, v10, v7, v8);
            if(downsampleStrategy$SampleSizeRounding0 == null) {
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            int v12 = v11 / ((int)(((double)(f1 * ((float)v11))) + 0.5));
            int v13 = v10 / ((int)(((double)(f1 * ((float)v10))) + 0.5));
            int v14 = downsampleStrategy$SampleSizeRounding0 == DownsampleStrategy.SampleSizeRounding.MEMORY ? Math.max(v12, v13) : Math.min(v12, v13);
            int v15 = Math.max(1, Integer.highestOneBit(v14));
            v15 = downsampleStrategy$SampleSizeRounding0 != DownsampleStrategy.SampleSizeRounding.MEMORY || ((float)v15) >= 1.0f / f1 ? Math.max(1, Integer.highestOneBit(v14)) : v15 << 1;
            bitmapFactory$Options0.inSampleSize = v15;
            if(imageHeaderParser$ImageType0 == ImageHeaderParser.ImageType.JPEG) {
                float f2 = (float)Math.min(v15, 8);
                v16 = (int)Math.ceil(((float)v11) / f2);
                v17 = (int)Math.ceil(((float)v10) / f2);
                if(v15 / 8 > 0) {
                    v16 /= v15 / 8;
                    v17 /= v15 / 8;
                }
            }
            else if(imageHeaderParser$ImageType0 == ImageHeaderParser.ImageType.PNG || imageHeaderParser$ImageType0 == ImageHeaderParser.ImageType.PNG_A) {
                v16 = (int)Math.floor(((float)v11) / ((float)v15));
                v17 = (int)Math.floor(((float)v10) / ((float)v15));
            }
            else if(imageHeaderParser$ImageType0.isWebp()) {
                v16 = Math.round(((float)v11) / ((float)v15));
                v17 = Math.round(((float)v10) / ((float)v15));
            }
            else if(v11 % v15 == 0 && v10 % v15 == 0) {
                v16 = v11 / v15;
                v17 = v10 / v15;
            }
            else {
                bitmapFactory$Options0.inJustDecodeBounds = true;
                z.c(j0, bitmapFactory$Options0, y0, d0);
                bitmapFactory$Options0.inJustDecodeBounds = false;
                v17 = bitmapFactory$Options0.outHeight;
                v16 = bitmapFactory$Options0.outWidth;
            }
            v9 = v7;
            double f3 = (double)w0.getScaleFactor(v16, v17, v9, v8);
            int v18 = Double.compare(f3, 1.0);
            int v19 = (int)Math.round((v18 > 0 ? 1.0 / f3 : f3) * 2147483647.0);
            int v20 = (int)(((double)v19) * f3 + 0.5);
            bitmapFactory$Options0.inTargetDensity = (int)(f3 / ((double)(((float)v20) / ((float)v19))) * ((double)v20) + 0.5);
            int v21 = (int)Math.round((v18 > 0 ? 1.0 / f3 : f3) * 2147483647.0);
            bitmapFactory$Options0.inDensity = v21;
            if(bitmapFactory$Options0.inTargetDensity <= 0 || v21 <= 0 || bitmapFactory$Options0.inTargetDensity == v21) {
                bitmapFactory$Options0.inTargetDensity = 0;
                bitmapFactory$Options0.inDensity = 0;
            }
            else {
                bitmapFactory$Options0.inScaled = true;
            }
            if(Log.isLoggable("Downsampler", 2)) {
                StringBuilder stringBuilder0 = B.e.t(v3, v4, "Calculate scaling, source: [", "x", "], degreesToRotate: ");
                B.e.D(stringBuilder0, v6, ", target: [", v9, "x");
                B.e.D(stringBuilder0, v8, "], power of two scaled: [", v16, "x");
                stringBuilder0.append(v17);
                stringBuilder0.append("], exact scale factor: ");
                stringBuilder0.append(f1);
                stringBuilder0.append(", power of 2 sample size: ");
                stringBuilder0.append(v15);
                stringBuilder0.append(", adjusted scale factor: ");
                stringBuilder0.append(f3);
                stringBuilder0.append(", target density: ");
                stringBuilder0.append(bitmapFactory$Options0.inTargetDensity);
                stringBuilder0.append(", density: ");
                stringBuilder0.append(bitmapFactory$Options0.inDensity);
                Log.v("Downsampler", stringBuilder0.toString());
                goto label_117;
            label_103:
                StringBuilder stringBuilder1 = new StringBuilder("Cannot scale with factor: ");
                stringBuilder1.append(f1);
                stringBuilder1.append(" from: ");
                stringBuilder1.append(w0);
                stringBuilder1.append(", source: [");
                B.e.D(stringBuilder1, v3, "x", v4, "], target: [");
                stringBuilder1.append(v7);
                stringBuilder1.append("x");
                stringBuilder1.append(v8);
                stringBuilder1.append("]");
                throw new IllegalArgumentException(stringBuilder1.toString());
            }
        }
    label_117:
        boolean z3 = this.e.isHardwareConfigAllowed(v9, v8, (v3 == -1 || v4 == -1 ? false : z), z2);
        if(z3) {
            bitmapFactory$Options0.inPreferredConfig = Bitmap.Config.HARDWARE;
            bitmapFactory$Options0.inMutable = false;
        }
        if(!z3) {
            if(decodeFormat0 == DecodeFormat.PREFER_ARGB_8888) {
                bitmapFactory$Options0.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
            else {
                try {
                    z4 = j0.getImageType().hasAlpha();
                }
                catch(IOException iOException0) {
                    if(Log.isLoggable("Downsampler", 3)) {
                        Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat0, iOException0);
                    }
                    z4 = false;
                }
                bitmapFactory$Options0.inPreferredConfig = z4 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                if((z4 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565) == Bitmap.Config.RGB_565) {
                    bitmapFactory$Options0.inDither = true;
                }
            }
        }
        if(v3 < 0 || v4 < 0 || !z1) {
            int v23 = bitmapFactory$Options0.inTargetDensity;
            if(v23 > 0 && (bitmapFactory$Options0.inDensity > 0 && v23 != bitmapFactory$Options0.inDensity)) {
                f = ((float)v23) / ((float)bitmapFactory$Options0.inDensity);
            }
            int v24 = bitmapFactory$Options0.inSampleSize;
            v22 = Math.round(((float)(((int)Math.ceil(((float)v3) / ((float)v24))))) * f);
            int v25 = Math.round(((float)(((int)Math.ceil(((float)v4) / ((float)v24))))) * f);
            if(Log.isLoggable("Downsampler", 2)) {
                StringBuilder stringBuilder2 = B.e.t(v22, v25, "Calculated target [", "x", "] for source [");
                B.e.D(stringBuilder2, v3, "x", v4, "], sampleSize: ");
                stringBuilder2.append(v24);
                stringBuilder2.append(", targetDensity: ");
                stringBuilder2.append(bitmapFactory$Options0.inTargetDensity);
                stringBuilder2.append(", density: ");
                stringBuilder2.append(bitmapFactory$Options0.inDensity);
                stringBuilder2.append(", density multiplier: ");
                stringBuilder2.append(f);
                Log.v("Downsampler", stringBuilder2.toString());
            }
            v8 = v25;
        }
        else {
            v22 = v9;
        }
        if(v22 > 0 && v8 > 0) {
            Bitmap.Config bitmap$Config0 = bitmapFactory$Options0.inPreferredConfig;
            if(bitmap$Config0 != Bitmap.Config.HARDWARE) {
                Bitmap.Config bitmap$Config1 = bitmapFactory$Options0.outConfig;
                if(bitmap$Config1 != null) {
                    bitmap$Config0 = bitmap$Config1;
                }
                bitmapFactory$Options0.inBitmap = d0.getDirty(v22, v8, bitmap$Config0);
            }
        }
        if(preferredColorSpace0 != null) {
            bitmapFactory$Options0.inPreferredColorSpace = ColorSpace.get((preferredColorSpace0 != PreferredColorSpace.DISPLAY_P3 || (bitmapFactory$Options0.outColorSpace == null || !bitmapFactory$Options0.outColorSpace.isWideGamut()) ? ColorSpace.Named.SRGB : ColorSpace.Named.DISPLAY_P3));
        }
        Bitmap bitmap0 = z.c(j0, bitmapFactory$Options0, y0, d0);
        y0.onDecodeComplete(d0, bitmap0);
        if(Log.isLoggable("Downsampler", 2)) {
            StringBuilder stringBuilder3 = new StringBuilder("Decoded ");
            stringBuilder3.append(z.d(bitmap0));
            stringBuilder3.append(" from [");
            stringBuilder3.append(v3);
            stringBuilder3.append("x");
            j0.y(v4, "] ", s, " with inBitmap ", stringBuilder3);
            stringBuilder3.append(z.d(bitmapFactory$Options0.inBitmap));
            stringBuilder3.append(" for [");
            stringBuilder3.append(v);
            stringBuilder3.append("x");
            stringBuilder3.append(v1);
            stringBuilder3.append("], sample size: ");
            stringBuilder3.append(bitmapFactory$Options0.inSampleSize);
            stringBuilder3.append(", density: ");
            stringBuilder3.append(bitmapFactory$Options0.inDensity);
            stringBuilder3.append(", target density: ");
            stringBuilder3.append(bitmapFactory$Options0.inTargetDensity);
            stringBuilder3.append(", thread: ");
            stringBuilder3.append(Thread.currentThread().getName());
            stringBuilder3.append(", duration: ");
            stringBuilder3.append(m.getElapsedMillis(v2));
            Log.v("Downsampler", stringBuilder3.toString());
        }
        if(bitmap0 != null) {
            bitmap0.setDensity(this.b.densityDpi);
            Bitmap bitmap1 = W.rotateImageExif(d0, bitmap0, v5);
            if(!bitmap0.equals(bitmap1)) {
                d0.put(bitmap0);
                return bitmap1;
            }
            return bitmap1;
        }
        return null;
    }

    public static Bitmap c(J j0, BitmapFactory.Options bitmapFactory$Options0, y y0, d d0) {
        Bitmap bitmap2;
        Bitmap bitmap0;
        if(!bitmapFactory$Options0.inJustDecodeBounds) {
            y0.onObtainBounds();
            j0.stopGrowingBuffers();
        }
        int v = bitmapFactory$Options0.outWidth;
        int v1 = bitmapFactory$Options0.outHeight;
        String s = bitmapFactory$Options0.outMimeType;
        W.getBitmapDrawableLock().lock();
        try {
            try {
                bitmap0 = j0.decodeBitmap(bitmapFactory$Options0);
                goto label_30;
            }
            catch(IllegalArgumentException illegalArgumentException0) {
            }
            StringBuilder stringBuilder0 = B.e.t(v, v1, "Exception decoding bitmap, outWidth: ", ", outHeight: ", ", outMimeType: ");
            stringBuilder0.append(s);
            stringBuilder0.append(", inBitmap: ");
            stringBuilder0.append(z.d(bitmapFactory$Options0.inBitmap));
            IOException iOException0 = new IOException(stringBuilder0.toString(), illegalArgumentException0);
            if(Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", iOException0);
            }
            Bitmap bitmap1 = bitmapFactory$Options0.inBitmap;
            if(bitmap1 == null) {
                throw iOException0;
            }
            try {
                d0.put(bitmap1);
                bitmapFactory$Options0.inBitmap = null;
                bitmap2 = z.c(j0, bitmapFactory$Options0, y0, d0);
            }
            catch(IOException unused_ex) {
                throw iOException0;
            }
        }
        catch(Throwable throwable0) {
            W.getBitmapDrawableLock().unlock();
            throw throwable0;
        }
        W.getBitmapDrawableLock().unlock();
        return bitmap2;
    label_30:
        W.getBitmapDrawableLock().unlock();
        return bitmap0;
    }

    public static String d(Bitmap bitmap0) {
        return bitmap0 == null ? null : "[" + bitmap0.getWidth() + "x" + bitmap0.getHeight() + "] " + bitmap0.getConfig() + (" (" + bitmap0.getAllocationByteCount() + ")");
    }

    public X decode(ParcelFileDescriptor parcelFileDescriptor0, int v, int v1, D2.r r0) {
        return this.a(new I(parcelFileDescriptor0, this.d, this.c), v, v1, r0, z.f);
    }

    public X decode(InputStream inputStream0, int v, int v1, D2.r r0) {
        return this.decode(inputStream0, v, v1, r0, z.f);
    }

    public X decode(InputStream inputStream0, int v, int v1, D2.r r0, y y0) {
        return this.a(new H(this.d, inputStream0, this.c), v, v1, r0, y0);
    }

    public X decode(ByteBuffer byteBuffer0, int v, int v1, D2.r r0) {
        return this.a(new G(this.d, byteBuffer0, this.c), v, v1, r0, z.f);
    }

    public static void e(BitmapFactory.Options bitmapFactory$Options0) {
        bitmapFactory$Options0.inTempStorage = null;
        bitmapFactory$Options0.inDither = false;
        bitmapFactory$Options0.inScaled = false;
        bitmapFactory$Options0.inSampleSize = 1;
        bitmapFactory$Options0.inPreferredConfig = null;
        bitmapFactory$Options0.inJustDecodeBounds = false;
        bitmapFactory$Options0.inDensity = 0;
        bitmapFactory$Options0.inTargetDensity = 0;
        bitmapFactory$Options0.inPreferredColorSpace = null;
        bitmapFactory$Options0.outColorSpace = null;
        bitmapFactory$Options0.outConfig = null;
        bitmapFactory$Options0.outWidth = 0;
        bitmapFactory$Options0.outHeight = 0;
        bitmapFactory$Options0.outMimeType = null;
        bitmapFactory$Options0.inBitmap = null;
        bitmapFactory$Options0.inMutable = true;
    }

    public boolean handles(ParcelFileDescriptor parcelFileDescriptor0) {
        return u.isSupported();
    }

    public boolean handles(InputStream inputStream0) [...] // Inlined contents

    public boolean handles(ByteBuffer byteBuffer0) [...] // Inlined contents
}

