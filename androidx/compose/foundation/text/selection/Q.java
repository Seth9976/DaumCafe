package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.I;

public final class q implements c {
    public static final q INSTANCE;

    static {
        q.INSTANCE = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.foundation.text.selection.c
    public final long getBoundary-fzxv0v0(m m0, int v) {
        return I.getParagraphBoundary(m0.getInputText(), v);
    }
}

