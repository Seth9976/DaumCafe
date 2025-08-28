package com.kakao.tv.player.view.player;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.listener.OnStartListener;
import com.kakao.tv.player.view.KakaoTVPlayerView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \'2\u00020\u0001:\u0002\'(B!\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001A\u00020\f2\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000EJ\r\u0010\u000F\u001A\u00020\f¢\u0006\u0004\b\u000F\u0010\u0010J\r\u0010\u0011\u001A\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001A\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001A\u00020\f¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0016\u001A\u00020\f2\u0006\u0010\u0015\u001A\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\r\u0010\u0019\u001A\u00020\f¢\u0006\u0004\b\u0019\u0010\u0010J\u0015\u0010\u001B\u001A\u00020\f2\u0006\u0010\u001A\u001A\u00020\u0014¢\u0006\u0004\b\u001B\u0010\u0017J\u0015\u0010\u001E\u001A\u00020\f2\u0006\u0010\u001D\u001A\u00020\u001C¢\u0006\u0004\b\u001E\u0010\u001FR\u0016\u0010\u0015\u001A\u00020\u00148\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0016\u0010!\u001A\u00020\u00148\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0016\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0011\u0010$\u001A\u00020\u00148F¢\u0006\u0006\u001A\u0004\b$\u0010%R\u0011\u0010&\u001A\u00020\u00148F¢\u0006\u0006\u001A\u0004\b&\u0010%¨\u0006)"}, d2 = {"Lcom/kakao/tv/player/view/player/KakaoTVPlayerDialog;", "Landroid/app/Dialog;", "Landroid/content/Context;", "context", "Lcom/kakao/tv/player/view/KakaoTVPlayerView;", "originPlayer", "Lcom/kakao/tv/player/view/player/KakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener;", "listener", "<init>", "(Landroid/content/Context;Lcom/kakao/tv/player/view/KakaoTVPlayerView;Lcom/kakao/tv/player/view/player/KakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener;)V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "startFullPlayer", "()V", "pause", "requestAudioFocus", "abandonAudioFocus", "", "isAutoPlay", "setAutoPlaying", "(Z)V", "dismiss", "showCover", "isUse3G4GAlert", "setUse3G4GAlert", "Lcom/kakao/tv/player/listener/OnStartListener;", "onStartListener", "startFromCover", "(Lcom/kakao/tv/player/listener/OnStartListener;)V", "Z", "isOriginMute", "Lcom/kakao/tv/player/view/KakaoTVPlayerView;", "Lcom/kakao/tv/player/view/player/KakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener;", "isPlaying", "()Z", "isLoading", "Companion", "OnKakaoTVPlayerFullDialogListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVPlayerDialog extends Dialog {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R0\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\u0010\u0003\u001A\u0004\u0018\u00010\u00048\u0006@BX\u0087\u000E¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/view/player/KakaoTVPlayerDialog$Companion;", "", "()V", "<set-?>", "Lcom/kakao/tv/player/view/KakaoTVPlayerView;", "kakaoTVPlayerView", "getKakaoTVPlayerView$annotations", "getKakaoTVPlayerView", "()Lcom/kakao/tv/player/view/KakaoTVPlayerView;", "setKakaoTVPlayerView", "(Lcom/kakao/tv/player/view/KakaoTVPlayerView;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public static final KakaoTVPlayerView access$getKakaoTVPlayerView$p(Companion kakaoTVPlayerDialog$Companion0) {
            return kakaoTVPlayerDialog$Companion0.getKakaoTVPlayerView();
        }

        public static final void access$setKakaoTVPlayerView$p(Companion kakaoTVPlayerDialog$Companion0, KakaoTVPlayerView kakaoTVPlayerView0) {
            kakaoTVPlayerDialog$Companion0.setKakaoTVPlayerView(kakaoTVPlayerView0);
        }

        public final KakaoTVPlayerView getKakaoTVPlayerView() {
            return KakaoTVPlayerDialog.kakaoTVPlayerView;
        }

        public static void getKakaoTVPlayerView$annotations() {
        }

        private final void setKakaoTVPlayerView(KakaoTVPlayerView kakaoTVPlayerView0) {
            KakaoTVPlayerDialog.kakaoTVPlayerView = kakaoTVPlayerView0;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/view/player/KakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener;", "", "Lcom/kakao/tv/player/view/KakaoTVPlayerView;", "dialogPlayer", "Lkotlin/L;", "onFullDialogPlayerDismiss", "(Lcom/kakao/tv/player/view/KakaoTVPlayerView;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface OnKakaoTVPlayerFullDialogListener {
        void onFullDialogPlayerDismiss(KakaoTVPlayerView arg1);
    }

    public static final Companion Companion;
    private boolean isAutoPlay;
    private boolean isOriginMute;
    private static KakaoTVPlayerView kakaoTVPlayerView;
    private final OnKakaoTVPlayerFullDialogListener listener;
    private final KakaoTVPlayerView originPlayer;

    static {
        KakaoTVPlayerDialog.Companion = new Companion(null);
    }

    public KakaoTVPlayerDialog(Context context0, KakaoTVPlayerView kakaoTVPlayerView0, OnKakaoTVPlayerFullDialogListener kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(kakaoTVPlayerView0, "originPlayer");
        super(context0, 0x103000A);
        this.originPlayer = kakaoTVPlayerView0;
        this.listener = kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0;
    }

    public final void abandonAudioFocus() {
        KakaoTVPlayerView kakaoTVPlayerView0 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView0 != null) {
            kakaoTVPlayerView0.abandonAudioFocus();
        }
    }

    @Override  // android.app.Dialog
    public void dismiss() {
        KakaoTVPlayerView kakaoTVPlayerView0 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView0 != null) {
            kakaoTVPlayerView0.normalize();
            KakaoTVPlayerView.setMute$default(kakaoTVPlayerView0, this.isOriginMute, false, 2, null);
            kakaoTVPlayerView0.setParentLifecycle(null);
            OnKakaoTVPlayerFullDialogListener kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0 = this.listener;
            if(kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0 != null) {
                kakaoTVPlayerDialog$OnKakaoTVPlayerFullDialogListener0.onFullDialogPlayerDismiss(kakaoTVPlayerView0);
            }
        }
        super.dismiss();
    }

    public static final KakaoTVPlayerView getKakaoTVPlayerView() {
        return KakaoTVPlayerDialog.kakaoTVPlayerView;
    }

    public final boolean isLoading() {
        return KakaoTVPlayerDialog.kakaoTVPlayerView == null ? false : KakaoTVPlayerDialog.kakaoTVPlayerView.isLoading();
    }

    public final boolean isPlaying() {
        return KakaoTVPlayerDialog.kakaoTVPlayerView == null ? false : KakaoTVPlayerDialog.kakaoTVPlayerView.isPlaying();
    }

    @Override  // android.app.Dialog
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(layout.ktv_player_full_dialog);
        KakaoTVPlayerView kakaoTVPlayerView0 = (KakaoTVPlayerView)this.findViewById(id.kakaotv_player_view);
        KakaoTVPlayerDialog.kakaoTVPlayerView = kakaoTVPlayerView0;
        if(kakaoTVPlayerView0 != null) {
            kakaoTVPlayerView0.fullscreen();
        }
        KakaoTVPlayerView kakaoTVPlayerView1 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView1 != null) {
            kakaoTVPlayerView1.setBackgroundOnPause(this.originPlayer.getBackgroundOnPause$kakaotv_player_release());
        }
        KakaoTVPlayerView kakaoTVPlayerView2 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView2 != null) {
            kakaoTVPlayerView2.setParentLifecycle(this.originPlayer.getParentLifecycle$kakaotv_player_release());
        }
        this.isOriginMute = this.originPlayer.isMute();
        KakaoTVPlayerView.setMute$default(this.originPlayer, false, false, 2, null);
        KakaoTVPlayerView kakaoTVPlayerView3 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView3 != null) {
            kakaoTVPlayerView3.setKakaoTVPlayerInstance(this.originPlayer, this.isAutoPlay);
        }
    }

    public final void pause() {
        KakaoTVPlayerView kakaoTVPlayerView0 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView0 != null) {
            kakaoTVPlayerView0.pause();
        }
    }

    public final void requestAudioFocus() {
        KakaoTVPlayerView kakaoTVPlayerView0 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView0 != null) {
            kakaoTVPlayerView0.requestAudioFocus();
        }
    }

    public final void setAutoPlaying(boolean z) {
        this.isAutoPlay = z;
    }

    private static final void setKakaoTVPlayerView(KakaoTVPlayerView kakaoTVPlayerView0) {
        KakaoTVPlayerDialog.kakaoTVPlayerView = kakaoTVPlayerView0;
    }

    public final void setUse3G4GAlert(boolean z) {
        KakaoTVPlayerView kakaoTVPlayerView0 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView0 != null) {
            kakaoTVPlayerView0.setUse3G4GAlert(z);
        }
    }

    public final void showCover() {
        KakaoTVPlayerView kakaoTVPlayerView0 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView0 != null) {
            kakaoTVPlayerView0.showCover();
        }
    }

    public final void startFromCover(OnStartListener onStartListener0) {
        A.checkNotNullParameter(onStartListener0, "onStartListener");
        KakaoTVPlayerView kakaoTVPlayerView0 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView0 != null) {
            kakaoTVPlayerView0.startFromCover(onStartListener0);
        }
    }

    public final void startFullPlayer() {
        KakaoTVPlayerView kakaoTVPlayerView0 = KakaoTVPlayerDialog.kakaoTVPlayerView;
        if(kakaoTVPlayerView0 != null) {
            kakaoTVPlayerView0.start();
        }
    }
}

