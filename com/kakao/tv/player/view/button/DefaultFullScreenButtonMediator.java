package com.kakao.tv.player.view.button;

import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/view/button/DefaultFullScreenButtonMediator;", "Lcom/kakao/tv/player/view/button/KTVButtonMediator;", "()V", "getButtonData", "Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;", "orientation", "", "videoRatio", "", "screenMode", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class DefaultFullScreenButtonMediator extends KTVButtonMediator {
    public DefaultFullScreenButtonMediator() {
        super();
    }

    @Override  // com.kakao.tv.player.view.button.KTVButtonMediator
    public ButtonData getButtonData(int v, float f, ScreenMode kakaoTVEnums$ScreenMode0) {
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "screenMode");
        if(kakaoTVEnums$ScreenMode0 == ScreenMode.FULL) {
            if(v == 2) {
                return new ButtonData(true, drawable.ktv_selector_player_controller_full_small, "normalscreen");
            }
            return f > 1.0f ? new ButtonData(true, drawable.ktv_selector_player_controller_full_small, "normalscreen") : new ButtonData(false, drawable.ktv_selector_player_controller_full_small, "fullscreen");
        }
        return new ButtonData(false, drawable.ktv_selector_player_controller_full_small, "fullscreen");
    }
}

