package com.kakao.tv.player.view;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/view/KTVPlayerPresenterEventListener;", "", "", "checkShowCustomAlert", "()Z", "Lkotlin/L;", "onPauseBySystem", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface KTVPlayerPresenterEventListener {
    boolean checkShowCustomAlert();

    void onPauseBySystem();
}

