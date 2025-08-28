package androidx.glance.appwidget;

import android.widget.RemoteViews;
import java.util.Map;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final RemoteViews createRemoteViews(Map map0) {
        return new RemoteViews(map0);
    }
}

