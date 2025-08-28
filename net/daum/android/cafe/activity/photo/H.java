package net.daum.android.cafe.activity.photo;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.io.File;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.DevicePhoto;
import net.daum.android.cafe.model.photo.ImageEditInfo;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.Z;

public final class h {
    public static final int $stable;

    public h() {
        super();
    }

    public final Bitmap crop(ImageEditInfo imageEditInfo0) {
        Bitmap bitmap2;
        A.checkNotNullParameter(imageEditInfo0, "imageEditInfo");
        if(imageEditInfo0.getOriginalBitmap() == null) {
            return null;
        }
        try {
            DevicePhoto devicePhoto0 = imageEditInfo0.getDevicePhoto();
            A.checkNotNullExpressionValue(devicePhoto0, "getDevicePhoto(...)");
            Bitmap bitmap0 = imageEditInfo0.getOriginalBitmap();
            A.checkNotNullExpressionValue(bitmap0, "getOriginalBitmap(...)");
            int v = imageEditInfo0.getX();
            int v1 = imageEditInfo0.getY();
            int v2 = imageEditInfo0.getWidth();
            int v3 = imageEditInfo0.getHeight();
            if(v + v2 > bitmap0.getWidth()) {
                v2 = bitmap0.getWidth() - v;
            }
            if(v2 % 2 != 0) {
                v2 = v2 <= 1 ? 2 : v2 - 1;
            }
            if(v1 + v3 > bitmap0.getHeight()) {
                v3 = bitmap0.getHeight() - v1;
            }
            Bitmap bitmap1 = Bitmap.createBitmap(bitmap0, v, v1, v2, v3);
            if(bitmap1 == null) {
                bitmap2 = null;
            }
            else {
                bitmap2 = Bitmap.createBitmap(bitmap1.getWidth(), bitmap1.getHeight(), bitmap1.getConfig());
                A.checkNotNullExpressionValue(bitmap2, "createBitmap(...)");
                Canvas canvas0 = new Canvas(bitmap2);
                canvas0.drawColor(-1);
                canvas0.drawBitmap(bitmap1, 0.0f, 0.0f, null);
                bitmap1.recycle();
            }
            if(bitmap2 != null) {
                File file0 = V.createTempImageFile();
                if(file0 != null && Z.saveBitmap(file0, bitmap2)) {
                    devicePhoto0.setCroppedPath(file0.getAbsolutePath());
                    return bitmap2;
                }
            }
            return null;
        }
        catch(OutOfMemoryError unused_ex) {
            throw new RuntimeException();
        }
    }
}

