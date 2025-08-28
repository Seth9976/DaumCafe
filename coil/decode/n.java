package coil.decode;

import X0.h;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import coil.util.a;

public final class n {
    public static final n INSTANCE;
    public static final Paint a;

    static {
        n.INSTANCE = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
        n.a = new Paint(3);
    }

    public final l getExifData(String s, okio.n n0, ExifOrientationPolicy exifOrientationPolicy0) {
        if(p.supports(exifOrientationPolicy0, s)) {
            h h0 = new h(new m(n0.peek().inputStream()));
            return new l(h0.isFlipped(), h0.getRotationDegrees());
        }
        return l.NONE;
    }

    public final Bitmap reverseTransformations(Bitmap bitmap0, l l0) {
        if(!l0.isFlipped() && !p.isRotated(l0)) {
            return bitmap0;
        }
        Matrix matrix0 = new Matrix();
        float f = ((float)bitmap0.getWidth()) / 2.0f;
        float f1 = ((float)bitmap0.getHeight()) / 2.0f;
        if(l0.isFlipped()) {
            matrix0.postScale(-1.0f, 1.0f, f, f1);
        }
        if(p.isRotated(l0)) {
            matrix0.postRotate(((float)l0.getRotationDegrees()), f, f1);
        }
        RectF rectF0 = new RectF(0.0f, 0.0f, ((float)bitmap0.getWidth()), ((float)bitmap0.getHeight()));
        matrix0.mapRect(rectF0);
        float f2 = rectF0.left;
        if(f2 != 0.0f || rectF0.top != 0.0f) {
            matrix0.postTranslate(-f2, -rectF0.top);
        }
        Bitmap bitmap1 = p.isSwapped(l0) ? Bitmap.createBitmap(bitmap0.getHeight(), bitmap0.getWidth(), a.getSafeConfig(bitmap0)) : Bitmap.createBitmap(bitmap0.getWidth(), bitmap0.getHeight(), a.getSafeConfig(bitmap0));
        new Canvas(bitmap1).drawBitmap(bitmap0, matrix0, n.a);
        bitmap0.recycle();
        return bitmap1;
    }
}

