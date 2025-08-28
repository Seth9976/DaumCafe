package com.kakao.tv.player.view.viewmodels;

import androidx.compose.ui.contentcapture.a;
import androidx.lifecycle.F;
import com.kakao.tv.ad.model.ADBanner.Type;
import com.kakao.tv.ad.model.ADBanner;
import com.kakao.tv.ad.model.AdBannerViewData;
import com.kakao.tv.player.access.provider.TrackingProvider;
import com.kakao.tv.player.lifecycle.InternalLiveData;
import com.kakao.tv.player.utils.PlayerLog;
import com.kakao.tv.player.view.controller.ControllerObserver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.M;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0001KB\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\n\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u0005H\u0010\u00A2\u0006\u0004\b\b\u0010\tJ\u000F\u0010\f\u001A\u00020\u0007H\u0000\u00A2\u0006\u0004\b\u000B\u0010\u0004J\u000F\u0010\u000E\u001A\u00020\u0007H\u0000\u00A2\u0006\u0004\b\r\u0010\u0004J\u000F\u0010\u000F\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0004J\u000F\u0010\u0010\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\u0010\u0010\u0004J\u001F\u0010\u0016\u001A\u00020\u00072\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020\u0011H\u0000\u00A2\u0006\u0004\b\u0014\u0010\u0015J\'\u0010\u001B\u001A\u00020\u00072\u0006\u0010\u0017\u001A\u00020\u00112\u0006\u0010\u0018\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020\u0011H\u0000\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u000F\u0010\u001D\u001A\u00020\u0007H\u0000\u00A2\u0006\u0004\b\u001C\u0010\u0004J\u000F\u0010\u001F\u001A\u00020\u0007H\u0000\u00A2\u0006\u0004\b\u001E\u0010\u0004J\u0019\u0010$\u001A\u00020\u00072\b\u0010!\u001A\u0004\u0018\u00010 H\u0000\u00A2\u0006\u0004\b\"\u0010#J\u000F\u0010&\u001A\u00020\u0007H\u0010\u00A2\u0006\u0004\b%\u0010\u0004R\u001D\u0010)\u001A\b\u0012\u0004\u0012\u00020(0\'8\u0006\u00A2\u0006\f\n\u0004\b)\u0010*\u001A\u0004\b+\u0010,R\u001D\u0010.\u001A\b\u0012\u0004\u0012\u00020-0\'8\u0006\u00A2\u0006\f\n\u0004\b.\u0010*\u001A\u0004\b/\u0010,R\u001D\u00101\u001A\b\u0012\u0004\u0012\u0002000\'8\u0006\u00A2\u0006\f\n\u0004\b1\u0010*\u001A\u0004\b2\u0010,R$\u00104\u001A\u0002002\u0006\u00103\u001A\u0002008\u0002@BX\u0082\u000E\u00A2\u0006\f\n\u0004\b4\u00105\"\u0004\b6\u00107R\u0018\u0010!\u001A\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b!\u00108R\u0016\u00109\u001A\u0002008\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b9\u00105R\u0016\u0010:\u001A\u0002008\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b:\u00105R\u0016\u0010;\u001A\u0002008\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b;\u00105R\u0016\u0010<\u001A\u0002008\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b<\u00105R\u0016\u0010=\u001A\u0002008\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b=\u00105R\u0016\u0010>\u001A\u00020\u00118\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b>\u0010?R$\u0010A\u001A\u0004\u0018\u00010@8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\bA\u0010B\u001A\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0011\u0010J\u001A\u00020G8F\u00A2\u0006\u0006\u001A\u0004\bH\u0010I\u00A8\u0006L"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVAdViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "Lcom/kakao/tv/player/view/controller/ControllerObserver;", "<init>", "()V", "Landroidx/lifecycle/F;", "lifecycleOwner", "Lkotlin/L;", "clearObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearObservers", "onMediaResumed$kakaotv_player_release", "onMediaResumed", "onMediaPaused$kakaotv_player_release", "onMediaPaused", "onShow", "onHide", "", "position", "duration", "onSeeking$kakaotv_player_release", "(JJ)V", "onSeeking", "runningTime", "currentPosition", "onMediaTime$kakaotv_player_release", "(JJJ)V", "onMediaTime", "closeAdBanner$kakaotv_player_release", "closeAdBanner", "openAdBanner$kakaotv_player_release", "openAdBanner", "Lcom/kakao/tv/ad/model/ADBanner;", "adBanner", "setAdBanner$kakaotv_player_release", "(Lcom/kakao/tv/ad/model/ADBanner;)V", "setAdBanner", "clear$kakaotv_player_release", "clear", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "Lcom/kakao/tv/ad/model/AdBannerViewData;", "viewData", "Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "getViewData", "()Lcom/kakao/tv/player/lifecycle/InternalLiveData;", "", "state", "getState", "", "visibleLiveData", "getVisibleLiveData", "value", "isAdVisible", "Z", "setAdVisible", "(Z)V", "Lcom/kakao/tv/ad/model/ADBanner;", "isAdStarted", "isAdCompleted", "isMediaPlaying", "isComponentViewShowing", "isOverSkipped", "startedTime", "J", "Lcom/kakao/tv/player/access/provider/TrackingProvider;", "trackingProvider", "Lcom/kakao/tv/player/access/provider/TrackingProvider;", "getTrackingProvider$kakaotv_player_release", "()Lcom/kakao/tv/player/access/provider/TrackingProvider;", "setTrackingProvider$kakaotv_player_release", "(Lcom/kakao/tv/player/access/provider/TrackingProvider;)V", "Lcom/kakao/tv/ad/model/ADBanner$Type;", "getType", "()Lcom/kakao/tv/ad/model/ADBanner$Type;", "type", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVAdViewModel extends KTVViewModel implements ControllerObserver {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVAdViewModel$Companion;", "", "()V", "STATE_MINI", "", "STATE_NONE", "STATE_NORMAL", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    public static final int STATE_MINI = 1;
    public static final int STATE_NONE = 0;
    public static final int STATE_NORMAL = 2;
    private ADBanner adBanner;
    private boolean isAdCompleted;
    private boolean isAdStarted;
    private boolean isAdVisible;
    private boolean isComponentViewShowing;
    private boolean isMediaPlaying;
    private boolean isOverSkipped;
    private long startedTime;
    private final InternalLiveData state;
    private TrackingProvider trackingProvider;
    private final InternalLiveData viewData;
    private final InternalLiveData visibleLiveData;

    static {
        KTVAdViewModel.Companion = new Companion(null);
    }

    public KTVAdViewModel() {
        super();
        this.viewData = new InternalLiveData();
        InternalLiveData internalLiveData0 = new InternalLiveData();
        this.state = internalLiveData0;
        this.visibleLiveData = new InternalLiveData();
        internalLiveData0.setValue$kakaotv_player_release(0);
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clear$kakaotv_player_release() {
        this.viewData.setValue$kakaotv_player_release(null);
        this.state.setValue$kakaotv_player_release(0);
        this.setAdVisible(false);
        this.isAdStarted = false;
        this.adBanner = null;
        this.isAdCompleted = false;
        this.isOverSkipped = false;
        this.startedTime = 0L;
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clearObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        this.viewData.removeObservers(f0);
        this.state.removeObservers(f0);
        this.visibleLiveData.removeObservers(f0);
    }

    public final void closeAdBanner$kakaotv_player_release() {
        this.isAdCompleted = true;
        this.state.setValue$kakaotv_player_release(1);
    }

    public final InternalLiveData getState() {
        return this.state;
    }

    public final TrackingProvider getTrackingProvider$kakaotv_player_release() {
        return this.trackingProvider;
    }

    public final Type getType() {
        ADBanner aDBanner0 = this.adBanner;
        if(aDBanner0 != null) {
            Type aDBanner$Type0 = aDBanner0.getType();
            return aDBanner$Type0 == null ? Type.OTHER_BANNER : aDBanner$Type0;
        }
        return Type.OTHER_BANNER;
    }

    public final InternalLiveData getViewData() {
        return this.viewData;
    }

    public final InternalLiveData getVisibleLiveData() {
        return this.visibleLiveData;
    }

    @Override  // com.kakao.tv.player.view.controller.ControllerObserver
    public void onHide() {
        this.isComponentViewShowing = false;
        this.setAdVisible(true);
    }

    public final void onMediaPaused$kakaotv_player_release() {
        this.isMediaPlaying = false;
        this.setAdVisible(false);
    }

    public final void onMediaResumed$kakaotv_player_release() {
        this.isMediaPlaying = true;
        this.setAdVisible(true);
    }

    public final void onMediaTime$kakaotv_player_release(long v, long v1, long v2) {
        if(!this.isOverSkipped && !this.isAdCompleted && v1 != 0L && v2 != 0L) {
            ADBanner aDBanner0 = this.adBanner;
            if(aDBanner0 != null) {
                String s = aDBanner0.getDisplayPer();
                if(s != null) {
                    Integer integer0 = M.toIntOrNull(s);
                    if(integer0 != null) {
                        int v3 = (int)integer0;
                        String s1 = aDBanner0.getDuration();
                        if(s1 != null) {
                            Integer integer1 = M.toIntOrNull(s1);
                            if(integer1 != null) {
                                int v4 = (int)integer1;
                                if(!this.isAdStarted) {
                                    if(100L * v1 / v2 >= ((long)v3)) {
                                        this.isAdStarted = true;
                                        this.startedTime = v;
                                        this.visibleLiveData.setValue$kakaotv_player_release(Boolean.valueOf(this.isAdVisible));
                                        List list0 = aDBanner0.getImpressionTrackingUrls();
                                        if(list0 != null) {
                                            for(Object object0: list0) {
                                                PlayerLog.d(a.D("tracking: impression adbanner url=", ((String)object0)), new Object[0]);
                                            }
                                        }
                                        TrackingProvider trackingProvider0 = this.trackingProvider;
                                        if(trackingProvider0 != null) {
                                            trackingProvider0.sendTracking("adbanner impression", list0);
                                        }
                                        aDBanner0.setImpressionTrackingUrls(new ArrayList());
                                        this.state.setValue$kakaotv_player_release(2);
                                    }
                                }
                                else if(v - this.startedTime >= ((long)v4) * 1000L) {
                                    this.isAdCompleted = true;
                                    this.state.setValue$kakaotv_player_release(1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void onSeeking$kakaotv_player_release(long v, long v1) {
        if(!this.isAdCompleted && !this.isAdStarted && v1 != 0L) {
            ADBanner aDBanner0 = this.adBanner;
            if(aDBanner0 != null) {
                String s = aDBanner0.getDisplayPer();
                if(s != null) {
                    Integer integer0 = M.toIntOrNull(s);
                    if(integer0 != null) {
                        this.isOverSkipped = 100L * v / v1 >= ((long)(((int)integer0)));
                    }
                }
            }
        }
    }

    @Override  // com.kakao.tv.player.view.controller.ControllerObserver
    public void onShow() {
        this.isComponentViewShowing = true;
        this.setAdVisible(false);
    }

    public final void openAdBanner$kakaotv_player_release() {
        this.state.setValue$kakaotv_player_release(2);
    }

    public final void setAdBanner$kakaotv_player_release(ADBanner aDBanner0) {
        this.adBanner = aDBanner0;
        if(aDBanner0 == null) {
            this.viewData.setValue$kakaotv_player_release(null);
            return;
        }
        InternalLiveData internalLiveData0 = this.viewData;
        Type aDBanner$Type0 = aDBanner0.getType();
        String s = aDBanner0.getTitle();
        String s1 = "";
        if(s == null) {
            s = "";
        }
        String s2 = aDBanner0.getBannerUrl();
        if(s2 != null) {
            s1 = s2;
        }
        internalLiveData0.setValue$kakaotv_player_release(new AdBannerViewData(aDBanner$Type0, s, s1));
    }

    private final void setAdVisible(boolean z) {
        this.isAdVisible = z;
        this.visibleLiveData.setValue$kakaotv_player_release(Boolean.valueOf(this.isAdStarted && this.isMediaPlaying && !this.isComponentViewShowing && z));
    }

    public final void setTrackingProvider$kakaotv_player_release(TrackingProvider trackingProvider0) {
        this.trackingProvider = trackingProvider0;
    }
}

