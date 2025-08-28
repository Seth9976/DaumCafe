package com.kakao.kandinsky.bitmap.bitmap;

import X0.h;
import android.content.ContentResolver;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Size;
import com.kakao.kandinsky.utils.Logger;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.io.c;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000BH\u0007J\u001A\u0010\f\u001A\u0004\u0018\u00010\u00072\u0006\u0010\n\u001A\u00020\u000B2\u0006\u0010\b\u001A\u00020\tH\u0002J\u001C\u0010\r\u001A\u00020\u0007*\u00020\u000E2\u0006\u0010\n\u001A\u00020\u000B2\u0006\u0010\b\u001A\u00020\tH\u0002R\u0014\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/bitmap/bitmap/BitmapUtils;", "", "()V", "isRotation90Values", "", "", "getBitmapSize", "Landroid/util/Size;", "uri", "Landroid/net/Uri;", "contentResolver", "Landroid/content/ContentResolver;", "getExifSize", "getOutputSize", "Landroid/graphics/BitmapFactory$Options;", "bitmap_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BitmapUtils {
    public static final BitmapUtils INSTANCE;
    private static final List isRotation90Values;

    static {
        BitmapUtils.INSTANCE = new BitmapUtils();
        BitmapUtils.isRotation90Values = h0.listOf(new Integer[]{6, 8, 5, 7});
    }

    private BitmapUtils() {
        super();
    }

    @f
    public final Size getBitmapSize(Uri uri0, ContentResolver contentResolver0) {
        A.checkNotNullParameter(uri0, "uri");
        A.checkNotNullParameter(contentResolver0, "contentResolver");
        Size size0 = this.getExifSize(contentResolver0, uri0);
        return size0 == null ? this.getOutputSize(new BitmapFactory.Options(), contentResolver0, uri0) : size0;
    }

    private final Size getExifSize(ContentResolver contentResolver0, Uri uri0) {
        Size size0;
        InputStream inputStream0 = contentResolver0.openInputStream(uri0);
        if(inputStream0 != null) {
            try {
                h h0 = new h(inputStream0);
                int v = h0.getAttributeInt("Orientation", 0);
                int v1 = h0.getAttributeInt("ImageWidth", 0);
                int v2 = h0.getAttributeInt("ImageLength", 0);
                Logger.INSTANCE.log("bitmap exif " + v + " " + v1 + " " + v2);
                if(v == 0 || v1 == 0 || v2 == 0) {
                    size0 = null;
                }
                else if(BitmapUtils.isRotation90Values.contains(v)) {
                    size0 = new Size(v2, v1);
                }
                else {
                    size0 = new Size(v1, v2);
                }
                goto label_20;
            }
            catch(Throwable throwable0) {
            }
            try {
                throw throwable0;
            }
            catch(Throwable throwable1) {
                c.closeFinally(inputStream0, throwable0);
                throw throwable1;
            }
        label_20:
            c.closeFinally(inputStream0, null);
            return size0;
        }
        return null;
    }

    private final Size getOutputSize(BitmapFactory.Options bitmapFactory$Options0, ContentResolver contentResolver0, Uri uri0) {
        bitmapFactory$Options0.inJustDecodeBounds = true;
        InputStream inputStream0 = contentResolver0.openInputStream(uri0);
        if(inputStream0 != null) {
            try {
                BitmapFactory.decodeStream(inputStream0, null, bitmapFactory$Options0);
            }
            catch(Throwable throwable0) {
                c.closeFinally(inputStream0, throwable0);
                throw throwable0;
            }
            c.closeFinally(inputStream0, null);
        }
        bitmapFactory$Options0.inJustDecodeBounds = false;
        Logger.INSTANCE.log("bitmap option " + bitmapFactory$Options0.outWidth + " " + bitmapFactory$Options0.outHeight);
        return new Size(bitmapFactory$Options0.outWidth, bitmapFactory$Options0.outHeight);
    }
}

