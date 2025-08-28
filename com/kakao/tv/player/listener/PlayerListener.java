package com.kakao.tv.player.listener;

import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.common.model.KakaoTVEnums.VideoOrientationType;
import com.kakao.tv.common.model.VideoProfile;
import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\u000B\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0007\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u00052\u0006\u0010\n\u001A\u00020\tH&¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\u00020\u00022\u0006\u0010\u000E\u001A\u00020\rH&¢\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0013\u001A\u00020\u00022\u0006\u0010\u0012\u001A\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0004J\u000F\u0010\u0017\u001A\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000F\u0010\u0019\u001A\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0004J\u000F\u0010\u001A\u001A\u00020\u0002H&¢\u0006\u0004\b\u001A\u0010\u0004J\u0017\u0010\u001D\u001A\u00020\u00022\u0006\u0010\u001C\u001A\u00020\u001BH&¢\u0006\u0004\b\u001D\u0010\u001EJ\u0017\u0010 \u001A\u00020\u00022\u0006\u0010\u001F\u001A\u00020\u0005H&¢\u0006\u0004\b \u0010!J\u001F\u0010$\u001A\u00020\u00022\u0006\u0010\"\u001A\u00020\u00052\u0006\u0010#\u001A\u00020\u0016H&¢\u0006\u0004\b$\u0010%J\u000F\u0010&\u001A\u00020\u0002H&¢\u0006\u0004\b&\u0010\u0004J\u000F\u0010\'\u001A\u00020\u0002H&¢\u0006\u0004\b\'\u0010\u0004J\'\u0010,\u001A\u00020\u00022\u0006\u0010)\u001A\u00020(2\u0006\u0010*\u001A\u00020(2\u0006\u0010+\u001A\u00020(H&¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001A\u00020\u00022\u0006\u0010/\u001A\u00020.H&¢\u0006\u0004\b0\u00101J\u000F\u00102\u001A\u00020\u0002H&¢\u0006\u0004\b2\u0010\u0004¨\u00063"}, d2 = {"Lcom/kakao/tv/player/listener/PlayerListener;", "Ljava/io/Serializable;", "Lkotlin/L;", "onRenderedFirstFrame", "()V", "", "width", "height", "unappliedRotationDegrees", "", "pixelWidthHeightRatio", "onVideoSizeChanged", "(IIIF)V", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "onChangeScreenMode", "(Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)V", "Lcom/kakao/tv/common/model/VideoProfile;", "videoProfile", "onChangeVideoProfileByUser", "(Lcom/kakao/tv/common/model/VideoProfile;)V", "onCompletion", "", "onResumeRequested", "()Z", "onPrepared", "onReadyCoverView", "Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "videoOrientationType", "onVideoOrientationType", "(Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;)V", "playerState", "onPlayerState", "(I)V", "soundState", "fromUser", "onSoundState", "(IZ)V", "onPause", "onPlay", "", "currentPosition", "bufferedPosition", "duration", "onMediaTime", "(JJJ)V", "", "purchaseLink", "onClickPurchase", "(Ljava/lang/String;)V", "onClickReplayButton", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface PlayerListener extends Serializable {
    void onChangeScreenMode(ScreenMode arg1);

    void onChangeVideoProfileByUser(VideoProfile arg1);

    void onClickPurchase(String arg1);

    void onClickReplayButton();

    void onCompletion();

    void onMediaTime(long arg1, long arg2, long arg3);

    void onPause();

    void onPlay();

    void onPlayerState(int arg1);

    void onPrepared();

    void onReadyCoverView();

    void onRenderedFirstFrame();

    boolean onResumeRequested();

    void onSoundState(int arg1, boolean arg2);

    void onVideoOrientationType(VideoOrientationType arg1);

    void onVideoSizeChanged(int arg1, int arg2, int arg3, float arg4);
}

