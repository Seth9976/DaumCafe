package c1;

import android.graphics.drawable.Icon;
import android.widget.RemoteViews;

public final class f {
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void setImageViewIcon(RemoteViews remoteViews0, int v, Icon icon0) {
        remoteViews0.setImageViewIcon(v, icon0);
    }
}

