package com.kakao.tv.player.view.viewmodels;

import androidx.lifecycle.F;
import androidx.lifecycle.S;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.X;
import com.kakao.tv.player.common.delegate.Tracker;
import com.kakao.tv.player.view.controller.ControllerObserver;
import com.kakao.tv.player.view.models.ActionButtonData;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import u.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u000B\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0007\u001A\u00020\u0005H\u0010¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\n\u001A\u00020\u00052\b\u0010\t\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000BJ\r\u0010\f\u001A\u00020\u0005¢\u0006\u0004\b\f\u0010\u0004J\u000F\u0010\r\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000F\u0010\u000E\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\u000E\u0010\u0004J\u0017\u0010\u0013\u001A\u00020\u00052\u0006\u0010\u0010\u001A\u00020\u000FH\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u001C\u0010\t\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u001F\u0010\u0018\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001BR\u001A\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001C0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001D\u0010\u0015R\u0016\u0010\u001E\u001A\u00020\u001C8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001E\u0010\u001FR\u0014\u0010\"\u001A\u00020\u001C8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b \u0010!R\u0013\u0010%\u001A\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001A\u0004\b#\u0010$R\u0017\u0010&\u001A\b\u0012\u0004\u0012\u00020\u001C0\u00168F¢\u0006\u0006\u001A\u0004\b&\u0010\u001B¨\u0006\'"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVActionViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "Lcom/kakao/tv/player/view/controller/ControllerObserver;", "<init>", "()V", "Lkotlin/L;", "clear$kakaotv_player_release", "clear", "Lcom/kakao/tv/player/view/models/ActionButtonData;", "actionButtonData", "setActionButtonData", "(Lcom/kakao/tv/player/view/models/ActionButtonData;)V", "onClickActionButton", "onShow", "onHide", "Landroidx/lifecycle/F;", "lifecycleOwner", "clearObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearObservers", "Landroidx/lifecycle/X;", "Landroidx/lifecycle/X;", "Landroidx/lifecycle/S;", "", "actionButtonText", "Landroidx/lifecycle/S;", "getActionButtonText", "()Landroidx/lifecycle/S;", "", "_isVisibleActionButton", "isVisibleController", "Z", "getHasValidBanner", "()Z", "hasValidBanner", "getActionButtonThroughUrl", "()Ljava/lang/String;", "actionButtonThroughUrl", "isVisibleActionButton", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVActionViewModel extends KTVViewModel implements ControllerObserver {
    private final X _isVisibleActionButton;
    private final X actionButtonData;
    private final S actionButtonText;
    private boolean isVisibleController;

    public KTVActionViewModel() {
        super();
        X x0 = new X();
        this.actionButtonData = x0;
        S s0 = Transformations.map(x0, com.kakao.tv.player.view.viewmodels.KTVActionViewModel.actionButtonText.1.INSTANCE);
        A.checkNotNullExpressionValue(s0, "Transformations.map(acti…nData) { it?.buttonText }");
        this.actionButtonText = s0;
        this._isVisibleActionButton = new X();

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/kakao/tv/player/view/models/ActionButtonData;", "apply"}, k = 3, mv = {1, 4, 1})
        final class com.kakao.tv.player.view.viewmodels.KTVActionViewModel.actionButtonText.1 implements a {
            public static final com.kakao.tv.player.view.viewmodels.KTVActionViewModel.actionButtonText.1 INSTANCE;

            static {
                com.kakao.tv.player.view.viewmodels.KTVActionViewModel.actionButtonText.1.INSTANCE = new com.kakao.tv.player.view.viewmodels.KTVActionViewModel.actionButtonText.1();
            }

            public com.kakao.tv.player.view.viewmodels.KTVActionViewModel.actionButtonText.1() {
                super();
            }

            @Override  // u.a
            public Object apply(Object object0) {
                return this.apply(((ActionButtonData)object0));
            }

            public final String apply(ActionButtonData actionButtonData0) {
                return actionButtonData0 == null ? null : actionButtonData0.getButtonText();
            }
        }

    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clear$kakaotv_player_release() {
        this.actionButtonData.setValue(null);
        this._isVisibleActionButton.setValue(Boolean.FALSE);
        this.isVisibleController = false;
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clearObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        this.actionButtonText.removeObservers(f0);
        this.isVisibleActionButton().removeObservers(f0);
    }

    public final S getActionButtonText() {
        return this.actionButtonText;
    }

    public final String getActionButtonThroughUrl() {
        ActionButtonData actionButtonData0 = (ActionButtonData)this.actionButtonData.getValue();
        return actionButtonData0 == null ? null : actionButtonData0.getButtonClickThroughUrl();
    }

    private final boolean getHasValidBanner() {
        ActionButtonData actionButtonData0 = (ActionButtonData)this.actionButtonData.getValue();
        String s = actionButtonData0 == null ? null : actionButtonData0.getButtonText();
        if(s != null && s.length() != 0) {
            String s1 = this.getActionButtonThroughUrl();
            return s1 != null && s1.length() != 0;
        }
        return false;
    }

    public final S isVisibleActionButton() {
        return this._isVisibleActionButton;
    }

    public final void onClickActionButton() {
        ActionButtonData actionButtonData0 = (ActionButtonData)this.actionButtonData.getValue();
        Tracker.INSTANCE.send((actionButtonData0 == null ? null : actionButtonData0.getButtonClickTrackingUrl()));
    }

    @Override  // com.kakao.tv.player.view.controller.ControllerObserver
    public void onHide() {
        Boolean boolean0 = Boolean.valueOf(this.getHasValidBanner());
        this._isVisibleActionButton.setValue(boolean0);
        this.isVisibleController = false;
    }

    @Override  // com.kakao.tv.player.view.controller.ControllerObserver
    public void onShow() {
        this._isVisibleActionButton.setValue(Boolean.FALSE);
        this.isVisibleController = true;
    }

    public final void setActionButtonData(ActionButtonData actionButtonData0) {
        this.actionButtonData.setValue(actionButtonData0);
        boolean z = !this.isVisibleController && this.getHasValidBanner();
        this._isVisibleActionButton.setValue(Boolean.valueOf(z));
    }
}

