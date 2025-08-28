package com.kakao.tv.player.listener;

import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001F\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/listener/MediaPlayerErrorListener;", "Ljava/io/Serializable;", "", "what", "extra", "Lkotlin/L;", "onMediaPlayerError", "(II)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface MediaPlayerErrorListener extends Serializable {
    void onMediaPlayerError(int arg1, int arg2);
}

