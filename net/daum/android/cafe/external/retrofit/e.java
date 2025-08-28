package net.daum.android.cafe.external.retrofit;

import net.daum.android.cafe.dao.base.a;

public final class e extends w {
    public static final int $stable;
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Lnet/daum/android/cafe/external/retrofit/w;-><init>()V
        e.$stable = 8;
    }

    @Override  // net.daum.android.cafe.external.retrofit.w
    public String mockServerUrl() {
        return "https://a9e29d067af247.testlab.onkakao.net";
    }

    @Override  // net.daum.android.cafe.external.retrofit.w
    public String serverUrl() {
        return a.INSTANCE.getCafeUrl();
    }
}

