package me.saket.telephoto.zoomable.internal;

import android.os.Build.VERSION;

public final class d {
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int getGESTURE_END() {
        return Build.VERSION.SDK_INT < 30 ? 6 : 13;
    }
}

