package net.daum.android.cafe.external.retrofit;

import net.daum.android.cafe.dao.base.a;

public final class k extends w {
    public static final int $stable;
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Lnet/daum/android/cafe/external/retrofit/w;-><init>()V
        k.$stable = 8;
    }

    @Override  // net.daum.android.cafe.external.retrofit.w
    public String mockServerUrl() {
        return "https://fca628794e824e.testlab.onkakao.net";
    }

    @Override  // net.daum.android.cafe.external.retrofit.w
    public String serverUrl() {
        return a.INSTANCE.getOcafeUrl();
    }
}

