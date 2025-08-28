package com.kakao.tv.player.listener;

import android.net.Uri;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.common.model.KakaoTVEnums.VideoOrientationType;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.player.models.metadata.ClipMetaData;
import com.kakao.tv.player.models.metadata.LiveMetaData;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\tB\u0007\u00A2\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\r\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\r\u0010\u000BJ\u0017\u0010\u0010\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001A\u00020\f2\u0006\u0010\u0013\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001A\u00020\f2\u0006\u0010\u0017\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001C\u001A\u00020\f2\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u000F\u0010\u001E\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u001E\u0010\u000BJ\u000F\u0010\u001F\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b\u001F\u0010 J\u0017\u0010#\u001A\u00020\u00162\u0006\u0010\"\u001A\u00020!H\u0016\u00A2\u0006\u0004\b#\u0010$J\u0017\u0010&\u001A\u00020\f2\u0006\u0010%\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b&\u0010\u0019J\u000F\u0010\'\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\'\u0010\u000BJ\u000F\u0010(\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b(\u0010\u000BJ\u000F\u0010)\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b)\u0010\u000BJ\u000F\u0010*\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b*\u0010 J\u000F\u0010+\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b+\u0010\u000BJ\u000F\u0010,\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b,\u0010 J\u000F\u0010-\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b-\u0010\u000BJ\u000F\u0010.\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b.\u0010\u000BJ\u001F\u00101\u001A\u00020\f2\u0006\u0010/\u001A\u00020\u001A2\u0006\u00100\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b1\u00102J\u000F\u00103\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b3\u0010\u000BJ\u000F\u00104\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b4\u0010\u000BJ\u0017\u00107\u001A\u00020\f2\u0006\u00106\u001A\u000205H\u0016\u00A2\u0006\u0004\b7\u00108J3\u0010=\u001A\u00020\f2\u0006\u00109\u001A\u00020!2\u0006\u0010:\u001A\u00020!2\u0012\u0010<\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0;H\u0016\u00A2\u0006\u0004\b=\u0010>J\u001F\u0010B\u001A\u00020\u00162\u0006\u0010@\u001A\u00020?2\u0006\u0010A\u001A\u00020!H\u0016\u00A2\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001A\u00020\u00162\u0006\u0010E\u001A\u00020DH\u0016\u00A2\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001A\u00020\f2\u0006\u0010H\u001A\u00020!H\u0016\u00A2\u0006\u0004\bI\u0010JJ!\u0010M\u001A\u00020\f2\u0006\u0010K\u001A\u00020!2\b\u0010L\u001A\u0004\u0018\u00010!H\u0016\u00A2\u0006\u0004\bM\u0010NJ\u001F\u0010Q\u001A\u00020\f2\u0006\u0010O\u001A\u00020\u001A2\u0006\u0010P\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\bQ\u0010RJ\u001F\u0010S\u001A\u00020\f2\u0006\u0010O\u001A\u00020\u001A2\u0006\u0010P\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\bS\u0010RJ\u0017\u0010V\u001A\u00020\f2\u0006\u0010U\u001A\u00020TH\u0016\u00A2\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001A\u00020\f2\u0006\u0010Y\u001A\u00020XH\u0016\u00A2\u0006\u0004\bZ\u0010[J\u000F\u0010\\\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\\\u0010\u000BJ\u000F\u0010]\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b]\u0010\u000BJ\u000F\u0010^\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b^\u0010\u000BJ\u000F\u0010_\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b_\u0010\u000BJ\'\u0010c\u001A\u00020\f2\u0006\u0010`\u001A\u00020?2\u0006\u0010a\u001A\u00020?2\u0006\u0010b\u001A\u00020?H\u0016\u00A2\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001A\u00020\f2\u0006\u0010e\u001A\u00020!H\u0016\u00A2\u0006\u0004\bf\u0010JJ\u000F\u0010g\u001A\u00020\fH\u0016\u00A2\u0006\u0004\bg\u0010\u000BJ/\u0010m\u001A\u00020\f2\u0006\u0010h\u001A\u00020\u001A2\u0006\u0010i\u001A\u00020\u001A2\u0006\u0010j\u001A\u00020\u001A2\u0006\u0010l\u001A\u00020kH\u0016\u00A2\u0006\u0004\bm\u0010nJ\u000F\u0010o\u001A\u00020\fH\u0016\u00A2\u0006\u0004\bo\u0010\u000B\u00A8\u0006p"}, d2 = {"Lcom/kakao/tv/player/listener/SimplePlayerListener;", "Lcom/kakao/tv/player/listener/PlayerListener;", "Lcom/kakao/tv/player/listener/PlayerControllerListener;", "Lcom/kakao/tv/player/listener/SharedListener;", "Lcom/kakao/tv/player/listener/PlusFriendListener;", "Lcom/kakao/tv/player/listener/MetaDataListener;", "Lcom/kakao/tv/player/listener/OpenErrorListener;", "Lcom/kakao/tv/player/listener/MediaPlayerErrorListener;", "Lcom/kakao/tv/player/listener/MediaPlayerInfoListener;", "Ljava/io/Serializable;", "<init>", "()V", "Lkotlin/L;", "onRenderedFirstFrame", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "onChangeScreenMode", "(Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)V", "Lcom/kakao/tv/common/model/VideoProfile;", "videoProfile", "onChangeVideoProfileByUser", "(Lcom/kakao/tv/common/model/VideoProfile;)V", "", "isZoomMode", "onClickZoomModeButton", "(Z)V", "", "playerState", "onPlayerState", "(I)V", "onCompletion", "openKakaoAuthLogin", "()Z", "", "url", "openLink", "(Ljava/lang/String;)Z", "isFullscreen", "onClickFullscreenBtn", "onClickCloseBtn", "onClickRestoreBtn", "onClickMiniPlayer", "onResumeRequested", "onClickControllerArea", "onClickCoverViewPlayBtn", "onClickPopupPlayer", "onClickFeedPlayBtn", "soundState", "fromUser", "onSoundState", "(IZ)V", "onPrepared", "onReadyCoverView", "Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "videoOrientationType", "onVideoOrientationType", "(Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;)V", "appKey", "templateId", "", "templateArgs", "onShareToTalk", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "id", "uuid", "addPlusFriend", "(JLjava/lang/String;)Z", "Landroid/net/Uri;", "uri", "goPlusFriendHome", "(Landroid/net/Uri;)Z", "chattingGroupId", "onNotifyChattingGroupId", "(Ljava/lang/String;)V", "errorCode", "errorMessage", "onOpenError", "(Ljava/lang/String;Ljava/lang/String;)V", "what", "extra", "onMediaPlayerError", "(II)V", "onInfo", "Lcom/kakao/tv/player/models/metadata/LiveMetaData;", "liveMetaData", "onNotifyLiveMetaData", "(Lcom/kakao/tv/player/models/metadata/LiveMetaData;)V", "Lcom/kakao/tv/player/models/metadata/ClipMetaData;", "clipMetaData", "onNotifyClipMetaData", "(Lcom/kakao/tv/player/models/metadata/ClipMetaData;)V", "onPause", "onPlay", "onClickPlayButton", "onClickPauseButton", "currentPosition", "bufferedPosition", "duration", "onMediaTime", "(JJJ)V", "purchaseLink", "onClickPurchase", "onClickReplayButton", "width", "height", "unappliedRotationDegrees", "", "pixelWidthHeightRatio", "onVideoSizeChanged", "(IIIF)V", "onFling", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class SimplePlayerListener implements MediaPlayerErrorListener, MediaPlayerInfoListener, MetaDataListener, OpenErrorListener, PlayerControllerListener, PlayerListener, PlusFriendListener, SharedListener, Serializable {
    public SimplePlayerListener() {
        super();
    }

    @Override  // com.kakao.tv.player.listener.PlusFriendListener
    public boolean addPlusFriend(long v, String s) {
        A.checkNotNullParameter(s, "uuid");
        return false;
    }

    @Override  // com.kakao.tv.player.listener.PlusFriendListener
    public boolean goPlusFriendHome(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        return false;
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onChangeScreenMode(ScreenMode kakaoTVEnums$ScreenMode0) {
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "screenMode");
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onChangeVideoProfileByUser(VideoProfile videoProfile0) {
        A.checkNotNullParameter(videoProfile0, "videoProfile");
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onClickCloseBtn() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onClickControllerArea() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public boolean onClickCoverViewPlayBtn() [...] // Inlined contents

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onClickFeedPlayBtn() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onClickFullscreenBtn(boolean z) {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onClickMiniPlayer() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onClickPauseButton() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onClickPlayButton() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onClickPopupPlayer() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onClickPurchase(String s) {
        A.checkNotNullParameter(s, "purchaseLink");
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onClickReplayButton() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onClickRestoreBtn() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onClickZoomModeButton(boolean z) {
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onCompletion() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public void onFling() {
    }

    @Override  // com.kakao.tv.player.listener.MediaPlayerInfoListener
    public void onInfo(int v, int v1) {
    }

    @Override  // com.kakao.tv.player.listener.MediaPlayerErrorListener
    public void onMediaPlayerError(int v, int v1) {
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onMediaTime(long v, long v1, long v2) {
    }

    @Override  // com.kakao.tv.player.listener.MetaDataListener
    public void onNotifyChattingGroupId(String s) {
        A.checkNotNullParameter(s, "chattingGroupId");
    }

    @Override  // com.kakao.tv.player.listener.MetaDataListener
    public void onNotifyClipMetaData(ClipMetaData clipMetaData0) {
        A.checkNotNullParameter(clipMetaData0, "clipMetaData");
    }

    @Override  // com.kakao.tv.player.listener.MetaDataListener
    public void onNotifyLiveMetaData(LiveMetaData liveMetaData0) {
        A.checkNotNullParameter(liveMetaData0, "liveMetaData");
    }

    @Override  // com.kakao.tv.player.listener.OpenErrorListener
    public void onOpenError(String s, String s1) {
        A.checkNotNullParameter(s, "errorCode");
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onPause() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onPlay() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onPlayerState(int v) {
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onPrepared() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onReadyCoverView() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onRenderedFirstFrame() {
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public boolean onResumeRequested() [...] // Inlined contents

    @Override  // com.kakao.tv.player.listener.SharedListener
    public void onShareToTalk(String s, String s1, Map map0) {
        A.checkNotNullParameter(s, "appKey");
        A.checkNotNullParameter(s1, "templateId");
        A.checkNotNullParameter(map0, "templateArgs");
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onSoundState(int v, boolean z) {
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onVideoOrientationType(VideoOrientationType kakaoTVEnums$VideoOrientationType0) {
        A.checkNotNullParameter(kakaoTVEnums$VideoOrientationType0, "videoOrientationType");
    }

    @Override  // com.kakao.tv.player.listener.PlayerListener
    public void onVideoSizeChanged(int v, int v1, int v2, float f) {
    }

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public boolean openKakaoAuthLogin() [...] // Inlined contents

    @Override  // com.kakao.tv.player.listener.PlayerControllerListener
    public boolean openLink(String s) {
        A.checkNotNullParameter(s, "url");
        return false;
    }
}

