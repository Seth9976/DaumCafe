package Fa;

import Ac.c;
import Ib.b2;
import Ib.c2;
import U7.a;
import U7.l;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.adfit.ads.media.NativeAdBinder;
import com.kakao.adfit.ads.media.NativeAdLayout.Builder;
import com.kakao.adfit.ads.media.NativeAdLayout.ImageResIds;
import com.kakao.adfit.ads.media.NativeAdLayout;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.util.z0;

public final class h implements l {
    public final int b;
    public final NativeAdBinder c;
    public final a d;
    public final a e;

    public h(NativeAdBinder nativeAdBinder0, a a0, a a1, int v) {
        this.b = v;
        this.c = nativeAdBinder0;
        this.d = a0;
        this.e = a1;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((LinearLayout)object0), "it");
            c2 c20 = c2.bind(((LinearLayout)object0));
            A.checkNotNullExpressionValue(c20, "bind(...)");
            if(z0.isTablet()) {
                c20.textTitle.setMaxLines(1);
                CardView cardView0 = c20.mediaCardView;
                A.checkNotNullExpressionValue(cardView0, "mediaCardView");
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = cardView0.getLayoutParams();
                if(viewGroup$LayoutParams0 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin = 0;
                cardView0.setLayoutParams(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
            }
            n n0 = new n(this.e);
            this.c.setAdClickListener(n0);
            LinearLayout linearLayout0 = c20.getRoot();
            A.checkNotNullExpressionValue(linearLayout0, "getRoot(...)");
            Builder nativeAdLayout$Builder0 = new Builder(linearLayout0);
            A.checkNotNullExpressionValue(c20.textTitle, "textTitle");
            Builder nativeAdLayout$Builder1 = nativeAdLayout$Builder0.setTitleView(c20.textTitle);
            A.checkNotNullExpressionValue(c20.textProfile, "textProfile");
            Builder nativeAdLayout$Builder2 = nativeAdLayout$Builder1.setProfileNameView(c20.textProfile);
            ImageResIds nativeAdLayout$ImageResIds0 = new ImageResIds(S0.img_placeholder_cafe_648, 0, 2, null);
            NativeAdLayout nativeAdLayout0 = nativeAdLayout$Builder2.setMediaAdView(c20.mediaAdView, nativeAdLayout$ImageResIds0).setContainerViewClickable(true).build();
            this.c.bind(nativeAdLayout0);
            if(!this.c.isBound()) {
                this.d.invoke();
            }
            LinearLayout linearLayout1 = c20.getRoot();
            A.checkNotNullExpressionValue(linearLayout1, "getRoot(...)");
            j.applyAccessibilityInfo$default(linearLayout1, G.getOrCreateKotlinClass(Button.class), new c(c20, 2), null, null, null, null, 60, null);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((ConstraintLayout)object0), "it");
        b2 b20 = b2.bind(((ConstraintLayout)object0));
        A.checkNotNullExpressionValue(b20, "bind(...)");
        i i0 = new i(this.e);
        this.c.setAdClickListener(i0);
        ConstraintLayout constraintLayout0 = b20.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        Builder nativeAdLayout$Builder3 = new Builder(constraintLayout0);
        A.checkNotNullExpressionValue(b20.textTitle, "textTitle");
        Builder nativeAdLayout$Builder4 = nativeAdLayout$Builder3.setTitleView(b20.textTitle);
        A.checkNotNullExpressionValue(b20.textProfile, "textProfile");
        Builder nativeAdLayout$Builder5 = nativeAdLayout$Builder4.setProfileNameView(b20.textProfile);
        ImageResIds nativeAdLayout$ImageResIds1 = new ImageResIds(S0.img_placeholder_cafe_648, 0, 2, null);
        NativeAdLayout nativeAdLayout1 = nativeAdLayout$Builder5.setMediaAdView(b20.mediaAdView, nativeAdLayout$ImageResIds1).setContainerViewClickable(true).build();
        this.c.bind(nativeAdLayout1);
        if(!this.c.isBound()) {
            this.d.invoke();
        }
        ConstraintLayout constraintLayout1 = b20.getRoot();
        A.checkNotNullExpressionValue(constraintLayout1, "getRoot(...)");
        j.applyAccessibilityInfo$default(constraintLayout1, G.getOrCreateKotlinClass(Button.class), new c(b20, 1), null, null, null, null, 60, null);
        return L.INSTANCE;
    }
}

