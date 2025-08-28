package com.kakao.tv.player.player.metadata;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J9\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u00072\b\u0010\t\u001A\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/tv/player/player/metadata/IApicFrame;", "Lcom/kakao/tv/player/player/metadata/IMetadata;", "", "id", "mimeType", "", "pictureType", "", "data", "description", "Lkotlin/L;", "onApicFrame", "(Ljava/lang/String;Ljava/lang/String;I[BLjava/lang/String;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface IApicFrame extends IMetadata {
    void onApicFrame(String arg1, String arg2, int arg3, byte[] arg4, String arg5);
}

