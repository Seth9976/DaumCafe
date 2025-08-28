package com.kakao.tv.player.helper;

import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.models.enums.VideoType;
import com.kakao.tv.player.network.url.UrlBuilder.Builder;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/helper/KTVWebLinkUrlHelper;", "", "()V", "create", "", "type", "Lcom/kakao/tv/player/models/enums/VideoType;", "linkId", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVWebLinkUrlHelper {
    public static final KTVWebLinkUrlHelper INSTANCE;

    static {
        KTVWebLinkUrlHelper.INSTANCE = new KTVWebLinkUrlHelper();
    }

    private KTVWebLinkUrlHelper() {
        super();
    }

    public final String create(VideoType videoType0, String s) {
        A.checkNotNullParameter(videoType0, "type");
        A.checkNotNullParameter(s, "linkId");
        switch(KTVWebLinkUrlHelper.WhenMappings.$EnumSwitchMapping$0[videoType0.ordinal()]) {
            case 1: {
                return new Builder().host(KakaoTVSDK.getConfig().getPhaseData().getKakaoTVWebHost()).path("/l/{liveLinkId}").pathVariable("liveLinkId", s).build().toUriString();
            }
            case 2: {
                return new Builder().host(KakaoTVSDK.getConfig().getPhaseData().getKakaoTVWebHost()).path("/v/{clipLinkId}").pathVariable("clipLinkId", s).build().toUriString();
            }
            default: {
                return null;
            }
        }
    }
}

