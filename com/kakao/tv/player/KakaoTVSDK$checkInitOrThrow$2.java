package com.kakao.tv.player;

import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
final class KakaoTVSDK.checkInitOrThrow.2 extends MutablePropertyReference0Impl {
    public KakaoTVSDK.checkInitOrThrow.2(KakaoTVSDK kakaoTVSDK0) {
        super(kakaoTVSDK0, KakaoTVSDK.class, "config", "getConfig()Lcom/kakao/tv/player/KakaoTVSDK$Config;", 0);
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference0Impl
    public Object get() {
        KakaoTVSDK kakaoTVSDK0 = (KakaoTVSDK)this.receiver;
        return KakaoTVSDK.getConfig();
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference0Impl
    public void set(Object object0) {
        KakaoTVSDK kakaoTVSDK0 = (KakaoTVSDK)this.receiver;
        KakaoTVSDK.access$setConfig$p(((Config)object0));
    }
}

