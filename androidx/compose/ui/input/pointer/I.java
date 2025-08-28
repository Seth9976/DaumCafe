package androidx.compose.ui.input.pointer;

import O.j;
import android.view.MotionEvent;

public final class i {
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final long toRawOffset-dBAh8RU(MotionEvent motionEvent0, int v) {
        return j.Offset(motionEvent0.getRawX(v), motionEvent0.getRawY(v));
    }
}

