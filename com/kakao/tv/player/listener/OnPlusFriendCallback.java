package com.kakao.tv.player.listener;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/listener/OnPlusFriendCallback;", "", "Lkotlin/L;", "addPlusFriendSuccess", "()V", "addPlusFriendFailed", "addPlusFriendCanceled", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface OnPlusFriendCallback {
    void addPlusFriendCanceled();

    void addPlusFriendFailed();

    void addPlusFriendSuccess();
}

