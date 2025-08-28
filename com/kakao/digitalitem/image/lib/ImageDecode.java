package com.kakao.digitalitem.image.lib;

import B.e;
import android.text.TextUtils;
import java.io.File;

public final class ImageDecode {
    public static final class FrameDecodeException extends Exception {
        public FrameDecodeException(String s, String s1) {
            StringBuilder stringBuilder0 = e.x(s, " decode failed.");
            stringBuilder0.append((TextUtils.isEmpty(s1) ? "" : ", reason : " + s1));
            super(stringBuilder0.toString());
        }
    }

    private static final int META_DECODE_ONLY = -1;
    private int backgroundColor;
    private y currentFrame;
    private String decodeFailReason;
    private boolean decodeFailed;
    private final Object decodeLock;
    private boolean encrypted;
    private String filePath;
    private int frameCount;
    private boolean hasAlpha;
    private boolean hasAnimation;
    private int height;
    private int loopCount;
    private AnimatedItemImage.Type type;
    private int viewHeight;
    private int viewWidth;
    private int width;

    private ImageDecode(AnimatedItemImage.Type animatedItemImage$Type0, boolean z) {
        this(animatedItemImage$Type0, z, 0, 0);
    }

    private ImageDecode(AnimatedItemImage.Type animatedItemImage$Type0, boolean z, int v, int v1) {
        super();
        this.decodeLock = new Object();
        this.type = animatedItemImage$Type0;
        this.encrypted = z;
        this.viewWidth = v;
        this.viewHeight = v1;
    }

    public void clearCurrentFrame() {
        __monitor_enter(this.decodeLock);
        this.currentFrame = null;
        __monitor_exit(this.decodeLock);
    }

    private void decode(String s) {
        Object object0 = this.decodeLock;
        __monitor_enter(object0);
        try {
            this.filePath = s;
            try {
                this.decodeFailed = false;
                switch(w.a[this.type.ordinal()]) {
                    case 1: {
                        this.nativeWebpImageResizeDecode(s, -1, this.encrypted, this.viewWidth, this.viewHeight);
                        break;
                    }
                    case 2: {
                        this.nativeGifImageDecode(s, -1, this.encrypted);
                    }
                }
                if(this.decodeFailed) {
                    this.deleteBrokenFile();
                    throw new FrameDecodeException(s, this.decodeFailReason);
                }
            }
            catch(OutOfMemoryError unused_ex) {
                F.gc();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public static a decodeImageFromPath(String s, AnimatedItemImage.Type animatedItemImage$Type0, boolean z, int v, int v1) {
        if(!g.isLoadedLibrary()) {
            try {
                System.loadLibrary("digitalitem_image_decoder");
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
        }
        ImageDecode imageDecode0 = new ImageDecode(animatedItemImage$Type0, z, v, v1);
        imageDecode0.decode(s);
        a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a0.b = imageDecode0;
        return a0;
    }

    private void deleteBrokenFile() {
        if(TextUtils.isEmpty(this.filePath)) {
            return;
        }
        File file0 = new File(this.filePath);
        if(file0.exists()) {
            file0.delete();
        }
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public y getFrame(int v) {
        if(TextUtils.isEmpty(this.filePath)) {
            return null;
        }
        if(this.currentFrame != null && this.currentFrame.getFrameIndex() == v) {
            return this.currentFrame;
        }
        Object object0 = this.decodeLock;
        __monitor_enter(object0);
        try {
            if(this.currentFrame != null && this.currentFrame.getFrameIndex() == v) {
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_7:
        __monitor_exit(object0);
        return this.currentFrame;
        try {
        label_9:
            this.decodeFailed = false;
            switch(w.a[this.type.ordinal()]) {
                case 1: {
                    this.nativeWebpImageResizeDecode(this.filePath, v, this.encrypted, this.viewWidth, this.viewHeight);
                    break;
                }
                case 2: {
                    this.nativeGifImageDecode(this.filePath, v, this.encrypted);
                }
            }
        }
        catch(OutOfMemoryError unused_ex) {
            goto label_19;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        if(this.decodeFailed) {
            try {
                try {
                    this.currentFrame = null;
                    this.deleteBrokenFile();
                    throw new FrameDecodeException(this.filePath, this.decodeFailReason);
                }
                catch(OutOfMemoryError unused_ex) {
                label_19:
                    this.currentFrame = null;
                    F.gc();
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
        }
        __monitor_exit(object0);
        return this.currentFrame;
    }

    public int getFrameCount() {
        return this.frameCount;
    }

    public int getHeight() {
        return this.height;
    }

    public int getLoopCount() {
        return this.loopCount;
    }

    public AnimatedItemImage.Type getType() {
        return this.type;
    }

    public int getViewHeight() {
        return this.viewHeight;
    }

    public int getViewWidth() {
        return this.viewWidth;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean hasAlpha() {
        return this.hasAlpha;
    }

    public boolean hasAnimation() {
        return this.hasAnimation;
    }

    public boolean isDecodeFailed() {
        return this.decodeFailed;
    }

    private native void nativeGifImageDecode(String arg1, int arg2, boolean arg3) {
    }

    private native void nativeWebpImageDecode(String arg1, int arg2, boolean arg3) {
    }

    private native void nativeWebpImageResizeDecode(String arg1, int arg2, boolean arg3, int arg4, int arg5) {
    }

    private void onDecodeFailed(String s) {
        this.decodeFailed = true;
        this.decodeFailReason = s;
    }

    private void onFrame(int[] arr_v, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        this.currentFrame = new x().setFrame(arr_v).setFrameIndex(v).setX(v1).setY(v2).setWidth(v3).setHeight(v4).setDuration(v5).setDispose(v6).setBlend(v7).build();
    }

    private void onFrameInfo(int v, int v1, int v2) {
        this.loopCount = v;
        this.frameCount = v1;
        this.backgroundColor = v2;
    }

    private void onImageInfo(int v, int v1, boolean z, boolean z1) {
        this.width = v;
        this.height = v1;
        this.hasAlpha = z;
        this.hasAnimation = z1;
    }
}

