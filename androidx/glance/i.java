package androidx.glance;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import f1.a;

public final class i {
    public static final int $stable;
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final h buttonColors(a a0, a a1, o o0, int v, int v1) {
        ((s)o0).startReplaceableGroup(0xC58A4F9);
        if((v1 & 1) != 0) {
            a0 = z.INSTANCE.getColors(((s)o0), 6).getPrimary();
        }
        if((v1 & 2) != 0) {
            a1 = z.INSTANCE.getColors(((s)o0), 6).getOnPrimary();
        }
        h h0 = new h(a0, a1);
        ((s)o0).endReplaceableGroup();
        return h0;
    }
}

