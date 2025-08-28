package com.kakao.tv.player.listener;

import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J3\u0010\b\u001A\u00020\u00072\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u00022\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/kakao/tv/player/listener/SharedListener;", "Ljava/io/Serializable;", "", "appKey", "templateId", "", "templateArgs", "Lkotlin/L;", "onShareToTalk", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface SharedListener extends Serializable {
    void onShareToTalk(String arg1, String arg2, Map arg3);
}

