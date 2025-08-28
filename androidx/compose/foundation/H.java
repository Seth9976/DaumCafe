package androidx.compose.foundation;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

public final class h {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final EdgeEffect create(Context context0, AttributeSet attributeSet0) {
        try {
            return new EdgeEffect(context0, attributeSet0);
        }
        catch(Throwable unused_ex) {
            return new EdgeEffect(context0);
        }
    }

    public final float getDistance(EdgeEffect edgeEffect0) {
        try {
            return edgeEffect0.getDistance();
        }
        catch(Throwable unused_ex) {
            return 0.0f;
        }
    }

    public final float onPullDistance(EdgeEffect edgeEffect0, float f, float f1) {
        try {
            return edgeEffect0.onPullDistance(f, f1);
        }
        catch(Throwable unused_ex) {
            edgeEffect0.onPull(f, f1);
            return 0.0f;
        }
    }
}

