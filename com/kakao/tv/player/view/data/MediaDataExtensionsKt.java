package com.kakao.tv.player.view.data;

import androidx.compose.animation.j0;
import com.google.gson.i;
import com.kakao.tv.common.model.AgeType;
import com.kakao.tv.common.model.KakaoTVEnums.VideoOrientationType;
import com.kakao.tv.common.model.VideoLocation;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.common.model.katz.KatzPlay;
import com.kakao.tv.common.model.katz.KatzPvt;
import com.kakao.tv.common.model.katz.PurchaseData;
import com.kakao.tv.common.model.katz.VideoMeta;
import com.kakao.tv.player.models.Output;
import com.kakao.tv.player.models.VideoQuality;
import com.kakao.tv.player.models.impression.Channel;
import com.kakao.tv.player.models.impression.ChannelSkinData;
import com.kakao.tv.player.models.impression.Clip;
import com.kakao.tv.player.models.impression.ClipLink;
import com.kakao.tv.player.models.impression.LiveLink;
import com.kakao.tv.player.models.impression.LiveProfile;
import com.kakao.tv.player.models.impression.PlusFriendProfile;
import com.kakao.tv.player.models.impression.PlusFriendProfileImage;
import com.kakao.tv.player.models.klimt.ClipLinkResult;
import com.kakao.tv.player.models.klimt.LiveLinkResult;
import com.kakao.tv.player.models.livelink.LiveStat;
import com.kakao.tv.player.shared.Preference;
import com.kakao.tv.player.utils.ChannelImage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001A\u001E\u0010\u0000\u001A\b\u0012\u0004\u0012\u00020\u00020\u00012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0001H\u0002\u001A\f\u0010\u0005\u001A\u00020\u0006*\u00020\u0007H\u0002\u001A\f\u0010\b\u001A\u00020\t*\u00020\nH\u0000\u001A\f\u0010\b\u001A\u00020\u000B*\u00020\fH\u0000\u001A\u0018\u0010\r\u001A\u0004\u0018\u00010\u000E*\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011H\u0000\u001A\u0014\u0010\u0012\u001A\u00020\u000B*\u00020\u000B2\u0006\u0010\u0013\u001A\u00020\u0014H\u0000\u001A\u0018\u0010\u0015\u001A\u0004\u0018\u00010\u000E*\u00020\u000E2\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017H\u0000¨\u0006\u0018"}, d2 = {"createVideoQualityList", "", "Lcom/kakao/tv/player/models/VideoQuality;", "outputList", "Lcom/kakao/tv/player/models/Output;", "toChannelData", "Lcom/kakao/tv/player/view/data/KTVChannelData;", "Lcom/kakao/tv/player/models/impression/Channel;", "toMediaData", "Lcom/kakao/tv/player/view/data/KTVMediaData$Vod;", "Lcom/kakao/tv/player/models/klimt/ClipLinkResult;", "Lcom/kakao/tv/player/view/data/KTVMediaData$Live;", "Lcom/kakao/tv/player/models/klimt/LiveLinkResult;", "toMediaRawData", "Lcom/kakao/tv/player/view/data/KTVMediaRawData;", "Lcom/kakao/tv/common/model/katz/KatzPlay;", "requestProfile", "Lcom/kakao/tv/common/model/VideoProfile;", "updateMediaData", "liveStat", "Lcom/kakao/tv/player/models/livelink/LiveStat;", "updateMediaRawData", "videoLocation", "Lcom/kakao/tv/common/model/VideoLocation;", "kakaotv-player-release"}, k = 2, mv = {1, 4, 1})
public final class MediaDataExtensionsKt {
    private static final List createVideoQualityList(List list0) {
        if(list0 != null) {
            List list1 = new ArrayList();
            for(Object object0: list0) {
                Output output0 = (Output)object0;
                VideoQuality videoQuality0 = output0.getLabel() == null || output0.getProfile() == null ? null : new VideoQuality(output0.getLabel(), false, false, output0.getProfile());
                if(videoQuality0 != null) {
                    list1.add(videoQuality0);
                }
            }
            return list1;
        }
        return h0.emptyList();
    }

