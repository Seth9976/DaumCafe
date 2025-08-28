package net.daum.android.cafe.activity.video;

import android.content.Context;
import com.kakao.tv.player.listener.SimplePlayerListener;
import com.kakao.tv.player.view.KakaoTVPlayerView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.b;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010$\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016J,\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u00062\u0012\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/activity/video/KakaoTVPlayerActivity$initPlayer$1$1", "Lcom/kakao/tv/player/listener/SimplePlayerListener;", "onClickCloseBtn", "", "onShareToTalk", "appKey", "", "templateId", "templateArgs", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class KakaoTVPlayerActivity.initPlayer.1.1 extends SimplePlayerListener {
    final KakaoTVPlayerView $this_apply;

    public KakaoTVPlayerActivity.initPlayer.1.1(KakaoTVPlayerActivity kakaoTVPlayerActivity0, KakaoTVPlayerView kakaoTVPlayerView0) {
        KakaoTVPlayerActivity.this = kakaoTVPlayerActivity0;
        this.$this_apply = kakaoTVPlayerView0;
        super();
    }

    @Override  // com.kakao.tv.player.listener.SimplePlayerListener
    public void onClickCloseBtn() {
        super.onClickCloseBtn();
        KakaoTVPlayerActivity.this.finish();
    }

    @Override  // com.kakao.tv.player.listener.SimplePlayerListener
    public void onShareToTalk(String s, String s1, Map map0) {
        A.checkNotNullParameter(s, "appKey");
        A.checkNotNullParameter(s1, "templateId");
        A.checkNotNullParameter(map0, "templateArgs");
        Context context0 = this.$this_apply.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        long v = Long.parseLong(s1);
        b.INSTANCE.shareCustom(context0, s, v, map0);
    }
}

