package com.kakao.tv.player.view.button;

import androidx.lifecycle.S;
import androidx.lifecycle.X;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\'\u0010\r\u001A\u00020\f2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\nH&¢\u0006\u0004\b\r\u0010\u000EJ\'\u0010\u0011\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\nH\u0000¢\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0014\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001A\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0007\u0010\u001BR\u0016\u0010\t\u001A\u00020\b8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\t\u0010\u001CR\u0016\u0010\u000B\u001A\u00020\n8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u000B\u0010\u001DR\u001A\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\f0\u001E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001F\u0010 R\u0017\u0010#\u001A\b\u0012\u0004\u0012\u00020\f0!8F¢\u0006\u0006\u001A\u0004\b\r\u0010\"¨\u0006%"}, d2 = {"Lcom/kakao/tv/player/view/button/KTVButtonMediator;", "", "<init>", "()V", "Lkotlin/L;", "updateButtonState", "", "orientation", "", "videoRatio", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;", "getButtonData", "(IFLcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;", "init$kakaotv_player_release", "(IFLcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)V", "init", "onOrientationChanged$kakaotv_player_release", "(I)V", "onOrientationChanged", "onScreenModeChanged$kakaotv_player_release", "(Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)V", "onScreenModeChanged", "onVideoRatioChanged$kakaotv_player_release", "(F)V", "onVideoRatioChanged", "I", "F", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "Landroidx/lifecycle/X;", "_buttonData", "Landroidx/lifecycle/X;", "Landroidx/lifecycle/S;", "()Landroidx/lifecycle/S;", "buttonData", "ButtonData", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class KTVButtonMediator {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0002\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;", "", "isSelected", "", "imageResourceId", "", "pctValue", "", "(ZILjava/lang/String;)V", "getImageResourceId", "()I", "()Z", "getPctValue", "()Ljava/lang/String;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class ButtonData {
        private final int imageResourceId;
        private final boolean isSelected;
        private final String pctValue;

        public ButtonData(boolean z, int v, String s) {
            A.checkNotNullParameter(s, "pctValue");
            super();
            this.isSelected = z;
            this.imageResourceId = v;
            this.pctValue = s;
        }

        public final int getImageResourceId() {
            return this.imageResourceId;
        }

        public final String getPctValue() {
            return this.pctValue;
        }

        public final boolean isSelected() {
            return this.isSelected;
        }
    }

    private final X _buttonData;
    private int orientation;
    private ScreenMode screenMode;
    private float videoRatio;

    public KTVButtonMediator() {
        super();
        this.videoRatio = 1.0f;
        this.screenMode = ScreenMode.NORMAL;
        this._buttonData = new X();
    }

    public final S getButtonData() {
        return this._buttonData;
    }

    public abstract ButtonData getButtonData(int arg1, float arg2, ScreenMode arg3);

    public final void init$kakaotv_player_release(int v, float f, ScreenMode kakaoTVEnums$ScreenMode0) {
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "screenMode");
        this.orientation = v;
        this.videoRatio = f;
        this.screenMode = kakaoTVEnums$ScreenMode0;
        this.updateButtonState();
    }

    public final void onOrientationChanged$kakaotv_player_release(int v) {
        if(this.orientation == v) {
            return;
        }
        this.orientation = v;
        this.updateButtonState();
    }

    public final void onScreenModeChanged$kakaotv_player_release(ScreenMode kakaoTVEnums$ScreenMode0) {
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "screenMode");
        if(this.screenMode == kakaoTVEnums$ScreenMode0) {
            return;
        }
        this.screenMode = kakaoTVEnums$ScreenMode0;
        this.updateButtonState();
    }

    public final void onVideoRatioChanged$kakaotv_player_release(float f) {
        if(this.videoRatio == f) {
            return;
        }
        this.videoRatio = f;
        this.updateButtonState();
    }

    private final void updateButtonState() {
        ButtonData kTVButtonMediator$ButtonData0 = (ButtonData)this._buttonData.getValue();
        ButtonData kTVButtonMediator$ButtonData1 = this.getButtonData(this.orientation, this.videoRatio, this.screenMode);
        if(kTVButtonMediator$ButtonData0 == null || kTVButtonMediator$ButtonData0.isSelected() != kTVButtonMediator$ButtonData1.isSelected()) {
            this._buttonData.setValue(kTVButtonMediator$ButtonData1);
        }
    }
}

