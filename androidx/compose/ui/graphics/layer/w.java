package androidx.compose.ui.graphics.layer;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.media.Image.Plane;
import android.media.Image;
import androidx.compose.ui.graphics.e0;
import kotlin.jvm.internal.A;

public abstract class w {
    public static final Bitmap access$toBitmap(Image image0) {
        Image.Plane[] arr_image$Plane = image0.getPlanes();
        A.checkNotNull(arr_image$Plane);
        Image.Plane image$Plane0 = arr_image$Plane[0];
        int v1 = image0.getWidth();
        int v2 = image0.getHeight() * v1;
        int[] arr_v = new int[v2];
        image$Plane0.getBuffer().asIntBuffer().get(arr_v);
        for(int v = 0; v < v2; ++v) {
            int v3 = arr_v[v];
            arr_v[v] = e0.toArgb-8_81llA(e0.Color(v3 & 0xFF, v3 >> 8 & 0xFF, v3 >> 16 & 0xFF, v3 >> 24 & 0xFF));
        }
        return Bitmap.createBitmap(arr_v, image0.getWidth(), image0.getHeight(), Bitmap.Config.ARGB_8888);
    }
}

