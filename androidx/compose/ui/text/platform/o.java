package androidx.compose.ui.text.platform;

import androidx.compose.runtime.a2;

public final class o implements p {
    public static final int $stable;
    public static final o INSTANCE;
    public static p a;

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        o.a = new m();
        o.$stable = 8;
    }

    @Override  // androidx.compose.ui.text.platform.p
    public a2 getFontLoaded() {
        return o.a.getFontLoaded();
    }

    public final void setDelegateForTesting$ui_text_release(p p0) {
        if(p0 == null) {
            p0 = new m();
        }
        o.a = p0;
    }
}

