package c0;

import android.text.SegmentFinder;

public final class b {
    public static final int $stable;
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final SegmentFinder toAndroidSegmentFinder$ui_text_release(g g0) {
        return new a(g0);
    }
}

