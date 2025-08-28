package androidx.compose.foundation.text.input.internal;

import O.l;
import android.view.inputmethod.CursorAnchorInfo.Builder;
import androidx.compose.ui.text.a0;

public final class z {
    public static final int $stable;
    public static final z INSTANCE;

    static {
        z.INSTANCE = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final CursorAnchorInfo.Builder addVisibleLineBounds(CursorAnchorInfo.Builder cursorAnchorInfo$Builder0, a0 a00, l l0) {
        if(!l0.isEmpty()) {
            int v = a00.getLineForVerticalPosition(l0.getTop());
            int v1 = a00.getLineForVerticalPosition(l0.getBottom());
            if(v <= v1) {
                while(true) {
                    cursorAnchorInfo$Builder0.addVisibleLineBounds(a00.getLineLeft(v), a00.getLineTop(v), a00.getLineRight(v), a00.getLineBottom(v));
                    if(v == v1) {
                        break;
                    }
                    ++v;
                }
            }
        }
        return cursorAnchorInfo$Builder0;
    }
}

