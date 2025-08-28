package v9;

import com.kakao.adfit.ads.AdListener;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.extension.ViewKt;

public final class i implements AdListener {
    public final j a;

    public i(j j0) {
        super();
        this.a = j0;
    }

    @Override  // com.kakao.adfit.ads.AdListener
    public void onAdClicked() {
    }

    @Override  // com.kakao.adfit.ads.AdListener
    public void onAdFailed(int v) {
        ViewKt.setGone(j.access$getBinding$p(this.a).bannerAdView);
        ViewKt.setVisible(j.access$getBinding$p(this.a).ivPlaceholder);
        j.access$getBinding$p(this.a).flRoot.setBackgroundResource(Q0.skeleton);
    }

    @Override  // com.kakao.adfit.ads.AdListener
    public void onAdLoaded() {
        ViewKt.setVisible(j.access$getBinding$p(this.a).bannerAdView);
        ViewKt.setGone(j.access$getBinding$p(this.a).ivPlaceholder);
        j.access$getBinding$p(this.a).flRoot.setBackgroundResource(Q0.bg_only_white);
    }
}

