package ld;

import Ib.D;
import Ib.E;
import U7.l;
import android.content.Context;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.adfit.ads.media.NativeAdLayout.Builder;
import com.kakao.adfit.ads.media.NativeAdLayout.ImageResIds;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Ad;

public final class a implements l {
    public final int b;
    public final Ad c;

    public a(Ad latestPostItem$AdItem$Ad0, int v) {
        this.b = v;
        this.c = latestPostItem$AdItem$Ad0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((Context)object0), "context");
            D d0 = D.inflate(LayoutInflater.from(((Context)object0)), null, false);
            A.checkNotNull(d0);
            this.c.getNativeAdBinder().bind(net.daum.android.cafe.v5.presentation.screen.composable.ad.a.createNativeLayout(d0));
            A.checkNotNullExpressionValue(d0, "apply(...)");
            return d0.getRoot();
        }
        A.checkNotNullParameter(((Context)object0), "context");
        E e0 = E.inflate(LayoutInflater.from(((Context)object0)));
        A.checkNotNull(e0);
        ConstraintLayout constraintLayout0 = e0.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        Builder nativeAdLayout$Builder0 = new Builder(constraintLayout0);
        A.checkNotNullExpressionValue(e0.tvTitle, "tvTitle");
        Builder nativeAdLayout$Builder1 = nativeAdLayout$Builder0.setTitleView(e0.tvTitle);
        A.checkNotNullExpressionValue(e0.tvProfileName, "tvProfileName");
        Builder nativeAdLayout$Builder2 = nativeAdLayout$Builder1.setProfileNameView(e0.tvProfileName);
        ImageResIds nativeAdLayout$ImageResIds0 = new ImageResIds(S0.img_placeholder_table_rectangle_375_187, 0, 2, null);
        this.c.getNativeAdBinder().bind(nativeAdLayout$Builder2.setMediaAdView(e0.ivImage, nativeAdLayout$ImageResIds0).setContainerViewClickable(true).build());
        return e0.getRoot();
    }
}

