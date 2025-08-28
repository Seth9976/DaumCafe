package androidx.compose.foundation.text.input.internal;

import A6.a;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

public final class k {
    public static final int $stable;
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void startStylusHandwriting(InputMethodManager inputMethodManager0, View view0) {
        a.y(inputMethodManager0, view0);
    }
}

