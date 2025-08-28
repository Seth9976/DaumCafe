package com.kakao.tv.player.listener;

import com.kakao.tv.player.models.metadata.ClipMetaData;
import com.kakao.tv.player.models.metadata.LiveMetaData;
import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u000BH&¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/listener/MetaDataListener;", "Ljava/io/Serializable;", "", "chattingGroupId", "Lkotlin/L;", "onNotifyChattingGroupId", "(Ljava/lang/String;)V", "Lcom/kakao/tv/player/models/metadata/LiveMetaData;", "liveMetaData", "onNotifyLiveMetaData", "(Lcom/kakao/tv/player/models/metadata/LiveMetaData;)V", "Lcom/kakao/tv/player/models/metadata/ClipMetaData;", "clipMetaData", "onNotifyClipMetaData", "(Lcom/kakao/tv/player/models/metadata/ClipMetaData;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface MetaDataListener extends Serializable {
    void onNotifyChattingGroupId(String arg1);

    void onNotifyClipMetaData(ClipMetaData arg1);

    void onNotifyLiveMetaData(LiveMetaData arg1);
}

