package com.kakao.tv.player.view.player;

import com.kakao.tv.common.model.KakaoTVEnums.CompletionMode;
import com.kakao.tv.common.model.KakaoTVEnums.PlayerType;
import com.kakao.tv.player.develop.PlayerMode;
import com.kakao.tv.player.develop.PreRollType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000F\u0018\u0000 (2\u00020\u0001:\u0002\'(B\u0007\b\u0012\u00A2\u0006\u0002\u0010\u0002B\u0097\u0001\b\u0012\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\n\u0012\u0006\u0010\r\u001A\u00020\n\u0012\u0006\u0010\u000E\u001A\u00020\n\u0012\u0006\u0010\u000F\u001A\u00020\n\u0012\u0006\u0010\u0010\u001A\u00020\n\u0012\u0006\u0010\u0011\u001A\u00020\n\u0012\u0006\u0010\u0012\u001A\u00020\n\u0012\u0006\u0010\u0013\u001A\u00020\n\u0012\u0006\u0010\u0014\u001A\u00020\n\u0012\u0006\u0010\u0015\u001A\u00020\n\u0012\u0006\u0010\u0016\u001A\u00020\n\u0012\u0006\u0010\u0017\u001A\u00020\u0018\u0012\u0006\u0010\u0019\u001A\u00020\u001A\u00A2\u0006\u0002\u0010\u001BR\u0011\u0010\u0017\u001A\u00020\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\u0013\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u001ER\u0011\u0010\u0011\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u001ER\u0011\u0010\u0012\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u001ER\u0011\u0010\u0016\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u001ER\u0011\u0010\u000E\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u001ER\u0011\u0010\u0010\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u001ER\u0011\u0010\u000F\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u001ER\u0011\u0010\u000B\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\u001ER\u0011\u0010\f\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u001ER\u0011\u0010\r\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u001ER\u0011\u0010\u0014\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u001ER\u0011\u0010\u0015\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u001ER\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\t\u0010\u001ER\u0011\u0010\u0019\u001A\u00020\u001A\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&\u00A8\u0006)"}, d2 = {"Lcom/kakao/tv/player/view/player/PlayerSettings;", "", "()V", "preRollType", "Lcom/kakao/tv/player/develop/PreRollType;", "playerMode", "Lcom/kakao/tv/player/develop/PlayerMode;", "playerType", "Lcom/kakao/tv/common/model/KakaoTVEnums$PlayerType;", "isShowPlusFriendButton", "", "isHideCloseButton", "isHideMuteButton", "isHideNetworkLoading", "isHideAdDimView", "isHideAdPlayPauseButton", "isHideAdFullscreenButton", "isCoverViewLiveIconVisible", "isCoverViewTitleVisible", "isCoverViewDurationVisible", "isPopupPlayerButtonVisible", "isSeekingThumbnailVisible", "isDoubleTabSeekingEnable", "completionMode", "Lcom/kakao/tv/common/model/KakaoTVEnums$CompletionMode;", "maxMobileDataAlertCount", "", "(Lcom/kakao/tv/player/develop/PreRollType;Lcom/kakao/tv/player/develop/PlayerMode;Lcom/kakao/tv/common/model/KakaoTVEnums$PlayerType;ZZZZZZZZZZZZZLcom/kakao/tv/common/model/KakaoTVEnums$CompletionMode;I)V", "getCompletionMode", "()Lcom/kakao/tv/common/model/KakaoTVEnums$CompletionMode;", "()Z", "getMaxMobileDataAlertCount", "()I", "getPlayerMode", "()Lcom/kakao/tv/player/develop/PlayerMode;", "getPlayerType", "()Lcom/kakao/tv/common/model/KakaoTVEnums$PlayerType;", "getPreRollType", "()Lcom/kakao/tv/player/develop/PreRollType;", "Builder", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerSettings {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\u0002\u0010\u0004J\u0006\u0010\u001D\u001A\u00020\u0003J\u000E\u0010\u0005\u001A\u00020\u00002\u0006\u0010\u0005\u001A\u00020\u0006J\u000E\u0010\u0007\u001A\u00020\u00002\u0006\u0010\u0007\u001A\u00020\bJ\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010\t\u001A\u00020\bJ\u000E\u0010\n\u001A\u00020\u00002\u0006\u0010\n\u001A\u00020\bJ\u000E\u0010\u001E\u001A\u00020\u00002\u0006\u0010\u000B\u001A\u00020\bJ\u000E\u0010\u001F\u001A\u00020\u00002\u0006\u0010\f\u001A\u00020\bJ\u000E\u0010 \u001A\u00020\u00002\u0006\u0010\r\u001A\u00020\bJ\u000E\u0010\u000E\u001A\u00020\u00002\u0006\u0010\u000E\u001A\u00020\bJ\u000E\u0010\u000F\u001A\u00020\u00002\u0006\u0010\u000F\u001A\u00020\bJ\u000E\u0010\u0010\u001A\u00020\u00002\u0006\u0010\u0010\u001A\u00020\bJ\u000E\u0010\u0011\u001A\u00020\u00002\u0006\u0010!\u001A\u00020\bJ\u000E\u0010\u0012\u001A\u00020\u00002\u0006\u0010\"\u001A\u00020\bJ\u000E\u0010\u0013\u001A\u00020\u00002\u0006\u0010\u0013\u001A\u00020\u0014J\u000E\u0010\u0015\u001A\u00020\u00002\u0006\u0010\u0015\u001A\u00020\u0016J\u000E\u0010\u0017\u001A\u00020\u00002\u0006\u0010\u0017\u001A\u00020\u0018J\u000E\u0010\u0019\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\bJ\u000E\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001A\u001A\u00020\u001BJ\u000E\u0010\u001C\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\bJ\u000E\u0010#\u001A\u00020\u00002\u0006\u0010#\u001A\u00020\bR\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0016X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0019\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u001BX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001C\u001A\u00020\bX\u0082\u000E\u00A2\u0006\u0002\n\u0000\u00A8\u0006$"}, d2 = {"Lcom/kakao/tv/player/view/player/PlayerSettings$Builder;", "", "settings", "Lcom/kakao/tv/player/view/player/PlayerSettings;", "(Lcom/kakao/tv/player/view/player/PlayerSettings;)V", "completionMode", "Lcom/kakao/tv/common/model/KakaoTVEnums$CompletionMode;", "coverViewDurationVisible", "", "coverViewLiveIconVisible", "coverViewTitleVisible", "hideAdDimView", "hideAdFullscreenButton", "hideAdPlayPauseButton", "hideCloseButton", "hideMuteButton", "hideNetworkLoading", "isDoubleTabSeekingEnable", "isSeekingThumbnailVisible", "maxMobileDataAlertCount", "", "playerMode", "Lcom/kakao/tv/player/develop/PlayerMode;", "playerType", "Lcom/kakao/tv/common/model/KakaoTVEnums$PlayerType;", "popupPlayerButtonVisible", "preRollType", "Lcom/kakao/tv/player/develop/PreRollType;", "showPlusFriendButton", "build", "hideAdPlayerDimView", "hideAdPlayerFullscreenButton", "hideAdPlayerPlayPauseButton", "enable", "visible", "useMobileDataAlert", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private CompletionMode completionMode;
        private boolean coverViewDurationVisible;
        private boolean coverViewLiveIconVisible;
        private boolean coverViewTitleVisible;
        private boolean hideAdDimView;
        private boolean hideAdFullscreenButton;
        private boolean hideAdPlayPauseButton;
        private boolean hideCloseButton;
        private boolean hideMuteButton;
        private boolean hideNetworkLoading;
        private boolean isDoubleTabSeekingEnable;
        private boolean isSeekingThumbnailVisible;
        private int maxMobileDataAlertCount;
        private PlayerMode playerMode;
        private PlayerType playerType;
        private boolean popupPlayerButtonVisible;
        private PreRollType preRollType;
        private boolean showPlusFriendButton;

        public Builder() {
            this(null, 1, null);
        }

        public Builder(PlayerSettings playerSettings0) {
            super();
            CompletionMode kakaoTVEnums$CompletionMode0;
            PlayerType kakaoTVEnums$PlayerType0;
            PlayerMode playerMode0;
            PreRollType preRollType0;
            if(playerSettings0 == null) {
                preRollType0 = PreRollType.SKIPP_ABLE_LINEAR;
            }
            else {
                preRollType0 = playerSettings0.getPreRollType();
                if(preRollType0 == null) {
                    preRollType0 = PreRollType.SKIPP_ABLE_LINEAR;
                }
            }
            this.preRollType = preRollType0;
            if(playerSettings0 == null) {
                playerMode0 = PlayerMode.NORMAL;
            }
            else {
                playerMode0 = playerSettings0.getPlayerMode();
                if(playerMode0 == null) {
                    playerMode0 = PlayerMode.NORMAL;
                }
            }
            this.playerMode = playerMode0;
            if(playerSettings0 == null) {
                kakaoTVEnums$PlayerType0 = PlayerType.NORMAL;
            }
            else {
                kakaoTVEnums$PlayerType0 = playerSettings0.getPlayerType();
                if(kakaoTVEnums$PlayerType0 == null) {
                    kakaoTVEnums$PlayerType0 = PlayerType.NORMAL;
                }
            }
            this.playerType = kakaoTVEnums$PlayerType0;
            boolean z = true;
            this.showPlusFriendButton = playerSettings0 == null ? true : playerSettings0.isShowPlusFriendButton();
            int v = 0;
            this.hideCloseButton = playerSettings0 == null ? false : playerSettings0.isHideCloseButton();
            this.hideMuteButton = playerSettings0 == null ? false : playerSettings0.isHideMuteButton();
            this.hideNetworkLoading = playerSettings0 == null ? false : playerSettings0.isHideNetworkLoading();
            this.hideAdDimView = playerSettings0 == null ? false : playerSettings0.isHideAdDimView();
            this.hideAdPlayPauseButton = playerSettings0 == null ? false : playerSettings0.isHideAdPlayPauseButton();
            this.hideAdFullscreenButton = playerSettings0 == null ? false : playerSettings0.isHideAdFullscreenButton();
            this.coverViewLiveIconVisible = playerSettings0 == null ? true : playerSettings0.isCoverViewLiveIconVisible();
            this.coverViewTitleVisible = playerSettings0 == null ? true : playerSettings0.isCoverViewTitleVisible();
            this.coverViewDurationVisible = playerSettings0 == null ? true : playerSettings0.isCoverViewDurationVisible();
            this.popupPlayerButtonVisible = playerSettings0 == null ? false : playerSettings0.isPopupPlayerButtonVisible();
            this.isSeekingThumbnailVisible = playerSettings0 == null ? false : playerSettings0.isSeekingThumbnailVisible();
            if(playerSettings0 != null) {
                z = playerSettings0.isDoubleTabSeekingEnable();
            }
            this.isDoubleTabSeekingEnable = z;
            if(playerSettings0 == null) {
                kakaoTVEnums$CompletionMode0 = CompletionMode.NORMAL;
            }
            else {
                kakaoTVEnums$CompletionMode0 = playerSettings0.getCompletionMode();
                if(kakaoTVEnums$CompletionMode0 == null) {
                    kakaoTVEnums$CompletionMode0 = CompletionMode.NORMAL;
                }
            }
            this.completionMode = kakaoTVEnums$CompletionMode0;
            if(playerSettings0 != null) {
                v = playerSettings0.getMaxMobileDataAlertCount();
            }
            this.maxMobileDataAlertCount = v;
        }

        public Builder(PlayerSettings playerSettings0, int v, s s0) {
            if((v & 1) != 0) {
                playerSettings0 = null;
            }
            this(playerSettings0);
        }

        public final PlayerSettings build() {
            return new PlayerSettings(this.preRollType, this.playerMode, this.playerType, this.showPlusFriendButton, this.hideCloseButton, this.hideMuteButton, this.hideNetworkLoading, this.hideAdDimView, this.hideAdPlayPauseButton, this.hideAdFullscreenButton, this.coverViewLiveIconVisible, this.coverViewTitleVisible, this.coverViewDurationVisible, this.popupPlayerButtonVisible, this.isSeekingThumbnailVisible, this.isDoubleTabSeekingEnable, this.completionMode, this.maxMobileDataAlertCount, null);
        }

        public final Builder completionMode(CompletionMode kakaoTVEnums$CompletionMode0) {
            A.checkNotNullParameter(kakaoTVEnums$CompletionMode0, "completionMode");
            this.completionMode = kakaoTVEnums$CompletionMode0;
            return this;
        }

        public final Builder coverViewDurationVisible(boolean z) {
            this.coverViewDurationVisible = z;
            return this;
        }

        public final Builder coverViewLiveIconVisible(boolean z) {
            this.coverViewLiveIconVisible = z;
            return this;
        }

        public final Builder coverViewTitleVisible(boolean z) {
            this.coverViewTitleVisible = z;
            return this;
        }

        public final Builder hideAdPlayerDimView(boolean z) {
            this.hideAdDimView = z;
            return this;
        }

        public final Builder hideAdPlayerFullscreenButton(boolean z) {
            this.hideAdFullscreenButton = z;
            return this;
        }

        public final Builder hideAdPlayerPlayPauseButton(boolean z) {
            this.hideAdPlayPauseButton = z;
            return this;
        }

        public final Builder hideCloseButton(boolean z) {
            this.hideCloseButton = z;
            return this;
        }

        public final Builder hideMuteButton(boolean z) {
            this.hideMuteButton = z;
            return this;
        }

        public final Builder hideNetworkLoading(boolean z) {
            this.hideNetworkLoading = z;
            return this;
        }

        public final Builder isDoubleTabSeekingEnable(boolean z) {
            this.isDoubleTabSeekingEnable = z;
            return this;
        }

        public final Builder isSeekingThumbnailVisible(boolean z) {
            this.isSeekingThumbnailVisible = z;
            return this;
        }

        public final Builder maxMobileDataAlertCount(int v) {
            this.maxMobileDataAlertCount = v;
            return this;
        }

        public final Builder playerMode(PlayerMode playerMode0) {
            A.checkNotNullParameter(playerMode0, "playerMode");
            this.playerMode = playerMode0;
            return this;
        }

        public final Builder playerType(PlayerType kakaoTVEnums$PlayerType0) {
            A.checkNotNullParameter(kakaoTVEnums$PlayerType0, "playerType");
            this.playerType = kakaoTVEnums$PlayerType0;
            return this;
        }

        public final Builder popupPlayerButtonVisible(boolean z) {
            this.popupPlayerButtonVisible = z;
            return this;
        }

        public final Builder preRollType(PreRollType preRollType0) {
            A.checkNotNullParameter(preRollType0, "preRollType");
            this.preRollType = preRollType0;
            return this;
        }

        public final Builder showPlusFriendButton(boolean z) {
            this.showPlusFriendButton = z;
            return this;
        }

        public final Builder useMobileDataAlert(boolean z) {
            this.maxMobileDataAlertCount = z ? 0x7FFFFFFF : 0;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001A\u00020\tH\u0007R\u001A\u0010\u0003\u001A\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001A\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/kakao/tv/player/view/player/PlayerSettings$Companion;", "", "()V", "defaultPlayerSettings", "Lcom/kakao/tv/player/view/player/PlayerSettings;", "getDefaultPlayerSettings$annotations", "getDefaultPlayerSettings", "()Lcom/kakao/tv/player/view/player/PlayerSettings;", "builder", "Lcom/kakao/tv/player/view/player/PlayerSettings$Builder;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Builder builder() {
            return new Builder(null, 1, null);
        }

        public final PlayerSettings getDefaultPlayerSettings() {
            return new PlayerSettings(null);
        }

        public static void getDefaultPlayerSettings$annotations() {
        }
    }

    public static final Companion Companion;
    private final CompletionMode completionMode;
    private final boolean isCoverViewDurationVisible;
    private final boolean isCoverViewLiveIconVisible;
    private final boolean isCoverViewTitleVisible;
    private final boolean isDoubleTabSeekingEnable;
    private final boolean isHideAdDimView;
    private final boolean isHideAdFullscreenButton;
    private final boolean isHideAdPlayPauseButton;
    private final boolean isHideCloseButton;
    private final boolean isHideMuteButton;
    private final boolean isHideNetworkLoading;
    private final boolean isPopupPlayerButtonVisible;
    private final boolean isSeekingThumbnailVisible;
    private final boolean isShowPlusFriendButton;
    private final int maxMobileDataAlertCount;
    private final PlayerMode playerMode;
    private final PlayerType playerType;
    private final PreRollType preRollType;

    static {
        PlayerSettings.Companion = new Companion(null);
    }

    private PlayerSettings() {
        super();
        this.preRollType = PreRollType.SKIPP_ABLE_LINEAR;
        this.playerMode = PlayerMode.NORMAL;
        this.playerType = PlayerType.NORMAL;
        this.isShowPlusFriendButton = true;
        this.isHideCloseButton = false;
        this.isHideMuteButton = false;
        this.isHideNetworkLoading = false;
        this.isHideAdDimView = false;
        this.isHideAdPlayPauseButton = false;
        this.isHideAdFullscreenButton = false;
        this.isCoverViewLiveIconVisible = true;
        this.isCoverViewTitleVisible = true;
        this.isCoverViewDurationVisible = true;
        this.isPopupPlayerButtonVisible = false;
        this.isSeekingThumbnailVisible = false;
        this.isDoubleTabSeekingEnable = true;
        this.completionMode = CompletionMode.NORMAL;
        this.maxMobileDataAlertCount = 0;
    }

    private PlayerSettings(PreRollType preRollType0, PlayerMode playerMode0, PlayerType kakaoTVEnums$PlayerType0, boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, CompletionMode kakaoTVEnums$CompletionMode0, int v) {
        super();
        this.preRollType = preRollType0;
        this.playerMode = playerMode0;
        this.playerType = kakaoTVEnums$PlayerType0;
        this.isShowPlusFriendButton = z;
        this.isHideCloseButton = z1;
        this.isHideMuteButton = z2;
        this.isHideNetworkLoading = z3;
        this.isHideAdDimView = z4;
        this.isHideAdPlayPauseButton = z5;
        this.isHideAdFullscreenButton = z6;
        this.isCoverViewLiveIconVisible = z7;
        this.isCoverViewTitleVisible = z8;
        this.isCoverViewDurationVisible = z9;
        this.isPopupPlayerButtonVisible = z10;
        this.isSeekingThumbnailVisible = z11;
        this.isDoubleTabSeekingEnable = z12;
        this.completionMode = kakaoTVEnums$CompletionMode0;
        this.maxMobileDataAlertCount = v;
    }

    public PlayerSettings(PreRollType preRollType0, PlayerMode playerMode0, PlayerType kakaoTVEnums$PlayerType0, boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, CompletionMode kakaoTVEnums$CompletionMode0, int v, s s0) {
        this(preRollType0, playerMode0, kakaoTVEnums$PlayerType0, z, z1, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, kakaoTVEnums$CompletionMode0, v);
    }

    public PlayerSettings(s s0) {
        this();
    }

    public static final Builder builder() {
        return PlayerSettings.Companion.builder();
    }

    public final CompletionMode getCompletionMode() {
        return this.completionMode;
    }

    public static final PlayerSettings getDefaultPlayerSettings() {
        return PlayerSettings.Companion.getDefaultPlayerSettings();
    }

    public final int getMaxMobileDataAlertCount() {
        return this.maxMobileDataAlertCount;
    }

    public final PlayerMode getPlayerMode() {
        return this.playerMode;
    }

    public final PlayerType getPlayerType() {
        return this.playerType;
    }

    public final PreRollType getPreRollType() {
        return this.preRollType;
    }

    public final boolean isCoverViewDurationVisible() {
        return this.isCoverViewDurationVisible;
    }

    public final boolean isCoverViewLiveIconVisible() {
        return this.isCoverViewLiveIconVisible;
    }

    public final boolean isCoverViewTitleVisible() {
        return this.isCoverViewTitleVisible;
    }

    public final boolean isDoubleTabSeekingEnable() {
        return this.isDoubleTabSeekingEnable;
    }

    public final boolean isHideAdDimView() {
        return this.isHideAdDimView;
    }

    public final boolean isHideAdFullscreenButton() {
        return this.isHideAdFullscreenButton;
    }

    public final boolean isHideAdPlayPauseButton() {
        return this.isHideAdPlayPauseButton;
    }

    public final boolean isHideCloseButton() {
        return this.isHideCloseButton;
    }

    public final boolean isHideMuteButton() {
        return this.isHideMuteButton;
    }

    public final boolean isHideNetworkLoading() {
        return this.isHideNetworkLoading;
    }

    public final boolean isPopupPlayerButtonVisible() {
        return this.isPopupPlayerButtonVisible;
    }

    public final boolean isSeekingThumbnailVisible() {
        return this.isSeekingThumbnailVisible;
    }

    public final boolean isShowPlusFriendButton() {
        return this.isShowPlusFriendButton;
    }
}