    private static final KTVChannelData toChannelData(Channel channel0) {
        String s1;
        long v = channel0.getId();
        String s = channel0.getName() == null ? "" : channel0.getName();
        ChannelSkinData channelSkinData0 = channel0.getChannelSkinData();
        if(channelSkinData0 == null) {
            s1 = j0.n(1, "http://t1.daumcdn.net/kakaotv/2016/common/profile/%s", "java.lang.String.format(format, *args)", new Object[]{ChannelImage.Companion.getInstance().getChannelNoImage()});
        }
        else {
            s1 = channelSkinData0.getProfileImageUrl();
            if(s1 == null) {
                s1 = j0.n(1, "http://t1.daumcdn.net/kakaotv/2016/common/profile/%s", "java.lang.String.format(format, *args)", new Object[]{ChannelImage.Companion.getInstance().getChannelNoImage()});
            }
        }
        PlusFriendProfile plusFriendProfile0 = channel0.getPlusFriendProfile();
        Long long0 = plusFriendProfile0 == null ? null : plusFriendProfile0.getId();
        PlusFriendProfile plusFriendProfile1 = channel0.getPlusFriendProfile();
        String s2 = plusFriendProfile1 == null ? null : plusFriendProfile1.getUuid();
        boolean z = channel0.getFriendChannel();
        boolean z1 = channel0.getHasPlusFriend();
        PlusFriendProfile plusFriendProfile2 = channel0.getPlusFriendProfile();
        String s3 = plusFriendProfile2 == null ? null : plusFriendProfile2.getName();
        PlusFriendProfile plusFriendProfile3 = channel0.getPlusFriendProfile();
        if(plusFriendProfile3 != null) {
            PlusFriendProfileImage plusFriendProfileImage0 = plusFriendProfile3.getProfileImage();
            return plusFriendProfileImage0 == null ? new KTVChannelData(v, s, s1, long0, s2, z, z1, s3, null) : new KTVChannelData(v, s, s1, long0, s2, z, z1, s3, plusFriendProfileImage0.getProfileImageUrl());
        }
        return new KTVChannelData(v, s, s1, long0, s2, z, z1, s3, null);
    }

