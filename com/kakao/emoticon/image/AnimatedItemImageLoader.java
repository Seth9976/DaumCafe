package com.kakao.emoticon.image;

import R6.c;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.kakao.digitalitem.image.lib.AnimatedItemImage.Type;
import com.kakao.digitalitem.image.lib.E;
import com.kakao.digitalitem.image.lib.b;
import com.kakao.digitalitem.image.lib.g;
import com.kakao.digitalitem.image.lib.t;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.Future;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class AnimatedItemImageLoader extends Enum {
    private static final AnimatedItemImageLoader[] $VALUES;
    public static final enum AnimatedItemImageLoader INSTANCE;
    private final SparseArray downloadFutures;
    private final E downloadingExecutor;
    private final Handler handler;
    private final g imageDecoder;

    static {
        AnimatedItemImageLoader.INSTANCE = new AnimatedItemImageLoader("INSTANCE", 0);
        AnimatedItemImageLoader.$VALUES = new AnimatedItemImageLoader[]{AnimatedItemImageLoader.INSTANCE};
    }

    private AnimatedItemImageLoader(String s, int v) {
        super(s, v);
        Handler handler0 = new Handler(Looper.getMainLooper());
        this.handler = handler0;
        g g0 = new g(handler0);
        this.imageDecoder = g0;
        g0.setBitmapDensity(0xF0);
        this.downloadingExecutor = new E();
        this.downloadFutures = new SparseArray();
    }

    public static boolean access$000(AnimatedItemImageLoader animatedItemImageLoader0, File file0, b b0, boolean z, AnimatedItemImage.Type animatedItemImage$Type0, boolean z1) {
        return animatedItemImageLoader0.decodeImage(file0, b0, z, animatedItemImage$Type0, z1);
    }

    public static Handler access$100(AnimatedItemImageLoader animatedItemImageLoader0) {
        return animatedItemImageLoader0.handler;
    }

    private void cancelDownloadFuture(int v) {
        Future future0 = (Future)this.downloadFutures.get(v);
        if(future0 != null) {
            future0.cancel(true);
            this.downloadFutures.remove(v);
        }
    }

    public void cancelLoadingImage(t t0) {
        int v = t0.hashCode();
        this.downloadingExecutor.cancel(v);
        this.imageDecoder.cancelDecoding(v);
        this.cancelDownloadFuture(v);
    }

    private boolean decodeImage(File file0, b b0, boolean z, AnimatedItemImage.Type animatedItemImage$Type0, boolean z1) {
        if(file0 != null && file0.exists()) {
            this.imageDecoder.loadImage(file0, b0, z, animatedItemImage$Type0, z1);
            return true;
        }
        return false;
    }

    private void download(b b0, boolean z, String s, File file0, AnimatedItemImage.Type animatedItemImage$Type0, boolean z1) {
        c c0 = new c(new R6.b(this, b0, z, animatedItemImage$Type0, z1), file0);
        this.downloadingExecutor.execute(b0.hashCode(), c0);
    }

    private static String getExtension(String s) {
        return s.substring(s.lastIndexOf(".") + 1, s.length()).toLowerCase(Locale.US);
    }

    public void loadImage(b b0, String s, AnimatedItemImage.Type animatedItemImage$Type0, boolean z) {
        File file0 = new File(s);
        if(this.decodeImage(file0, b0, z, animatedItemImage$Type0, true)) {
            this.downloadingExecutor.cancel(b0.hashCode());
            return;
        }
        this.download(b0, z, s, file0, animatedItemImage$Type0, false);
    }

    public void loadImage(b b0, String s, boolean z) {
        File file0 = new File(s);
        AnimatedItemImage.Type animatedItemImage$Type0 = AnimatedItemImage.Type.toType(AnimatedItemImageLoader.getExtension(s));
        if(this.decodeImage(file0, b0, z, animatedItemImage$Type0, false)) {
            this.downloadingExecutor.cancel(b0.hashCode());
            return;
        }
        this.download(b0, z, s, file0, animatedItemImage$Type0, false);
    }

    public void resetMemoryCache() {
        this.imageDecoder.resetCache();
    }

    public static AnimatedItemImageLoader valueOf(String s) {
        return (AnimatedItemImageLoader)Enum.valueOf(AnimatedItemImageLoader.class, s);
    }

    public static AnimatedItemImageLoader[] values() {
        return (AnimatedItemImageLoader[])AnimatedItemImageLoader.$VALUES.clone();
    }
}

