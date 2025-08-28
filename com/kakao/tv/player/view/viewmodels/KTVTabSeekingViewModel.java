package com.kakao.tv.player.view.viewmodels;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.F;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.timer.DynamicTimerTask;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.r;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ!\u0010\r\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\r\u0010\fJ\u000F\u0010\u000F\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001A\u00020\n\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0018\u001A\u00020\n2\u0006\u0010\u0015\u001A\u00020\u0014H\u0010\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u001A\u001A\u00020\nH\u0010\u00A2\u0006\u0004\b\u0019\u0010\u0013J\r\u0010\u001B\u001A\u00020\u000E\u00A2\u0006\u0004\b\u001B\u0010\u0010J\u0015\u0010\u001D\u001A\u00020\n2\u0006\u0010\u001C\u001A\u00020\u000E\u00A2\u0006\u0004\b\u001D\u0010\u001ER\u0016\u0010\u001F\u001A\u00020\b8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001F\u0010 R\u0016\u0010!\u001A\u00020\b8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b!\u0010 R\u0018\u0010#\u001A\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b#\u0010$R\u001A\u0010&\u001A\b\u0012\u0004\u0012\u00020\u00060%8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b&\u0010\'R\u001A\u0010(\u001A\b\u0012\u0004\u0012\u00020\u00060%8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b(\u0010\'R\u0014\u0010*\u001A\u00020)8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001A\u00020,8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b-\u0010.R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010/\u001A\u0004\b0\u00101R\u0017\u00105\u001A\b\u0012\u0004\u0012\u00020\u0006028F\u00A2\u0006\u0006\u001A\u0004\b3\u00104R\u0017\u00107\u001A\b\u0012\u0004\u0012\u00020\u0006028F\u00A2\u0006\u0006\u001A\u0004\b6\u00104\u00A8\u00068"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVTabSeekingViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "<init>", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "", "seconds", "", "duration", "Lkotlin/L;", "showLeftSeekingMessage", "(IJ)V", "showRightSeekingMessage", "", "isStartOfBuffer", "()Z", "isEndOfBuffer", "removeSeekingMessage", "()V", "Landroidx/lifecycle/F;", "lifecycleOwner", "clearObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearObservers", "clear$kakaotv_player_release", "clear", "isDoubleTabSeekTimerRunning", "isLeftTap", "handlePlayerDoubleTap", "(Z)V", "moveToMillisSecVector", "J", "moveToDisplayMillisSec", "Lcom/kakao/tv/player/utils/timer/DynamicTimerTask;", "tabTimerTask", "Lcom/kakao/tv/player/utils/timer/DynamicTimerTask;", "Landroidx/lifecycle/X;", "_leftSeeking", "Landroidx/lifecycle/X;", "_rightSeeking", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "removeMessageRunnable", "Ljava/lang/Runnable;", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "getPresenter", "()Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "Landroidx/lifecycle/S;", "getLeftSeeking", "()Landroidx/lifecycle/S;", "leftSeeking", "getRightSeeking", "rightSeeking", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVTabSeekingViewModel extends KTVViewModel {
    private final X _leftSeeking;
    private final X _rightSeeking;
    private final Handler handler;
    private long moveToDisplayMillisSec;
    private long moveToMillisSecVector;
    private final KakaoTVPlayerPresenter presenter;
    private final Runnable removeMessageRunnable;
    private DynamicTimerTask tabTimerTask;

    public KTVTabSeekingViewModel(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        super();
        this.presenter = kakaoTVPlayerPresenter0;
        this._leftSeeking = KotlinUtils.default(new X(), null);
        this._rightSeeking = KotlinUtils.default(new X(), null);
        this.handler = new Handler(Looper.getMainLooper());
        this.removeMessageRunnable = new Runnable() {
            {
                KTVTabSeekingViewModel.this = kTVTabSeekingViewModel0;
                super();
            }

            @Override
            public final void run() {
                KTVTabSeekingViewModel.access$get_leftSeeking$p(KTVTabSeekingViewModel.this).setValue(null);
                KTVTabSeekingViewModel.access$get_rightSeeking$p(KTVTabSeekingViewModel.this).setValue(null);
            }
        };
    }

    public static final X access$get_leftSeeking$p(KTVTabSeekingViewModel kTVTabSeekingViewModel0) {
        return kTVTabSeekingViewModel0._leftSeeking;
    }

    public static final X access$get_rightSeeking$p(KTVTabSeekingViewModel kTVTabSeekingViewModel0) {
        return kTVTabSeekingViewModel0._rightSeeking;
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clear$kakaotv_player_release() {
        this.removeSeekingMessage();
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clearObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        this._leftSeeking.removeObservers(f0);
        this._rightSeeking.removeObservers(f0);
    }

    public final S getLeftSeeking() {
        return this._leftSeeking;
    }

    public final KakaoTVPlayerPresenter getPresenter() {
        return this.presenter;
    }

    public final S getRightSeeking() {
        return this._rightSeeking;
    }

    public final void handlePlayerDoubleTap(boolean z) {
        if(z && this.isStartOfBuffer() || !z && this.isEndOfBuffer()) {
            return;
        }
        if(this.tabTimerTask == null || z && this.moveToMillisSecVector > 0L || !z && this.moveToMillisSecVector < 0L) {
            DynamicTimerTask dynamicTimerTask2 = new DynamicTimerTask(new Runnable(z) {
                final boolean $isLeftTap;

                {
                    KTVTabSeekingViewModel.this = kTVTabSeekingViewModel0;
                    this.$isLeftTap = z;
                    super();
                }

                @Override
                public final void run() {
                    DynamicTimerTask dynamicTimerTask0 = KTVTabSeekingViewModel.this.tabTimerTask;
                    if(dynamicTimerTask0 != null) {
                        dynamicTimerTask0.release();
                    }
                    KTVTabSeekingViewModel.this.tabTimerTask = null;
                    KTVTabSeekingViewModel kTVTabSeekingViewModel0 = KTVTabSeekingViewModel.this;
                    try {
                        long v = Math.abs(kTVTabSeekingViewModel0.moveToMillisSecVector);
                        long v1 = Math.abs(kTVTabSeekingViewModel0.moveToDisplayMillisSec);
                        long v2 = Long.compare(kTVTabSeekingViewModel0.moveToMillisSecVector, 0L) >= 0 ? Math.min(kTVTabSeekingViewModel0.getPresenter().getCurrentPosition() + v, kTVTabSeekingViewModel0.getPresenter().getDuration() - 1000L) : Math.max(0L, kTVTabSeekingViewModel0.getPresenter().getCurrentPosition() - v);
                        kTVTabSeekingViewModel0.getPresenter().sendSeekingLog(this.$isLeftTap);
                        kTVTabSeekingViewModel0.getPresenter().seekTo(v2, true);
                        if(v1 > 0L) {
                            if(this.$isLeftTap) {
                                KTVTabSeekingViewModel.showLeftSeekingMessage$default(kTVTabSeekingViewModel0, ((int)(v1 / 1000L)), 0L, 2, null);
                            }
                            else {
                                KTVTabSeekingViewModel.showRightSeekingMessage$default(kTVTabSeekingViewModel0, ((int)(v1 / 1000L)), 0L, 2, null);
                            }
                        }
                        kTVTabSeekingViewModel0.moveToDisplayMillisSec = 0L;
                        kTVTabSeekingViewModel0.moveToMillisSecVector = 0L;
                        return;
                    }
                    catch(Throwable throwable0) {
                    }
                    r.createFailure(throwable0);
                }
            });
            this.tabTimerTask = dynamicTimerTask2;
            this.moveToDisplayMillisSec = z ? -10000L : 10000L;
            this.moveToMillisSecVector = z ? -10000L : 10000L;
            dynamicTimerTask2.runDelayed(500L, TimeUnit.MILLISECONDS);
        }
        else {
            long v = this.presenter.getDuration();
            long v1 = this.presenter.getCurrentPosition();
            long v2 = v - v1 - 1000L;
            long v3 = this.moveToDisplayMillisSec;
            if(v3 > -v1 && v3 < v2) {
                this.moveToDisplayMillisSec = v3 + (z ? -10000L : 10000L);
            }
            long v4 = this.moveToMillisSecVector + (z ? -10000L : 10000L);
            this.moveToMillisSecVector = v4;
            this.moveToMillisSecVector = z ? Math.max(-v1, v4) : Math.min(v2, v4);
            if(z) {
                KTVTabSeekingViewModel.showLeftSeekingMessage$default(this, ((int)(Math.abs(this.moveToDisplayMillisSec) / 1000L)), 0L, 2, null);
            }
            else {
                KTVTabSeekingViewModel.showRightSeekingMessage$default(this, ((int)(Math.abs(this.moveToDisplayMillisSec) / 1000L)), 0L, 2, null);
            }
            DynamicTimerTask dynamicTimerTask0 = this.tabTimerTask;
            if(dynamicTimerTask0 != null) {
                dynamicTimerTask0.reset();
            }
            DynamicTimerTask dynamicTimerTask1 = this.tabTimerTask;
            if(dynamicTimerTask1 != null) {
                dynamicTimerTask1.runDelayed(500L, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final boolean isDoubleTabSeekTimerRunning() {
        return this.tabTimerTask != null;
    }

    private final boolean isEndOfBuffer() {
        return this.presenter.getDuration() - this.presenter.getCurrentPosition() <= 1500L;
    }

    private final boolean isStartOfBuffer() {
        return this.presenter.getCurrentPosition() <= 1500L;
    }

    public final void removeSeekingMessage() {
        if(this._leftSeeking.getValue() != null) {
            this._leftSeeking.setValue(null);
        }
        if(this._rightSeeking.getValue() != null) {
            this._rightSeeking.setValue(null);
        }
        this.handler.removeCallbacks(this.removeMessageRunnable);
    }

    private final void showLeftSeekingMessage(int v, long v1) {
        this._rightSeeking.setValue(null);
        this._leftSeeking.setValue(v);
        this.handler.removeCallbacks(this.removeMessageRunnable);
        this.handler.postDelayed(this.removeMessageRunnable, v1);
    }

    public static void showLeftSeekingMessage$default(KTVTabSeekingViewModel kTVTabSeekingViewModel0, int v, long v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 1000L;
        }
        kTVTabSeekingViewModel0.showLeftSeekingMessage(v, v1);
    }

    private final void showRightSeekingMessage(int v, long v1) {
        this._leftSeeking.setValue(null);
        this._rightSeeking.setValue(v);
        this.handler.removeCallbacks(this.removeMessageRunnable);
        this.handler.postDelayed(this.removeMessageRunnable, v1);
    }

    public static void showRightSeekingMessage$default(KTVTabSeekingViewModel kTVTabSeekingViewModel0, int v, long v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 1000L;
        }
        kTVTabSeekingViewModel0.showRightSeekingMessage(v, v1);
    }
}