    public static final Live toMediaData(LiveLinkResult liveLinkResult0) {
        AgeType ageType0;
        KTVChannelData kTVChannelData0;
        LiveProfile liveProfile0;
        String s2;
        String s1;
        String s;
        A.checkNotNullParameter(liveLinkResult0, "$this$toMediaData");
        LiveLink liveLink0 = liveLinkResult0.getLiveLink();
        if(liveLink0 == null) {
            s = "";
        }
        else {
            s = liveLink0.getDisplayTitle();
            if(s == null) {
                s = "";
            }
        }
        LiveLink liveLink1 = liveLinkResult0.getLiveLink();
        if(liveLink1 == null) {
            s1 = "https://thumb.kakaocdn.net/dn/live_static/default/thumbnail.png";
        }
        else {
            com.kakao.tv.player.models.impression.Live live0 = liveLink1.getLive();
            if(live0 == null) {
                s1 = "https://thumb.kakaocdn.net/dn/live_static/default/thumbnail.png";
            }
            else {
                s1 = live0.getThumbnailUrl();
                if(s1 == null) {
                    s1 = "https://thumb.kakaocdn.net/dn/live_static/default/thumbnail.png";
                }
            }
        }
        LiveLink liveLink2 = liveLinkResult0.getLiveLink();
        if(liveLink2 == null) {
            s2 = null;
        }
        else {
            com.kakao.tv.player.models.impression.Live live1 = liveLink2.getLive();
            s2 = live1 == null ? null : live1.getCoverThumbnailUrl();
        }
        LiveLink liveLink3 = liveLinkResult0.getLiveLink();
        if(liveLink3 == null) {
            liveProfile0 = null;
        }
        else {
            com.kakao.tv.player.models.impression.Live live2 = liveLink3.getLive();
            if(live2 == null) {
                liveProfile0 = null;
            }
            else {
                List list0 = live2.getLiveProfileList();
                liveProfile0 = list0 == null ? null : ((LiveProfile)s0.firstOrNull(list0));
            }
        }
        VideoOrientationType kakaoTVEnums$VideoOrientationType0 = liveProfile0 == null || liveProfile0.getHeight() <= liveProfile0.getWidth() ? VideoOrientationType.LANDSCAPE : VideoOrientationType.PORTRAIT;
        LiveLink liveLink4 = liveLinkResult0.getLiveLink();
        if(liveLink4 == null) {
            kTVChannelData0 = null;
        }
        else {
            Channel channel0 = liveLink4.getChannel();
            kTVChannelData0 = channel0 == null ? null : MediaDataExtensionsKt.toChannelData(channel0);
        }
        LiveLink liveLink5 = liveLinkResult0.getLiveLink();
        if(liveLink5 == null) {
            ageType0 = null;
        }
        else {
            com.kakao.tv.player.models.impression.Live live3 = liveLink5.getLive();
            ageType0 = live3 == null ? null : live3.getAgeLimit();
        }
        boolean z = ageType0 == AgeType.AGE_19;
        LiveLink liveLink6 = liveLinkResult0.getLiveLink();
        if(liveLink6 != null) {
            com.kakao.tv.player.models.impression.Live live4 = liveLink6.getLive();
            return live4 == null ? new Live(s, s1, s2, kakaoTVEnums$VideoOrientationType0, h0.emptyList(), kTVChannelData0, liveLinkResult0.getKakaoLinkMeta(), z, null) : new Live(s, s1, s2, kakaoTVEnums$VideoOrientationType0, h0.emptyList(), kTVChannelData0, liveLinkResult0.getKakaoLinkMeta(), z, live4.getCcuCount());
        }
        return new Live(s, s1, s2, kakaoTVEnums$VideoOrientationType0, h0.emptyList(), kTVChannelData0, liveLinkResult0.getKakaoLinkMeta(), z, null);
    }

