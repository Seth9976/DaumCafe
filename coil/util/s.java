package coil.util;

import W7.d;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.decode.h;
import coil.size.Scale;
import coil.size.b;
import coil.size.j;

public final class s {
    public static final s INSTANCE;

    static {
        s.INSTANCE = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Bitmap convertToBitmap(Drawable drawable0, Bitmap.Config bitmap$Config0, j j0, Scale scale0, boolean z) {
        if(drawable0 instanceof BitmapDrawable) {
            Bitmap bitmap0 = ((BitmapDrawable)drawable0).getBitmap();
            if(bitmap0.getConfig() == a.toSoftware(bitmap$Config0) && (z || h.computeSizeMultiplier(bitmap0.getWidth(), bitmap0.getHeight(), (b.isOriginal(j0) ? bitmap0.getWidth() : q.toPx(j0.getWidth(), scale0)), (b.isOriginal(j0) ? bitmap0.getHeight() : q.toPx(j0.getHeight(), scale0)), scale0) == 1.0)) {
                return bitmap0;
            }
        }
        Drawable drawable1 = drawable0.mutate();
        int v = q.getWidth(drawable1);
        int v1 = 0x200;
        if(v <= 0) {
            v = 0x200;
        }
        int v2 = q.getHeight(drawable1);
        if(v2 > 0) {
            v1 = v2;
        }
        double f = h.computeSizeMultiplier(v, v1, (b.isOriginal(j0) ? v : q.toPx(j0.getWidth(), scale0)), (b.isOriginal(j0) ? v1 : q.toPx(j0.getHeight(), scale0)), scale0);
        int v3 = d.roundToInt(((double)v) * f);
        int v4 = d.roundToInt(f * ((double)v1));
        Bitmap bitmap1 = Bitmap.createBitmap(v3, v4, a.toSoftware(bitmap$Config0));
        Rect rect0 = drawable1.getBounds();
        int v5 = rect0.left;
        int v6 = rect0.top;
        int v7 = rect0.right;
        int v8 = rect0.bottom;
        drawable1.setBounds(0, 0, v3, v4);
        drawable1.draw(new Canvas(bitmap1));
        drawable1.setBounds(v5, v6, v7, v8);
        return bitmap1;
    }
}

