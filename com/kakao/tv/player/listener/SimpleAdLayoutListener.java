package com.kakao.tv.player.listener;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000F\u0010\u0006\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001A\u00020\u00042\b\u0010\b\u001A\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000B\u001A\u00020\u00042\b\u0010\b\u001A\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000B\u0010\n¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/listener/SimpleAdLayoutListener;", "Lcom/kakao/tv/player/listener/AdLayoutListener;", "<init>", "()V", "Lkotlin/L;", "onCLickRestore", "onClickAdSkip", "", "clickThroughUrl", "onClickAdMore", "(Ljava/lang/String;)V", "onClickAdTextBanner", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class SimpleAdLayoutListener implements AdLayoutListener {
    public SimpleAdLayoutListener() {
        super();
    }

    @Override  // com.kakao.tv.player.listener.AdLayoutListener
    public void onCLickRestore() {
    }

    @Override  // com.kakao.tv.player.listener.AdLayoutListener
    public void onClickAdMore(String s) {
    }

    @Override  // com.kakao.tv.player.listener.AdLayoutListener
    public void onClickAdSkip() {
    }

    @Override  // com.kakao.tv.player.listener.AdLayoutListener
    public void onClickAdTextBanner(String s) {
    }
}

