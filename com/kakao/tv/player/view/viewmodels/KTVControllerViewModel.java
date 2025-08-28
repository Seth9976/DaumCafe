package com.kakao.tv.player.view.viewmodels;

import androidx.lifecycle.F;
import com.kakao.tv.player.lifecycle.InternalLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0010\u00A2\u0006\u0004\b\u0007\u0010\bR\u001D\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b\f\u0010\r\u001A\u0004\b\f\u0010\u000ER\u001D\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010\r\u001A\u0004\b\u000F\u0010\u000ER\u001D\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010\r\u001A\u0004\b\u0010\u0010\u000ER\u001D\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010\r\u001A\u0004\b\u0011\u0010\u000ER\u001D\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b\u0012\u0010\r\u001A\u0004\b\u0012\u0010\u000ER\u001D\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b\u0013\u0010\r\u001A\u0004\b\u0013\u0010\u000ER\u001D\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010\r\u001A\u0004\b\u0014\u0010\u000ER\u001D\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b\u0015\u0010\r\u001A\u0004\b\u0015\u0010\u000ER\u001D\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010\r\u001A\u0004\b\u0016\u0010\u000ER\u001D\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00170\n8\u0006\u00A2\u0006\f\n\u0004\b\u0018\u0010\r\u001A\u0004\b\u0019\u0010\u000ER#\u0010\u001C\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001B0\u001A0\n8\u0006\u00A2\u0006\f\n\u0004\b\u001C\u0010\r\u001A\u0004\b\u001D\u0010\u000ER\u001D\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\u001E0\n8\u0006\u00A2\u0006\f\n\u0004\b\u001F\u0010\r\u001A\u0004\b \u0010\u000ER\u001D\u0010!\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b!\u0010\r\u001A\u0004\b!\u0010\u000ER\u001D\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b\"\u0010\r\u001A\u0004\b\"\u0010\u000ER\u001D\u0010$\u001A\b\u0012\u0004\u0012\u00020#0\n8\u0006\u00A2\u0006\f\n\u0004\b$\u0010\r\u001A\u0004\b%\u0010\u000ER\u001D\u0010&\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006\u00A2\u0006\f\n\u0004\b&\u0010\r\u001A\u0004\b&\u0010\u000ER\u001D\u0010\'\u001A\b\u0012\u0004\u0012\u00020#0\n8\u0006\u00A2\u0006\f\n\u0004\b\'\u0010\r\u001A\u0004\b(\u0010\u000ER\u001D\u0010)\u001A\b\u0012\u0004\u0012\u00020#0\n8\u0006\u00A2\u0006\f\n\u0004\b)\u0010\r\u001A\u0004\b*\u0010\u000ER\u001D\u0010+\u001A\b\u0012\u0004\u0012\u00020#0\n8\u0006\u00A2\u0006\f\n\u0004\b+\u0010\r\u001A\u0004\b,\u0010\u000E\u00A8\u0006-"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVControllerViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "<init>", "()V", "Landroidx/lifecycle/F;", "lifecycleOwner", "Lkotlin/L;", "clearObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearObservers", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "", "isPlaying", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "()Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "isMute", "isPlusFriend", "isVisibleMuteButton", "isVisiblePlusFriendButton", "isVisiblePopupButton", "isVisibleAdDimView", "isVisibleAdPlayPauseButton", "isVisibleAdFullscreenButton", "Lcom/kakao/tv/player/view/models/VideoProgressData;", "videoProgressData", "getVideoProgressData", "", "Lcom/kakao/tv/player/widget/KTVSeekBar$Highlight;", "highlightList", "getHighlightList", "Lcom/kakao/tv/player/models/metadata/LiveMetaData;", "liveMetadata", "getLiveMetadata", "isTough", "isLiveReplay", "", "contentDescription", "getContentDescription", "isVisibleSeekingThumbnail", "plusFriendName", "getPlusFriendName", "plusFriendThumbnail", "getPlusFriendThumbnail", "seekUrl", "getSeekUrl", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVControllerViewModel extends KTVViewModel {
    private final InternalLiveData contentDescription;
    private final InternalLiveData highlightList;
    private final InternalLiveData isLiveReplay;
    private final InternalLiveData isMute;
    private final InternalLiveData isPlaying;
    private final InternalLiveData isPlusFriend;
    private final InternalLiveData isTough;
    private final InternalLiveData isVisibleAdDimView;
    private final InternalLiveData isVisibleAdFullscreenButton;
    private final InternalLiveData isVisibleAdPlayPauseButton;
    private final InternalLiveData isVisibleMuteButton;
    private final InternalLiveData isVisiblePlusFriendButton;
    private final InternalLiveData isVisiblePopupButton;
    private final InternalLiveData isVisibleSeekingThumbnail;
    private final InternalLiveData liveMetadata;
    private final InternalLiveData plusFriendName;
    private final InternalLiveData plusFriendThumbnail;
    private final InternalLiveData seekUrl;
    private final InternalLiveData videoProgressData;

    public KTVControllerViewModel() {
        super();
        this.isPlaying = new InternalLiveData();
        this.isMute = new InternalLiveData();
        this.isPlusFriend = new InternalLiveData();
        this.isVisibleMuteButton = new InternalLiveData();
        this.isVisiblePlusFriendButton = new InternalLiveData();
        this.isVisiblePopupButton = new InternalLiveData();
        this.isVisibleAdDimView = new InternalLiveData();
        this.isVisibleAdPlayPauseButton = new InternalLiveData();
        this.isVisibleAdFullscreenButton = new InternalLiveData();
        this.videoProgressData = new InternalLiveData();
        this.highlightList = new InternalLiveData();
        this.liveMetadata = new InternalLiveData();
        this.isTough = new InternalLiveData();
        this.isLiveReplay = new InternalLiveData();
        this.contentDescription = new InternalLiveData();
        this.isVisibleSeekingThumbnail = new InternalLiveData();
        this.plusFriendName = new InternalLiveData();
        this.plusFriendThumbnail = new InternalLiveData();
        this.seekUrl = new InternalLiveData();
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clearObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        this.isPlaying.removeObservers(f0);
        this.isMute.removeObservers(f0);
        this.isPlusFriend.removeObservers(f0);
        this.isVisibleMuteButton.removeObservers(f0);
        this.isVisiblePlusFriendButton.removeObservers(f0);
        this.isVisiblePopupButton.removeObservers(f0);
        this.isVisibleAdDimView.removeObservers(f0);
        this.isVisibleAdPlayPauseButton.removeObservers(f0);
        this.isVisibleAdFullscreenButton.removeObservers(f0);
        this.videoProgressData.removeObservers(f0);
        this.highlightList.removeObservers(f0);
        this.liveMetadata.removeObservers(f0);
        this.isTough.removeObservers(f0);
        this.isLiveReplay.removeObservers(f0);
        this.contentDescription.removeObservers(f0);
        this.isVisibleSeekingThumbnail.removeObservers(f0);
        this.plusFriendName.removeObservers(f0);
        this.plusFriendThumbnail.removeObservers(f0);
        this.seekUrl.removeObservers(f0);
    }

    public final InternalLiveData getContentDescription() {
        return this.contentDescription;
    }

    public final InternalLiveData getHighlightList() {
        return this.highlightList;
    }

    public final InternalLiveData getLiveMetadata() {
        return this.liveMetadata;
    }

    public final InternalLiveData getPlusFriendName() {
        return this.plusFriendName;
    }

    public final InternalLiveData getPlusFriendThumbnail() {
        return this.plusFriendThumbnail;
    }

    public final InternalLiveData getSeekUrl() {
        return this.seekUrl;
    }

    public final InternalLiveData getVideoProgressData() {
        return this.videoProgressData;
    }

    public final InternalLiveData isLiveReplay() {
        return this.isLiveReplay;
    }

    public final InternalLiveData isMute() {
        return this.isMute;
    }

    public final InternalLiveData isPlaying() {
        return this.isPlaying;
    }

    public final InternalLiveData isPlusFriend() {
        return this.isPlusFriend;
    }

    public final InternalLiveData isTough() {
        return this.isTough;
    }

    public final InternalLiveData isVisibleAdDimView() {
        return this.isVisibleAdDimView;
    }

    public final InternalLiveData isVisibleAdFullscreenButton() {
        return this.isVisibleAdFullscreenButton;
    }

    public final InternalLiveData isVisibleAdPlayPauseButton() {
        return this.isVisibleAdPlayPauseButton;
    }

    public final InternalLiveData isVisibleMuteButton() {
        return this.isVisibleMuteButton;
    }

    public final InternalLiveData isVisiblePlusFriendButton() {
        return this.isVisiblePlusFriendButton;
    }

    public final InternalLiveData isVisiblePopupButton() {
        return this.isVisiblePopupButton;
    }

    public final InternalLiveData isVisibleSeekingThumbnail() {
        return this.isVisibleSeekingThumbnail;
    }
}

