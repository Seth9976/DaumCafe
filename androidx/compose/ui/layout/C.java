package androidx.compose.ui.layout;

public abstract class c {
    public static final I a;
    public static final I b;

    static {
        c.a = new I(AlignmentLineKt.FirstBaseline.1.INSTANCE);
        c.b = new I(AlignmentLineKt.LastBaseline.1.INSTANCE);
    }

    public static final I getFirstBaseline() {
        return c.a;
    }

    public static final I getLastBaseline() {
        return c.b;
    }

    public static final int merge(b b0, int v, int v1) {
        return ((Number)b0.getMerger$ui_release().invoke(v, v1)).intValue();
    }
}

