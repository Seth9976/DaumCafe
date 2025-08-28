package androidx.compose.ui.graphics.layer;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import androidx.compose.ui.graphics.e;
import g0.A;
import kotlin.coroutines.d;

public final class s implements r {
    public static final s INSTANCE;

    static {
        s.INSTANCE = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.graphics.layer.r
    public Object toBitmap(GraphicsLayer graphicsLayer0, d d0) {
        long v = graphicsLayer0.getSize-YbymL2g();
        Object object0 = Bitmap.createBitmap(A.getWidth-impl(v), A.getHeight-impl(v), Bitmap.Config.ARGB_8888);
        graphicsLayer0.draw$ui_graphics_release(e.Canvas(new Canvas(((Bitmap)object0))), null);
        return object0;
    }
}

