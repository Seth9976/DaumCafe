package com.kakao.tv.player.listener;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0019\u0010\b\u001A\u00020\u00022\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001A\u00020\u00022\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\n\u0010\t¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/listener/AdLayoutListener;", "", "Lkotlin/L;", "onCLickRestore", "()V", "onClickAdSkip", "", "clickThroughUrl", "onClickAdMore", "(Ljava/lang/String;)V", "onClickAdTextBanner", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface AdLayoutListener {
    void onCLickRestore();

    void onClickAdMore(String arg1);

    void onClickAdSkip();

    void onClickAdTextBanner(String arg1);
}

