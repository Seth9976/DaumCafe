package androidx.compose.material3;

import androidx.compose.ui.window.SecureFlagPolicy;
import kotlin.f;

public final class b1 {
    public static final int $stable;
    public static final b1 INSTANCE;
    public static final i1 a;

    static {
        b1.INSTANCE = new b1();  // 初始化器: Ljava/lang/Object;-><init>()V
        b1.a = new i1(false, 1, null);
    }

    public final i1 getProperties() {
        return b1.a;
    }

    @f
    public final i1 properties(SecureFlagPolicy secureFlagPolicy0, boolean z, boolean z1) {
        return new i1(secureFlagPolicy0, z1);
    }

    public static i1 properties$default(b1 b10, SecureFlagPolicy secureFlagPolicy0, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            secureFlagPolicy0 = SecureFlagPolicy.Inherit;
        }
        if((v & 2) != 0) {
            z = true;
        }
        if((v & 4) != 0) {
            z1 = true;
        }
        return b10.properties(secureFlagPolicy0, z, z1);
    }
}

