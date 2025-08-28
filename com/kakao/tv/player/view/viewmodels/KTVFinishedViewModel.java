package com.kakao.tv.player.view.viewmodels;

import androidx.lifecycle.F;
import com.kakao.tv.player.lifecycle.InternalLiveData;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\u000B\u001A\u00020\u0006H\u0010¢\u0006\u0004\b\n\u0010\u0003R#\u0010\u000F\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000E0\r0\f8\u0006¢\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012R\u001D\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00130\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001A\u0004\b\u0014\u0010\u0012R\u001D\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00130\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001A\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVFinishedViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "<init>", "()V", "Landroidx/lifecycle/F;", "lifecycleOwner", "Lkotlin/L;", "clearObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearObservers", "clear$kakaotv_player_release", "clear", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "", "Lcom/kakao/tv/player/models/impression/ClipLink;", "recommendedVideoList", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "getRecommendedVideoList", "()Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "", "isVisibleReplayButton", "isVisibleRecommendedVideoList", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVFinishedViewModel extends KTVViewModel {
    private final InternalLiveData isVisibleRecommendedVideoList;
    private final InternalLiveData isVisibleReplayButton;
    private final InternalLiveData recommendedVideoList;

    public KTVFinishedViewModel() {
        super();
        this.recommendedVideoList = new InternalLiveData();
        this.isVisibleReplayButton = new InternalLiveData();
        this.isVisibleRecommendedVideoList = new InternalLiveData();
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clear$kakaotv_player_release() {
        this.recommendedVideoList.setValue$kakaotv_player_release(h0.emptyList());
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clearObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        this.recommendedVideoList.removeObservers(f0);
        this.isVisibleReplayButton.removeObservers(f0);
        this.isVisibleRecommendedVideoList.removeObservers(f0);
    }

    public final InternalLiveData getRecommendedVideoList() {
        return this.recommendedVideoList;
    }

    public final InternalLiveData isVisibleRecommendedVideoList() {
        return this.isVisibleRecommendedVideoList;
    }

    public final InternalLiveData isVisibleReplayButton() {
        return this.isVisibleReplayButton;
    }
}