    public static final Vod toMediaData(ClipLinkResult clipLinkResult0) {
        long v2;
        String s5;
        long v1;
        long v;
        boolean z;
        AgeType ageType0;
        KTVChannelData kTVChannelData0;
        List list0;
        VideoOrientationType kakaoTVEnums$VideoOrientationType0;
        String s3;
        String s2;
        String s1;
        A.checkNotNullParameter(clipLinkResult0, "$this$toMediaData");
        ClipLink clipLink0 = clipLinkResult0.getClipLink();
        if(clipLink0 == null) {
            s1 = "";
        }
        else {
            String s = clipLink0.getDisplayTitle();
            s1 = s == null ? "" : s;
        }
        ClipLink clipLink1 = clipLinkResult0.getClipLink();
        if(clipLink1 == null) {
            s2 = "https://thumb.kakaocdn.net/dn/live_static/default/thumbnail.png";
        }
        else {
            Clip clip0 = clipLink1.getClip();
            if(clip0 == null) {
                s2 = "https://thumb.kakaocdn.net/dn/live_static/default/thumbnail.png";
            }
            else {
                s2 = clip0.getThumbnailUrl();
                if(s2 == null) {
                    s2 = "https://thumb.kakaocdn.net/dn/live_static/default/thumbnail.png";
                }
            }
        }
        ClipLink clipLink2 = clipLinkResult0.getClipLink();
        if(clipLink2 == null) {
            s3 = null;
        }
        else {
            Clip clip1 = clipLink2.getClip();
            s3 = clip1 == null ? null : clip1.getCoverThumbnailUrl();
        }
        ClipLink clipLink3 = clipLinkResult0.getClipLink();
        if(clipLink3 == null) {
            kakaoTVEnums$VideoOrientationType0 = VideoOrientationType.LANDSCAPE;
        }
        else {
            Clip clip2 = clipLink3.getClip();
            kakaoTVEnums$VideoOrientationType0 = clip2 == null || !clip2.isVertical() ? VideoOrientationType.LANDSCAPE : VideoOrientationType.PORTRAIT;
        }
        ClipLink clipLink4 = clipLinkResult0.getClipLink();
        if(clipLink4 == null) {
            list0 = null;
        }
        else {
            Clip clip3 = clipLink4.getClip();
            list0 = clip3 == null ? null : clip3.getVideoOutputList();
        }
        List list1 = MediaDataExtensionsKt.createVideoQualityList(list0);
        ClipLink clipLink5 = clipLinkResult0.getClipLink();
        if(clipLink5 == null) {
            kTVChannelData0 = null;
        }
        else {
            Channel channel0 = clipLink5.getChannel();
            kTVChannelData0 = channel0 == null ? null : MediaDataExtensionsKt.toChannelData(channel0);
        }
        ClipLink clipLink6 = clipLinkResult0.getClipLink();
        if(clipLink6 == null) {
            ageType0 = AgeType.ALL;
        }
        else {
            Clip clip4 = clipLink6.getClip();
            if(clip4 == null) {
                ageType0 = AgeType.ALL;
            }
            else {
                ageType0 = clip4.getAgeLimit();
                if(ageType0 == null) {
                    ageType0 = AgeType.ALL;
                }
            }
        }
        ClipLink clipLink7 = clipLinkResult0.getClipLink();
        if(clipLink7 == null) {
            z = false;
        }
        else {
            Clip clip5 = clipLink7.getClip();
            z = clip5 == null ? false : clip5.getWasLive();
        }
        ClipLink clipLink8 = clipLinkResult0.getClipLink();
        if(clipLink8 == null) {
            v = 0L;
        }
        else {
            Clip clip6 = clipLink8.getClip();
            v = clip6 == null ? 0L : clip6.getDuration();
        }
        ClipLink clipLink9 = clipLinkResult0.getClipLink();
        if(clipLink9 == null) {
            v1 = 0L;
        }
        else {
            Clip clip7 = clipLink9.getClip();
            v1 = clip7 == null ? 0L : clip7.getPlayCount();
        }
        ClipLink clipLink10 = clipLinkResult0.getClipLink();
        if(clipLink10 == null) {
            s5 = "";
        }
        else {
            Clip clip8 = clipLink10.getClip();
            if(clip8 == null) {
                s5 = "";
            }
            else {
                String s4 = clip8.getCreateTime();
                s5 = s4 == null ? "" : s4;
            }
        }
        ClipLink clipLink11 = clipLinkResult0.getClipLink();
        if(clipLink11 == null) {
            v2 = 0L;
        }
        else {
            Clip clip9 = clipLink11.getClip();
            v2 = clip9 == null ? 0L : clip9.getCommentCount();
        }
        ClipLink clipLink12 = clipLinkResult0.getClipLink();
        if(clipLink12 != null) {
            Clip clip10 = clipLink12.getClip();
            return clip10 == null ? new Vod(s1, s2, s3, kakaoTVEnums$VideoOrientationType0, list1, kTVChannelData0, clipLinkResult0.getKakaoLinkMeta$kakaotv_player_release(), clipLinkResult0.getRating$kakaotv_player_release(), ageType0, z, v, v1, s5, v2, 0L, clipLinkResult0.isCanAutoPlayAtFeed()) : new Vod(s1, s2, s3, kakaoTVEnums$VideoOrientationType0, list1, kTVChannelData0, clipLinkResult0.getKakaoLinkMeta$kakaotv_player_release(), clipLinkResult0.getRating$kakaotv_player_release(), ageType0, z, v, v1, s5, v2, clip10.getId(), clipLinkResult0.isCanAutoPlayAtFeed());
        }
        return new Vod(s1, s2, s3, kakaoTVEnums$VideoOrientationType0, list1, kTVChannelData0, clipLinkResult0.getKakaoLinkMeta$kakaotv_player_release(), clipLinkResult0.getRating$kakaotv_player_release(), ageType0, z, v, v1, s5, v2, 0L, clipLinkResult0.isCanAutoPlayAtFeed());
    }

