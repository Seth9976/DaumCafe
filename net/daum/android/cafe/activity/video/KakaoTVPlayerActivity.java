package net.daum.android.cafe.activity.video;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.kakao.tv.common.model.KakaoTVEnums.CompletionMode;
import com.kakao.tv.common.model.KakaoTVEnums.PlayerType;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.player.models.VideoRequest.Builder;
import com.kakao.tv.player.view.KakaoTVPlayerView;
import com.kakao.tv.player.view.player.PlayerSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import l.w;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EH\u0014J\b\u0010\u000F\u001A\u00020\fH\u0002J\u0010\u0010\u0010\u001A\u00020\f2\u0006\u0010\u0006\u001A\u00020\u0007H\u0002R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001A\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/activity/video/KakaoTVPlayerActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "playerView", "Lcom/kakao/tv/player/view/KakaoTVPlayerView;", "clipLinkId", "", "kakaoTvUrl", "getKakaoTvUrl", "()Ljava/lang/String;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initPlayer", "play", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class KakaoTVPlayerActivity extends w {
    public static final int $stable;
    public static final b Companion;
    public KakaoTVPlayerView m;
    public String n;

    static {
        KakaoTVPlayerActivity.Companion = new b(null);
        KakaoTVPlayerActivity.$stable = 8;
    }

    public KakaoTVPlayerActivity() {
        super();
    }

    @Override  // androidx.fragment.app.O
    public final void onCreate(Bundle bundle0) {
        KakaoTVPlayerView kakaoTVPlayerView1;
        super.onCreate(bundle0);
        Bundle bundle1 = this.getIntent().getExtras();
        if(bundle1 != null) {
            String s = bundle1.getString("clip_link_id");
            if(s != null) {
                this.n = s;
            }
        }
        String s1 = this.n;
        if(s1 != null) {
            if(s1 == null) {
                A.throwUninitializedPropertyAccessException("clipLinkId");
                s1 = null;
            }
            if(!T.isBlank(s1)) {
                this.setContentView(V0.kakao_tv_activity);
                View view0 = this.findViewById(T0.kakaotv_player);
                ((KakaoTVPlayerView)view0).hideFullScreenButton();
                KakaoTVPlayerView.setSections$default(((KakaoTVPlayerView)view0), "default", null, 2, null);
                ((KakaoTVPlayerView)view0).setPlayerSettings(PlayerSettings.Companion.builder().playerType(PlayerType.NORMAL).completionMode(CompletionMode.REPLAY_WITHOUT_LIST).hideAdPlayerFullscreenButton(true).useMobileDataAlert(true).build());
                ((KakaoTVPlayerView)view0).setParentLifecycle(this);
                ((KakaoTVPlayerView)view0).setPlayerListener(new KakaoTVPlayerActivity.initPlayer.1.1(this, ((KakaoTVPlayerView)view0)));
                A.checkNotNullExpressionValue(view0, "apply(...)");
                this.m = (KakaoTVPlayerView)view0;
                String s2 = this.n;
                if(s2 == null) {
                    A.throwUninitializedPropertyAccessException("clipLinkId");
                    s2 = null;
                }
                KakaoTVPlayerView kakaoTVPlayerView0 = this.m;
                if(kakaoTVPlayerView0 == null) {
                    A.throwUninitializedPropertyAccessException("playerView");
                    kakaoTVPlayerView1 = null;
                }
                else {
                    kakaoTVPlayerView1 = kakaoTVPlayerView0;
                }
                KakaoTVPlayerView.loadVideoRequest$default(kakaoTVPlayerView1, new Builder().vod().linkId(s2).profile(VideoProfile.Companion.getDEFAULT()).autoPlay(true).build(), true, null, 4, null);
                return;
            }
        }
        this.finish();
    }

    public static final void startWithClipLinkId(Context context0, String s) {
        KakaoTVPlayerActivity.Companion.startWithClipLinkId(context0, s);
    }

    public static final void startWithVid(Context context0, String s) {
        KakaoTVPlayerActivity.Companion.startWithVid(context0, s);
    }
}

