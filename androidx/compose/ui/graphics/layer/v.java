package androidx.compose.ui.graphics.layer;

import android.graphics.Bitmap;
import kotlin.coroutines.d;

public final class v implements r {
    public static final v INSTANCE;

    static {
        v.INSTANCE = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.graphics.layer.r
    public Object toBitmap(GraphicsLayer graphicsLayer0, d d0) {
        return Bitmap.createBitmap(new u(graphicsLayer0));
    }
}

