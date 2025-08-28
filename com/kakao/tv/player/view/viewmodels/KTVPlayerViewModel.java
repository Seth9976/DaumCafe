package com.kakao.tv.player.view.viewmodels;

import androidx.lifecycle.F;
import androidx.lifecycle.S;
import com.kakao.tv.player.lifecycle.InternalLiveData;
import com.kakao.tv.player.view.cover.KakaoTVPreviewDecorView.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\n\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u0005H\u0010¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\f\u001A\u00020\u0007H\u0010¢\u0006\u0004\b\u000B\u0010\u0004R\u001D\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000E0\r8\u0006¢\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\u000F\u0010\u0011R\u001D\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\r8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001A\u0004\b\u0014\u0010\u0011R\u001D\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00150\r8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001A\u0004\b\u0017\u0010\u0011R\u001D\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u000E0\r8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001A\u0004\b\u0018\u0010\u0011R#\u0010\u001B\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001A0\u00190\r8\u0006¢\u0006\f\n\u0004\b\u001B\u0010\u0010\u001A\u0004\b\u001C\u0010\u0011R\u001D\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u000E0\r8\u0006¢\u0006\f\n\u0004\b\u001D\u0010\u0010\u001A\u0004\b\u001D\u0010\u0011R\u001D\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u000E0\r8\u0006¢\u0006\f\n\u0004\b\u001E\u0010\u0010\u001A\u0004\b\u001F\u0010\u0011R#\u0010!\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00190\r8\u0006¢\u0006\f\n\u0004\b!\u0010\u0010\u001A\u0004\b\"\u0010\u0011R \u0010#\u001A\b\u0012\u0004\u0012\u00020\u00150\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u0010\u001A\u0004\b$\u0010\u0011¨\u0006%"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVPlayerViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView$ViewModel;", "<init>", "()V", "Landroidx/lifecycle/F;", "lifecycleOwner", "Lkotlin/L;", "clearObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearObservers", "clear$kakaotv_player_release", "clear", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "", "isNetworkLoading", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "()Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "Lcom/kakao/tv/player/view/models/PlayerViewState;", "playerViewState", "getPlayerViewState", "", "thumbnailImage", "getThumbnailImage", "isZoomMode", "", "Lcom/kakao/tv/player/models/Subtitle;", "subtitleList", "getSubtitleList", "isVisibleCoverImage", "canChangeQuality", "getCanChangeQuality", "Lcom/kakao/tv/player/models/VideoQuality;", "videoQualityList", "getVideoQualityList", "guideMessage", "getGuideMessage", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVPlayerViewModel extends KTVViewModel implements ViewModel {
    private final InternalLiveData canChangeQuality;
    private final InternalLiveData guideMessage;
    private final InternalLiveData isNetworkLoading;
    private final InternalLiveData isVisibleCoverImage;
    private final InternalLiveData isZoomMode;
    private final InternalLiveData playerViewState;
    private final InternalLiveData subtitleList;
    private final InternalLiveData thumbnailImage;
    private final InternalLiveData videoQualityList;

    public KTVPlayerViewModel() {
        super();
        InternalLiveData internalLiveData0 = new InternalLiveData();
        internalLiveData0.setValue$kakaotv_player_release(Boolean.FALSE);
        this.isNetworkLoading = internalLiveData0;
        this.playerViewState = new InternalLiveData();
        this.thumbnailImage = new InternalLiveData();
        this.isZoomMode = new InternalLiveData();
        this.subtitleList = new InternalLiveData();
        this.isVisibleCoverImage = new InternalLiveData();
        this.canChangeQuality = new InternalLiveData();
        this.videoQualityList = new InternalLiveData();
        this.guideMessage = new InternalLiveData();
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clear$kakaotv_player_release() {
        this.isZoomMode.setValue$kakaotv_player_release(null);
        this.subtitleList.setValue$kakaotv_player_release(null);
        this.isVisibleCoverImage.setValue$kakaotv_player_release(Boolean.FALSE);
        this.canChangeQuality.setValue$kakaotv_player_release(Boolean.FALSE);
        this.videoQualityList.setValue$kakaotv_player_release(null);
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clearObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        this.isNetworkLoading.removeObservers(f0);
        this.playerViewState.removeObservers(f0);
        this.thumbnailImage.removeObservers(f0);
        this.isZoomMode.removeObservers(f0);
        this.subtitleList.removeObservers(f0);
        this.isVisibleCoverImage.removeObservers(f0);
        this.getGuideMessage().removeObservers(f0);
        this.videoQualityList.removeObservers(f0);
    }

    public final InternalLiveData getCanChangeQuality() {
        return this.canChangeQuality;
    }

    @Override  // com.kakao.tv.player.view.cover.KakaoTVPreviewDecorView$ViewModel
    public S getGuideMessage() {
        return this.getGuideMessage();
    }

    public InternalLiveData getGuideMessage() {
        return this.guideMessage;
    }

    public final InternalLiveData getPlayerViewState() {
        return this.playerViewState;
    }

    public final InternalLiveData getSubtitleList() {
        return this.subtitleList;
    }

    public final InternalLiveData getThumbnailImage() {
        return this.thumbnailImage;
    }

    public final InternalLiveData getVideoQualityList() {
        return this.videoQualityList;
    }

    public final InternalLiveData isNetworkLoading() {
        return this.isNetworkLoading;
    }

    public final InternalLiveData isVisibleCoverImage() {
        return this.isVisibleCoverImage;
    }

    public final InternalLiveData isZoomMode() {
        return this.isZoomMode;
    }
}

