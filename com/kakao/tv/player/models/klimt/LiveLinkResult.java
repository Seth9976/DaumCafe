package com.kakao.tv.player.models.klimt;

import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import com.kakao.tv.common.model.KakaoLinkMeta;
import com.kakao.tv.common.model.rating.Rating;
import com.kakao.tv.player.models.impression.LiveLink;
import kotlin.Metadata;
import r6.c;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000E\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000F\u001A\u00020\u0010H\u0016R\u0018\u0010\u0004\u001A\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0016\u0010\u0006\u001A\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u0011"}, d2 = {"Lcom/kakao/tv/player/models/klimt/LiveLinkResult;", "", "liveLink", "Lcom/kakao/tv/player/models/impression/LiveLink;", "kakaoLinkMeta", "Lcom/kakao/tv/common/model/KakaoLinkMeta;", "rating", "Lcom/kakao/tv/common/model/rating/Rating;", "(Lcom/kakao/tv/player/models/impression/LiveLink;Lcom/kakao/tv/common/model/KakaoLinkMeta;Lcom/kakao/tv/common/model/rating/Rating;)V", "getKakaoLinkMeta", "()Lcom/kakao/tv/common/model/KakaoLinkMeta;", "getLiveLink", "()Lcom/kakao/tv/player/models/impression/LiveLink;", "getRating$kakaotv_player_release", "()Lcom/kakao/tv/common/model/rating/Rating;", "toString", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class LiveLinkResult {
    @c("kakaoLink")
    private final KakaoLinkMeta kakaoLinkMeta;
    private final LiveLink liveLink;
    private final Rating rating;

    public LiveLinkResult(LiveLink liveLink0, KakaoLinkMeta kakaoLinkMeta0, Rating rating0) {
        super();
        this.liveLink = liveLink0;
        this.kakaoLinkMeta = kakaoLinkMeta0;
        this.rating = rating0;
    }

    public final KakaoLinkMeta getKakaoLinkMeta() {
        return this.kakaoLinkMeta;
    }

    public final LiveLink getLiveLink() {
        return this.liveLink;
    }

    public final Rating getRating$kakaotv_player_release() {
        return this.rating;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        String s = null;
        stringBuilder0.append((this.liveLink == null ? null : this.liveLink.getId()));
        stringBuilder0.append('(');
        LiveLink liveLink0 = this.liveLink;
        if(liveLink0 != null) {
            s = liveLink0.getDisplayTitle();
        }
        return j0.q(stringBuilder0, s, ')');
    }
}

