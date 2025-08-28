package com.kakao.tv.player.models.klimt;

import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import com.kakao.tv.common.model.KakaoLinkMeta;
import com.kakao.tv.common.model.rating.Rating;
import com.kakao.tv.player.models.impression.ClipLink;
import kotlin.Metadata;
import r6.c;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\u0012\u001A\u00020\u0013H\u0016R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0016\u0010\u0004\u001A\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\rR\u0018\u0010\u0006\u001A\u0004\u0018\u00010\u00078\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0016\u0010\b\u001A\u0004\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/kakao/tv/player/models/klimt/ClipLinkResult;", "", "clipLink", "Lcom/kakao/tv/player/models/impression/ClipLink;", "isCanAutoPlayAtFeed", "", "kakaoLinkMeta", "Lcom/kakao/tv/common/model/KakaoLinkMeta;", "rating", "Lcom/kakao/tv/common/model/rating/Rating;", "(Lcom/kakao/tv/player/models/impression/ClipLink;ZLcom/kakao/tv/common/model/KakaoLinkMeta;Lcom/kakao/tv/common/model/rating/Rating;)V", "getClipLink", "()Lcom/kakao/tv/player/models/impression/ClipLink;", "()Z", "getKakaoLinkMeta$kakaotv_player_release", "()Lcom/kakao/tv/common/model/KakaoLinkMeta;", "getRating$kakaotv_player_release", "()Lcom/kakao/tv/common/model/rating/Rating;", "toString", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ClipLinkResult {
    private final ClipLink clipLink;
    @c("canAutoPlayAtFeed")
    private final boolean isCanAutoPlayAtFeed;
    @c("kakaoLink")
    private final KakaoLinkMeta kakaoLinkMeta;
    private final Rating rating;

    public ClipLinkResult(ClipLink clipLink0, boolean z, KakaoLinkMeta kakaoLinkMeta0, Rating rating0) {
        super();
        this.clipLink = clipLink0;
        this.isCanAutoPlayAtFeed = z;
        this.kakaoLinkMeta = kakaoLinkMeta0;
        this.rating = rating0;
    }

    public final ClipLink getClipLink() {
        return this.clipLink;
    }

    public final KakaoLinkMeta getKakaoLinkMeta$kakaotv_player_release() {
        return this.kakaoLinkMeta;
    }

    public final Rating getRating$kakaotv_player_release() {
        return this.rating;
    }

    public final boolean isCanAutoPlayAtFeed() {
        return this.isCanAutoPlayAtFeed;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        String s = null;
        stringBuilder0.append((this.clipLink == null ? null : this.clipLink.getId()));
        stringBuilder0.append('(');
        ClipLink clipLink0 = this.clipLink;
        if(clipLink0 != null) {
            s = clipLink0.getDisplayTitle();
        }
        return j0.q(stringBuilder0, s, ')');
    }
}

