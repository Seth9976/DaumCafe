package c1;

import android.widget.RemoteViews;
import androidx.core.widget.C;

public final class m {
    public static final m INSTANCE;

    static {
        m.INSTANCE = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void setTextViewGravity(RemoteViews remoteViews0, int v, int v1) {
        C.setTextViewGravity(remoteViews0, v, v1);
    }
}

