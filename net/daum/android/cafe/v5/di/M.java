package net.daum.android.cafe.v5.di;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.data.repository.T;

public final class m {
    public static final int $stable;
    public static final m INSTANCE;

    static {
        m.INSTANCE = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final T provideOcafeUserStatusRepository(OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(ocafeUserStatusController0, "feature");
        return ocafeUserStatusController0;
    }
}

