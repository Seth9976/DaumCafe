package com.kakao.tv.player.listener;

import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\u0007\u001A\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\n\u001A\u00020\tH&¢\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\r\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\tH&¢\u0006\u0004\b\u000F\u0010\u000BJ\u000F\u0010\u0010\u001A\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u000BJ\u000F\u0010\u0011\u001A\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u000BJ\u000F\u0010\u0012\u001A\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\bJ\u000F\u0010\u0013\u001A\u00020\tH&¢\u0006\u0004\b\u0013\u0010\u000BJ\u000F\u0010\u0014\u001A\u00020\tH&¢\u0006\u0004\b\u0014\u0010\u000BJ\u000F\u0010\u0015\u001A\u00020\tH&¢\u0006\u0004\b\u0015\u0010\u000BJ\u000F\u0010\u0016\u001A\u00020\tH&¢\u0006\u0004\b\u0016\u0010\u000BJ\u0017\u0010\u0018\u001A\u00020\t2\u0006\u0010\u0017\u001A\u00020\u0004H&¢\u0006\u0004\b\u0018\u0010\u000EJ\u000F\u0010\u0019\u001A\u00020\tH&¢\u0006\u0004\b\u0019\u0010\u000B¨\u0006\u001A"}, d2 = {"Lcom/kakao/tv/player/listener/PlayerControllerListener;", "Ljava/io/Serializable;", "", "url", "", "openLink", "(Ljava/lang/String;)Z", "openKakaoAuthLogin", "()Z", "Lkotlin/L;", "onClickControllerArea", "()V", "isFullscreen", "onClickFullscreenBtn", "(Z)V", "onClickCloseBtn", "onClickRestoreBtn", "onClickMiniPlayer", "onClickCoverViewPlayBtn", "onClickPopupPlayer", "onClickFeedPlayBtn", "onClickPlayButton", "onClickPauseButton", "isZoomMode", "onClickZoomModeButton", "onFling", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface PlayerControllerListener extends Serializable {
    void onClickCloseBtn();

    void onClickControllerArea();

    boolean onClickCoverViewPlayBtn();

    void onClickFeedPlayBtn();

    void onClickFullscreenBtn(boolean arg1);

    void onClickMiniPlayer();

    void onClickPauseButton();

    void onClickPlayButton();

    void onClickPopupPlayer();

    void onClickRestoreBtn();

    void onClickZoomModeButton(boolean arg1);

    void onFling();

    boolean openKakaoAuthLogin();

    boolean openLink(String arg1);
}

