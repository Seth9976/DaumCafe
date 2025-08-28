package com.kakao.tv.player.utils;

import U7.a;
import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.external.ExternalTiaraTracker;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/kakao/tv/player/external/ExternalTiaraTracker;", "invoke"}, k = 3, mv = {1, 4, 1})
final class TiaraUtils.tracker.2 extends Lambda implements a {
    public static final TiaraUtils.tracker.2 INSTANCE;

    static {
        TiaraUtils.tracker.2.INSTANCE = new TiaraUtils.tracker.2();
    }

    public TiaraUtils.tracker.2() {
        super(0);
    }

    public final ExternalTiaraTracker invoke() {
        return KakaoTVSDK.externalTrackerFactory == null ? null : KakaoTVSDK.externalTrackerFactory.create("tv_sdk.m.app");
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

