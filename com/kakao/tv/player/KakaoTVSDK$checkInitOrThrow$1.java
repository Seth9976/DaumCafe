package com.kakao.tv.player;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
final class KakaoTVSDK.checkInitOrThrow.1 extends MutablePropertyReference0Impl {
    public KakaoTVSDK.checkInitOrThrow.1(KakaoTVSDK kakaoTVSDK0) {
        super(kakaoTVSDK0, KakaoTVSDK.class, "applicationContext", "getApplicationContext()Landroid/content/Context;", 0);
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference0Impl
    public Object get() {
        KakaoTVSDK kakaoTVSDK0 = (KakaoTVSDK)this.receiver;
        return KakaoTVSDK.getApplicationContext();
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference0Impl
    public void set(Object object0) {
        KakaoTVSDK kakaoTVSDK0 = (KakaoTVSDK)this.receiver;
        KakaoTVSDK.access$setApplicationContext$p(((Context)object0));
    }
}

