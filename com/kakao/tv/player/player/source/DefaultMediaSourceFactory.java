package com.kakao.tv.player.player.source;

import Q3.F;
import Q3.a0;
import android.net.Uri;
import com.google.android.exoplayer2.source.dash.DashMediaSource.Factory;
import com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory;
import com.kakao.tv.common.model.ContentType;
import com.kakao.tv.common.model.DrmInfo;
import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.player.drm.KakaoDrmCallback;
import h4.r;
import i4.b;
import i4.g;
import j4.Y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import w3.i;
import x3.k;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJC\u0010\u0013\u001A\u0004\u0018\u00010\u00122\u0006\u0010\n\u001A\u00020\t2\u0014\u0010\r\u001A\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000B2\b\u0010\u000F\u001A\u0004\u0018\u00010\u000E2\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/player/player/source/DefaultMediaSourceFactory;", "Lcom/kakao/tv/player/player/source/PlayerMediaSourceFactory;", "<init>", "()V", "Lcom/kakao/tv/common/model/ContentType;", "contentType", "", "isAvailableContentType", "(Lcom/kakao/tv/common/model/ContentType;)Z", "Landroid/net/Uri;", "uri", "", "", "headers", "Li4/b;", "cache", "Lcom/kakao/tv/common/model/DrmInfo;", "drmInfo", "LQ3/F;", "createMediaSource", "(Landroid/net/Uri;Ljava/util/Map;Li4/b;Lcom/kakao/tv/common/model/DrmInfo;)LQ3/F;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class DefaultMediaSourceFactory implements PlayerMediaSourceFactory {
    public DefaultMediaSourceFactory() {
        super();
    }

    @Override  // com.kakao.tv.player.player.source.PlayerMediaSourceFactory
    public F createMediaSource(Uri uri0, Map map0, b b0, DrmInfo drmInfo0) {
        DashMediaSource.Factory dashMediaSource$Factory0;
        A.checkNotNullParameter(uri0, "uri");
        r r0 = new r(Y.getUserAgent(KakaoTVSDK.getApplicationContext(), "kakaotv_player"), 8000, 8000, true);
        if(map0 != null) {
            r0.getDefaultRequestProperties().set(map0);
        }
        String s = uri0.getLastPathSegment();
        if(s == null) {
            s = "";
        }
        switch(Y.inferContentType(s)) {
            case 0: {
                dashMediaSource$Factory0 = new DashMediaSource.Factory(r0);
                break;
            }
            case 2: {
                dashMediaSource$Factory0 = new HlsMediaSource.Factory(r0).setAllowChunklessPreparation(true);
                break;
            }
            case 3: {
                if(b0 != null) {
                    r0 = new g(b0, r0);
                }
                dashMediaSource$Factory0 = new a0(r0, new k());
                break;
            }
            default: {
                dashMediaSource$Factory0 = null;
            }
        }
        if(dashMediaSource$Factory0 != null) {
            if(drmInfo0 != null) {
                dashMediaSource$Factory0.setDrmSessionManager(new i().build(new KakaoDrmCallback(drmInfo0)));
            }
            return dashMediaSource$Factory0.createMediaSource(uri0);
        }
        return null;
    }

    @Override  // com.kakao.tv.player.player.source.PlayerMediaSourceFactory
    public boolean isAvailableContentType(ContentType contentType0) {
        A.checkNotNullParameter(contentType0, "contentType");
        switch(DefaultMediaSourceFactory.WhenMappings.$EnumSwitchMapping$0[contentType0.ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
}

