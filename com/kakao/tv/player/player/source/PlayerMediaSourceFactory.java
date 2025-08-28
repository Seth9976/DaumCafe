package com.kakao.tv.player.player.source;

import Q3.F;
import android.net.Uri;
import com.kakao.tv.common.model.ContentType;
import com.kakao.tv.common.model.DrmInfo;
import i4.b;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006JC\u0010\u0011\u001A\u0004\u0018\u00010\u00102\u0006\u0010\b\u001A\u00020\u00072\u0014\u0010\u000B\u001A\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\r\u001A\u0004\u0018\u00010\f2\b\u0010\u000F\u001A\u0004\u0018\u00010\u000EH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/tv/player/player/source/PlayerMediaSourceFactory;", "", "Lcom/kakao/tv/common/model/ContentType;", "contentType", "", "isAvailableContentType", "(Lcom/kakao/tv/common/model/ContentType;)Z", "Landroid/net/Uri;", "uri", "", "", "headers", "Li4/b;", "cache", "Lcom/kakao/tv/common/model/DrmInfo;", "drmInfo", "LQ3/F;", "createMediaSource", "(Landroid/net/Uri;Ljava/util/Map;Li4/b;Lcom/kakao/tv/common/model/DrmInfo;)LQ3/F;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface PlayerMediaSourceFactory {
    F createMediaSource(Uri arg1, Map arg2, b arg3, DrmInfo arg4);

    boolean isAvailableContentType(ContentType arg1);
}

