package com.kakao.tv.player.network.request.image;

import android.content.Context;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import androidx.compose.animation.j0;
import com.kakao.tv.player.utils.EncryptUtills;
import com.kakao.tv.player.utils.PlayerLog;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.text.N;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u001F\u0010\f\u001A\u0004\u0018\u00010\u000B2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u000E\u001A\u00020\u000B¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/kakao/tv/player/network/request/image/ImageFileCache;", "", "<init>", "()V", "", "key", "getFilename", "(Ljava/lang/String;)Ljava/lang/String;", "getTmpFilename", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "getImage", "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Bitmap;", "image", "Lkotlin/L;", "setImage", "(Landroid/content/Context;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ImageFileCache {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001A\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001A\u0004\b\u0007\u0010\b¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/network/request/image/ImageFileCache$Companion;", "", "<init>", "()V", "Lcom/kakao/tv/player/network/request/image/ImageFileCache;", "instance$delegate", "Lkotlin/l;", "getInstance", "()Lcom/kakao/tv/player/network/request/image/ImageFileCache;", "getInstance$annotations", "instance", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final ImageFileCache getInstance() {
            return (ImageFileCache)ImageFileCache.instance$delegate.getValue();
        }

        public static void getInstance$annotations() {
        }
    }

    public static final Companion Companion;
    private static final l instance$delegate;

    static {
        ImageFileCache.Companion = new Companion(null);
        ImageFileCache.instance$delegate = n.lazy(ImageFileCache.Companion.instance.2.INSTANCE);
    }

    private ImageFileCache() {
        super();
    }

    public ImageFileCache(s s0) {
        this();
    }

    private final String getFilename(String s) {
        String s1 = EncryptUtills.encrypt(s, "SHA");
        A.checkNotNullExpressionValue(s1, "EncryptUtills.encrypt(key, \"SHA\")");
        return s1;
    }

    public final Bitmap getImage(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "key");
        File file0 = context0.getExternalCacheDir();
        if(file0 != null) {
            File file1 = new File(file0, this.getFilename(s));
            if(file1.exists()) {
                try {
                    BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
                    bitmapFactory$Options0.inPurgeable = true;
                    return BitmapFactory.decodeFile(file1.getAbsolutePath(), bitmapFactory$Options0);
                }
                catch(Exception exception0) {
                    PlayerLog.e(exception0);
                }
            }
        }
        return null;
    }

    public static final ImageFileCache getInstance() {
        return ImageFileCache.Companion.getInstance();
    }

    private final String getTmpFilename(String s) {
        return j0.r(new StringBuilder(), this.getFilename(s), ".tmp");
    }

    public final void setImage(Context context0, String s, Bitmap bitmap0) {
        Throwable throwable1;
        Exception exception1;
        FileOutputStream fileOutputStream0;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(bitmap0, "image");
        File file0 = context0.getExternalCacheDir();
        if(file0 != null) {
            File file1 = new File(file0, this.getTmpFilename(s));
            File file2 = new File(file0, this.getFilename(s));
            try {
                fileOutputStream0 = null;
                fileOutputStream0 = new FileOutputStream(file1);
            }
            catch(Exception exception0) {
                exception1 = exception0;
                goto label_24;
            }
            catch(Throwable throwable0) {
                throwable1 = throwable0;
                goto label_33;
            }
            try {
                try {
                    if(N.endsWith$default(s, ".png", false, 2, null) || N.endsWith$default(s, ".PNG", false, 2, null)) {
                        bitmap0.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream0);
                    }
                    else {
                        bitmap0.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream0);
                    }
                    goto label_42;
                }
                catch(Exception exception1) {
                }
            label_24:
                PlayerLog.e(exception1);
                if(fileOutputStream0 != null) {
                    goto label_26;
                }
                goto label_30;
            }
            catch(Throwable throwable1) {
                goto label_33;
            }
            try {
            label_26:
                fileOutputStream0.close();
            }
            catch(Exception exception2) {
                PlayerLog.e(exception2);
            }
        label_30:
            file1.renameTo(file2);
            if(file1.exists()) {
                file1.delete();
                return;
            label_33:
                if(fileOutputStream0 != null) {
                    try {
                        fileOutputStream0.close();
                    }
                    catch(Exception exception3) {
                        PlayerLog.e(exception3);
                    }
                }
                file1.renameTo(file2);
                if(file1.exists()) {
                    file1.delete();
                }
                throw throwable1;
                try {
                label_42:
                    fileOutputStream0.close();
                }
                catch(Exception exception4) {
                    PlayerLog.e(exception4);
                }
                file1.renameTo(file2);
                if(file1.exists()) {
                    file1.delete();
                }
            }
        }
    }
}

