package com.kakao.tv.player.view.viewmodels;

import U7.p;
import androidx.lifecycle.F;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import com.kakao.tv.common.model.rating.Rating;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.view.controller.ControllerObserver;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u00015B\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0005H\u0002\u00A2\u0006\u0004\b\u0006\u0010\u0004J\u000F\u0010\u0007\u001A\u00020\u0005H\u0002\u00A2\u0006\u0004\b\u0007\u0010\u0004J\u0015\u0010\n\u001A\u00020\u00052\u0006\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\n\u0010\u000BJ\r\u0010\f\u001A\u00020\u0005\u00A2\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000F\u001A\u00020\u00052\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0012\u001A\u00020\u0005H\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0004J\u000F\u0010\u0013\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b\u0013\u0010\u0004J\u000F\u0010\u0014\u001A\u00020\u0005H\u0016\u00A2\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0019\u001A\u00020\u00052\u0006\u0010\u0016\u001A\u00020\u0015H\u0010\u00A2\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001B\u001A\u00020\u001A8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001B\u0010\u001CR\u001A\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\u001E0\u001D8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001F\u0010 R\u001D\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u001E0!8\u0006\u00A2\u0006\f\n\u0004\b\"\u0010#\u001A\u0004\b$\u0010%R\u001A\u0010&\u001A\b\u0012\u0004\u0012\u00020\r0\u001D8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b&\u0010 R\u001D\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0!8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010#\u001A\u0004\b\'\u0010%R\u0016\u0010)\u001A\u00020(8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001A\u00020(8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b+\u0010*R\u0018\u0010-\u001A\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001A\u00020\b8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b/\u00100R\u0014\u00103\u001A\u00020(8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b1\u00102R\u0014\u00104\u001A\u00020(8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b4\u00102\u00A8\u00066"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVVideoRatingViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "Lcom/kakao/tv/player/view/controller/ControllerObserver;", "<init>", "()V", "Lkotlin/L;", "startTimer", "stopTimer", "", "startPosition", "onContentsPrepared", "(J)V", "stopDisplay", "Lcom/kakao/tv/common/model/rating/Rating;", "ratingData", "setRatingData", "(Lcom/kakao/tv/common/model/rating/Rating;)V", "clear$kakaotv_player_release", "clear", "onShow", "onHide", "Landroidx/lifecycle/F;", "lifecycleOwner", "clearObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearObservers", "Lkotlinx/coroutines/V;", "coroutineScope", "Lkotlinx/coroutines/V;", "Landroidx/lifecycle/X;", "Lcom/kakao/tv/player/view/viewmodels/KTVVideoRatingViewModel$ViewState;", "_viewState", "Landroidx/lifecycle/X;", "Landroidx/lifecycle/S;", "viewState", "Landroidx/lifecycle/S;", "getViewState", "()Landroidx/lifecycle/S;", "_ratingData", "getRatingData", "", "isContentsPrepared", "Z", "isControllerShowing", "Lkotlinx/coroutines/N0;", "timerJob", "Lkotlinx/coroutines/N0;", "remainTime", "J", "getHasVideoRating", "()Z", "hasVideoRating", "isRunningTimer", "ViewState", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVVideoRatingViewModel extends KTVViewModel implements ControllerObserver {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVVideoRatingViewModel$ViewState;", "", "(Ljava/lang/String;I)V", "SHOW", "DISAPPEAR", "HIDE", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class ViewState extends Enum {
        private static final ViewState[] $VALUES;
        public static final enum ViewState DISAPPEAR;
        public static final enum ViewState HIDE;
        public static final enum ViewState SHOW;

        static {
            ViewState.SHOW = new ViewState("SHOW", 0);
            ViewState.DISAPPEAR = new ViewState("DISAPPEAR", 1);
            ViewState.HIDE = new ViewState("HIDE", 2);
            ViewState.$VALUES = new ViewState[]{ViewState.SHOW, ViewState.DISAPPEAR, ViewState.HIDE};
        }

        private ViewState(String s, int v) {
            super(s, v);
        }

        public static ViewState valueOf(String s) {
            return (ViewState)Enum.valueOf(ViewState.class, s);
        }

        public static ViewState[] values() {
            return (ViewState[])ViewState.$VALUES.clone();
        }
    }

    private final X _ratingData;
    private final X _viewState;
    private final V coroutineScope;
    private boolean isContentsPrepared;
    private boolean isControllerShowing;
    private final S ratingData;
    private long remainTime;
    private N0 timerJob;
    private final S viewState;

    public KTVVideoRatingViewModel() {
        super();
        this.coroutineScope = W.CoroutineScope(j0.getMain());
        X x0 = KotlinUtils.default(new X(), ViewState.HIDE);
        this._viewState = x0;
        if(x0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.lifecycle.LiveData<com.kakao.tv.player.view.viewmodels.KTVVideoRatingViewModel.ViewState>");
        }
        this.viewState = x0;
        X x1 = new X();
        this._ratingData = x1;
        this.ratingData = x1;
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clear$kakaotv_player_release() {
        this.isContentsPrepared = false;
        this.isControllerShowing = false;
        N0 n00 = this.timerJob;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.timerJob = null;
        this.remainTime = 0L;
        this._viewState.setValue(ViewState.HIDE);
        this._ratingData.setValue(null);
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clearObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        this.viewState.removeObservers(f0);
        this.ratingData.removeObservers(f0);
    }

    private final boolean getHasVideoRating() {
        return this._ratingData.getValue() != null;
    }

    public final S getRatingData() {
        return this.ratingData;
    }

    public final S getViewState() {
        return this.viewState;
    }

    private final boolean isRunningTimer() {
        return this.timerJob != null;
    }

    public final void onContentsPrepared(long v) {
        if(this.isContentsPrepared) {
            return;
        }
        this.isContentsPrepared = true;
        if(v > 0L) {
            return;
        }
        if(this.getHasVideoRating() && !this.isControllerShowing && !this.isRunningTimer()) {
            this.remainTime = 3000L;
            this.startTimer();
            this._viewState.setValue(ViewState.SHOW);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.ControllerObserver
    public void onHide() {
        this.isControllerShowing = false;
        if(this.remainTime > 0L) {
            this.startTimer();
            this._viewState.setValue(ViewState.SHOW);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.ControllerObserver
    public void onShow() {
        this.isControllerShowing = true;
        if(this.isRunningTimer()) {
            this.stopTimer();
            this._viewState.setValue(ViewState.HIDE);
        }
    }

    public final void setRatingData(Rating rating0) {
        this._ratingData.setValue(rating0);
        if(this.getHasVideoRating() && !this.isControllerShowing && this.isContentsPrepared && !this.isRunningTimer()) {
            this.remainTime = 3000L;
            this.startTimer();
            this._viewState.setValue(ViewState.SHOW);
        }
    }

    private final void startTimer() {
        N0 n00 = this.timerJob;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        com.kakao.tv.player.view.viewmodels.KTVVideoRatingViewModel.startTimer.1 kTVVideoRatingViewModel$startTimer$10 = new p(null) {
            long J$0;
            int label;

            {
                KTVVideoRatingViewModel.this = kTVVideoRatingViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.view.viewmodels.KTVVideoRatingViewModel.startTimer.1(KTVVideoRatingViewModel.this, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.view.viewmodels.KTVVideoRatingViewModel.startTimer.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                long v;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v = 100L;
                        goto label_9;
                    }
                    case 1: {
                        v = this.J$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    KTVVideoRatingViewModel.this.remainTime -= v;
                label_9:
                    if(KTVVideoRatingViewModel.this.remainTime <= 0L) {
                        break;
                    }
                    this.J$0 = v;
                    this.label = 1;
                    if(DelayKt.delay(v, this) != object1) {
                        continue;
                    }
                    return object1;
                }
                KTVVideoRatingViewModel.this.remainTime = 0L;
                KTVVideoRatingViewModel.this._viewState.setValue(ViewState.DISAPPEAR);
                return L.INSTANCE;
            }
        };
        this.timerJob = l.launch$default(this.coroutineScope, null, null, kTVVideoRatingViewModel$startTimer$10, 3, null);
    }

    public final void stopDisplay() {
        N0 n00 = this.timerJob;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.timerJob = null;
        this.remainTime = 0L;
        this._viewState.setValue(ViewState.HIDE);
    }

    private final void stopTimer() {
        N0 n00 = this.timerJob;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.timerJob = null;
    }
}

