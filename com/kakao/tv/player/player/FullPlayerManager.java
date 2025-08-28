package com.kakao.tv.player.player;

import android.content.Context;
import android.content.DialogInterface.OnShowListener;
import android.content.DialogInterface;
import com.kakao.tv.player.listener.OnStartListener;
import com.kakao.tv.player.view.KakaoTVPlayerView;
import com.kakao.tv.player.view.player.KakaoTVPlayerDialog.OnKakaoTVPlayerFullDialogListener;
import com.kakao.tv.player.view.player.KakaoTVPlayerDialog;

@Deprecated
public class FullPlayerManager {
    private static FullPlayerManager instance;
    private KakaoTVPlayerDialog kakaoTVPlayerDialog;

    static {
        FullPlayerManager.instance = new FullPlayerManager();
    }

    private FullPlayerManager() {
        super();
    }

    private void abandonAudioFocus() {
        if(this.kakaoTVPlayerDialog != null && this.kakaoTVPlayerDialog.isShowing()) {
            this.kakaoTVPlayerDialog.abandonAudioFocus();
        }
    }

    public static void abandonAudioFocusPlayer() {
        FullPlayerManager.getInstance().abandonAudioFocus();
    }

    public static KakaoTVPlayerView getFullPlayerView() {
        return FullPlayerManager.getInstance().getKakaoTVPlayerView();
    }

