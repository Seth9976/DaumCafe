package androidx.compose.foundation.text.selection;

public final class r implements c {
    public static final r INSTANCE;

    static {
        r.INSTANCE = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.foundation.text.selection.c
    public final long getBoundary-fzxv0v0(m m0, int v) {
        return m0.getTextLayoutResult().getWordBoundary--jx7JFs(v);
    }
}

