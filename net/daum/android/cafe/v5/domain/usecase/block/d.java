package net.daum.android.cafe.v5.domain.usecase.block;

import kotlin.jvm.internal.A;

public final class d implements b {
    public static final int $stable;
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.block.b
    public boolean invoke(String s) {
        A.checkNotNullParameter(s, "profileId");
        return false;
    }
}