    public static FullPlayerManager getInstance() {
        if(FullPlayerManager.instance == null) {
            Class class0 = FullPlayerManager.class;
            __monitor_enter(class0);
            try {
                if(FullPlayerManager.instance == null) {
                    FullPlayerManager.instance = new FullPlayerManager();
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return FullPlayerManager.instance;
    }

    private KakaoTVPlayerView getKakaoTVPlayerView() {
        return this.kakaoTVPlayerDialog == null ? null : KakaoTVPlayerDialog.getKakaoTVPlayerView();
    }

    private void hide(boolean z) {
        KakaoTVPlayerDialog kakaoTVPlayerDialog0 = this.kakaoTVPlayerDialog;
        if(kakaoTVPlayerDialog0 != null) {
            if(z) {
                kakaoTVPlayerDialog0.pause();
            }
            if(this.kakaoTVPlayerDialog.isShowing()) {
                this.kakaoTVPlayerDialog.dismiss();
            }
            this.kakaoTVPlayerDialog = null;
        }
    }

    @Deprecated
    public static void hideFullPlayer() {
        FullPlayerManager.getInstance().hide(false);
    }

    public static void hideFullPlayer(boolean z) {
        FullPlayerManager.getInstance().hide(z);
    }

    @Deprecated
    public static void hideFullPlayerPause() {
        FullPlayerManager.getInstance().hide(true);
    }

    public static boolean isFullPlayerLoading() {
        return FullPlayerManager.getInstance().isLoading();
    }

    public static boolean isFullPlayerPlaying() {
        return FullPlayerManager.getInstance().isPlaying();
    }

    private boolean isLoading() {
        return this.kakaoTVPlayerDialog == null ? false : this.kakaoTVPlayerDialog.isLoading();
    }

    private boolean isPlaying() {
        return this.kakaoTVPlayerDialog == null || !this.kakaoTVPlayerDialog.isShowing() ? false : this.kakaoTVPlayerDialog.isPlaying();
    }

    public static boolean isShowFullPlayer() {
        return FullPlayerManager.getInstance().isShowing();
    }

    private boolean isShowing() {
        return this.kakaoTVPlayerDialog != null && this.kakaoTVPlayerDialog.isShowing();
    }

    private void pause() {
        if(this.kakaoTVPlayerDialog != null && this.kakaoTVPlayerDialog.isShowing()) {
            this.kakaoTVPlayerDialog.pause();
        }
    }

    public static void pausePlayer() {
        FullPlayerManager.getInstance().pause();
    }

    private void requestAudioFocus() {
        if(this.kakaoTVPlayerDialog != null && this.kakaoTVPlayerDialog.isShowing()) {
            this.kakaoTVPlayerDialog.requestAudioFocus();
        }
    }

    public static void requestAudioFocusPlayer() {
        FullPlayerManager.getInstance().requestAudioFocus();
    }

    public static void setFullPlayerUse3G4GAlert(boolean z) {
        FullPlayerManager.getInstance().setUse3G4GAlert(z);
    }

    private void setUse3G4GAlert(boolean z) {
        KakaoTVPlayerDialog kakaoTVPlayerDialog0 = this.kakaoTVPlayerDialog;
        if(kakaoTVPlayerDialog0 != null) {
            kakaoTVPlayerDialog0.setUse3G4GAlert(z);
        }
    }

    private void show(Context context0, KakaoTVPlayerView kakaoTVPlayerView0, OnKakaoTVPlayerFullDialogListener kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0, boolean z) {
        boolean z1 = kakaoTVPlayerView0.isPlaying();
        if(this.kakaoTVPlayerDialog != null) {
            this.kakaoTVPlayerDialog = null;
        }
        KakaoTVPlayerDialog kakaoTVPlayerDialog0 = new KakaoTVPlayerDialog(context0, kakaoTVPlayerView0, kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0);
        this.kakaoTVPlayerDialog = kakaoTVPlayerDialog0;
        kakaoTVPlayerDialog0.setAutoPlaying(z);
        if(z) {
            this.kakaoTVPlayerDialog.setOnShowListener(new DialogInterface.OnShowListener(z1) {
                final boolean val$isPlaying;

                {
                    FullPlayerManager.this = fullPlayerManager0;
                    this.val$isPlaying = z;
                    super();
                }

                @Override  // android.content.DialogInterface$OnShowListener
                public void onShow(DialogInterface dialogInterface0) {
                    FullPlayerManager.this.kakaoTVPlayerDialog.setOnShowListener(null);
                    if(!this.val$isPlaying) {
                        FullPlayerManager.this.kakaoTVPlayerDialog.startFullPlayer();
                    }
                }
            });
        }
        this.kakaoTVPlayerDialog.show();
    }

    private void showCover() {
        if(this.kakaoTVPlayerDialog != null && this.kakaoTVPlayerDialog.isShowing()) {
            this.kakaoTVPlayerDialog.showCover();
        }
    }

    public static void showFullPlayer(Context context0, KakaoTVPlayerView kakaoTVPlayerView0, OnKakaoTVPlayerFullDialogListener kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0) {
        if(FullPlayerManager.isShowFullPlayer()) {
            return;
        }
        FullPlayerManager.getInstance().show(context0, kakaoTVPlayerView0, kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0, false);
    }

    public static void showFullPlayer(Context context0, KakaoTVPlayerView kakaoTVPlayerView0, OnKakaoTVPlayerFullDialogListener kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0, boolean z) {
        if(FullPlayerManager.isShowFullPlayer()) {
            return;
        }
        FullPlayerManager.getInstance().show(context0, kakaoTVPlayerView0, kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0, z);
    }

    public static void showFullPlayerCover() {
        FullPlayerManager.getInstance().showCover();
    }

    private void start() {
        KakaoTVPlayerDialog kakaoTVPlayerDialog0 = this.kakaoTVPlayerDialog;
        if(kakaoTVPlayerDialog0 != null) {
            kakaoTVPlayerDialog0.startFullPlayer();
        }
    }

    private void startFromCover(OnStartListener onStartListener0) {
        KakaoTVPlayerDialog kakaoTVPlayerDialog0 = this.kakaoTVPlayerDialog;
        if(kakaoTVPlayerDialog0 != null) {
            kakaoTVPlayerDialog0.startFromCover(onStartListener0);
        }
    }

    public static void startFullPlayer() {
        FullPlayerManager.getInstance().start();
    }

    public static void startFullPlayerFromCover(OnStartListener onStartListener0) {
        FullPlayerManager.getInstance().startFromCover(onStartListener0);
    }
}

