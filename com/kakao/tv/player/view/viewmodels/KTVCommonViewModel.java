package com.kakao.tv.player.view.viewmodels;

import androidx.lifecycle.F;
import com.kakao.tv.player.lifecycle.InternalLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0010¢\u0006\u0004\b\u0007\u0010\bR\u001D\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001A\u0004\b\u000E\u0010\u000FR\u001D\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000B0\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001A\u0004\b\u0011\u0010\u000FR\u001D\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001A\u0004\b\u0014\u0010\u000FR\u001D\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00150\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001A\u0004\b\u0016\u0010\u000FR\u001D\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00150\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001A\u0004\b\u0017\u0010\u000F¨\u0006\u0018"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVCommonViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "<init>", "()V", "Landroidx/lifecycle/F;", "lifecycleOwner", "Lkotlin/L;", "clearObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearObservers", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "", "title", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "getTitle", "()Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "coverThumbnailUrl", "getCoverThumbnailUrl", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "getScreenMode", "", "isVisibleCloseButton", "isVisibleCloseButtonForError", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVCommonViewModel extends KTVViewModel {
    private final InternalLiveData coverThumbnailUrl;
    private final InternalLiveData isVisibleCloseButton;
    private final InternalLiveData isVisibleCloseButtonForError;
    private final InternalLiveData screenMode;
    private final InternalLiveData title;

    public KTVCommonViewModel() {
        super();
        this.title = new InternalLiveData();
        this.coverThumbnailUrl = new InternalLiveData();
        this.screenMode = new InternalLiveData();
        this.isVisibleCloseButton = new InternalLiveData();
        this.isVisibleCloseButtonForError = new InternalLiveData();
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clearObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        this.title.removeObservers(f0);
        this.coverThumbnailUrl.removeObservers(f0);
        this.screenMode.removeObservers(f0);
        this.isVisibleCloseButton.removeObservers(f0);
        this.isVisibleCloseButtonForError.removeObservers(f0);
    }

    public final InternalLiveData getCoverThumbnailUrl() {
        return this.coverThumbnailUrl;
    }

    public final InternalLiveData getScreenMode() {
        return this.screenMode;
    }

    public final InternalLiveData getTitle() {
        return this.title;
    }

    public final InternalLiveData isVisibleCloseButton() {
        return this.isVisibleCloseButton;
    }

    public final InternalLiveData isVisibleCloseButtonForError() {
        return this.isVisibleCloseButtonForError;
    }
}

