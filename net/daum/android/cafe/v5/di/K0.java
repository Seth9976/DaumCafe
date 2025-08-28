package net.daum.android.cafe.v5.di;

import androidx.fragment.app.J;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;

public final class k0 {
    public static final int $stable;
    public static final k0 INSTANCE;

    static {
        k0.INSTANCE = new k0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final CafeNewBaseFragment provideCafeNewBaseFragment(J j0) {
        A.checkNotNullParameter(j0, "fragment");
        return (CafeNewBaseFragment)j0;
    }
}

