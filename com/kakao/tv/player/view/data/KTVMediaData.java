package com.kakao.tv.player.view.data;

import com.kakao.tv.common.model.AgeType;
import com.kakao.tv.common.model.KakaoLinkMeta;
import com.kakao.tv.common.model.KakaoTVEnums.VideoOrientationType;
import com.kakao.tv.common.model.rating.Rating;
import com.kakao.tv.player.models.metadata.ClipMetaData;
import com.kakao.tv.player.models.metadata.LiveMetaData.Builder;
import com.kakao.tv.player.models.metadata.LiveMetaData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.M;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003 !\"BU\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0013\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000F\u001A\u0004\u0018\u00010\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0015R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0015R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001F\u0082\u0001\u0003#$%¨\u0006&"}, d2 = {"Lcom/kakao/tv/player/view/data/KTVMediaData;", "", "title", "", "thumbnail", "coverThumbnail", "videoOrientationType", "Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "outputList", "", "Lcom/kakao/tv/player/models/VideoQuality;", "channelData", "Lcom/kakao/tv/player/view/data/KTVChannelData;", "kakaoLinkMeta", "Lcom/kakao/tv/common/model/KakaoLinkMeta;", "ratingData", "Lcom/kakao/tv/common/model/rating/Rating;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;Ljava/util/List;Lcom/kakao/tv/player/view/data/KTVChannelData;Lcom/kakao/tv/common/model/KakaoLinkMeta;Lcom/kakao/tv/common/model/rating/Rating;)V", "getChannelData", "()Lcom/kakao/tv/player/view/data/KTVChannelData;", "getCoverThumbnail", "()Ljava/lang/String;", "getKakaoLinkMeta", "()Lcom/kakao/tv/common/model/KakaoLinkMeta;", "getOutputList", "()Ljava/util/List;", "getRatingData$kakaotv_player_release", "()Lcom/kakao/tv/common/model/rating/Rating;", "getThumbnail", "getTitle", "getVideoOrientationType", "()Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "Live", "None", "Vod", "Lcom/kakao/tv/player/view/data/KTVMediaData$None;", "Lcom/kakao/tv/player/view/data/KTVMediaData$Live;", "Lcom/kakao/tv/player/view/data/KTVMediaData$Vod;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class KTVMediaData {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B]\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0012J\u000E\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u0003R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000F\u001A\u00020\u0010¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/kakao/tv/player/view/data/KTVMediaData$Live;", "Lcom/kakao/tv/player/view/data/KTVMediaData;", "title", "", "thumbnail", "coverThumbnail", "videoOrientationType", "Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "outputList", "", "Lcom/kakao/tv/player/models/VideoQuality;", "channelData", "Lcom/kakao/tv/player/view/data/KTVChannelData;", "kakaoLinkMeta", "Lcom/kakao/tv/common/model/KakaoLinkMeta;", "isTough", "", "ccuCount", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;Ljava/util/List;Lcom/kakao/tv/player/view/data/KTVChannelData;Lcom/kakao/tv/common/model/KakaoLinkMeta;ZLjava/lang/String;)V", "getCcuCount", "()Ljava/lang/String;", "()Z", "toLiveMetaData", "Lcom/kakao/tv/player/models/metadata/LiveMetaData;", "linkId", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Live extends KTVMediaData {
        private final String ccuCount;
        private final boolean isTough;

        public Live(String s, String s1, String s2, VideoOrientationType kakaoTVEnums$VideoOrientationType0, List list0, KTVChannelData kTVChannelData0, KakaoLinkMeta kakaoLinkMeta0, boolean z, String s3) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "thumbnail");
            A.checkNotNullParameter(kakaoTVEnums$VideoOrientationType0, "videoOrientationType");
            A.checkNotNullParameter(list0, "outputList");
            super(s, s1, s2, kakaoTVEnums$VideoOrientationType0, list0, kTVChannelData0, kakaoLinkMeta0, null, null);
            this.isTough = z;
            this.ccuCount = s3;
        }

        public final String getCcuCount() {
            return this.ccuCount;
        }

        public final boolean isTough() {
            return this.isTough;
        }

        public final LiveMetaData toLiveMetaData(String s) {
            A.checkNotNullParameter(s, "linkId");
            KTVChannelData kTVChannelData0 = this.getChannelData();
            String s1 = null;
            Builder liveMetaData$Builder0 = LiveMetaData.Companion.builder().title(this.getTitle()).channelImage((kTVChannelData0 == null ? null : kTVChannelData0.getChannelProfile()));
            KTVChannelData kTVChannelData1 = this.getChannelData();
            if(kTVChannelData1 != null) {
                s1 = kTVChannelData1.getChannelName();
            }
            Builder liveMetaData$Builder1 = liveMetaData$Builder0.channelName(s1).ccuCount(this.ccuCount);
            KTVChannelData kTVChannelData2 = this.getChannelData();
            if(kTVChannelData2 != null) {
                Long long0 = kTVChannelData2.getChannelId();
                return long0 == null ? liveMetaData$Builder1.channelId(0L).liveLinkId(s).build() : liveMetaData$Builder1.channelId(((long)long0)).liveLinkId(s).build();
            }
            return liveMetaData$Builder1.channelId(0L).liveLinkId(s).build();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/tv/player/view/data/KTVMediaData$None;", "Lcom/kakao/tv/player/view/data/KTVMediaData;", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class None extends KTVMediaData {
        public static final None INSTANCE;

        static {
            None.INSTANCE = new None();
        }

        private None() {
            super("", "", null, VideoOrientationType.LANDSCAPE, h0.emptyList(), null, null, null, null);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\t\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0095\u0001\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0016\u0012\u0006\u0010\u0018\u001A\u00020\u0003\u0012\u0006\u0010\u0019\u001A\u00020\u0016\u0012\u0006\u0010\u001A\u001A\u00020\u0016\u0012\u0006\u0010\u001B\u001A\u00020\u0014¢\u0006\u0002\u0010\u001CJ\u000E\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\u0003R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u000E\u0010\u001A\u001A\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0019\u001A\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001A\u00020\u0016¢\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0014\u0010\u001B\u001A\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u0013\u001A\u00020\u0014¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\"R\u0014\u0010\u0017\u001A\u00020\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001A\u0004\b#\u0010 ¨\u0006\'"}, d2 = {"Lcom/kakao/tv/player/view/data/KTVMediaData$Vod;", "Lcom/kakao/tv/player/view/data/KTVMediaData;", "title", "", "thumbnail", "coverThumbnail", "videoOrientationType", "Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "outputList", "", "Lcom/kakao/tv/player/models/VideoQuality;", "channelData", "Lcom/kakao/tv/player/view/data/KTVChannelData;", "kakaoLinkMeta", "Lcom/kakao/tv/common/model/KakaoLinkMeta;", "ratingData", "Lcom/kakao/tv/common/model/rating/Rating;", "ageLimit", "Lcom/kakao/tv/common/model/AgeType;", "isLiveReplay", "", "duration", "", "playCount", "createTime", "commentCount", "clipId", "isCanAutoPlayAtFeed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;Ljava/util/List;Lcom/kakao/tv/player/view/data/KTVChannelData;Lcom/kakao/tv/common/model/KakaoLinkMeta;Lcom/kakao/tv/common/model/rating/Rating;Lcom/kakao/tv/common/model/AgeType;ZJJLjava/lang/String;JJZ)V", "getAgeLimit", "()Lcom/kakao/tv/common/model/AgeType;", "getDuration", "()J", "isCanAutoPlayAtFeed$kakaotv_player_release", "()Z", "getPlayCount$kakaotv_player_release", "toClipMetaData", "Lcom/kakao/tv/player/models/metadata/ClipMetaData;", "linkId", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Vod extends KTVMediaData {
        private final AgeType ageLimit;
        private final long clipId;
        private final long commentCount;
        private final String createTime;
        private final long duration;
        private final boolean isCanAutoPlayAtFeed;
        private final boolean isLiveReplay;
        private final long playCount;

        public Vod(String s, String s1, String s2, VideoOrientationType kakaoTVEnums$VideoOrientationType0, List list0, KTVChannelData kTVChannelData0, KakaoLinkMeta kakaoLinkMeta0, Rating rating0, AgeType ageType0, boolean z, long v, long v1, String s3, long v2, long v3, boolean z1) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "thumbnail");
            A.checkNotNullParameter(kakaoTVEnums$VideoOrientationType0, "videoOrientationType");
            A.checkNotNullParameter(list0, "outputList");
            A.checkNotNullParameter(ageType0, "ageLimit");
            A.checkNotNullParameter(s3, "createTime");
            super(s, s1, s2, kakaoTVEnums$VideoOrientationType0, list0, kTVChannelData0, kakaoLinkMeta0, rating0, null);
            this.ageLimit = ageType0;
            this.isLiveReplay = z;
            this.duration = v;
            this.playCount = v1;
            this.createTime = s3;
            this.commentCount = v2;
            this.clipId = v3;
            this.isCanAutoPlayAtFeed = z1;
        }

        public final AgeType getAgeLimit() {
            return this.ageLimit;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final long getPlayCount$kakaotv_player_release() {
            return this.playCount;
        }

        public final boolean isCanAutoPlayAtFeed$kakaotv_player_release() {
            return this.isCanAutoPlayAtFeed;
        }

        public final boolean isLiveReplay() {
            return this.isLiveReplay;
        }

        public final ClipMetaData toClipMetaData(String s) {
            long v1;
            A.checkNotNullParameter(s, "linkId");
            KTVChannelData kTVChannelData0 = this.getChannelData();
            com.kakao.tv.player.models.metadata.ClipMetaData.Builder clipMetaData$Builder0 = ClipMetaData.Companion.builder().title(this.getTitle()).playCount(this.playCount).channelName((kTVChannelData0 == null ? null : kTVChannelData0.getChannelName()));
            KTVChannelData kTVChannelData1 = this.getChannelData();
            long v = 0L;
            if(kTVChannelData1 == null) {
                v1 = 0L;
            }
            else {
                Long long0 = kTVChannelData1.getChannelId();
                v1 = long0 == null ? 0L : ((long)long0);
            }
            com.kakao.tv.player.models.metadata.ClipMetaData.Builder clipMetaData$Builder1 = clipMetaData$Builder0.channelId(v1).createTime(this.createTime).commentCount(this.commentCount).clipId(this.clipId);
            Long long1 = M.toLongOrNull(s);
            if(long1 != null) {
                v = (long)long1;
            }
            return clipMetaData$Builder1.clipLinkId(v).coverImageUrl(this.getThumbnail()).build();
        }
    }

    private final KTVChannelData channelData;
    private final String coverThumbnail;
    private final KakaoLinkMeta kakaoLinkMeta;
    private final List outputList;
    private final Rating ratingData;
    private final String thumbnail;
    private final String title;
    private final VideoOrientationType videoOrientationType;

    private KTVMediaData(String s, String s1, String s2, VideoOrientationType kakaoTVEnums$VideoOrientationType0, List list0, KTVChannelData kTVChannelData0, KakaoLinkMeta kakaoLinkMeta0, Rating rating0) {
        super();
        this.title = s;
        this.thumbnail = s1;
        this.coverThumbnail = s2;
        this.videoOrientationType = kakaoTVEnums$VideoOrientationType0;
        this.outputList = list0;
        this.channelData = kTVChannelData0;
        this.kakaoLinkMeta = kakaoLinkMeta0;
        this.ratingData = rating0;
    }

    public KTVMediaData(String s, String s1, String s2, VideoOrientationType kakaoTVEnums$VideoOrientationType0, List list0, KTVChannelData kTVChannelData0, KakaoLinkMeta kakaoLinkMeta0, Rating rating0, s s3) {
        this(s, s1, s2, kakaoTVEnums$VideoOrientationType0, list0, kTVChannelData0, kakaoLinkMeta0, rating0);
    }

    public final KTVChannelData getChannelData() {
        return this.channelData;
    }

    public final String getCoverThumbnail() {
        return this.coverThumbnail;
    }

    public final KakaoLinkMeta getKakaoLinkMeta() {
        return this.kakaoLinkMeta;
    }

    public final List getOutputList() {
        return this.outputList;
    }

    public final Rating getRatingData$kakaotv_player_release() {
        return this.ratingData;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getTitle() {
        return this.title;
    }

    public final VideoOrientationType getVideoOrientationType() {
        return this.videoOrientationType;
    }
}

