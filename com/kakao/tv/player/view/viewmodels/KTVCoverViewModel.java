package com.kakao.tv.player.view.viewmodels;

import androidx.lifecycle.F;
import com.kakao.tv.player.lifecycle.InternalLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0010¢\u0006\u0004\b\u0007\u0010\bR\u001D\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001A\u0004\b\u000E\u0010\u000FR\u001D\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00100\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001A\u0004\b\u0011\u0010\u000FR\u001D\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00100\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001A\u0004\b\u0012\u0010\u000FR\u001D\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00100\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001A\u0004\b\u0013\u0010\u000FR\u001D\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00100\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001A\u0004\b\u0014\u0010\u000FR\u001D\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00100\n8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001A\u0004\b\u0015\u0010\u000F¨\u0006\u0016"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVCoverViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "<init>", "()V", "Landroidx/lifecycle/F;", "lifecycleOwner", "Lkotlin/L;", "clearObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearObservers", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "", "duration", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "getDuration", "()Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "", "isVisibleTitle", "isVisibleDuration", "isVisibleLiveIcon", "isVisibleHDButton", "isVisibleCloseButton", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVCoverViewModel extends KTVViewModel {
    private final InternalLiveData duration;
    private final InternalLiveData isVisibleCloseButton;
    private final InternalLiveData isVisibleDuration;
    private final InternalLiveData isVisibleHDButton;
    private final InternalLiveData isVisibleLiveIcon;
    private final InternalLiveData isVisibleTitle;

    public KTVCoverViewModel() {
        super();
        this.duration = new InternalLiveData();
        this.isVisibleTitle = new InternalLiveData();
        this.isVisibleDuration = new InternalLiveData();
        this.isVisibleLiveIcon = new InternalLiveData();
        this.isVisibleHDButton = new InternalLiveData();
        this.isVisibleCloseButton = new InternalLiveData();
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clearObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        this.duration.removeObservers(f0);
        this.isVisibleTitle.removeObservers(f0);
        this.isVisibleDuration.removeObservers(f0);
        this.isVisibleLiveIcon.removeObservers(f0);
        this.isVisibleHDButton.removeObservers(f0);
        this.isVisibleCloseButton.removeObservers(f0);
    }

    public final InternalLiveData getDuration() {
        return this.duration;
    }

    public final InternalLiveData isVisibleCloseButton() {
        return this.isVisibleCloseButton;
    }

    public final InternalLiveData isVisibleDuration() {
        return this.isVisibleDuration;
    }

    public final InternalLiveData isVisibleHDButton() {
        return this.isVisibleHDButton;
    }

    public final InternalLiveData isVisibleLiveIcon() {
        return this.isVisibleLiveIcon;
    }

    public final InternalLiveData isVisibleTitle() {
        return this.isVisibleTitle;
    }
}

