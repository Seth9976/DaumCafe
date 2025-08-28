package pa;

import Ib.y2;
import U7.a;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.kakao.adfit.ads.media.NativeAdLayout.Builder;
import com.kakao.adfit.ads.media.NativeAdLayout.ImageResIds;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.S0;

public final class k {
    public k(s s0) {
        super();
    }

    public final l create(ViewGroup viewGroup0, a a0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(a0, "onReloadAd");
        y2 y20 = y2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(y20, "inflate(...)");
        RelativeLayout relativeLayout0 = y20.getRoot();
        A.checkNotNullExpressionValue(relativeLayout0, "getRoot(...)");
        Builder nativeAdLayout$Builder0 = new Builder(relativeLayout0);
        A.checkNotNullExpressionValue(y20.titleText, "titleText");
        Builder nativeAdLayout$Builder1 = nativeAdLayout$Builder0.setTitleView(y20.titleText);
        A.checkNotNullExpressionValue(y20.iconImage, "iconImage");
        ImageResIds nativeAdLayout$ImageResIds0 = new ImageResIds(S0.img_default_98_cafe_circle, 0, 2, null);
        Builder nativeAdLayout$Builder2 = nativeAdLayout$Builder1.setProfileIconView(y20.iconImage, nativeAdLayout$ImageResIds0);
        A.checkNotNullExpressionValue(y20.nameText, "nameText");
        Builder nativeAdLayout$Builder3 = nativeAdLayout$Builder2.setProfileNameView(y20.nameText);
        ImageResIds nativeAdLayout$ImageResIds1 = new ImageResIds(S0.img_placeholder_cafe_648, 0, 2, null);
        return new l(y20, nativeAdLayout$Builder3.setMediaAdView(y20.mediaAdView, nativeAdLayout$ImageResIds1).setContainerViewClickable(true).build(), a0, null);
    }
}