    public static final KTVMediaRawData toMediaRawData(KatzPlay katzPlay0, VideoProfile videoProfile0) {
        VideoProfile videoProfile2;
        A.checkNotNullParameter(katzPlay0, "$this$toMediaRawData");
        String s = katzPlay0.getDashVideoUrl();
        KTVMediaRawData kTVMediaRawData0 = null;
        if(s == null || s.length() == 0) {
            VideoLocation videoLocation0 = katzPlay0.getVideoLocation();
            videoProfile2 = videoLocation0 == null ? null : videoLocation0.getProfile();
        }
        else {
            VideoProfile videoProfile1 = videoProfile0 == null ? Preference.INSTANCE.getVideoProfile() : videoProfile0;
            if(videoProfile1 == null) {
                videoProfile1 = VideoProfile.AUTO;
            }
            videoProfile2 = videoProfile1;
        }
        VideoMeta videoMeta0 = katzPlay0.getVideoMeta();
        if(videoMeta0 != null) {
            VideoMeta videoMeta1 = katzPlay0.getDashMeta();
            long v = katzPlay0.getResumeOffsetSec();
            KatzPvt katzPvt0 = katzPlay0.getPvt();
            i i0 = katzPlay0.getVmapReq();
            boolean z = katzPlay0.getSkipOnErrorOfAdApi();
            boolean z1 = katzPlay0.getSkipOnErrorOfAdContents();
            String s1 = katzPlay0.getSeekUrl();
            String s2 = katzPlay0.getIntro();
            PurchaseData purchaseData0 = katzPlay0.getPurchase();
            String s3 = purchaseData0 == null ? null : purchaseData0.getPurchaseLink();
            PurchaseData purchaseData1 = katzPlay0.getPurchase();
            if(purchaseData1 != null) {
                kTVMediaRawData0 = purchaseData1.getGuideMessage();
            }
            return new KTVMediaRawData(videoMeta0, videoMeta1, videoProfile2, v * 1000L, katzPvt0, i0, z, z1, s1, s2, s3, ((String)kTVMediaRawData0));
        }
        return null;
    }

    public static final Live updateMediaData(Live kTVMediaData$Live0, LiveStat liveStat0) {
        A.checkNotNullParameter(kTVMediaData$Live0, "$this$updateMediaData");
        A.checkNotNullParameter(liveStat0, "liveStat");
        String s = liveStat0.getDisplayTitle();
        return s == null ? new Live("", kTVMediaData$Live0.getThumbnail(), kTVMediaData$Live0.getCoverThumbnail(), kTVMediaData$Live0.getVideoOrientationType(), kTVMediaData$Live0.getOutputList(), kTVMediaData$Live0.getChannelData(), kTVMediaData$Live0.getKakaoLinkMeta(), kTVMediaData$Live0.isTough(), liveStat0.getCcuCount()) : new Live(s, kTVMediaData$Live0.getThumbnail(), kTVMediaData$Live0.getCoverThumbnail(), kTVMediaData$Live0.getVideoOrientationType(), kTVMediaData$Live0.getOutputList(), kTVMediaData$Live0.getChannelData(), kTVMediaData$Live0.getKakaoLinkMeta(), kTVMediaData$Live0.isTough(), liveStat0.getCcuCount());
    }

    public static final KTVMediaRawData updateMediaRawData(KTVMediaRawData kTVMediaRawData0, VideoLocation videoLocation0) {
        A.checkNotNullParameter(kTVMediaRawData0, "$this$updateMediaRawData");
        return videoLocation0 == null ? null : KTVMediaRawData.copy$default(kTVMediaRawData0, VideoLocation.toVideoMeta$default(videoLocation0, null, 1, null), null, videoLocation0.getProfile(), 0L, null, null, false, false, null, null, null, null, 0xFFA, null);
    }
}

