package com.kakao.tv.player.player.metadata;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/player/metadata/ITextInformationFrame;", "Lcom/kakao/tv/player/player/metadata/IMetadata;", "", "id", "text", "description", "Lkotlin/L;", "onTextInformationFrame", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface ITextInformationFrame extends IMetadata {
    void onTextInformationFrame(String arg1, String arg2, String arg3);
}

