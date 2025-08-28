package com.kakao.tv.player.player.metadata;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001F\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/player/metadata/IBinaryFrame;", "", "", "id", "", "data", "Lkotlin/L;", "onBinaryFrame", "(Ljava/lang/String;[B)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface IBinaryFrame {
    void onBinaryFrame(String arg1, byte[] arg2);
}

