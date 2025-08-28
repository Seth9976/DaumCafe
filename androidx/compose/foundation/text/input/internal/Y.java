package androidx.compose.foundation.text.input.internal;

import A6.a;
import O.l;
import android.view.inputmethod.CursorAnchorInfo.Builder;
import androidx.compose.ui.graphics.k1;

public final class y {
    public static final int $stable;
    public static final y INSTANCE;

    static {
        y.INSTANCE = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final CursorAnchorInfo.Builder setEditorBoundsInfo(CursorAnchorInfo.Builder cursorAnchorInfo$Builder0, l l0) {
        return a.o(cursorAnchorInfo$Builder0, a.r(a.D(a.q(a.p(), k1.toAndroidRectF(l0)), k1.toAndroidRectF(l0))));
    }
}

