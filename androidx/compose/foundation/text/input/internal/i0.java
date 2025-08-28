package androidx.compose.foundation.text.input.internal;

public final class i0 implements p {
    public static final int $stable;
    public static final i0 INSTANCE;

    static {
        i0.INSTANCE = new i0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override
    public String toString() {
        return "SingleLineCodepointTransformation";
    }

    @Override  // androidx.compose.foundation.text.input.internal.p
    public int transform(int v, int v1) {
        switch(v1) {
            case 10: {
                return 0x20;
            }
            case 13: {
                return 0xFEFF;
            }
            default: {
                return v1;
            }
        }
    }
}

