package N;

import android.view.ViewStructure;

public final class e {
    public static final int $stable;
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int addChildCount(ViewStructure viewStructure0, int v) {
        return viewStructure0.addChildCount(v);
    }

    public final ViewStructure newChild(ViewStructure viewStructure0, int v) {
        return viewStructure0.newChild(v);
    }

    public final void setDimens(ViewStructure viewStructure0, int v, int v1, int v2, int v3, int v4, int v5) {
        viewStructure0.setDimens(v, v1, v2, v3, v4, v5);
    }

    public final void setId(ViewStructure viewStructure0, int v, String s, String s1, String s2) {
        viewStructure0.setId(v, s, s1, s2);
    }
}

