package com.bumptech.glide.load.resource.bitmap;

import B.e;
import D2.q;
import D2.r;
import D2.s;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build.VERSION;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.load.engine.X;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class h0 implements s {
    public static final long DEFAULT_FRAME = -1L;
    public static final q FRAME_OPTION;
    public static final q TARGET_FRAME;
    public final e0 a;
    public final d b;
    public final f0 c;
    public static final f0 d;
    public static final List e;

    static {
        h0.TARGET_FRAME = q.disk("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new Z());
        h0.FRAME_OPTION = q.disk("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new a0());
        h0.d = new f0();  // 初始化器: Ljava/lang/Object;-><init>()V
        h0.e = Collections.unmodifiableList(Arrays.asList(new String[]{"TP1A", "TD1A.220804.031"}));
    }

    public h0(d d0, e0 e00) {
        super();
        this.b = d0;
        this.a = e00;
        this.c = h0.d;
    }

    public final Bitmap a(Object object0, MediaMetadataRetriever mediaMetadataRetriever0, long v, int v1, int v2, int v3, w w0) {
        int v5;
        MediaExtractor mediaExtractor0;
        Bitmap bitmap0 = null;
        if(Build.DEVICE != null && Build.DEVICE.matches(".+_cheets|cheets_.+")) {
            try {
                if("video/webm".equals(mediaMetadataRetriever0.extractMetadata(12))) {
                    mediaExtractor0 = new MediaExtractor();
                    goto label_8;
                }
                goto label_29;
            }
            catch(Throwable throwable0) {
                mediaExtractor0 = null;
                goto label_15;
            }
            try {
            label_8:
                this.a.initializeExtractor(mediaExtractor0, object0);
                int v4 = mediaExtractor0.getTrackCount();
                v5 = 0;
                while(true) {
                    if(v5 >= v4) {
                        goto label_28;
                    }
                    if("video/x-vnd.on2.vp8".equals(mediaExtractor0.getTrackFormat(v5).getString("mime"))) {
                        goto label_26;
                    }
                    ++v5;
                }
            }
            catch(Throwable throwable0) {
            }
            try {
            label_15:
                if(Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", throwable0);
                }
            }
            catch(Throwable throwable1) {
                if(mediaExtractor0 != null) {
                    mediaExtractor0.release();
                }
                throw throwable1;
            }
            if(mediaExtractor0 == null) {
                goto label_29;
            }
            goto label_28;
        label_26:
            mediaExtractor0.release();
            throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
        label_28:
            mediaExtractor0.release();
        }
    label_29:
        if(v2 != 0x80000000 && v3 != 0x80000000 && w0 != w.NONE) {
            try {
                int v6 = Integer.parseInt(mediaMetadataRetriever0.extractMetadata(18));
                int v7 = Integer.parseInt(mediaMetadataRetriever0.extractMetadata(19));
                switch(Integer.parseInt(mediaMetadataRetriever0.extractMetadata(24))) {
                    case 90: 
                    case 270: {
                        int v8 = v7;
                        v7 = v6;
                        v6 = v8;
                    }
                }
                float f = w0.getScaleFactor(v6, v7, v2, v3);
                bitmap0 = mediaMetadataRetriever0.getScaledFrameAtTime(v, v1, Math.round(((float)v6) * f), Math.round(f * ((float)v7)));
            }
            catch(Throwable throwable2) {
                if(Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", throwable2);
                }
            }
        }
        if(bitmap0 == null) {
            bitmap0 = mediaMetadataRetriever0.getFrameAtTime(v, v1);
        }
        if(Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            for(Object object1: h0.e) {
                if(!Build.ID.startsWith(((String)object1))) {
                    continue;
                }
                goto label_52;
            }
        }
        else if(Build.VERSION.SDK_INT >= 30 && Build.VERSION.SDK_INT < 33) {
            try {
            label_52:
                String s = mediaMetadataRetriever0.extractMetadata(36);
                String s1 = mediaMetadataRetriever0.extractMetadata(35);
                int v9 = Integer.parseInt(s);
                if((v9 == 6 || v9 == 7) && Integer.parseInt(s1) == 6 && Math.abs(Integer.parseInt(mediaMetadataRetriever0.extractMetadata(24))) == 180) {
                    goto label_60;
                }
            }
            catch(NumberFormatException unused_ex) {
                if(Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
                }
            }
            goto label_65;
        label_60:
            if(Log.isLoggable("VideoDecoder", 3)) {
                Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
            }
            Matrix matrix0 = new Matrix();
            matrix0.postRotate(180.0f, ((float)bitmap0.getWidth()) / 2.0f, ((float)bitmap0.getHeight()) / 2.0f);
            bitmap0 = Bitmap.createBitmap(bitmap0, 0, 0, bitmap0.getWidth(), bitmap0.getHeight(), matrix0, true);
        }
    label_65:
        if(bitmap0 == null) {
            throw new VideoDecoder.VideoDecoderException();
        }
        return bitmap0;
    }

    public static s asset(d d0) {
        return new h0(d0, new b0());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static s byteBuffer(d d0) {
        return new h0(d0, new d0());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // D2.s
    public X decode(Object object0, int v, int v1, r r0) {
        Bitmap bitmap0;
        long v2 = (long)(((Long)r0.get(h0.TARGET_FRAME)));
        if(v2 < 0L && v2 != -1L) {
            throw new IllegalArgumentException(e.m(v2, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "));
        }
        Integer integer0 = (Integer)r0.get(h0.FRAME_OPTION);
        if(integer0 == null) {
            integer0 = 2;
        }
        w w0 = (w)r0.get(w.OPTION);
        if(w0 == null) {
            w0 = w.DEFAULT;
        }
        MediaMetadataRetriever mediaMetadataRetriever0 = this.c.build();
        try {
            this.a.initializeRetriever(mediaMetadataRetriever0, object0);
            bitmap0 = this.a(object0, mediaMetadataRetriever0, v2, ((int)integer0), v, v1, w0);
        }
        catch(Throwable throwable0) {
            if(Build.VERSION.SDK_INT < 29) {
            }
            mediaMetadataRetriever0.release();
            throw throwable0;
        }
        if(Build.VERSION.SDK_INT >= 29) {
            mediaMetadataRetriever0.release();
            return com.bumptech.glide.load.resource.bitmap.e.obtain(bitmap0, this.b);
        }
        mediaMetadataRetriever0.release();
        return com.bumptech.glide.load.resource.bitmap.e.obtain(bitmap0, this.b);
    }

    @Override  // D2.s
    public boolean handles(Object object0, r r0) {
        return true;
    }

    public static s parcel(d d0) {
        return new h0(d0, new g0());  // 初始化器: Ljava/lang/Object;-><init>()V
    }
}

