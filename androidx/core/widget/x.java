package androidx.core.widget;

import android.graphics.drawable.Icon;
import android.widget.RemoteViews;
import kotlin.jvm.internal.A;

public final class x {
    public static final x INSTANCE;

    static {
        x.INSTANCE = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void setIcon(RemoteViews remoteViews0, int v, String s, Icon icon0) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setIcon(v, s, icon0);
    }
}

